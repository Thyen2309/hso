/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.Player;

public final class MaxMoveConfig {
    public static int mode = 0;
    private static int tick = 0;

    private MaxMoveConfig() {
    }

    public static void apply(Player player) {
        int n;
        if (player == null || mode <= 0) {
            return;
        }
        int n2 = mode == 1 ? 2 : 10;
        int n3 = n = mode == 1 ? 1 : 7;
        if (++tick >= n2) {
            tick = 0;
        }
        if (tick < n) {
            player.x += player.bb;
            player.y += player.bc;
        }
    }
}
