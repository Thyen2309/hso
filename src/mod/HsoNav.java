/**
 * Che do "do duong" co gioi han cho HsoAutoFarm.doGoTo.
 *
 * Khi nextHop(cur,dst) < 0 (do thi chua biet duong toi dich), mod tu di toi map "bien"
 * gan nhat (HsoMapGraph.pickFrontier tren CANH THAT) de thu hoach them cong, roi lap lai
 * cho toi khi mo duoc duong, hoac het ngan sach thi nghi (cooldown) va bao log.
 *
 * Lop thuan static; khong goi API game truc tiep.
 */
public final class HsoNav {
    /** Duong binh thuong da thong (khong can do). */
    public static final int R_NONE = 0;
    /** Hay di toi fMap (muc tieu tam thoi). */
    public static final int R_MOVING = 1;
    /** Cho harvest map hien tai (chua du thoi gian). */
    public static final int R_WAIT = 2;
    /** Het ngan sach / dang cooldown / da bo cuoc. */
    public static final int R_EXHAUSTED = 3;

    private static final int MAX_HOPS = 25;
    private static final long HOP_MS = 40000L;
    private static final long TOTAL_MS = 480000L;
    private static final long COOLDOWN_MS = 300000L;
    private static final int MAX_ROUNDS = 3;
    private static final long ENTER_WAIT_MS = 4000L;

    public static int dst = -1;
    public static int fMap = -1;
    public static boolean active;
    private static int hops;
    private static int round;
    private static long t0;
    private static long hopT0;
    private static long coolUntil;
    private static boolean[] tried = new boolean[92];

    private HsoNav() {
    }

    /** Dat lai khi doi dich / bat dau / ket thuc. Cooldown chi giu khi cung dich. */
    public static void reset(int newDst) {
        if (newDst != dst) {
            coolUntil = 0L;
            round = 0;
        }
        dst = newDst;
        fMap = -1;
        active = false;
        hops = 0;
        t0 = 0L;
        hopT0 = 0L;
        tried = new boolean[92];
    }

    /** True khi dang cooldown hoac da bo cuoc. */
    public static boolean blocked(long now) {
        return (coolUntil != 0L && now < coolUntil) || round >= MAX_ROUNDS;
    }

    /**
     * Buoc tiep theo. enterMs = thoi diem vao map hien tai (de cho harvest).
     * Tra ve R_NONE / R_MOVING (dung fMap) / R_WAIT / R_EXHAUSTED.
     */
    public static int step(int cur, int target, long now, long enterMs) {
        if (target != dst) {
            reset(target);
        }
        if (HsoMapGraph.nextHop(cur, target) >= 0) {
            if (active) {
                HsoLog.i("HSO nav: explore resolved dst=" + target + " hops=" + hops
                        + " t=" + ((now - t0) / 1000L) + "s");
                active = false;
                fMap = -1;
            }
            return R_NONE;
        }
        if (coolUntil != 0L) {
            if (now < coolUntil) {
                return R_EXHAUSTED;
            }
            coolUntil = 0L;
            tried = new boolean[92];   // do thi co the da doi sau cooldown
        }
        if (!HsoMapGraph.isSeen(cur) && now - enterMs < ENTER_WAIT_MS) {
            return R_WAIT;
        }
        if (!active) {
            active = true;
            t0 = now;
            hops = 0;
            HsoLog.i("HSO nav: explore start dst=" + target + "(" + HsoMapGraph.name(target)
                    + ") cur=" + cur + " " + HsoMapGraph.describe(cur, target, tried));
        }
        if (fMap >= 0) {
            boolean drop = false;
            if (cur == fMap) {
                HsoLog.i("HSO nav: explore arrived " + fMap + "(" + HsoMapGraph.name(fMap)
                        + ") reachable=" + (HsoMapGraph.isSeen(fMap) ? "yes" : "no"));
                drop = true;
            } else if (HsoMapGraph.isComplete(fMap)) {
                drop = true;
            } else if (now - hopT0 > HOP_MS) {
                HsoLog.i("HSO nav: explore hop timeout " + fMap);
                drop = true;
            } else if (HsoMapGraph.nextHop(cur, fMap) < 0) {
                drop = true;
            }
            if (drop) {
                tried[fMap] = true;
                fMap = -1;
            }
        }
        if (fMap < 0) {
            if (hops >= MAX_HOPS) {
                return exhaust(target, cur, "hops");
            }
            if (now - t0 > TOTAL_MS) {
                return exhaust(target, cur, "time");
            }
            int f = HsoMapGraph.pickFrontier(cur, target, tried);
            if (f < 0) {
                return exhaust(target, cur, "frontier");
            }
            fMap = f;
            ++hops;
            hopT0 = now;
            HsoLog.i("HSO nav: explore hop " + hops + "/" + MAX_HOPS + " -> " + f
                    + "(" + HsoMapGraph.name(f) + ") via=" + HsoMapGraph.nextHop(cur, f));
        }
        return R_MOVING;
    }

    private static int exhaust(int target, int cur, String reason) {
        HsoLog.i("HSO nav: explore exhausted dst=" + target + " reason=" + reason
                + " cur=" + cur + " " + HsoMapGraph.describe(cur, target, tried));
        HsoMapGraph.dump();
        active = false;
        fMap = -1;
        coolUntil = System.currentTimeMillis() + COOLDOWN_MS;
        ++round;
        if (round >= MAX_ROUNDS) {
            HsoLog.i("HSO nav: giving up dst=" + target);
        }
        return R_EXHAUSTED;
    }
}
