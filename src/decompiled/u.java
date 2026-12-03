/*
 * Decompiled with CFR 0.152.
 */
public class u
extends ae {
    public static final byte a = 0;
    public static final byte b = 1;
    public static final byte c = 2;
    public static final byte d = 3;
    public static final byte e = 4;
    public static final byte f = 5;
    public byte g = 0;
    public int h = 0;
    public int i;
    public int j;
    public int k;
    public t l = new t("AnimateEffect list");
    public boolean m;
    private static int t = 5;
    private static int u;
    private static int v;
    public p n;
    public p[] o;
    int p;
    int q;
    int r;
    int s;

    public void a() {
    }

    public void b() {
        this.m = true;
    }

    public u(byte by2, boolean bl2, int n2, int n3) {
        this.i = n3;
        this.j = (int)(er.au / 1000L);
        this.g = by2;
        int n4 = 1;
        switch (by2) {
            case 0: {
                break;
            }
            case 1: {
                n4 = 3;
                this.n = p.c("/efleaf.img");
                break;
            }
            case 2: {
                n4 = 2;
                this.n = p.c("/efsnow.img");
                break;
            }
            case 3: {
                this.n = p.c("/efhoa.img");
                break;
            }
            case 4: {
                n4 = 12;
                break;
            }
            case 5: {
                this.m = true;
                return;
            }
        }
        this.h = n2 > 0 ? n2 : (n2 == -1 ? er.ae * er.af / (8 * n4 * 200) : (n2 == -2 ? er.ae * er.af / (6 * n4 * 200) : (n2 == -3 ? er.ae * er.af / (3 * n4 * 200) : (n2 == -4 ? er.ae * er.af / (2 * n4 * 200) : 10))));
        if (by2 != 4) {
            for (int i2 = 0; i2 < this.h; ++i2) {
                fo fo2 = null;
                if (bl2) {
                    fo2 = new fo((df.aW.b - er.ag + fa.g(er.ae * 2)) * 10, (df.aW.c - er.af * 2 + fa.g(er.af * 2)) * 10);
                } else {
                    fo2 = new fo();
                    this.a(fo2);
                }
                fo2.h = by2 == 2 || this.g == 3 ? fa.g(3) : fa.g(4);
                if (by2 == 5) {
                    fo2.k = fa.d(2, 8);
                    fo2.l = fa.d(2, 12);
                }
                fo2.j = 16 + fa.g(3) * 4;
                fo2.f = fa.d(-1, 1);
                fo2.i = fa.g(fo2.j);
                fo2.r = fa.g(2);
                fo2.o = by2 == 2 ? (int)((byte)fa.g(6)) : (by2 == 1 ? (int)((byte)fa.g(4)) : (int)((byte)fa.g(20)));
                this.l.a(fo2);
            }
        }
    }

    public void a(n n2) {
        er.a(n2);
        n2.a(-df.aW.b, -df.aW.c);
        switch (this.g) {
            case 0: {
                this.f(n2);
                break;
            }
            case 1: {
                this.e(n2);
                break;
            }
            case 3: {
                this.d(n2);
                break;
            }
            case 2: {
                this.c(n2);
                break;
            }
            case 5: {
                this.b(n2);
            }
        }
    }

    private void b(n n2) {
        if (this.o != null) {
            for (int i2 = 0; i2 < this.l.a(); ++i2) {
                fo fo2 = (fo)this.l.a(i2);
                if (fo2.c / 10 <= df.aW.b - this.p / 2 || fo2.c / 10 >= df.aW.b + er.ae + this.p / 2 || fo2.d / 10 <= df.aW.c - this.q / 2) continue;
                n2.a(this.o[fo2.r], fo2.c / 10, fo2.d / 10, 3, false);
            }
        }
    }

    private void c(n n2) {
        if (this.n != null) {
            for (int i2 = 0; i2 < this.h; ++i2) {
                fo fo2 = (fo)this.l.a(i2);
                if (fo2.c / 10 <= df.aW.b || fo2.c / 10 >= df.aW.b + er.ae || fo2.d / 10 <= df.aW.c) continue;
                n2.a(this.n, 0, 7 * fo2.o, 7, 7, 0, fo2.c / 10, fo2.d / 10, 3, false);
            }
        }
    }

    private void d(n n2) {
        int n3 = 0;
        if (this.n != null) {
            for (int i2 = 0; i2 < this.h; ++i2) {
                fo fo2 = (fo)this.l.a(i2);
                if (fo2.c / 10 <= df.aW.b || fo2.c / 10 >= df.aW.b + er.ae || fo2.d / 10 <= df.aW.c) continue;
                n3 = 2 - fo2.h + 1;
                if (n3 < 2) {
                    n3 = fo2.o / 10;
                }
                n2.a(this.n, 0, n3 * 10, 10, 10, 0, fo2.c / 10, fo2.d / 10, 3, false);
                ++fo2.o;
                if (fo2.o < 20) continue;
                fo2.o = 0;
            }
        }
    }

    private void e(n n2) {
        if (this.n != null) {
            for (int i2 = 0; i2 < this.h; ++i2) {
                fo fo2 = (fo)this.l.a(i2);
                if (fo2.c / 10 <= df.aW.b || fo2.c / 10 >= df.aW.b + er.ae || fo2.d / 10 <= df.aW.c) continue;
                if (fa.g(6) == 0) {
                    fo2.o = (byte)fa.g(4);
                }
                n2.a(this.n, 0, fo2.o * 10, 16, 10, 0, fo2.c / 10, fo2.d / 10, 3, false);
            }
        }
    }

    private void f(n n2) {
        n2.a(-2236963);
        for (int i2 = 0; i2 < this.h; ++i2) {
            fo fo2 = (fo)this.l.a(i2);
            if (fo2.c / 10 <= df.aW.b || fo2.c / 10 >= df.aW.b + er.ae || fo2.d / 10 <= df.aW.c) continue;
            n2.c(fo2.c / 10, fo2.d / 10, 1, fo2.h + 2, false);
        }
    }

    public static void c() {
        int n2 = 1;
        if (er.at % 6 == 3) {
            n2 = fa.g(15);
        }
        if (n2 == 0 && t == 5) {
            t = 5 + fa.g(20);
            u = 50 + fa.g(100);
        }
        if (u > 0) {
            --u;
        }
        if (u == 0 && t > 5 && er.at % 4 == 2) {
            --t;
        }
    }

    public void d() {
        if (this.i > 0 && er.au / 1000L - (long)this.j > (long)this.i) {
            this.m = true;
        }
        switch (this.g) {
            case 0: {
                this.j();
                break;
            }
            case 1: {
                this.i();
                break;
            }
            case 3: {
                this.h();
                break;
            }
            case 2: {
                this.g();
                break;
            }
            case 4: {
                this.f();
                break;
            }
            case 5: {
                this.e();
            }
        }
    }

    private void e() {
        for (int i2 = 0; i2 < this.l.a(); ++i2) {
            fo fo2 = (fo)this.l.a(i2);
            fo2.d += fo2.l;
            fo2.c += fo2.k * v;
            if (fo2.d / 10 >= df.aW.c - er.ag && fo2.d / 10 <= df.aW.c + (er.af + er.ah) && fo2.c / 10 >= df.aW.b - er.ag && fo2.c / 10 <= df.aW.b + er.ae + er.ag) continue;
            this.l.d(fo2);
            --i2;
        }
        if (this.i > 0 && er.au / 1000L - (long)this.j > (long)this.i) {
            return;
        }
        if (!this.m && fa.g(350) < this.k) {
            fo fo3 = null;
            fo3 = new fo();
            this.a(fo3);
            fo3.h = fa.g(4);
            fo3.j = 16 + fa.g(3) * 4;
            fo3.f = fa.d(-1, 1);
            fo3.i = fa.g(fo3.j);
            fo3.r = fa.g(2);
            fo3.o = (byte)fa.g(20);
            fo3.k = fa.d(2, 8);
            fo3.l = fa.d(2, 12);
            this.l.a(fo3);
        }
    }

    private void f() {
        if (fa.g(250) < this.h) {
            int n2 = fa.d(1, 3);
            cy.a(86, 0, 0, 0, (short)0, (byte)n2);
        }
    }

    private void g() {
        for (int i2 = 0; i2 < this.h; ++i2) {
            fo fo2 = (fo)this.l.a(i2);
            fo2.d += (fo2.h + 4) * 3;
            fo2.c += (fo2.h + 1) * 2 + t * v;
            if (fo2.d / 10 >= df.aW.c - er.ag && fo2.d / 10 <= df.aW.c + (er.af + er.ah) - (4 - fo2.h) * 50 && fo2.c / 10 >= df.aW.b - er.ag && fo2.c / 10 <= df.aW.b + er.ae + er.ag || fa.g(40) != 0) continue;
            this.a(fo2);
        }
    }

    private void h() {
        for (int i2 = 0; i2 < this.h; ++i2) {
            fo fo2 = (fo)this.l.a(i2);
            fo2.d += (fo2.h + 2) * 5;
            fo2.c += (fo2.h + 1) * 2 + t * v;
            if (fo2.d / 10 >= df.aW.c - er.ag && fo2.d / 10 <= df.aW.c + (er.af + er.ah) - (4 - fo2.h) * 50 && fo2.c / 10 >= df.aW.b - er.ag && fo2.c / 10 <= df.aW.b + er.ae + er.ag) continue;
            this.a(fo2);
        }
    }

    private void i() {
        for (int i2 = 0; i2 < this.h; ++i2) {
            fo fo2 = (fo)this.l.a(i2);
            fo2.d += 15;
            fo2.c += fo2.f * 10 + t * v;
            ++fo2.i;
            if (fo2.i >= fo2.j) {
                fo2.i = 0;
            }
            if (fo2.d / 10 >= df.aW.c - er.ag && fo2.d / 10 <= df.aW.c + (er.af + er.ah) - (4 - fo2.h) * 50 && fo2.c / 10 >= df.aW.b - er.ag && fo2.c / 10 <= df.aW.b + er.ae + er.ag) continue;
            this.a(fo2);
        }
    }

    private void j() {
        for (int i2 = 0; i2 < this.h; ++i2) {
            fo fo2 = (fo)this.l.a(i2);
            fo2.d += (fo2.h + 1) * 15 + (3 - fo2.h) * 3;
            ++fo2.e;
            fo2.c += (3 - fo2.h + 1) * 2 + t * v;
            if (fo2.d / 10 >= df.aW.c - er.ag && fo2.d / 10 <= df.aW.c + (er.af + er.ah) - (4 - fo2.h) * 50 && fo2.c / 10 >= df.aW.b - er.ag && fo2.c / 10 <= df.aW.b + er.ae + er.ag) continue;
            this.a(fo2);
        }
    }

    private void a(fo fo2) {
        if (this.m) {
            this.l.d(fo2);
            this.h = this.l.a();
            if (this.l.a() == 0) {
                this.a();
            }
        } else {
            if (this.g == 5) {
                fo2.d = (df.aW.c - er.ah + fa.g(er.af / 2)) * 10;
                fo2.c = v > 0 ? (df.aW.b - er.ag + fa.g(er.ae)) * 10 : (df.aW.b + er.ag + fa.g(er.ae)) * 10;
                fo2.r = fa.g(2);
                fo2.k = fa.d(2, 8);
                fo2.l = fa.d(2, 12);
            } else {
                fo2.d = (df.aW.c - er.ah + fa.g(er.af * 2)) * 10;
                fo2.c = (df.aW.b - er.ag + fa.g(er.ae * 2)) * 10;
            }
            fo2.h = this.g == 2 || this.g == 3 ? fa.g(3) : (this.g == 0 ? fa.d(1, 5) : fa.g(4));
        }
    }

    static {
        v = fa.h(2);
    }
}

