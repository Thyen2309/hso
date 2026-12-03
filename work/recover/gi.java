/*
 * Decompiled with CFR 0.152.
 */
public class gi
extends df {
    int a;
    int b;
    int c;
    int d;
    int e;
    int f;
    int g;
    fw h = new fw();
    eo i;
    public p j;
    byte k = (byte)-1;
    boolean l = true;

    public static gi b() {
        if (er.q == null) {
            er.q = new gi();
        }
        return er.q;
    }

    public void a() {
        this.l = true;
        this.aV = er.e;
        this.f();
        super.a();
        if (this.a == this.c && this.b == this.d) {
            this.l = false;
        }
    }

    public void f() {
        this.i = new eo(fr.al, -1, this);
        this.a = er.v.a;
        this.b = er.v.b;
        this.c = er.u.o;
        this.d = er.u.p;
        if (this.c > er.ae - er.ai) {
            this.c = er.ae - er.ai;
        }
        if (this.d > er.af - er.ai) {
            this.d = er.af - er.ai;
        }
        this.e = (this.c - this.a) / 5;
        this.f = (this.d - this.b) / 5;
        if (er.I) {
            this.g = 3;
            this.j = gh.a(this.g);
        } else {
            this.g = gh.c;
            this.j = gh.e;
        }
        this.k = (byte)-1;
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                if (!this.l) {
                    this.k = (byte)2;
                    return;
                }
                if (this.k != 0) break;
                this.k = 1;
            }
        }
    }

    public void b(n n2) {
        Object object;
        int n3;
        this.aV.b(n2);
        if (cy.t.i(er.u.m)) {
            er.a(n2);
            n2.e(0, 0, er.ae, er.af, 0, 60, false);
        }
        if (er.I) {
            n2.a(er.ae - this.a * this.g, 0);
        } else {
            n2.a(er.ae - this.a * this.g - 3, er.af - 23 - this.b * this.g);
        }
        n2.a(-9164782);
        n2.c(-3, -3, this.a * this.g + 6, this.b * this.g + 6, false);
        n2.a(-470164);
        n2.c(-2, -2, this.a * this.g + 4, this.b * this.g + 4, false);
        n2.a(-12052464);
        n2.c(-1, -1, this.a * this.g + 2, this.b * this.g + 2, false);
        n2.a(0, 0, this.a * this.g, this.b * this.g);
        if (this.j != null) {
            n2.a(this.j, 0, 0, 0, false);
        }
        if (ge.N == 2) {
            for (n3 = 0; n3 < cy.k.a(); ++n3) {
                object = (bj)cy.k.a(n3);
                if (((bj)object).cQ != 1) continue;
                ez.hy.b(11, ((bj)object).bg / ge.C * this.g, ((bj)object).bh / ge.C * this.g, 0, 3, n2);
            }
        }
        for (n3 = 0; n3 < gh.f.a(); ++n3) {
            object = (bz)gh.f.a(n3);
            ez.hy.b(((bz)object).d + 4, ((bz)object).b / ge.C * this.g, ((bz)object).c / ge.C * this.g, 0, 3, n2);
        }
        ez.hy.b(cy.g.db == 4 ? 9 : cy.g.dc, cy.g.bg / ge.C * this.g, cy.g.bh / ge.C * this.g, 0, 3, n2);
        n2.a(-16776961);
        if (cm.S != null) {
            for (n3 = 0; n3 < cm.S.b.a(); ++n3) {
                object = (cc)cm.S.b.a(n3);
                if (((cc)object).b.compareTo(cy.g.cX) == 0 || ((cc)object).d != er.u.m) continue;
                ez.hy.b(10, ((cc)object).e / ge.C * this.g, ((cc)object).f / ge.C * this.g, 0, 3, n2);
            }
        }
        if (gh.g != null && gh.g.r == er.u.m) {
            n3 = gh.g.c;
            int n4 = gh.g.d;
            if (n3 < this.h.b + 3) {
                n3 = this.h.b + 3;
            }
            if (n3 > this.h.b + this.a * this.g - 3) {
                n3 = this.h.b + this.a * this.g - 3;
            }
            if (n4 < this.h.c + 3) {
                n4 = this.h.c + 3;
            }
            if (n4 > this.h.c + this.b * this.g - 3) {
                n4 = this.h.c + this.b * this.g - 3;
            }
            dn.m.b(er.at / 2 % dn.m.c, n3, n4, 0, 3, n2);
        }
        n2.c();
        er.a(n2);
        if (cy.t.i(er.u.m)) {
            cy.t.a(n2, 10, 40, 20, 20);
        }
        cy.t.c(n2, er.ae, 0);
    }

    public void h() {
        if (this.k == 2) {
            this.j = null;
            this.aV.a();
        } else if (this.k == 1) {
            if (this.a > er.v.a) {
                this.a -= this.e * 2;
                if (this.a <= er.v.a) {
                    this.a = er.v.a;
                    this.k = (byte)2;
                }
            }
            if (this.b > er.v.b) {
                this.b -= this.f * 2;
                if (this.b <= er.v.b) {
                    this.b = er.v.b;
                    this.k = (byte)2;
                }
            }
        } else {
            if (this.a < this.c) {
                this.a += this.e;
                if (this.a >= this.c) {
                    this.a = this.c;
                    this.k = 0;
                }
            }
            if (this.b < this.d) {
                this.b += this.f;
                if (this.b >= this.d) {
                    this.b = this.d;
                    this.k = 0;
                }
            }
        }
        this.aV.h();
        for (int i2 = 0; i2 < er.ax.length; ++i2) {
            if (!er.ax[i2]) continue;
            this.i.a();
            er.g(i2);
            break;
        }
    }

    public void b_() {
        if (er.Y) {
            this.i.a();
        }
    }
}

