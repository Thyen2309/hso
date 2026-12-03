/*
 * Decompiled with CFR 0.152.
 */
public class ce
extends bj {
    private ea b;
    byte[] a = new byte[]{-1, 1};

    public ce(int n2, byte by2, String string, int n3, int n4) {
        super(n2, by2, string, n3, n4);
        this.bq = 6;
        this.bm = 40;
        this.bl = 30;
        this.bD = 0;
        this.bE = 0;
        this.bF = 0;
        this.bG = 0;
        this.bx = 1;
        this.by = 2;
        this.dE = new gd();
        this.dF = new fy();
        this.bO = 0;
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                if (n3 < 0 || n3 > bl.i.a()) break;
                bl bl2 = (bl)bl.i.a(n3);
                bl2.a();
                break;
            }
            case 1: {
                if (n3 < 0 || n3 > bl.j.a()) break;
                bl bl3 = (bl)bl.j.a(n3);
                bl3.a();
                break;
            }
            case 2: {
                if (n3 < 0 || n3 > bl.k.a()) break;
                bl bl4 = (bl)bl.k.a(n3);
                bl4.b();
                break;
            }
            case 3: {
                if (n3 < 0 || n3 > bl.l.a()) break;
                bl bl5 = (bl)bl.l.a(n3);
                bl5.b();
                break;
            }
            case 4: {
                gr.a().b((byte)this.cP);
                break;
            }
            case 5: {
                this.c();
            }
        }
        super.a(n2, n3);
    }

    public void d(n n2, int n3) {
        if (cy.t.o()) {
            return;
        }
        byte by2 = cy.g.cR;
        boolean bl2 = true;
        if (cy.t.i(er.u.m) && this.cR == by2) {
            bl2 = false;
        }
        String string = this.cX;
        m m2 = m.x;
        m2 = dx.b(n3);
        boolean bl3 = true;
        int n4 = 0;
        if (this.cU == 1) {
            if (this.cR > 0) {
                bl3 = false;
            }
            n4 = 5;
        }
        int n5 = 18;
        if (dh.ax) {
            n5 = 12;
        }
        if (this.dG == 7) {
            n5 += 8;
        }
        if (this.cL && dh.ax) {
            n5 += 6;
        }
        if (this.aZ != -1) {
            bl3 = false;
        }
        if (bl3 && !this.eu) {
            m2.a(n2, string, this.bg, this.bh - this.by - this.br + this.bt - (this.bY ? 5 : 0) - this.bm - n5 - this.fk - this.bI, 2, false);
        }
        if (this.cQ == 0 && this.cU == 1 && bl3 && !this.dk) {
            m2.a(n2, fr.gs, this.bg, this.bh - this.by - this.br + this.bt - (this.bY ? 5 : 0) - this.bm - (n5 += 10) - this.fk - this.bI, 2, false);
        }
        if (this.cQ == 2 && this.dI == null) {
            ez.hB.b(this.cJ, this.bg - 6, this.bh - this.by - this.br + this.bt - this.bm - n5 - 18 - 4 + er.at / 2 % 4, 0, n2);
        }
        int n6 = 0;
        if (cm.S != null && this.dv || this.bW || this.dG == 7) {
            int n7 = 44;
            if (this.cQ == 2 || this.dG == 7) {
                n7 = this.bm + 5;
            }
            n2.a(-8714722);
            n2.c(this.bg - 20, this.bh - this.by - this.br + this.bt - n7 - n5 - this.fk - this.bI, 40, 3, false);
            n2.a(-579511);
            n2.c(this.bg - 20, this.bh - this.by - this.br + this.bt - n7 - n5 - this.fk - this.bI, 40 * this.bD / this.bE, 3, false);
            n6 += 5;
        }
        if (this.dm != null && this.cU != 1 && !this.eu) {
            this.b(n2, this.bg - 1, this.bh - this.by - this.br + this.bt - this.bm - n5 - 8 - n6 - this.fk - this.bI, 2);
            n6 += 16;
        }
        if (this.cR >= 0 && this.cQ == 0 && bl2 && !this.v()) {
            ez.hz.b(this.cR * 3 + er.at / 3 % 3, this.bg, this.bh - this.br + this.bt - this.by - (n6 += 59) + 18 - n5 + n4 - this.fk - this.bI, 0, 33, n2);
        }
    }

    public void b(n n2) {
        int n3 = 0;
        if (s.l) {
            if (this.cQ == 0) {
                if (cy.ao) {
                    this.b(n2, n3);
                    this.b(n2, this.bg, this.bh);
                    return;
                }
                if (cy.ap) {
                    this.d(n2, n3);
                    this.b(n2, this.bg, this.bh);
                    return;
                }
            }
        } else if (this.cQ == 0 && cy.ao) {
            this.b(n2, n3);
            this.b(n2, this.bg, this.bh);
            return;
        }
        if (this.cQ == 2) {
            if (this.dq == -1) {
                this.c(n2, n3);
            } else {
                this.a(n2, n3);
            }
        } else {
            this.c(n2, n3);
        }
        this.j(n2);
        this.b(n2, this.bg, this.bh);
    }

    public void b(n n2, int n3, int n4) {
        if (this.b != null && !this.b.i.equals("")) {
            this.b.b(n2);
        }
    }

    public void a_(n n2, int n3, int n4) {
        if (cy.t.o()) {
            return;
        }
        super.a_(n2, n3, n4);
    }

    public void h() {
        this.Q();
        this.ax();
        this.R();
        if (this.b != null) {
            this.b.d(this.bg, this.bh - this.bm - 30);
        }
        if (this.cV != -1) {
            if (fa.f(this.bg - this.bv) <= this.bq + this.aq() && fa.f(this.bh - this.bw) <= this.bq + this.aq()) {
                ++this.bU;
                this.dl = null;
                this.dF.a(this, this.dp, this.cV, (byte)-1);
                if (this.bU > 5) {
                    this.dF.b();
                    this.bU = 0;
                    this.cV = -1;
                }
            }
        } else {
            this.bU = 0;
        }
        if (!bj.a(this) && !this.d(this.bn, this.bo, this.bl, this.bm)) {
            this.bg = this.bn;
            this.bh = this.bo;
            this.bj = 0;
            this.bk = 0;
            if (this.db != 4) {
                this.db = 0;
            }
            return;
        }
        this.X();
        int n2 = er.u.a(this.bg + this.bj, this.bh + this.bk);
        this.d(1, n2);
        this.T();
        this.av();
        super.h();
        if (this.dQ && this.df < 70) {
            int n3;
            int n4;
            ++this.df;
            if (fa.g(3) == 1) {
                if (fa.g(2) == 1) {
                    ge.K = 103;
                }
                n2 = fa.d(1, 3);
                for (n4 = 0; n4 < n2; ++n4) {
                    n3 = fa.h(25);
                    int n5 = fa.h(30);
                    cy.a(36, this.bg + n3, this.bh + n5 - this.bm / 2);
                    if (fa.g(3) != 1) continue;
                    cy.a(9, this.bg + n3, this.bh + n5 - this.bm / 2);
                }
            }
            if (this.df >= 70) {
                for (n2 = 0; n2 < 6; ++n2) {
                    n4 = fa.h(25);
                    n3 = fa.h(30);
                    cy.a(36, this.bg + n4, this.bh + n3 - this.bm / 2);
                    if (fa.g(3) != 1) continue;
                    cy.a(9, this.bg + n4, this.bh + n3 - this.bm / 2);
                }
                cy.a(81, this.bg, this.bh - 20, 200, (short)0, (byte)0);
                this.dg = true;
                this.dQ = false;
            }
        }
    }

    public void h(int n2, int n3) {
        if (fa.f(this.bg - n2) > 2) {
            this.bk = 0;
            this.db = 1;
            if (fa.f(this.bg - n2) > this.bq + this.aq()) {
                if (this.bg > n2) {
                    this.bj = -(this.bq + this.aq());
                    this.dc = 2;
                } else {
                    this.bj = this.bq + this.aq();
                    this.dc = 3;
                }
            } else {
                this.bj = n2 - this.bg;
            }
        } else if (fa.f(this.bh - n3) > 2) {
            this.bj = 0;
            this.db = 1;
            if (fa.f(this.bh - n3) > this.bq + this.aq()) {
                if (this.bh > n3) {
                    this.bk = -(this.bq + this.aq());
                    this.dc = 1;
                } else {
                    this.bk = this.bq + this.aq();
                    this.dc = 0;
                }
            } else {
                this.bk = n3 - this.bh;
            }
        } else {
            this.bj = 0;
            this.bk = 0;
        }
    }

    public int al() {
        return this.es;
    }

    public void ac() {
        if (this.ak()) {
            eo eo2;
            if (this.cL) {
                return;
            }
            bj.a(cy.g, this);
            if (this.cK == 0) {
                gr.a().b((byte)this.al());
                return;
            }
            t t2 = new t("Other_Player menu");
            if (this.cY.length() > 0) {
                eo2 = new eo(this.cY, 4, this);
                t2.a(eo2);
            }
            if (this.b()) {
                eo2 = new eo(fr.aD, 5, this);
                t2.a(eo2);
            }
            er.t.a(t2, 2, fr.ar, false, null);
        } else if (this.cQ == 0 && this.cU == 0) {
            t t3 = new t("Other_Player menu2");
            t3.a(cy.b().z);
            t3.a(cy.b().x);
            t3.a(cy.b().y);
            if (cm.S == null || cm.S.b.a() < 5) {
                t3.a(cy.b().A);
            }
            t3.a(cy.b().E);
            if (ge.N != 1 && ge.N != 2) {
                t3.a(cy.b().P);
            }
            if (cy.g.dm != null && cy.g.dm.a()) {
                t3.a(cy.b().S);
            }
            t t4 = this.ag();
            t4.b(this, 0);
            er.t.a(t3, 2, fr.ar, true, t4);
        }
    }

    public boolean b() {
        bl bl2;
        int n2;
        for (n2 = 0; n2 < bl.i.a(); ++n2) {
            bl2 = (bl)bl.i.a(n2);
            if (bl2.p != this.cP) continue;
            return true;
        }
        for (n2 = 0; n2 < bl.j.a(); ++n2) {
            bl2 = (bl)bl.j.a(n2);
            if (bl2.o != this.cP) continue;
            return true;
        }
        for (n2 = 0; n2 < bl.k.a(); ++n2) {
            bl2 = (bl)bl.k.a(n2);
            if (bl2.o != this.cP) continue;
            return true;
        }
        for (n2 = 0; n2 < bl.l.a(); ++n2) {
            bl2 = (bl)bl.l.a(n2);
            if (bl2.o != this.cP) continue;
            return true;
        }
        return false;
    }

    public void c() {
        eo eo2;
        bl bl2;
        int n2;
        t t2 = new t("Other_Player menu3");
        for (n2 = 0; n2 < bl.i.a(); ++n2) {
            bl2 = (bl)bl.i.a(n2);
            if (bl2.p != this.cP) continue;
            eo2 = new eo(bl2.u, 0, n2, (ez)this);
            eo2.a(ez.hB, 1, 1);
            t2.a(eo2);
        }
        for (n2 = 0; n2 < bl.j.a(); ++n2) {
            bl2 = (bl)bl.j.a(n2);
            if (bl2.o != this.cP) continue;
            eo2 = new eo(bl2.u, 1, n2, (ez)this);
            eo2.a(ez.hB, 1, 3);
            t2.a(eo2);
        }
        for (n2 = 0; n2 < bl.k.a(); ++n2) {
            bl2 = (bl)bl.k.a(n2);
            if (bl2.o != this.cP) continue;
            eo2 = new eo(bl2.u, 2, n2, (ez)this);
            eo2.a(ez.hB, 1, 2);
            t2.a(eo2);
        }
        for (n2 = 0; n2 < bl.l.a(); ++n2) {
            bl2 = (bl)bl.l.a(n2);
            if (bl2.o != this.cP) continue;
            eo2 = new eo(bl2.u, 3, n2, (ez)this);
            eo2.a(ez.hB, 1, 2);
            t2.a(eo2);
        }
        if (t2.a() == 0) {
            er.o();
            er.n();
            er.t.k();
        } else {
            er.t.k();
            er.o();
            er.n();
            er.t.a(t2, 2, fr.aD, false, null);
        }
    }

    public void g(int n2, int n3) {
        y y2 = new y((byte)n2, n3);
        this.dX.a(y2);
    }

    public void au() {
        this.b = null;
    }

    public void b(String string) {
        if (this.b == null) {
            this.b = new ea();
        }
        this.b.a(string, this.dj);
        this.b.d(this.bg, this.bh - this.bm - 30);
    }

    public boolean aw() {
        return this.b != null;
    }

    public boolean am() {
        return this.ex == 1;
    }

    public boolean aE() {
        return this.ey == 1;
    }
}

