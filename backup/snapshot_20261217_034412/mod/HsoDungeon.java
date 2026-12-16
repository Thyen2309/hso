/**
 * Auto Pho Ban (Nga Tu Tu Than), ported from DAO_HSO_COMPAT after checking
 * this HSO client's map, NPC, dialog and movement APIs.
 * Modes: free, 5-gem entry, and free-or-gem.
 */
public final class HsoDungeon {
    public static final int OFF = 0;
    public static final int FREE = 1;
    public static final int GEMS = 2;
    public static final int FREE_OR_GEMS = 3;
    private static final int INSTANCE_MAP = 48;
    /** Map cổng vào phó bản ưu tiên (Khu phía Tây). */
    private static final int ENTRY_MAP_ID = 34;
    /** Bán kính quanh cục đá: chỉ đánh quái trong bán kính này (không đuổi xa). */
    private static final int GUARD_R = 560;
    /** Nếu người chơi xa cục đá quá mức này -> quay lại sát cục đá. */
    private static final int STAY_MAX = 400;
    /** Khi rảnh, đứng trong bán kính này quanh cục đá. */
    private static final int STAY_MIN = 100;
    /** Khoảng cách tối đa tới mục tiêu trước khi chạy tới. */
    private static final int ATTACK_DIST = 120;
    private static final long ACTION_DELAY = 1300L;
    private static final long MOVE_RETRY = 1800L;
    private static final HsoAdapter ADAPTER = new HsoAdapter();
    public static int mode = OFF;
    private static int anchorX = -1;
    private static int anchorY = -1;
    private static int lastMap = -1;
    private static long lastAction;
    private static long lastMove;
    private static long lastNotice;
    private static String lastDialog;
    private static int lastTarget = -1;
    private static long lastDump;
    private static long entryStart;
    // Diem farm de quay ve sau khi xong pho ban.
    private static boolean captured;
    private static HsoSpot savedSpot;
    private static int savedFarmMap = -1;

    private HsoDungeon() { }

    public static boolean isActive() { return mode != OFF; }
    public static boolean isInInstance() { return isActive() && er.u != null && er.u.m == INSTANCE_MAP; }

    public static bj currentTarget(HsoState s) { return nearestInstanceTarget(s); }

    public static void setMode(int value) {
        if (value < OFF || value > FREE_OR_GEMS) value = OFF;
        if (mode == value) return;
        mode = value;
        resetRun();
        if (mode == OFF) {
            ADAPTER.stopMoving();
            HsoLog.i("PHO BAN: tat");
            ADAPTER.say("Auto pho ban: Tat");
        } else {
            HsoLog.i("PHO BAN: bat mode=" + modeName());
            ADAPTER.say("Auto pho ban: " + modeName());
        }
    }

    private static String modeName() {
        if (mode == FREE) return "Free";
        if (mode == GEMS) return "5 ngoc";
        return "Free + ngoc";
    }

    private static void resetRun() {
        anchorX = anchorY = -1;
        lastMap = -1;
        lastAction = lastMove = 0L;
        lastDialog = null;
        lastTarget = -1;
        lastDump = 0L;
        entryStart = 0L;
        captured = false;
        savedSpot = null;
        savedFarmMap = -1;
    }

    /** Called from the main mod tick. Return true only while directly controlling movement/dialog. */
    public static boolean tick(HsoState s, long now) {
        if (!isActive() || s == null || s.loading) return false;
        // Vua ra khoi pho ban (xong hoac chet) -> nho farm va tra quyen cho goback.
        if (lastMap != s.mapId) {
            int prev = lastMap;
            lastMap = s.mapId;
            lastDialog = null;
            lastTarget = -1;
            if (s.mapId != INSTANCE_MAP) anchorX = anchorY = -1;
            HsoLog.i("PHO BAN: map=" + s.mapId + " (" + HsoMapGraph.name(s.mapId) + ")");
            if (prev == INSTANCE_MAP && s.mapId != INSTANCE_MAP) {
                finishRun(s);
                return false;
            }
        }
        if (s.isDead) {
            if (lastNotice == 0L || now - lastNotice > 8000L) {
                lastNotice = now;
                HsoLog.i("PHO BAN: tam cho hoi sinh");
            }
            return false;
        }
        if (!captured) captureFarm(s);
        if (s.mapId == INSTANCE_MAP) {
            return tickInstance(s, now);
        }
        if (handleEntryDialog(now)) return true;
        Entry entry = entryForMap(s.mapId);
        if (entry == null) {
            // Chua o map cong -> ve Khu phia Tay (map 34) de vao pho ban.
            if (HsoAutoFarm.goMapTarget != ENTRY_MAP_ID) {
                HsoAutoFarm.cancelQuestRoute();
                HsoAutoFarm.goMapTarget = ENTRY_MAP_ID;
                HsoAutoFarm.goMapHold = false;
                HsoLog.i("PHO BAN: ve Khu Tay (map " + ENTRY_MAP_ID + ") de vao pho ban");
            }
            return false; // de HsoAutoFarm tick di chuyen toi map 34
        }
        // Da o map cong: huy route, tu dieu khien NPC/cua vao.
        HsoAutoFarm.goMapTarget = -1;
        HsoAutoFarm.goMapHold = false;
        by commander = null; // Dung goi tin cua vao tai toa do (da xac minh); khong mo menu NPC.
        if (commander != null) {
            int distance = HsoAdapter.dist(s.x, s.y, commander.bg, commander.bh);
            if (distance > 90) {
                if (now - lastMove >= MOVE_RETRY) {
                    lastMove = now;
                    ADAPTER.moveTo(commander.bg, commander.bh);
                }
                return true;
            }
            if (now - lastAction >= ACTION_DELAY && er.t != null && !er.t.a && er.x == null && er.y == null) {
                lastAction = now;
                commander.ac();
                HsoLog.i("PHO BAN: mo NPC Phó chỉ huy id=" + commander.cP);
            }
            return true;
        }

        int distance = HsoAdapter.dist(s.x, s.y, entry.x, entry.y);
        if (distance > entry.radius) {
            entryStart = 0L;
            if (now - lastMove >= MOVE_RETRY) {
                lastMove = now;
                ADAPTER.moveTo(entry.x, entry.y);
            }
            return true;
        }
        if (entryStart == 0L) {
            entryStart = now;
        } else if (now - entryStart > 12000L) {
            HsoLog.i("PHO BAN: o cua vao 12s chua vao duoc (co the thieu ngoc) -> dung");
            setMode(OFF);
            return false;
        }
        // Use the HSO client's own menu-action packet only at the known entry coordinates.
        if (entry.packetEntry && now - lastAction >= ACTION_DELAY && er.t != null && !er.t.a
                && er.x == null && er.y == null) {
            lastAction = now;
            try {
                // DAO calls cE.b(-37,0,0), packet -30. HSO's equivalent is gr.b,
                // not gr.a(short,byte,byte) (that sends packet 52).
                gr.a().b((short)-37, (byte)0, (byte)0);
                HsoLog.i("PHO BAN: gui lenh mo diem vao map=" + s.mapId);
            } catch (Throwable t) {
                HsoLog.e("PHO BAN entry action: " + t);
            }
        }
        return true;
    }

    /** Trong pho ban: giu gan cuc da, chi danh quai trong ban kinh bao ve (khong duoi xa). */
    private static boolean tickInstance(HsoState s, long now) {
        if (anchorX < 0 || anchorY < 0) findAnchor();
        int ax = anchorX < 0 ? s.x : anchorX;
        int ay = anchorY < 0 ? s.y : anchorY;
        int dSelf = HsoAdapter.dist(s.x, s.y, ax, ay);
        bj target = nearestInstanceTarget(s);
        if (target != null) {
            lastTarget = target.cP;
            int d = HsoAdapter.dist(s.x, s.y, target.bg, target.bh);
            if (d > ATTACK_DIST && now - lastMove >= MOVE_RETRY) {
                lastMove = now;
                // Diem den = vi tri quai, nhung KEP trong ban kinh STAY_MAX quanh cuc da
                // (duoi quai nhung khong bo cuc da di qua xa).
                int destX = target.bg;
                int destY = target.bh;
                int dA = HsoAdapter.dist(ax, ay, destX, destY);
                if (dA > STAY_MAX) {
                    destX = ax + (destX - ax) * STAY_MAX / dA;
                    destY = ay + (destY - ay) * STAY_MAX / dA;
                }
                ADAPTER.moveTo(destX, destY);
            }
            HsoCombat.tick(s, now);
            return true;
        }
        // Khong co quai gan -> ve sat cuc da cho.
        if (dSelf > STAY_MIN && now - lastMove >= MOVE_RETRY) {
            lastMove = now;
            ADAPTER.moveTo(ax, ay);
        }
        if (now - lastNotice > 8000L) {
            lastNotice = now;
            HsoLog.i("PHO BAN: giu cuc da, cho quai toi");
        }
        if (now - lastDump > 5000L) {
            lastDump = now;
            dumpAround(s, ax, ay);
        }
        return true;
    }

    /** Dump cac object quanh cuc da de chan doan vi sao loc quai. */
    private static void dumpAround(HsoState s, int ax, int ay) {
        try {
            t all = cy.k;
            StringBuffer sb = new StringBuffer();
            sb.append("PHO BAN dump: me=(").append(s.x).append(',').append(s.y)
              .append(") anchor=(").append(ax).append(',').append(ay).append(')');
            for (int i = 0; all != null && i < all.a() && i < 16; ++i) {
                Object o = all.a(i);
                if (!(o instanceof bj)) continue;
                bj b = (bj)o;
                sb.append(" [").append(b.getClass().getName()).append(" cP=").append(b.cP)
                  .append(" cQ=").append(b.cQ).append(" db=").append(b.db).append(" hp=").append(b.bD)
                  .append(" dA=").append(HsoAdapter.dist(ax, ay, b.bg, b.bh))
                  .append(" dMe=").append(HsoAdapter.dist(s.x, s.y, b.bg, b.bh))
                  .append(" \"").append(b.cX).append("\"]");
            }
            HsoLog.i(sb.toString());
        } catch (Throwable t) {
            HsoLog.e("PHO BAN dump: " + t);
        }
    }

    /** Nho diem farm hien tai de quay ve sau khi xong pho ban. */
    private static void captureFarm(HsoState s) {
        captured = true;
        HsoSpot sp = HsoAutoFarm.spot;
        if (sp != null) {
            savedSpot = new HsoSpot(sp.mapId, sp.x, sp.y, sp.channel);
            savedFarmMap = sp.mapId;
        } else {
            savedSpot = null;
            savedFarmMap = s.mapId;
        }
        HsoLog.i("PHO BAN: nho farm map=" + savedFarmMap
                + " (" + HsoMapGraph.name(savedFarmMap) + ")");
    }

    /** Xong pho ban: khoi phuc diem farm, tra quyen cho goback, tat che do (1 lan). */
    private static void finishRun(HsoState s) {
        HsoAutoFarm.goMapTarget = -1;
        HsoAutoFarm.goMapHold = false;
        if (savedSpot != null) {
            HsoAutoFarm.spot = new HsoSpot(savedSpot.mapId, savedSpot.x, savedSpot.y, savedSpot.channel);
            HsoLog.i("PHO BAN: xong -> ve farm map=" + savedSpot.mapId
                    + " (" + HsoMapGraph.name(savedSpot.mapId) + ")");
        } else {
            HsoLog.i("PHO BAN: xong (khong co diem farm)");
        }
        setMode(OFF);
    }

    private static by findCommander() {
        try {
            t all = cy.k;
            for (int i = 0; all != null && i < all.a(); ++i) {
                Object o = all.a(i);
                if (!(o instanceof by)) continue;
                by npc = (by)o;
                String name = normalize(npc.cX);
                if (name.indexOf("pho chi huy") >= 0 || name.indexOf("chi huy") >= 0) return npc;
            }
        } catch (Throwable t) { HsoLog.e("PHO BAN find commander: " + t); }
        return null;
    }

    private static Entry entryForMap(int map) {
        if (map == 1) return new Entry(615, 528, 50, true);
        if (map == 33) return new Entry(0, 608, 50, false);
        if (map == 34) return new Entry(584, 456, 50, true);
        if (map == 67) return new Entry(0, 312, 50, false);
        if (map == 69) return new Entry(396, 306, 50, true);
        // DAO map 93 is absent from this HSO build's 0..91 map graph.
        return null;
    }

    private static boolean handleEntryDialog(long now) {
        try {
            dz dialog = dungeonDialog();
            if (dialog == null) return false;
            String low = normalize(dialogText(dialog));
            boolean dungeonPrompt = low.indexOf("nga tu tu than") >= 0 || low.indexOf("phi: 5 ngoc") >= 0
                    || (low.indexOf("pho ban") >= 0 && low.indexOf("ngoc") >= 0)
                    || (low.indexOf("vao") >= 0 && low.indexOf("pho ban") >= 0);
            if (!dungeonPrompt) return false;
            if (mode == FREE && low.indexOf("phi: 5 ngoc") >= 0) {
                setMode(OFF);
                HsoLog.i("PHO BAN: mode Free nhung dialog bao phi ngoc; da dung de tranh tru ngoc");
                return true;
            }
            if (now - lastAction < ACTION_DELAY) return true;
            eo action = pickAccept(dialog);
            if (action == null) {
                if (!low.equals(lastDialog)) {
                    lastDialog = low;
                    lastAction = now;
                    gr.a().c((short)0, (byte)5, (byte)1);
                    HsoLog.i("PHO BAN: khong thay nut, gui packet -32 xac nhan cua vao");
                }
                return true;
            }
            String sig = low + "#" + action.f + ":" + action.g;
            if (!sig.equals(lastDialog)) {
                lastDialog = sig;
                lastAction = now;
                // Bam dung nhu nguoi choi: eo.a() dispatch handler cua nut dialog.
                HsoLog.i("PHO BAN: bam nut \"" + action.a + "\" de vao cua");
                action.a();
            }
            return true;
        } catch (Throwable t) {
            HsoLog.e("PHO BAN dialog: " + t);
            return false;
        }
    }

    private static dz dungeonDialog() {
        if (er.x instanceof dz) return (dz)er.x;
        if (er.y instanceof dz) return (dz)er.y;
        return null;
    }

    private static String dialogText(dz dialog) {
        StringBuffer text = new StringBuffer();
        if (dialog.A != null) {
            for (int i = 0; i < dialog.A.length; ++i) {
                if (dialog.A[i] != null) text.append(dialog.A[i]).append(' ');
            }
        }
        appendText(text, dialog.b);
        appendText(text, dialog.c);
        appendText(text, dialog.d);
        return text.toString();
    }

    private static void appendText(StringBuffer b, String s) {
        if (s != null && s.length() > 0) b.append(s).append(' ');
    }

    /** Chon nut dong y/vao/ok; bo qua nut dong/huy. Tra ve null neu khong co nut nao. */
    private static eo pickAccept(dz dialog) {
        eo first = null;
        if (dialog.Q != null) {
            for (int i = 0; i < dialog.Q.a(); ++i) {
                Object o = dialog.Q.a(i);
                if (!(o instanceof eo)) continue;
                eo action = (eo)o;
                if (isClose(action)) continue;
                if (isAccept(action)) return action;
                if (first == null) first = action;
            }
        }
        if (first != null) return first;
        eo[] singles = new eo[]{dialog.R, dialog.S, dialog.T, dialog.U};
        for (int i = 0; i < singles.length; ++i) {
            eo action = singles[i];
            if (action == null || isClose(action)) continue;
            if (isAccept(action)) return action;
            if (first == null) first = action;
        }
        return first;
    }

    private static boolean isAccept(eo action) {
        String label = normalize(action.a);
        return label.indexOf("dong y") >= 0 || label.indexOf("don y") >= 0
                || label.indexOf("chap nhan") >= 0 || label.indexOf("xac nhan") >= 0
                || label.indexOf("vao") >= 0 || label.indexOf("ok") >= 0
                || label.indexOf("yes") >= 0 || label.indexOf("tiep tuc") >= 0;
    }

    private static boolean isClose(eo action) {
        String label = normalize(action.a);
        if (label.length() == 0) return false;
        if (label.indexOf("huy") >= 0 || label.indexOf("thoat") >= 0
                || label.indexOf("cancel") >= 0 || label.indexOf("khong") >= 0
                || label.equals("no")) {
            return true;
        }
        // "dong" (dong cua) nhung KHONG phai "dong y".
        return label.indexOf("dong") >= 0 && label.indexOf("dong y") < 0;
    }

    private static bj nearestInstanceTarget(HsoState s) {
        t all = cy.k;
        if (all == null) return null;
        if (anchorX < 0 || anchorY < 0) {
            for (int i = 0; i < all.a(); ++i) {
                Object o = all.a(i);
                if (o instanceof bj) {
                    bj b = (bj)o;
                    if (isAnchorName(b.cX)) {
                        anchorX = b.bg; anchorY = b.bh;
                        HsoLog.i("PHO BAN: anchor thien thach=" + anchorX + "," + anchorY);
                        break;
                    }
                }
            }
        }
        int ax = anchorX < 0 ? s.x : anchorX;
        int ay = anchorY < 0 ? s.y : anchorY;
        bj best = null;
        int bestD = Integer.MAX_VALUE;
        for (int i = 0; i < all.a(); ++i) {
            Object o = all.a(i);
            if (!(o instanceof bj)) continue;   // quai pho ban la 'bt', khong phai 'bi'
            bj b = (bj)o;
            if (b.dg || b.cQ != 1 || b.db == 4 || b.bD <= 0) continue;
            int dA = HsoAdapter.dist(ax, ay, b.bg, b.bh);
            // Chi quai trong ban kinh quanh cuc da (dang de doa no).
            if (dA > GUARD_R) continue;
            // Uu tien con GAN CUC DA nhat (de doa nhat).
            if (dA < bestD) { bestD = dA; best = b; }
        }
        return best;
    }

    private static void findAnchor() {
        try {
            t all = cy.k;
            for (int i = 0; all != null && i < all.a(); ++i) {
                Object o = all.a(i);
                if (o instanceof bj) {
                    bj b = (bj)o;
                    if (isAnchorName(b.cX)) {
                        anchorX = b.bg; anchorY = b.bh;
                        HsoLog.i("PHO BAN: anchor thien thach=" + anchorX + "," + anchorY);
                        return;
                    }
                }
            }
        } catch (Throwable t) { HsoLog.e("PHO BAN find anchor: " + t); }
    }

    /** Ten moc can bao ve trong pho ban (Thien thach / cuc da). */
    private static boolean isAnchorName(String name) {
        String n = normalize(name);
        return n.indexOf("thien thach") >= 0 || n.indexOf("cuc da") >= 0
                || n.indexOf("da bao ve") >= 0 || n.indexOf("thach") >= 0
                || n.indexOf("thien thach") >= 0;
    }

    private static String normalize(String value) {
        if (value == null) return "";
        String s = value.toLowerCase();
        String from = "áàảãạăắằẳẵặâấầẩẫậđéèẻẽẹêếềểễệíìỉĩịóòỏõọôốồổỗộơớờởỡợúùủũụưứừửữựýỳỷỹỵ";
        String to   = "aaaaaaaaaaaaaaaaadeeeeeeeeeeeiiiiiooooooooooooooooouuuuuuuuuuuyyyyy";
        for (int i = 0; i < from.length() && i < to.length(); ++i) s = s.replace(from.charAt(i), to.charAt(i));
        return s;
    }

    private static final class Entry {
        final int x, y, radius;
        final boolean packetEntry;
        Entry(int x, int y, int radius, boolean packetEntry) {
            this.x = x; this.y = y; this.radius = radius; this.packetEntry = packetEntry;
        }
    }
}
