/*
 * Decompiled with CFR 0.152.
 */
public class db
extends df {
    public static db a;
    public t b = new t("List_server vecListServer");
    public static t c;
    public static t d;
    public static boolean e;
    public static final byte f = 0;
    public static final byte g = 1;
    public static final byte h = 2;
    public static final byte i = 3;
    public static final byte j = 4;
    public static final byte k = 5;
    public static final byte l = 6;
    int m;
    int n;
    int o;
    int p = 50;
    int q = 0;
    int r;
    int s;
    int t = 0;
    int u = 0;
    int v;
    int w;
    eo x;
    eo y;
    eo z;
    eo A;
    eo B;
    eo C;
    eo D;
    eo E;
    eo F;
    eo G;
    eo H;
    eo I;
    eo J;
    eo K;
    eo L;
    du M;
    public String N;
    public byte O;
    public byte P;
    int[][] Q = new int[][]{{6, 20}, {22, 18}, {38, 20}, {14, 8}, {30, 8}};
    public byte[] R = new byte[]{0, 1, 2, 1};
    public byte S = 0;
    boolean T = false;
    int U = 0;

    public static db b() {
        if (a == null) {
            a = new db();
            return a;
        }
        return a;
    }

    public db() {
        this.A = new eo(fr.ac, -1);
        this.x = new eo(fr.ci, 1, this);
        this.y = new eo(fr.aa, 3, this);
        this.z = new eo(fr.ch, 4, this);
        this.C = new eo(fr.dU, 5, this);
        this.B = new eo(fr.dV, 6, this);
        this.D = new eo(fr.W, 0, this);
        this.E = new eo(fr.W, 2, this);
        this.F = new eo(fr.fK, 7, this);
        this.G = new eo(fr.fQ, 8, this);
        this.H = new eo(fr.ch, 10, this);
        this.I = new eo(fr.fE, 11, this);
        this.J = new eo(fr.fY, 12, this);
        this.K = new eo(fr.gc, 13, this);
        this.L = new eo(fr.fo, 14, this);
    }

    public void f() {
        this.A.a = fr.ac;
        this.x.a = fr.ci;
        this.y.a = fr.aa;
        this.z.a = fr.ch;
        this.C.a = fr.dU;
        this.B.a = fr.dV;
        this.D.a = fr.W;
        this.E.a = fr.W;
        this.F.a = fr.fK;
        this.G.a = fr.fQ;
        this.H.a = fr.ch;
        this.I.a = fr.fE;
        this.J.a = fr.fY;
        this.K.a = fr.gc;
        this.L.a = fr.fo;
    }

    public void a() {
        s.c("goi ham show kia");
        this.a(er.b);
    }

    public void a(byte by2) {
        this.P = by2;
        this.p = 50;
        if (this.P == 2) {
            this.p = 70;
        }
        this.v = er.ae / 4 * 3;
        this.w = er.af / 5 * 4;
        if (this.v < 160) {
            this.v = 160;
        } else if (this.v > 280) {
            this.v = 280;
        }
        if (this.w < 210) {
            this.w = 210;
        } else if (this.w > 280) {
            this.w = 280;
        }
        this.t = er.ag - this.v / 2;
        this.u = er.ah - this.w / 2;
        this.m = 0;
        this.q = (this.w - er.ai) / this.p + 3;
        if (this.b.a() > 0) {
            this.j();
            df.aX.a(0, this.b.a() * this.p - this.w + er.ai + 10, 0, 0);
            this.M = new du(this.t, this.u, this.v, this.w, this.p, 0, df.aX.g);
            this.r = 0;
            this.s = this.q;
            if (this.s > this.b.a()) {
                this.s = this.b.a();
            }
            this.k();
        }
        if (er.I) {
            this.A.a(this.t + this.v - 12, this.u + 10, dh.N, "");
        }
        this.gT = this.A;
    }

    private void m() {
        if (this.m >= 0 && this.m < this.b.a()) {
            bj bj2 = (bj)this.b.a(this.m);
            if (bj2 == null) {
                return;
            }
            t t2 = new t("List_server menu4");
            if (cy.g.dm.o == 127) {
                t2.a(new eo(fr.hD[1], 9, 126, (ez)this));
            }
            if (cy.g.dm.o >= 126) {
                t2.a(new eo(fr.hD[2], 9, 125, (ez)this));
            }
            if (cy.g.dm.o >= 125) {
                t2.a(new eo(fr.hD[3], 9, 124, (ez)this));
                t2.a(new eo(fr.hD[4], 9, 123, (ez)this));
                t2.a(new eo(fr.hD[5], 9, 122, (ez)this));
            }
            er.t.a(t2, 2, bj2.cX, false, null);
        }
    }

    private void n() {
        if (this.m >= 0 && this.m < this.b.a()) {
            bc bc2 = (bc)this.b.a(this.m);
            if (bc2.k == -1) {
                return;
            }
            t t2 = new t("List_server menu2");
            t2.a(this.H);
            t2.a(this.I);
            er.t.a(t2, 2, fr.fA, false, null);
        }
    }

    private void o() {
        if (this.m >= 0 && this.m < this.b.a()) {
            bj bj2 = (bj)this.b.a(this.m);
            if (bj2.cX.compareTo(cy.g.cX) == 0) {
                return;
            }
            t t2 = new t("List_server menu3");
            if (this.P == 4) {
                if (cy.g.dm.o >= 125) {
                    t2.a(this.F);
                    if (cy.g.dm.o >= 126) {
                        t2.a(this.G);
                    }
                }
                t2.a(this.J);
            }
            if (bj2 != null && bj2.cS == 1 && bj2.bS != -1 && bj2.cX.compareTo(cy.g.cX) != 0) {
                t2.a(this.z);
                t2.a(this.x);
            }
            er.t.a(t2, 2, fr.dG, false, null);
        }
    }

    public void g() {
        bj bj2;
        t t2 = new t("List_server menu");
        if (this.P == 0) {
            t2.a(this.x);
            t2.a(this.E);
            t2.a(this.K);
        }
        if (this.P != 6 && this.m >= 0 && this.m < this.b.a() && (bj2 = (bj)this.b.a(this.m)) != null && bj2.cS == 1 && bj2.bS != -1 && bj2.cX.compareTo(cy.g.cX) != 0) {
            t2.a(this.z);
        }
        if (this.P == 6 && (bj2 = (bj)this.b.a(this.m)) != null && bj2.bS != -1 && bj2.cX.compareTo(cy.g.cX) != 0) {
            t2.a(this.z);
            t2.a(this.L);
        }
        if (this.O != 99) {
            if (this.O != 0) {
                this.C.a = fr.dU + fa.f(this.O);
                t2.a(this.C);
            }
            if (this.O >= 0) {
                this.B.a = fr.dV + (this.O + 2);
                t2.a(this.B);
            }
        }
        er.t.a(t2, 2, fr.dn, false, null);
    }

    public void b(int n2, int n3) {
        switch (n2) {
            case -1: {
                if (this.aV == er.B) {
                    this.aV.a(this.aV.aV);
                    break;
                }
                this.aV.a();
            }
        }
        super.b(n2, n3);
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                bj bj2 = (bj)c.a(this.m);
                gr.a().a((byte)3, bj2.cX);
                c.b(this.m);
                if (this.m > 0) {
                    --this.m;
                }
                if (c.a() == 0) {
                    this.gS = null;
                    this.gU = null;
                }
                er.l();
                break;
            }
            case 2: {
                er.c(fr.bu, this.D);
                break;
            }
            case 1: {
                bj bj3 = (bj)this.b.a(this.m);
                if (bj3 == null || bj3.bS == -1) break;
                er.i.a(bj3.cX, "", "", (byte)0, true);
                er.j();
                break;
            }
            case 3: {
                if (this.P == 1 || this.P == 0 || this.P == 6) {
                    this.g();
                    break;
                }
                if (this.P == 5 || this.P == 4) {
                    this.o();
                    break;
                }
                if (this.P != 3) break;
                this.n();
                break;
            }
            case 4: {
                if (this.m < 0 || this.m >= this.b.a()) {
                    return;
                }
                bj bj4 = (bj)this.b.a(this.m);
                if (bj4 == null || bj4.bS == -1) break;
                if (this.P == 6) {
                    gr.a().a(bj4.cX, cz.A);
                    break;
                }
                gr.a().a(bj4.cX, cz.y);
                break;
            }
            case 5: {
                gr.a().f((byte)(fa.f(this.O) - 1));
                er.a(fr.aQ, new eo(fr.aC, -1));
                break;
            }
            case 6: {
                gr.a().f((byte)fa.f(this.O + 1));
                er.a(fr.aQ, new eo(fr.aC, -1));
                break;
            }
            case 7: {
                this.m();
                break;
            }
            case 8: {
                bj bj5 = (bj)this.b.a(this.m);
                if (bj5 == null) break;
                gr.a().f((byte)18, bj5.cX);
                break;
            }
            case 9: {
                bj bj6 = (bj)this.b.a(this.m);
                if (bj6 != null) {
                    gr.a().a((byte)4, (byte)n3, bj6.cX);
                }
                er.a(fr.aQ);
                break;
            }
            case 10: {
                bc bc2 = (bc)this.b.a(this.m);
                if (bc2 == null || bc2.k == -1) break;
                gr.a().b((byte)15, bc2.b);
                er.a(fr.aN, new eo(fr.ac, -1));
                break;
            }
            case 11: {
                bc bc3 = (bc)this.b.a(this.m);
                if (bc3 == null || bc3.k == -1) break;
                gr.a().b((byte)13, bc3.b);
                er.a(fr.aN, new eo(fr.ac, -1));
                break;
            }
            case 12: {
                bj bj7 = (bj)this.b.a(this.m);
                if (bj7 == null) break;
                gr.a().e((byte)14, bj7.cX);
                er.a(fr.aN, new eo(fr.ac, -1));
                break;
            }
            case 13: {
                gr.a().a((byte)4, "");
                er.a(fr.aQ, new eo(fr.aC, -1));
                break;
            }
            case 14: {
                if (this.m < 0 || this.m >= this.b.a()) {
                    return;
                }
                bj bj8 = (bj)this.b.a(this.m);
                if (bj8 == null || bj8.bS == -1) break;
                gr.a().h((byte)0, bj8.cX);
            }
        }
    }

    public void b(n n2) {
        if (this.aV != null) {
            this.aV.b(n2);
        }
        if (er.b != this) {
            return;
        }
        er.a(n2);
        this.a(n2, this.t, this.u, this.v, this.w, this.N);
        n2.a(this.t, this.u + er.ai);
        n2.a(3, 0, this.v, this.w - er.ai);
        n.a(n2);
        n2.e();
        n2.b(this.t, this.u + er.ai);
        n2.b(3, 0, this.v, this.w - er.ai);
        int n3 = 5;
        if (this.b == null) {
            return;
        }
        if (this.b.a() > 0) {
            if (this.P == 3) {
                this.b(n2, n3);
            } else {
                this.a(n2, n3);
            }
        } else if (this.P == 0) {
            m.x.a(n2, fr.bx, this.v / 2, n3, 2, true);
        } else {
            m.x.a(n2, fr.dW, this.v / 2, n3, 2, true);
        }
        n.a(n2);
        n2.d();
        n2.c();
        if (!er.t.a && er.x == null && er.b == this && !dp.c && er.y == null) {
            super.b(n2);
        }
    }

    private void b(n n2, int n3) {
        n2.a(-6517641);
        n2.c(3, -df.aX.c + n3 + this.m * this.p + 1, this.v - 6, this.p - 1, true);
        n2.a(0, -df.aX.c);
        n3 += this.r * this.p;
        for (int i2 = this.r; i2 < this.s; ++i2) {
            int n4;
            bc bc2 = (bc)this.b.a(i2);
            if (bc2.k == -1) {
                m.s.a(n2, bc2.c, 20, n3 + 5, 0, true);
                n3 += this.p;
                continue;
            }
            fj fj2 = cb.i(bc2.a);
            if (fj2.a != null) {
                if (p.b(fj2.a.a) / 18 == 3) {
                    if (er.at % 6 == 0) {
                        n4 = this.R.length;
                        if (n4 == 0) {
                            n4 = 1;
                        }
                        this.S = (byte)((this.S + 1) % n4);
                    }
                    n2.a(fj2.a, 0, this.R[this.S] * 18, 18, 18, 0, 9, n3 + 11, 3, true);
                } else {
                    n2.a(fj2.a, 9, n3 + 11, 3, true);
                }
            }
            if (cy.g.dm != null && cy.g.dm.c.compareTo(bc2.c) == 0) {
                ez.a(n2, bc2.c + " - " + bc2.d, 20, n3 + 5, 0);
            } else {
                m.s.a(n2, bc2.c + " - " + bc2.d, 20, n3 + 5, 0, true);
            }
            n4 = 10;
            m.x.a(n2, bc2.e, n4, 20 + n3, 0, true);
            if (bc2.k < 4) {
                m.s.a(n2, fr.ez + " " + fr.hC[bc2.k], n4, 35 + n3, 0, true);
            } else {
                m.x.a(n2, fr.ez + " " + (bc2.k + 1), n4, 35 + n3, 0, true);
            }
            n3 += this.p;
            if (i2 >= this.b.a() - 1) continue;
            n2.a(ez.hK[4]);
            n2.c(4, n3, this.v - 8, 1, true);
        }
    }

    public void a(n n2, int n3) {
        n2.a(-6517641);
        n2.c(3, -df.aX.c + n3 + this.m * this.p + 1, this.v - 6, this.p - 1, true);
        n2.a(0, -df.aX.c);
        n3 += this.r * this.p;
        for (int i2 = this.r; i2 < this.s; ++i2) {
            if (i2 < 0 || i2 >= this.b.a()) continue;
            bj bj2 = (bj)this.b.a(i2);
            if (bj2.bS == -1) {
                bj2.a(n2, 50, 5 + n3, true);
                n3 += this.p;
                if (i2 >= this.b.a() - 1) continue;
                n2.a(ez.hK[4]);
                n2.c(4, n3, this.v - 8, 1, true);
                continue;
            }
            bj2.c(n2, 20, 40 + n3, 0);
            this.a(n2, bj2.cS, 40, 10 + n3);
            if (bj2.cX.compareTo(cy.g.cX) == 0) {
                String string = bj2.a(" - ");
                int n4 = 0;
                if (bj2.dm != null) {
                    n4 = 16;
                    bj2.b(n2, 50 + n4 - 7, 5 + n3 + 6, -1);
                }
                ez.a(n2, string, 50 + n4, 5 + n3, 0, 0);
            } else {
                bj2.a(n2, 50, 5 + n3, true);
            }
            int n5 = 40;
            if (i2 == this.m) {
                n2.a(35, df.aX.c, this.v - 40, this.w - er.ai);
                n5 -= this.n;
            }
            if (this.P == 6) {
                if (bj2.bS < 4) {
                    m.s.a(n2, fr.ez + " " + fr.hC[bj2.bS], n5, 35 + n3, 0, true);
                } else {
                    m.x.a(n2, fr.ez + " " + (bj2.bS + 1), n5, 35 + n3, 0, true);
                }
                m.x.a(n2, bj2.cZ, n5, 20 + n3, 0, true);
            } else {
                if (this.P == 4 || this.P == 5) {
                    m.x.a(n2, fr.ai + bj2.bM, n5, 20 + n3, 0, true);
                    m.x.a(n2, bc.a(bj2.dm.o), n5, 35 + n3, 0, true);
                } else {
                    m.x.a(n2, bj2.cZ, n5, 20 + n3, 0, true);
                }
                if (this.P == 1) {
                    if (bj2.bS < 4) {
                        m.s.a(n2, fr.ez + " " + fr.hC[bj2.bS], n5, 35 + n3, 0, true);
                    } else {
                        m.x.a(n2, fr.ez + " " + (bj2.bS + 1), n5, 35 + n3, 0, true);
                    }
                }
            }
            n2.c();
            if (i2 == this.m) {
                n2.a(5, df.aX.c, this.v - 10, this.w - er.ai);
            }
            n3 += this.p;
            if (i2 < this.b.a() - 1) {
                n2.a(ez.hK[4]);
                n2.c(4, n3, this.v - 8, 1, true);
            }
            n2.c();
        }
    }

    public void a(n n2, int n3, int n4, int n5, int n6) {
        n2.a(0);
        n2.c(n5, n6 + 1, 62, 7, true);
        n2.c(n5 + 1, n6, 60, 1, true);
        n2.c(n5 + 1, n6 + 8, 60, 1, true);
        if (n4 > 0) {
            int n7 = n4 * 60 / n3;
            if (n7 <= 0) {
                n7 = 1;
            } else if (n7 > 60) {
                n7 = 60;
            }
            n2.a(-14436849);
            n2.c(n5 + 1, n6, n7, 1, true);
        }
        m.x.a(n2, n4 + "/" + n3, n5 + 31, n6 + 4, 2, true);
    }

    private void a(n n2, byte by2, int n3, int n4) {
        int n5 = 0;
        if (by2 == 0) {
            n5 = 2;
        }
        dh.M.b(n5, n3, n4, 0, 3, n2);
    }

    public void h() {
        this.aV.h();
        if (this.o > 0) {
            this.n += 2;
            if (this.n > this.o) {
                this.n = 0;
            }
        }
        if (this.b.a() > 0) {
            if (er.I && this.M != null) {
                this.M.d();
            } else {
                df.aX.a();
            }
            if (df.aX.c != df.aX.e) {
                this.i();
            }
        } else if (this.gU != null || this.gS != null) {
            this.gU = null;
            this.gS = null;
        }
    }

    public void a_() {
        if (this.b.a() > 0) {
            int n2 = this.m--;
            if (er.ax[2]) {
                er.g(2);
            } else if (er.ax[8]) {
                ++this.m;
                er.g(8);
            }
            this.m = this.a(this.m, this.b.a() - 1, false);
            if (n2 != this.m) {
                this.j();
                df.aX.c(0, this.m * this.p - this.w / 2 + 40 + er.ai);
            }
        }
        super.a_();
    }

    public void b_() {
        if (this.b.a() > 0) {
            if (er.b(this.t, this.u + er.ai, this.v, this.w - er.ai)) {
                int n2 = (df.aX.c + er.aq - this.u - er.ai) / this.p;
                if (n2 >= 0 && n2 < this.b.a()) {
                    er.aa = false;
                    if (n2 == this.m) {
                        this.y.a();
                    } else {
                        this.m = n2;
                        this.j();
                    }
                } else {
                    this.m = 0;
                }
                er.aa = false;
            }
            if (er.I && this.M != null) {
                this.M.b();
                df.aX.c = this.M.i;
            }
        }
        super.b_();
    }

    public void i() {
        this.r = df.aX.c / this.p - 1;
        if (this.r < 0) {
            this.r = 0;
        }
        this.s = this.r + this.q;
        if (this.s > this.b.a()) {
            this.s = this.b.a();
            this.r = this.s - this.q;
            if (this.r < 0) {
                this.r = 0;
            }
        }
    }

    public void j() {
        if (this.b == null || this.m == -1 || this.m > this.b.a() - 1) {
            return;
        }
        this.n = 0;
        String string = "";
        int n2 = 40;
        if (this.P == 3) {
            bc bc2 = (bc)this.b.a(this.m);
            if (bc2.k != -1) {
                string = bc2.e;
            }
            n2 = 20;
        } else {
            bj bj2 = (bj)this.b.a(this.m);
            string = bj2.cZ;
        }
        if (this.P == 2) {
            n2 = 50;
        }
        this.o = m.w.a(string) - (this.v - n2) + 5;
        if (this.o > 0) {
            this.o += 25;
        }
    }

    public void k() {
        if (this.b.a() > 0 && !er.I) {
            this.gS = this.y;
            if (this.P == 0) {
                this.gU = this.x;
            }
        }
    }

    public void l() {
        df.aX.a(0, this.b.a() * this.p - this.w + er.ai + 10, 0, 0);
        this.M = new du(this.t, this.u, this.v, this.w, this.p, 0, df.aX.g);
    }

    static {
        c = new t("List_server vecMyFriend");
        d = new t("List_server vecMyFriend");
        e = false;
    }
}

