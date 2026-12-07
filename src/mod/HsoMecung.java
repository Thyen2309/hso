/**
 * Auto Me Cung (maze 105..115 / 108), ported from DAO_HSO_COMPAT MECUNG.java
 * va doi chieu API cua client HSO:
 *
 *   - di chuyen: HsoAdapter.moveTo(x,y)  (MapNe.goToMC / goTo)
 *   - dung item : gr.a().e((short)id)     (cE.gI().e)  -> binh phuong 241
 *   - lenh NPC  : gr.a().b((short)-87,(byte)0,(byte)0)  (cE.gI().b) khi ra map 108
 *   - quai/doi tuong theo template: bi.y  (qA.ct)
 *
 * Bat/tat bang menu "Auto Me Cung". Khi bat, mod uu tien dieu khien luong
 * di chuyen (giong Pho Ban) de Goback/Auto NV khong keo lech.
 */
public final class HsoMecung {
    /** Cong tac menu. */
    public static boolean enabled = false;

    private static final HsoAdapter ADAPTER = new HsoAdapter();
    private static final long MOVE_GAP = 1200L;
    private static final long ITEM_GAP = 1500L;
    private static final long ACTION_GAP = 1500L;

    private static int lastMap = -1;
    private static long lastMove;
    private static long lastItem;
    private static long lastAction;
    private static long lastLog;

    private static int use241Count;
    private static boolean foundMap108;
    private static long lastUse241;

    private static int cuaDangThu109;
    private static boolean daChonCua109;
    private static int cuaDangDi109;
    private static int cuaDangThu112;
    private static boolean daChonCua112;
    private static int cuaDangDi112;

    private HsoMecung() {
    }

    public static boolean isActive() {
        return enabled;
    }

    public static void reset() {
        lastMap = -1;
        lastMove = lastItem = lastAction = 0L;
        use241Count = 0;
        foundMap108 = false;
        lastUse241 = 0L;
        resetThuTam();
        resetThu();
    }

    /**
     * Goi moi frame tu HsoAutoFarm.tick().
     * Tra ve true khi Me Cung dang bat (giu quyen dieu khien di chuyen).
     */
    public static boolean tick(HsoState s, long now) {
        if (!enabled || s == null || s.loading) {
            return false;
        }
        if (s.isDead) {
            if (now - lastLog > 8000L) {
                lastLog = now;
                HsoLog.i("ME CUNG: tam cho hoi sinh");
            }
            return true;
        }
        int map = s.mapId;
        if (map != lastMap) {
            lastMap = map;
            HsoLog.i("ME CUNG: map=" + map + " (" + HsoMapGraph.name(map) + ")");
            if (map != 109) {
                daChonCua109 = false;
                cuaDangDi109 = 0;
            }
            if (map != 112) {
                daChonCua112 = false;
                cuaDangDi112 = 0;
            }
        }

        if (map == 108) {
            foundMap108 = true;
            goTo(501, 598, now);
            if (now - lastAction >= ACTION_GAP) {
                lastAction = now;
                sendNpcCommand((short)-87);
            }
            return true;
        }

        switch (map) {
            case 1:
            case 33:
            case 67:
            case 93:
                useItem241(now);
                resetThuTam();
                break;
            case 105:
                goTo(468, 4, now);
                break;
            case 106:
                goToTarget(2, 760, 360, now);
                break;
            case 107:
                goTo(832, 352, now);
                break;
            case 109:
                thuCua109(now);
                break;
            case 110:
                goTo(832, 352, now);
                break;
            case 111:
                goTo(836, 348, now);
                break;
            case 112:
                thuCua112(now);
                break;
            case 113:
                goTo(92, 832, now);
                break;
            case 114:
                goTo(825, 348, now);
                break;
            case 115:
                goTo(92, 836, now);
                break;
            default:
                if (now - lastLog > 10000L) {
                    lastLog = now;
                    HsoLog.i("ME CUNG: map " + map + " chua ho tro; dung cho");
                }
                break;
        }
        return true;
    }

    // ------------------------------------------------------------ entry item

    private static void useItem241(long now) {
        if (now - lastUse241 < ITEM_GAP) {
            return;
        }
        lastUse241 = now;
        try {
            gr.a().e((short)241);
            ++use241Count;
            HsoLog.i("ME CUNG: dung sao thanh 241 lan " + use241Count + "/4");
        } catch (Throwable t) {
            HsoLog.e("ME CUNG: dung item 241: " + t);
            return;
        }
        if (use241Count >= 4) {
            if (!foundMap108) {
                if (lastMap == 112) {
                    cuaDangDi112 = cuaDangDi112 == 1 ? 2 : 1;
                    HsoLog.i("ME CUNG: 4 lan khong ra 108 -> doi cua 112 = " + cuaDangDi112);
                }
            } else {
                HsoLog.i("ME CUNG: da ra 108, giu nguyen cua hien tai");
            }
            use241Count = 0;
            foundMap108 = false;
        }
    }

    // ------------------------------------------------------------ doors

    private static void thuCua109(long now) {
        if (!daChonCua109) {
            if (++cuaDangThu109 > 2) {
                cuaDangThu109 = 1;
            }
            cuaDangDi109 = cuaDangThu109;
            daChonCua109 = true;
            HsoLog.i("ME CUNG: thu cua " + cuaDangDi109 + " map 109");
        }
        if (cuaDangDi109 == 1) {
            goToTarget(3, 396, 704, now); // xuong
        } else {
            goToTarget(1, 1, 381, now);   // trai
        }
    }

    private static void thuCua112(long now) {
        if (!daChonCua112) {
            if (++cuaDangThu112 > 2) {
                HsoLog.i("ME CUNG: thu het cua map 112 -> reset tim lai");
                resetThu();
                return;
            }
            cuaDangDi112 = cuaDangThu112;
            daChonCua112 = true;
            HsoLog.i("ME CUNG: thu cua " + cuaDangDi112 + " map 112");
        }
        if (cuaDangDi112 == 1) {
            goTo(92, 832, now);
        } else {
            goTo(381, 0, now);
        }
    }

    private static void resetThu() {
        cuaDangThu109 = 0;
        daChonCua109 = false;
        cuaDangDi109 = 0;
        cuaDangThu112 = 0;
        daChonCua112 = false;
        cuaDangDi112 = 0;
        use241Count = 0;
        foundMap108 = false;
        lastUse241 = 0L;
        HsoLog.i("ME CUNG: reset toan bo du lieu cua/241");
    }

    private static void resetThuTam() {
        cuaDangThu109 = 0;
        daChonCua109 = false;
        cuaDangDi109 = 0;
        cuaDangThu112 = 0;
        daChonCua112 = false;
        cuaDangDi112 = 0;
    }

    // ------------------------------------------------------------ movement

    private static void goTo(int x, int y, long now) {
        cm me = cy.g;
        if (me == null) {
            return;
        }
        if (HsoAdapter.dist(me.bg, me.bh, x, y) <= 8) {
            return;
        }
        if (now - lastMove < MOVE_GAP) {
            return;
        }
        lastMove = now;
        if (!ADAPTER.moveTo(x, y)) {
            if (now - lastLog > 5000L) {
                lastLog = now;
                HsoLog.i("ME CUNG: chua co duong toi (" + x + "," + y + ")");
            }
        }
    }

    /** Tim doi tuong/quai theo template (bi.y), uu tien lai gan; toi gan thi danh. */
    private static void goToTarget(int template, int fallbackX, int fallbackY, long now) {
        cm me = cy.g;
        t all = cy.k;
        if (me == null || all == null) {
            return;
        }
        bj target = null;
        int minD = 99999;
        for (int i = 0; i < all.a(); ++i) {
            Object o = all.a(i);
            if (!(o instanceof bi)) {
                continue;
            }
            bi m = (bi)o;
            if (m.y != template || m.bD <= 0 || m.db == 4) {
                continue;
            }
            int d = HsoAdapter.dist(me.bg, me.bh, m.bg, m.bh);
            if (d < minD) {
                minD = d;
                target = m;
            }
        }
        if (target == null) {
            ADAPTER.stopMoving();
            goTo(fallbackX, fallbackY, now);
            return;
        }
        if (minD > 150) {
            goTo(target.bg, target.bh, now);
        } else {
            ADAPTER.stopMoving();
            cy.i = target; // HsoCombat (tan cong dac biet) se danh muc tieu nay
        }
    }

    private static void sendNpcCommand(short id) {
        try {
            gr.a().b(id, (byte)0, (byte)0);
            HsoLog.i("ME CUNG: gui lenh NPC " + id);
        } catch (Throwable t) {
            HsoLog.e("ME CUNG: lenh NPC " + id + ": " + t);
        }
    }
}
