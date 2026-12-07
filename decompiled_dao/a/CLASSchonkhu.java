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

public class CLASSchonkhu {
    public static boolean isKhuItNguoi = false;
    private static int KhuItNguoi = -1;
    private static int currentKhu = 1;
    private static int maxKhu = 20;
    public static boolean[] daVao;

    public static void GetKhu(String[] object) {
        if (object != null && object.length != 0 && (isKhuItNguoi || !cT.o.a)) {
            int soNguoiItNhat = Integer.MAX_VALUE;
            int khuItNhat = -1;
            for (int i = 0; i < object.length; ++i) {
                int khu;
                String khuStr;
                int soNguoi;
                String soNguoiStr;
                String line = object[i];
                if (line == null || line.indexOf("khu 2") != -1) continue;
                int startIdx = line.indexOf("(");
                int endIdx = line.indexOf(")");
                if (startIdx == -1 || endIdx == -1 || startIdx + 1 >= endIdx || (soNguoiStr = line.substring(startIdx + 1, endIdx).trim()).length() == 0) continue;
                try {
                    soNguoi = Integer.parseInt(soNguoiStr);
                }
                catch (NumberFormatException var14) {
                    continue;
                }
                if (soNguoi >= soNguoiItNhat) continue;
                int khuIdx = -1;
                for (int j2 = startIdx - 1; j2 >= 0; --j2) {
                    if (j2 < 2 || line.charAt(j2 - 2) != 'k' || line.charAt(j2 - 1) != 'h' || line.charAt(j2) != 'u') continue;
                    khuIdx = j2 - 2;
                    break;
                }
                if (khuIdx == -1 || khuIdx + 3 >= startIdx || (khuStr = line.substring(khuIdx + 3, startIdx).trim()).length() == 0) continue;
                try {
                    khu = Integer.parseInt(khuStr);
                }
                catch (NumberFormatException var13) {
                    continue;
                }
                if (khu <= 0) continue;
                soNguoiItNhat = soNguoi;
                khuItNhat = khu;
            }
            if (khuItNhat != -1) {
                KhuItNguoi = khuItNhat;
                cE.gI().d((byte)(KhuItNguoi - 1));
            }
        }
    }

    public static void actionKhuItNguoi() {
        if (KhuItNguoi != LoadMap.b()) {
            Player.o_();
            int n = Integer.MAX_VALUE;
            qA mainObject = null;
            if (cR.i != null && cR.i.c() != 0) {
                for (int i = 0; i < cR.i.c(); ++i) {
                    qA mainObject2 = (qA)cR.i.a(i);
                    if (mainObject2 == null) continue;
                    int n2 = qA.c(cR.f.x, cR.f.y, mainObject2.x, mainObject2.y);
                    if (mainObject2.cB == null || !mainObject2.cB.equals("Khu") || n2 > n) continue;
                    n = n2;
                    mainObject = mainObject2;
                }
                if (cR.f.cF != 1 && n > 50 && mainObject != null) {
                    cR.f.bf = cR.f.x;
                    cR.f.bg = cR.f.y;
                    AUTO.Map = MapNe.findPath(mainObject.x / LoadMap.l, mainObject.y / LoadMap.l, cR.f.x / LoadMap.l, cR.f.y / LoadMap.l, 200);
                    if (AUTO.Map != null && AUTO.Map.length > 200) {
                        AUTO.Map = null;
                    }
                    cR.f.cN = AUTO.Map;
                    cR.f.cI = 0;
                    Player.O = mainObject.x;
                    Player.P = mainObject.y;
                    Player.Q = 9;
                } else if (cR.f.cF == 0 && !cT.o.a && n < 50 && mainObject != null) {
                    cE.gI().getlist_from_npc((byte)mainObject.ct);
                }
            }
        } else {
            ManagerAttack.KiemTraTruocTanCong(KhuItNguoi);
        }
    }

    public static void actionChonKhuDeUp() {
        if (cR.f != null && cR.i != null && cR.i.c() != 0) {
            if (AUTO.Khu != LoadMap.b()) {
                Player.o_();
                int n = Integer.MAX_VALUE;
                qA mainObject = null;
                for (int i = 0; i < cR.i.c(); ++i) {
                    int n2;
                    qA mainObject2 = (qA)cR.i.a(i);
                    if (mainObject2 == null || mainObject2.cB == null || !mainObject2.cB.equals("Khu") || (n2 = qA.c(cR.f.x, cR.f.y, mainObject2.x, mainObject2.y)) >= n) continue;
                    n = n2;
                    mainObject = mainObject2;
                }
                if (cR.f.cF != 1 && mainObject != null && n > 50) {
                    cR.f.bf = cR.f.x;
                    cR.f.bg = cR.f.y;
                    AUTO.Map = MapNe.findPath(mainObject.x / LoadMap.l, mainObject.y / LoadMap.l, cR.f.x / LoadMap.l, cR.f.y / LoadMap.l, 200);
                    if (AUTO.Map != null && AUTO.Map.length > 200) {
                        AUTO.Map = null;
                    }
                    cR.f.cN = AUTO.Map;
                    Player.O = mainObject.x;
                    Player.P = mainObject.y;
                    Player.Q = 9;
                } else if (cR.f.cF == 0 && n < 50) {
                    cE.gI().d((byte)(AUTO.Khu - 1));
                }
            } else {
                ManagerAttack.KiemTraTruocTanCong(AUTO.Khu);
            }
        }
    }

    public static void chonKhuChiDinh() {
        if (cT.p.d == 61 && cR.f != null && cR.i != null && cR.i.c() != 0 && AUTO.KhuCT != LoadMap.b()) {
            Player.o_();
            int n = Integer.MAX_VALUE;
            qA mainObject = null;
            for (int i = 0; i < cR.i.c(); ++i) {
                int n2;
                qA mainObject2 = (qA)cR.i.a(i);
                if (mainObject2 == null || mainObject2.cB == null || !mainObject2.cB.equals("Khu") || (n2 = qA.c(cR.f.x, cR.f.y, mainObject2.x, mainObject2.y)) >= n) continue;
                n = n2;
                mainObject = mainObject2;
            }
            if (cR.f.cF != 1 && mainObject != null && n > 50) {
                cR.f.bf = cR.f.x;
                cR.f.bg = cR.f.y;
                AUTO.Map = MapNe.findPath(mainObject.x / LoadMap.l, mainObject.y / LoadMap.l, cR.f.x / LoadMap.l, cR.f.y / LoadMap.l, 200);
                if (AUTO.Map != null && AUTO.Map.length > 200) {
                    AUTO.Map = null;
                }
                cR.f.cN = AUTO.Map;
                Player.O = mainObject.x;
                Player.P = mainObject.y;
                Player.Q = 9;
            } else if (cR.f.cF == 0 && n < 50) {
                cE.gI().d((byte)(AUTO.KhuCT - 1));
            }
        }
    }

    public static void chonKhuchidinhomnhagio() {
        if (cT.p.d == 56 && cR.f != null && cR.i != null && cR.i.c() != 0 && AUTO.KhuCT != LoadMap.b()) {
            Player.o_();
            int n = Integer.MAX_VALUE;
            qA mainObject = null;
            for (int i = 0; i < cR.i.c(); ++i) {
                int n2;
                qA mainObject2 = (qA)cR.i.a(i);
                if (mainObject2 == null || mainObject2.cB == null || !mainObject2.cB.equals("Khu") || (n2 = qA.c(cR.f.x, cR.f.y, mainObject2.x, mainObject2.y)) >= n) continue;
                n = n2;
                mainObject = mainObject2;
            }
            if (cR.f.cF != 1 && mainObject != null && n > 50) {
                cR.f.bf = cR.f.x;
                cR.f.bg = cR.f.y;
                AUTO.Map = MapNe.findPath(mainObject.x / LoadMap.l, mainObject.y / LoadMap.l, cR.f.x / LoadMap.l, cR.f.y / LoadMap.l, 200);
                if (AUTO.Map != null && AUTO.Map.length > 200) {
                    AUTO.Map = null;
                }
                cR.f.cN = AUTO.Map;
                Player.O = mainObject.x;
                Player.P = mainObject.y;
                Player.Q = 9;
            } else if (cR.f.cF == 0 && n < 50) {
                cE.gI().d((byte)(AUTO.KhuCT - 1));
            }
        }
    }

    public static void chonKhuChidinhomnhaset() {
        if (cT.p.d == 58 && cR.f != null && cR.i != null && cR.i.c() != 0 && AUTO.KhuCT != LoadMap.b()) {
            Player.o_();
            int n = Integer.MAX_VALUE;
            qA mainObject = null;
            for (int i = 0; i < cR.i.c(); ++i) {
                int n2;
                qA mainObject2 = (qA)cR.i.a(i);
                if (mainObject2 == null || mainObject2.cB == null || !mainObject2.cB.equals("Khu") || (n2 = qA.c(cR.f.x, cR.f.y, mainObject2.x, mainObject2.y)) >= n) continue;
                n = n2;
                mainObject = mainObject2;
            }
            if (cR.f.cF != 1 && mainObject != null && n > 50) {
                cR.f.bf = cR.f.x;
                cR.f.bg = cR.f.y;
                AUTO.Map = MapNe.findPath(mainObject.x / LoadMap.l, mainObject.y / LoadMap.l, cR.f.x / LoadMap.l, cR.f.y / LoadMap.l, 200);
                if (AUTO.Map != null && AUTO.Map.length > 200) {
                    AUTO.Map = null;
                }
                cR.f.cN = AUTO.Map;
                Player.O = mainObject.x;
                Player.P = mainObject.y;
                Player.Q = 9;
            } else if (cR.f.cF == 0 && n < 50) {
                cE.gI().d((byte)(AUTO.KhuCT - 1));
            }
        }
    }

    public static void chonKhuChidinhomnhalua() {
        if (cT.p.d == 60 && cR.f != null && cR.i != null && cR.i.c() != 0 && AUTO.KhuCT != LoadMap.b()) {
            Player.o_();
            int n = Integer.MAX_VALUE;
            qA mainObject = null;
            for (int i = 0; i < cR.i.c(); ++i) {
                int n2;
                qA mainObject2 = (qA)cR.i.a(i);
                if (mainObject2 == null || mainObject2.cB == null || !mainObject2.cB.equals("Khu") || (n2 = qA.c(cR.f.x, cR.f.y, mainObject2.x, mainObject2.y)) >= n) continue;
                n = n2;
                mainObject = mainObject2;
            }
            if (cR.f.cF != 1 && mainObject != null && n > 50) {
                cR.f.bf = cR.f.x;
                cR.f.bg = cR.f.y;
                AUTO.Map = MapNe.findPath(mainObject.x / LoadMap.l, mainObject.y / LoadMap.l, cR.f.x / LoadMap.l, cR.f.y / LoadMap.l, 200);
                if (AUTO.Map != null && AUTO.Map.length > 200) {
                    AUTO.Map = null;
                }
                cR.f.cN = AUTO.Map;
                Player.O = mainObject.x;
                Player.P = mainObject.y;
                Player.Q = 9;
            } else if (cR.f.cF == 0 && n < 50) {
                cE.gI().d((byte)(AUTO.KhuCT - 1));
            }
        }
    }

    public static void chonKhuChidinhomnhaanhsang() {
        if (cT.p.d == 54 && cR.f != null && cR.i != null && cR.i.c() != 0 && AUTO.KhuCT != LoadMap.b()) {
            Player.o_();
            int n = Integer.MAX_VALUE;
            qA mainObject = null;
            for (int i = 0; i < cR.i.c(); ++i) {
                int n2;
                qA mainObject2 = (qA)cR.i.a(i);
                if (mainObject2 == null || mainObject2.cB == null || !mainObject2.cB.equals("Khu") || (n2 = qA.c(cR.f.x, cR.f.y, mainObject2.x, mainObject2.y)) >= n) continue;
                n = n2;
                mainObject = mainObject2;
            }
            if (cR.f.cF != 1 && mainObject != null && n > 50) {
                cR.f.bf = cR.f.x;
                cR.f.bg = cR.f.y;
                AUTO.Map = MapNe.findPath(mainObject.x / LoadMap.l, mainObject.y / LoadMap.l, cR.f.x / LoadMap.l, cR.f.y / LoadMap.l, 200);
                if (AUTO.Map != null && AUTO.Map.length > 200) {
                    AUTO.Map = null;
                }
                cR.f.cN = AUTO.Map;
                Player.O = mainObject.x;
                Player.P = mainObject.y;
                Player.Q = 9;
            } else if (cR.f.cF == 0 && n < 50) {
                cE.gI().d((byte)(AUTO.KhuCT - 1));
            }
        }
    }

    public static void chonKhuOmnhagio() {
        if (cT.p.d == 56 && cR.f != null && cR.i != null && cR.i.c() != 0) {
            int i;
            Player.o_();
            int n = Integer.MAX_VALUE;
            qA mainObject = null;
            int khuCount = 0;
            for (i = 0; i < cR.i.c(); ++i) {
                qA mo = (qA)cR.i.a(i);
                if (mo == null || !"Khu".equals(mo.cB)) continue;
                ++khuCount;
                int n2 = qA.c(cR.f.x, cR.f.y, mo.x, mo.y);
                if (n2 >= n) continue;
                n = n2;
                mainObject = mo;
            }
            if (khuCount > 0) {
                maxKhu = khuCount;
                if (daVao == null || daVao.length != maxKhu) {
                    daVao = new boolean[maxKhu];
                }
            }
            if (cR.f.cF != 1 && mainObject != null && n > 50) {
                cR.f.bf = cR.f.x;
                cR.f.bg = cR.f.y;
                AUTO.Map = MapNe.findPath(mainObject.x / LoadMap.l, mainObject.y / LoadMap.l, cR.f.x / LoadMap.l, cR.f.y / LoadMap.l, 200);
                if (AUTO.Map != null && AUTO.Map.length > 200) {
                    AUTO.Map = null;
                }
                cR.f.cN = AUTO.Map;
                Player.O = mainObject.x;
                Player.P = mainObject.y;
                Player.Q = 9;
            } else if (cR.f.cF == 0 && n < 50) {
                if (currentKhu - 1 >= 0 && currentKhu - 1 < maxKhu) {
                    CLASSchonkhu.daVao[CLASSchonkhu.currentKhu - 1] = true;
                }
                int nextKhu = -1;
                for (i = 0; i < maxKhu; ++i) {
                    if (daVao[i]) continue;
                    nextKhu = i + 1;
                    break;
                }
                if (nextKhu == -1) {
                    for (i = 0; i < maxKhu; ++i) {
                        CLASSchonkhu.daVao[i] = false;
                    }
                    nextKhu = 1;
                    System.out.println("T\u1ea5t c\u1ea3 khu \u0111\u00e3 \u0111i qua, reset l\u1ea1i t\u1eeb \u0111\u1ea7u!");
                }
                currentKhu = nextKhu;
                cE.gI().d((byte)(currentKhu - 1));
                System.out.println("\u0110ang \u0111\u1ed5i sang khu: " + currentKhu + "/" + maxKhu);
            }
        }
    }

    public static void chonKhuOmnhaanhsang() {
        if (cT.p.d == 54 && cR.f != null && cR.i != null && cR.i.c() != 0) {
            int i;
            Player.o_();
            int n = Integer.MAX_VALUE;
            qA mainObject = null;
            int khuCount = 0;
            for (i = 0; i < cR.i.c(); ++i) {
                qA mo = (qA)cR.i.a(i);
                if (mo == null || !"Khu".equals(mo.cB)) continue;
                ++khuCount;
                int n2 = qA.c(cR.f.x, cR.f.y, mo.x, mo.y);
                if (n2 >= n) continue;
                n = n2;
                mainObject = mo;
            }
            if (khuCount > 0) {
                maxKhu = khuCount;
                if (daVao == null || daVao.length != maxKhu) {
                    daVao = new boolean[maxKhu];
                }
            }
            if (cR.f.cF != 1 && mainObject != null && n > 50) {
                cR.f.bf = cR.f.x;
                cR.f.bg = cR.f.y;
                AUTO.Map = MapNe.findPath(mainObject.x / LoadMap.l, mainObject.y / LoadMap.l, cR.f.x / LoadMap.l, cR.f.y / LoadMap.l, 200);
                if (AUTO.Map != null && AUTO.Map.length > 200) {
                    AUTO.Map = null;
                }
                cR.f.cN = AUTO.Map;
                Player.O = mainObject.x;
                Player.P = mainObject.y;
                Player.Q = 9;
            } else if (cR.f.cF == 0 && n < 50) {
                if (currentKhu - 1 >= 0 && currentKhu - 1 < maxKhu) {
                    CLASSchonkhu.daVao[CLASSchonkhu.currentKhu - 1] = true;
                }
                int nextKhu = -1;
                for (i = 0; i < maxKhu; ++i) {
                    if (daVao[i]) continue;
                    nextKhu = i + 1;
                    break;
                }
                if (nextKhu == -1) {
                    for (i = 0; i < maxKhu; ++i) {
                        CLASSchonkhu.daVao[i] = false;
                    }
                    nextKhu = 1;
                    System.out.println("T\u1ea5t c\u1ea3 khu \u0111\u00e3 \u0111i qua, reset l\u1ea1i t\u1eeb \u0111\u1ea7u!");
                }
                currentKhu = nextKhu;
                cE.gI().d((byte)(currentKhu - 1));
                System.out.println("\u0110ang \u0111\u1ed5i sang khu: " + currentKhu + "/" + maxKhu);
            }
        }
    }

    public static void chonKhuOmnhaset() {
        if (cT.p.d == 58 && cR.f != null && cR.i != null && cR.i.c() != 0) {
            int i;
            Player.o_();
            int n = Integer.MAX_VALUE;
            qA mainObject = null;
            int khuCount = 0;
            for (i = 0; i < cR.i.c(); ++i) {
                qA mo = (qA)cR.i.a(i);
                if (mo == null || !"Khu".equals(mo.cB)) continue;
                ++khuCount;
                int n2 = qA.c(cR.f.x, cR.f.y, mo.x, mo.y);
                if (n2 >= n) continue;
                n = n2;
                mainObject = mo;
            }
            if (khuCount > 0) {
                maxKhu = khuCount;
                if (daVao == null || daVao.length != maxKhu) {
                    daVao = new boolean[maxKhu];
                }
            }
            if (cR.f.cF != 1 && mainObject != null && n > 50) {
                cR.f.bf = cR.f.x;
                cR.f.bg = cR.f.y;
                AUTO.Map = MapNe.findPath(mainObject.x / LoadMap.l, mainObject.y / LoadMap.l, cR.f.x / LoadMap.l, cR.f.y / LoadMap.l, 200);
                if (AUTO.Map != null && AUTO.Map.length > 200) {
                    AUTO.Map = null;
                }
                cR.f.cN = AUTO.Map;
                Player.O = mainObject.x;
                Player.P = mainObject.y;
                Player.Q = 9;
            } else if (cR.f.cF == 0 && n < 50) {
                if (currentKhu - 1 >= 0 && currentKhu - 1 < maxKhu) {
                    CLASSchonkhu.daVao[CLASSchonkhu.currentKhu - 1] = true;
                }
                int nextKhu = -1;
                for (i = 0; i < maxKhu; ++i) {
                    if (daVao[i]) continue;
                    nextKhu = i + 1;
                    break;
                }
                if (nextKhu == -1) {
                    for (i = 0; i < maxKhu; ++i) {
                        CLASSchonkhu.daVao[i] = false;
                    }
                    nextKhu = 1;
                    System.out.println("T\u1ea5t c\u1ea3 khu \u0111\u00e3 \u0111i qua, reset l\u1ea1i t\u1eeb \u0111\u1ea7u!");
                }
                currentKhu = nextKhu;
                cE.gI().d((byte)(currentKhu - 1));
                System.out.println("\u0110ang \u0111\u1ed5i sang khu: " + currentKhu + "/" + maxKhu);
            }
        }
    }

    public static void chonKhuOmnhalua() {
        if (cT.p.d == 60 && cR.f != null && cR.i != null && cR.i.c() != 0) {
            int i;
            Player.o_();
            int n = Integer.MAX_VALUE;
            qA mainObject = null;
            int khuCount = 0;
            for (i = 0; i < cR.i.c(); ++i) {
                qA mo = (qA)cR.i.a(i);
                if (mo == null || !"Khu".equals(mo.cB)) continue;
                ++khuCount;
                int n2 = qA.c(cR.f.x, cR.f.y, mo.x, mo.y);
                if (n2 >= n) continue;
                n = n2;
                mainObject = mo;
            }
            if (khuCount > 0) {
                maxKhu = khuCount;
                if (daVao == null || daVao.length != maxKhu) {
                    daVao = new boolean[maxKhu];
                }
            }
            if (cR.f.cF != 1 && mainObject != null && n > 50) {
                cR.f.bf = cR.f.x;
                cR.f.bg = cR.f.y;
                AUTO.Map = MapNe.findPath(mainObject.x / LoadMap.l, mainObject.y / LoadMap.l, cR.f.x / LoadMap.l, cR.f.y / LoadMap.l, 200);
                if (AUTO.Map != null && AUTO.Map.length > 200) {
                    AUTO.Map = null;
                }
                cR.f.cN = AUTO.Map;
                Player.O = mainObject.x;
                Player.P = mainObject.y;
                Player.Q = 9;
            } else if (cR.f.cF == 0 && n < 50) {
                if (currentKhu - 1 >= 0 && currentKhu - 1 < maxKhu) {
                    CLASSchonkhu.daVao[CLASSchonkhu.currentKhu - 1] = true;
                }
                int nextKhu = -1;
                for (i = 0; i < maxKhu; ++i) {
                    if (daVao[i]) continue;
                    nextKhu = i + 1;
                    break;
                }
                if (nextKhu == -1) {
                    for (i = 0; i < maxKhu; ++i) {
                        CLASSchonkhu.daVao[i] = false;
                    }
                    nextKhu = 1;
                    System.out.println("T\u1ea5t c\u1ea3 khu \u0111\u00e3 \u0111i qua, reset l\u1ea1i t\u1eeb \u0111\u1ea7u!");
                }
                currentKhu = nextKhu;
                cE.gI().d((byte)(currentKhu - 1));
                System.out.println("\u0110ang \u0111\u1ed5i sang khu: " + currentKhu + "/" + maxKhu);
            }
        }
    }
}
