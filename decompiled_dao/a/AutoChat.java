/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.AMenu;
import a.Da;
import a.ToolBuon;
import a.d;

public class AutoChat {
    public static boolean check(String string) {
        if (string.startsWith("/ac ")) {
            ToolBuon.z(string.substring(4));
            return true;
        }
        if (string.equals("menu")) {
            AMenu.gI().open();
            d.b = false;
            return true;
        }
        if (string.equals("info")) {
            Da.Info = !Da.Info;
            return true;
        }
        return false;
    }
}
