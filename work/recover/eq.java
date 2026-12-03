/*
 * Decompiled with CFR 0.152.
 */
public class eq {
    public static void a() {
        int n2;
        dh.a();
        ez.hq = p.c("/interface/lock.img");
        ez.hp = p.c("/interface/glass.img");
        ez.ha = p.c("/interface/hp_mp.img");
        ez.gZ = p.c("/interface/infochar.img");
        ez.hd = p.c("/interface/backinfo.img");
        ez.hB = new fe(p.c("/interface/quest.img"), 12, 19);
        ez.hg = p.c("/interface/focusmap.img");
        ez.hb = p.c("/interface/color_hp_mp.png");
        ez.ht = p.c("/interface/color_hp_mpback.png");
        ez.hh = p.c("/interface/delayskill.img");
        ez.hi = p.c("/interface/loadimg.img");
        ez.hj = p.c("/interface/eyedie.img");
        ez.hk = p.c("/interface/hotkey.img");
        ez.hl = p.c("/interface/hotkey2.img");
        ez.hm = p.c("/interface/mess.img");
        ez.ho = p.c("/interface/gt.img");
        ez.hn = p.c("/interface/coloritem.img");
        ez.hz = new fe(p.c("/interface/iconpk.png"), 12, 12);
        ez.hA = new fe(p.c("/interface/ar.img"), 15, 15);
        ez.hy = new fe(p.c("/interface/objminimap.png"), 7, 7);
        ez.hD = new fe(p.c("/interface/screentab4.img"), 14, 14);
        ez.hx = new fe(p.c("/interface/die_char.img"), 28, 42);
        for (n2 = 0; n2 < ez.gV.length; ++n2) {
            ez.gV[n2] = p.c("/interface/tab" + n2 + ".img");
        }
        ez.gW = p.a(ez.gV[0].a);
        ez.gY = p.c("/interface/textf.img");
        bj.dx = p.c("/interface/focus.img");
        bj.dy = p.c("/interface/newfocus.png");
        bj.dz = p.c("/shadow.png");
        bj.dA = p.c("/shadow1.png");
        bj.dB = p.c("/water.img");
        ev.d();
        ez.hf = p.c("/interface/selected_hand.img");
        dz.W = new fe(p.c("/interface/waiting.img"), 18, 18);
        dd.t = s.k ? p.c("/interface/logoip.png") : p.c("/interface/logo.png");
        for (n2 = 0; n2 < dx.af.length; ++n2) {
            dx.af[n2] = p.c("/interface/screentab" + n2 + ".img");
        }
        ez.hc = p.c("/interface/popup.img");
        for (n2 = 0; n2 < ea.j.length; ++n2) {
            ea.j[n2] = p.c("/interface/chatpopup" + n2 + ".img");
        }
        dh.C = p.c("/interface/infofocus.img");
        dh.D = p.c("/interface/iconauto.img");
        dh.E = p.c("/interface/iconxp.img");
        dh.M = new fe(p.c("/interface/statusarea.png"), 11, 11);
        dh.O = new fe(p.c("/interface/levelup.img"), 11, 11);
        dn.m = new fe(ez.hg, 10, 10);
        dh.I = new fe(p.c("/interface/focusingame.img"), 32, 11);
        dh.R = new fe(p.c("/interface/event.img"), 22, 22);
        ax.w = new fe(p.c("/interface/effitemdrop.img"), 15, 15);
        ez.hC = new fe(p.c("/interface/monsample.img"), 36, 36);
        fo.y = new fe[1];
        fo.y[0] = new fe(p.c("/interface/eff_inmap0.png"), 16, 16);
        dx.ag = p.c("/interface/sk_icn.png");
        dx.ah = p.c("/interface/pk_icn.png");
        dx.ai = p.c("/interface/arena_icn.png");
        dh.bg = new fe(p.c("/interface/iconarena.png"), 18, 18);
        if (!s.l) {
            for (n2 = 0; n2 < ez.gX.length; ++n2) {
                ez.gX[n2] = p.c("/interface/hitscr" + n2 + ".png");
            }
            for (n2 = 0; n2 < dh.aJ.length; ++n2) {
                dh.aJ[n2] = p.a(ez.gX[n2].a);
                dh.aK[n2] = p.b(ez.gX[n2].a);
            }
        }
        ez.hr = p.c("/interface/rect.png");
        ew.b = new fe[4];
        int[] nArray = new int[]{72, 112, 94, 105};
        int[] nArray2 = new int[]{74, 57, 54, 63};
        for (int i2 = 0; i2 < 4; ++i2) {
            ew.b[i2] = new fe(p.c("/bg/nhabe" + (i2 + 1) + ".png"), nArray[i2], nArray2[i2]);
        }
        ez.hF = new fe(143);
        ez.hG = new fe(142);
        ez.hE = new fe(139);
        ez.hs = p.c("/interface/imgselect_1.png");
        ez.hH = new fe(p.c("/point/fgpass.png"), 14, 14);
        ez.hu = p.c("/interface/imghpsmall_back.png");
        ez.hv = p.c("/interface/imghpsmall.png");
        dh.aM = p.a(ez.ht.a);
        dh.aN = p.a(ez.hb.a);
        bj.fA = new fe[2];
        bj.fA[0] = new fe(150);
        bj.fA[1] = new fe(151);
        ez.hw = p.c("/interface/18.png");
    }
}

