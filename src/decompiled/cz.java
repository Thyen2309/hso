/*
 * Decompiled with CFR 0.152.
 */
public class cz
extends df {
    public static cj a = new cj();
    public static bj b = new bj();
    public static o c = new o();
    int d;
    int e;
    int f = 180;
    int g;
    int h;
    int i;
    int j;
    int k;
    int l;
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
    dx x = new dx();
    public static byte y = 0;
    public static byte z = 1;
    public static byte A = (byte)100;
    byte B;
    int C = dx.aa;
    int D = 0;
    ax E;

    public void a(df df2) {
        super.a(df2);
        if (!er.I) {
            this.j = 0;
            this.E = (ax)c.a("" + (this.j + this.D));
        } else {
            this.j = -1;
        }
        this.x.ap = null;
        this.E = null;
    }

    public cz() {
        if (er.K) {
            this.f = 160;
        }
        this.i = 12;
        this.g = 6;
        this.h = 2;
        this.d = er.ag - this.f / 2;
        this.e = er.ah - this.f / 2;
        if (!er.I) {
            this.e -= eo.x / 2;
        }
        this.k = this.d + this.f / 2 - this.g * this.C / 2;
        this.l = this.e + this.f / 3 * 2;
        this.m = new eo(fr.ac, -1);
        this.n = new eo(fr.aa, 0);
        this.o = new eo(fr.ci, 0);
        this.p = new eo(fr.bk, 1);
        this.q = new eo(fr.cj, 2);
        this.r = new eo(fr.bp, 3);
        this.t = new eo(fr.fo, 4);
        this.s = new eo(fr.ce, 1);
        if (er.I) {
            this.s.a(this.d + this.f / 2, this.e + this.f + eo.x / 2, null, this.s.a);
            this.m.a(this.d + this.f - 12, this.e + 10, dh.N, "");
        }
        this.u = new eo(fr.at, 0, this);
        this.w = new eo(fr.s, 1, this);
        this.v = new eo(fr.r, 2, this);
        if (er.I) {
            this.w.a(this.d + eo.w / 2, this.l - eo.x / 2, dh.P, this.w.a);
            this.v.a(this.d + eo.w / 2, this.l - eo.x / 2, dh.P, this.v.a);
        }
        if (!er.I) {
            this.gU = this.w;
        }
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
            case 1: {
                gr.a().c((byte)1, cz.b.cX);
            }
        }
        super.b(n2, n3);
    }

    public void a(int n2, int n3) {
        ax ax2 = (ax)c.a("" + (this.j + this.D));
        switch (n2) {
            case 0: {
                if (ax2 == null) break;
                gr.a().a(5, null, "", (short)cz.b.cP, ax2.V, (byte)0);
                s.b("send buy fastion item to sv " + ax2.V + " " + cz.b.cP);
                break;
            }
            case 1: {
                this.D = 12;
                if (er.I) break;
                this.gU = this.v;
                break;
            }
            case 2: {
                this.D = 0;
                if (er.I) break;
                this.gU = this.w;
            }
        }
    }

    public void c(int n2, int n3) {
        switch (n2) {
            case 1: {
                gr.a().a((byte)0, cz.b.cX);
                break;
            }
            case 0: {
                er.i.a(cz.b.cX, "", "", (byte)0, true);
                er.j();
                break;
            }
            case 2: {
                gr.a().b((byte)1, cz.b.cX);
                break;
            }
            case 3: {
                gr.a().a((byte)0, cz.b.cX, (byte)0, (short)0, 0);
                break;
            }
            case 4: {
                gr.a().c((byte)0, cz.b.cX);
                break;
            }
        }
        super.c(n2, n3);
    }

    public void a(byte by2) {
        if (er.I) {
            this.gU = null;
        }
        this.B = by2;
        if (by2 == z) {
            if (!er.I) {
                this.gT = this.m;
                this.gU = this.s;
                this.gS = this.n;
            } else {
                this.gU = this.s;
                this.gT = this.m;
            }
        } else {
            this.B = y;
            if (!er.I) {
                this.gT = this.m;
                this.gS = this.n;
            } else {
                this.gT = this.m;
            }
        }
    }

    private void b() {
        t t2 = new t("Info_Other_Player menu");
        t2.a(this.o);
        t2.a(this.p);
        if (cm.S == null || cm.S.b.a() < 5) {
            t2.a(this.q);
        }
        t2.a(this.r);
        if (this.B == y && ge.N != 1) {
            t2.a(this.t);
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
        int n5 = this.e;
        int n6 = this.d;
        this.a(n2, n6, n5, this.f, this.f, cz.b.cX);
        n6 += 10;
        n5 += er.ai + 2;
        if (cz.b.dm != null) {
            b.b(n2, n6 - 10 + this.f / 2, n5 + 7, -2);
            n5 += this.i;
        }
        m.x.a(n2, fr.ai + cz.b.bM, n6, n5, 0, false);
        m.x.a(n2, "HP: " + cz.b.bD + "/" + cz.b.bE, n6, n5 += this.i, 0, false);
        n5 += this.i;
        if (a != null) {
            a.a(n2, this.d + this.f / 2 + 30, this.e + 90 - dx.aa / 2 + 5, dx.aa, dx.aa / 2, 0, 0);
        }
        b.c(n2, this.d + this.f / 2, this.e + 90, 0);
        for (n4 = 0; n4 < ei.aS; n4 = (int)((byte)(n4 + 1))) {
            n3 = this.k + n4 % this.g * this.C;
            int n7 = this.l + n4 / this.g * this.C;
            ax ax2 = (ax)c.a("" + (n4 + this.D));
            if (ax2 != null) {
                if (ax2.V > -1) {
                    ax2.a(n2, n3 + dx.aa / 2, n7 + dx.aa / 2, dx.aa, 0, 0);
                } else if (this.D < 12) {
                    n2.a(dx.af[6], 0, n4 * 20, 20, 20, 0, n3 + dx.aa / 2, n7 + dx.aa / 2, 3, false);
                }
            } else if (this.D < 12) {
                n2.a(dx.af[6], 0, n4 * 20, 20, 20, 0, n3 + dx.aa / 2, n7 + dx.aa / 2, 3, false);
            }
            n2.a(dx.ax[4]);
            n2.b(n3, n7, this.C, this.C, false);
        }
        n2.a(dx.ax[3]);
        if (this.j >= 0) {
            n4 = this.k + this.j % this.g * this.C;
            n3 = this.l + this.j / this.g * this.C;
            n2.b(n4, n3, this.C, this.C, false);
            n2.a(dx.ax[2]);
            n2.b(n4 + 1, n3 + 1, this.C - 2, this.C - 2, false);
        }
        if (er.I) {
            if (this.D < 12) {
                this.w.a(n2, this.d + eo.w / 2, this.l - eo.x / 2);
            } else {
                this.v.a(n2, this.d + eo.w / 2, this.l - eo.x / 2);
            }
        }
        if (!er.t.a && er.x == null && dx.aC > dx.ao) {
            this.x.b(n2, false);
        }
        super.b(n2);
    }

    public void h() {
        if (er.I) {
            if (this.D < 12) {
                this.w.c();
            } else {
                this.v.c();
            }
        }
        if (b == null) {
            this.m.a();
        }
        this.aV.h();
        if (this.x.ap != null) {
            this.x.ap.d();
        }
        if (this.E != null) {
            this.a(this.E);
        }
        if (this.x != null) {
            this.x.h();
        }
    }

    public void a(ax ax2) {
        if (dx.aC < dx.ao + 2 && ++dx.aC == dx.ao) {
            this.b(ax2);
        }
        if (this.x.aD == null && ax2 != null && ax2.u != 5) {
            if (ax2.k == null) {
                if (ax2.o % 100 == 3) {
                    if (this.x.a == 0) {
                        gr.a().a((byte)0, (byte)ax2.V);
                    }
                    ++ax2.o;
                } else {
                    ++ax2.o;
                }
            } else {
                this.x.aO = ax2.M;
                this.x.aD = ax2.k;
                this.x.aG = ax2.m;
                this.c(ax2);
            }
        }
    }

    public void a_() {
        int n2 = this.j;
        if (this.x.ap != null) {
            if (er.ax[2]) {
                this.x.ap.h = this.x.ap.h > 0 ? (this.x.ap.h -= er.aj) : 0;
                er.g(2);
            } else if (er.ax[8]) {
                this.x.ap.h = this.x.ap.h < this.x.ap.l ? (this.x.ap.h += er.aj) : this.x.ap.l;
                er.g(8);
            }
        } else if (er.ax[2]) {
            if (this.j >= this.g) {
                this.j -= this.g;
            }
            er.g(2);
        } else if (er.ax[8]) {
            if (this.j < ei.aS - this.g) {
                this.j += this.g;
            }
            er.g(8);
        }
        if (er.ax[4]) {
            --this.j;
            er.g(4);
        } else if (er.ax[6]) {
            ++this.j;
            er.g(6);
        }
        if (n2 != this.j) {
            if (this.j >= 0) {
                this.j = (byte)this.a(this.j, ei.aS - 1, false);
                dx.aC = 0;
                this.E = (ax)c.a("" + (this.j + this.D));
            } else {
                this.j = -1;
            }
            this.x.ap = null;
        }
        super.a_();
    }

    public void b(ax ax2) {
        if (this.j < 0) {
            dx.aC = 0;
            return;
        }
        this.x.aD = null;
        this.x.aE = null;
        this.x.aF = null;
        int n2 = this.j;
        if (ax2 == null) {
            dx.aC = 0;
            return;
        }
        if (ax2.f()) {
            dx.aC = 0;
            return;
        }
        this.x.aK = ax2.s;
        this.x.aM = this.k + n2 % this.g * this.C + dx.aa / 2 - this.x.aK / 2;
        if (this.x.aM < 0) {
            this.x.aM = 0;
        }
        if (this.x.aM + this.x.aK > er.ae) {
            this.x.aM = er.ae - this.x.aK;
        }
        this.c(ax2);
        this.x.aJ = ax2.g;
        this.x.aF = ax2.l;
        this.x.aI = ax2.n;
        this.x.aL = ax2.U;
        this.x.aO = ax2.M;
    }

    public void c(ax ax2) {
        int n2 = 2;
        this.x.aD = ax2.k;
        this.x.aO = ax2.M;
        this.x.aG = ax2.m;
        if (ax2.k != null) {
            n2 += ax2.k.length;
        }
        if (ax2.l != null) {
            n2 += ax2.l.length;
        }
        int n3 = this.j;
        this.x.aN = this.l + (n3 / this.g + 1) * this.C;
        if (er.I) {
            if (this.x.aN + n2 * er.aj > er.af) {
                this.x.aN = er.af - n2 * er.aj;
            }
        } else if (this.x.aN + n2 * er.aj > er.af - eo.x) {
            this.x.aN = er.af - eo.x - n2 * er.aj;
        }
        if (this.B == z && er.I && this.x.aN + n2 * er.aj > this.e + this.f) {
            this.x.aN = this.e + this.f - n2 * er.aj;
        }
        this.x.ap = null;
        if ((n2 + 1) * er.aj > dx.W) {
            this.x.ap = new du(this.x.aM, this.x.aN, this.x.aK, dx.W, 0, 0, (n2 + 1) * er.aj - dx.W);
        }
        if (ax2.G == 1) {
            this.x.aK += eo.w / 2;
            this.x.au = this.u;
        } else {
            this.x.au = null;
            this.x.ay = 0;
            this.x.az = 0;
        }
    }

    public void b_() {
        boolean bl2 = false;
        if (this.x.ap != null && er.c(this.x.ap.e, this.x.ap.f, this.x.ap.a, this.x.ap.c)) {
            this.x.ap.b();
        }
        if (!bl2) {
            if (er.b(this.k, this.l, this.C * this.g, this.C * this.h)) {
                er.aa = false;
                byte by2 = (byte)((er.ap - this.k) / this.C + (er.aq - this.l) / this.C * this.g);
                if (by2 >= 0 && by2 < ei.aS && by2 != this.j) {
                    this.j = by2;
                    dx.aC = 0;
                    this.E = (ax)c.a("" + (this.j + this.D));
                    this.x.ap = null;
                }
            }
            if (er.aa && er.c(this.d + this.f / 2 - 25, this.e + 90 - 60, 50, 70)) {
                this.n.a();
                er.aa = false;
            }
        }
        super.b_();
    }
}

