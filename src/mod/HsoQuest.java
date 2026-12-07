/**
 * Auto nhiem vu bang, dieu khien theo trang thai quest thay vi ngu 60 giay co dinh:
 *   - Uu tien NPC ID tren quest; chi fallback ten "Benjamin" khi chua co du lieu quest.
 *   - Khi menu/dialog cua game mo ra, tu bam cac muc theo tu khoa:
 *       "nhi..."  -> muc "Nhiem vu"
 *       "bang"    -> cac muc "NV bang hoi..."
 *       "dong"/"tro ve" -> dong
 *   - Ghi log tat ca muc menu de chinh tiep.
 *
 * Doc menu hien tai qua er.t.b (fn.b). Bam muc bang eo.a().
 */
public final class HsoQuest {
    // fr.hK[34] is "Khu phía Tây" in the client map table; Benjamin is based there.
    private static final int BENJAMIN_MAP_ID = 34;
    private static final int PHASE_IDLE = 0;
    private static final int PHASE_ACCEPT = 1;
    private static final int PHASE_WORK = 2;
    private static final int PHASE_RETURN = 3;
    private static final int PHASE_RECOVER = 4;
    private static final long ACCEPT_TIMEOUT_MS = 15000L;
    private static long lastAct;
    private static long lastMenuAt;
    private static long lastNoNpcLog;
    private static long lastNpcListLog;
    private static long acceptDeadline;
    private static long lastProgressLog;
    private static long lastWorkAct;
    private static long lastNoTargetLog;
    private static int lastMatchedId = -1;
    private static int phase = PHASE_IDLE;
    private static boolean clickedQuest;
    private static boolean movingForQuest;
    private static String lastMenuSig;
    private static String actedSig;
    private static String trackedQuestKey;
    private static int benjaminNpcId = -1;
    private static int benjaminMapId = BENJAMIN_MAP_ID;
    // NPC ids in this game are negative (e.g. Benjamin = -19), so -1 cannot be used
    // as an "unknown" sentinel. Track learned state explicitly instead.
    private static boolean benjaminKnown;
    private static long lastDump;
    // Quest accept/turn-in opens a client confirm dialog (dz in er.y). We click its
    // accept button once the client shows it for the quest we just selected.
    private static int pendingConfirmQuestId = -1;
    private static long pendingConfirmAt;
    // Learned monster-template -> map, so later guild quests route straight to the hunting ground.
    private static final int[] HUNT_TEMPLATE = new int[32];
    private static final int[] HUNT_MAP = new int[32];
    private static int huntLearned;
    private static int huntMapOverride = -1;
    // Roam search: try hunting maps (nearest first) until the quest monster is found.
    private static int[] roamTargets;
    private static int roamIdx;
    private static int roamForTemplate = -1;
    private static int roamCurrentMap = -1;
    private static long roamDwellStart;
    private static boolean huntLoaded;

    private HsoQuest() {
    }

    public static void reset() {
        HsoAutoFarm.cancelQuestRoute();
        if (movingForQuest) {
            HsoAutoFarm.stopMove();
            HsoAutoFarm.questResumeAuto();
        }
        lastAct = 0L;
        acceptDeadline = 0L;
        lastProgressLog = 0L;
        lastWorkAct = 0L;
        lastNoTargetLog = 0L;
        phase = PHASE_IDLE;
        clickedQuest = false;
        movingForQuest = false;
        lastMenuSig = null;
        actedSig = null;
        trackedQuestKey = null;
        pendingConfirmQuestId = -1;
    }

    public static boolean tick(HsoState s, long now) {
        if (!HsoAutoFarm.guildQuestOn) {
            return false;
        }
        try {
            loadHunt();
            rememberBenjamin(s);
            debugDump(s, now);
            bl quest = questForState();
            updatePhase(quest, s, now);
            // Menu/dialog hien tai (menu er.t dang mo, hoac dialog er.x kieu dz).
            t items = activeItems();
            if (items != null) {
                lastMenuAt = now;
                handleMenu(items, now);
                return true;
            }
            if (handleAcceptConfirm(now)) {
                return true;
            }
            if (clickedQuest && now - lastMenuAt > 3000L) {
                clickedQuest = false;
            }
            if (s.loading) {
                return false;
            }
            if (s.isDead) {
                if (phase != PHASE_RECOVER) {
                    phase = PHASE_RECOVER;
                    HsoLog.i("Auto NV state -> RECOVER (player dead)");
                }
                return false;
            }
            if (phase == PHASE_RECOVER) {
                phase = quest == null ? PHASE_ACCEPT : (objectivesComplete(quest) ? PHASE_RETURN : PHASE_WORK);
                HsoLog.i("Auto NV state -> resume " + phaseName(phase));
            }
            // Let HsoAutoFarm own map-graph routes; swallowing this tick prevents GoMap from moving.
            if (s.moving && movingForQuest) {
                return true;
            }
            if (!s.moving) movingForQuest = false;
            if (phase == PHASE_WORK) {
                if (quest != null && quest.m == 1) {
                    int tpl = firstObjectiveTemplate(quest);
                    // 1) Hunt the required monster if it is already on this map.
                    int target = nearestRequiredMob(s);
                    if (target >= 0) {
                        learnHuntMap(tpl, s.mapId);
                        int distance = HsoAdapter.dist(s.x, s.y, s.mobX[target], s.mobY[target]);
                        if (distance > 90) {
                            if (now - lastWorkAct >= 1600L) {
                                lastWorkAct = now;
                                movingForQuest = HsoAutoFarm.questMoveTo(s.mobX[target], s.mobY[target]);
                                if (!movingForQuest) {
                                    HsoLog.i("Auto NV: path to target mob failed template=" + s.mobTemplate[target]);
                                }
                            }
                            return movingForQuest;
                        }
                        HsoAutoFarm.stopMove();
                        movingForQuest = false;
                        HsoAutoFarm.questResumeAuto();
                        return false;
                    }
                    // 2) Route to the hunting ground: quest text -> learned template map -> roam.
                    int targetMap = targetMap(quest);
                    if (targetMap < 0) {
                        targetMap = learnedMapFor(tpl);
                    }
                    if (targetMap < 0) {
                        targetMap = huntMapOverride;
                    }
                    boolean roaming = false;
                    if (targetMap < 0) {
                        targetMap = roamPick(tpl, s, now);
                        roaming = true;
                    }
                    if (targetMap >= 0 && targetMap != s.mapId) {
                        if (HsoMapGraph.nextHop(s.mapId, targetMap) < 0) {
                            if (roaming) {
                                roamAdvance(tpl);
                            } else if (now - lastNoTargetLog > 8000L) {
                                lastNoTargetLog = now;
                                HsoLog.i("Auto NV: khong co duong toi map san " + targetMap
                                        + " (" + HsoMapGraph.name(targetMap) + ")");
                            }
                            return false;
                        }
                        if (!HsoAutoFarm.questRouteActive(targetMap)) {
                            HsoAutoFarm.questRouteToMap(targetMap);
                        }
                        return false; // Let HsoAutoFarm's map-graph tick advance the route.
                    }
                    if (now - lastNoTargetLog > 8000L) {
                        lastNoTargetLog = now;
                        HsoLog.i("Auto NV: khong thay quai can san (template=" + tpl + ") o map "
                                + s.mapId + " (" + HsoMapGraph.name(s.mapId) + "); dang tim map san");
                    }
                } else if (quest != null) {
                    if (now - lastNoTargetLog > 10000L) {
                        lastNoTargetLog = now;
                        HsoLog.i("Auto NV bang: objective type " + quest.m
                                + " is not an auto-combat objective; pausing to avoid normal quest/farm actions");
                    }
                    return true;
                }
                return false; // Let the game's Auto/combat continue until objective progress changes.
            }
            if (phase == PHASE_ACCEPT && acceptDeadline > now && quest == null) {
                return false;
            }
            if (phase != PHASE_WORK && benjaminMapId >= 0 && s.mapId != benjaminMapId) {
                if (!HsoAutoFarm.questRouteActive(benjaminMapId)) {
                    HsoAutoFarm.questRouteToMap(benjaminMapId);
                }
                return false; // HsoAutoFarm.tick() advances the GoMap route after this returns.
            }
            int qid = questNpcId();
            int npc;
            if (qid > 0) {
                npc = findNpcById(s, qid);
            } else {
                npc = findBenjamin(s); // fallback: NV bang Benjamin
            }
            if (npc < 0) {
                if (now - lastNoNpcLog > 8000L) {
                    lastNoNpcLog = now;
                    HsoLog.i("Auto NV: khong thay NPC nhiem vu (id=" + qid + ") o map " + s.mapId
                            + " (co " + s.npcCount + " NPC). Can toi dung map cua NPC.");
                }
                return false;
            }
            int bx = s.npcX[npc];
            int by = s.npcY[npc];
            if (s.npcId[npc] != lastMatchedId || now - lastNpcListLog > 15000L) {
                lastMatchedId = s.npcId[npc];
                lastNpcListLog = now;
                HsoLog.i("Auto NV: NPC id=" + s.npcId[npc] + " cq=" + s.npcCq[npc]
                        + " ten=\"" + s.npcName[npc] + "\" NV=\"" + questName() + "\" pos=(" + bx + "," + by + ")");
                dumpNpcs(s);
            }
            int d = HsoAdapter.dist(s.x, s.y, bx, by);
            if (d > 40) {
                movingForQuest = HsoAutoFarm.questMoveTo(bx, by);
                return movingForQuest;
            }
            HsoAutoFarm.stopMove();
            movingForQuest = false;
            if (now - lastAct < 2500L) {
                return true;
            }
            lastAct = now;
            HsoLog.i("Auto NV: bam NPC id=" + s.npcId[npc] + " ten=\"" + s.npcName[npc] + "\"");
            if (!HsoAutoFarm.talkNpcObj(s.npcId[npc])) {
                HsoLog.i("Auto NV: khong tim thay object NPC id=" + s.npcId[npc]);
            }
            return true;
        } catch (Throwable t) {
            HsoLog.e("NV bang: " + t);
        }
        return false;
    }

    /** Tra ve danh sach muc dang hien (menu er.t hoac dialog er.x kieu dz). */
    private static t activeItems() {
        try {
            // Only operate menus whose item handler is the Benjamin NPC object.
            // Text-only matching can accidentally accept normal quests from another NPC.
            if (!benjaminKnown) return null;
            if (er.t != null && er.t.a && er.t.b != null && er.t.b.a() > 0
                    && (isBenjaminMenu(er.t.b)
                    || (er.t.G == benjaminNpcId && er.t.I == 2))) return er.t.b;
        } catch (Throwable t) {
            // ignore
        }
        return null;
    }

    private static boolean isBenjaminMenu(t items) {
        for (int i = 0; i < items.a(); ++i) {
            Object o = items.a(i);
            if (o instanceof eo) {
                eo item = (eo)o;
                if (item.e instanceof by && ((by)item.e).cP == benjaminNpcId) return true;
                if (item.e instanceof bl) {
                    bl quest = (bl)item.e;
                    if (quest.o == benjaminNpcId || quest.p == benjaminNpcId) return true;
                }
            }
        }
        return false;
    }

    private static void rememberBenjamin(HsoState s) {
        int index = findBenjamin(s);
        if (index >= 0) {
            benjaminNpcId = s.npcId[index];
            benjaminMapId = s.mapId;
            benjaminKnown = true;
            return;
        }
        // Also learn the ID from an already-open NPC object, but only if its name is Benjamin.
        try {
            for (int i = 0; cy.k != null && i < cy.k.a(); ++i) {
                Object o = cy.k.a(i);
                if (o instanceof by) {
                    by npc = (by)o;
                    String name = npc.cX;
                    if (name != null && name.toLowerCase().indexOf("benjam") >= 0) {
                        benjaminNpcId = npc.cP;
                        benjaminMapId = s.mapId;
                        benjaminKnown = true;
                        return;
                    }
                }
            }
        } catch (Throwable ignored) { }
    }

    private static boolean hasQuestKeyword(t items) {
        int n = items.a();
        for (int i = 0; i < n; ++i) {
            Object o = items.a(i);
            if (!(o instanceof eo)) {
                continue;
            }
            String low = labelOf((eo)o).toLowerCase();
            if (low.indexOf("nhi") >= 0 || low.indexOf("nv bang") >= 0
                    || low.indexOf("san quai") >= 0 || low.indexOf("nguyen lieu") >= 0
                    || low.indexOf("tim kiem") >= 0) {
                return true;
            }
        }
        return false;
    }

    /** Nhan hien thi cua 1 muc (co the nam o a hoac b). */
    private static String labelOf(eo it) {
        String s = it.a == null ? "" : it.a;
        if (it.b != null && it.b.length() > 0) {
            s = s + "|" + it.b;
        }
        return s;
    }

    private static void handleMenu(t items, long now) {
        int n = items.a();
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < n; ++i) {
            Object o = items.a(i);
            if (o instanceof eo) {
                sb.append(" [").append(((eo)o).f).append("]").append(labelOf((eo)o));
            }
        }
        String sig = sb.toString();
        if (!sig.equals(lastMenuSig)) {
            lastMenuSig = sig;
            HsoLog.i("NV bang menu:" + sig);
        }
        // Bo qua menu cua chinh mod (co "Goback"/"GoMap"/"Xem log"/"Auto ...").
        {
            String low = sig.toLowerCase();
            if (low.indexOf("goback") >= 0 || low.indexOf("gomap") >= 0
                    || low.indexOf("xem log") >= 0 || low.indexOf("auto nv") >= 0
                    || low.indexOf("auto pet") >= 0 || low.indexOf("luu diem") >= 0) {
                return;
            }
        }
        if (now - lastAct < 1200L) {
            return;
        }
        bl quest = questForState();
        bl finished = finishedGuildQuest();
        // Benjamin's opening dialog uses a stable action ID: 4=Guild, 5=Quest.
        // Prefer this over translated button captions such as "Nhiệm vụ".
        int npcQuestAction = findNpcMenuAction(items, 5);
        if (npcQuestAction >= 0 && (quest == null || objectivesComplete(quest))
                && !sig.equals(actedSig)) {
            eo action = (eo)items.a(npcQuestAction);
            actedSig = sig;
            clickedQuest = true;
            lastAct = now;
            HsoLog.i("Auto NV bang: Benjamin menu action=5, label=\"" + labelOf(action) + "\"");
            click(items, npcQuestAction, "mo danh sach quest Benjamin");
            return;
        }
        // Quest description page: eo handler is the quest object itself. bl.c() makes
        // f=0 for the next page and f=1 for the final accept/turn-in.
        int questPage = findBenjaminQuestPage(items);
        if (questPage >= 0) {
            // The client gates every page tap on the description text being fully shown
            // (eo.a -> er.t.u.a(); bl.a -> !er.t.u.b()). Fast-forward it.
            if (er.t.u != null && !er.t.u.a()) {
                if (now - lastAct >= 700L) {
                    lastAct = now;
                    er.t.u.b();
                    HsoLog.i("Auto NV bang: fast-forward mo ta quest");
                }
                return;
            }
            if (!sig.equals(actedSig)) {
                eo action = (eo)items.a(questPage);
                actedSig = action.f == 1 ? sig : null;
                lastAct = now;
                if (action.f == 1) {
                    phase = finished != null ? PHASE_RETURN : PHASE_ACCEPT;
                    acceptDeadline = now + ACCEPT_TIMEOUT_MS;
                    bl pageQuest = action.e instanceof bl ? (bl)action.e : null;
                    pendingConfirmQuestId = pageQuest != null ? pageQuest.n : -1;
                    pendingConfirmAt = now;
                    click(items, questPage, finished != null
                            ? "xac nhan tra NV bang" : "xac nhan nhan NV bang");
                    HsoLog.i("Auto NV bang: gui action " + (finished != null ? "tra" : "nhan")
                            + " quest Benjamin, doi dialog xac nhan");
                } else {
                    click(items, questPage, "doc trang mo ta quest Benjamin");
                }
            }
            return;
        }
        // Quest list opened by Benjamin: click the tracked quest by name.
        String qn = questName();
        if (isBenjaminMenu(items) && qn != null && qn.trim().length() >= 2) {
            int iq = findItem(items, new String[]{qn.trim().toLowerCase()});
            if (iq >= 0 && !sig.equals(actedSig)) {
                actedSig = sig;
                lastAct = now;
                acceptDeadline = now + ACCEPT_TIMEOUT_MS;
                phase = finished != null ? PHASE_RETURN : PHASE_ACCEPT;
                click(items, iq, (finished != null ? "tra " : "chon ") + qn);
                HsoLog.i("Auto NV: chon quest \"" + qn + "\" trong danh sach, doi client cap nhat");
                return;
            }
        }
        // Fallback: pick an offered guild quest by keyword (no tracked name yet).
        int i2 = findItem(items, new String[]{"nv bang", "san quai", "nguyen lieu", "tim kiem",
                "s\u0103n qu\u00e1i", "nguy\u00ean li\u1ec7u", "t\u00ecm ki\u1ebfm"});
        if (i2 >= 0) {
            String low2 = labelOf((eo)items.a(i2)).toLowerCase();
            if (low2.indexOf("kho") >= 0) {
                i2 = -1;
            }
        }
        if (quest == null && i2 >= 0 && !sig.equals(actedSig)) {
            actedSig = sig;
            lastAct = now;
            acceptDeadline = now + ACCEPT_TIMEOUT_MS;
            phase = PHASE_ACCEPT;
            click(items, i2, "NV bang");
            HsoLog.i("NV bang: da chon muc nhan NV; doi du lieu quest cap nhat");
            return;
        }
        // Khong tu bam "Dong" (tranh bam nham nut dong cua hop thoai khac).
    }

    /** Click the client confirm dialog (er.y dz) that appears after selecting accept/turn-in. */
    private static boolean handleAcceptConfirm(long now) {
        if (pendingConfirmQuestId < 0) {
            return false;
        }
        if (!(er.y instanceof dz)) {
            return false; // dialog not open yet (or already closed) -> let normal flow run
        }
        dz dialog = (dz)er.y;
        if (dialog.i != pendingConfirmQuestId) {
            pendingConfirmQuestId = -1;
            return false;
        }
        if (now - pendingConfirmAt < 350L) {
            return true; // let the dialog settle before confirming
        }
        try {
            dialog.b(2, -1);
            HsoLog.i("Auto NV bang: xac nhan dialog quest id=" + pendingConfirmQuestId);
        } catch (Throwable t) {
            HsoLog.e("NV bang dialog: " + t);
        }
        pendingConfirmQuestId = -1;
        return true;
    }

    private static int findNpcMenuAction(t items, int actionId) {
        if (items == null || !benjaminKnown) return -1;
        for (int i = 0; i < items.a(); ++i) {
            Object o = items.a(i);
            if (!(o instanceof eo)) continue;
            eo item = (eo)o;
            if (item.f == actionId && item.e instanceof by
                    && ((by)item.e).cP == benjaminNpcId) return i;
        }
        return -1;
    }

    /** Find the quest description/accept action, strictly linked to Benjamin. */
    private static int findBenjaminQuestPage(t items) {
        if (items == null || !benjaminKnown) return -1;
        for (int i = 0; i < items.a(); ++i) {
            Object o = items.a(i);
            if (!(o instanceof eo)) continue;
            eo action = (eo)o;
            if (!(action.e instanceof bl) || (action.f != 0 && action.f != 1)) continue;
            bl quest = (bl)action.e;
            if ((quest.p == benjaminNpcId || quest.o == benjaminNpcId) && quest.r == 0) return i;
        }
        return -1;
    }

    private static void updatePhase(bl quest, HsoState s, long now) {
        if (s.isDead) {
            return;
        }
        if (quest == null) {
            if (trackedQuestKey != null && now >= acceptDeadline) {
                if (phase != PHASE_ACCEPT) {
                    phase = PHASE_ACCEPT;
                    HsoLog.i("Auto NV state -> ACCEPT (no active guild quest)");
                }
                if (acceptDeadline != 0L && now > acceptDeadline) {
                    acceptDeadline = 0L;
                    actedSig = null;
                    clickedQuest = false;
                }
            } else if (phase == PHASE_IDLE) {
                phase = PHASE_ACCEPT;
            }
            return;
        }
        pendingConfirmQuestId = -1;
        String key = questKey(quest);
        if (!key.equals(trackedQuestKey)) {
            trackedQuestKey = key;
            lastProgressLog = 0L;
            HsoLog.i("Auto NV: tracking guild quest id=" + quest.n + " npc=" + quest.q
                    + " name=\"" + quest.u + "\" targetMap=" + targetMap(quest)
                    + " obj=" + objectiveTemplates(quest)
                    + " A=\"" + quest.A + "\" B=\"" + quest.B + "\" w=\"" + quest.w + "\"");
        }
        acceptDeadline = 0L;
        boolean complete = finishedGuildQuest() != null || objectivesComplete(quest);
        int next = complete ? PHASE_RETURN : PHASE_WORK;
        if (phase != next) {
            phase = next;
            HsoLog.i("Auto NV state -> " + phaseName(phase) + " | " + progressSummary(quest));
        } else if (now - lastProgressLog > 10000L) {
            lastProgressLog = now;
            HsoLog.i("Auto NV progress: " + progressSummary(quest));
        }
    }

    private static bl activeGuildQuest() {
        try {
            if (!benjaminKnown) return null;
            bl q = findGuildQuest(bl.k);
            if (q != null) return q;
            return findGuildQuest(bl.l);
        } catch (Throwable t) {
            HsoLog.e("Auto NV read quest: " + t);
            return null;
        }
    }

    private static bl finishedGuildQuest() {
        return findGuildQuest(bl.j);
    }

    private static bl questForState() {
        bl finished = finishedGuildQuest();
        if (finished != null) return finished;
        bl active = activeGuildQuest();
        return active;
    }

    private static bl findGuildQuest(t list) {
        if (list == null || !benjaminKnown) return null;
        bl only = null;
        int matches = 0;
        for (int i = 0; i < list.a(); ++i) {
            Object o = list.a(i);
            if (!(o instanceof bl)) continue;
            bl q = (bl)o;
            // by.c() filters available quests by p and active/completed quests by o.
            // These fields are the server-provided NPC association, unlike q.m (objective type).
            if (q.o != benjaminNpcId) continue;
            matches++;
            if (trackedQuestKey != null && trackedQuestKey.equals(questKey(q))) return q;
            only = q;
        }
        return matches == 1 ? only : null;
    }

    private static boolean objectivesComplete(bl quest) {
        if (quest == null || quest.E == null || quest.E.length == 0 || quest.F == null) return false;
        int n = quest.E.length;
        if (quest.F.length < n) return false;
        boolean hasObjective = false;
        for (int i = 0; i < n; ++i) {
            if (quest.E[i] <= 0) continue;
            hasObjective = true;
            if (quest.F[i] < quest.E[i]) return false;
        }
        return hasObjective;
    }

    private static int nearestRequiredMob(HsoState s) {
        int best = -1;
        int bestDistance = Integer.MAX_VALUE;
        for (int i = 0; i < s.mobCount; ++i) {
            if (!isRequiredMonster(s.mobTemplate[i])) continue;
            int d = HsoAdapter.dist(s.x, s.y, s.mobX[i], s.mobY[i]);
            if (d < bestDistance) {
                bestDistance = d;
                best = i;
            }
        }
        return best;
    }

    /** Map to reach the quest's hunting ground: quest text -> learned template map -> manual override. */
    private static int huntTargetMap(bl quest, HsoState s) {
        int m = targetMap(quest);
        if (m >= 0) return m;
        int tpl = firstObjectiveTemplate(quest);
        if (tpl >= 0) {
            int learned = learnedMapFor(tpl);
            if (learned >= 0) return learned;
        }
        return huntMapOverride;
    }

    private static int firstObjectiveTemplate(bl quest) {
        if (quest == null || quest.D == null || quest.D.length == 0) return -1;
        return quest.D[0] & 0xFFFF;
    }

    private static int learnedMapFor(int template) {
        for (int i = 0; i < huntLearned; ++i) {
            if (HUNT_TEMPLATE[i] == template) return HUNT_MAP[i];
        }
        return -1;
    }

    private static void learnHuntMap(int template, int map) {
        if (template < 0 || map < 0) return;
        for (int i = 0; i < huntLearned; ++i) {
            if (HUNT_TEMPLATE[i] == template) {
                if (HUNT_MAP[i] != map) {
                    HUNT_MAP[i] = map;
                    saveHunt();
                }
                return;
            }
        }
        if (huntLearned < HUNT_TEMPLATE.length) {
            HUNT_TEMPLATE[huntLearned] = template;
            HUNT_MAP[huntLearned] = map;
            ++huntLearned;
            HsoLog.i("Auto NV: hoc map san template=" + template + " -> map " + map);
            saveHunt();
        }
    }

    /** Doc/nhat tri map san da hoc tu RMS (template -> map). */
    private static void loadHunt() {
        if (huntLoaded) return;
        huntLoaded = true;
        try {
            javax.microedition.rms.RecordStore rs =
                    javax.microedition.rms.RecordStore.openRecordStore("hso_hunt", true);
            if (rs.getNumRecords() > 0) {
                byte[] b = rs.getRecord(1);
                java.io.DataInputStream in = new java.io.DataInputStream(
                        new java.io.ByteArrayInputStream(b));
                int n = in.readUnsignedByte();
                for (int i = 0; i < n && i < HUNT_TEMPLATE.length; ++i) {
                    HUNT_TEMPLATE[i] = in.readShort() & 0xFFFF;
                    HUNT_MAP[i] = in.readByte() & 0xFF;
                    ++huntLearned;
                }
                in.close();
            }
            rs.closeRecordStore();
            if (huntLearned > 0) {
                HsoLog.i("Auto NV: nap " + huntLearned + " map san da hoc");
            }
        } catch (Throwable t) {
            // ignore
        }
        // Map san mac dinh da xac minh qua test (template quai -> map). Roam se bo sung
        // / ghi de khi hoc duoc map khac.
        if (huntLearned == 0) {
            HUNT_TEMPLATE[huntLearned] = 61;
            HUNT_MAP[huntLearned] = 38;
            ++huntLearned;
            HsoLog.i("Auto NV: dung map san mac dinh template=61 -> map 38");
        }
    }

    private static void saveHunt() {
        try {
            java.io.ByteArrayOutputStream bos = new java.io.ByteArrayOutputStream();
            java.io.DataOutputStream out = new java.io.DataOutputStream(bos);
            out.writeByte(huntLearned);
            for (int i = 0; i < huntLearned; ++i) {
                out.writeShort(HUNT_TEMPLATE[i]);
                out.writeByte(HUNT_MAP[i]);
            }
            out.close();
            byte[] b = bos.toByteArray();
            javax.microedition.rms.RecordStore rs =
                    javax.microedition.rms.RecordStore.openRecordStore("hso_hunt", true);
            if (rs.getNumRecords() == 0) {
                rs.addRecord(b, 0, b.length);
            } else {
                rs.setRecord(1, b, 0, b.length);
            }
            rs.closeRecordStore();
        } catch (Throwable t) {
            // ignore
        }
    }

    /** Dat map san thu cong (menu/test); am de xoa. */
    public static void setHuntMap(int mapId) {
        huntMapOverride = mapId;
        HsoLog.i("Auto NV: map san thu cong = " + mapId);
    }

    /** Chon map san tiep theo trong danh sach do (BFS tu map NPC, gan nhat truoc). */
    private static int roamPick(int template, HsoState s, long now) {
        if (roamTargets == null || roamForTemplate != template) {
            roamTargets = buildRoamTargets();
            roamIdx = 0;
            roamForTemplate = template;
            roamCurrentMap = -1;
            HsoLog.i("Auto NV: bat dau do map san template=" + template
                    + " (" + (roamTargets == null ? 0 : roamTargets.length) + " map)");
        }
        if (roamTargets == null || roamTargets.length == 0) {
            return -1;
        }
        if (roamIdx < 0 || roamIdx >= roamTargets.length) {
            roamIdx = 0;
        }
        int target = roamTargets[roamIdx];
        if (target == s.mapId) {
            // Arrived: dwell so monsters can spawn/be seen before moving on.
            if (roamCurrentMap != target) {
                roamCurrentMap = target;
                roamDwellStart = now;
                HsoLog.i("Auto NV: do map " + target + " (" + HsoMapGraph.name(target) + ")");
            }
            if (now - roamDwellStart > 7000L) {
                roamIdx = (roamIdx + 1) % roamTargets.length;
                roamCurrentMap = -1;
            }
            return -1; // Stay put; the caller hunts if the monster shows up.
        }
        return target;
    }

    private static void roamAdvance(int template) {
        if (roamTargets == null || roamForTemplate != template || roamTargets.length == 0) {
            return;
        }
        roamIdx = (roamIdx + 1) % roamTargets.length;
        roamCurrentMap = -1;
    }

    private static int[] buildRoamTargets() {
        int start = benjaminKnown ? benjaminMapId : 0;
        int[] all = HsoMapGraph.bfsOrder(start);
        int[] tmp = new int[all.length];
        int n = 0;
        for (int i = 0; i < all.length; ++i) {
            if (all[i] == start || !HsoMapGraph.isHuntingMap(all[i])) {
                continue;
            }
            tmp[n++] = all[i];
        }
        int[] out = new int[n];
        System.arraycopy(tmp, 0, out, 0, n);
        return out;
    }

    /** Find a uniquely named map explicitly mentioned in the quest's own text. */
    private static int targetMap(bl quest) {
        if (quest == null) return -1;
        StringBuffer text = new StringBuffer();
        append(text, quest.u);
        append(text, quest.v);
        append(text, quest.w);
        append(text, quest.A);
        append(text, quest.B);
        append(text, quest.C);
        append(text, quest.x);
        append(text, quest.y);
        append(text, quest.z);
        String description = text.toString();
        int bestMap = -1;
        int bestLength = 0;
        boolean ambiguous = false;
        for (int i = 0; i < HsoMapGraph.N; ++i) {
            String name = HsoMapGraph.name(i);
            if (name == null || name.trim().length() < 6 || !HsoMapGraph.nameMatches(i, description)) {
                continue;
            }
            int length = name.length();
            if (length > bestLength) {
                bestMap = i;
                bestLength = length;
                ambiguous = false;
            } else if (length == bestLength && bestMap != i) {
                ambiguous = true;
            }
        }
        return ambiguous ? -1 : bestMap;
    }

    private static void append(StringBuffer out, String value) {
        if (value != null && value.length() > 0) out.append(' ').append(value);
    }

    private static void append(StringBuffer out, String[] values) {
        if (values == null) return;
        for (int i = 0; i < values.length; ++i) append(out, values[i]);
    }

    /** Only let the combat helper select monsters required by the active guild quest. */
    public static boolean isRequiredMonster(int templateId) {
        bl quest = activeGuildQuest();
        if (!HsoAutoFarm.guildQuestOn || quest == null || quest.m != 1
                || quest.D == null || quest.E == null || quest.F == null) return false;
        int n = quest.D.length;
        if (quest.E.length < n) n = quest.E.length;
        if (quest.F.length < n) n = quest.F.length;
        for (int i = 0; i < n; ++i) {
            if ((quest.D[i] & 0xFFFF) == templateId && quest.F[i] < quest.E[i]) {
                return true;
            }
        }
        return false;
    }

    /** Dtemplate:tienDo/mucTieu cho tung muc tieu (de chan doan map/quet quai). */
    private static String objectiveTemplates(bl quest) {
        if (quest == null || quest.D == null) return "-";
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < quest.D.length; ++i) {
            if (i > 0) sb.append(',');
            sb.append(quest.D[i] & 0xFFFF);
            if (quest.E != null && quest.F != null && i < quest.E.length && i < quest.F.length) {
                sb.append(':').append(quest.F[i]).append('/').append(quest.E[i]);
            }
        }
        return sb.toString();
    }

    private static String progressSummary(bl quest) {
        if (quest == null || quest.E == null || quest.F == null) return "no counters";
        StringBuffer sb = new StringBuffer();
        int n = quest.E.length < quest.F.length ? quest.E.length : quest.F.length;
        for (int i = 0; i < n; ++i) {
            if (i > 0) sb.append(',');
            sb.append(quest.F[i]).append('/').append(quest.E[i]);
        }
        return sb.toString();
    }

    private static String questKey(bl quest) {
        return quest.n + ":" + quest.q + ":" + (quest.u == null ? "" : quest.u);
    }

    private static String phaseName(int value) {
        switch (value) {
            case PHASE_ACCEPT: return "ACCEPT";
            case PHASE_WORK: return "WORK";
            case PHASE_RETURN: return "RETURN";
            case PHASE_RECOVER: return "RECOVER";
            default: return "IDLE";
        }
    }

    /** Dump trang thai quest/NPC de chan doan (moi 6s). */
    private static void debugDump(HsoState s, long now) {
        if (now - lastDump < 6000L) {
            return;
        }
        lastDump = now;
        try {
            StringBuffer b = new StringBuffer();
            b.append("NV bang dump: benjamin=").append(benjaminNpcId)
                    .append(benjaminKnown ? "(known)" : "(unknown)")
                    .append(" map=").append(s.mapId).append('/').append(benjaminMapId)
                    .append(" phase=").append(phaseName(phase))
                    .append(" tracked=").append(trackedQuestKey);
            b.append(" ui[t.a=").append(er.t == null ? "null" : String.valueOf(er.t.a))
                    .append(",size=").append(er.t == null || er.t.b == null ? -1 : er.t.b.a())
                    .append(",G=").append(er.t == null ? "-" : String.valueOf(er.t.G))
                    .append(",I=").append(er.t == null ? "-" : String.valueOf(er.t.I))
                    .append(",x=").append(er.x == null ? "-" : er.x.getClass().getName())
                    .append(",y=").append(er.y == null ? "-" : er.y.getClass().getName())
                    .append(",pend=").append(pendingConfirmQuestId).append(']');
            for (int i = 0; i < bl.i.a(); ++i) {
                Object o = bl.i.a(i);
                if (o instanceof bl) {
                    bl q = (bl)o;
                    if (!benjaminKnown || q.p == benjaminNpcId) {
                        b.append(" AV[i").append(i).append(" id=").append(q.n)
                                .append(" npc=").append(q.p).append(" m=").append(q.m)
                                .append(" \"").append(q.u).append("\"]");
                    }
                }
            }
            appendList(b, "DOING-MAIN", bl.k);
            appendList(b, "DOING-SUB", bl.l);
            appendList(b, "FINISH", bl.j);
            b.append(" mobs=").append(s.mobCount);
            for (int i = 0; i < s.mobCount && i < 16; ++i) {
                b.append(' ').append(s.mobTemplate[i] & 0xFFFF);
            }
            b.append(" npcs=").append(s.npcCount);
            for (int i = 0; i < s.npcCount; ++i) {
                String nm = s.npcName[i];
                if (nm != null && nm.toLowerCase().indexOf("benjam") >= 0) {
                    b.append(" [id=").append(s.npcId[i]).append(" cq=").append(s.npcCq[i])
                            .append(" \"").append(nm).append("\"]");
                }
            }
            HsoLog.i(b.toString());
        } catch (Throwable t) {
            HsoLog.e("NV bang dump: " + t);
        }
    }

    private static void appendList(StringBuffer b, String tag, t list) {
        if (list == null) {
            return;
        }
        for (int i = 0; i < list.a(); ++i) {
            Object o = list.a(i);
            if (!(o instanceof bl)) {
                continue;
            }
            bl q = (bl)o;
            if (benjaminKnown && q.o != benjaminNpcId && q.p != benjaminNpcId) {
                continue;
            }
            b.append(' ').append(tag).append("[id=").append(q.n)
                    .append(" o=").append(q.o).append(" p=").append(q.p).append(" m=").append(q.m);
            if (q.D != null && q.E != null && q.F != null) {
                b.append(" obj=");
                for (int k = 0; k < q.D.length && k < q.E.length; ++k) {
                    if (k > 0) {
                        b.append(',');
                    }
                    b.append(q.D[k] & 0xFFFF).append(':').append(q.F[k]).append('/').append(q.E[k]);
                }
            }
            b.append(" \"").append(q.u).append("\"]");
        }
    }

    private static int findItem(t items, String[] keys) {
        int n = items.a();
        for (int i = 0; i < n; ++i) {
            Object o = items.a(i);
            if (!(o instanceof eo)) {
                continue;
            }
            String low = labelOf((eo)o).toLowerCase();
            for (int k = 0; k < keys.length; ++k) {
                if (low.indexOf(keys[k]) >= 0) {
                    return i;
                }
            }
        }
        return -1;
    }

    private static void click(t items, int i, String what) {
        try {
            eo it = (eo)items.a(i);
            HsoLog.i("NV bang: bam \"" + it.a + "\" (" + what + ")");
            it.a();
        } catch (Throwable t) {
            HsoLog.e("NV bang click: " + t);
        }
    }

    /** Ghi tat ca NPC de doi chieu id ten Benjamin. */
    private static void dumpNpcs(HsoState s) {
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < s.npcCount; ++i) {
            sb.append(" [id=").append(s.npcId[i]).append(",cq=").append(s.npcCq[i])
                    .append("]\"").append(s.npcName[i]).append("\"(")
                    .append(s.npcX[i]).append(",").append(s.npcY[i]).append(")");
        }
        HsoLog.i("NV bang: NPC map " + s.mapId + ":" + sb.toString());
    }

    /** Id NPC cua nhiem vu dang theo doi / dang lam. */
    private static int questNpcId() {
        return benjaminNpcId;
    }

    /** Ten nhiem vu dang theo doi / dang lam (de bam dung muc trong menu). */
    private static String questName() {
        try {
            bl finished = finishedGuildQuest();
            if (finished != null && finished.u != null) return finished.u;
            bl active = activeGuildQuest();
            if (active != null) return active.u;
            bl available = findQuestOfferedByBenjamin();
            if (available != null) return available.u;
        } catch (Throwable t) {
            // ignore
        }
        return null;
    }

    private static bl findQuestOfferedByBenjamin() {
        if (!benjaminKnown || bl.i == null) return null;
        for (int i = 0; i < bl.i.a(); ++i) {
            Object o = bl.i.a(i);
            if (o instanceof bl && ((bl)o).p == benjaminNpcId) return (bl)o;
        }
        return null;
    }

    private static int findNpcById(HsoState s, int id) {
        for (int i = 0; i < s.npcCount; ++i) {
            if (s.npcId[i] == id) {
                return i;
            }
        }
        return -1;
    }

    /** Tim NPC ten chua "benjam". */
    private static int findBenjamin(HsoState s) {
        for (int i = 0; i < s.npcCount; ++i) {
            String nm = s.npcName[i];
            if (nm == null) {
                continue;
            }
            String low = nm.toLowerCase();
            if (low.indexOf("benjam") >= 0) {
                return i;
            }
        }
        return -1;
    }
}
