/**
 * Log gon, co nhan [HSO] + giu lai phan duoi de xem trong game
 * (menu Tu dong -> "Xem log HSO").
 */
public final class HsoLog {
    private static final int CAP = 3000;
    private static final StringBuffer BUF = new StringBuffer();
    private static long t0 = System.currentTimeMillis();

    private HsoLog() {
    }

    public static void i(String msg) {
        line(msg);
    }

    public static void e(String msg) {
        line("ERROR " + msg);
    }

    private static void line(String msg) {
        String s = "HSO " + stamp() + " " + msg;
        System.out.println(s);
        synchronized (BUF) {
            BUF.append(s).append('\n');
            if (BUF.length() > CAP) {
                BUF.delete(0, BUF.length() - CAP);
            }
        }
    }

    /** Lay n ky tu log gan nhat (de hien thi trong game). */
    public static String tail(int n) {
        synchronized (BUF) {
            int len = BUF.length();
            int start = len > n ? len - n : 0;
            return BUF.substring(start, len);
        }
    }

    private static String stamp() {
        long ms = System.currentTimeMillis() - t0;
        long sec = ms / 1000L;
        long min = sec / 60L;
        long r = sec % 60L;
        String s = r < 10 ? "0" + r : "" + r;
        return "+" + min + ":" + s;
    }
}
