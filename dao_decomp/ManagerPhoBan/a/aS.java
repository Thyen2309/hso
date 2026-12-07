/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.AUTO;
import a.ManagerAttack;
import a.MapNe;
import a.cE;
import a.cI;
import a.cR;
import a.cT;
import a.dw;
import a.qA;

public class aS {
    public static boolean isPhoBan = false;
    public static int xPoint = -1;
    public static int yPoint = -1;
    public static boolean start = false;
    public static boolean isNgoc = false;
    public static boolean isFree = false;
    public static boolean isFreeNgoc = false;
    private static long fullBagDetectedTime = 0L;

    public static void update() {
        try {
            if (isPhoBan && cT.ai % 30 == 0) {
                aS.timPhochihuy();
            }
            if (cT.p.d != 48) {
                start = true;
            }
            if (!isPhoBan || cT.p.d != 48) {
                return;
            }
            if (start) {
                cI.ThongBao("\u0110\u00e3 V\u00e0o Ph\u00f3 B\u1ea3n V\u00e0 B\u1eaft \u0110\u1ea7u Th\u1ef1c Thi", 4);
                start = false;
            }
            if (cT.ai % 30 == 0) {
                aS.targetPhoBan();
            }
        }
        catch (Exception var1) {
            dw.a("L\u1ed7i Update Manager Ph\u00f3 B\u1ea3n");
        }
    }

    public static void timPhochihuy() {
        if (isPhoBan && isFreeNgoc && cT.ai % 30 == 0) {
            if (cT.p.d != 1 && cT.p.d != 33 && cT.p.d != 34 && cT.p.d != 48 && cT.p.d != 67 && cT.p.d != 69 && cT.p.d != 93) {
                long now = System.currentTimeMillis();
                if (fullBagDetectedTime == 0L) {
                    fullBagDetectedTime = now;
                    AUTO.thongBaoSuDungAuto("Map hi\u1ec7n t\u1ea1i kh\u00f4ng t\u00ecm th\u1ea5y NPC Ph\u00f3 ch\u1ec9 huy! 5s n\u1eefa s\u1ebd d\u00f9ng b\u00f9a v\u1ec1 l\u00e0ng (n\u1ebfu c\u00f2n B\u00f9a) v\u00e0 \u0111i t\u00ecm NPC Ph\u00f3 ch\u1ec9 huy.");
                }
                if (now - fullBagDetectedTime >= 5000L) {
                    AUTO.useItem(142);
                    fullBagDetectedTime = 0L;
                }
            } else {
                fullBagDetectedTime = 0L;
            }
            if (cT.q()) {
                if (cT.p.d == 1) {
                    aS.ditoitoado(615, 528, 50);
                    cE.gI().b((short)-37, (byte)0, (byte)0);
                } else if (cT.p.d == 33) {
                    aS.ditoitoado(0, 608, 50);
                } else if (cT.p.d == 34) {
                    aS.ditoitoado(584, 456, 50);
                    cE.gI().b((short)-37, (byte)0, (byte)0);
                } else if (cT.p.d == 67) {
                    aS.ditoitoado(0, 312, 50);
                } else if (cT.p.d == 69) {
                    aS.ditoitoado(396, 306, 50);
                    cE.gI().b((short)-37, (byte)0, (byte)0);
                } else if (cT.p.d == 93) {
                    aS.ditoitoado(554, 528, 50);
                    cE.gI().b((short)-37, (byte)0, (byte)0);
                }
            }
        }
        if (isPhoBan && isNgoc && cT.ai % 30 == 0) {
            if (cT.p.d != 1 && cT.p.d != 33 && cT.p.d != 34 && cT.p.d != 48 && cT.p.d != 67 && cT.p.d != 69 && cT.p.d != 93) {
                long nowx = System.currentTimeMillis();
                if (fullBagDetectedTime == 0L) {
                    fullBagDetectedTime = nowx;
                    AUTO.thongBaoSuDungAuto("Map hi\u1ec7n t\u1ea1i kh\u00f4ng t\u00ecm th\u1ea5y NPC Ph\u00f3 ch\u1ec9 huy! 5s n\u1eefa s\u1ebd d\u00f9ng b\u00f9a v\u1ec1 l\u00e0ng (n\u1ebfu c\u00f2n B\u00f9a) v\u00e0 \u0111i t\u00ecm NPC Ph\u00f3 ch\u1ec9 huy.");
                }
                if (nowx - fullBagDetectedTime >= 5000L) {
                    AUTO.useItem(142);
                    fullBagDetectedTime = 0L;
                }
            } else {
                fullBagDetectedTime = 0L;
            }
            if (cT.q()) {
                if (cT.p.d == 1) {
                    aS.ditoitoado(615, 528, 50);
                    cE.gI().b((short)-37, (byte)0, (byte)0);
                } else if (cT.p.d == 33) {
                    aS.ditoitoado(0, 608, 50);
                } else if (cT.p.d == 34) {
                    aS.ditoitoado(584, 456, 50);
                    cE.gI().b((short)-37, (byte)0, (byte)0);
                } else if (cT.p.d == 67) {
                    aS.ditoitoado(0, 312, 50);
                } else if (cT.p.d == 69) {
                    aS.ditoitoado(396, 306, 50);
                    cE.gI().b((short)-37, (byte)0, (byte)0);
                } else if (cT.p.d == 93) {
                    aS.ditoitoado(554, 528, 50);
                    cE.gI().b((short)-37, (byte)0, (byte)0);
                }
            }
        }
        if (isPhoBan && isFree && cT.ai % 30 == 0) {
            if (cT.p.d != 1 && cT.p.d != 33 && cT.p.d != 34 && cT.p.d != 48 && cT.p.d != 67 && cT.p.d != 69 && cT.p.d != 93) {
                long nowxx = System.currentTimeMillis();
                if (fullBagDetectedTime == 0L) {
                    fullBagDetectedTime = nowxx;
                    AUTO.thongBaoSuDungAuto("Map hi\u1ec7n t\u1ea1i kh\u00f4ng t\u00ecm th\u1ea5y NPC Ph\u00f3 ch\u1ec9 huy! 5s n\u1eefa s\u1ebd d\u00f9ng b\u00f9a v\u1ec1 l\u00e0ng (n\u1ebfu c\u00f2n B\u00f9a) v\u00e0 \u0111i t\u00ecm NPC Ph\u00f3 ch\u1ec9 huy.");
                }
                if (nowxx - fullBagDetectedTime >= 5000L) {
                    AUTO.useItem(142);
                    fullBagDetectedTime = 0L;
                }
            } else {
                fullBagDetectedTime = 0L;
            }
            if (cT.q()) {
                if (cT.p.d == 1) {
                    aS.ditoitoado(615, 528, 50);
                    cE.gI().b((short)-37, (byte)0, (byte)0);
                } else if (cT.p.d == 33) {
                    aS.ditoitoado(0, 608, 50);
                } else if (cT.p.d == 34) {
                    aS.ditoitoado(584, 456, 50);
                    cE.gI().b((short)-37, (byte)0, (byte)0);
                } else if (cT.p.d == 67) {
                    aS.ditoitoado(0, 312, 50);
                } else if (cT.p.d == 69) {
                    aS.ditoitoado(396, 306, 50);
                    cE.gI().b((short)-37, (byte)0, (byte)0);
                } else if (cT.p.d == 93) {
                    aS.ditoitoado(554, 528, 50);
                    cE.gI().b((short)-37, (byte)0, (byte)0);
                }
            }
        }
    }

    public static void targetPhoBan() {
        ManagerAttack.quaiThuong = true;
        ManagerAttack.nhieuQuai = false;
        ManagerAttack.chiMot = false;
        if (!ManagerAttack.isAutoFirePro) {
            ManagerAttack.isAutoFirePro = true;
        }
        if (xPoint < 0 && yPoint < 0) {
            for (int i = 0; i < cR.i.c(); ++i) {
                qA obj = (qA)cR.i.a(i);
                if (!obj.cB.equals("Thi\u00ean th\u1ea1ch")) continue;
                xPoint = obj.x;
                yPoint = obj.y;
            }
        }
        int dis = 99999;
        qA target = null;
        for (int ix = 0; ix < cR.i.c(); ++ix) {
            qA obj = (qA)cR.i.a(ix);
            if (qA.c(xPoint, yPoint, obj.x, obj.y) >= dis || obj.cu != 1 || obj.cF == 4) continue;
            dis = qA.c(xPoint, yPoint, obj.x, obj.y);
            target = obj;
        }
        if (target != null && qA.c(target.x, target.y, cR.f.x, cR.f.y) > 150) {
            MapNe.goTo(target.x, target.y, 200);
            cI.ThongBao("\u0110\u1ed5i M\u1ee5c Ti\u00eau: " + target.cB, 2);
        }
    }

    public static void ditoitoado(int x2, int y2, int len) {
        int distance;
        if (cR.f != null && cR.f != null && (distance = qA.c(cR.f.x, cR.f.y, x2, y2)) > len) {
            MapNe.goTo(x2, y2, len);
            cI.ThongBao("\u0110ang di chuy\u1ec3n t\u1edbi t\u1ecda \u0111\u1ed9: (" + x2 + ", " + y2 + ")", 2);
        }
    }
}
