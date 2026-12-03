/*
 * Decompiled with CFR 0.152.
 */
public class di
extends df {
    int a = 50;
    int b = 80;
    int c;
    int d;
    int e;
    public static t f = new t("PaintInfoGameScr VecSelectChar");
    int[][] g = s.a(3, 2);
    boolean h = false;
    boolean i = false;
    public static int j = -1;
    public static boolean k = false;
    public static boolean l = false;
    public static boolean m = false;
    int[] n = new int[0];
    eo o;
    int p = 0;
    public byte[] q = new byte[]{0, 1, 2, 1};
    public byte r = 0;
    ce s = null;
    int t = 0;

    public di() {
        this.d = (er.ae - this.a * 3) / 4;
        this.b();
    }

    public void a() {
        r.f();
        if (dd.y == 0) {
            r.a(0, r.c, true);
        } else {
            r.a(1, r.c, true);
        }
        this.t = 0;
        this.s = null;
        this.h = false;
        this.i = false;
        cm.k = false;
        cy.k.b();
        super.a();
        k = false;
        er.H.a();
        cy.t.a(s.c[er.P][0]);
        er.V = 0L;
    }

    public void b(int n2, int n3) {
        switch (n2) {
            case 0: {
                this.i();
                break;
            }
            case 1: {
                er.d.a();
                e.a().c();
                cy.g = new cm(0, 0, "unname", 0, 0);
            }
        }
        super.b(n2, n3);
    }

    public void b() {
        if (!er.I) {
            this.gU = new eo(fr.ab, 0);
        }
        this.o = new eo(fr.co, 1);
        if (er.I) {
            this.o.a(dh.J.a / 2, er.af - dh.J.b / 2, dh.J, this.o.a);
        }
        this.gS = this.o;
    }

    public void f() {
        this.o.a = fr.co;
    }

    public void b(n n2) {
        ev.a(n2);
        if (dd.t != null) {
            n2.a(dd.t, er.ag, er.ah - 60, 3, false);
        }
        ev.h(n2);
        cy.t.a(n2, s.c[er.P][0]);
        ev.i(n2);
        ev.g(n2);
        for (int i2 = 0; i2 < 3; ++i2) {
            if (i2 < f.a()) {
                ce ce2 = (ce)f.a(i2);
                ce2.c(n2, -1);
                m.p.a(n2, fr.ai + ce2.bM, ce2.bg, ce2.bh - ce2.bm - 10, 2, false);
                this.a(n2, ce2.cX, ce2.bg, ce2.bh - ce2.bm, i2, ce2.dm);
                continue;
            }
            this.a(n2, fr.as, this.g[i2][0], this.g[i2][1], i2, null);
        }
        ev.b(n2);
        super.b(n2);
        if (l) {
            n2.a(0);
            n2.c(0, 0, er.ae, er.af, false);
            if (dd.t != null) {
                n2.a(dd.t, er.ag, er.ah - 16, 3, false);
                n2.a(ez.hi, 0, er.at % 12 * 16, 16, 16, 0, er.ag, er.ah + p.b(dd.t.a) / 2 - 9, 3, false);
            }
        }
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
    }

    public void h() {
        cy.t.h();
        if (dd.q < 20 && (dd.q += 4) > 20) {
            dd.q = 20;
        }
        if (this.t > 0) {
            ++this.t;
            if (this.t == 18) {
                this.s.bi = 0;
                this.s.db = 1;
            }
        }
        if (!er.I) {
            this.gU.a = this.c > f.a() - 1 ? fr.ah : fr.ab;
        }
        if (dz.aT) {
            this.g();
        }
        for (int i2 = 0; i2 < f.a(); ++i2) {
            ce ce2 = (ce)f.a(i2);
            if (ce2.db == 2) {
                ce2.dE.a(ce2);
            } else if (ce2.db == 1) {
                ++ce2.bi;
                if (ce2.bi > ce2.cy.length - 1) {
                    ce2.bi = 0;
                }
                ce2.cv = ce2.cy[ce2.bi];
                if (this.h && !this.i) {
                    ce ce3 = (ce)f.a(this.c);
                    bm.g = true;
                    j = ce3.cP;
                    gr.a().a((byte)0, j);
                    dc.d = false;
                    er.f.a();
                    this.i = true;
                    cy.s.a = -1;
                    gr.a().a((byte)1, (byte)2, (byte[])null);
                    gr.a().a((byte)1, (byte)1, (byte[])null);
                    l = false;
                    gp.c = 0L;
                    gp.d = false;
                    gp.b = false;
                    dz.aT = false;
                }
                ce2.bh += ce2.bk;
            } else {
                ce2.R();
            }
            ce2.T();
        }
        ev.c();
        if (l && m) {
            this.i();
            m = false;
        }
    }

    public void g() {
        ce ce2 = (ce)f.a(this.c);
        bm.g = true;
        j = ce2.cP;
        gr.a().a((byte)0, j);
        dc.d = false;
        er.f.a();
        this.i = true;
        cy.s.a = -1;
        gr.a().a((byte)1, (byte)2, (byte[])null);
        gr.a().a((byte)1, (byte)1, (byte[])null);
        l = false;
        dz.aT = false;
    }

    public void a_() {
        if (l) {
            return;
        }
        if (!this.h) {
            if (er.ax[4]) {
                --this.c;
                er.o();
            } else if (er.ax[6]) {
                ++this.c;
                er.o();
            }
            this.c = this.a(this.c, 2, true);
            super.a_();
        }
    }

    public void a(t t2) {
        f.b();
        if (t2 != null) {
            f = t2;
        }
        for (int i2 = 0; i2 < 3; ++i2) {
            int n2 = er.ag - 80 + i2 * 80;
            int n3 = er.af - 60 - i2 % 2 * 25;
            if (i2 < f.a()) {
                ce ce2 = (ce)f.a(i2);
                int n4 = er.ag - 80 + i2 * 80;
                int n5 = er.af - 60 - i2 % 2 * 25;
                ce2.bg = n4;
                ce2.bh = n5;
            }
            this.g[i2][0] = n2;
            this.g[i2][1] = n3;
        }
    }

    private void a(n n2, String string, int n3, int n4, int n5, bc bc2) {
        m.p.a(n2, string, n3 - 1, n4 - 25, 2, false);
        m.p.a(n2, string, n3 + 1, n4 - 25, 2, false);
        m.p.a(n2, string, n3 - 1, n4 - 24, 2, false);
        m.p.a(n2, string, n3 + 1, n4 - 24, 2, false);
        m.p.a(n2, string, n3 - 1, n4 - 23, 2, false);
        m.p.a(n2, string, n3 + 1, n4 - 23, 2, false);
        m.p.a(n2, string, n3, n4 - 25, 2, false);
        m.p.a(n2, string, n3, n4 - 23, 2, false);
        m.s.a(n2, string, n3, n4 - 24, 2, false);
        if (bc2 != null) {
            fj fj2 = cb.i(bc2.a);
            if (fj2.a != null) {
                int n6 = (m.s.a(bc2.c) + 11) / 2;
                if (fj2.a != null) {
                    if (p.b(fj2.a.a) / 18 == 3) {
                        if (er.at % 6 == 0) {
                            int n7 = this.q.length;
                            if (n7 == 0) {
                                n7 = 1;
                            }
                            this.r = (byte)((this.r + 1) % n7);
                        }
                        n2.a(fj2.a, 0, this.q[this.r] * 18, 18, 18, 0, n3 - n6 + 6, n4 - 32, 3, true);
                    } else {
                        n2.a(fj2.a, n3 - n6 + 6, n4 - 32, 3, false);
                    }
                    ax.r.a(n3 - n6 + 6, n4 - 32 - 1, bc2.b(), 14, n2, 0);
                }
                m.s.a(n2, bc2.c, n3 - n6 + 15, n4 - 32 - 6, 0, false);
                n4 -= 18;
            }
        }
        if (n5 == this.c && !this.h && !er.I) {
            n2.a(ez.hf, n3, n4 - 35 + er.at % 5, 3, false);
        }
    }

    public void b_() {
        if (l) {
            return;
        }
        if (er.aa && !this.h) {
            for (int i2 = 0; i2 < this.g.length; ++i2) {
                if (!er.c(this.g[i2][0] - 5, this.g[i2][1] - 65, 50, 90)) continue;
                this.c = i2;
                this.i();
                this.c = this.a(this.c, 2, true);
                er.aa = false;
                break;
            }
        }
        super.b_();
    }

    public void i() {
        if (this.c > f.a() - 1) {
            r.b(41, r.b);
            er.l = new cw();
            er.l.a((byte)this.c);
        } else {
            this.h = true;
            this.t = 1;
            this.s = (ce)f.a(this.c);
            this.s.db = 2;
            this.s.bi = 0;
            this.s.n();
            this.s.dE.a(this.s.bK == 3 ? 16 : 1);
            this.s.dc = 0;
            if (this.s.bK == 2 || this.s.bK == 3) {
                r.b(16, r.b);
            } else {
                r.b(6, r.b);
            }
        }
    }

    public void d_() {
        this.o.a();
    }
}

