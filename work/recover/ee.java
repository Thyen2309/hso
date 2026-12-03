/*
 * Decompiled with CFR 0.152.
 */
import com.silverknight.TemMidlet;

public class ee
extends dx {
    t aQ = new t("TabConfig vecConfig");
    int aR;
    int aS;
    int aT;
    int aU;
    eo aV;
    eo aW;
    eo aX;
    eo aY;
    eo aZ;
    eo ba;
    eo bb;
    eo bc;
    eo bd;
    eo be;
    eo bf;
    eo bg;
    eo bh;
    eo bi;
    public static eo bj;
    public static eo bk;
    public static eo bl;
    public static eo bm;
    public static eo bn;
    dw bo;
    dt bp;
    String bq = "";

    public ee(String string, t t2, byte by2) {
        this.a = by2;
        this.Z = string;
        this.aQ = t2;
        this.X = this.D + dx.aa + dx.ab * 3;
        this.Y = this.E + er.af / 5 + dx.aa;
        this.aR = dx.U / 2;
        this.aS = dx.U - dx.ab * 2;
        if (this.aS > 130) {
            this.aS = 130;
        }
        this.aU = er.ai;
        if (er.I) {
            this.aU = 28;
        }
        this.ak = new eo(fr.al, -1, this);
        this.aV = new eo(fr.ab, 0, this);
        this.aW = new eo(fr.do, 4, this);
        bk = new eo(fr.dB, 7, this);
        this.aY = new eo(fr.cu, 10, this);
        this.aZ = new eo(fr.dq, 11, this);
        this.ba = new eo(fr.dG, 12, this);
        bj = new eo(fr.fk, 13, this);
        bl = new eo(fr.fA, 14, this);
        this.bb = new eo(fr.gd, 15, this);
        this.bc = new eo(fr.gq, 16, this);
        this.bd = new eo(fr.ev + " " + fr.cm, 19, this);
        bm = new eo(fr.hm + "", 37, this);
        if (r.a) {
            this.be = new eo(fr.gG, 36, this);
        }
        this.bf = new eo(fr.w, 40, this);
        this.bg = new eo(fr.e, 45, this);
        this.bh = new eo(fr.c, 46, this);
        this.bi = new eo(fr.b, 47, this);
        this.bi.a = dh.aA == 0 ? fr.b : fr.a;
        this.b();
    }

    public void b() {
        t t2 = new t("TabConfig mcmdTest");
        if (er.I) {
            if (cy.s.a >= 0) {
                t2.a(cy.b().M);
            }
            t2.a(this.aY);
            if (cy.g.dm != null) {
                t2.a(bl);
            }
            if (cm.S != null) {
                t2.a(cy.b().D);
            }
            t2.a(this.bc);
            if (r.a) {
                t2.a(this.be);
            }
            if (c.a) {
                t2.a(bn);
            }
            if (cy.g.fn != -1) {
                t2.a(bm);
            }
        } else if (this.a == 7) {
            String string = fr.dc + " " + fr.da;
            if (cy.g.cR != 0) {
                string = fr.db + " " + fr.da;
            }
            cy.b().L.a = string;
            t2.a(cy.b().K);
            t2.a(cy.b().L);
            t2.a(this.aZ);
            if (cy.s.a >= 0) {
                t2.a(cy.b().M);
            }
            t2.a(this.aY);
            if (cy.g.bM >= 10) {
                t2.a(this.bd);
            }
            t2.a(this.aW);
        } else if (this.a == 11) {
            t2.a(cy.b().I);
            ee.bj.a = fr.fk;
            if (dh.t > 0) {
                ee.bj.a = fr.fk + "*";
            }
            t2.a(bj);
            if (cy.g.dm != null) {
                t2.a(bl);
            }
            if (cm.S != null) {
                t2.a(cy.b().D);
            }
            t2.a(cy.b().G);
            t2.a(this.bb);
            t2.a(this.bc);
            if (cy.g.fn != -1) {
                t2.a(bm);
            }
        }
        t2.a(this.bf);
        t2.a(this.bg);
        t2.a(this.bh);
        if (!s.l) {
            t2.a(this.bi);
        }
        this.aQ = t2;
        int n2 = this.aQ.a() * this.aU - dx.V;
        if (n2 < 0) {
            n2 = 0;
        }
        this.aT = 0;
        if (!er.I) {
            this.gT = this.ak;
            this.gS = this.aV;
        } else {
            this.aT = -1;
        }
        this.bo = new dw(this.X, this.Y, dx.U, dx.V, this.aU, this.aQ.a(), n2, this.aT, this.aQ);
        df.aX.a(0, n2, 0, 0);
        super.b();
    }

    public void c() {
        dx.ac = 0;
        this.aT = 0;
        super.c();
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                this.c();
                break;
            }
            case 0: {
                eo eo2;
                if (this.aT <= -1 || (eo2 = (eo)this.aQ.a(this.aT)) == null) break;
                if (eo2.d != null) {
                    eo2.d.a();
                    break;
                }
                if (eo2.e != null) {
                    eo2.e.a((int)eo2.f, eo2.g);
                    break;
                }
                er.b.c(eo2.f, eo2.g);
                break;
            }
            case 4: {
                cy.g.ad();
                e.a().c();
                er.d.a();
                cy.g = new cm(0, 0, "unname", 0, 0);
                gp.c = 0L;
                gp.d = false;
                gp.b = false;
                dz.aT = false;
                break;
            }
            case 6: {
                es.a();
                break;
            }
            case 7: {
                dh.ax = !dh.ax;
                bm.c();
                ee.bk.a = dh.ax ? fr.dB + fr.dC : fr.dB + fr.dD;
                er.aa = false;
                dh.n();
                break;
            }
            case 9: {
                gr.a().d((byte)n3);
                break;
            }
            case 10: {
                er.b(fr.dZ, fr.cu);
                break;
            }
            case 11: {
                cy.b().q();
                break;
            }
            case 13: {
                er.j.f();
                er.j.a(er.b);
                break;
            }
            case 14: {
                if (cy.g.dm == null) break;
                gr.a().b((byte)15, cy.g.dm.b);
                er.a(fr.aN, new eo(fr.ac, -1));
                break;
            }
            case 15: {
                gi.b().a();
                break;
            }
            case 16: {
                this.bp = new dt();
                this.bp.a(fr.gf, new eo(fr.aE, 17, this), false, fr.gq);
                er.x = this.bp;
                break;
            }
            case 17: {
                this.bq = this.bp.a.l();
                if (this.bq == null || this.bq.length() <= 0) break;
                er.c(fr.ge + " (" + fr.gh + em.bz + " " + fr.cm + ")" + fr.gp + "\n" + this.bq, new eo(fr.aE, 18, this));
                break;
            }
            case 18: {
                gr.a().c(this.bq);
                er.l();
                break;
            }
            case 19: {
                if (s.h()) {
                    t t2 = new t("Menu2 vec2");
                    for (int i2 = 0; i2 < TemMidlet.google_listGems.length; ++i2) {
                        eo eo3 = new eo(TemMidlet.google_listGems[i2], 20, i2, (ez)this);
                        eo3.a(ez.hD, 1, 1);
                        t2.a(eo3);
                    }
                    er.t.a(t2, 2, fr.ev, false, null);
                    break;
                }
                if (TemMidlet.currentIAPStore == 1) {
                    t t3 = new t("TabConfig vec");
                    for (int i3 = 0; i3 < TemMidlet.listGems.length; ++i3) {
                        eo eo4 = new eo(TemMidlet.listGems[i3], 20, i3, (ez)this);
                        eo4.a(ez.hD, 1, 1);
                        t3.a(eo4);
                    }
                    er.t.a(t3, 2, fr.ev, false, null);
                    break;
                }
                if (TemMidlet.currentIAPStore == 2) {
                    if (b.a) {
                        if (er.S > 0) {
                            t t4 = new t("Menu2 vec2");
                            for (int i4 = 0; i4 < TemMidlet.google_listGems.length; ++i4) {
                                eo eo5 = new eo(TemMidlet.google_listGems[i4], 20, i4, (ez)this);
                                eo5.a(ez.hD, 1, 1);
                                t4.a(eo5);
                            }
                            er.t.a(t4, 2, fr.ev, false, null);
                            return;
                        }
                        if (er.S <= 0) {
                            er.a(fr.l);
                            return;
                        }
                    }
                    t t5 = new t("TabConfig vec2");
                    for (int i5 = 0; i5 < TemMidlet.google_listGems.length; ++i5) {
                        eo eo6 = new eo(TemMidlet.google_listGems[i5], 20, i5, (ez)this);
                        eo6.a(ez.hD, 1, 1);
                        t5.a(eo6);
                    }
                    er.t.a(t5, 2, fr.ev, false, null);
                    break;
                }
                gr.a().i((byte)-56);
                er.a(fr.aQ);
                break;
            }
            case 20: {
                if (s.h()) {
                    TemMidlet.makePurchase(TemMidlet.google_productIds[n3]);
                    break;
                }
                if (TemMidlet.currentIAPStore == 1) {
                    if (TemMidlet.isBlockNOKIAStore) {
                        er.a("Comming soon !");
                        break;
                    }
                    if (TemMidlet.isBlockNOKIAStore) break;
                    er.a(fr.aQ, new eo(fr.ac, -1));
                    TemMidlet.makePurchase(TemMidlet.productIds[0]);
                    break;
                }
                if (TemMidlet.currentIAPStore != 2) break;
                TemMidlet.makePurchase(TemMidlet.google_productIds[n3]);
                break;
            }
            case 36: {
                er.h();
                break;
            }
            case 37: {
                t t6 = new t("TabConfig vec3");
                t6.a(new eo(fr.hf, 38, this));
                t6.a(new eo(fr.aC, 39, this));
                er.a(fr.hn, t6);
                break;
            }
            case 38: {
                gr.a().j((byte)-1);
                this.i();
                break;
            }
            case 39: {
                this.i();
                break;
            }
            case 40: {
                if (!s.l) {
                    if (!cy.ao) {
                        t t7 = new t();
                        eo eo7 = new eo(fr.hf, 41, this);
                        eo eo8 = new eo(fr.hg, 42, this);
                        t7.a(eo7);
                        t7.a(eo8);
                        er.a(fr.q, t7);
                        break;
                    }
                    t t8 = new t();
                    eo eo9 = new eo(fr.hf, 43, this);
                    eo eo10 = new eo(fr.hg, 42, this);
                    t8.a(eo9);
                    t8.a(eo10);
                    er.a(fr.p, t8);
                    break;
                }
                if (!cy.ao && !cy.ap) {
                    t t9 = new t();
                    eo eo11 = new eo(fr.m, 41, this);
                    eo eo12 = new eo(fr.n, 44, this);
                    t9.a(eo11);
                    t9.a(eo12);
                    er.t.a(t9, 2, fr.w, false, null);
                    break;
                }
                t t10 = new t();
                eo eo13 = new eo(fr.hf, 43, this);
                eo eo14 = new eo(fr.hg, 42, this);
                t10.a(eo13);
                t10.a(eo14);
                er.a(fr.p, t10);
                break;
            }
            case 41: {
                cy.ao = true;
                this.bf.a = fr.o;
                er.l();
                break;
            }
            case 42: {
                er.l();
                break;
            }
            case 43: {
                cy.ao = false;
                cy.ap = false;
                this.bf.a = fr.w;
                er.l();
                break;
            }
            case 44: {
                cy.ap = true;
                this.bf.a = fr.o;
                er.l();
                break;
            }
            case 45: {
                gr.a().d((byte)5, (byte)0);
                break;
            }
            case 46: {
                if (bj.cA == 0) {
                    bj.cA = 1;
                    this.bh.a = fr.d;
                    break;
                }
                bj.cA = 0;
                this.bh.a = fr.c;
                break;
            }
            case 47: {
                if (dh.aA == 0) {
                    dh.aA = 1;
                    this.bi.a = fr.a;
                    dh.p = 85;
                    dh.ab[1][0] = 38;
                } else {
                    dh.aA = 0;
                    this.bi.a = fr.b;
                    dh.p = 55;
                    dh.ab[1][0] = 8;
                }
                dh.c();
                fa.c();
            }
        }
    }

    public void i() {
        if (er.x != null) {
            er.x = null;
        } else {
            er.y = null;
        }
    }

    public void b(n n2) {
        n2.a(this.X, this.Y, dx.U, dx.V);
        n2.e();
        n2.b(this.X, this.Y, dx.U, dx.V);
        n2.a(0, -this.bo.i);
        if (dx.ac == 1 && this.aT > -1) {
            this.a(n2);
        }
        for (int i2 = 0; i2 < this.aQ.a(); ++i2) {
            eo eo2 = (eo)this.aQ.a(i2);
            m.s.a(n2, eo2.a, this.X + this.aR, this.Y + this.aU / 2 + i2 * this.aU - 6, 2, true);
            if (i2 >= this.aQ.a() - 1) continue;
            n2.a(dx.ax[4]);
            n2.c(this.X + 8, this.Y + (i2 + 1) * this.aU - 1, dx.U - 16, 1, true);
        }
        n.a(n2);
        n2.d();
        n2.c();
    }

    public void a(n n2) {
        n2.a(dx.ax[5]);
        n2.c(this.X + this.aR - this.aS / 2 - 1, this.Y + this.aT * this.aU + this.aU / 2 - 11, this.aS + 2, 22, false);
        if (er.J) {
            dx.a(n2, this.X + this.aR - this.aS / 2, this.Y + this.aT * this.aU + this.aU / 2 - 10, this.aS, 20, 4);
        } else {
            for (int i2 = 0; i2 <= this.aS / 24; ++i2) {
                int n3 = this.X + this.aR - this.aS / 2 + 24 * i2;
                if (i2 == this.aS / 24) {
                    n3 = this.X + this.aR + this.aS / 2 - 24;
                }
                n2.a(dx.af[8], 0, 0, 24, 20, 0, n3, this.Y + this.aT * this.aU + this.aU / 2 - 10, 0, false);
            }
        }
    }

    public void h() {
        df.aX.a();
        if (dx.ac == 1) {
            if (er.t.a || er.x != null || er.y != null || er.b != er.B) {
                return;
            }
            this.bo.c();
            this.aT = this.bo.g;
            if (this.aT >= this.aQ.a()) {
                this.aT = -1;
                this.bo.g = -1;
            }
        }
    }

    public void a_() {
        if (dx.ac == 1 && (er.ax[4] || er.ax[6])) {
            dx.ac = 0;
            this.aT = 0;
            er.g(4);
            er.g(6);
        }
        super.a_();
    }
}

