/**
 * Tu dong cho pet an do trong hanh trang, loc theo mau.
 *
 * Game (da kiem tra):
 *   - Pet la vat pham cj co ax.u == 9, nam trong ax.ak (tui pet) hoac ax.ai.
 *   - Do trong hanh trang: ax.ai.
 *   - Lenh cho an (tu dialog "Cho an" -> chon do):
 *       gr.a().a((short)pet.V, (short)item.V, (byte)item.u, src)
 *     (cmd 45; src = dz.aM: 0 = pet o tui pet, 1 = pet o hanh trang)
 *   - Mau do = ax.U: 1 xanh, 2 vang, 3 tim, 4 cam (>=20 la do nang cap).
 *
 * Menu (HsoAutoFarm.petFeedState): 0 tat | 1 xanh | 2 vang | 3 tim | 4 cam
 * Loc "tu mau do tro xuong": xanh=1; vang=1..2; tim=1..3; cam=tat ca.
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
        if (now - lastFeedAt < 1200L) {
            return;
        }

        // Tim pet: uu tien tui pet (ax.ak), roi pet vua mo (dz.aL), roi hanh trang.
        ax pet = findPet(ax.ak);
        byte src = 0;
        if (pet == null && dz.aL != null && dz.aL.u == 9 && dz.aL.V > 0) {
            pet = dz.aL;
            src = dz.aM;
        }
        if (pet == null) {
            pet = findPet(ax.ai);
            src = 1;
        }
        if (pet == null) {
            if (now - lastLog > 8000L) {
                lastLog = now;
                HsoLog.i("pet an: chua tim thay pet (u=9)");
            }
            return;
        }

        t inv = ax.ai;
        if (inv == null) {
            return;
        }
        int state = HsoAutoFarm.petFeedState;
        int n = inv.a();
        StringBuffer dbg = null;
        for (int i = 0; i < n; ++i) {
            Object o = inv.a(i);
            if (!(o instanceof ax)) {
                continue;
            }
            ax item = (ax)o;
            if (item.u == 9) {
                continue; // pet / vat pham pet, khong dem cho an
            }
            if (item.V <= 0 || item.V == pet.V) {
                continue;
            }
            if (item.f()) {
                continue; // dang mac / khoa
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
            feed(pet, src, item, now);
            return;
        }
        if (now - lastLog > 8000L) {
            lastLog = now;
            dbg = new StringBuffer();
            for (int i = 0; i < n && i < 6; ++i) {
                Object o = inv.a(i);
                if (o instanceof ax) {
                    ax it = (ax)o;
                    dbg.append(" [u=").append(it.u).append(",mau=").append(it.U)
                            .append(",ab=").append(it.ab).append("]\"").append(it.g).append("\"");
                }
            }
            HsoLog.i("pet an: khong co do phu hop (muc " + state + ") pet=" + pet.V + " items=" + dbg.toString());
        }
    }

    private static ax findPet(t v) {
        if (v == null) {
            return null;
        }
        for (int i = 0; i < v.a(); ++i) {
            Object o = v.a(i);
            if (o instanceof ax) {
                ax a = (ax)o;
                if (a.u == 9 && a.V > 0) {
                    return a;
                }
            }
        }
        return null;
    }

    private static void feed(ax pet, byte src, ax item, long now) {
        try {
            gr.a().a((short)pet.V, (short)item.V, (byte)item.u, src);
            lastItemId = item.V;
            lastItemAt = now;
            lastFeedAt = now;
            HsoLog.i("pet an: cho an \"" + item.g + "\" V=" + item.V + " mau=" + item.U
                    + " pet=" + pet.V + " src=" + src);
        } catch (Throwable t) {
            HsoLog.e("pet an: " + t);
        }
    }
}