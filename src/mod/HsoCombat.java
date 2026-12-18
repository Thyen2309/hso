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
    /** Gui lenh danh truc tiep, khong chay chuoi animation cua player. CHI danh QUAI. Mac dinh TAT. */
    public static boolean specialOn = false;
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
    /** Chase ngan: bat dau di toi muc tieu khi xa hon CHASE_STOP px. */
    private static final int CHASE_STOP = 150;
    private static long lastShortChase;
    private static int slot = -1;
    private static int tab;
    /** Chieu nguoi dung chon (tab/slot), -1 = tu dong uu tien skill that. */
    public static int pickTab = -1;
    public static int pickSlot = -1;

    private HsoCombat() {
    }

    /** Reset sau khi auto-login lai. */
    public static void reset() {
        slot = -1;
        tab = 0;
        pickTab = -1;
        pickSlot = -1;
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
        if (HsoSpeed.on()) {
            HsoSpeed.clampCooldowns();
        }

        // "Auto chiem mo": bat len -> TAT toan bo danh quai; chi con 2 muc con:
        // danh nguoi (chi nguoi KHAC CO, bo qua mo) va danh mo.
        if (autoMine) {
            if (attackPlayers) {
                bj pk = findPlayerTarget(me, PK_RANGE);
                if (pk != null) {
                    cy.i = pk;
                    if (chaseShort(me, pk, now)) {
                        return;
                    }
                    if (now - lastPkAt >= HsoSpeed.castMs(PK_CAST_MS)) {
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
                    if (chaseShort(me, mine, now)) {
                        return;
                    }
                    if (now - lastMineAt >= HsoSpeed.castMs(MINE_CAST_MS)) {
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
            if (now - lastCastAt < HsoSpeed.castMs(CAST_MS)) return;
            lastCastAt = now;
            specialCast(me, target, now);
            return;
        }

        // Tan cong dac biet (DB) / Tu danh / tang toc: CHI nham QUAI.
        if (!specialOn && !HsoAutoFarm.combatOn && !HsoSpeed.on()) {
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
        if (chaseShort(me, target, now)) {
            return;
        }
        if (now - lastCastAt < HsoSpeed.castMs(CAST_MS)) {
            return;
        }
        lastCastAt = now;
        if (specialOn || HsoSpeed.on()) {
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

    /**
     * Chase ngan: neu muc tieu xa hon CHASE_STOP va khong dang di theo lo trinh
     * (GoMap/Goback), tu buoc toi de vao tam danh (damage moi an).
     * Tra ve true neu dang di toi (nen bo qua danh trong tick nay).
     */
    private static boolean chaseShort(cm me, bj target, long now) {
        try {
            if (target == null || me.dl != null) {
                return false;
            }
            if (HsoAutoFarm.isNavigating()) {
                return false;
            }
            int d = HsoAdapter.dist(me.bg, me.bh, target.bg, target.bh);
            if (d > CHASE_STOP && now - lastShortChase > 400L) {
                lastShortChase = now;
                ADAPTER.moveTo(target.bg, target.bh);
                return true;
            }
        } catch (Throwable t) {
            // ignore
        }
        return false;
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
            gc sk = ga.e(f.a);
            if (sk == null || (sk.e != 0 && sk.e != 1)) {
                continue;   // bo qua buff / ho tro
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
        // Neu da chon 1 chieu co dinh -> dung dung no (khi da het hoi chieu).
        if (pickTab >= 0 && pickSlot >= 0) {
            fx picked = skillAt(pickTab, pickSlot);
            if (picked != null && isReady(picked.a)) {
                slot = pickTab;
                tab = pickSlot;
                castSkill(me, target, picked, now);
                return;
            }
        }
        // Nguoc lai: XOAY qua TAT CA skill danh (bo buff/ho tro), chi dung khi HET HOI CHIEU.
        for (int tries = 0; tries < 18; ++tries) {
            ++slot;
            if (slot >= 6) {
                slot = 0;
                ++tab;
                if (tab >= 3) {
                    tab = 0;
                }
            }
            fx f = skillAt(tab, slot);
            if (f == null || !isReady(f.a)) {
                continue;
            }
            castSkill(me, target, f, now);
            return;
        }
    }

    /** Chieu da het hoi chieu chua (cm.u[skillId].c <= 0). */
    private static boolean isReady(int skillId) {
        if (cm.u == null || skillId < 0 || skillId >= cm.u.length) {
            return true;
        }
        aq q = cm.u[skillId];
        return q == null || q.c <= 0;
    }

    /** Dung 1 chieu (theo mode toc do) + log. */
    private static void castSkill(cm me, bj target, fx f, long now) {
        int oldTab = cm.d;
        cm.d = tab;
        try {
            if (HsoSpeed.mode == HsoSpeed.DIRECT) {
                directCast(me, target, f, now);
            } else {
                if (HsoSpeed.mode == HsoSpeed.EFFECT) {
                    HsoSpeed.prepare(me, f.a);
                }
                me.a(slot, true);
            }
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
                    + " hp=" + (target == null ? "-" : ("" + target.bD))
                    + " skill=" + (ga.e(f.a) == null ? "?" : ga.e(f.a).c)
                    + (attackPlayers ? " PK" : "")
                    + " speed=" + HsoSpeed.mode
                    + " screen=" + (er.b == null ? "-" : er.b.getClass().getName()));
        }
    }

    /** O ky nang tai (tab,slot) neu la skill DANH (gc.e == 0/1), bo qua buff/ho tro. */
    private static fx skillAt(int tabIdx, int slotIdx) {
        if (tabIdx < 0 || tabIdx >= 3 || slotIdx < 0 || slotIdx >= 6) {
            return null;
        }
        fx[] bar = cm.z[tabIdx];
        if (bar == null || slotIdx >= bar.length) {
            return null;
        }
        fx f = bar[slotIdx];
        if (f == null || f.c != fx.f) {
            return null;
        }
        gc sk = ga.e(f.a);
        if (sk == null || (sk.e != 0 && sk.e != 1)) {
            return null;
        }
        return f;
    }

    /** Tim o skill DANH dau tien; uu tien skill that (gc.e==1) truoc danh thuong/melee (e==0). */
    private static fx findAttackSkill() {
        for (int want = 1; want >= 0; --want) {
            for (int t = 0; t < 3; ++t) {
                fx[] bar = cm.z[t];
                if (bar == null) {
                    continue;
                }
                for (int s = 0; s < bar.length && s < 6; ++s) {
                    fx f = skillAt(t, s);
                    if (f == null) {
                        continue;
                    }
                    gc sk = ga.e(f.a);
                    if (sk != null && sk.e == want) {
                        slot = s;
                        tab = t;
                        return f;
                    }
                }
            }
        }
        return null;
    }

    /** Ten chieu dang chon (null = tu dong). */
    public static String selectedSkillName() {
        if (pickTab < 0 || pickSlot < 0) {
            return null;
        }
        return skillName(pickTab, pickSlot);
    }

    private static String skillName(int tabIdx, int slotIdx) {
        fx f = skillAt(tabIdx, slotIdx);
        if (f == null) {
            return "?";
        }
        gc g = ga.e(f.a);
        return g == null ? "?" : g.c;
    }

    /** Doi chieu dang chon: tu dong -> skill danh 1 -> 2 -> ... -> tu dong. */
    public static void cycleSkill() {
        int[] ts = new int[18];
        int[] ss = new int[18];
        int n = 0;
        for (int t = 0; t < 3; ++t) {
            fx[] bar = cm.z[t];
            if (bar == null) {
                continue;
            }
            for (int s = 0; s < bar.length && s < 6; ++s) {
                if (skillAt(t, s) != null && n < 18) {
                    ts[n] = t;
                    ss[n] = s;
                    ++n;
                }
            }
        }
        if (n == 0) {
            pickTab = -1;
            pickSlot = -1;
            HsoLog.i("chon chieu: khong co skill danh");
            return;
        }
        int cur = -1;
        for (int i = 0; i < n; ++i) {
            if (ts[i] == pickTab && ss[i] == pickSlot) {
                cur = i;
                break;
            }
        }
        int next = cur + 1;
        if (next >= n) {
            pickTab = -1;
            pickSlot = -1;
            HsoLog.i("chon chieu: tu dong");
            return;
        }
        pickTab = ts[next];
        pickSlot = ss[next];
        HsoLog.i("chon chieu: tab=" + pickTab + " slot=" + pickSlot
                + " \"" + skillName(pickTab, pickSlot) + "\"");
    }

    /**
     * Ban thang packet len server (khong qua animation -> khong hieu ung):
     *   - nguoi choi (cQ==0): cmd 6  (gr.b)
     *   - quai / mo (cQ!=0): cmd 9  (gr.a)
     */
    private static void directCast(cm me, bj target, fx f, long now) {
        try {
            t targets = me.a(f.a, target);
            if (targets == null || targets.a() <= 0) {
                targets = new t("mod target");
                targets.a(new cd((short)target.cP, (byte)target.cQ));
            }
            if (target.cQ == 0) {
                gr.a().b(targets, (byte)f.a);
            } else {
                gr.a().a(targets, (byte)f.a);
            }
            HsoSpeed.applyCooldown(f.a);
        } catch (Throwable t) {
            HsoLog.e("combat direct cast: " + t);
        }
    }
}
