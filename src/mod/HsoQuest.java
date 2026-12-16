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
    // NPC "Zulu" (many nhiem vu hang ngay) o map 35 "Khu phia Dong".
    private static final int DAILY_NPC_MAP_ID = 35;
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
    // Nhiem vu thuong = nhiem vu hang ngay, NPC mac dinh -8 (hoc lai tu du lieu quest).
    private static int dailyNpcId = -8;
    private static int dailyMapId = DAILY_NPC_MAP_ID;
    private static boolean dailyNpcKnown = true;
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
    private static int roamMoveTarget = -1;
    private static long roamMoveStart;
    private static int wanderIdx;
    private static long lastWanderAt;
    private static boolean huntLoaded;
    private static int exploreHops;
    private static long exploreStart;
    private static int exploreLastMap = -1;
    private static int lastMonsterMap = -1;

    // Bảng tên quái (đã bỏ dấu, chữ thường) -> map id nội bộ. Nguồn: Danh_Sach_Quai_Level_Map.xlsx.
    // Dùng để quest bang (text chỉ ghi TÊN quái) biết ngay map, khỏi phải roaming dò.
    private static final String[] MONSTER_KEY = {
        "smiley", "\u1ed1c s\u00ean", "l\u1eeda ma tr\u01a1i", "chu\u1ed9t hang \u0111\u1ed9ng",
        "n\u1ea5m \u0103n gi\u00e1c", "c\u00e2y qu\u00e1i v\u1eadt", "ch\u00f3 \u0111i\u00ean", "s\u00f3i x\u00e1m",
        "chu\u1ed9t ba m\u1eaft", "b\u1ecd s\u00e1t th\u1ee7", "s\u00ean xanh", "ong kh\u1ed5ng l\u1ed3",
        "m\u00e8o v\u00e0ng", "b\u1ea1ch tu\u1ed9c gai", "c\u00e1o xanh", "cua \u0111\u00e1",
        "t\u00f4m qu\u1ef7", "th\u1ee7y qu\u00e1i", "nh\u1ec7n \u0111\u1ea7m l\u1ea7y", "qu\u1ea3 b\u00ed ma",
        "b\u1ecd c\u1ea1p m\u00e1u", "giun qu\u00e1i th\u00fa", "d\u01a1i hang \u0111\u1ed9ng", "s\u00f3i b\u1ea5t t\u1eed",
        "ru\u1ed3i h\u00fat m\u00e1u", "ma c\u00e2y", "n\u01b0\u1edbc \u0111\u1ed9c", "c\u00e2y \u0103n th\u1ecbt",
        "hoa x\u00fac tu", "c\u1ea7u qu\u1ef7", "t\u1eafc k\u00e8", "ong s\u00e1t th\u1ee7",
        "guardian", "d\u01a1i m\u1eb7t ng\u01b0\u1eddi", "chi\u1ebfn binh ma", "v\u1ec7 s\u0129 h\u1eafc \u00e1m",
        "k\u1ebb gi\u1eef m\u1ed9", "ma b\u1ea5t t\u1eed", "th\u1ea7y ph\u00f9 th\u1ee7y", "x\u00e1c \u01b0\u1edbp",
        "t\u1eed th\u1ea7n", "x\u00e1c \u01b0\u1edbp ng\u00e0n n\u0103m", "nh\u1ec7n v\u00e0ng", "ma ng\u1ee5y trang",
        "b\u1ecd x\u01b0\u01a1ng kh\u00f4", "s\u01b0 t\u1eed sa m\u1ea1c", "\u1ed1c s\u00ean c\u00e1t", "th\u1eb1n l\u1eb1n \u0111\u1ecf",
        "b\u1ecd c\u1ea1p v\u00e0ng", "qu\u00e1i v\u1eadt gi\u00e1p gai", "ng\u01b0\u1eddi \u0111\u00e1", "qu\u1ef7 nh\u00e2n",
        "qu\u00e1i v\u1eadt \u0111\u1ea7u b\u00f2", "l\u00ednh h\u1eafc \u00e1m", "s\u00f3c gai", "\u0111ao ph\u1ee7",
        "t\u1eafc k\u00e8 bay", "n\u1ea5m d\u1ea1 xoa", "th\u1ecf n\u00fai", "kh\u1ec9 \u0103n th\u1ecbt",
        "r\u1ed3ng bay", "d\u01a1i ch\u00faa", "n\u1ea5m cao nguy\u00ean", "ma s\u00ecnh l\u1ea7y",
        "s\u00f3c nhanh nh\u1eb9n", "th\u1eb1n l\u1eb1n bay", "n\u1ea5m u s\u1ea7u", "qu\u1ef7 m\u1ecdc c\u00e1nh",
        "chu\u1ed9t \u0111i\u00ean", "r\u00f9a mai th\u00e9p", "chi\u1ebfn binh n\u1ed5i lo\u1ea1n", "s\u00ean th\u00e2y ma",
        "th\u1ed5 d\u00e2n \u0111\u1ea7u ba", "th\u1ecf bay", "ma c\u00e2y m\u1eadp", "nh\u00e2n s\u00e2m",
        "\u0111\u1ea7u l\u00e2u tr\u1eafng", "ki\u1ebfn c\u00e0ng", "ru\u1ed3i", "skelonton",
        "g\u00e0 l\u1eeda", "chu\u1ed9t xanh", "heo t\u00edm", "medusa",
        "chimera", "c\u00e2y ma", "nh\u1ec7n \u0111\u1ecf", "x\u01b0\u01a1ng xanh",
        "hoa \u0111\u1ea7u \u0111\u1ecf", "d\u01a1i m\u1eaft l\u1ed3i", "cua b\u1ec3", "b\u1ecd c\u1ea1p x\u00e1m",
        "chu\u1ed9t hang", "qu\u1ef7 m\u1eb7t x\u1ec7", "qu\u1ef7 n\u00e2u", "l\u00ednh x\u01b0\u01a1ng tr\u1eafng",
        "nh\u00e2n s\u01b0", "ma m\u1eaft \u0111\u1ecf", "b\u00f2 \u0111i\u00ean", "qu\u1ef7 gi\u00e1p",
        "m\u1ef1c ma", "d\u00ea ma", "x\u01b0\u01a1ng ma",
    };
    private static final int[] MONSTER_MAP = {
        0, 3, 4, 4, 5, 6, 7, 7, 8, 8, 9, 10,
        11, 11, 12, 12, 13, 14, 15, 15, 16, 16, 17, 18,
        25, 25, 25, 26, 26, 26, 27, 27, 28, 29, 29, 29,
        30, 30, 30, 31, 31, 32, 20, 20, 23, 23, 24, 24,
        22, 21, 19, 19, 47, 42, 37, 42, 37, 43, 38, 43,
        38, 44, 39, 44, 39, 45, 40, 45, 40, 45, 41, 45,
        41, 51, 52, 51, 52, 63, 71, 66, 64, 71, 73, 63,
        64, 65, 66, 65, 72, 72, 73, 74, 74, 75, 75, 76,
        76, 77, 77, 78, 78, 79, 79,
    };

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
        wanderIdx = 0;
        lastWanderAt = 0L;
        roamTargets = null;
        roamForTemplate = -1;
        roamCurrentMap = -1;
        exploreHops = 0;
        exploreStart = 0L;
        exploreLastMap = -1;
    }

    /** Dang chay che do nhiem vu thuong (hang ngay) thay vi nhiem vu bang. */
    private static boolean daily() {
        return HsoAutoFarm.dailyQuestOn && !HsoAutoFarm.guildQuestOn;
    }

    private static int targetNpcId() {
        return daily() ? dailyNpcId : benjaminNpcId;
    }

    private static boolean targetKnown() {
        return daily() ? dailyNpcKnown : benjaminKnown;
    }

    /** Map goc cua NPC muc tieu (Benjamin = lang 34; NFT thuong hoc khi gap). */
    private static int targetBaseMap() {
        return daily() ? dailyMapId : benjaminMapId;
    }

    /** Ten quest danh dau nhiem vu hang ngay. */
    private static boolean isDailyName(String name) {
        return name != null && name.indexOf("h\u00e0ng ng\u00e0y") >= 0;
    }

    /** Hoc NPC nhiem vu hang ngay tu danh sach quest (p = NPC moi, o = NPC dang lam). */
    private static void learnDailyNpc() {
        try {
            for (int li = 0; li < 4; ++li) {
                t list = li == 0 ? bl.i : li == 1 ? bl.j : li == 2 ? bl.k : bl.l;
                if (list == null) continue;
                for (int i = 0; i < list.a(); ++i) {
                    Object o = list.a(i);
                    if (!(o instanceof bl)) continue;
                    bl q = (bl)o;
                    if (!isDailyName(q.u)) continue;
                    int id = q.p != 0 ? q.p : q.o;
                    if (id != 0 && id != dailyNpcId) {
                        dailyNpcId = id;
                        HsoLog.i("Auto NV thuong: NPC hang ngay = " + id + " (\"" + q.u + "\")");
                    }
                    dailyNpcKnown = true;
                    return;
                }
            }
        } catch (Throwable t) {
            // ignore
        }
    }

    /** True khi Auto NV dang tu tim duong o pha WORK (de khong dung HsoNav chung). */
    public static boolean isWorking() {
        return phase == PHASE_WORK;
    }

    public static boolean tick(HsoState s, long now) {
        if (!HsoAutoFarm.guildQuestOn && !HsoAutoFarm.dailyQuestOn) {
            return false;
        }
        try {
            loadHunt();
            learnDailyNpc();
            rememberTarget(s);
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
                    // Quai can san khong o quanh cong vao: di tuan trong map de tim.
                    if (now - lastWanderAt > 2600L) {
                        lastWanderAt = now;
                        int radius = 220 + (wanderIdx % 4) * 170;
                        double ang = (wanderIdx % 8) * 0.7853981633974483;
                        int tx = s.x + (int) (Math.cos(ang) * radius);
                        int ty = s.y + (int) (Math.sin(ang) * radius);
                        ++wanderIdx;
                        movingForQuest = HsoAutoFarm.questMoveTo(tx, ty);
                        return movingForQuest;
                    }
                } else if (quest != null) {
                    // Nhiem vu thu thap (m==0): toi map ten trong mo ta; neu khong co duong thi
                    // do tới map CHUA thu hoach gan nhat (frontier tren canh THAT) de mo them duong.
                    int gatherMap = targetMap(quest);
                    if (gatherMap >= 0 && gatherMap == s.mapId) {
                        // Da toi map farm -> dung lai, de Auto game danh quai nhat nguyen lieu.
                        exploreHops = 0;
                        exploreStart = 0L;
                        exploreLastMap = -1;
                        HsoAutoFarm.cancelQuestRoute();
                        HsoAutoFarm.questResumeAuto();
                        HsoAutoFarm.gameAuto();
                        if (now - lastNoTargetLog > 15000L) {
                            lastNoTargetLog = now;
                            HsoLog.i("Auto NV: tai map farm " + s.mapId + " ("
                                    + HsoMapGraph.name(s.mapId) + "), farm target=" + gatherMap);
                        }
                        return false;
                    }
                    if (gatherMap >= 0 && gatherMap != s.mapId
                            && HsoMapGraph.nextHop(s.mapId, gatherMap) >= 0) {
                        if (!HsoAutoFarm.questRouteActive(gatherMap)) {
                            HsoAutoFarm.questRouteToMap(gatherMap);
                        }
                        return false;
                    }
                    int[] fr = HsoMapGraph.frontier(s.mapId);
                    if (fr != null && fr.length > 0 && exploreHops < 40
                            && (exploreStart == 0L || now - exploreStart < 600000L)) {
                        if (exploreStart == 0L) {
                            exploreStart = now;
                        }
                        if (s.mapId != exploreLastMap) {
                            exploreLastMap = s.mapId;
                            ++exploreHops;
                        }
                        int f = fr[0];
                        if (!HsoAutoFarm.questRouteActive(f)) {
                            HsoAutoFarm.questRouteToMap(f);
                        }
                        if (now - lastNoTargetLog > 8000L) {
                            lastNoTargetLog = now;
                            HsoLog.i("Auto NV: explore -> map " + f + " (" + HsoMapGraph.name(f)
                                    + ") target=" + gatherMap + " hops=" + exploreHops);
                        }
                        return false;
                    }
                    if (now - lastNoTargetLog > 10000L) {
                        lastNoTargetLog = now;
                        HsoLog.i("Auto NV: nhiem vu thu thap (m=" + quest.m + "), farm tai map "
                                + s.mapId + " (" + HsoMapGraph.name(s.mapId) + ") target=" + gatherMap
                                + " exploreHops=" + exploreHops);
                    }
                    return true;
                }
                return false; // Let the game's Auto/combat continue until objective progress changes.
            }
            if (phase == PHASE_ACCEPT && acceptDeadline > now && quest == null) {
                return false;
            }
            int baseMap = targetBaseMap();
            if (phase != PHASE_WORK && baseMap >= 0 && s.mapId != baseMap) {
                if (!HsoAutoFarm.questRouteActive(baseMap)) {
                    HsoAutoFarm.questRouteToMap(baseMap);
                }
                return false; // HsoAutoFarm.tick() advances the GoMap route after this returns.
            }
            int qid = questNpcId();
            int npc = targetKnown() ? findNpcById(s, qid) : -1;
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
            // Only operate menus whose item handler is the target NPC object.
            // Text-only matching can accidentally accept quests from another NPC.
            if (!targetKnown()) return null;
            if (er.t != null && er.t.a && er.t.b != null && er.t.b.a() > 0
                    && (isTargetMenu(er.t.b)
                    || (er.t.G == targetNpcId() && er.t.I == 2))) return er.t.b;
        } catch (Throwable t) {
            // ignore
        }
        return null;
    }

    private static boolean isTargetMenu(t items) {
        int npc = targetNpcId();
        for (int i = 0; i < items.a(); ++i) {
            Object o = items.a(i);
            if (o instanceof eo) {
                eo item = (eo)o;
                if (item.e instanceof by && ((by)item.e).cP == npc) return true;
                if (item.e instanceof bl) {
                    bl quest = (bl)item.e;
                    if (quest.o == npc || quest.p == npc) return true;
                }
            }
        }
        return false;
    }

    private static void rememberTarget(HsoState s) {
        if (daily()) {
            int index = findNpcById(s, dailyNpcId);
            if (index < 0) {
                index = findNpcByName(s, "zulu");
                if (index >= 0) {
                    dailyNpcId = s.npcId[index];
                    dailyNpcKnown = true;
                }
            }
            if (index >= 0) {
                if (dailyMapId != s.mapId) {
                    HsoLog.i("Auto NV thuong: thay NPC hang ngay " + dailyNpcId
                            + " o map " + s.mapId + " (" + HsoMapGraph.name(s.mapId) + ")");
                }
                dailyMapId = s.mapId;
                dailyNpcKnown = true;
            }
            return;
        }
        int index = findBenjamin(s);
        if (index >= 0 && (s.mapId == BENJAMIN_MAP_ID || !benjaminKnown)) {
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
                    if (name != null && name.toLowerCase().indexOf("benjam") >= 0
                            && s.mapId == BENJAMIN_MAP_ID) {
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
            StringBuffer dbg = new StringBuffer();
            for (int i = 0; i < n; ++i) {
                Object o = items.a(i);
                if (!(o instanceof eo)) continue;
                eo it = (eo)o;
                dbg.append(" [f=").append(it.f).append(" e=")
                        .append(it.e == null ? "null" : it.e.getClass().getName());
                if (it.e instanceof bl) {
                    bl q = (bl)it.e;
                    dbg.append(" id=").append(q.n).append(" o=").append(q.o)
                            .append(" p=").append(q.p).append(" r=").append(q.r)
                            .append(" m=").append(q.m);
                }
                dbg.append("]");
            }
            HsoLog.i("NV bang menu detail:" + dbg.toString());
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
        if (npcQuestAction >= 0 && (quest == null || finished != null || objectivesComplete(quest))
                && !sig.equals(actedSig)) {
            eo action = (eo)items.a(npcQuestAction);
            actedSig = sig;
            clickedQuest = true;
            lastAct = now;
            HsoLog.i("Auto NV bang: Benjamin menu action=5, label=\"" + labelOf(action) + "\"");
            click(items, npcQuestAction, "mo danh sach quest Benjamin");
            return;
        }
        // Nhiệm vụ bang: NPC Benjamin mở bằng nút chính cua NPC "Bang Hội" (action 4),
        // khac Zulu (nút "Nhiệm vụ", action 5). Bấm để server mở menu bảng hội.
        if (!daily()) {
            int guildAction = findNpcMenuAction(items, 4);
            if (guildAction >= 0 && !sig.equals(actedSig)) {
                eo action = (eo)items.a(guildAction);
                actedSig = sig;
                lastAct = now;
                HsoLog.i("Auto NV bang: bam action=4, label=\"" + labelOf(action) + "\"");
                click(items, guildAction, "mo menu Bang Hoi");
                return;
            }
        }
        // Quest description page: eo handler is the quest object itself. bl.c() makes
        // f=0 for the next page and f=1 for the final accept/turn-in.
        int questPage = findTargetQuestPage(items);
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
        // Quest list opened by the target NPC: click the tracked quest by name.
        String qn = questName();
        if (isTargetMenu(items) && qn != null && qn.trim().length() >= 2) {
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
        if (now - pendingConfirmAt > 8000L) {
            pendingConfirmQuestId = -1;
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
        if (items == null || !targetKnown()) return -1;
        int npc = targetNpcId();
        for (int i = 0; i < items.a(); ++i) {
            Object o = items.a(i);
            if (!(o instanceof eo)) continue;
            eo item = (eo)o;
            if (item.f == actionId && item.e instanceof by
                    && ((by)item.e).cP == npc) return i;
        }
        return -1;
    }

    /** Find the quest description/accept action, strictly linked to the target NPC. */
    private static int findTargetQuestPage(t items) {
        if (items == null || !targetKnown()) return -1;
        int npc = targetNpcId();
        for (int i = 0; i < items.a(); ++i) {
            Object o = items.a(i);
            if (!(o instanceof eo)) continue;
            eo action = (eo)o;
            if (!(action.e instanceof bl) || (action.f != 0 && action.f != 1)) continue;
            bl quest = (bl)action.e;
            if ((quest.p == npc || quest.o == npc)) return i;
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
                    HsoLog.i("Auto NV state -> ACCEPT (no active guild quest)" + wallet());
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
        if (pendingConfirmQuestId >= 0 && now - pendingConfirmAt > 8000L) {
            pendingConfirmQuestId = -1;
        }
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
            HsoLog.i("Auto NV state -> " + phaseName(phase) + " | " + progressSummary(quest) + wallet());
        } else if (now - lastProgressLog > 10000L) {
            lastProgressLog = now;
            HsoLog.i("Auto NV progress: " + progressSummary(quest));
        }
    }

    /** Vi nguoi choi (gold + ngoc) de theo doi thuong quest. */
    private static String wallet() {
        try {
            long gold = cy.g == null ? -1L : cy.g.bR;
            return " [gold=" + gold + " ngoc=" + er.S + "]";
        } catch (Throwable t) {
            return "";
        }
    }

    private static bl activeGuildQuest() {
        try {
            if (!targetKnown()) return null;
            bl q = findTargetQuest(bl.k);
            if (q != null) return q;
            return findTargetQuest(bl.l);
        } catch (Throwable t) {
            HsoLog.e("Auto NV read quest: " + t);
            return null;
        }
    }

    /** Nhiệm vụ bang = tên chứa "bang hội". */
    private static boolean isGuildQuestName(String name) {
        if (name == null) return false;
        String low = name.toLowerCase();
        return low.indexOf("bang h") >= 0 || low.indexOf("nv bang") >= 0;
    }

    private static bl finishedGuildQuest() {
        return findTargetQuest(bl.j);
    }

    private static bl questForState() {
        bl finished = finishedGuildQuest();
        if (finished != null) return finished;
        bl active = activeGuildQuest();
        return active;
    }

    private static bl findTargetQuest(t list) {
        if (list == null || !targetKnown()) return null;
        int npc = targetNpcId();
        bl only = null;
        int matches = 0;
        for (int i = 0; i < list.a(); ++i) {
            Object o = list.a(i);
            if (!(o instanceof bl)) continue;
            bl q = (bl)o;
            // by.c() filters available quests by p and active/completed quests by o.
            // These fields are the server-provided NPC association, unlike q.m (objective type).
            if (q.o != npc) continue;
            // Nhiệm vụ bang: chỉ nhận quest có tên "bang hội" (bỏ quest main khác cũng
            // do Benjamin giao, ví dụ "Hành trình săn tìm Quái Vật trong sa mạc").
            if (!daily() && !isGuildQuestName(q.u)) continue;
            matches++;
            if (trackedQuestKey != null && trackedQuestKey.equals(questKey(q))) return q;
            only = q;
        }
        if (daily()) {
            return only; // nhieu nhiem vu hang ngay: lay cai dau tien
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
        bl quest = activeGuildQuest();
        String text = questTextLower(quest);
        int best = -1;
        int bestDistance = Integer.MAX_VALUE;
        for (int i = 0; i < s.mobCount; ++i) {
            boolean req = isRequiredMonster(s.mobTemplate[i]);
            // Phong khi template lech: nhan dien quai theo TEN xuat hien trong text quest.
            if (!req && text != null && s.mobName[i] != null) {
                String nm = s.mobName[i].toLowerCase().trim();
                if (nm.length() >= 4 && text.indexOf(nm) >= 0) {
                    req = true;
                }
            }
            if (!req) continue;
            int d = HsoAdapter.dist(s.x, s.y, s.mobX[i], s.mobY[i]);
            if (d < bestDistance) {
                bestDistance = d;
                best = i;
            }
        }
        return best;
    }

    /** Text cua quest (ten/mo ta) viet thuong, de doi chieu ten quai. */
    private static String questTextLower(bl quest) {
        if (quest == null) return null;
        StringBuffer sb = new StringBuffer();
        append(sb, quest.u);
        append(sb, quest.w);
        append(sb, quest.A);
        append(sb, quest.B);
        append(sb, quest.C);
        append(sb, quest.v);
        append(sb, quest.x);
        append(sb, quest.y);
        append(sb, quest.z);
        String s = sb.toString();
        return s.length() == 0 ? null : s.toLowerCase();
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
        // NV bang 1000 "di san quai vat": "Quy moc canh" (template 70) o map 45
        // "Cong vao He gioi" (da xac minh live tren HERO 2026-12-08).
        if (learnedMapFor(70) < 0 && huntLearned < HUNT_TEMPLATE.length) {
            HUNT_TEMPLATE[huntLearned] = 70;
            HUNT_MAP[huntLearned] = 45;
            ++huntLearned;
            HsoLog.i("Auto NV: dung map san mac dinh template=70 -> map 45");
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
            roamMoveTarget = -1;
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
                roamMoveTarget = -1;
            }
            return -1; // Stay put; the caller hunts if the monster shows up.
        }
        // Dang di toi target: neu qua lau khong toi duoc (cong ket) -> bo qua.
        if (roamMoveTarget != target) {
            roamMoveTarget = target;
            roamMoveStart = now;
        } else if (now - roamMoveStart > 45000L) {
            HsoLog.i("Auto NV: bo qua map " + target + " (khong toi duoc)");
            roamIdx = (roamIdx + 1) % roamTargets.length;
            roamCurrentMap = -1;
            roamMoveTarget = -1;
            return -1;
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
        int start = targetBaseMap();
        if (start < 0) start = 0;
        int[] tmp = new int[92];
        int n = 0;
        // Uu tien map CAO (id lon) truoc: quest bang thuong o map level cao.
        // Luot 1: map cao KHONG thuoc cum di thuyen (63..73) de tranh ket o bo.
        for (int i = 91; i >= 0; --i) {
            if (i == start || !HsoMapGraph.isHuntingMap(i) || isRoamExcluded(i)) continue;
            if (i >= 63 && i <= 73) continue;
            tmp[n++] = i;
        }
        // Luot 2: cum di thuyen (63..73).
        for (int i = 73; i >= 63; --i) {
            if (i == start || !HsoMapGraph.isHuntingMap(i) || isRoamExcluded(i)) continue;
            tmp[n++] = i;
        }
        int[] out = new int[n];
        System.arraycopy(tmp, 0, out, 0, n);
        return out;
    }

    /** Bo qua map khong phai bai quai khi roaming: me cung, pho ban, dau truong, lang "Chuan bi". */
    private static boolean isRoamExcluded(int id) {
        if (id >= 74 && id <= 78) return true;
        if (id == 49 || id == 36 || id == 46) return true;
        if (id == 53 || id == 55 || id == 57 || id == 59) return true;
        return false;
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
        if (ambiguous) {
            return -1;
        }
        if (bestMap >= 0) {
            return bestMap;
        }
        // Khong co ten map trong text: tra TEN QUAI (quest bang chi ghi ten quai, khong ghi map).
        return mapForMonster(description);
    }

    /** Tra map id theo TEN quai xuat hien trong text (bang MONSTER_KEY/MONSTER_MAP). */
    private static int mapForMonster(String description) {
        String d = normText(description);
        if (d.length() == 0) {
            return -1;
        }
        int best = -1;
        int bestLen = 0;
        boolean ambiguous = false;
        for (int i = 0; i < MONSTER_KEY.length && i < MONSTER_MAP.length; ++i) {
            String k = MONSTER_KEY[i];
            if (k.length() < 3) continue;
            if (d.indexOf(k) < 0) continue;
            if (k.length() > bestLen) {
                bestLen = k.length();
                best = MONSTER_MAP[i];
                ambiguous = false;
            } else if (k.length() == bestLen && MONSTER_MAP[i] != best) {
                ambiguous = true;
            }
        }
        if (ambiguous) return -1;
        if (best >= 0 && best != lastMonsterMap) {
            lastMonsterMap = best;
            HsoLog.i("Auto NV: ten quai -> map " + best + " (" + HsoMapGraph.name(best) + ")");
        }
        return best;
    }

    /** Chuan hoa text: chu thuong, gop khoang trang, bo '-','_'. */
    private static String normText(String s) {
        if (s == null) return "";
        String t = s.toLowerCase();
        StringBuffer sb = new StringBuffer();
        boolean sp = false;
        for (int i = 0; i < t.length(); ++i) {
            char c = t.charAt(i);
            if (c == ' ' || c == '\t' || c == '\n' || c == '\r' || c == '-' || c == '_') {
                sp = true;
                continue;
            }
            if (sp && sb.length() > 0) sb.append(' ');
            sp = false;
            sb.append(c);
        }
        return sb.toString().trim();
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
        if ((!HsoAutoFarm.guildQuestOn && !HsoAutoFarm.dailyQuestOn) || quest == null || quest.m != 1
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
            b.append(daily() ? "NV thuong dump: npc=" : "NV bang dump: benjamin=").append(targetNpcId())
                    .append(" player=\"").append(s.playerName).append("\"")
                    .append(targetKnown() ? "(known)" : "(unknown)")
                    .append(" map=").append(s.mapId).append('/').append(targetBaseMap())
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
                    if (!targetKnown() || q.p == targetNpcId()) {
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
                if (s.mobName[i] != null && s.mobName[i].length() > 0) {
                    b.append('"').append(s.mobName[i]).append('"');
                }
            }
            b.append(" items=").append(s.itemCount);
            for (int i = 0; i < s.itemCount && i < 16; ++i) {
                b.append(" [id=").append(s.itemId[i]).append(" \"").append(s.itemName[i]).append("\"]");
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
            if (targetKnown() && q.o != targetNpcId() && q.p != targetNpcId()) {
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
        return targetNpcId();
    }

    /** Ten nhiem vu dang theo doi / dang lam (de bam dung muc trong menu). */
    private static String questName() {
        try {
            bl finished = finishedGuildQuest();
            if (finished != null && finished.u != null) return finished.u;
            bl active = activeGuildQuest();
            if (active != null) return active.u;
            bl available = findTargetOffered();
            if (available != null) return available.u;
        } catch (Throwable t) {
            // ignore
        }
        return null;
    }

    private static bl findTargetOffered() {
        if (!targetKnown() || bl.i == null) return null;
        int npc = targetNpcId();
        bl first = null;
        for (int i = 0; i < bl.i.a(); ++i) {
            Object o = bl.i.a(i);
            if (!(o instanceof bl) || ((bl)o).p != npc) continue;
            if (!daily() && !isGuildQuestName(((bl)o).u)) continue;
            if (daily()) {
                // NV thuong: uu tien san quai (m==1) vi mod dinh tuyen map san tot hon thu thap.
                if (((bl)o).m == 1) return (bl)o;
            } else {
                // NV bang: uu tien THU THAP "tim nguyen lieu" (m==0) — chi loai nay moi
                // cong ngoc vao quy bang. San quai (m==1) chi de fallback.
                if (((bl)o).m == 0) return (bl)o;
            }
            if (first == null) first = (bl)o;
        }
        return first;
    }

    private static int findNpcById(HsoState s, int id) {
        for (int i = 0; i < s.npcCount; ++i) {
            if (s.npcId[i] == id) {
                return i;
            }
        }
        return -1;
    }

    private static int findNpcByName(HsoState s, String key) {
        for (int i = 0; i < s.npcCount; ++i) {
            String nm = s.npcName[i];
            if (nm != null && nm.toLowerCase().indexOf(key) >= 0) {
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
