/*
 * Decompiled with CFR 0.152.
 */
public class dt
extends dv {
    public j a;
    eo b;
    j[] c;
    boolean d = false;
    boolean e;
    boolean f = false;
    long g;
    String h;
    String i;
    String j;
    short k = 0;
    short l = (short)-1;
    static int m = 0;
    static int n = 0;
    static int o;
    m p = m.x;
    du q;
    String r;
    int s = 0;

    public dt() {
        this.b = new eo(fr.ac, -1);
        n = 15;
        if (er.I) {
            m = eo.x + 5;
        }
    }

    public void a() {
        if (er.x != null) {
            er.x = null;
        } else {
            er.y = null;
        }
    }

    public void b(int n2, int n3) {
        switch (n2) {
            case -1: {
                this.a();
                break;
            }
            case 0: {
                String[] stringArray = new String[this.c.length];
                for (int i2 = 0; i2 < stringArray.length; ++i2) {
                    stringArray[i2] = "";
                    if (this.c[i2].l().length() <= 0) continue;
                    stringArray[i2] = this.c[i2].l();
                }
                gr.a().a(this.k, stringArray);
                er.a(fr.aQ, new eo(fr.ac, -1));
                break;
            }
            case 1: {
                t t2 = new t();
                boolean bl2 = this.l == cy.a;
                for (int i3 = 0; i3 < this.c.length; ++i3) {
                    String string = "";
                    if (this.c[i3].l().length() > 0) {
                        string = this.c[i3].l();
                    }
                    t2.a(string);
                }
                if (bl2) {
                    t2.a(s.g());
                    t2.a(s.f());
                }
                gr.a().a(this.l, this.k, t2);
                this.a();
            }
        }
        super.b(n2, n3);
    }

    public void a(String string, eo eo2, boolean bl2, String string2) {
        this.d = false;
        this.f = false;
        this.gS = null;
        this.gT = null;
        this.gU = null;
        if (eo2 == null) {
            er.x = null;
        }
        this.t = er.ae - 30;
        if (this.t > 200) {
            this.t = 200;
        }
        this.A = this.p.b(string, this.t - 20);
        this.h = string2;
        this.u = 15 * this.A.length + 10 + j.b() + er.ai;
        this.u += m + n;
        this.v = er.ag - this.t / 2;
        this.w = er.af - er.ai * 2 - this.u + 15;
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        this.a = new j(this.v + 10, this.w + this.u - m - (j.b() + 8), this.t - 20);
        this.a.e(100);
        if (bl2) {
            this.a.f(1);
        }
        this.a.b("");
        if (er.I) {
            eo2.a(this.v + this.t / 2, this.w + this.u - eo.x / 2 - 5, null, eo2.a);
            this.b.a(this.v + this.t - 13, this.w + 10, dh.N, "");
            this.gT = this.b;
            this.gS = eo2;
            this.a.V = string;
        } else {
            this.gU = eo2;
            this.gS = this.b;
            this.a.a(true);
            this.gT = this.a.T;
        }
    }

    public void a(String[] stringArray, eo eo2, short s2, short s3, String string, String[] stringArray2, byte by2) {
        int n2;
        this.d = true;
        this.f = false;
        this.gS = null;
        this.gT = null;
        this.gU = null;
        this.c = null;
        o = 50;
        this.k = s2;
        this.l = s3;
        if (eo2 == null) {
            er.y = null;
        }
        this.t = er.ae - 30;
        if (this.t > 140) {
            this.t = 140;
        }
        this.c = new j[stringArray.length];
        this.A = stringArray;
        this.h = string;
        if (this.c.length > 3) {
            this.e = true;
        }
        if (this.e) {
            this.t = er.ae / 4 * 3;
            this.u = er.af / 5 * 4;
            this.t = er.ae - 30;
            if (this.t > 140) {
                this.t = 140;
            }
            if (this.u < 210) {
                this.u = 210;
            } else if (this.u > 280) {
                this.u = 280;
            }
            if (this.u < 210) {
                this.u = 210;
            } else if (this.u > 280) {
                this.u = 280;
            }
            this.v = er.ag - this.t / 2;
            this.w = er.ah - this.u / 2;
            if (this.w < 20) {
                this.w = 20;
            }
            if (er.K) {
                this.w = 0;
            }
        } else {
            this.u = (j.b() + 18) * this.A.length + 6 + er.ai;
            this.u += m + n;
            this.v = er.ag - this.t / 2;
            this.w = er.af - er.ai * 2 - this.u + 15;
        }
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        for (n2 = 0; n2 < this.c.length; ++n2) {
            this.c[n2] = new j(this.v + 10, this.w + 8 + (j.b() + 18) * n2 + n + er.ai, this.t - 20);
            this.c[n2].b("");
        }
        if (er.I) {
            eo2.a(this.v + this.t / 2, this.w + this.u - eo.x / 2 - 5, null, eo2.a);
            this.b.a(this.v + this.t - 13, this.w + 10, dh.N, "");
            if (er.b != er.l) {
                this.gT = this.b;
            }
            this.gS = eo2;
        } else {
            this.gU = eo2;
            this.gS = this.b;
        }
        if (!er.I) {
            this.c[0].a(true);
            this.gT = this.c[0].T;
        }
        if (this.e) {
            df.aX.a(0, this.c.length * o - this.u + er.ai + 30, 0, 0);
            this.q = new du(this.v, this.w, this.t, this.u, o, 0, df.aX.g);
        }
        if (by2 == 0) {
            for (n2 = 0; n2 < this.c.length; ++n2) {
                this.c[n2].a(stringArray[n2]);
            }
        }
        for (n2 = 0; n2 < this.c.length; ++n2) {
            this.c[n2].b(stringArray2[n2]);
        }
    }

    public void a(String[] stringArray, eo eo2, short s2, short s3, String string) {
        this.d = true;
        this.f = false;
        this.gS = null;
        this.gT = null;
        this.gU = null;
        this.c = null;
        o = 50;
        this.k = s2;
        this.l = s3;
        if (eo2 == null) {
            er.y = null;
        }
        this.t = er.ae - 30;
        if (this.t > 140) {
            this.t = 140;
        }
        this.c = new j[stringArray.length];
        this.A = stringArray;
        this.h = string;
        if (this.c.length > 3) {
            this.e = true;
        }
        if (this.e) {
            this.t = er.ae / 4 * 3;
            this.u = er.af / 5 * 4;
            this.t = er.ae - 30;
            if (this.t > 140) {
                this.t = 140;
            }
            if (this.u < 210) {
                this.u = 210;
            } else if (this.u > 280) {
                this.u = 280;
            }
            if (this.u < 210) {
                this.u = 210;
            } else if (this.u > 280) {
                this.u = 280;
            }
            this.v = er.ag - this.t / 2;
            this.w = er.ah - this.u / 2;
            if (this.w < 20) {
                this.w = 20;
            }
            if (er.K) {
                this.w = 0;
            }
        } else {
            this.u = (j.b() + 18) * this.A.length + 6 + er.ai;
            this.u += m + n;
            this.v = er.ag - this.t / 2;
            this.w = er.af - er.ai * 2 - this.u + 15;
        }
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        for (int i2 = 0; i2 < this.c.length; ++i2) {
            this.c[i2] = new j(this.v + 10, this.w + 8 + (j.b() + 18) * i2 + n + er.ai, this.t - 20);
            this.c[i2].b("");
        }
        if (er.I) {
            eo2.a(this.v + this.t / 2, this.w + this.u - eo.x / 2 - 5, null, eo2.a);
            this.b.a(this.v + this.t - 13, this.w + 10, dh.N, "");
            this.gT = this.b;
            this.gS = eo2;
        } else {
            this.gU = eo2;
            this.gS = this.b;
        }
        if (!er.I) {
            this.c[0].a(true);
            this.gT = this.c[0].T;
        }
        if (this.e) {
            df.aX.a(0, this.c.length * o - this.u + er.ai + 30, 0, 0);
            this.q = new du(this.v, this.w, this.t, this.u, o, 0, df.aX.g);
        }
    }

    public void a(String string, eo eo2, boolean bl2, int n2, long l2, String string2) {
        this.d = false;
        this.f = true;
        this.gS = null;
        this.gT = null;
        this.gU = null;
        if (eo2 == null) {
            er.x = null;
        }
        this.g = l2;
        this.i = string;
        this.h = "";
        this.j = string2;
        this.t = er.ae / 3 * 2;
        if (this.t > 160) {
            this.t = 160;
        }
        String string3 = "";
        this.A = this.p.b(string + " " + string3, this.t - 20);
        this.u = 15 * this.A.length + 10 + j.b() + er.ai;
        this.u += m + n;
        this.v = er.ag - this.t / 2;
        this.w = er.af - er.ai * 2 - this.u + 15;
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        int n3 = this.t - 100;
        if (n3 < 40) {
            n3 = 40;
        }
        this.a = new j(this.v + this.t / 2 - n3 / 2, this.w + this.u - m - (j.b() + 8), n3);
        if (bl2) {
            this.a.f(1);
        }
        if (n2 >= 0) {
            this.a.b("" + n2);
        }
        this.r = this.a.l();
        if (er.I) {
            eo2.a(this.v + this.t / 2, this.w + this.u - eo.x / 2 - 5, null, eo2.a);
            this.b.a(this.v + this.t - 12, this.w + 10, dh.N, "");
            this.gT = this.b;
            this.gS = eo2;
        } else {
            this.gU = eo2;
            this.gS = this.b;
            this.a.a(true);
            this.gT = this.a.T;
        }
    }

    public void a(String string, eo eo2, boolean bl2, int n2, long l2, String string2, String string3) {
        this.d = false;
        this.f = true;
        this.gS = null;
        this.gT = null;
        this.gU = null;
        if (eo2 == null) {
            er.x = null;
        }
        this.g = l2;
        this.i = string;
        this.h = string2;
        this.j = string3;
        this.t = er.ae / 3 * 2;
        if (this.t > 160) {
            this.t = 160;
        }
        String string4 = "\n" + fr.bt + " " + l2 + " " + string3;
        this.A = this.p.b(string + " " + string4, this.t - 20);
        this.u = 15 * this.A.length + 10 + j.b() + er.ai;
        this.u += m + n;
        this.v = er.ag - this.t / 2;
        this.w = er.af - er.ai * 2 - this.u + 15;
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        int n3 = this.t - 100;
        if (n3 < 40) {
            n3 = 40;
        }
        this.a = new j(this.v + this.t / 2 - n3 / 2, this.w + this.u - m - (j.b() + 8), n3);
        if (bl2) {
            this.a.f(1);
        }
        if (n2 >= 0) {
            this.a.b("" + n2);
        }
        this.r = this.a.l();
        if (er.I) {
            eo2.a(this.v + this.t / 2, this.w + this.u - eo.x / 2 - 5, null, eo2.a);
            this.b.a(this.v + this.t - 12, this.w + 10, dh.N, "");
            this.gT = this.b;
            this.gS = eo2;
        } else {
            this.gU = eo2;
            this.gS = this.b;
            this.a.a(true);
            this.gT = this.a.T;
        }
    }

    public void b(n n2) {
        er.a(n2);
        this.a(n2, this.v, this.w, this.t, this.u, this.h);
        if (this.e) {
            n2.a(this.v + 10, this.w + er.ai, this.t, this.u - o - 10);
            n2.e();
            n2.b(this.v + 10, this.w + er.ai, this.t, this.u - o - 10);
            n2.a(0, -df.aX.c);
        }
        int n3 = this.w + n + er.ai;
        if (this.d) {
            for (int i2 = 0; i2 < this.c.length; ++i2) {
                this.p.a(n2, this.A[i2], er.ae / 2, n3 - 5 + i2 * (j.b() + 18), 2, true);
                if (this.e) {
                    this.c[i2].a(n2);
                    continue;
                }
                this.c[i2].b(n2);
            }
        } else {
            for (int i3 = 0; i3 < this.A.length; ++i3) {
                this.p.a(n2, this.A[i3], er.ae / 2, n3 + i3 * 15 - 5, 2, true);
            }
            this.a.b(n2);
        }
        if (this.e) {
            n.a(n2);
            n2.d();
        }
        n2.c();
        er.a(n2);
        super.k(n2);
    }

    public void b_(int n2) {
        if (this.d) {
            for (int i2 = 0; i2 < this.c.length; ++i2) {
                if (!this.c[i2].f()) continue;
                this.c[i2].d(n2);
                return;
            }
        } else {
            this.a.d(n2);
        }
        super.b_(n2);
    }

    public void h() {
        this.a_();
        this.b_();
        if (this.d) {
            for (int i2 = 0; i2 < this.c.length; ++i2) {
                this.c[i2].h();
            }
        } else if (this.a != null) {
            this.a.h();
            if (!er.I && this.gT != this.a.T) {
                this.gT = this.a.T;
            }
            if (this.f && this.a.l().compareTo(this.r) != 0) {
                this.r = this.a.l();
                int n2 = 0;
                try {
                    n2 = Integer.parseInt(this.r);
                }
                catch (Exception exception) {
                    n2 = 0;
                }
                String string = "\n" + fr.bt + " " + this.g * (long)n2 + " " + this.j;
                this.A = this.p.b(this.i + " " + string, this.t - 20);
                this.u = 15 * this.A.length + 10 + j.b() + m + n + er.ai;
                int n3 = this.t - 100;
                if (n3 < 40) {
                    n3 = 40;
                }
                this.v = er.ag - this.t / 2;
                this.w = er.af - er.ai * 2 - this.u + 15;
                this.x = (this.t - 6) / 32;
                this.y = (this.u - 6) / 32;
                this.a.d = this.v + this.t / 2 - n3 / 2;
                this.a.e = this.w + this.u - (j.b() + 8) - m;
            }
        }
        super.h();
    }

    public void a_() {
        if (this.d) {
            int n2 = this.s;
            if (er.ax[8]) {
                for (int i2 = 0; i2 < this.c.length; ++i2) {
                    if (!this.c[i2].f()) continue;
                    this.c[i2].a(false);
                    if (i2 < this.c.length - 1) {
                        this.c[i2 + 1].a(true);
                        this.s = i2 + 1;
                        if (er.I) break;
                        this.gT = this.c[i2 + 1].T;
                        break;
                    }
                    this.c[0].a(true);
                    this.s = 0;
                    if (er.I) break;
                    this.gT = this.c[0].T;
                    break;
                }
                er.g(8);
            } else if (er.ax[2]) {
                for (int i3 = 0; i3 < this.c.length; ++i3) {
                    if (!this.c[i3].f()) continue;
                    this.c[i3].a(false);
                    if (i3 > 0) {
                        this.c[i3 - 1].a(true);
                        this.s = i3 - 1;
                        break;
                    }
                    this.c[this.c.length - 1].a(true);
                    this.s = this.c.length - 1;
                    break;
                }
                er.g(2);
            }
            this.s = this.a(this.s, this.c.length - 1, false);
            if (n2 != this.s) {
                df.aX.c(0, this.s * 40 - this.u / 2 + 40 + er.ai);
            }
        }
        super.a_();
    }

    public void b_() {
        super.b_();
        if (this.d) {
            if (this.e) {
                if (er.b(this.v, this.w + er.ai, this.t, this.u - er.ai)) {
                    int n2;
                    for (n2 = 0; n2 < this.c.length; ++n2) {
                        if (!this.c[n2].i) continue;
                        return;
                    }
                    n2 = (df.aX.c + er.aq - this.w - er.ai) / o;
                    if (n2 >= 0 && n2 < this.c.length) {
                        if (er.I) {
                            this.c[n2].a(true);
                            this.c[n2].i();
                        } else {
                            this.c[n2].g();
                        }
                    }
                    er.aa = false;
                }
            } else {
                for (int i2 = 0; i2 < this.c.length; ++i2) {
                    this.c[i2].g();
                }
            }
        } else if (this.a != null) {
            this.a.g();
        }
        if (this.e) {
            if (er.I && this.q != null) {
                this.q.d();
            } else {
                df.aX.a();
            }
        }
        if (er.I && this.q != null) {
            this.q.b();
            df.aX.c = this.q.i;
        }
    }

    public String[] b() {
        String[] stringArray = new String[this.c.length];
        for (int i2 = 0; i2 < this.c.length; ++i2) {
            stringArray[i2] = this.c[i2].l();
        }
        return stringArray;
    }
}

