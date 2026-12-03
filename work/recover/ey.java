/*
 * Decompiled with CFR 0.152.
 */
public class ey {
    byte a;
    byte[] b;
    int c;
    int d;
    int e;
    int f;
    int g;
    int h;
    int i;
    int j;
    int k;
    int l;
    int m;
    int n;
    int o;
    int p;
    int q;
    fo[] r;
    p[] s;
    p[] t;
    public int u;
    public int v;

    public void a() {
        if (this.c > 0) {
            this.l = er.ae / this.c + 1;
        }
        if (this.d > 0) {
            this.p = er.ae / this.d + 1;
        }
    }

    public void a(byte by2, short s2) {
        int n2;
        this.a = by2;
        this.m = s2;
        if (er.J) {
            this.u = -9784873;
            this.v = -9784873;
            return;
        }
        switch (this.a) {
            case 1: {
                this.c = 256;
                this.f = er.u.o * ge.C / this.c + 1;
                this.u = -8725531;
                this.v = -8725531;
                this.i = 92;
                this.j = 85;
                this.k = 110;
                this.n = this.m - (this.i + this.j + this.k);
                this.l = er.ae / this.c + 1;
                this.s = new p[3];
                this.s[0] = p.c("/bg/bg1_0.img");
                this.s[1] = p.c("/bg/bg1_1.img");
                this.s[2] = p.c("/bg/bg1_2.img");
                this.o = (this.n + 30) / 2;
                break;
            }
            case 2: {
                this.c = 120;
                this.f = er.u.o * ge.C / this.c + 1;
                this.u = -10836481;
                this.v = -11759720;
                this.i = 72;
                this.j = 28;
                this.k = 77;
                this.n = this.m - (this.i + this.j + this.k);
                this.l = er.ae / this.c + 1;
                this.s = new p[5];
                this.s[0] = p.c("/bg/bg2_0.img");
                this.s[1] = p.c("/bg/bg2_1.img");
                this.s[2] = p.c("/bg/bg2_20.img");
                this.s[3] = p.c("/bg/bg2_21.img");
                this.s[4] = p.c("/bg/bg2_22.img");
                this.b = new byte[this.f];
                for (n2 = 0; n2 < this.f; ++n2) {
                    this.b[n2] = (byte)fa.g(3);
                }
                this.o = 25;
                break;
            }
            case 3: {
                this.c = 253;
                this.d = 96;
                this.f = er.u.o * ge.C / this.c + 1;
                this.g = er.u.o * ge.C / this.d + 1;
                this.u = -9784873;
                this.v = -9784873;
                this.i = 108;
                this.j = 72;
                this.q = (this.m - 120) / this.j;
                if (this.q > 5) {
                    this.q = 5;
                }
                this.n = this.m - (this.i + this.j * this.q);
                this.l = er.ae / this.c + 1;
                this.p = er.ae / this.d + 1;
                this.s = new p[2];
                this.s[0] = p.c("/bg/bg3_0.img");
                this.s[1] = p.c("/bg/bg3_1.img");
                this.o = (this.n + 30) / 2;
            }
        }
        this.r = new fo[er.u.o * ge.C / 250 + 1];
        for (n2 = 0; n2 < this.r.length; ++n2) {
            this.r[n2] = new fo();
            this.r[n2].c = 125 + fa.h(125) + n2 * 250;
            this.r[n2].d = this.o + fa.h(this.o);
            this.r[n2].k = -fa.d(1, 3);
            this.r[n2].r = fa.d(0, 2);
        }
        this.t = new p[2];
        this.t[0] = p.c("/bg/may0.img");
        this.t[1] = p.c("/bg/may1.img");
    }

    public void a(n n2) {
        int n3;
        if (er.J) {
            if (df.aW.c <= this.m) {
                n2.a(this.u);
                n2.c(df.aW.b, df.aW.c, er.ae, er.af, false);
            }
            return;
        }
        int n4 = 0;
        int n5 = 0;
        int n6 = 0;
        int n7 = 0;
        switch (this.a) {
            case 1: {
                n4 = df.aW.b / this.c;
                n6 = n4 + this.l + 1;
                if (n6 > this.f) {
                    n6 = this.f;
                }
                if (df.aW.c <= this.n) {
                    n2.a(this.u);
                    n2.c(df.aW.b, df.aW.c, er.ae, this.n, false);
                }
                for (n3 = n4; n3 < n6; ++n3) {
                    if (df.aW.c <= this.i + this.n) {
                        n2.a(this.s[0], n3 * this.c, this.n, 0, false);
                    }
                    if (df.aW.c <= this.j + this.i + this.n) {
                        n2.a(this.s[1], n3 * this.c, this.i + this.n, 0, false);
                    }
                    if (df.aW.c > this.j + this.i + this.k + this.n) continue;
                    n2.a(this.s[2], n3 * this.c, this.i + this.j + this.n, 0, false);
                }
                break;
            }
            case 2: {
                n4 = df.aW.b / this.c;
                if (n4 < 0) {
                    n4 = 0;
                }
                if ((n6 = n4 + this.l + 1) > this.f) {
                    n6 = this.f;
                }
                if (df.aW.c <= this.n) {
                    n2.a(this.u);
                    n2.c(df.aW.b, df.aW.c, er.ae, this.n, false);
                }
                for (n3 = n4; n3 < n6; ++n3) {
                    if (df.aW.c <= this.i + this.n) {
                        n2.a(this.s[0], n3 * this.c, this.n, 0, false);
                    }
                    if (df.aW.c <= this.j + this.i + this.n) {
                        n2.a(this.s[1], n3 * this.c, this.i + this.n, 0, false);
                    }
                    if (df.aW.c > this.j + this.i + this.k + this.n) continue;
                    n2.a(this.s[2 + this.b[n3]], n3 * this.c, this.i + this.j + this.n, 0, false);
                }
                break;
            }
            case 3: {
                if (df.aW.c <= this.n) {
                    n2.a(this.u);
                    n2.c(df.aW.b, df.aW.c, er.ae, this.n, false);
                }
                if ((n5 = df.aW.b / this.d) < 0) {
                    n5 = 0;
                }
                if ((n7 = n5 + this.p + 1) > this.g) {
                    n7 = this.g;
                }
                for (n3 = n5; n3 < n7; ++n3) {
                    for (int i2 = 0; i2 < this.q; ++i2) {
                        n2.a(this.s[1], n3 * this.d, this.n + this.i + i2 * this.j, 0, false);
                    }
                }
                n4 = df.aW.b / this.c;
                if (n4 < 0) {
                    n4 = 0;
                }
                if ((n6 = n4 + this.l + 1) > this.f) {
                    n6 = this.f;
                }
                for (n3 = n4; n3 < n6; ++n3) {
                    if (df.aW.c > this.i + this.n) continue;
                    n2.a(this.s[0], n3 * this.c, this.n, 0, false);
                }
                break;
            }
        }
        for (n3 = 0; n3 < this.r.length; ++n3) {
            if (df.aW.c - 10 > this.r[n3].d) continue;
            n2.a(this.t[this.r[n3].r], this.r[n3].c, this.r[n3].d, 6, false);
        }
    }

    public void b() {
        if (er.J) {
            return;
        }
        for (int i2 = 0; i2 < this.r.length; ++i2) {
            this.r[i2].c += this.r[i2].k;
            if (this.r[i2].c >= -80) continue;
            this.r[i2].c = er.u.o * ge.C + fa.h(125);
            this.r[i2].d = this.o + fa.h(this.o);
            this.r[i2].k = -fa.d(1, 3);
            this.r[i2].r = fa.d(0, 2);
        }
    }
}

