/*
 * Decompiled with CFR 0.152.
 */
public class cu
extends df {
    int a;
    int b;
    int c;
    int d;
    int e;
    int f;
    int g;
    int h;
    int i;
    public static final byte j = 0;
    public static final byte k = 1;
    public static final byte l = 2;
    public static final byte m = 3;
    public static final byte n = 4;
    public static final byte o = 5;
    public String p = "";
    public static int[] q;
    public int r = -1;
    public int[] s = new int[2];
    public static bh[][] t;
    public byte u = (byte)-1;
    boolean v = false;
    dx w;
    int x = 0;
    fw y = new fw();
    public eo z;
    public eo A;
    public eo B;
    public eo C;
    dt D;
    dt E;
    du F;
    public ea[] G = new ea[2];
    public String[] H = new String[2];
    boolean I = false;
    boolean J = false;
    int K = 0;

    public void a() {
        s.c("goi ham show kia");
        this.a(er.b);
    }

    public void a(df df2) {
        this.aV = df2;
        super.a(df2.aV);
        this.w.ap = null;
    }

    public void b(int n2, int n3) {
        switch (n2) {
            case 6: {
                er.c(fr.cX, new eo(fr.bp, 1, this));
                break;
            }
            case 7: {
                this.f();
                break;
            }
            case 8: {
                gr.a().a((byte)6, "", (byte)0, (short)0, 0);
                break;
            }
            case 9: {
                this.c();
            }
        }
        er.o();
        super.b(n2, n3);
    }

    public void c(int n2, int n3) {
        switch (n2) {
            case 0: {
                if (this.u == -1) {
                    this.u = 1;
                    this.gS = null;
                    this.gU = null;
                } else if (this.u == 0) {
                    this.u = (byte)2;
                    this.gS = null;
                    this.gU = null;
                }
                gr.a().a((byte)4, "", (byte)0, (short)0, 0);
                dx.aC = 0;
                break;
            }
            case 1: {
                this.D.a(fr.cT, new eo(fr.cU, 0, this), true, fr.bp);
                er.x = this.D;
                break;
            }
        }
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                int n4 = 0;
                try {
                    n4 = Integer.parseInt(this.D.a.l());
                }
                catch (Exception exception) {
                    n4 = 0;
                }
                if (n4 < 0) break;
                if ((long)n4 <= cy.g.bR) {
                    this.s[0] = n4;
                    gr.a().a((byte)7, "", (byte)0, (short)0, n4);
                    er.l();
                    break;
                }
                er.a(fr.cW);
                break;
            }
            case 1: {
                gr.a().a((byte)5, "", (byte)0, (short)0, 0);
                er.l();
                break;
            }
            case 2: {
                String string = this.E.a.l();
                if (string == null || string.length() == 0) {
                    return;
                }
                gr.a().a((byte)9, string, (byte)0, (short)0, 0);
                this.H[0] = string;
                this.E.a.b("");
                break;
            }
            case 3: {
                this.E.a(fr.fi + this.p, new eo(fr.aE, 2, this), false, fr.bp);
                er.x = this.E;
            }
        }
    }

    public void a(String string) {
        int n2;
        cy.g.ae();
        this.z = new eo(fr.bp, 6);
        this.A = new eo(fr.bq, 0);
        this.B = new eo(fr.cS, 1);
        this.C = new eo(fr.aE, 3, this);
        if (!er.I) {
            this.gU = new eo(fr.ab, 7);
        }
        this.gS = new eo(fr.aa, 9);
        this.gT = new eo(fr.aC, 8);
        this.a = dx.aa * 8;
        q = new int[9];
        for (n2 = 0; n2 < q.length; ++n2) {
            cu.q[n2] = -1;
        }
        t = new bh[2][];
        for (n2 = 0; n2 < t.length; ++n2) {
            cu.t[n2] = new bh[9];
        }
        this.s[0] = 0;
        this.s[1] = 0;
        this.D = new dt();
        this.E = new dt();
        this.G[0] = null;
        this.G[1] = null;
        this.a((bh)null);
        cu.a(null, (byte)0, (byte)0);
        this.p = string;
        this.b = 0;
        this.c = 0;
        this.d = ax.ai.a();
        this.e = dx.aa * 9 + er.ai / 2 + 2;
        this.f = er.ag - this.a / 2;
        this.g = er.ah - er.ai / 2 - this.e / 2 + 2;
        if (this.g < 0) {
            this.e = dx.aa * 8 + 6;
            n2 = eo.x;
            if (er.I) {
                n2 = 20;
            }
            this.g = er.ah - this.e / 2 - n2 / 2;
            this.I = true;
        }
        this.h = (this.a - 6) / 32;
        this.i = (this.e - 6) / 32;
        this.y.a(0, ((this.d - 1) / 3 - 6 + 1) * dx.aa, 0, 0);
        this.F = new du(this.f + dx.aa * 4 - dx.aa / 2, this.g + er.ai + dx.aa - dx.aa / 2, dx.aa * 4, dx.aa * 6, 0, 0, this.y.g);
        if (this.d < 18) {
            this.d = 18;
        }
        this.u = (byte)-1;
        this.w = new dx();
        dx.aC = 0;
        this.b();
        if (er.I) {
            fe fe2 = new fe(dh.B[1], 25, 25);
            if (this.I) {
                this.C.a(this.f + 15, this.g + er.ai / 2 + 1, fe2, "");
            } else {
                this.C.a(this.f + this.a - 25, this.g + 20, fe2, "");
            }
        }
    }

    public void b() {
        if (er.I) {
            if (this.I) {
                if (this.gS != null && this.gU != null && this.gT != null) {
                    this.gU.a(er.ag, this.g + this.e + 10, dh.P, this.gU.a);
                    this.gS.a(er.ag - 66, this.g + this.e + 10, dh.P, this.gS.a);
                    this.gT.a(er.ag + 66, this.g + this.e + 10, dh.P, this.gT.a);
                } else {
                    if (this.gS != null) {
                        this.gS.a(er.ag - this.a / 4, this.g + this.e + 10, dh.P, this.gS.a);
                    }
                    if (this.gU != null) {
                        this.gU.a(er.ag, this.g + this.e + 10, dh.P, this.gU.a);
                    }
                    if (this.gT != null) {
                        this.gT.a(er.ag + this.a / 4, this.g + this.e + 10, dh.P, this.gT.a);
                    }
                }
            } else if (this.gS != null && this.gU != null && this.gT != null) {
                this.gU.a(er.ag, this.g + this.e, null, this.gU.a);
                this.gS.a(er.ag - 80, this.g + this.e, null, this.gS.a);
                this.gT.a(er.ag + 80, this.g + this.e, null, this.gT.a);
            } else {
                if (this.gS != null) {
                    this.gS.a(er.ag - 50, this.g + this.e, null, this.gS.a);
                }
                if (this.gU != null) {
                    this.gU.a(er.ag, this.g + this.e, null, this.gU.a);
                }
                if (this.gT != null) {
                    this.gT.a(er.ag + 50, this.g + this.e, null, this.gT.a);
                }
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
        int n4 = this.g;
        int n5 = this.f + dx.aa;
        ez.c(n2, this.f, this.g, this.a, this.e, 0);
        if (!this.I) {
            if (er.J) {
                dx.a(n2, er.ag - 32, n4 + 8, 64, 14, 2);
            } else {
                for (n3 = 0; n3 < 2; ++n3) {
                    n2.a(dx.af[2], 0, 0, 32, 14, 0, er.ag - 32 + n3 * 32, n4 + 8, 0, true);
                }
            }
            m.s.a(n2, fr.bp, er.ag, n4 + 9, 2, true);
            n4 = this.g + er.ai;
        }
        if (er.I && this.u != 2) {
            this.C.a(n2, this.C.r, this.C.s);
        }
        this.a(n2, n5, n4);
        er.a(n2);
        for (n3 = 0; n3 < this.G.length; ++n3) {
            if (this.G[n3] == null) continue;
            this.G[n3].b(n2);
        }
        super.b(n2);
    }

    public void a(n n2, int n3, int n4) {
        int n5;
        n2.a(-4478311);
        ez.a(n2, n3 + dx.aa * 3, n4 + dx.aa, dx.aa * 3, dx.aa * 6, (byte)2);
        ez.a(n2, n3, n4 + dx.aa, dx.aa * 3, dx.aa * 6, (byte)1);
        n2.b(n3, n4 + dx.aa, dx.aa * 6, dx.aa * 6, true);
        n2.a(-4478311);
        int n6 = 0;
        if (er.K) {
            n6 = 2;
        }
        m.p.a(n2, cy.g.cX, n3 + (this.I ? 5 : 0), n4 + dx.aa / 4, 0, true);
        if (this.r == 0) {
            m.u.a(n2, "- Ok -", n3 + dx.aa * 3, n4 + dx.aa / 4, 2, true);
        }
        m.p.a(n2, this.p, n3, n4 + dx.aa / 4 + dx.aa * 7 - n6, 0, true);
        if (this.r == 1) {
            m.u.a(n2, "- Ok -", n3 + dx.aa * 3, n4 + dx.aa / 4 + dx.aa * 7 - n6, 2, true);
        }
        if (this.s[0] > 0) {
            m.w.a(n2, this.s[0] + " $", n3 + dx.aa * 6, n4 + dx.aa / 4, 1, true);
        }
        if (this.s[1] > 0) {
            m.w.a(n2, this.s[1] + " $", n3 + dx.aa * 6, n4 + dx.aa / 4 + dx.aa * 7 - n6, 1, true);
        }
        n2.a(n3, n4 + dx.aa, dx.aa * 6, dx.aa * 6);
        n2.a(0, -this.y.c);
        if (this.u == -1 || this.u == 0) {
            for (n5 = 0; n5 < ax.ai.a(); ++n5) {
                bh bh2 = (bh)ax.ai.a(n5);
                if (bh2.u == 7) {
                    bh bh3 = ax.c(bh2.V);
                    if (bh3 != null) {
                        bh3.a(n2, n3 + dx.aa * 3 + dx.aa / 2 + n5 % 3 * dx.aa, n4 + dx.aa + dx.aa / 2 + n5 / 3 * dx.aa, dx.aa, 0, 0);
                    } else {
                        ax.d(bh2.V);
                    }
                } else {
                    bh2.a(n2, n3 + dx.aa * 3 + dx.aa / 2 + n5 % 3 * dx.aa, n4 + dx.aa + dx.aa / 2 + n5 / 3 * dx.aa, dx.aa, 0, 0);
                }
                if (bh2.z != 0) continue;
                n2.a(ez.hh, 0, 0, dx.aa - 1, dx.aa - 1, 0, n3 + dx.aa * 3 + dx.aa / 2 + n5 % 3 * dx.aa, n4 + dx.aa + dx.aa / 2 + n5 / 3 * dx.aa, 3, true);
            }
            n2.a(-2737107);
            for (n5 = 0; n5 < q.length; ++n5) {
                if (q[n5] < 0) continue;
                n2.b(n3 + dx.aa * 3 + q[n5] % 3 * dx.aa + 3, n4 + dx.aa + q[n5] / 3 * dx.aa + 3, dx.aa - 6, dx.aa - 6, true);
            }
        }
        n2.a(-4478311);
        n2.b(n3 + dx.aa * 4, n4 + dx.aa, (int)dx.aa, dx.aa * (this.d / 3), true);
        for (n5 = 0; n5 < this.d / 3 + 1; ++n5) {
            n2.a(n3 + dx.aa * 3, n4 + dx.aa + dx.aa * n5, n3 + dx.aa * 3 + dx.aa * 3, n4 + dx.aa + dx.aa * n5, true);
        }
        n2.a(-1);
        if (!this.v && this.u < 1 && this.b >= 0) {
            n2.b(n3 + dx.aa * (3 + this.b % 3) + 1, n4 + dx.aa * (this.b / 3 + 1) + 1, dx.aa - 2, dx.aa - 2, true);
        }
        er.a(n2);
        for (n5 = 0; n5 < t[0].length; ++n5) {
            bh bh4;
            int n7 = n3 + dx.aa / 2 + n5 % 3 * dx.aa;
            int n8 = n4 + dx.aa + dx.aa / 2 + n5 / 3 * dx.aa;
            if (t[0][n5] != null) {
                if (cu.t[0][n5].u == 7) {
                    bh4 = ax.c(cu.t[0][n5].V);
                    if (bh4 != null) {
                        if (cu.t[0][n5].h == null) {
                            cu.t[0][n5].g = bh4.g;
                            t[0][n5].a(bh4.h);
                            cu.t[0][n5].h = bh4.h;
                        }
                    } else {
                        ax.d(cu.t[0][n5].V);
                    }
                    t[0][n5].a(n2, n7, n8, dx.aa, 0, 0);
                } else {
                    t[0][n5].a(n2, n7, n8, dx.aa, 0, 0);
                }
            }
            if (this.u > 0) {
                n2.a(-2737107);
                n2.b(n7 - dx.aa / 2 + 1, n8 - dx.aa / 2 + 1, dx.aa - 2, dx.aa - 2, true);
            }
            n7 = n3 + dx.aa / 2 + n5 % 3 * dx.aa;
            n8 = n4 + dx.aa * 4 + dx.aa / 2 + n5 / 3 * dx.aa;
            if (t[1][n5] != null) {
                if (cu.t[1][n5].u == 7) {
                    bh4 = ax.c(cu.t[1][n5].V);
                    if (bh4 != null) {
                        if (cu.t[1][n5].h == null) {
                            cu.t[1][n5].g = bh4.g;
                            cu.t[1][n5].h = bh4.h;
                            t[1][n5].a(bh4.h);
                        }
                    } else {
                        ax.d(cu.t[1][n5].V);
                    }
                    t[1][n5].a(n2, n7, n8, dx.aa, 0, 0);
                } else {
                    t[1][n5].a(n2, n7, n8, dx.aa, 0, 0);
                }
            }
            if (this.u != 0 && this.u != 2) continue;
            n2.a(-2737107);
            n2.b(n7 - dx.aa / 2 + 1, n8 - dx.aa / 2 + 1, dx.aa - 2, dx.aa - 2, true);
        }
        n2.a(-4478311);
        for (n5 = 0; n5 < 3; ++n5) {
            n2.b(n3, n4 + dx.aa + dx.aa * 2 * n5, dx.aa * (3 + (n5 == 3 ? 3 : 0)), (int)dx.aa, true);
        }
        n2.b(n3 + dx.aa, n4 + dx.aa, (int)dx.aa, dx.aa * 6, true);
        n2.a(0);
        n2.c(n3 + dx.aa * 3, n4 + dx.aa + 1, 1, dx.aa * 6 - 1, true);
        n2.c(n3 + 1, n4 + dx.aa * 4, dx.aa * 3, 1, true);
        n2.a(-1);
        if (this.v && this.c >= 0) {
            n2.b(n3 + dx.aa * (this.c % 3) + 1, n4 + dx.aa * (this.c / 3 + 4) + 1, dx.aa - 2, dx.aa - 2, true);
        }
        n2.c();
        if (!er.t.a && er.x == null && dx.aC > dx.ao) {
            n2.a(0, -this.y.c);
            this.w.b(n2, false);
        }
        er.a(n2);
    }

    public void c() {
        t t2 = new t("Buy_sell_scr menu");
        t2.a(this.B);
        t2.a(this.A);
        if (!er.I) {
            t2.a(this.C);
        }
        er.t.a(t2, 2, fr.ab, false, null);
    }

    public void a(bh bh2) {
        if (bh2 == null) {
            for (int i2 = 0; i2 < t[0].length; ++i2) {
                cu.t[0][i2] = null;
            }
        } else {
            int n2;
            for (n2 = 0; n2 < t[0].length; ++n2) {
                if (t[0][n2] == null || cu.t[0][n2].u != bh2.u || cu.t[0][n2].V != bh2.V) continue;
                gr.a().a((byte)3, "", (byte)bh2.u, (short)bh2.V, 0);
                cu.t[0][n2] = null;
                cu.q[n2] = -1;
                return;
            }
            for (n2 = 0; n2 < t[0].length; ++n2) {
                if (t[0][n2] != null) continue;
                cu.t[0][n2] = bh2;
                gr.a().a((byte)2, "", (byte)bh2.u, (short)bh2.V, 0);
                cu.q[n2] = this.b;
                return;
            }
        }
    }

    public void h() {
        int n2;
        this.aV.h();
        if (this.w.ap != null) {
            this.w.ap.d();
        }
        if (er.I) {
            this.F.d();
        } else {
            this.y.a();
        }
        for (n2 = 0; n2 < this.G.length; ++n2) {
            if (this.G[n2] == null || !this.G[n2].a()) continue;
            this.G[n2] = null;
        }
        for (n2 = 0; n2 < this.H.length; ++n2) {
            if (this.H[n2] == null) continue;
            this.a((byte)n2, this.H[n2]);
            this.H[n2] = null;
        }
    }

    public void a_() {
        int n2;
        if (this.u >= 1) {
            this.v = true;
        }
        if (this.v) {
            n2 = this.c;
            if (this.w.ap != null) {
                if (er.ax[2]) {
                    this.w.ap.h = this.w.ap.h > 0 ? (this.w.ap.h -= er.aj) : 0;
                    er.g(2);
                } else if (er.ax[8]) {
                    this.w.ap.h = this.w.ap.h < this.w.ap.l ? (this.w.ap.h += er.aj) : this.w.ap.l;
                    er.g(8);
                }
            } else if (er.ax[2]) {
                this.c -= 3;
                er.g(2);
            } else if (er.ax[8]) {
                this.c += 3;
                er.g(8);
            }
            if (er.ax[4]) {
                --this.c;
                er.g(4);
            } else if (er.ax[6]) {
                if (this.c % 3 == 2 && this.u < 1) {
                    this.v = false;
                    dx.aC = 0;
                } else {
                    ++this.c;
                }
                er.g(6);
            }
            this.c = this.a(this.c, 8, false);
            if (this.c != n2) {
                dx.aC = 0;
                this.w.ap = null;
            }
        } else {
            n2 = this.b;
            if (this.w.ap != null) {
                if (er.ax[2]) {
                    this.w.ap.h = this.w.ap.h > 0 ? (this.w.ap.h -= er.aj) : 0;
                    er.g(2);
                } else if (er.ax[8]) {
                    this.w.ap.h = this.w.ap.h < this.w.ap.l ? (this.w.ap.h += er.aj) : this.w.ap.l;
                    er.g(8);
                }
            } else if (er.ax[2]) {
                this.b -= 3;
                er.g(2);
            } else if (er.ax[8]) {
                this.b += 3;
                er.g(8);
            }
            if (er.ax[4]) {
                if (this.b % 3 == 0) {
                    this.v = true;
                    dx.aC = 0;
                } else {
                    --this.b;
                }
                er.g(4);
            } else if (er.ax[6]) {
                ++this.b;
                er.g(6);
            }
            if (!er.I) {
                this.b = this.a(this.b, ax.ai.a() - 1, false);
            }
            if (this.b < -1) {
                this.b = -1;
            } else if (this.b > ax.ai.a() - 1) {
                this.b = ax.ai.a();
            }
            if (this.b != n2 && this.b >= 0) {
                this.y.c(0, (this.b / 3 - 3) * dx.aa);
                dx.aC = 0;
            }
        }
        int n3 = this.b;
        if (this.v) {
            n3 = this.c;
        }
        bh bh2 = !this.v ? (bh)ax.ai.a(n3) : t[1][n3];
        this.b(bh2);
        super.a_();
    }

    public void b_() {
        int n2 = this.f + dx.aa;
        int n3 = this.g + dx.aa;
        if (!this.I) {
            n3 += er.ai;
        }
        boolean bl2 = false;
        if (this.w.ap != null && er.c(this.w.ap.e, this.w.ap.f, this.w.ap.a, this.w.ap.c)) {
            this.w.ap.b();
            bl2 = true;
        }
        if (!bl2) {
            if (er.ab) {
                dx.aC = 0;
            }
            if (er.I) {
                this.F.b();
                this.y.c = this.F.i;
            }
            if (this.u < 1 && er.b(n2 + 3 * dx.aa, n3, 3 * dx.aa, 6 * dx.aa)) {
                int n4 = (er.ap - (n2 + 3 * dx.aa)) / dx.aa + (this.y.c + er.aq - n3) / dx.aa * 3;
                int n5 = 0;
                n5 = ax.ai.a();
                if (this.v) {
                    this.b = -1;
                }
                this.v = false;
                if (n4 >= 0 && n4 < n5) {
                    er.aa = false;
                    if (n4 == this.b) {
                        this.f();
                    } else {
                        this.b = n4;
                        dx.aC = 0;
                        this.w.ap = null;
                    }
                } else {
                    this.b = -1;
                    dx.aC = 0;
                    this.w.ap = null;
                }
                er.aa = false;
            } else if (er.b(n2, n3 + 3 * dx.aa, 3 * dx.aa, 3 * dx.aa)) {
                int n6 = (er.ap - n2) / dx.aa + (er.aq - (n3 + 3 * dx.aa)) / dx.aa * 3;
                int n7 = 0;
                n7 = 9;
                if (!this.v) {
                    dx.aC = 0;
                }
                this.v = true;
                if (n6 >= 0 && n6 < n7) {
                    er.aa = false;
                    if (n6 != this.c) {
                        this.c = n6;
                        dx.aC = 0;
                    }
                } else {
                    this.c = -1;
                    dx.aC = 0;
                }
                er.aa = false;
            }
        }
        if (er.I && this.u != 2) {
            this.C.c();
        }
        super.b_();
    }

    public static void a(bh bh2, byte by2, byte by3) {
        block5: {
            block6: {
                block4: {
                    if (bh2 != null) break block4;
                    for (int i2 = 0; i2 < t.length; ++i2) {
                        cu.t[1][i2] = null;
                    }
                    break block5;
                }
                if (by2 != 3) break block6;
                for (int i3 = 0; i3 < t[by3].length; ++i3) {
                    if (t[by3][i3] == null || cu.t[by3][i3].u != bh2.u || cu.t[by3][i3].V != bh2.V) continue;
                    cu.t[by3][i3] = null;
                    if (by3 == 0) {
                        cu.q[i3] = -1;
                    }
                    return;
                }
                break block5;
            }
            if (by2 != 2) break block5;
            for (int i4 = 0; i4 < t[by3].length; ++i4) {
                if (t[by3][i4] != null) continue;
                cu.t[by3][i4] = bh2;
                return;
            }
        }
    }

    public void b(bh bh2) {
        if (dx.aC < dx.ao + 2 && ++dx.aC == dx.ao) {
            this.c(bh2);
        }
        if (this.w.aD == null && bh2 != null && bh2.u != 5) {
            if (bh2.k == null) {
                if (bh2.o % 100 == 3) {
                    if (this.w.a == 0) {
                        gr.a().a((byte)0, (byte)bh2.V);
                    }
                    ++bh2.o;
                } else {
                    ++bh2.o;
                }
            } else {
                this.w.aD = bh2.k;
                this.w.aG = bh2.m;
                this.d(bh2);
            }
        }
    }

    public void c(bh bh2) {
        this.w.aD = null;
        this.w.aE = null;
        this.w.aF = null;
        if (bh2 == null) {
            dx.aC = 0;
            return;
        }
        if (bh2.f()) {
            dx.aC = 0;
            return;
        }
        this.w.aK = bh2.s;
        if (this.v) {
            this.w.aM = this.f + dx.aa * 4 + 3;
            if (this.w.aM + this.w.aK > er.ae - 3) {
                this.w.aM = er.ae - 3 - this.w.aK;
            }
        } else {
            this.w.aM = this.f + dx.aa * 4 - this.w.aK - 3;
            if (this.w.aM < 3) {
                this.w.aM = 3;
            }
        }
        this.d(bh2);
        this.w.aJ = bh2.g;
        this.w.aF = bh2.l;
        this.w.aI = bh2.n;
        this.w.aL = bh2.U;
    }

    public void d(bh bh2) {
        int n2 = 1;
        this.w.aD = bh2.k;
        this.w.aG = bh2.m;
        if (bh2.k != null) {
            n2 += this.w.aD.length;
        }
        if (bh2.l != null) {
            n2 += bh2.l.length;
        }
        int n3 = this.b;
        int n4 = 0;
        if (this.v) {
            n3 = this.c + 9;
            n4 = this.y.c;
        }
        this.w.aN = (n3 / 3 + 1) * dx.aa - n2 * er.aj + this.g + er.ai + n4;
        if (this.w.aN - this.y.c < 3) {
            this.w.aN = 3 + this.y.c;
        }
        this.w.ap = null;
        if ((n2 + 1) * er.aj > dx.W) {
            this.w.ap = new du(this.w.aM, this.w.aN, this.w.aK, dx.W, 0, 0, (n2 + 1) * er.aj - dx.W);
        }
    }

    public void f() {
        bh bh2 = (bh)ax.ai.a(this.b);
        if (bh2.z == 0) {
            er.a(fr.dy);
            return;
        }
        this.a(bh2);
    }

    public int a(int n2) {
        int n3 = 0;
        if (n2 > 5000000) {
            n3 = (n2 - 5000000) * 30 / 100 + 1250000;
        } else if (n2 > 5000000) {
            n3 = (n2 - 5000000) * 30 / 100 + 1250000;
        }
        return n3;
    }

    public void a(byte by2, String string) {
        if (string == null || string.length() == 0) {
            return;
        }
        if (this.G[by2] == null) {
            this.G[by2] = new ea();
        }
        this.G[by2].a(string, true);
        int n2 = this.g;
        if (!this.I) {
            n2 = this.g + er.ai;
        }
        int n3 = this.f + dx.aa;
        if (by2 == 0) {
            this.G[by2].g = 1;
            this.G[by2].d(n3 + dx.aa, n2 + dx.aa + this.G[by2].d);
        } else {
            this.G[by2].d(n3 + dx.aa, n2 + dx.aa * 7);
        }
    }
}

