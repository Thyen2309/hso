/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.AutoChiemThanhHub;
import a.ManagerChienTruong;
import a.ToolBuon;
import a.cT;
import a.cg;
import a.com.silverknight.TemMidlet;
import a.iCommand;
import a.mVector;

public final class CTMenuPatch {
    private static final int CMD = 97;
    private static final String ZALO = "https://zalo.me/g/pthyxxcxlkq9cygbew4m";

    private static String state(boolean bl) {
        return bl ? "TAT " : "BAT ";
    }

    public static void open(ToolBuon toolBuon) {
        mVector mVector2 = new mVector("TOOL CHIEN TRUONG");
        mVector2.add(new iCommand("CHON KHU OM + SAN BOSS CT", 55, 0, (cg)toolBuon));
        mVector2.add(new iCommand("OM NHA SET", 55, 1, (cg)toolBuon));
        mVector2.add(new iCommand("OM NHA LUA", 55, 2, (cg)toolBuon));
        mVector2.add(new iCommand("OM NHA GIO", 55, 3, (cg)toolBuon));
        mVector2.add(new iCommand("OM NHA ANH SANG", 55, 4, (cg)toolBuon));
        mVector2.add(new iCommand("AUTO FARM QUAI CT", 55, 5, (cg)toolBuon));
        mVector2.add(new iCommand("TAN CONG DAC BIET", 55, 6, (cg)toolBuon));
        mVector2.add(new iCommand(CTMenuPatch.state(ManagerChienTruong.isAutoItemCT) + "AUTO ITEM CT 5 KHU", 97, 0, (cg)toolBuon));
        mVector2.add(new iCommand(CTMenuPatch.state(ManagerChienTruong.isThoatKetDiemLag) + "THOAT KET / DIEM LAG", 97, 1, (cg)toolBuon));
        mVector2.add(new iCommand(CTMenuPatch.state(ManagerChienTruong.isAutoDangKyCT) + "TU DANG KY CT 20:45 T3/5/7", 97, 2, (cg)toolBuon));
        mVector2.add(new iCommand(CTMenuPatch.state(ManagerChienTruong.isSauCTVemapUp) + "SAU CT VE MAP UP", 97, 3, (cg)toolBuon));
        mVector2.add(new iCommand("CSKH: 0868341900", 97, 4, (cg)toolBuon));
        mVector2.add(new iCommand("ZALO: BAM DE MO NHOM", 97, 5, (cg)toolBuon));
        mVector2.add(new iCommand("QUAY LAI", 55, 7, (cg)toolBuon));
        if (cT.o != null) {
            mVector2.add(new iCommand("AUTO CHIEM THANH", 97, 6, (cg)toolBuon));
            cT.o.a(mVector2, 2, "TOOL CHIEN TRUONG", false, null);
        }
    }

    public static void handle(ToolBuon toolBuon, int n, int n2) {
        if (n == 97 && n2 == 6) {
            AutoChiemThanhHub.open();
            return;
        }
        if (n != 97) {
            return;
        }
        try {
            switch (n2) {
                case 0: {
                    ManagerChienTruong.isAutoItemCT = !ManagerChienTruong.isAutoItemCT;
                    CTMenuPatch.open(toolBuon);
                    return;
                }
                case 1: {
                    ManagerChienTruong.isThoatKetDiemLag = !ManagerChienTruong.isThoatKetDiemLag;
                    CTMenuPatch.open(toolBuon);
                    return;
                }
                case 2: {
                    ManagerChienTruong.isAutoDangKyCT = !ManagerChienTruong.isAutoDangKyCT;
                    CTMenuPatch.open(toolBuon);
                    return;
                }
                case 3: {
                    ManagerChienTruong.isSauCTVemapUp = !ManagerChienTruong.isSauCTVemapUp;
                    CTMenuPatch.open(toolBuon);
                    return;
                }
                case 4: {
                    cT.a("CSKH: 0868341900 - Zalo: 0868341900");
                    CTMenuPatch.open(toolBuon);
                    return;
                }
                case 5: {
                    if (TemMidlet.b != null) {
                        TemMidlet.b.platformRequest(ZALO);
                    }
                    return;
                }
            }
            return;
        }
        catch (Throwable throwable) {
            try {
                cT.a("Khong mo duoc Zalo tren thiet bi nay");
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
            return;
        }
    }
}
