/**
 * Tu danh khi dung yen: chon quai gan nhat va dung lan luot cac skill
 * tren thanh ky nang (3 tab x 5 o), giong nhu bam phim nong.
 *
 * Dua vao API cua game:
 *   cm.z[tab][slot]  -> o ky nang (fx.c == fx.f la skill, fx.e la o trong)
 *   cm.d             -> tab ky nang dang chon
 *   cy.g.a(slot,true)-> dung skill o slot (tu kiem tra CD/MP/tam)
 *   cy.i             -> muc tieu hien tai
 */
public final class HsoCombat {
    private static long lastCastAt;
    private static long lastLog;
    private static int slot = -1;
    private static int tab;

    private HsoCombat() {
    }

    /** Reset sau khi auto-login lai. */
    public static void reset() {
        slot = -1;
        tab = 0;
        lastCastAt = 0L;
        lastLog = 0L;
    }

    public static void tick(HsoState s, long now) {
        if (!HsoAutoFarm.combatOn || s.isDead || s.moving) {
            return;
        }
        if (HsoAutoFarm.spot == null || s.mapId != HsoAutoFarm.spot.mapId) {
            return;
        }
        // Chi danh khi da o gan bai farm (tranh danh doc duong).
        if (HsoAdapter.dist(s.x, s.y, HsoAutoFarm.spot.x, HsoAutoFarm.spot.y)
                > HsoConfig.FARM_RADIUS_PX + 60) {
            return;
        }
        cm me = cy.g;
        if (me == null) {
            return;
        }
        if (!validTarget(cy.i, me)) {
            bj target = findTarget(me, 280);
            if (target == null) {
                if (now - lastLog > 5000L) {
                    lastLog = now;
                    HsoLog.i("combat: khong co quai trong tam");
                }
                return;
            }
            cy.i = target;
        }
        if (now - lastCastAt < 250L) {
            return;
        }
        lastCastAt = now;
        castNext(me, now);
    }

    private static boolean validTarget(bj b, cm me) {
        if (b == null || b.cQ != 1 || b.dg) {
            return false;
        }
        if (b.db == 4 || b.bD <= 0) {
            return false;
        }
        return HsoAdapter.dist(me.bg, me.bh, b.bg, b.bh) <= 320;
    }

    private static bj findTarget(cm me, int range) {
        t all = cy.k;
        if (all == null) {
            return null;
        }
        bj best = null;
        int bestD = range + 1;
        for (int i = 0; i < all.a(); ++i) {
            Object o = all.a(i);
            if (!(o instanceof bj)) {
                continue;
            }
            bj b = (bj)o;
            if (b.cQ != 1 || b.dg || b.db == 4 || b.bD <= 0) {
                continue;
            }
            int d = HsoAdapter.dist(me.bg, me.bh, b.bg, b.bh);
            if (d < bestD) {
                bestD = d;
                best = b;
            }
        }
        return best;
    }

    /** Chon o ky nang ke tiep co skill (bo qua o trong / binh mau) va dung. */
    private static void castNext(cm me, long now) {
        for (int tries = 0; tries < 15; ++tries) {
            ++slot;
            if (slot >= 5) {
                slot = 0;
                ++tab;
                if (tab >= 3) {
                    tab = 0;
                }
            }
            fx[] bar = cm.z[tab];
            if (bar == null || slot >= bar.length) {
                continue;
            }
            fx f = bar[slot];
            if (f == null || f.c != fx.f) {
                continue;
            }
            int oldTab = cm.d;
            cm.d = tab;
            try {
                me.a(slot, true);
            } catch (Throwable t) {
                HsoLog.e("combat cast: " + t);
            } finally {
                cm.d = oldTab;
            }
            if (now - lastLog > 2000L) {
                lastLog = now;
                HsoLog.i("combat: dung skill tab=" + tab + " slot=" + slot + " target=" + (cy.i == null ? "-" : ("" + cy.i.cP)));
            }
            return;
        }
    }
}