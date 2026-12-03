/*
 * Decompiled with CFR 0.152.
 */
public final class HsoLog {
    private static long t0 = System.currentTimeMillis();

    private HsoLog() {
    }

    public static void i(String string) {
        System.out.println("HSO " + HsoLog.stamp() + " " + string);
    }

    public static void e(String string) {
        System.out.println("HSO " + HsoLog.stamp() + " ERROR " + string);
    }

    private static String stamp() {
        long l2 = System.currentTimeMillis() - t0;
        long l3 = l2 / 1000L;
        long l4 = l3 / 60L;
        long l5 = l3 % 60L;
        String string = l5 < 10L ? "0" + l5 : "" + l5;
        return "+" + l4 + ":" + string;
    }
}

