/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.AMenu;
import a.AUTO;
import a.AutoMineHub;
import a.BuonConfig;
import a.CTMenuPatch;
import a.DeTuHub;
import a.LoadMap;
import a.MainQuestHub;
import a.ManagerAttack;
import a.QuestHub;
import a.cE;
import a.cR;
import a.cT;
import a.cW;
import a.cg;
import a.iCommand;
import a.mVector;
import a.qA;
import a.xX;

public final class ToolBuon
extends cg
implements Runnable {
    static ToolBuon a;
    static boolean ac;
    static String q;
    static long t;
    static boolean ul;
    static boolean ur;
    static final int[] UL;
    static final String[] UM;

    public static void open() {
        if (a == null) {
            a = new ToolBuon();
        }
        a.hub();
    }

    void hub() {
        mVector mVector2 = new mVector("TOOL BUON");
        mVector2.add(new iCommand("AUTO DI BUON", 96, 0, (cg)this));
        mVector2.add(new iCommand("CAI DAT DI BUON", 96, 1, (cg)this));
        mVector2.add(new iCommand("QUAY LAI", 96, 2, (cg)this));
        if (cT.o != null) {
            cT.o.a(mVector2, 2, "TOOL BUON", false, null);
        }
    }

    void ct() {
        CTMenuPatch.open(this);
    }

    void trash() {
        mVector mVector2 = new mVector("CAI DAT BAN RAC");
        mVector2.add(new iCommand((xX.isAutoBanDo ? "TAT " : "BAT ") + "AUTO BAN RAC", 56, 0, (cg)this));
        mVector2.add(new iCommand("XEM HANH TRANG", 56, 1, (cg)this));
        mVector2.add(new iCommand("XEM QUY TAC BAN RAC", 56, 2, (cg)this));
        mVector2.add(new iCommand("QUAY LAI", 56, 3, (cg)this));
        if (cT.o != null) {
            cT.o.a(mVector2, 2, "CAI DAT BAN RAC", false, null);
        }
    }

    @Override
    public final void a(int n, int n2) {
        CTMenuPatch.handle(this, n, n2);
        if (n == 96) {
            if (n2 == 0) {
                cT.a("AUTO DI BUON");
                return;
            }
            if (n2 == 1) {
                BuonConfig.open();
                return;
            }
            cT.m();
            return;
        }
        if (n == 95) {
            DeTuHub.open();
            return;
        }
        if (n == 54 && n2 == 5) {
            QuestHub.open();
            return;
        }
        if (n == 54) {
            if (n2 == 0) {
                this.ct();
            } else if (n2 == 1) {
                this.trash();
            } else if (n2 == 2) {
                ac = !ac;
                t = 0L;
                this.hub();
            } else if (n2 == 3) {
                AutoMineHub.open();
            }
            if (n2 == 4) {
                cT.m();
                return;
            }
            return;
        }
        if (n == 55) {
            AMenu aMenu = AMenu.gI();
            if (n2 == 0) {
                aMenu.selectOmnhachinh(-1);
            } else if (n2 == 1) {
                aMenu.selectOmnhachinh(2);
            } else if (n2 == 2) {
                aMenu.selectOmnhachinh(3);
            } else if (n2 == 3) {
                aMenu.selectOmnhachinh(0);
            } else if (n2 == 4) {
                aMenu.selectOmnhachinh(1);
            } else if (n2 == 5) {
                aMenu.menuChientruong();
            } else if (n2 == 6) {
                aMenu.selectTanCong(0);
            } else if (n2 == 7) {
                this.hub();
            }
            return;
        }
        if (n == 56) {
            if (n2 == 0) {
                xX.isAutoBanDo = !xX.isAutoBanDo;
                this.trash();
            } else if (n2 == 1) {
                xX.ViewDo();
            } else if (n2 == 2) {
                cT.a("Ban do Tim tro xuong. Giu do co dau + va Me day.");
                this.trash();
            } else if (n2 == 3) {
                this.hub();
            }
            return;
        }
    }

    public static void z(String string) {
        q = string;
        t = 0L;
    }

    public static void updateAuto() {
        MainQuestHub.update();
        if (!ac || q.length() == 0) {
            return;
        }
        try {
            long l = System.currentTimeMillis();
            if (t != 0L && l - t < 15000L) {
                return;
            }
            cR.f.cE = q;
            cE.gI().a(q);
            t = l;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static String lvLabel() {
        return (ul ? "TAT " : "BAT ") + "UP THEO LV NHAN VAT";
    }

    public static void handleLv(int n) {
        if (n != 4) {
            return;
        }
        boolean bl2 = ul = !ul;
        if (ul) {
            AUTO.isAutoFarm = false;
            ToolBuon.applyLv();
            if (!ur) {
                ur = true;
                if (a == null) {
                    a = new ToolBuon();
                }
                new Thread(a).start();
            }
        } else {
            AUTO.isAutoFarm = false;
        }
        AMenu.gI().MenuGoBack();
    }

    static String findMap(int n) {
        int[] nArray = new int[]{0, 1, -1, 2, -2, 3, -3, 4, -4, 5, -5};
        for (int i = 0; i < nArray.length; ++i) {
            int n2 = n + nArray[i];
            if (n2 < 1 || n2 > 134) continue;
            for (int j = 0; j < UL.length; ++j) {
                if (UL[j] != n2) continue;
                return UM[j];
            }
        }
        return null;
    }

    static qA nearestMonster() {
        try {
            if (cR.i == null || cR.f == null) {
                return null;
            }
            qA qA2 = null;
            int n = Integer.MAX_VALUE;
            for (int i = 0; i < cR.i.c(); ++i) {
                int n2;
                int n3;
                int n4;
                Object object = cR.i.a(i);
                if (!(object instanceof qA)) continue;
                qA qA3 = (qA)object;
                if (qA3.hp <= 0 || qA3.cF == 4 || qA3.cx == 2 || qA3.cu != 1 || (n4 = (n3 = qA3.x - cR.f.x) * n3 + (n2 = qA3.y - cR.f.y) * n2) >= n) continue;
                n = n4;
                qA2 = qA3;
            }
            return qA2;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    static void farmHere() {
        try {
            qA qA2 = ToolBuon.nearestMonster();
            if (qA2 == null) {
                AUTO.isAutoFarm = true;
                return;
            }
            cR.h = qA2;
            AUTO.toadoX = qA2.x;
            AUTO.toadoY = qA2.y;
            AUTO.isAutoFarm = true;
            ManagerAttack.KiemTraTruocTanCong(LoadMap.b());
        }
        catch (Throwable throwable) {
            AUTO.isAutoFarm = true;
        }
    }

    static void applyLv() {
        try {
            if (!ul || cR.f == null) {
                return;
            }
            String string = ToolBuon.findMap(cR.f.by);
            if (string != null) {
                cW.setTenMapSave((String)string);
                if (cT.p != null && cT.p.d == cW.saveMap) {
                    ToolBuon.farmHere();
                } else {
                    AUTO.isAutoFarm = false;
                    cW.isGoback = true;
                    cW.actionGoback();
                }
            } else {
                AUTO.isAutoFarm = false;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    @Override
    public void run() {
        while (ul) {
            try {
                ToolBuon.applyLv();
                Thread.sleep(1000L);
            }
            catch (Throwable throwable) {}
        }
        AUTO.isAutoFarm = false;
        ur = false;
    }

    static {
        q = "";
        UL = new int[]{1, 3, 5, 7, 9, 10, 11, 13, 15, 17, 19, 20, 21, 23, 25, 27, 29, 30, 31, 33, 35, 37, 39, 40, 41, 43, 44, 45, 46, 47, 48, 49, 50, 51, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104, 105, 107, 109, 110, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 123};
        UM = new String[]{"L\u00e0ng S\u00f3i Tr\u1eafng", "B\u00eca R\u1eebng", "Hang L\u1eeda", "Hang L\u1eeda", "R\u1eebng \u1ea2o Gi\u00e1c", "Khe v\u1ef1c", "C\u00e1nh \u0110\u1ed3ng S\u00f3i", "C\u00e1nh \u0110\u1ed3ng S\u00f3i", "Thung L\u0169ng K\u1ef3 B\u00ed", "Thung L\u0169ng K\u1ef3 B\u00ed", "H\u1ed3 K\u00fd \u1ee8c", "B\u00e3i \u0111\u1ea5t tr\u1ed1ng", "B\u1edd Bi\u1ec3n", "B\u1edd Bi\u1ec3n", "V\u1ef1c \u0110\u00e1", "V\u1ef1c \u0110\u00e1", "R\u1eb7ng \u0110\u00e1 Ng\u1ea7m", "Ngh\u0129a \u0111\u1ecba t\u0103m t\u1ed1i", "\u0110\u1ea7m L\u1ea7y", "\u0110\u1ea7m L\u1ea7y", "\u0110\u1ec1n C\u1ed5", "\u0110\u1ec1n C\u1ed5", "Hang D\u01a1i", "Hang S\u00f3i Qu\u1ef7", "R\u1eebng Ch\u1ebft", "R\u1eebng Ch\u1ebft", "R\u1eebng Ch\u1ebft", "Su\u1ed1i Ma", "Su\u1ed1i Ma", "Su\u1ed1i Ma", "Thung L\u0169ng \u0110\u00e1", "Thung L\u0169ng \u0110\u00e1", "Boss Guardian", "H\u1ea7m M\u1ed9 T\u1ea7ng 1", "H\u1ea7m M\u1ed9 T\u1ea7ng 1", "H\u1ea7m M\u1ed9 T\u1ea7ng 1", "H\u1ea7m M\u1ed9 T\u1ea7ng 2", "H\u1ea7m M\u1ed9 T\u1ea7ng 2", "H\u1ea7m M\u1ed9 T\u1ea7ng 2", "H\u1ea7m M\u1ed9 T\u1ea7ng 3", "H\u1ea7m M\u1ed9 T\u1ea7ng 3", "H\u1ea7m m\u1ed9 qu\u00e1i v\u1eadt", "Sa M\u1ea1c", "Sa M\u1ea1c", "H\u1ed1 T\u1eed Th\u1ea7n", "H\u1ed1 T\u1eed Th\u1ea7n", "Ngh\u0129a \u0111\u1ecba c\u00e1t", "Ngh\u0129a \u0111\u1ecba c\u00e1t", "V\u1ef1c L\u00fan", "\u0110\u1ed3i C\u00e1t", "C\u1eeda Bi\u1ec3n", "C\u1eeda Bi\u1ec3n", "\u0110\u00e8o hoang s\u01a1", "R\u1eebng cao nguy\u00ean", "\u0110\u00e8o hoang s\u01a1", "R\u1eebng cao nguy\u00ean", "\u0110\u01b0\u1eddng xu\u1ed1ng l\u00f2ng \u0111\u1ea5t", "Con \u0111\u01b0\u1eddng hi\u1ec3m tr\u1edf", "\u0110\u01b0\u1eddng xu\u1ed1ng l\u00f2ng \u0111\u1ea5t", "Con \u0111\u01b0\u1eddng hi\u1ec3m tr\u1edf", "C\u00e2y c\u1ea7u ma \u00e1m", "V\u00e1ch \u0111\u00e1 cheo leo", "C\u00e2y c\u1ea7u ma \u00e1m", "V\u00e1ch \u0111\u00e1 cheo leo", "C\u1ed5ng v\u00e0o H\u1ea1 gi\u1edbi", "N\u00fai C\u1ea7u V\u00f2ng", "C\u1ed5ng v\u00e0o H\u1ea1 gi\u1edbi", "N\u00fai C\u1ea7u V\u00f2ng", "C\u1ed5ng v\u00e0o H\u1ea1 gi\u1edbi", "L\u1ed1i l\u00ean Th\u01b0\u1ee3ng gi\u1edbi", "C\u1ed5ng v\u00e0o H\u1ea1 gi\u1edbi", "L\u1ed1i l\u00ean Th\u01b0\u1ee3ng gi\u1edbi", "C\u1ed5ng thi\u00ean \u0111\u00e0ng", "C\u1ed5ng \u0111\u1ecba ng\u1ee5c", "C\u1ed5ng thi\u00ean \u0111\u00e0ng", "C\u1ed5ng \u0111\u1ecba ng\u1ee5c", "R\u1eebng medusa", "R\u1eebng chu\u1ed9t", "Th\u00e1c reo", "R\u1eebng Chimera", "R\u1eebng chu\u1ed9t", "V\u1ecbnh Caribe", "R\u1eebng medusa", "R\u1eebng Chimera", "R\u1eebng qu\u00e1i v\u1eadt", "Th\u00e1c reo", "R\u1eebng qu\u00e1i v\u1eadt", "R\u1eebng hoa \u0111\u1ecf", "R\u1eebng hoa \u0111\u1ecf", "V\u1ecbnh Caribe", "M\u00ea cung", "M\u00ea cung", "M\u00ea cung t\u1ea7ng 1", "M\u00ea cung t\u1ea7ng 1", "M\u00ea cung t\u1ea7ng 2", "M\u00ea cung t\u1ea7ng 2", "M\u00ea cung t\u1ea7ng 3", "M\u00ea cung t\u1ea7ng 3", "M\u00ea cung t\u1ea7ng 4", "M\u00ea cung t\u1ea7ng 4", "M\u00ea cung t\u1ea7ng cu\u1ed1i", "M\u00ea cung t\u1ea7ng cu\u1ed1i"};
    }
}
