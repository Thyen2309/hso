/*
 * Decompiled with CFR 0.152.
 */
public class ep
extends df {
    public static o a = new o();
    int b;
    int c;
    int d = 230;
    int e;
    int f;
    int g;
    int h;
    int i;
    int j;
    eo k;
    eo l;
    eo m;
    eo n;
    eo o;
    eo p;
    eo q;
    eo r;
    eo s;
    eo t;
    dx u = new dx();
    public static byte v = 0;
    public static byte w = 1;
    public static byte x = (byte)100;
    byte y;
    int z = dx.aa;
    int A = 0;
    public String B = "";
    public short C;
    public String D = "";
    public String[] E;
    ax F;

    public void a(df df2) {
        if (er.b != this) {
            super.a(df2);
        }
        if (!er.I) {
            this.h = 0;
            this.F = (ax)a.a("" + (this.h + this.A));
        } else {
            this.h = -1;
        }
        this.u.ap = null;
        this.F = null;
    }

    public ep() {
        if (er.K) {
            this.d = 160;
        }
        this.g = 12;
        this.e = 6;
        this.f = 2;
        this.b = er.ag - this.d / 2;
        this.c = er.ah - this.d / 2;
        if (!er.I) {
            this.c -= eo.x / 2;
        }
        this.i = this.b + this.d / 2 - this.e * this.z / 2;
        this.j = this.c + this.d / 3 * 2;
        this.k = new eo(fr.ac, -1);
        this.l = new eo(fr.aa, 0);
        this.m = new eo(fr.ci, 0);
        this.n = new eo(fr.bk, 1);
        this.o = new eo(fr.cj, 2);
        this.p = new eo(fr.bp, 3);
        this.r = new eo(fr.fo, 4);
        this.q = new eo(fr.ce, 1);
        this.t = new eo(fr.ab, 5, this);
        if (er.I) {
            this.q.a(this.b + this.d / 2, this.c + this.d + eo.x / 2, null, this.q.a);
            this.k.a(this.b + this.d - 12, this.c + 10, dh.N, "");
        }
        this.s = new eo(fr.at, 0, this);
        this.gU = this.t;
    }

    public void b(int n2, int n3) {
        switch (n2) {
            case -1: {
                if (this.aV.aV != null) {
                    this.aV.a(this.aV.aV);
                    break;
                }
                this.aV.a();
                break;
            }
            case 0: {
                this.b();
                break;
            }
        }
        super.b(n2, n3);
    }

    public void a(int n2, int n3) {
        ax ax2 = (ax)a.a("" + (this.h + this.A));
        switch (n2) {
            case 5: {
                gr.a().p((byte)1);
                break;
            }
            case 0: {
                break;
            }
            case 1: {
                break;
            }
        }
    }

    public void c(int n2, int n3) {
        switch (n2) {
            case 1: {
                break;
            }
            case 0: {
                er.j();
                break;
            }
            case 2: {
                break;
            }
            case 3: {
                break;
            }
            case 4: {
                break;
            }
        }
        super.c(n2, n3);
    }

    public void a(byte by2) {
        this.y = by2;
        if (by2 != w) {
            this.y = v;
            if (!er.I) {
                this.gT = this.k;
                this.gS = this.l;
            } else {
                this.gT = this.k;
            }
        }
    }

    private void b() {
        t t2 = new t("Info_Other_Player menu");
        t2.a(this.m);
        t2.a(this.n);
        if (cm.S == null || cm.S.b.a() < 5) {
            t2.a(this.o);
        }
        t2.a(this.p);
        if (this.y == v && ge.N != 1) {
            t2.a(this.r);
        }
        er.t.a(t2, 2, fr.ar, false, null);
    }

    public void b(n n2) {
        int n3;
        int n4;
        this.aV.b(n2);
        if (er.b != this) {
            return;
        }
        er.a(n2);
        int n5 = this.c;
        int n6 = this.b;
        this.a(n2, n6, n5, this.d, this.d, this.aY);
        m.x.a(n2, fr.ai + this.C + " + " + this.D, n6 += 3, n5 += er.ai + 2, 0, false);
        n5 += this.g;
        if (this.E != null) {
            for (n4 = 0; n4 < this.E.length; ++n4) {
                m.x.a(n2, this.E[n4], n6, n5 + this.g * n4, 0, false);
            }
        }
        cy.g.c(n2, n6 + this.d / 2 + 65, n5 + 60);
        for (n4 = 0; n4 < ei.aS; n4 = (int)((byte)(n4 + 1))) {
            n3 = this.i + n4 % this.e * this.z;
            int n7 = this.j + n4 / this.e * this.z;
            ax ax2 = (ax)a.a("" + (n4 + this.A));
            if (ax2 != null && ax2.V > -1) {
                ax2.a(n2, n3 + dx.aa / 2, n7 + dx.aa / 2, dx.aa, 0, 0);
            }
            n2.a(dx.ax[4]);
            n2.b(n3, n7, this.z, this.z, false);
        }
        n2.a(dx.ax[3]);
        if (this.h >= 0) {
            n4 = this.i + this.h % this.e * this.z;
            n3 = this.j + this.h / this.e * this.z;
            n2.b(n4, n3, this.z, this.z, false);
            n2.a(dx.ax[2]);
            n2.b(n4 + 1, n3 + 1, this.z - 2, this.z - 2, false);
        }
        if (!er.t.a && er.x == null && dx.aC > dx.ao) {
            this.u.b(n2, false);
        }
        super.b(n2);
    }

    public void h() {
        this.aV.h();
        if (this.u.ap != null) {
            this.u.ap.d();
        }
        if (this.F != null) {
            this.a(this.F);
        }
        if (this.u != null) {
            this.u.h();
        }
    }

    public void a(ax ax2) {
        if (dx.aC < dx.ao + 2 && ++dx.aC == dx.ao) {
            this.b(ax2);
        }
        if (this.u.aD == null && ax2 != null && ax2.u != 5) {
            if (ax2.k == null) {
                if (ax2.o % 100 == 3) {
                    if (this.u.a == 0) {
                        gr.a().a((byte)0, (byte)ax2.V);
                    }
                    ++ax2.o;
                } else {
                    ++ax2.o;
                }
            } else {
                this.u.aO = ax2.M;
                this.u.aD = ax2.k;
                this.u.aG = ax2.m;
                this.c(ax2);
            }
        }
    }

    public void a_() {
        int n2 = this.h;
        if (this.u.ap != null) {
            if (er.ax[2]) {
                this.u.ap.h = this.u.ap.h > 0 ? (this.u.ap.h -= er.aj) : 0;
                er.g(2);
            } else if (er.ax[8]) {
                this.u.ap.h = this.u.ap.h < this.u.ap.l ? (this.u.ap.h += er.aj) : this.u.ap.l;
                er.g(8);
            }
        } else if (er.ax[2]) {
            if (this.h >= this.e) {
                this.h -= this.e;
            }
            er.g(2);
        } else if (er.ax[8]) {
            if (this.h < ei.aS - this.e) {
                this.h += this.e;
            }
            er.g(8);
        }
        if (er.ax[4]) {
            --this.h;
            er.g(4);
        } else if (er.ax[6]) {
            ++this.h;
            er.g(6);
        }
        if (n2 != this.h) {
            if (this.h >= 0) {
                this.h = (byte)this.a(this.h, ei.aS - 1, false);
                dx.aC = 0;
                this.F = (ax)a.a("" + (this.h + this.A));
            } else {
                this.h = -1;
            }
            this.u.ap = null;
        }
        super.a_();
    }

    public void b(ax ax2) {
        if (this.h < 0) {
            dx.aC = 0;
            return;
        }
        this.u.aD = null;
        this.u.aE = null;
        this.u.aF = null;
        int n2 = this.h;
        if (ax2 == null) {
            dx.aC = 0;
            return;
        }
        if (ax2.f()) {
            dx.aC = 0;
            return;
        }
        this.u.aK = ax2.s;
        this.u.aM = this.i + n2 % this.e * this.z + dx.aa / 2 - this.u.aK / 2;
        if (this.u.aM < 0) {
            this.u.aM = 0;
        }
        if (this.u.aM + this.u.aK > er.ae) {
            this.u.aM = er.ae - this.u.aK;
        }
        this.c(ax2);
        this.u.aJ = ax2.g;
        this.u.aF = ax2.l;
        this.u.aI = ax2.n;
        this.u.aL = ax2.U;
        this.u.aO = ax2.M;
    }

    public void c(ax ax2) {
        int n2 = 2;
        this.u.aD = ax2.k;
        this.u.aO = ax2.M;
        this.u.aG = ax2.m;
        if (ax2.k != null) {
            n2 += ax2.k.length;
        }
        if (ax2.l != null) {
            n2 += ax2.l.length;
        }
        int n3 = this.h;
        this.u.aN = this.j + (n3 / this.e + 1) * this.z;
        if (er.I) {
            if (this.u.aN + n2 * er.aj > er.af) {
                this.u.aN = er.af - n2 * er.aj;
            }
        } else if (this.u.aN + n2 * er.aj > er.af - eo.x) {
            this.u.aN = er.af - eo.x - n2 * er.aj;
        }
        if (this.y == w && er.I && this.u.aN + n2 * er.aj > this.c + this.d) {
            this.u.aN = this.c + this.d - n2 * er.aj;
        }
        this.u.ap = null;
        if ((n2 + 1) * er.aj > dx.W) {
            this.u.ap = new du(this.u.aM, this.u.aN, this.u.aK, dx.W, 0, 0, (n2 + 1) * er.aj - dx.W);
        }
        if (ax2.G == 1) {
            this.u.aK += eo.w / 2;
            this.u.au = this.s;
        } else {
            this.u.au = null;
            this.u.ay = 0;
            this.u.az = 0;
        }
    }

    public void b_() {
        boolean bl2 = false;
        if (this.u.ap != null && er.c(this.u.ap.e, this.u.ap.f, this.u.ap.a, this.u.ap.c)) {
            this.u.ap.b();
        }
        if (!bl2 && er.b(this.i, this.j, this.z * this.e, this.z * this.f)) {
            er.aa = false;
            byte by2 = (byte)((er.ap - this.i) / this.z + (er.aq - this.j) / this.z * this.e);
            if (by2 >= 0 && by2 < ei.aS && by2 != this.h) {
                this.h = by2;
                dx.aC = 0;
                this.F = (ax)a.a("" + (this.h + this.A));
                this.u.ap = null;
            }
        }
        super.b_();
    }
}

