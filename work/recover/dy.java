/*
 * Decompiled with CFR 0.152.
 */
public class dy
extends dv {
    int a;
    int b;
    int c;
    int d;
    int e;
    byte f = (byte)5;
    static int g = 0;
    int h;
    public static t i = new t("MsgChat vecChatTab");
    static String[] j;
    public static do k;
    public static eo l;
    public static eo m;
    public static eo n;
    public static eo o;
    public static eo p;
    public static eo q;
    boolean r;
    boolean s;
    ec B = new ec();
    du C;
    fw D = new fw();
    int E = dx.aa;
    int F = dx.ab;
    int G;
    int H;
    int I;

    public dy() {
        this.t = er.ae / 4 * 3;
        if (this.t < 160) {
            this.t = 160;
        } else if (this.t > 240) {
            this.t = 240;
        }
        this.u = er.af - eo.x * 2 - 16;
        if (this.u > 240) {
            this.u = 240;
        }
        this.I = (this.u - 3 * this.E) / er.aj + 5;
        this.v = er.ag - this.t / 2;
        this.w = er.ah - this.u / 2;
        this.D.a(0, 0, 0, 0);
        this.a = this.E * 3;
        if (this.a > 70) {
            this.a = 70;
        }
        if (this.E < 20) {
            this.f = (byte)4;
        }
        this.b = (this.t - this.a - 20) / (this.E - 1) + 1;
        this.c = g - this.b / 2;
        if (this.c < 0) {
            this.c = 0;
        }
        this.d = this.c + this.b;
        if (this.d > i.a()) {
            this.d = i.a();
        }
        this.e = (this.t - (this.b - 1) * (this.E - 1) - this.a) / 2;
        l = new eo(fr.aE, 0, this);
        m = new eo(fr.aG, 1, this);
        n = new eo(fr.dl, -1, this);
        o = new eo(fr.aa, 2, this);
        p = new eo(fr.ce, 3, this);
        q = new eo(fr.cf, 4, this);
        this.C = new du(this.v, this.w + this.E, this.t, this.u - 3 * this.E, 0, 0, 0);
        this.B.a(this.v + this.t - 6, this.w + this.E + 10, this.u - this.E - j.b() - 25, dx.ax[9]);
        this.b();
    }

    public void a() {
        dy.l.a = fr.aE;
        dy.m.a = fr.aG;
        dy.n.a = fr.dl;
        dy.o.a = fr.aa;
        dy.p.a = fr.ce;
        dy.q.a = fr.cf;
    }

    public void b() {
        if (i.a() != 0) {
            if (k == null && i.a() > 0) {
                if (g < 0 || g >= i.a()) {
                    g = 0;
                }
                k = (do)i.a(g);
                this.g();
            }
            if (k != null) {
                this.g();
            }
            if (er.I) {
                o.a(this.v + this.t - 12, this.w - 14, dh.N, "");
            }
            this.gS = o;
        }
    }

    public void c() {
        g = 0;
        this.D.a(0, 0, 0, 0);
        this.C = new du(this.v, this.w + this.E, this.a, this.u - 3 * this.E, 0, 0, 0);
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                er.l();
                break;
            }
            case 0: {
                k.a(cy.g.cX);
                break;
            }
            case 1: {
                if (g < 0 || g >= i.a()) {
                    return;
                }
                do do_ = (do)i.a(g);
                if (do_ == null) break;
                be be2 = cx.a(do_.b, (byte)0);
                if (be2 != null) {
                    be2.m = true;
                }
                i.b(g);
                if (g > 0) {
                    --g;
                }
                if (i.a() == 0) {
                    k = null;
                    this.gS = null;
                    this.gU = null;
                    this.gT = n;
                    break;
                }
                this.g();
                break;
            }
            case 2: {
                if (er.I && i.a() == 1) {
                    er.l();
                    return;
                }
                t t2 = new t("MsgChat menu");
                if (g > 0) {
                    t2.a(m);
                }
                t2.a(n);
                er.t.a(t2, 2, fr.ci, false, null);
                break;
            }
            case 3: {
                gr.a().a((byte)1, dy.k.c);
                m.a();
                break;
            }
            case 4: {
                gr.a().a((byte)2, dy.k.c);
                m.a();
                break;
            }
        }
        super.a(n2, n3);
    }

    public void b(n n2) {
        er.a(n2);
        ez.c(n2, this.v - 10, this.w - er.ai - 6, this.t + 20, this.u + er.ai + 12, 0);
        this.a(n2);
        ez.a(n2, fr.ci, this.v + this.t / 2, this.w - er.ai + er.ai / 4, 2, 0);
        int n3 = this.v + this.e;
        int n4 = this.w + this.F;
        if (i.a() > 0 && k != null) {
            Object object;
            int n5;
            if (this.c > 0) {
                n2.a(dx.af[13], 0, this.r && er.at % 6 < 3 ? 16 : 0, 13, 8, 6, n3 - 6, n4 + this.F * 2, 3, true);
            }
            n2.a(dx.ax[7]);
            for (n5 = this.c; n5 < g; ++n5) {
                object = (do)i.a(n5);
                this.a(n2, n3, n4, this.E, this.E, ((do)object).e, (int)((do)object).d);
                m.w.a(n2, j[n5], n3 + this.E / 2, n4 + this.E / 2 - 7, 2, true);
                n3 += this.E - 1;
            }
            this.h = n3;
            n3 += this.a - 1;
            for (n5 = g + 1; n5 < this.d; ++n5) {
                object = (do)i.a(n5);
                this.a(n2, n3, n4, this.E, this.E, ((do)object).e, (int)((do)object).d);
                m.w.a(n2, j[n5], n3 + this.E / 2, n4 + this.E / 2 - 7, 2, true);
                n3 += this.E - 1;
            }
            if (this.d < i.a()) {
                n2.a(dx.af[13], 0, this.s && er.at % 6 < 3 ? 24 : 8, 13, 8, 6, n3 + 7, n4 + this.F * 2, 3, true);
            }
            this.a(n2, this.h, n4 - 1, this.a);
            String string = "";
            string = m.s.a(dy.k.b) < this.a - 4 ? dy.k.b : dy.k.b.substring(0, (this.f - 1) * 2) + "..";
            object = m.s;
            ((m)object).a(n2, string, this.h + this.a / 2, n4 + this.E / 2 - 7, 2, true);
            n2.a(this.v, n4 += this.E, this.t, this.u - this.E - 7 - (dy.k.g == 0 ? 17 : 0));
            n2.e();
            n2.b(this.v, n4, this.t, this.u - this.E - 7 - (dy.k.g == 0 ? 17 : 0));
            n2.a(0, -this.D.c);
            this.G = this.D.c / er.aj - 2;
            if (this.G < 0) {
                this.G = 0;
            }
            this.H = this.G + this.I;
            for (int i2 = this.G; i2 <= this.H; ++i2) {
                if (i2 >= dy.k.a.a() || i2 < 0) continue;
                bn bn2 = (bn)dy.k.a.a(i2);
                dx.b(bn2.b).a(n2, bn2.a, this.v + this.F, n4 + 2 + i2 * er.aj, 0, true);
            }
            n.a(n2);
            n2.d();
            n2.c();
            er.a(n2);
            if (this.D.g > 0) {
                this.B.b(n2);
            }
            if (dy.k.g == 0) {
                dy.k.f.b(n2);
            }
        } else {
            m.x.a(n2, fr.aF, this.v + this.t / 2, (n4 += this.E) + 2, 2, true);
        }
        super.b(n2);
    }

    public void a_() {
        if (i.a() > 0 && k != null) {
            int n2 = g++;
            if (er.ax[4]) {
                if (g != 0) {
                    --g;
                }
                er.g(4);
            } else if (er.ax[6]) {
                er.g(6);
            }
            g = this.a(g, i.a() - 1, true);
            if (er.ax[2]) {
                this.D.e -= er.aj;
                if (this.D.e < 0) {
                    this.D.e = 0;
                }
                er.g(2);
            } else if (er.ax[8]) {
                this.D.e += er.aj;
                if (this.D.e > this.D.g) {
                    this.D.e = this.D.g;
                }
                er.g(8);
            }
            if (n2 != g) {
                this.g();
            }
        }
        super.a_();
    }

    public void h() {
        if (er.I) {
            this.C.b();
            this.D.c = this.C.i;
        }
        this.r = false;
        this.s = false;
        if (i.a() > 0 && k != null) {
            for (int i2 = 0; i2 < i.a(); ++i2) {
                if (i2 >= this.c && i2 < this.d) continue;
                do do_ = (do)i.a(i2);
                if (!do_.e) continue;
                if (i2 < this.c) {
                    this.r = true;
                    continue;
                }
                this.s = true;
            }
            if (i.a() == 0) {
                g = 0;
            }
            if (this.D.g > 0) {
                this.B.a(this.D.c, this.D.g);
            }
            if (er.I) {
                this.C.d();
            } else {
                this.D.a();
                this.D.a();
            }
            if (dy.k.g == 0) {
                dy.k.f.h();
            }
        } else if (k == null && i.a() > 0) {
            g = 0;
            k = (do)i.a(g);
            this.g();
        }
        this.a_();
        this.b_();
        super.h();
    }

    public void b_(int n2) {
        if (i.a() > 0 && k != null && dy.k.g == 0) {
            dy.k.f.d(n2);
        }
        super.b_(n2);
    }

    public static void f() {
        j = new String[i.a()];
        for (int i2 = 0; i2 < j.length; ++i2) {
            do do_ = (do)i.a(i2);
            dy.j[i2] = do_.b.length() <= 4 ? do_.b : do_.b.substring(0, 4);
        }
    }

    public void b(int n2) {
        if (er.I) {
            this.C.l = dy.k.k;
            if (this.C.i + this.u / 4 > this.C.l && this.C.l > 0) {
                this.C.h += er.aj * n2;
            }
        } else {
            this.D.g = dy.k.k;
            if (this.D.c + this.u / 4 > this.D.g) {
                this.D.e += er.aj * n2;
            }
        }
    }

    public void g() {
        k = (do)i.a(g);
        if (this.gS == null) {
            this.gS = o;
        }
        if (dy.k.g == 0) {
            dy.k.f.b("");
            if (!er.I) {
                dy.k.f.a(true);
                this.gU = l;
                this.gT = dy.k.f.a();
            }
        } else if (dy.k.g == 2) {
            this.gU = p;
            this.gT = q;
        } else {
            this.gU = null;
            this.gT = null;
        }
        if (dy.k.d > 0) {
            dy.k.d = (byte)-1;
            dy.k.e = false;
        }
        if (dy.k.k > 0) {
            int n2 = dy.k.k - this.u / 4;
            if (n2 < 0) {
                n2 = 0;
            }
            if (er.I) {
                this.C.l = dy.k.k;
                this.C.h = dy.k.k;
            } else {
                this.D.a(0, dy.k.k, 0, n2);
                this.D.e = dy.k.k;
            }
        } else if (!er.I) {
            this.D.a(0, 0, 0, 0);
        } else {
            this.C.l = 0;
            this.C.h = 0;
        }
        this.c = g - this.b / 2;
        if (this.c < 0) {
            this.c = 0;
        }
        this.d = this.c + this.b;
        if (this.d > i.a()) {
            this.d = i.a();
            this.c = this.d - this.b;
            if (this.c < 0) {
                this.c = 0;
            }
        }
        dy.f();
        dm.g = 10;
    }

    public void b_() {
        if (i.a() > 0 && k != null) {
            if (dy.k.g == 0) {
                dy.k.f.g();
            }
            if (er.aa) {
                int n2 = this.v;
                int n3 = this.w;
                int n4 = n2 + this.e;
                int n5 = n4 + (this.b - 1) * (this.E - 1) + this.a;
                int n6 = g;
                if (er.c(this.v, n3, this.t, this.E)) {
                    if (er.ap < this.h && er.ap > n4) {
                        n6 = g + (er.ap - this.h) / (this.E - 1) - 1;
                        dm.g = 10;
                    } else if (er.ap > this.h + this.a && er.ap < n5) {
                        n6 = g + (er.ap - this.h - this.a) / (this.E - 1) + 1;
                    } else if (er.ap < n4) {
                        n6 = g - this.b;
                    } else if (er.ap > n5) {
                        n6 = g + this.b;
                    }
                }
                if ((n6 = this.a(n6, i.a() - 1, false)) != g) {
                    g = n6;
                    this.g();
                    er.aa = false;
                    dm.g = 10;
                }
            }
        }
        super.b_();
    }

    public void a(String string, String string2, String string3, byte by2, boolean bl2) {
        String[] stringArray;
        for (int i2 = 0; i2 < i.a(); ++i2) {
            stringArray = (String[])i.a(i2);
            if (stringArray.b.compareTo(string) != 0) continue;
            if (bl2) {
                g = i2;
            }
            if (string3.length() > 0) {
                stringArray.a(string2 + string3, string);
                String[] stringArray2 = m.x.b(string3, er.j.b / 5 * 2);
                er.j.a(string, (byte)0, stringArray2[0], 0);
            }
            return;
        }
        do do_ = new do(string, by2);
        if (by2 == 0) {
            do_.a(fr.bv + string, string);
        }
        if (string3.length() > 0) {
            do_.a(string2 + string3, string);
            stringArray = m.x.b(string3, er.j.b / 2);
            er.j.a(string, (byte)0, stringArray[0], 0);
        }
        i.a(do_);
        this.i();
        if (bl2) {
            g = i.a() - 1;
        }
    }

    public void i() {
        dy.f();
        this.c = g - this.b / 2;
        if (this.c < 0) {
            this.c = 0;
        }
        this.d = this.c + this.b;
        if (this.d > i.a()) {
            this.d = i.a();
            this.c = this.d - this.b;
            if (this.c < 0) {
                this.c = 0;
            }
        }
    }

    public void a(n n2, int n3, int n4, int n5, int n6, boolean bl2, int n7) {
        if (bl2 && (n7 + er.at) % 8 < 4) {
            dm.g = 10;
            if (er.J) {
                dx.a(n2, n3 + 1, n4 + 1, n5 - 2, n6 - this.F - 1, 3);
            } else {
                n2.a(dx.af[10], 0, 0, n5 - 2, n6 - this.F - 1, 0, n3 + 1, n4 + 1, 0, true);
            }
        }
        n2.c(n3, n4 + 1, 1, n6 - 1, true);
        n2.c(n3 + 1, n4, n5 - 2, 1, true);
        n2.c(n3 + n5 - 1, n4 + 1, 1, n6 - 1, true);
    }

    public void a(n n2, int n3, int n4, int n5) {
        if (er.J) {
            dx.a(n2, n3, n4, n5, 32, 2);
        } else {
            for (int i2 = 0; i2 <= n5 / 32; ++i2) {
                if (i2 == 0) {
                    n2.a(dx.af[9], n3, n4, 0, true);
                    continue;
                }
                if (i2 == n5 / 32) {
                    n2.a(dx.af[9], 0, 0, 32, 32, 2, n3 + n5 - 32, n4, 0, true);
                    continue;
                }
                n2.a(dx.af[2], n3 + i2 * 32, n4, 0, true);
            }
        }
    }

    public void a(n n2) {
        if (er.J) {
            dx.a(n2, this.v, this.w + this.E, this.t, this.u - this.E, 2);
        } else {
            int n3 = this.u - this.E;
            int n4 = this.t / 32;
            int n5 = n3 / 32;
            for (int i2 = 0; i2 <= n4; ++i2) {
                for (int i3 = 0; i3 <= n5; ++i3) {
                    if (i2 == n4) {
                        if (i3 == n5) {
                            n2.a(dx.af[2], this.v + this.t - 32, this.w + this.u - 32, 0, true);
                            continue;
                        }
                        n2.a(dx.af[2], this.v + this.t - 32, this.w + this.E + i3 * 32, 0, true);
                        continue;
                    }
                    if (i3 == n5) {
                        n2.a(dx.af[2], this.v + i2 * 32, this.w + this.u - 32, 0, true);
                        continue;
                    }
                    n2.a(dx.af[2], this.v + i2 * 32, this.w + this.E + i3 * 32, 0, true);
                }
            }
        }
    }

    public boolean a(String string) {
        for (int i2 = 0; i2 < i.a(); ++i2) {
            do do_ = (do)i.a(i2);
            if (do_.g != 2 || do_.c.compareTo(string) != 0) continue;
            return false;
        }
        return true;
    }

    public static void c(int n2) {
        if (er.y != er.i && i != null && n2 >= 0 && n2 < i.a()) {
            g = n2;
        }
    }

    public static void b(String string) {
        for (int i2 = 0; i2 < i.a(); ++i2) {
            do do_ = (do)i.a(i2);
            if (do_.b.compareTo(string) != 0) continue;
            g = i2;
            break;
        }
    }

    public void j() {
        for (int i2 = 0; i2 < i.a(); ++i2) {
            do do_ = (do)i.a(i2);
            int n2 = do_.a.a();
            if (n2 <= 80) continue;
            for (int i3 = 0; i3 < n2 - 80; ++i3) {
                do_.a.b(i2);
            }
            do_.a();
        }
    }
}

