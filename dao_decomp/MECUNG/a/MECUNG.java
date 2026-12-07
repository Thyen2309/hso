/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.AUTO;
import a.LoadMap;
import a.ManagerAttack;
import a.MapNe;
import a.Player;
import a.cE;
import a.cR;
import a.cT;
import a.qA;

public class MECUNG {
    private static int cuaDangThu109 = 0;
    private static boolean daChonCua109 = false;
    private static int cuaDangDi109 = 0;
    private static int cuaDangThu112 = 0;
    private static boolean daChonCua112 = false;
    private static int cuaDangDi112 = 0;
    private static int use241Count = 0;
    private static boolean foundMap108 = false;
    private static long lastUse241Time = 0L;
    private static final long USE241_COOLDOWN = 1500L;

    public static void diChuyen() {
        int map = cT.p.d;
        if (map == 108) {
            foundMap108 = true;
            System.out.println("[MeCung] Ra map 108 \u2192 \u0111\u00e1nh d\u1ea5u foundMap108 = true");
            MapNe.goToMC(501, 598, 0);
            cE.gI().b((short)-87, (byte)0, (byte)0);
            return;
        }
        if (map != 109) {
            daChonCua109 = false;
            cuaDangDi109 = 0;
        }
        if (map != 112) {
            daChonCua112 = false;
            cuaDangDi112 = 0;
        }
        switch (map) {
            case 1: 
            case 33: 
            case 67: 
            case 93: {
                MECUNG.useItem241Attempt();
                MECUNG.resetThuTam();
                break;
            }
            case 105: {
                MapNe.goToMC(468, 4, 0);
                break;
            }
            case 106: {
                MECUNG.goToID106phai(2);
                break;
            }
            case 107: {
                MapNe.goToMC(832, 352, 0);
                break;
            }
            case 109: {
                MECUNG.thuCua109();
                break;
            }
            case 110: {
                MapNe.goToMC(832, 352, 0);
                break;
            }
            case 111: {
                MapNe.goToMC(836, 348, 0);
                break;
            }
            case 112: {
                MECUNG.thuCua112();
                break;
            }
            case 113: {
                MapNe.goToMC(92, 832, 0);
                break;
            }
            case 114: {
                MapNe.goToMC(825, 348, 0);
                break;
            }
            case 115: {
                MapNe.goToMC(92, 836, 0);
            }
        }
    }

    private static void useItem241Attempt() {
        long now = System.currentTimeMillis();
        if (now - lastUse241Time < 1500L) {
            return;
        }
        lastUse241Time = now;
        try {
            AUTO.useItem(241);
            System.out.println("[MeCung] S\u00e0i th\u00e0nh c\u00f4ng ID 241 \u2192 l\u1ea7n " + ++use241Count + "/4");
        }
        catch (Exception e) {
            System.out.println("[MeCung] L\u1ed7i khi d\u00f9ng ID 241: " + e.getMessage());
            return;
        }
        if (use241Count >= 4) {
            System.out.println("[MeCung] \u0110\u1ee7 4 l\u1ea7n d\u00f9ng ID 241 \u2192 b\u1eaft \u0111\u1ea7u x\u00e9t \u0111i\u1ec1u ki\u1ec7n...");
            if (!foundMap108) {
                if (cT.p.d == 112) {
                    cuaDangThu112 = cuaDangDi112 = cuaDangDi112 == 1 ? 2 : 1;
                    System.out.println("[MeCung] 4 l\u1ea7n KH\u00d4NG ra 108 \u2192 \u0111\u1ed5i sang ch\u1ea1y LU\u00d4N c\u1eeda " + cuaDangDi112);
                } else {
                    System.out.println("[MeCung] Kh\u00f4ng ra 108 nh\u01b0ng hi\u1ec7n kh\u00f4ng \u1edf map 112 \u2192 kh\u00f4ng \u0111\u1ed5i c\u1eeda.");
                }
            } else {
                System.out.println("[MeCung] C\u00f3 \u00edt nh\u1ea5t 1 l\u1ea7n ra 108 \u2192 gi\u1eef nguy\u00ean c\u1eeda hi\u1ec7n t\u1ea1i.");
            }
            use241Count = 0;
            foundMap108 = false;
            System.out.println("[MeCung] Reset b\u1ed9 \u0111\u1ebfm ID 241 cho chu k\u1ef3 m\u1edbi.");
        }
    }

    private static void thuCua109() {
        if (!daChonCua109) {
            if (++cuaDangThu109 > 2) {
                cuaDangThu109 = 1;
            }
            cuaDangDi109 = cuaDangThu109;
            daChonCua109 = true;
            System.out.println("[MeCung] Th\u1eed c\u1eeda " + cuaDangDi109 + " map 109");
        }
        switch (cuaDangDi109) {
            case 1: {
                MECUNG.goToID109xuong(3);
                break;
            }
            case 2: {
                MECUNG.goToID109trai(1);
            }
        }
    }

    private static void thuCua112() {
        if (!daChonCua112) {
            if (++cuaDangThu112 > 2) {
                System.out.println("[MeCung] Th\u1eed h\u1ebft c\u1eeda map 112 m\u00e0 kh\u00f4ng ra 108 \u2192 reset t\u00ecm l\u1ea1i.");
                MECUNG.resetThu();
                return;
            }
            cuaDangDi112 = cuaDangThu112;
            daChonCua112 = true;
            System.out.println("[MeCung] Th\u1eed c\u1eeda " + cuaDangDi112 + " map 112");
        }
        switch (cuaDangDi112) {
            case 1: {
                MapNe.goToMC(92, 832, 200);
                break;
            }
            case 2: {
                MapNe.goToMC(381, 0, 200);
            }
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
        lastUse241Time = 0L;
        System.out.println("[MeCung] RESET to\u00e0n b\u1ed9 d\u1eef li\u1ec7u th\u1eed c\u1eeda v\u00e0 b\u1ed9 \u0111\u1ebfm 241");
    }

    private static void resetThuTam() {
        cuaDangThu109 = 0;
        daChonCua109 = false;
        cuaDangDi109 = 0;
        cuaDangThu112 = 0;
        daChonCua112 = false;
        cuaDangDi112 = 0;
    }

    public static void goToID106phai(int idDdc) {
        MECUNG.goToTarget(idDdc, 760, 360);
    }

    public static void goToID109xuong(int idDdc) {
        MECUNG.goToTarget(idDdc, 396, 704);
    }

    public static void goToID109trai(int idDdc) {
        MECUNG.goToTarget(idDdc, 1, 381);
    }

    private static void goToTarget(int idDdc, int fallbackX, int fallbackY) {
        try {
            if (cR.f == null || cR.i == null || cR.i.c() == 0) {
                return;
            }
            int minDistance = 9999;
            qA target = null;
            for (int i = 0; i < cR.i.c(); ++i) {
                int distance;
                qA obj = (qA)cR.i.a(i);
                if (obj == null || obj.ct != idDdc || obj.hp <= 0 || (distance = qA.c(cR.f.x, cR.f.y, obj.x, obj.y)) >= minDistance) continue;
                minDistance = distance;
                target = obj;
            }
            if (target != null) {
                if (cR.f.cF != 1 && minDistance > 150) {
                    cR.f.bf = cR.f.x;
                    cR.f.bg = cR.f.y;
                    AUTO.Map = MapNe.findPath(target.x / LoadMap.l, target.y / LoadMap.l, cR.f.x / LoadMap.l, cR.f.y / LoadMap.l, 200);
                    if (AUTO.Map != null && AUTO.Map.length > 200) {
                        AUTO.Map = null;
                    }
                    cR.f.cN = AUTO.Map;
                    Player.O = target.x;
                    Player.P = target.y;
                    Player.Q = 9;
                } else if (minDistance <= 150) {
                    Player.o_();
                    cR.h = target;
                    ManagerAttack.TanCongAnubis();
                }
            } else {
                Player.o_();
                MapNe.goToMC(fallbackX, fallbackY, 0);
            }
        }
        catch (Exception e) {
            System.out.println("[MeCung] L\u1ed7i trong goToTarget: " + e.getMessage());
        }
    }
}
