/*
 * Decompiled with CFR 0.152.
 */
public class bb {
    long a;
    boolean b = false;
    boolean c = false;
    int d;
    int e;
    int f;
    int g;
    int h;
    int i;
    int j;
    long k;
    public boolean l = false;
    public int m;
    public int n;
    public short o;
    public byte[] p = new byte[]{0, 0, 0, 1, 1, 1, 2, 2, 2};
    public byte q;
    public bg[] r = null;
    public bg[] s = null;
    public static final int t = 0;
    public static final int u = 1;
    public static final int v = 2;
    public static final int w = 3;
    public static final int x = 4;
    public static final int y = 5;
    public static final int z = 6;
    public static final int A = 7;
    public static final int B = 8;
    public static final int C = 9;
    public static final int D = 10;
    public static final byte E = 11;
    public static final byte F = 12;
    public static final byte G = 13;
    public static final byte H = 14;
    fe I;
    t J = new t("MainBuff VecEff");

    public bb(int n2, int n3) {
        this.m = n2;
        this.k = s.a() + (long)(n3 * 1000);
        switch (this.m) {
            case 11: {
                this.I = new fe(149);
                break;
            }
            case 12: {
                this.I = new fe(147);
                break;
            }
            case 13: {
                this.I = new fe(146);
                break;
            }
            case 14: {
                this.I = new fe(148);
                break;
            }
        }
    }

    public void a(long l2) {
        this.k = s.a() + l2 * 1000L;
    }

    public bb(int n2, int n3, int n4) {
        this.m = n2;
        this.n = n4;
        this.a = er.au;
        this.h = n3;
        this.d = 0;
        this.e = 0;
        this.j = fa.g(9);
        switch (n2) {
            case 0: 
            case 2: 
            case 5: 
            case 7: {
                this.I = new fe(88);
                break;
            }
            case 1: 
            case 3: 
            case 6: 
            case 8: {
                this.I = new fe(89);
                break;
            }
            case 9: {
                this.b = true;
                break;
            }
            case 4: {
                this.b = true;
                if (n4 == 3) {
                    this.I = new fe(81);
                    this.j = 0;
                } else {
                    this.I = new fe(80);
                    this.j = n4;
                    if (n4 > 3) {
                        --this.j;
                    }
                }
                for (int i2 = 0; i2 < 3; ++i2) {
                    fo fo2 = new fo();
                    fo2.c = fa.h(16);
                    fo2.d = fa.h(10);
                    if (n4 == 3) {
                        fo2.k = fa.h(3);
                        fo2.l = fa.h(2);
                    }
                    this.J.a(fo2);
                }
                break;
            }
            default: {
                this.l = true;
            }
        }
    }

    public void a(n n2, int n3, int n4) {
        if (this.l) {
            return;
        }
        switch (this.m) {
            case 0: 
            case 1: 
            case 5: 
            case 6: 
            case 10: {
                if (this.I == null) {
                    return;
                }
                this.I.c(2 - (er.at + this.j) / 3 % this.I.c, n3 + this.d, n4 + this.e, 0, 3, n2);
                break;
            }
            case 2: 
            case 3: 
            case 7: 
            case 8: {
                if (this.I == null) {
                    return;
                }
                this.I.c((er.at + this.j) / 3 % this.I.c, n3 + this.d, n4 + this.e, 0, 3, n2);
                break;
            }
            case 4: {
                if (this.I == null || this.J == null) {
                    return;
                }
                for (int i2 = 0; i2 < this.J.a(); ++i2) {
                    fo fo2 = (fo)this.J.a(i2);
                    if (fo2 == null) continue;
                    this.I.c(this.j * 3 + fo2.p % this.I.c, n3 + fo2.c, n4 + fo2.d, 0, 3, n2);
                }
                break;
            }
            case 9: {
                for (int i3 = this.J.a() - 1; i3 >= 0; --i3) {
                    fh fh2 = (fh)this.J.a(i3);
                    if (fh2 == null) continue;
                    int n5 = 0;
                    n5 = ac.bH[0][fh2.i];
                    n2.a(n5);
                    n2.a(fh2.a, fh2.b, fh2.c, fh2.d, false);
                    if (!fh2.j) continue;
                    n2.a(fh2.a + 1, fh2.b, fh2.c + 1, fh2.d, false);
                }
                this.f = n3;
                this.g = n4;
                break;
            }
            case 11: 
            case 12: 
            case 13: 
            case 14: {
                if (this.I == null) break;
                this.I.c(this.p[this.q], n3, n4 - 2, 0, 3, n2);
            }
        }
    }

    public void a() {
        if (!this.l) {
            if (!this.c) {
                if (this.m == 4) {
                    if (fa.g(2) == 0) {
                        fo fo2 = new fo();
                        fo2.c = fa.h(16);
                        fo2.d = fa.h(10);
                        if (this.n == 3) {
                            fo2.k = fa.h(3);
                            fo2.l = fa.h(2);
                        }
                        this.J.a(fo2);
                    }
                    for (int i2 = 0; i2 < this.J.a(); ++i2) {
                        fo fo3 = (fo)this.J.a(i2);
                        fo3.a();
                        if (fo3.p < 3) continue;
                        this.J.d(fo3);
                        --i2;
                    }
                } else if (this.m == 9) {
                    if (er.at % 2 == 0) {
                        this.b();
                    }
                    for (int i3 = 0; i3 < this.J.a(); ++i3) {
                        fh fh2 = (fh)this.J.a(i3);
                        fh2.a();
                        if (fh2.g < fh2.h) continue;
                        this.J.d(fh2);
                        --i3;
                    }
                } else if (this.m > 10 && this.m < 15) {
                    this.q = (byte)(this.q + 1);
                    if (this.q > this.p.length - 1) {
                        this.q = 0;
                    }
                    if (this.k - s.a() < 0L) {
                        this.l = true;
                    }
                }
                if (er.at % 10 == 0 && this.m < 11 && er.au - this.a > (long)this.h) {
                    this.l = true;
                }
            }
            if (this.s != null) {
                this.r = this.s;
                this.s = null;
            }
        }
    }

    public static void a(int n2, int n3, bj bj2) {
        for (int i2 = 0; i2 < bj2.dD.a(); ++i2) {
            bb bb2 = (bb)bj2.dD.a(i2);
            if (bb2.m != 4 || bb2.n != n2) continue;
            bb2.a = er.au;
            bb2.h = n3 * 1000;
            return;
        }
        bj2.b(4, n3 * 1000, n2);
    }

    public static bb a(int n2, int n3) {
        for (int i2 = 0; i2 < cy.g.dD.a(); ++i2) {
            bb bb2 = (bb)cy.g.dD.a(i2);
            if (bb2.m != n2 || bb2.n != n3) continue;
            return bb2;
        }
        return null;
    }

    public void b() {
        int n2 = fa.d(1, 4);
        for (int i2 = 0; i2 < n2; ++i2) {
            fh fh2 = new fh();
            int n3 = fa.d(3, 12);
            int n4 = 0;
            if (n3 <= 5) {
                fh2.h = 16;
                n4 = 2;
            } else if (n3 <= 8) {
                n4 = 4;
                fh2.h = 12;
            } else {
                n4 = 5;
                fh2.h = 9;
            }
            fh2.j = fa.g(5) == 0;
            int n5 = this.f + fa.h(15);
            int n6 = this.g - fa.h(10);
            fh2.a(n5, n6, n5, n6 - n3, 0, -n4, fh2.j);
            fh2.i = fa.g(3);
            this.J.a(fh2);
        }
    }

    public void c() {
        if (this.I != null) {
            this.I.a();
        }
    }
}

