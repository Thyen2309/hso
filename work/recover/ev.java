/*
 * Decompiled with CFR 0.152.
 */
public class ev {
    public static final int a = 10;
    public static p b = new p();
    public static p c = new p();
    public static p[] d = new p[3];
    public static p e = new p();
    public static p f = new p();
    public static fe g;
    public static fv[] h;
    public static fv[] i;
    public static int[] j;
    public static int[] k;
    public static int l;
    private static int n;
    private static int o;
    private static int p;
    private static int q;
    private static int r;
    private static int s;
    private static int t;
    private static int u;
    private static int v;
    private static int w;
    public static int[] m;

    public static void a() {
        ev.d();
        ev.f();
    }

    public static void b() {
        if (ev.b.a == null || ev.c.a == null || d[0] == null || ev.d[0].a == null) {
            return;
        }
        ev.f();
    }

    private static void f() {
        int n2;
        o = p.a(ev.b.a);
        p = p.b(ev.b.a);
        n = er.ae / o;
        s = p.a(ev.c.a);
        t = p.b(ev.c.a);
        q = er.ae / s;
        r = (er.af - (l + p)) / t;
        v = p.a(ev.d[0].a);
        w = p.b(ev.d[0].a);
        u = er.ae / v;
        for (n2 = 0; n2 < h.length; ++n2) {
            ev.h[n2] = new fv();
            ev.h[n2].a = fa.d(0, er.ae);
            ev.h[n2].b = fa.g(6) * 10;
            ev.j[n2] = fa.d(1, 3);
            ev.k[n2] = fa.d(0, 2);
        }
        for (n2 = 0; n2 < i.length; ++n2) {
            ev.i[n2] = new fv();
            ev.i[n2].a = er.ag - 80 + n2 * 80;
            ev.i[n2].b = er.af - 50 - n2 % 2 * 25;
        }
        m = new int[u + 2];
        for (n2 = 0; n2 < m.length; ++n2) {
            ev.m[n2] = n2 * v - p.a(ev.d[0].a);
        }
    }

    public static void a(n n2) {
        if (b == null || c == null || f == null) {
            ev.d();
        } else {
            ev.d(n2);
            ev.c(n2);
            ev.e(n2);
            ev.f(n2);
        }
        n2.a(er.ag - er.u.Y * ge.C / 2, er.af - er.u.Z * ge.C);
        er.a(n2);
    }

    public static void b(n n2) {
    }

    public static void c(n n2) {
        n2.a(e, 10, l + p / 2, 0, false);
    }

    public static void d(n n2) {
        n2.a(-11835756);
        n2.c(0, 0, er.ae, l, false);
        for (int i2 = 0; i2 < n + 1; ++i2) {
            n2.a(b, i2 * o, l, 0, false);
        }
    }

    public static void e(n n2) {
        int n3 = l + p;
        for (int i2 = 0; i2 < q + 1; ++i2) {
            for (int i3 = 0; i3 < r + 1; ++i3) {
                n2.a(c, i2 * s, i3 * t + n3, 0, false);
            }
        }
    }

    public static void f(n n2) {
        for (int i2 = 0; i2 < 4; ++i2) {
            n2.a(d[j[i2]], (int)ev.h[i2].a, (int)ev.h[i2].b, 0, false);
        }
    }

    public static void g(n n2) {
        int n3 = er.af - w;
        for (int i2 = 0; i2 < m.length; ++i2) {
            n2.a(d[0], m[i2], n3, 0, false);
        }
    }

    public static void h(n n2) {
        for (int i2 = 4; i2 < h.length; ++i2) {
            n2.a(d[j[i2]], (int)ev.h[i2].a, (int)ev.h[i2].b, 0, false);
        }
    }

    public static void i(n n2) {
        for (int i2 = 0; i2 < i.length; ++i2) {
            n2.a(f, (int)ev.i[i2].a, (int)ev.i[i2].b, 3, false);
        }
    }

    public static void c() {
        int n2;
        for (n2 = 0; n2 < h.length; ++n2) {
            ev.k[n2] = 1;
            ev.h[n2].a += (float)k[n2];
            if (!(ev.h[n2].a > (float)er.ae)) continue;
            ev.h[n2].a = -p.a(ev.d[1].a);
            ev.h[n2].b = fa.g(6) * 10;
            ev.j[n2] = fa.d(1, 3);
            ev.k[n2] = fa.d(1, 2);
        }
        n2 = -1;
        int n3 = -1;
        for (int i2 = 0; i2 < m.length; ++i2) {
            int n4 = i2;
            m[n4] = m[n4] + 2;
            if (m[i2] <= er.ae) continue;
            int n5 = i2 + 1;
            if (n5 > m.length - 1) {
                n5 = 0;
            }
            if (n2 != -1) continue;
            n2 = i2;
            n3 = n5;
        }
        if (n2 != -1 && n3 != -1) {
            ev.m[n2] = m[n3] - v;
            n2 = -1;
            n3 = -1;
        }
    }

    public static void d() {
        b = p.c("/bg/sky.img");
        c = p.c("/bg/sea.img");
        for (int i2 = 0; i2 < d.length; ++i2) {
            ev.d[i2] = p.c("/bg/cloud" + i2 + ".img");
        }
        e = p.c("/bg/boat.img");
        f = p.c("/bg/floating.img");
        if (g == null) {
            g = new fe(p.c("/bg/seabg.png"), 24, 24);
        }
    }

    public static void e() {
        for (int i2 = 0; i2 < d.length; ++i2) {
            if (d[i2] != null) continue;
            ev.d[i2] = p.c("/bg/cloud" + i2 + ".img");
        }
    }

    public static void j(n n2) {
        for (int i2 = 0; i2 < 4; ++i2) {
            n2.a(d[j[i2]], (int)ev.h[i2].a, (int)ev.h[i2].b + er.af / 2, 0, false);
        }
    }

    public static void k(n n2) {
        for (int i2 = 0; i2 < er.ae / 24 + 1; ++i2) {
            for (int i3 = 0; i3 < er.af / 24 + 1; ++i3) {
                g.b(er.at % 14 < 7 ? 1 : 0, i2 * 24, i3 * 24, 0, n2);
            }
        }
    }

    static {
        h = new fv[7];
        i = new fv[3];
        j = new int[7];
        k = new int[7];
        l = 70;
        m = new int[3];
    }
}

