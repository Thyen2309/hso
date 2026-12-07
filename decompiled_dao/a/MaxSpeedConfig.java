/*
 * Decompiled with CFR 0.152.
 */
package a;

public final class MaxSpeedConfig {
    public static boolean skillEnabled = false;
    public static int skillMultiplier = 2;

    private MaxSpeedConfig() {
    }

    public static int applySkillDelay(int n) {
        if (!skillEnabled || skillMultiplier < 2) {
            return n;
        }
        int n2 = n / skillMultiplier;
        return n2 < 1 ? 1 : n2;
    }
}
