/*
 * Decompiled with CFR 0.152.
 */
public class dm
extends df {
    public int a = 0;
    public t b = new t("TabScreenNew VecTabScreen");
    public static eo c;
    public static eo d;
    public static final int e = 0;
    public static final int f = 1;
    public static int g;
    public static int h;
    public static int i;

    public dm() {
        d = new eo(fr.ac, 0, this);
        h = er.ae - 20;
        i = 17;
        if (er.I) {
            d.a(h, i, dh.N, "");
        }
    }

    public void b() {
        if (!er.I) {
            dm.d.a = fr.ac;
        }
    }

    public void a() {
        s.c("goi ham co truyen lastScreen");
    }

    public void a(df df2) {
        g = 10;
        if (cy.s.c_(6, 2)) {
            this.a = 2;
        }
        if (er.I) {
            dx.ac = 1;
            dx dx2 = this.g();
            dx2.b();
            dx.aC = 0;
            this.gT = d;
        } else {
            dx.ac = 0;
        }
        super.a();
        er.b.aV = df2;
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                if (this.aV == null || this.aV == er.b || er.b == er.B) {
                    er.e.a();
                } else {
                    this.aV.a(this.aV.aV);
                }
                if (!cy.s.c_(4, 9)) break;
                cy.s.d();
                cy.s.e();
            }
        }
    }

    public void a(t t2) {
        this.b.b();
        this.b = t2;
    }

    public void b(n n2) {
        dx dx2 = this.g();
        er.a(n2);
        dx.a().a(n2, dx2.Z, this.a, this.b, dx2.S);
        dx2.b(n2);
        er.a(n2);
        if (!er.t.a && er.x == null && er.y == null && er.b == this) {
            if (er.I) {
                super.k(n2);
            } else if (dx.ac == 0) {
                this.l(n2);
            } else {
                dx2.l(n2);
            }
        } else {
            g = 10;
        }
        if (cy.s.a >= 0 && !er.t.a && er.x == null && er.y == null && dx2.a != 0) {
            cy.s.a(n2, null, dx2.a);
        }
    }

    public void h() {
        if (this.aV == er.e) {
            this.aV.h();
        }
        dx dx2 = this.g();
        if (!er.t.a && er.x == null && er.b == this) {
            dx2.h();
        }
        if (er.t.a || er.x != null) {
            g = 10;
        } else if (g > 0) {
            --g;
        }
    }

    private dx g() {
        return (dx)this.b.a(this.a);
    }

    public void a_() {
        if (er.t.a || er.x != null || er.y != null) {
            return;
        }
        if (dx.ac == 0) {
            g = 10;
            this.gS = null;
            this.gU = null;
            this.gT = d;
            int n2 = this.a--;
            if (er.ax[2]) {
                er.o();
                if (el.bR) {
                    el.bo = null;
                    el.bn = null;
                    el.bp = null;
                    el.bR = false;
                }
            } else if (er.ax[8]) {
                ++this.a;
                er.o();
                if (el.bR) {
                    el.bo = null;
                    el.bn = null;
                    el.bp = null;
                    el.bR = false;
                }
            } else if (er.ax[4] || er.ax[6]) {
                er.o();
                er.n();
                this.f();
            }
            this.a = this.a(this.a, this.b.a() - 1, true);
            if (n2 != this.a) {
                df.aX.c = 0;
            }
            dx dx2 = this.g();
            if (dx2.a == 7 || dx2.a == 11) {
                dx2.b();
            }
            if (cy.s.c_(3, 8)) {
                if (dx2.a == 1) {
                    dx2.b();
                    cy.s.d();
                    cy.s.e();
                }
            } else if (cy.s.c_(7, 9)) {
                if (dx2.a == 3) {
                    dx2.b();
                    cy.s.d();
                    cy.s.e();
                }
            } else if (cy.s.c_(9, 1) && dx2.a == 4) {
                dx2.b();
                ++cy.s.b;
                cy.s.e();
            }
            super.a_();
        } else {
            dx dx3 = this.g();
            if (!er.t.a && er.x == null) {
                dx3.a_();
            }
        }
    }

    public void b_() {
        if (er.t.a || er.x != null || er.y != null) {
            return;
        }
        dx dx2 = this.g();
        if (dx2.a == 10 && el.bC != 0) {
            return;
        }
        if (er.b(dx.a().D, dx.a().E + er.af / 5, dx.aa + dx.ab * 2, dx.aa * this.b.a())) {
            int n2 = (er.aq - (dx.a().E + er.af / 5)) / dx.aa;
            if ((n2 = this.a(n2, this.b.a() - 1, false)) != this.a) {
                if (el.bR) {
                    el.bo = null;
                    el.bn = null;
                    el.bp = null;
                    el.bR = false;
                }
                g = 10;
                this.a = n2;
                this.f();
                dx2 = this.g();
                if (cy.s.c_(3, 8)) {
                    if (dx2.a == 1) {
                        cy.s.d();
                        cy.s.e();
                    }
                } else if (cy.s.c_(7, 9)) {
                    if (dx2.a == 3) {
                        cy.s.d();
                        cy.s.e();
                    }
                } else if (cy.s.c_(9, 1) && dx2.a == 4) {
                    ++cy.s.b;
                    cy.s.e();
                }
                r.b(41, r.b);
            }
            er.aa = false;
        }
        dx2.b_();
        super.b_();
    }

    public void f() {
        dx.ac = 1;
        dx dx2 = this.g();
        dx2.b();
    }

    public void b(int n2) {
        dx dx2 = this.g();
        dx2.b_(n2);
        super.b(n2);
    }

    public void b(t t2) {
    }

    static {
        g = 0;
    }
}

