/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.ToolBuon;
import a.cT;
import a.cg;
import a.iCommand;
import a.mVector;

public final class ToolModHub {
    private ToolModHub() {
    }

    public static void open() {
        if (ToolBuon.a == null) {
            ToolBuon.a = new ToolBuon();
        }
        mVector mVector2 = new mVector("TOOL MOD");
        mVector2.add(new iCommand("TOOL CHIEN TRUONG", 54, 0, (cg)ToolBuon.a));
        mVector2.add(new iCommand("CAI DAT BAN RAC", 54, 1, (cg)ToolBuon.a));
        mVector2.add(new iCommand("AUTO CHAT /AC", 54, 2, (cg)ToolBuon.a));
        mVector2.add(new iCommand("AUTO MINE", 54, 3, (cg)ToolBuon.a));
        mVector2.add(new iCommand("MOD DE TU", 95, 0, (cg)ToolBuon.a));
        mVector2.add(new iCommand("NHIEM VU", 54, 5, (cg)ToolBuon.a));
        mVector2.add(new iCommand("QUAY LAI", 54, 4, (cg)ToolBuon.a));
        if (cT.o != null) {
            cT.o.a(mVector2, 2, "TOOL MOD", false, null);
        }
    }
}
