/*
 * Decompiled with CFR 0.152.
 */
public class cv
extends df {
    public static boolean a = true;
    int b;
    int c;
    int d;
    int e;
    int f = 0;
    bc g;
    String[] h;
    String[] i;
    byte j;
    public static final byte k = 0;
    public static final byte l = 1;
    eo m;
    eo n;
    eo o;
    eo p;
    eo q;
    eo r;
    eo s;
    eo t;
    eo u;
    eo v;
    eo w;
    eo x;
    eo y;
    eo z;
    eo A;
    dt B;
    du C;
    fw D = new fw();
    public byte[] E = new byte[]{0, 1, 2, 1};
    public byte F = 0;

    public cv() {
        if (er.I) {
            this.f = eo.x;
        }
        this.a(180);
    }

    public void a(int n2) {
        this.d = n2;
        this.e = n2;
        if (this.e > er.af - 20) {
            this.e = er.af - 20;
        }
        if (this.d > er.ae - 20) {
            this.d = er.ae - 20;
        }
        this.b = er.ag - this.d / 2;
        this.c = er.ah - this.e / 2;
    }

    public void a(df df2) {
        super.a(df2);
        er.l();
    }

    public void a(bc bc2, byte by2) {
        this.j = by2;
        this.g = bc2;
        if (this.g == null) {
            this.aV.a(this.aV.aV);
            return;
        }
        this.b();
        this.w = new eo(fr.ac, -1, this);
        this.o = new eo(fr.fE, 2, this);
        if (by2 == 1) {
            this.o.a = fr.fO;
            this.gS = this.o;
        } else if (by2 == 0) {
            this.m = new eo(fr.aa, 0, this);
            this.p = new eo(fr.fF + fr.cl, 3, this);
            this.q = new eo(fr.fF + fr.cm, 4, this);
            this.r = new eo(fr.ch + " " + fr.bQ, 6, this);
            this.s = new eo(fr.dG, 7, this);
            this.t = new eo(fr.fI, 8, this);
            this.u = new eo(fr.fJ, 9, this);
            this.v = new eo(fr.fK, 2, this);
            this.x = new eo(fr.fR, 11, this);
            this.y = new eo(fr.fU, 12, this);
            this.z = new eo(fr.fV, 13, this);
            this.A = new eo(fr.ek + " " + fr.fA, 14, this);
            this.gS = this.m;
        }
        this.gT = this.w;
        if (er.I) {
            this.gS.a(this.b + this.d / 2, this.c + this.d - eo.x / 2 - 4, dh.L, this.gS.a);
            this.gT.a(this.b + this.d - 12, this.c + 10, dh.N, "");
        }
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                this.aV.a(this.aV.aV);
                break;
            }
            case 0: {
                t t2 = new t("Clan_Screen menu");
                if (this.j == 1) {
                    t2.a(this.o);
                    t2.a(this.n);
                } else if (this.j == 0) {
                    if (cy.g.dm == null || cy.g.dm.W) {
                        this.aV.a(this.aV.aV);
                        er.a(fr.fW);
                        return;
                    }
                    t2.a(this.o);
                    t2.a(this.r);
                    t2.a(this.y);
                    if (cy.g.dm.c()) {
                        t2.a(this.s);
                        t2.a(this.A);
                    }
                    t2.a(this.p);
                    t2.a(this.q);
                    if (cy.g.dm.o != 127) {
                        t2.a(this.x);
                    }
                }
                er.t.a(t2, 2, fr.dG, false, null);
                break;
            }
            case 1: {
                gr.a().b((byte)0, this.g.b);
                er.a(fr.cy);
                break;
            }
            case 2: {
                gr.a().b((byte)13, this.g.b);
                er.a(fr.aN, new eo(fr.ac, -1));
                break;
            }
            case 3: {
                this.B = new dt();
                this.B.a(fr.fG, new eo(fr.fF, 5, 6, (ez)this), true, fr.fF + fr.cl);
                er.x = this.B;
                break;
            }
            case 4: {
                this.B = new dt();
                this.B.a(fr.fH, new eo(fr.fF, 5, 7, (ez)this), true, fr.fF + fr.cm);
                er.x = this.B;
                break;
            }
            case 5: {
                int n4 = 0;
                try {
                    n4 = Integer.parseInt(this.B.a.l());
                }
                catch (Exception exception) {
                    return;
                }
                if (n4 <= 0) break;
                gr.a().c((byte)n3, n4);
                er.a(fr.aQ);
                break;
            }
            case 6: {
                gr.a().e((byte)14, cy.g.cX);
                er.a(fr.aN, new eo(fr.ac, -1));
                break;
            }
            case 7: {
                if (cy.g.dm == null || cy.g.dm.W) {
                    this.aV.a(this.aV.aV);
                    er.a(fr.fW);
                    return;
                }
                if (cy.g.dm.o == 127) {
                    t t3 = new t("Clan_Screen menu2");
                    t3.a(this.v);
                    t3.a(this.t);
                    t3.a(this.u);
                    t3.a(this.z);
                    er.t.a(t3, 2, fr.dG, false, null);
                    break;
                }
                this.v.a();
                break;
            }
            case 8: {
                this.B = new dt();
                this.B.a(fr.fL, new eo(fr.aJ, 10, 16, (ez)this), false, fr.aJ + " " + fr.fM);
                er.x = this.B;
                break;
            }
            case 9: {
                this.B = new dt();
                this.B.a(fr.fL, new eo(fr.aJ, 10, 17, (ez)this), false, fr.aJ + " " + fr.fN);
                er.x = this.B;
                break;
            }
            case 10: {
                String string = this.B.a.l();
                if (string == null) break;
                gr.a().g((byte)n3, string);
                er.a(fr.aQ);
                break;
            }
            case 11: {
                er.c(fr.gB, new eo(fr.fR, 15, this));
                break;
            }
            case 12: {
                er.i.a(fr.fT, "", "", (byte)0, true);
                er.j();
                break;
            }
            case 13: {
                this.B = new dt();
                this.B.a(fr.fL, new eo(fr.aJ, 10, 2, (ez)this), false, fr.aJ + " " + fr.fs);
                er.x = this.B;
                break;
            }
            case 14: {
                gr.a().l((byte)21);
                er.a(fr.aQ);
                break;
            }
            case 15: {
                gr.a().f((byte)18, cy.g.cX);
                this.aV.a(this.aV.aV);
            }
        }
    }

    public void b(n n2) {
        int n3;
        if (this.aV != null) {
            this.aV.b(n2);
        }
        if (er.b != this) {
            return;
        }
        er.a(n2);
        int n4 = this.c;
        int n5 = this.b;
        this.a(n2, n5, n4, this.d, this.e, fr.fA);
        n5 += 5;
        n2.a(this.b, n4 += er.ai + 2, this.d, this.e - er.ai - this.f - 5);
        n2.e();
        n2.b(this.b, n4, this.d, this.e - er.ai - this.f - 5);
        n2.a(0, -this.D.c);
        ez.a(n2, this.g.d, this.b + this.d / 2, n4 + 4, 2);
        m.s.a(n2, fr.fB, n5, n4 += er.aj + er.aj / 2, 0, true);
        fj fj2 = cb.i(this.g.a);
        if (fj2.a != null) {
            if (p.b(fj2.a.a) / 18 == 3) {
                if (er.at % 6 == 0) {
                    n3 = this.E.length;
                    if (n3 == 0) {
                        n3 = 1;
                    }
                    this.F = (byte)((this.F + 1) % n3);
                }
                n2.a(fj2.a, 0, this.E[this.F] * 18, 18, 18, 0, n5 + 70, n4 + 6, 3, true);
            } else {
                n2.a(fj2.a, n5 + 70, n4 + 6, 3, true);
            }
        }
        m.s.a(n2, this.g.c, n5 + 78, n4, 0, true);
        m.s.a(n2, fr.ai + this.g.j + " +" + this.g.m / 10 + "," + this.g.m % 10 + "%" + "    " + fr.ez + ": " + this.g.k, n5, n4 += er.aj, 0, true);
        m.s.a(n2, fr.j + this.g.h + "/" + this.g.i, n5, n4 += er.aj, 0, true);
        m.s.a(n2, fr.hD[0] + ": " + this.g.f, n5, n4 += er.aj, 0, true);
        n4 += er.aj;
        for (n3 = 0; n3 < this.h.length; ++n3) {
            m.x.a(n2, this.h[n3], n5, n4, 0, true);
            n4 += er.aj;
        }
        m.s.a(n2, fr.fZ + bh.a(this.g.n), n5, n4, 0, true);
        m.s.a(n2, fr.ga + bh.a((long)this.g.l), n5, n4 += er.aj, 0, true);
        if (this.g.r != null) {
            for (n3 = 0; n3 < this.g.r.length; ++n3) {
                n4 += 20;
                fj2 = cb.j(this.g.r[n3].a);
                if (fj2.a != null) {
                    n2.a(fj2.a, n5 + 9, n4 + 5, 3, true);
                }
                m.y.a(n2, this.g.r[n3].b + "", n5 + 16, n4 + 4, 2, true);
                m.s.a(n2, ": " + this.g.r[n3].c, n5 + 22, n4, 0, true);
            }
            n4 += 5;
        }
        n4 += er.aj;
        for (n3 = 0; n3 < this.i.length; ++n3) {
            m.x.a(n2, this.i[n3], n5, n4, 0, true);
            n4 += er.aj;
        }
        n.a(n2);
        n2.d();
        n2.c();
        if (er.b == this && !er.t.a && er.x == null && er.y == null) {
            super.b(n2);
        }
    }

    public void b() {
        if (this.g.e.length() > 100) {
            this.a(220);
        } else if (this.g.g.length() > 100) {
            this.a(220);
        }
        this.h = m.x.b(this.g.e, this.d - 10);
        this.i = m.x.b(this.g.g, this.d - 10);
        int n2 = er.ai + 2 + (6 + this.i.length + this.h.length) * er.aj;
        if (this.g.r != null) {
            n2 += 20 * this.g.r.length + 5;
        }
        this.C = n2 > this.e - er.ai - this.f - 5 ? new du(this.b, this.c, this.d, this.e, 0, 0, n2 - (this.e - er.ai - this.f - 5)) : new du(this.b, this.c, this.d, this.e, 0, 0, 0);
        this.D.a(0, this.C.l, 0, 0);
        a = false;
    }

    public void h() {
        if (this.aV != null) {
            this.aV.h();
        }
        if (a) {
            this.b();
            a = false;
        }
        if (er.I) {
            this.C.d();
            this.D.c = this.C.i;
        } else {
            this.D.a();
        }
        super.h();
    }

    public void a_() {
        if (this.D.g > 0) {
            if (er.ax[2]) {
                if (this.D.e > 0) {
                    this.D.e -= er.aj;
                }
                if (this.D.e < 0) {
                    this.D.e = 0;
                }
                er.g(2);
            } else if (er.ax[8]) {
                if (this.D.e < this.D.g) {
                    this.D.e += er.aj;
                }
                if (this.D.e > this.D.g) {
                    this.D.e = this.D.g;
                }
                er.g(2);
            }
        }
        super.a_();
    }

    public void b_() {
        if (er.I) {
            this.C.b();
        }
        super.b_();
    }
}

