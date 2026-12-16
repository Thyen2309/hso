/**
 * Di thuyen bang NPC "Mr Haku": tu di toi NPC roi xac nhan diem den.
 *   - Cua Bien (map 19)      -> Thanh pho cang (map 67): NPC id -54
 *   - Thanh pho cang (map 67) -> Cua Bien (map 19):     NPC id -71
 *
 * Day la loai "canh di bang NPC" (khong phai cong map): HsoMapGraph danh dau
 * BOAT[19][67] va BOAT[67][19] de nextHop biet duong; phan di chuyen/click thi
 * HsoBoat lo.
 */
public final class HsoBoat {
    public static final int MAP_A = 19; // Cua Bien
    public static final int MAP_B = 67; // Thanh pho cang
    private static final String NPC_KEY = "haku";
    private static int npcIdA = -54; // Mr Haku o Cua Bien
    private static int npcIdB = -71; // Mr Haku o Thanh pho cang
    private static long lastAct;
    private static long lastLog;
    private static String lastMenuSig;
    private static int clickTries;

    private HsoBoat() {
    }

    /** nextHop tu map hien tai la di thuyen (19 <-> 67)? */
    public static boolean needed(HsoState s, int nextHop) {
        return (s.mapId == MAP_A && nextHop == MAP_B)
                || (s.mapId == MAP_B && nextHop == MAP_A);
    }

    /** Goi moi tick khi can di thuyen. Tra ve true neu dang xu ly. */
    public static boolean tick(HsoState s, long now) {
        try {
            int dest = s.mapId == MAP_A ? MAP_B : MAP_A;
            // Hop thoai xac nhan (dz) co the hien sau khi chon diem den.
            if (er.y instanceof dz) {
                if (now - lastAct > 500L) {
                    lastAct = now;
                    HsoLog.i("Boat: xac nhan hop thoai di thuyen -> " + dest);
                    ((dz)er.y).b(2, -1);
                }
                return true;
            }
            // Menu NPC dang mo -> bam diem den / dong y.
            if (er.t != null && er.t.a && er.t.b != null && er.t.b.a() > 0) {
                return clickDestination(dest, now);
            }
            int idx = findBoatNpc(s);
            if (idx < 0) {
                if (now - lastLog > 8000L) {
                    lastLog = now;
                    HsoLog.i("Boat: khong thay NPC thuyen o map " + s.mapId);
                }
                return false;
            }
            int bx = s.npcX[idx];
            int by = s.npcY[idx];
            if (HsoAdapter.dist(s.x, s.y, bx, by) > 40) {
                HsoAutoFarm.questMoveTo(bx, by);
                return true;
            }
            HsoAutoFarm.stopMove();
            if (now - lastAct > 2500L) {
                lastAct = now;
                clickTries = 0;
                HsoLog.i("Boat: bam NPC thuyen id=" + s.npcId[idx]);
                HsoAutoFarm.talkNpcObj(s.npcId[idx]);
            }
            return true;
        } catch (Throwable t) {
            HsoLog.e("Boat: " + t);
            return false;
        }
    }

    /** Tim NPC thuyen tren map hien tai: uu tien theo id, roi theo ten "haku". */
    private static int findBoatNpc(HsoState s) {
        int want = s.mapId == MAP_A ? npcIdA : npcIdB;
        for (int i = 0; i < s.npcCount; ++i) {
            if (s.npcId[i] == want) {
                return i;
            }
        }
        for (int i = 0; i < s.npcCount; ++i) {
            String nm = s.npcName[i];
            if (nm != null && nm.toLowerCase().indexOf(NPC_KEY) >= 0) {
                if (s.mapId == MAP_A) {
                    npcIdA = s.npcId[i];
                } else {
                    npcIdB = s.npcId[i];
                }
                HsoLog.i("Boat: tim thay NPC \"" + nm + "\" id=" + s.npcId[i]
                        + " o map " + s.mapId);
                return i;
            }
        }
        return -1;
    }

    private static boolean clickDestination(int dest, long now) {
        t items = er.t.b;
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
            HsoLog.i("Boat menu (dest=" + dest + "):" + sig);
        }
        // Bo qua menu cua chinh mod HSO (khong phai menu NPC thuyen).
        String low0 = sig.toLowerCase();
        if (low0.indexOf("goback") >= 0 || low0.indexOf("gomap") >= 0
                || low0.indexOf("xem log") >= 0 || low0.indexOf("auto nhi") >= 0
                || low0.indexOf("auto nv") >= 0 || low0.indexOf("tu danh") >= 0
                || low0.indexOf("luu diem") >= 0 || low0.indexOf("auto pet") >= 0) {
            return true;
        }
        if (now - lastAct < 1200L) {
            return true;
        }
        // Uu tien muc chua TEN map dich ("Thanh pho cang" / "Cua Bien"), roi "dong y".
        String nameKey = dest == MAP_B ? "c\u1ea3ng" : "c\u1eeda bi\u1ec3n";
        int pick = -1;
        int affirm = -1;
        for (int i = 0; i < n; ++i) {
            Object o = items.a(i);
            if (!(o instanceof eo)) {
                continue;
            }
            String low = labelOf((eo)o).toLowerCase();
            if (pick < 0 && low.indexOf(nameKey) >= 0) {
                pick = i;
            }
            if (affirm < 0 && (low.indexOf("\u0111\u1ed3ng \u00fd") >= 0
                    || low.indexOf("dong y") >= 0)) {
                affirm = i;
            }
        }
        if (pick < 0) {
            pick = affirm;
        }
        if (pick < 0) {
            pick = 0; // menu don gian: bam muc dau
        }
        if (clickTries > 6) {
            return true;
        }
        ++clickTries;
        lastAct = now;
        Object o = items.a(pick);
        HsoLog.i("Boat: bam \"" + labelOf((eo)o) + "\"");
        ((eo)o).a();
        return true;
    }

    private static String labelOf(eo it) {
        String s = it.a == null ? "" : it.a;
        if (it.b != null && it.b.length() > 0) {
            s = s + "|" + it.b;
        }
        return s;
    }
}
