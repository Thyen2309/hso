/*
 * Decompiled with CFR 0.152.
 */
public class dg
extends df {
    private static dg M;
    boolean a;
    public static p b;
    public static int c;
    public static int d;
    public static int e;
    public static int f;
    public static int g;
    public static int h;
    public static int i;
    public static int j;
    public static int k;
    public static int l;
    public static int m;
    public static int n;
    public static int o;
    public static int p;
    public static int q;
    public static int r;
    public static int s;
    private static int N;
    private static int O;
    public static int t;
    public static int u;
    public static int v;
    public static int w;
    public static int x;
    public static int y;
    public static int z;
    public static int A;
    public static int B;
    public static int[] C;
    public static int[] D;
    public static String[] E;
    int F;
    int G;
    int H;
    int I;
    boolean J = false;
    int K;
    int L;

    public dg() {
        this.gU = new eo(fr.ac, 0, this);
    }

    protected void b() {
        int n2 = er.u.m;
        if (n2 > C.length) {
            n2 = C.length - 1;
        }
        int n3 = p.a(gh.e.a);
        this.H = (er.ae - n3) / 2;
        this.I = (er.af - 20 - p.b(gh.e.a)) / 2;
        if (this.H < 0) {
            this.H = 0;
        }
        if (this.I < 0) {
            this.I = 0;
        }
        if (this.a) {
            q = n3 + 20 - er.ae;
            r = p.b(gh.e.a) + 40 - er.af;
            this.F = n3 + 20;
            this.G = n3 + 40;
            if (this.G < er.af - 26) {
                this.G = er.af - 26;
            }
            if (this.F < er.ae) {
                this.F = er.ae;
            }
            e = this.H + cy.g.bg / 12;
            f = this.I + cy.g.bh / 12;
        } else {
            q = 340 - er.ae;
            r = 340 - er.af;
            e = C[n2] + N;
            f = D[n2] + O;
            this.F = 330 + N;
            this.G = 310 + O;
        }
        this.F -= 10;
        this.G -= 10;
        if (q < 0) {
            q = 0;
        }
        if (r < 0) {
            r = 0;
        }
        p = 0;
        o = 0;
        j = 0;
        i = 0;
        i = e - er.ag;
        j = f - er.ah;
    }

    public static dg f() {
        if (M == null) {
            M = new dg();
        }
        return M;
    }

    public void a() {
        super.a();
        this.gU = new eo(fr.ac, 0, this);
        if (b == null) {
            b = p.c("/wm.png");
            c = p.a(dg.b.a);
            d = p.a(dg.b.a);
        }
        if (er.ae > c) {
            N = er.ae / 2 - c / 2;
        }
        if (er.af > d) {
            O = er.af / 2 - d / 2;
        }
        this.b();
        dg.g();
        System.gc();
        E = fr.hK;
    }

    public void b(n n2) {
        int n3;
        int n4;
        n2.a(0);
        n2.c(0, 0, er.ae, er.af, false);
        n2.a(10, 10);
        n2.a(-o, -p);
        if (er.ae > c && er.af > d) {
            n2.a(b, er.ag, er.ah, A, false);
        } else if (er.ae > c) {
            n2.a(b, er.ag, 0, u, false);
        } else if (er.af > d) {
            n2.a(b, 0, er.ah, B, false);
        } else {
            n2.a(b, 0, 0, 0, false);
        }
        if (er.u.m < E.length && er.u.m >= 0) {
            n4 = 0;
            if (C[er.u.m] != 1 || D[er.u.m] != 1) {
                n4 = C[er.u.m] < 100 ? 0 : (C[er.u.m] > 200 ? 1 : 2);
                n2.a(ez.hg, 0, er.at % 3 * 10, 10, 10, 0, C[er.u.m] + N, D[er.u.m] + O, 3, false);
            }
            n3 = 0;
            if (C[er.u.m] != 1 || D[er.u.m] != 1) {
                n3 = D[er.u.m] - 20;
                m.p.a(n2, E[er.u.m], C[er.u.m] + N + 1, D[er.u.m] + O - 20 + 1, n4, false);
                m.q.a(n2, E[er.u.m], C[er.u.m] + N, D[er.u.m] + O - 20, n4, false);
            }
            if (g >= 0 && (s < 0 && er.u.m != g || s >= 0 && g != s)) {
                n4 = C[g] < 100 ? 0 : (C[g] > 200 ? 1 : 2);
                int n5 = C[g];
                int n6 = D[g] - 20;
                if (n6 > n3 && n6 - n3 < 30) {
                    n6 += 40;
                }
                if (n6 < n3 && n3 - n6 < 20) {
                    n6 -= 5;
                }
                m.p.a(n2, E[g], n5 + N + 1, n6 + O + 1, n4, false);
                m.q.a(n2, E[g], n5 + N, n6 + O, n4, false);
            }
        }
        if (!er.I) {
            n2.a(dx.af[5], 0, 0, 10, 10, 0, e - 2, f, 0, false);
        } else if (g >= 0) {
            n4 = C[g] - 9;
            n3 = D[g];
            n2.a(dx.af[5], 0, 0, 10, 10, 0, n4 + N, n3 + O, 0, false);
        }
        n2.a(-n2.a(), -n2.b());
        super.b(n2);
    }

    public void a_() {
        super.a_();
        if (++h > 10000) {
            h = 0;
        }
        if (o != i || p != j) {
            k = i - o << 1;
            l = j - p << 1;
            m &= 0xF;
            p += (n += l) >> 4;
            n &= 0xF;
            if ((o += (m += k) >> 4) < 0) {
                o = 0;
            }
            if (o > q) {
                o = q;
            }
            if (p < 0) {
                p = 0;
            }
            if (p > r) {
                p = r;
            }
        }
        boolean bl2 = false;
        if (er.ax[2]) {
            if ((f -= 4) < O - 10) {
                f = O - 10;
            }
            bl2 = true;
        }
        if (er.ax[8]) {
            if ((f += 4) > this.G) {
                f = this.G;
            }
            bl2 = true;
        }
        if (er.ax[4]) {
            if ((e -= 4) < N - 10) {
                e = N - 10;
            }
            bl2 = true;
        }
        if (er.ax[6]) {
            if ((e += 4) > this.F) {
                e = this.F;
            }
            bl2 = true;
        }
        if (bl2) {
            i = e - er.ag;
            j = f - er.ah;
            dg.g();
        }
        if (er.ac && er.aq < er.af - t) {
            er.ac = false;
            this.J = true;
            this.K = er.ap;
            this.L = er.aq;
        } else if (er.Y && this.J) {
            j -= er.aq - this.L;
            if ((i -= er.ap - this.K) < 0) {
                i = 0;
            }
            if (j < 0) {
                j = 0;
            }
            if (i > q) {
                i = q;
            }
            if (j > r) {
                j = r;
            }
            o = i;
            p = j;
            this.K = er.ap;
            this.L = er.aq;
        }
        if (er.Z) {
            int n2 = er.ar - er.ap;
            int n3 = er.as - er.aq;
            if (n2 < 10 && n3 < 10) {
                e = o + er.ar - 8;
                f = p + er.as - 8;
                dg.g();
            }
            this.J = false;
            er.Z = false;
        }
        if (er.I && er.ae >= 320) {
            this.gU.r = er.ae / 2 - 35;
        }
    }

    private static void g() {
        g = -1;
        int n2 = 10;
        if (!er.I) {
            n2 = 13;
        }
        for (int i2 = 0; i2 < C.length; ++i2) {
            if (fa.f(e - (C[i2] + N)) >= n2 || fa.f(f - (D[i2] + O)) >= n2) continue;
            g = i2;
            break;
        }
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                b = null;
                cy.b().a();
                break;
            }
            case 1: {
                this.a = !this.a;
                this.b();
                break;
            }
        }
    }

    static {
        b = null;
        N = 0;
        O = 0;
        t = 22;
        u = 17;
        v = 20;
        w = 24;
        x = 33;
        y = 36;
        z = 40;
        A = 3;
        B = 6;
        C = new int[]{108, 111, 131, 93, 76, 58, 39, 102, 83, 66, 49, 121, 135, 154, 160, 100, 94, 80, 128, 73, 100, 88, 53, 83, 73, 127, 109, 89, 72, 171, 172, 185, 202, 134, 117, 157, 135, 99, 102, 122, 139, 156, 47, 44, 28, 23, 0, 47, 87, 0, 133, 159, 23, 207, 207, 239, 226, 207, 207, 168, 182, 217, 23, 71, 24, 88, 25, 66, 99, 40, 47, 28, 64, 47, 47, 67, 83, 98, 111, 128, 0, 0, 117, 219, 191, 219, 241, 218, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1};
        D = new int[]{247, 233, 220, 235, 236, 238, 237, 216, 212, 216, 205, 210, 204, 203, 182, 196, 180, 172, 183, 117, 144, 130, 134, 146, 134, 162, 160, 160, 160, 141, 125, 114, 116, 145, 144, 147, 128, 118, 98, 96, 88, 75, 149, 165, 165, 181, 0, 118, 224, 0, 235, 59, 200, 201, 187, 162, 167, 129, 143, 171, 171, 166, 217, 57, 62, 60, 83, 92, 72, 92, 69, 43, 42, 35, 18, 14, 8, 14, 28, 27, 0, 0, 132, 116, 96, 71, 94, 94, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1};
    }
}

