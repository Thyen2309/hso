/** Extend the game's three five-slot bars to six visible and assignable slots. */
public final class HsoSkillSlots {
    private static boolean done;

    private HsoSkillSlots() {
    }

    public static void ensure() {
        if (done || cm.z == null || cm.z.length == 0 || cm.z[0] == null
                || cm.z[0].length >= 6) {
            if (cm.z != null && cm.z.length > 0 && cm.z[0] != null
                    && cm.z[0].length >= 6) {
                done = true;
            }
            return;
        }
        try {
            for (int tab = 0; tab < cm.z.length; ++tab) {
                fx[] oldBar = cm.z[tab];
                fx[] newBar = new fx[6];
                int copy = oldBar.length < 6 ? oldBar.length : 6;
                for (int i = 0; i < copy; ++i) {
                    newBar[i] = oldBar[i];
                }
                for (int i = copy; i < 6; ++i) {
                    newBar[i] = new fx();
                    newBar[i].a(0, fx.e, (byte)0);
                }
                cm.z[tab] = newBar;
            }
            dh.W = new int[]{1, 2, 3, 4, 5, 6};
            dh.X = new String[]{"1", "2", "3", "4", "5", "6"};
            done = true;
            HsoLog.i("skill bar: mo rong 3 tab x 6 o");
        } catch (Throwable t) {
            HsoLog.e("skill bar expand: " + t);
        }
    }
}
