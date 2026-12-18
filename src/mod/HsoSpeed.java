/**
 * Tang toc danh / hoi chieu (client-side).
 *
 * HSO tinh cooldown + nhip ra don o CLIENT (khong thay server gui lenh set cooldown):
 *   - Cooldown moi chieu: cm.u[skillId].c (ms), dat = fz.a() khi danh trung,
 *     tru dan theo thoi gian thuc trong cm.k().
 *   - cm.h(skillId, slot) chan khi u[].c > 0, thieu MP, hoac cV == skillId.
 *   - Nhip gui packet con bi chan o fy.c(): er.au - k > gc.k (ms), va phai toi
 *     khung danh ga.aq[effectId].
 *
 * mode:
 *   OFF    = 0: binh thuong.
 *   EFFECT = 1: giu hieu ung - moi tick xoa cooldown/cV/db + ha gc.k & khung danh,
 *               van goi me.a(slot,true) nen co hieu ung chieu.
 *   DIRECT = 2: ban thang packet len server (cmd 9/6), nhanh nhat, KHONG hieu ung.
 */
public final class HsoSpeed {
    public static final int OFF = 0;
    public static final int EFFECT = 1;
    public static final int DIRECT = 2;

    /** Nhip ra don khi bat toc do (ms). */
    public static final long FAST_MS = 90L;

    /** Gioi han cooldown (ms): hoi chieu nhanh; chinh duoc de do nguong server cho phep. */
    public static int cdMs = 250;
    public static final int[] CD_STEPS = {80, 120, 180, 250, 350, 500, 800};

    public static int mode = OFF;

    private static final int[] ORIG_K = new int[128];
    private static final int[] ORIG_AQ = new int[128];
    private static boolean cached;

    private HsoSpeed() {
    }

    static {
        for (int i = 0; i < 128; ++i) {
            ORIG_K[i] = -1;
            ORIG_AQ[i] = -1;
        }
    }

    public static boolean on() {
        return mode != OFF;
    }

    /** Nhip danh: binh thuong giu nguyen, bat toc do thi dung FAST_MS. */
    public static long castMs(long def) {
        return mode == OFF ? def : FAST_MS;
    }

    /** Ap cho 1 skill truoc khi goi me.a(slot,true) (chỉ mode EFFECT). */
    public static void prepare(cm me, int skillId) {
        if (mode != EFFECT || me == null) {
            return;
        }
        try {
            // Chi ngat animation khi da QUA KHUNG DANH (tranh mat dame) roi moi cho ra don moi.
            if (me.db == 2 && me.dn >= 2) {
                me.db = 0;
                me.cV = -1;
            }
            gc g = ga.e(skillId);
            if (g == null) {
                return;
            }
            if (skillId >= 0 && skillId < 128) {
                if (ORIG_K[skillId] < 0) {
                    ORIG_K[skillId] = g.k;
                }
                g.k = 0;   // bo nhip chan fy.c()
            }
            if (me.bK >= 0 && me.bK < ga.am.length && skillId < ga.am[me.bK].length) {
                int eid = ga.am[me.bK][skillId];
                if (eid >= 0 && eid < ga.aq.length && eid < 128) {
                    if (ORIG_AQ[eid] < 0) {
                        ORIG_AQ[eid] = ga.aq[eid];
                    }
                    if (ga.aq[eid] > 1) {
                        ga.aq[eid] = 1;   // khung danh som
                    }
                }
            }
            cached = true;
        } catch (Throwable t) {
            HsoLog.e("speed prepare: " + t);
        }
    }

    /** Khoi phuc gc.k / ga.aq khi tat che do. */
    public static void restore() {
        if (!cached) {
            return;
        }
        try {
            for (int i = 0; i < 128; ++i) {
                if (ORIG_K[i] >= 0) {
                    gc g = ga.e(i);
                    if (g != null) {
                        g.k = (short) ORIG_K[i];
                    }
                    ORIG_K[i] = -1;
                }
                if (ORIG_AQ[i] >= 0 && i < ga.aq.length) {
                    ga.aq[i] = ORIG_AQ[i];
                    ORIG_AQ[i] = -1;
                }
            }
        } catch (Throwable t) {
            HsoLog.e("speed restore: " + t);
        }
        cached = false;
    }

    /** Xoa cache (sau auto-login: catalog ky nang duoc nap lai). */
    public static void resetCaches() {
        for (int i = 0; i < 128; ++i) {
            ORIG_K[i] = -1;
            ORIG_AQ[i] = -1;
        }
        cached = false;
    }

    /**
     * Mode DIRECT: sau khi ban thang, dat cooldown cho o chieu de thay dang dung chieu nao
     * va dong ho hoi chieu van tru (cm.k()). Khong chan viec ban (DIRECT di thang).
     */
    public static void applyCooldown(int skillId) {
        if (mode != DIRECT) {
            return;
        }
        try {
            if (cm.u == null || skillId < 0 || skillId >= cm.u.length) {
                return;
            }
            aq q = cm.u[skillId];
            if (q != null) {
                q.c = cdMs;
                q.d = cdMs;
                q.b = s.a();
                q.a = fx.f;
            }
        } catch (Throwable t) {
            // ignore
        }
    }

    /**
     * Hoi chieu NHANH: gioi han moi cooldown xuong cdMs (goi moi tick khi bat toc do).
     * Nho vay chieu hoi nhanh hon cooldown goc cua server, va moi chieu van phai
     * het cdMs moi dung lai (tranh spam reset vung doc).
     */
    public static void clampCooldowns() {
        if (mode == OFF || cm.u == null) {
            return;
        }
        try {
            for (int i = 0; i < cm.u.length; ++i) {
                aq q = cm.u[i];
                if (q != null && q.c > cdMs) {
                    q.c = cdMs;
                }
            }
        } catch (Throwable t) {
            // ignore
        }
    }

    public static String label() {
        if (mode == EFFECT) {
            return "Nhanh + hieu ung";
        }
        if (mode == DIRECT) {
            return "Nhanh, khong hieu ung";
        }
        return "Tat";
    }

    /** Nhan "Hoi chieu" de doi nguong cooldown (do server cho phep nhanh nhat). */
    public static String cdLabel() {
        return cdMs + "ms";
    }

    public static void cycleCd() {
        int cur = -1;
        for (int i = 0; i < CD_STEPS.length; ++i) {
            if (CD_STEPS[i] == cdMs) {
                cur = i;
                break;
            }
        }
        cdMs = CD_STEPS[(cur + 1) % CD_STEPS.length];
        HsoLog.i("hoi chieu: " + cdMs + "ms");
    }

    /** Chuyen OFF -> EFFECT (giu hieu ung) -> DIRECT (khong hieu ung) -> OFF. */
    public static void cycle() {
        if (mode == OFF) {
            mode = EFFECT;
        } else if (mode == EFFECT) {
            restore();
            mode = DIRECT;
        } else {
            mode = OFF;
            restore();
        }
        HsoLog.i("speed: mode=" + label());
    }
}