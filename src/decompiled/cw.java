/*
 * Decompiled with CFR 0.152.
 */
public class cw
extends df {
    int a = 180;
    int b = 160;
    j c;
    public static t d = new t("CreateChar VecDefaultchar");
    public static final int e = 0;
    int f;
    int g;
    int h;
    int i = 0;
    int j = 0;
    byte[] k;
    byte[][] l = s.c(4, 3);
    byte[][] m = new byte[][]{{8, 9}, {10, 11}};
    byte[][] n = new byte[][]{{0, 1}, {2, 3}};
    int o = 2;
    int p = 2;
    byte q = 0;
    t r = new t("CreateChar veccmd");
    eo s;
    eo t;
    eo u;
    eo v;
    eo w;
    int x;

    public void a(byte by2) {
        r.f();
        if (dd.y == 0) {
            r.a(0, r.c, true);
        } else {
            r.a(1, r.c, true);
        }
        this.q = by2;
        super.a();
    }

    public cw() {
        if (er.I) {
            this.b = 182;
            this.a = 200;
        }
        this.b();
    }

    public void b() {
        int n2;
        d.b();
        this.gU = new eo(fr.ah, 0);
        this.w = new eo(fr.al, 1);
        if (er.I) {
            n2 = eo.w / 2;
            if (n2 < this.a / 4) {
                n2 = this.a / 4;
            }
            this.gU.a(er.ag - n2, er.ah + this.b / 2 + 4, null, this.gU.a);
            this.w.a(er.ag + n2, er.ah + this.b / 2 + 4, null, this.w.a);
        }
        this.gS = this.w;
        for (n2 = 0; n2 < 4; ++n2) {
            ce ce2 = new ce(n2, 0, "", 0, 0);
            ce2.bK = (byte)n2;
            ce2.cq = n2;
            ce2.cp = n2;
            ce2.cn = -1;
            ce2.co = 0;
            ce2.cs = n2;
            ce2.ck = ce2.cr = 8 + n2;
            ce2.dc = 0;
            ce2.ct = -1;
            ce2.bg = this.a / 5 + n2 * this.a / 4;
            ce2.bh = this.b / 5 * 2;
            ce2.fb = 0;
            d.a(ce2);
        }
        this.k = new byte[4];
        this.j = fa.g(4);
        this.i = 0;
        df.aX.a(d.a() * this.a / 4, 0, this.j * this.a / 4, 0);
        this.c = new j(er.ag - this.a / 2 + this.a / 5 - 25, er.ah - this.b / 2 + this.b / 2 + 10, 60);
        if (!er.I) {
            this.c.a(true);
        } else {
            this.s = new eo(fr.hu[this.j], 0, this);
            this.r.a(this.s);
            ce ce3 = (ce)d.a(this.j);
            this.t = new eo(fr.hN[this.j / 2][ce3.cs % this.o], 1, this);
            this.r.a(this.t);
            int n3 = ce3.cr;
            if (n3 < 8) {
                n3 = ce3.ck;
            }
            this.u = new eo(fr.hO[0][n3 - 8], 2, this);
            this.r.a(this.u);
            this.v = new eo(fr.hO[1][ce3.co], 3, this);
            this.r.a(this.v);
            int n4 = er.ag - this.a / 2;
            int n5 = er.ah - this.b / 2 - er.ai / 2;
            for (int i2 = 0; i2 < this.r.a(); ++i2) {
                eo eo2 = (eo)this.r.a(i2);
                eo2.a(n4 + this.a / 3 * 2, n5 + this.b / 5 * (i2 + 1) + 5, dh.P, eo2.a);
            }
        }
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                this.i = 0;
                ++this.j;
                this.g = 0;
                if (this.j == 4) {
                    df.aX.b = -this.a / 4;
                }
                this.j = this.a(this.j, fr.hu.length - 1, true);
                df.aX.d = this.j * this.a / 4;
                this.s.a = fr.hu[this.j];
                ce ce2 = (ce)d.a(this.j);
                this.t.a = fr.hN[this.j / 2][ce2.cs % this.o];
                break;
            }
            case 1: 
            case 2: 
            case 3: {
                this.i = n2;
                this.a(1);
            }
        }
    }

    public void b(int n2, int n3) {
        switch (n2) {
            case 0: {
                String string = this.c.l();
                if (string.length() < 6) {
                    er.a(fr.ak);
                    break;
                }
                ce ce2 = (ce)d.a(this.j);
                gr.a().a(ce2.bK, string, (byte)ce2.cs, (byte)ce2.ck, (byte)ce2.co, this.q);
                er.a(fr.aQ, null);
                break;
            }
            case 1: {
                if (di.f.a() == 0) {
                    er.d.a();
                    e.a().c();
                    cy.g = new cm(0, 0, "unname", 0, 0);
                    break;
                }
                er.k.a();
            }
        }
        super.b(n2, n3);
    }

    public void b(n n2) {
        Object object;
        int n3;
        ev.a(n2);
        ev.b(n2);
        ez.a(n2, er.ag - this.a / 2, er.ah - this.b / 2 - er.ai / 2, this.a, this.b, true, (byte)0);
        n2.a(er.ag - this.a / 2, er.ah - this.b / 2 - er.ai / 2);
        ce ce2 = (ce)d.a(this.j);
        for (n3 = 0; n3 < fr.ht.length; ++n3) {
            m.p.a(n2, fr.ht[n3], this.a / 3 * 2, this.b / 5 * n3 + this.b / 10, 2, false);
        }
        if (!er.I) {
            ez.a(n2, fr.hu[this.j], this.a / 3 * 2, this.b / 5, 2, 2);
            ez.a(n2, fr.hN[this.j / 2][ce2.cs % this.o], this.a / 3 * 2, this.b / 5 * 2, 2, 2);
            n3 = ce2.cr;
            if (n3 < 8) {
                n3 = ce2.ck;
            }
            ez.a(n2, fr.hO[0][n3 - 8], this.a / 3 * 2, this.b / 5 * 3, 2, 2);
            ez.a(n2, fr.hO[1][ce2.co], this.a / 3 * 2, this.b / 5 * 4, 2, 2);
        }
        if (!er.I) {
            n2.a(bj.dx, 0, 0, 11, 9, 5, this.a / 3 * 2 - 35 - this.h / 2 % 4, this.b / 5 * (this.i + 1) + 4, 3, false);
            n2.a(bj.dx, 0, 0, 11, 9, 6, this.a / 3 * 2 + 35 + this.h / 2 % 4, this.b / 5 * (this.i + 1) + 4, 3, false);
        }
        m.w.a(n2, fr.aj, this.a / 5 + 4, this.b / 2 + 5, 2, false);
        n2.a(8, 2, this.a / 5 * 2 - 12, this.b - 4);
        n.a(n2);
        n2.e();
        n2.b(er.ag - this.a / 2, er.ah - this.b / 2 - er.ai / 2);
        n2.b(8, 2, this.a / 5 * 2 - 12, this.b - 4);
        n2.a(-df.aX.b, 0);
        for (n3 = 0; n3 < d.a(); ++n3) {
            object = (ce)d.a(n3);
            if (n3 == 0) {
                ((bj)object).c(n2, ((bj)object).bg + this.a / 4 * d.a(), ((bj)object).bh, ((bj)object).dc);
            }
            if (n3 == d.a() - 1) {
                ((bj)object).c(n2, ((bj)object).bg - this.a / 4 * d.a(), ((bj)object).bh, ((bj)object).dc);
            }
            ((bj)object).c(n2, -1);
            if (((bj)object).db == 2) {
                ((bj)object).dE.a((bj)object);
            } else if (((bj)object).db == 1) {
                ++((bj)object).bi;
                if (((bj)object).bi > ((bj)object).cy.length - 1) {
                    ((bj)object).bi = 0;
                }
                ((bj)object).cv = ((bj)object).cy[((bj)object).bi];
            } else {
                ((bj)object).R();
            }
            ((bj)object).T();
        }
        n.a(n2);
        n2.d();
        er.a(n2);
        for (n3 = 0; n3 < this.r.a(); ++n3) {
            object = (eo)this.r.a(n3);
            ((eo)object).a(n2, ((eo)object).r, ((eo)object).s);
        }
        this.c.b(n2);
        n2.c();
        if (dh.bm == 0) {
            if (!s.q) {
                n2.a(ez.hw, 0, 0, 0, false);
            }
        } else if (dh.bm == 1) {
            dh.m(n2);
        }
        if (dd.k) {
            m.y.a(n2, fr.H, er.ae, 0, 1, false);
            n2.a(16514362);
            n2.c(er.ae - dd.z + (s.q ? 14 : 0), 10, dd.z, 1, false);
        }
        super.b(n2);
    }

    public void h() {
        if (dd.q < 20 && (dd.q += 4) > 20) {
            dd.q = 20;
        }
        if (this.g == 0) {
            ce ce2 = (ce)d.a(this.j);
            ce2.dc = 0;
        } else if (this.g == 30 || this.g == 10) {
            ce ce3 = (ce)d.a(this.j);
            ce3.db = 2;
            ce3.bi = 0;
            ce3.n();
            ce3.dE.a(ce3.bK);
        } else if (this.g == 50) {
            ce ce4 = (ce)d.a(this.j);
            ce4.db = 1;
            ce4.bi = 0;
        } else if (this.g > 80) {
            ce ce5 = (ce)d.a(this.j);
            this.g = 1;
            ce5.db = 0;
            ce5.bi = 0;
            ++ce5.dc;
            ce5.dc %= 4;
        }
        ++this.g;
        this.c.h();
        ++this.h;
        df.aX.b();
        df.aX.b();
        ev.c();
    }

    public void a_() {
        if (er.ax[4]) {
            if (this.i == 0) {
                --this.j;
                this.g = 0;
            } else {
                this.a(-1);
            }
            er.g(4);
            this.c.z = this.c.l().length() + 1;
        } else if (er.ax[6]) {
            if (this.i == 0) {
                ++this.j;
                this.g = 0;
            } else {
                this.a(1);
            }
            er.g(6);
            this.c.z = this.c.l().length() + 1;
        } else if (er.ax[2]) {
            --this.i;
            er.g(2);
        } else if (er.ax[8]) {
            ++this.i;
            er.g(8);
        }
        this.i = this.a(this.i, fr.ht.length - 1, true);
        if (this.j == 4) {
            df.aX.b = -this.a / 4;
        } else if (this.j == -1) {
            df.aX.b = 4 * this.a / 4;
        }
        this.j = this.a(this.j, fr.hu.length - 1, true);
        df.aX.d = this.j * this.a / 4;
        this.gT = this.c.f() ? this.c.a() : null;
        if (er.av[3]) {
            this.x = (this.x + 1) % 4;
        }
        super.a_();
    }

    public void a(int n2) {
        ce ce2 = (ce)d.a(this.j);
        switch (this.i) {
            case 1: {
                ce2.cs += n2;
                ce2.cs = this.j / this.o * this.o + this.a(ce2.cs - this.j / this.o * this.o, this.o - 1, true);
                if (!er.I) break;
                this.t.a = fr.hN[this.j / 2][ce2.cs % this.o];
                break;
            }
            case 2: {
                ce2.cr += n2;
                ce2.ck = ce2.cr = 8 + this.j / this.p * this.p + this.a(ce2.cr - 8 - this.j / this.p * this.p, this.p - 1, true);
                if (!er.I) break;
                int n3 = ce2.cr;
                if (n3 < 8) {
                    n3 = ce2.ck;
                }
                this.u.a = fr.hO[0][n3 - 8];
                break;
            }
            case 3: {
                ce2.co += n2;
                ce2.co = this.a(ce2.co, fr.hO[1].length - 1, true);
                if (!er.I) break;
                this.v.a = fr.hO[1][ce2.co];
            }
        }
    }

    public void b(int n2) {
        if (this.c.f()) {
            this.c.d(n2);
        }
        super.b(n2);
    }

    public void b_() {
        this.c.g();
        for (int i2 = 0; i2 < this.r.a(); ++i2) {
            eo eo2 = (eo)this.r.a(i2);
            eo2.c();
        }
        super.b_();
    }

    public void d_() {
        this.w.a();
    }
}

