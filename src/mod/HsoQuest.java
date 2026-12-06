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
    }

    public static boolean tick(HsoState s, long now) {
        if (!HsoAutoFarm.guildQuestOn) {
            return false;
        }
        try {
            rememberBenjamin(s);
            bl quest = questForState();
            updatePhase(quest, s, now);
            // Menu/dialog hien tai (menu er.t dang mo, hoac dialog er.x kieu dz).
            t items = activeItems();
            if (items != null) {
                lastMenuAt = now;
                handleMenu(items, now);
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
                    int targetMap = targetMap(quest);
                    if (targetMap >= 0 && targetMap != s.mapId) {
                        if (!HsoAutoFarm.questRouteActive(targetMap)) {
                            HsoAutoFarm.questRouteToMap(targetMap);
                        }
                        return false; // Let HsoAutoFarm's existing map-graph tick advance the route.
                    }
                    int target = nearestRequiredMob(s);
                    if (target >= 0) {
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
                    if (now - lastNoTargetLog > 8000L) {
                        lastNoTargetLog = now;
                        HsoLog.i("Auto NV: no required monster visible on map=" + s.mapId
                                + "; waiting for spawn/game auto");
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
            if (benjaminNpcId < 0) return null;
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
        boolean waitingTurnIn = finishedGuildQuest() != null;
        if (waitingTurnIn || (quest != null && objectivesComplete(quest))) {
            int claim = findItem(items, new String[]{"tra nhiem vu", "tr\u1ea3 nhi\u1ec7m v\u1ee5",
                    "hoan thanh", "ho\u00e0n th\u00e0nh", "nhan thuong", "nh\u1eadn th\u01b0\u1edfng",
                    "tra thuong", "tr\u1ea3 th\u01b0\u1edfng", "claim", "complete"});
            if (claim < 0) claim = findItem(items, new String[]{"nhi", "nhiem", "nhi\u1ec7m"});
            if (claim >= 0 && !sig.equals(actedSig)) {
                actedSig = sig;
                lastAct = now;
                click(items, claim, "tra NV bang");
                HsoLog.i("Auto NV: chon muc tra/nhan thuong quest=\"" + (quest == null ? "?" : quest.u) + "\"");
                return;
            }
        }
        if (waitingTurnIn) return;
        if (quest != null && !objectivesComplete(quest)) {
            return; // Active objective is still progressing; never reselect its accept entry.
        }
        // Quest text pages are client-owned actions, not ordinary named menu choices.
        // bl.c() creates eo actions with f=0 for next page and f=1 for final accept.
        int questPage = findBenjaminQuestPage(items);
        if (quest == null && questPage >= 0 && !sig.equals(actedSig)) {
            eo action = (eo)items.a(questPage);
            lastAct = now;
            actedSig = action.f == 1 ? sig : null;
            if (action.f == 1) {
                phase = PHASE_ACCEPT;
                acceptDeadline = now + ACCEPT_TIMEOUT_MS;
                click(items, questPage, "xac nhan nhan NV bang");
                HsoLog.i("Auto NV bang: gui action nhan quest Benjamin, doi client cap nhat");
            } else {
                click(items, questPage, "doc trang mo ta quest Benjamin");
            }
            return;
        }
        // 1) Muc "Nhiem vu" khi chua co quest bang dang lam.
        int i1 = findItem(items, new String[]{"nhi", "nhiem", "nhi\u1ec7m"});
        if (i1 >= 0 && !clickedQuest && (quest == null || objectivesComplete(quest))) {
            clickedQuest = true;
            actedSig = sig;
            lastAct = now;
            click(items, i1, "Nhiem vu");
            return;
        }
        // 1b) Bam dung ten nhiem vu dang theo doi (tong quat cho moi NV).
        String qn = questName();
        if (quest == null && qn != null && qn.trim().length() >= 2) {
            String qlow = qn.trim().toLowerCase();
            int iq = findItem(items, new String[]{qlow});
            if (iq >= 0 && !sig.equals(actedSig)) {
                actedSig = sig;
                lastAct = now;
                acceptDeadline = now + ACCEPT_TIMEOUT_MS;
                phase = PHASE_ACCEPT;
                click(items, iq, "NV: " + qn);
                HsoLog.i("Auto NV: da nhan/chon quest \"" + qn + "\", doi client cap nhat toi da "
                        + (ACCEPT_TIMEOUT_MS / 1000L) + "s");
                return;
            }
        }
        // 2) Cac muc "NV bang hoi" (KHONG khop "Kho bang"/"Bang Hoi").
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

    private static int findNpcMenuAction(t items, int actionId) {
        if (items == null || benjaminNpcId < 0) return -1;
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
        if (items == null || benjaminNpcId < 0) return -1;
        for (int i = 0; i < items.a(); ++i) {
            Object o = items.a(i);
            if (!(o instanceof eo)) continue;
            eo action = (eo)o;
            if (!(action.e instanceof bl) || (action.f != 0 && action.f != 1)) continue;
            bl quest = (bl)action.e;
            if (quest.p == benjaminNpcId && quest.r == 0) return i;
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
        String key = questKey(quest);
        if (!key.equals(trackedQuestKey)) {
            trackedQuestKey = key;
            lastProgressLog = 0L;
            HsoLog.i("Auto NV: tracking guild quest id=" + quest.n + " npc=" + quest.q
                    + " name=\"" + quest.u + "\" targetMap=" + targetMap(quest));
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
            if (benjaminNpcId < 0) return null;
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
        if (list == null) return null;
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
        if (benjaminNpcId < 0 || bl.i == null) return null;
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
