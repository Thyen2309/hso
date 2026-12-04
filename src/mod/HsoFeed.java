/**
 * Tu dong cho pet an do trong hanh trang, loc theo mau.
 *
 * Game: do cho pet an co ax.ab == 14 (xem ei.a(ax), ei case n2==14,
 *       va packet gs.aU: u=9, ab=14). Lenh cho an giong game:
 *       gr.a().c(em.bo, (short)item.V)   (em.bo = 2)
 * Mau do (= do hiem) nam o ax.U:
 *       1 = xanh, 2 = vang, 3 = tim, 4 = cam  (>=20 la do nang cap)
 *
 * Che do menu (HsoAutoFarm.petFeedState):
 *       0 tat | 1 xanh | 2 vang | 3 tim | 4 cam
 * Loc "tu mau do tro xuong":
 *       xanh = chi mau 1; vang = 1..2; tim = 1..3; cam = tat ca.
 */
public final class HsoFeed {
    private static long lastFeedAt;
    private static long lastLog;
    private static int lastItemId = -1;
    private static long lastItemAt;

    private HsoFeed() {
    }

    public static void tick(long now) {
        if (HsoAutoFarm.petFeedState <= 0) {
            return;
        }
        cm me = cy.g;
        if (me == null || me.db == 4 || me.bD <= 0) {
            return;
        }
        if (now - lastFeedAt < 1500L) {
            return;
        }
        t inv = ax.ai;
        if (inv == null) {
            return;
        }
        int state = HsoAutoFarm.petFeedState;
        int n = inv.a();
        for (int i = 0; i < n; ++i) {
            Object o = inv.a(i);
            if (!(o instanceof ax)) {
                continue;
            }
            ax item = (ax)o;
            if (item.ab != 14) {
                continue; // khong phai do cho pet an
            }
            if (item.V <= 0) {
                continue;
            }
            // Vua cho an mon nay, cho server cap nhat hanh trang.
            if (item.V == lastItemId && now - lastItemAt < 5000L) {
                continue;
            }
            int color = item.U;
            boolean ok;
            if (state >= 4) {
                ok = true; // cam = an tat ca (ke ca do thuong)
            } else {
                ok = color >= 1 && color <= state;
            }
            if (!ok) {
                continue;
            }
            feed(item, now);
            return;
        }
        if (now - lastLog > 8000L) {
            lastLog = now;
            HsoLog.i("pet an: khong co do phu hop (muc " + state + ")");
        }
    }

    private static void feed(ax item, long now) {
        try {
            gr.a().c(em.bo, (short)item.V);
            lastItemId = item.V;
            lastItemAt = now;
            lastFeedAt = now;
            HsoLog.i("pet an: cho an \"" + item.g + "\" V=" + item.V + " mau=" + item.U);
        } catch (Throwable t) {
            HsoLog.e("pet an: " + t);
        }
    }
}