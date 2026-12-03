/*
 * Decompiled with CFR 0.152.
 */
public class cx
extends df {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    eo n;
    eo o;
    public static t p = new t("EventScreen vecListEvent");
    public static t q = new t("EventScreen vecEventShow");
    public static t r = new t("EventScreen cmdList");
    fw s = new fw();
    du t;
    int u;
    int v;

    public cx() {
        this.n = new eo(fr.aI, 2, 0, (ez)this);
        this.o = new eo(fr.gM, 2, 1, (ez)this);
        this.a = er.ai + 5;
        this.b = er.ae / 4 * 3;
        if (this.b > 180) {
            this.b = 180;
        }
    }

    public void b() {
        this.n.a = fr.aI;
        this.o.a = fr.gM;
    }

    public void a(df df2) {
        super.a(df2);
        dh.t = 0;
    }

    public void f() {
        for (int i2 = 0; i2 < p.a(); ++i2) {
            be be2 = (be)p.a(i2);
            if (!be2.m) continue;
            p.d(be2);
            --i2;
        }
        this.d = eo.x * 3 / 2;
        if (er.I) {
            this.d = 0;
        }
        this.c = (er.af / 4 * 3 - (10 + er.ai)) / this.a + 1;
        this.e = this.a * this.c + 10 + er.ai;
        this.c += 2;
        this.f = 0;
        this.g = this.c;
        if (this.g > p.a()) {
            this.g = p.a();
        }
        this.h = er.ag - this.b / 2;
        this.i = er.ah - this.e / 2 - er.ai / 2;
        this.j = (this.b - 6) / 32;
        this.k = (this.e - 6) / 32;
        this.g();
    }

    private void g() {
        r.b();
        eo eo2 = new eo(fr.ac, -1, this);
        if (er.I) {
            eo2.a(this.h + this.b - 12, this.i + 10, dh.N, "");
            r.a(eo2);
        } else {
            if (p.a() > 0) {
                eo eo3 = new eo(fr.aa, 1, this);
                r.a(eo3);
            }
            r.a(eo2);
            this.a(0);
            this.gT = eo2;
        }
        this.s.a(0, this.a * p.a() - (this.e - er.ai - this.d), 0, 0);
        this.t = new du(this.h, this.i, this.b, this.e, 0, 0, this.s.g);
        if (this.l >= p.a()) {
            this.l = er.I ? -1 : 0;
        }
    }

    public void a(int n2) {
        this.m = 0;
        if (r.a() > 0) {
            int n3 = r.a();
            if (n3 == 1) {
                this.u = this.h + this.b / 2;
                this.v = 0;
            } else if (n3 == 2) {
                this.v = 20;
                this.u = this.h + this.b / 2 - this.v / 2 - eo.w / 2;
            } else {
                this.v = 20;
                this.u = this.h + this.b / 2 - this.v / 2 - eo.w / 2;
            }
            for (int i2 = 0; i2 < n3; ++i2) {
                eo eo2 = (eo)r.a(i2);
                eo2.h = false;
                if (n3 == 3 && i2 == 2) {
                    eo2.a(this.h + this.b / 2, this.i + this.e - eo.x - (n3 - 1) / 2 * (eo.x + 5) + 7 + i2 / 2 * (eo.x + 5) + n2, null, eo2.a);
                } else {
                    eo2.a(this.u + i2 % 2 * (eo.w + this.v), this.i + this.e - eo.x - (n3 - 1) / 2 * (eo.x + 5) + 7 + i2 / 2 * (eo.x + 5) + n2, null, eo2.a);
                }
                if (i2 != 0) continue;
                eo2.h = true;
            }
        }
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                this.aV.a(this.aV.aV);
                break;
            }
            case 1: {
                if (this.l < 0 || this.l >= p.a()) {
                    return;
                }
                if (this.l > 0) {
                    t t2 = new t("EventScreen vec");
                    t2.a(this.n);
                    t2.a(this.o);
                    er.t.a(t2, 2, fr.fk, false, null);
                    break;
                }
                this.n.a();
                break;
            }
            case 2: {
                if (this.l < 0 || this.l >= p.a()) {
                    return;
                }
                boolean bl2 = false;
                if (n3 == 1) {
                    bl2 = true;
                }
                be be2 = (be)p.a(this.l);
                this.a(bl2, be2);
            }
        }
    }

    public void b(n n2) {
        Object object;
        int n3;
        if (this.aV != null) {
            this.aV.b(n2);
        }
        if (er.b != this) {
            return;
        }
        er.a(n2);
        this.a(n2, this.h, this.i, this.b, this.e, fr.fk);
        int n4 = this.i + er.ai + 3;
        if (p.a() > 0) {
            n2.a(this.h + 4, n4, this.b - 8, this.e - er.ai - this.d - 6);
            n2.e();
            n2.b(this.h + 4, n4, this.b - 8, this.e - er.ai - this.d - 6);
            n2.a(0, -this.s.c);
            if (this.l >= 0) {
                n2.a(-4873075);
                n2.c(this.h + 4, n4 - 2 + this.l * this.a, this.b - 8, this.a - 1, true);
            }
            n4 += this.a * this.f;
            for (n3 = this.f; n3 < this.g; ++n3) {
                if (n3 < 0 && n3 >= p.a()) continue;
                object = (be)p.a(n3);
                int n5 = 0;
                if (((be)object).c == 1 && er.at % 20 > 9) {
                    n5 = 1;
                }
                dh.R.b(((be)object).b * 2 + 1 - n5, this.h + 20, n4 + this.a / 2 - 2, 0, 3, n2);
                if (er.I && n3 > 0) {
                    dh.H.b(0, this.h + this.b - 20, n4 + this.a / 2 - 2, 0, 3, n2);
                }
                m.s.a(n2, ((be)object).e, this.h + 35, n4 + 1, 0, true);
                m.x.a(n2, ((be)object).f, this.h + 42, n4 + 13, 0, true);
                n4 += this.a;
                if (n3 >= p.a() - 1) continue;
                n2.a(ez.hK[4]);
                n2.c(this.h + 6, n4 - 3, this.b - 12, 1, true);
            }
            n.a(n2);
            n2.d();
            n2.c();
        } else {
            m.x.a(n2, fr.fj, this.h + this.b / 2, n4 + 3, 2, true);
        }
        er.a(n2);
        if (r != null) {
            for (n3 = 0; n3 < r.a(); ++n3) {
                object = (eo)r.a(n3);
                ((eo)object).a(n2, ((eo)object).r, ((eo)object).s);
            }
        }
        this.l(n2);
    }

    public void h() {
        if (er.b == this) {
            this.aV.h();
        }
        int n2 = this.s.c;
        if (er.I) {
            this.t.d();
        } else {
            this.s.a();
        }
        super.h();
        int n3 = p.a();
        for (int i2 = 0; i2 < p.a(); ++i2) {
            be be2 = (be)p.a(i2);
            if (!be2.m) continue;
            p.d(be2);
            --i2;
        }
        if (this.l < 0 || this.l >= p.a()) {
            this.l = er.I ? -1 : 0;
        }
        if (this.s.c != n2 || n3 != p.a()) {
            this.f = this.s.c / this.a;
            this.g = this.f + this.c;
            if (this.g > p.a()) {
                this.g = p.a();
                this.f = this.g - this.c;
            }
            if (this.f < 0) {
                this.f = 0;
            }
        }
    }

    public void a_() {
        if (p.a() > 0) {
            if (er.ax[2]) {
                --this.l;
                er.g(2);
            } else if (er.ax[8]) {
                ++this.l;
                er.g(8);
            }
            this.l = this.a(this.l, p.a() - 1, true);
            this.s.c(0, this.l * this.a - (this.e / 2 - er.ai - this.d));
        } else if (r.a() > 1) {
            r.b();
            r.a(new eo(fr.ac, -1, this));
            this.a(0);
            this.l = 0;
        }
        if (r != null) {
            int n2 = r.a();
            if (!er.I && n2 > 0) {
                int n3 = this.m--;
                if (er.ax[4]) {
                    er.g(4);
                } else if (er.ax[6]) {
                    ++this.m;
                    er.g(6);
                }
                this.m = this.a(this.m, n2 - 1, false);
                if (n3 != this.m) {
                    for (int i2 = 0; i2 < n2; ++i2) {
                        eo eo2 = (eo)r.a(i2);
                        eo2.h = i2 == this.m;
                    }
                }
            }
        }
        if (er.ax[5]) {
            er.g(5);
            if (r != null && this.m < r.a()) {
                ((eo)r.a(this.m)).a();
            }
        }
        super.a_();
    }

    public void b_() {
        int n2;
        if (er.I) {
            this.t.b();
            this.s.c = this.t.i;
        }
        if (p.a() > 0 && er.b(this.h, this.i + er.ai, this.b, this.e - er.ai) && (n2 = (er.aq - (this.i + er.ai)) / this.a) >= 0 && n2 <= p.a() - 1) {
            this.l = n2;
            this.l = this.a(this.l, p.a() - 1, false);
            boolean bl2 = false;
            if (er.b(this.h + this.b - 30, this.i + er.ai, 30, this.e - er.ai) && this.l > 0) {
                bl2 = true;
            }
            be be2 = (be)p.a(this.l);
            this.a(bl2, be2);
            er.aa = false;
        }
        if (r != null) {
            for (n2 = 0; n2 < r.a(); ++n2) {
                eo eo2 = (eo)r.a(n2);
                eo2.c();
            }
        }
    }

    public void a(boolean bl2, be be2) {
        if (bl2) {
            be2.m = true;
            return;
        }
        t t2 = null;
        if (dh.t > 0) {
            --dh.t;
        }
        switch (be2.b) {
            case 0: {
                dy.b(be2.e);
                er.j();
                be2.c = 0;
                break;
            }
            case 1: {
                t2 = new t("EventScreen vec2");
                t2.a(new eo(fr.ce, 1, 1, (ez)be2));
                t2.a(new eo(fr.cf, 1, 2, (ez)be2));
                t2.a(new eo(fr.ac, -1));
                er.a(be2.e + fr.cd, t2);
                be2.c = 0;
                break;
            }
            case 2: {
                t2 = new t("EventScreen vec3");
                t2.a(new eo(fr.ce, 2, 1, (ez)be2));
                t2.a(new eo(fr.cf, 2, 0, (ez)be2));
                t2.a(new eo(fr.ac, -1));
                er.a(be2.e + fr.cJ, t2);
                be2.c = 0;
                break;
            }
            case 3: {
                t2 = new t("EventScreen vec4");
                t2.a(new eo(fr.ce, 3, 1, (ez)be2));
                t2.a(new eo(fr.cf, 3, 0, (ez)be2));
                t2.a(new eo(fr.ac, -1));
                er.a(be2.e + fr.cP, t2);
                be2.c = 0;
                break;
            }
            case 4: {
                t2 = new t("EventScreen vec5");
                t2.a(new eo(fr.ce, 4, 1, (ez)be2));
                t2.a(new eo(fr.ch, 4, 2, (ez)be2));
                t2.a(new eo(fr.aC, 4, 0, (ez)be2));
                er.a(be2.e + fr.fp + be2.d + " " + fr.cl + ".", t2);
                be2.c = 0;
                break;
            }
            case 5: {
                t2 = new t("EventScreen vec6");
                t2.a(new eo(fr.ce, 5, 1, (ez)be2));
                t2.a(new eo(fr.ac, -1));
                er.a(be2.e + fr.fy, t2);
                be2.c = 0;
            }
        }
    }

    public static be a(String string, byte by2) {
        for (int i2 = 0; i2 < p.a(); ++i2) {
            be be2 = (be)p.a(i2);
            if (be2.m) {
                p.d(be2);
                --i2;
                continue;
            }
            if (be2.b != by2 || be2.e.compareTo(string) != 0) continue;
            return be2;
        }
        return null;
    }

    public static be b(String string, byte by2) {
        for (int i2 = 0; i2 < q.a(); ++i2) {
            be be2 = (be)q.a(i2);
            if (be2.b != by2 || be2.e.compareTo(string) != 0) continue;
            return be2;
        }
        return null;
    }

    public static int c(String string, byte by2) {
        for (int i2 = 0; i2 < p.a(); ++i2) {
            be be2 = (be)p.a(i2);
            if (be2.b != by2 || be2.e.compareTo(string) != 0) continue;
            return i2;
        }
        return -1;
    }

    public void a(String string, byte by2, String string2, int n2) {
        be be2 = cx.a(string, by2);
        if (be2 == null) {
            be2 = new be(0, by2, string, string2);
            p.a(be2);
            this.g();
            this.f = this.s.c / this.a;
            this.g = this.f + this.c;
            if (this.g > p.a()) {
                this.g = p.a();
                this.f = this.g - this.c;
            }
            if (this.f < 0) {
                this.f = 0;
            }
        } else if (by2 == 0) {
            be2.f = string2;
        }
        if (string.compareTo(fr.dg) != 0) {
            ++dh.t;
            be2.c = 1;
            be2.d = n2;
            if (by2 != 0 || string.compareTo(fr.fT) != 0 && string.compareTo(fr.fS) != 0) {
                be be3 = cx.b(string, by2);
                if (be3 == null) {
                    be be4 = new be(be2.a, be2.b, be2.e, be2.f);
                    q.a(be4);
                } else if (by2 == 0) {
                    be3.f = be2.f;
                }
            }
        }
    }
}

