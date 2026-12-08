/**
 * Tu danh khi dung yen: chon quai gan nhat va dung lan luot cac skill
 * tren thanh ky nang (3 tab x 6 o), theo cach mod mau goi skill cua game.
 *
 * Dua vao API cua game:
 *   cm.z[tab][slot]  -> o ky nang (fx.c == fx.f la skill, fx.e la o trong)
 *   cm.d             -> tab ky nang dang chon
 *   cy.g.a(slot,true)-> dung skill o slot (tu kiem tra CD/MP/tam)
 *   cy.i             -> muc tieu hien tai
 */
public final class HsoCombat {
    /** Gui lenh danh truc tiep, khong chay chuoi animation cua player. */
    public static boolean specialOn = true;
    /** Cho phep "Tan cong dac biet" danh ca nguoi choi (PK). Mac dinh BAT. */
    public static boolean attackPlayers = true;
    private static long lastCastAt;
    private static long lastLog;
    private static long lastChase;
    private static final HsoAdapter ADAPTER = new HsoAdapter();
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
        if ((!HsoAutoFarm.combatOn && !specialOn && !HsoDungeon.isInInstance()) || s.isDead) {
            return;
        }
        cm me = cy.g;
        if (me == null) {
            return;
        }
        bj target;
        if (HsoDungeon.isInInstance()) {
            target = HsoDungeon.currentTarget(s);
            if (target == null) return;
        } else {
            target = cy.i;
            // Moi tick tu kiem tra lai muc tieu: game xoa cy.i khi mo Hanh trang/menu,
            // nen phai tim lai de "Tan cong dac biet" van danh.
            if (!validTarget(target, me)) {
                target = findTarget(me, 320);
                if (target == null) {
                    if (now - lastLog > 5000L) {
                        lastLog = now;
                        HsoLog.i("combat: khong co quai trong tam");
                    }
                    return;
                }
            }
        }
        cy.i = target; // giu muc tieu (ca khi man hinh mo)
        // Man hinh mo (vd Hanh trang) -> game khong tu chay toi quai; mod tu chay toi muc tieu
        // de "Tan cong dac biet" van danh, tranh dung yen bi danh.
        try {
            if (target != null && er.b != null && er.b != er.e && me.dl == null) {
                int d = HsoAdapter.dist(me.bg, me.bh, target.bg, target.bh);
                if (d > 80 && now - lastChase > 800L) {
                    lastChase = now;
                    ADAPTER.moveTo(target.bg, target.bh);
                }
            }
        } catch (Throwable t) {
            // ignore
        }
        if (now - lastCastAt < 250L) {
            return;
        }
        lastCastAt = now;
        if (specialOn || HsoDungeon.isInInstance()) {
            specialCast(me, target, now);
        } else {
            castNext(me, now);
        }
    }

    private static boolean validTarget(bj b, cm me) {
        if (b == null || b.dg || b == me) {
            return false;
        }
        if (b.db == 4 || b.bD <= 0) {
            return false;
        }
        if (HsoDungeon.isInInstance()) return b.cQ == 1 && b instanceof bi;
        // Quái: cQ=1. Người chơi: cQ=0, nhận khi mod cho phép PK (attackPlayers)
        // và game xác nhận mục tiêu có thể gây sát thương (me.e): khác cờ/đồ sát.
        if (b.cQ != 1 && !(attackPlayers && b.cQ == 0 && me.e(b))) {
            return false;
        }
        if (b.cQ == 1 && HsoAutoFarm.guildQuestOn && b instanceof bi
                && !HsoQuest.isRequiredMonster(((bi)b).y)) {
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
            if (b == me || b.dg || b.db == 4 || b.bD <= 0) {
                continue;
            }
            if (b.cQ != 1 && !(attackPlayers && b.cQ == 0 && me.e(b))) {
                continue;
            }
            if (b.cQ == 1 && HsoAutoFarm.guildQuestOn && b instanceof bi
                    && !HsoQuest.isRequiredMonster(((bi)b).y)) {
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
        for (int tries = 0; tries < 30; ++tries) {
            ++slot;
            if (slot >= 6) {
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

    /**
     * Gui truc tiep packet skill toi server. Khong goi me.a(slot, true), vi
     * ham do khoi tao chuoi animation/di chuyen cua player.
     */
    private static void specialCast(cm me, bj target, long now) {
        for (int tries = 0; tries < 30; ++tries) {
            ++slot;
            if (slot >= 6) {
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
            try {
                int oldTab = cm.d;
                cm.d = tab;
                try {
                    // Dung API game giong mod mau: tu kiem tra skill, dich, tam va cooldown.
                t targets = me.a(f.a, target);
                if (targets == null || targets.a() <= 0) continue;
                gr.a().a(targets, (byte)f.a);
                } finally {
                    cm.d = oldTab;
                }
                if (now - lastLog > 2000L) {
                    lastLog = now;
                    HsoLog.i("combat special: slot=" + slot + " tab=" + tab + " target="
                            + (target == null ? "-" : ("" + target.cP))
                            + " screen=" + (er.b == null ? "-" : er.b.getClass().getName()));
                }
            } catch (Throwable t) {
                HsoLog.e("combat special cast: " + t);
            }
            return;
        }
    }
}
