/**
 * Chien dau cua mod, tach 4 che do doc lap:
 *   - specialOn  ("Tan cong DB"): gui packet skill truc tiep, CHI nham QUAI.
 *   - combatOn   ("Tu danh"): dung skill theo o cua game (cy.g.a), chi nham quai.
 *   - autoMine   ("Auto chiem mo"): bat len -> TAT toan bo danh quai; ben trong co
 *     2 muc con: attackPlayers (danh nguoi, chi nguoi KHAC CO, bo qua mo) va
 *     mineAttack (danh mo). Ca hai gui skill truc tiep len server.
 *
 * Dua vao API cua game:
 *   cm.z[tab][slot]  -> o ky nang (fx.c == fx.f la skill, fx.e la o trong)
 *   cm.d             -> tab ky nang dang chon
 *   cy.g.a(slot,true)-> dung skill o slot (tu kiem tra CD/MP/tam)
 *   cy.i             -> muc tieu hien tai
 */
public final class HsoCombat {
    /** Gui lenh danh truc tiep, khong chay chuoi animation cua player. CHI danh QUAI. */
    public static boolean specialOn = true;
    /** "Auto chiem mo": bat len -> TAT toan bo danh quai; chi con 2 muc con ben duoi. */
    public static boolean autoMine = false;
    /** Trong Auto chiem mo: danh nguoi (chi nguoi KHAC CO, bo qua mo). Mac dinh TAT. */
    public static boolean attackPlayers = false;
    /** Trong Auto chiem mo: danh mo (cQ==1, ten chua "mo"/"mine"). */
    public static boolean mineAttack = false;
    private static long lastCastAt;
    private static long lastPkAt;
    private static long lastPkLog;
    private static long lastMineLog;
    private static long lastMineAt;
    private static long lastLog;
    private static long lastChase;
    private static final HsoAdapter ADAPTER = new HsoAdapter();
    private static final int RANGE = 320;
    private static final int PK_RANGE = 380;
    private static final int MINE_RANGE = 400;
    private static final long CAST_MS = 250L;
    /** Nhip danh nguoi nhanh hon (tang toc do ra don). */
    private static final long PK_CAST_MS = 120L;
    /** Nhip danh mo. */
    private static final long MINE_CAST_MS = 200L;
    private static int slot = -1;
    private static int tab;

    private HsoCombat() {
    }

    /** Reset sau khi auto-login lai. */
    public static void reset() {
        slot = -1;
        tab = 0;
        lastCastAt = 0L;
        lastPkAt = 0L;
        lastMineAt = 0L;
        lastLog = 0L;
    }

    public static void tick(HsoState s, long now) {
        if (s.isDead) {
            return;
        }
        cm me = cy.g;
        if (me == null) {
            return;
        }

        // "Auto chiem mo": bat len -> TAT toan bo danh quai; chi con 2 muc con:
        // danh nguoi (chi nguoi KHAC CO, bo qua mo) va danh mo.
        if (autoMine) {
            if (attackPlayers) {
                bj pk = findPlayerTarget(me, PK_RANGE);
                if (pk != null) {
                    cy.i = pk;
                    if (now - lastPkAt >= PK_CAST_MS) {
                        lastPkAt = now;
                        specialCast(me, pk, now);
                    }
                    return;
                }
                if (now - lastPkLog > 5000L) {
                    lastPkLog = now;
                    logPlayers(me);
                }
            }
            if (mineAttack) {
                bj mine = findMineTarget(me, MINE_RANGE);
                if (mine != null) {
                    cy.i = mine;
                    if (now - lastMineAt >= MINE_CAST_MS) {
                        lastMineAt = now;
                        specialCast(me, mine, now);
                    }
                    return;
                }
                if (now - lastMineLog > 5000L) {
                    lastMineLog = now;
                    logMines(me);
                }
            }
            return;
        }

        // Trong pho ban: danh quai quanh cuc da (xu ly rieng).
        if (HsoDungeon.isInInstance()) {
            bj target = HsoDungeon.currentTarget(s);
            if (target == null) return;
            cy.i = target;
            chaseIfScreenOpen(me, target, now);
            if (now - lastCastAt < CAST_MS) return;
            lastCastAt = now;
            specialCast(me, target, now);
            return;
        }

        // Tan cong dac biet (DB) / Tu danh: CHI nham QUAI.
        if (!specialOn && !HsoAutoFarm.combatOn) {
            return;
        }
        bj target = (cy.i != null && validMobTarget(cy.i, me)) ? cy.i : findMobTarget(me, RANGE);
        if (target == null) {
            if (now - lastLog > 5000L) {
                lastLog = now;
                HsoLog.i("combat: khong co quai trong tam");
            }
            return;
        }
        cy.i = target;
        chaseIfScreenOpen(me, target, now);
        if (now - lastCastAt < CAST_MS) {
            return;
        }
        lastCastAt = now;
        if (specialOn) {
            specialCast(me, target, now);
        } else {
            castNext(me, now);
        }
    }

    /** Man hinh mo (vd Hanh trang) -> game khong tu chay toi muc tieu; mod tu chay toi. */
    private static void chaseIfScreenOpen(cm me, bj target, long now) {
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
    }

    /** Quai (cQ==1) hop le de danh. */
    private static boolean validMobTarget(bj b, cm me) {
        if (b == null || b.dg || b == me) {
            return false;
        }
        if (b.db == 4 || b.bD <= 0) {
            return false;
        }
        if (b.cQ != 1) {
            return false;
        }
        if (HsoAutoFarm.guildQuestOn && b instanceof bi
                && !HsoQuest.isRequiredMonster(((bi)b).y)) {
            return false;
        }
        return HsoAdapter.dist(me.bg, me.bh, b.bg, b.bh) <= RANGE;
    }

    private static bj findMobTarget(cm me, int range) {
        t all = cy.k;
        if (all == null) {
            return null;
        }
        bj best = null;
        int bestD = range + 1;
        for (int i = 0; i < all.a(); ++i) {
            Object o = all.a(i);
            if (!(o instanceof bj)) continue;
            bj b = (bj)o;
            if (!validMobTarget(b, me)) continue;
            int d = HsoAdapter.dist(me.bg, me.bh, b.bg, b.bh);
            if (d < bestD) {
                bestD = d;
                best = b;
            }
        }
        return best;
    }

    /** Nguoi choi (cm / cQ==0) co the gay sat thuong (khac co / khac team). */
    private static bj findPlayerTarget(cm me, int range) {
        t all = cy.k;
        if (all == null) {
            return null;
        }
        bj best = null;
        int bestD = range + 1;
        for (int i = 0; i < all.a(); ++i) {
            Object o = all.a(i);
            if (!(o instanceof bj)) continue;
            bj b = (bj)o;
            if (b == me || b.dg || b.db == 4 || b.bD <= 0) continue;
            if (!(b instanceof cm) && b.cQ != 0) continue;   // chi nguoi choi
            if (!canHurtPlayer(me, b)) continue;
            int d = HsoAdapter.dist(me.bg, me.bh, b.bg, b.bh);
            if (d < bestD) {
                bestD = d;
                best = b;
            }
        }
        return best;
    }

    /** Mo (cQ==1 nhung ten chua "mo"/"mine"/"quang"): doi tuong dao/quang. */
    private static bj findMineTarget(cm me, int range) {
        t all = cy.k;
        if (all == null) {
            return null;
        }
        bj best = null;
        int bestD = range + 1;
        for (int i = 0; i < all.a(); ++i) {
            Object o = all.a(i);
            if (!(o instanceof bj)) continue;
            bj b = (bj)o;
            if (b == me || b.dg || b.db == 4 || b.bD <= 0) continue;
            if (!isMineObject(b)) continue;
            int d = HsoAdapter.dist(me.bg, me.bh, b.bg, b.bh);
            if (d < bestD) {
                bestD = d;
                best = b;
            }
        }
        return best;
    }

    /** Ten hien thi cua doi tuong (quai: aa neu co, khong thi cX). */
    private static String nameOf(bj b) {
        try {
            String n = b.cX;
            if (b instanceof bi) {
                String a = ((bi)b).aa;
                if (a != null && a.length() > 0) {
                    n = a;
                }
            }
            return n == null ? "" : n;
        } catch (Throwable t) {
            return "";
        }
    }

    /** Doi tuong nay co phai "mo" khong (dua theo ten). */
    private static boolean isMineObject(bj b) {
        if (b.cQ != 1) {
            return false;
        }
        String n = nameOf(b).toLowerCase();
        return n.indexOf("m\u1ecf") >= 0
                || n.indexOf("mine") >= 0
                || n.indexOf("qu\u1eb7ng") >= 0;
    }

    /** Dump cac doi tuong cQ==1 quanh day de biet ten "mo" chinh xac. */
    private static void logMines(cm me) {
        try {
            t all = cy.k;
            if (all == null) return;
            StringBuffer sb = new StringBuffer("combat mo: chua thay mo.");
            for (int i = 0; i < all.a() && i < 25; ++i) {
                Object o = all.a(i);
                if (!(o instanceof bj)) continue;
                bj b = (bj)o;
                if (b == me || b.dg || b.bD <= 0) continue;
                if (b.cQ != 1) continue;
                int y = (b instanceof bi) ? ((bi)b).y : -1;
                sb.append(" \"").append(nameOf(b)).append("\"(cP=").append(b.cP)
                  .append(" y=").append(y).append(" dG=").append(b.dG)
                  .append(" hp=").append(b.bD).append(" cR=").append(b.cR)
                  .append(" d=").append(HsoAdapter.dist(me.bg, me.bh, b.bg, b.bh)).append(")");
            }
            HsoLog.i(sb.toString());
        } catch (Throwable t) {
            HsoLog.e("mo dump: " + t);
        }
    }

    /**
     * Co danh duoc nguoi choi nay khong. Uu tien game (me.e = khac co/do sat...),
     * du phong "khac co danh": ca hai dang bat co (cR >= 0) nhung KHAC mau co.
     */
    private static boolean canHurtPlayer(cm me, bj b) {
        try {
            if (me.e(b)) {
                return true;
            }
        } catch (Throwable t) {
            // ignore
        }
        try {
            if (me.cR >= 0 && b.cR >= 0 && me.cR != b.cR) {
                return true;
            }
        } catch (Throwable t) {
            // ignore
        }
        return false;
    }

    /** Dump nguoi choi quanh day de chan doan vi sao PK khong danh. */
    private static void logPlayers(cm me) {
        try {
            t all = cy.k;
            if (all == null) return;
            StringBuffer sb = new StringBuffer("combat PK: khong co muc tieu. myFlag=" + me.cR);
            for (int i = 0; i < all.a() && i < 20; ++i) {
                Object o = all.a(i);
                if (!(o instanceof bj)) continue;
                bj b = (bj)o;
                if (b == me || b.dg || b.db == 4 || b.bD <= 0) continue;
                if (b.cQ == 1 || b.cQ == 2) continue;   // bo quai / NPC
                boolean h = false;
                try { h = me.e(b); } catch (Throwable t) { }
                sb.append(" [").append(b.getClass().getName()).append(" cP=").append(b.cP)
                  .append(" cQ=").append(b.cQ).append(" cR=").append(b.cR)
                  .append(" cU=").append(b.cU).append(" e=").append(h)
                  .append(" d=").append(HsoAdapter.dist(me.bg, me.bh, b.bg, b.bh)).append("]");
            }
            HsoLog.i(sb.toString());
        } catch (Throwable t) {
            HsoLog.e("PK dump: " + t);
        }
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
     * Dung skill theo O KY NANG CUA GAME (nhu nguoi choi bam) de:
     *   - CO HIEU UNG chieu (de biet dang danh),
     *   - game tu gui dung lenh len server (nguoi: cmd 6, quai/mo: cmd 9),
     *   - game tu kiem tra CD/MP/tam.
     * Chon o ke tiep co skill (bo qua o trong / binh mau) roi dung.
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
            int oldTab = cm.d;
            cm.d = tab;
            try {
                me.a(slot, true);
            } catch (Throwable t) {
                HsoLog.e("combat special cast: " + t);
            } finally {
                cm.d = oldTab;
            }
            if (now - lastLog > 2000L) {
                lastLog = now;
                HsoLog.i("combat special: slot=" + slot + " tab=" + tab + " target="
                        + (target == null ? "-" : ("" + target.cP))
                        + " cQ=" + (target == null ? "-" : ("" + target.cQ))
                        + (attackPlayers ? " PK" : "")
                        + " screen=" + (er.b == null ? "-" : er.b.getClass().getName()));
            }
            return;
        }
    }
}
