/*
 * Decompiled with CFR 0.152.
 */
public class bh
extends ax {
    public static final int aB = 8;
    public static final int aC = 67;

    public bh(int n2, int n3, String string, String string2, int n4, int n5, long l2, byte by2, byte by3, byte by4, byte by5) {
        this.V = n2;
        this.t = n3;
        this.g = string;
        this.O = by2;
        this.N = n4;
        this.u = n5;
        this.q = l2;
        this.Z = by3;
        this.y = by4;
        this.z = by5;
        this.a(string2);
        this.D = 0;
    }

    public bh l() {
        bh bh2 = new bh();
        bh2.V = this.V;
        bh2.t = this.t;
        bh2.g = this.g;
        bh2.O = this.O;
        bh2.N = this.N;
        bh2.u = this.u;
        bh2.q = this.q;
        bh2.Z = this.Z;
        bh2.y = this.Z;
        bh2.z = this.Z;
        if (this.h != null) {
            bh2.a(this.h);
        }
        this.D = 0;
        return bh2;
    }

    public void a(String string) {
        super.a(string);
    }

    public bh() {
    }

    public bh m() {
        bh bh2 = new bh();
        bh2.i = this.i;
        bh2.g = this.g;
        bh2.t = this.t;
        bh2.V = this.V;
        bh2.A = this.A;
        bh2.U = this.U;
        bh2.T = this.T;
        bh2.u = this.u;
        bh2.j = this.j;
        bh2.ab = this.ab;
        bh2.v = this.v;
        bh2.q = this.q;
        bh2.ac = this.ac;
        bh2.y = this.y;
        bh2.z = this.z;
        bh2.p = this.p;
        bh2.C = this.C;
        bh2.E = this.E;
        bh2.N = this.N;
        bh2.Z = this.Z;
        bh2.j = this.j;
        bh2.D = this.D;
        bh2.L = new String[]{"", ""};
        return bh2;
    }

    public static bh a(int n2, String string, int n3, byte by2, int n4, int n5, int n6, bg[] bgArray, int n7, boolean bl2, short s2, long l2, short s3, byte by3, byte by4, int n8, byte by5, byte by6) {
        return new bh(n2, string, n3, by2, n4, n5, n6, bgArray, n7, bl2, s2, l2, s3, by3, by4, n8, by5, by6);
    }

    public static bh a(int n2, String string, int n3, byte by2, int n4, int n5, int n6, bg[] bgArray, int n7, boolean bl2, short s2, long l2, short s3, byte by3, byte by4, int n8, byte by5, byte by6, int n9, long l3) {
        return new bh(n2, string, n3, by2, n4, n5, n6, bgArray, n7, bl2, s2, l2, s3, by3, by4, n8, by5, by6, n9, l3);
    }

    public bh(int n2, String string, int n3, byte by2, int n4, int n5, int n6, bg[] bgArray, int n7, boolean bl2, short s2, long l2, short s3, byte by3, byte by4, int n8, byte by5, byte by6, int n9, long l3) {
        this.i = string;
        this.g = string;
        this.t = n3;
        this.V = n2;
        this.A = by2;
        if (this.A > 0) {
            this.g = this.g + " +" + this.A;
        }
        this.U = n4;
        this.T = n5;
        this.u = n6;
        this.j = bgArray;
        this.ab = n7;
        this.v = s2;
        this.q = l2;
        this.ac = s3;
        this.y = by3;
        this.z = by4;
        this.p = n8;
        this.C = by6;
        this.H = n9;
        this.I = l3;
        this.E = n8 > 0 ? er.au : 0L;
        this.Z = by5;
        if (this.j != null && this.j.length > 0 || this.q > 0L || this.E > 0L) {
            if (this.j != null && this.j.length > 0) {
                bgArray = fa.a(bgArray);
            }
            if (!bl2) {
                this.h();
            } else {
                this.g();
            }
        }
        this.D = (byte)10;
    }

    public bh(int n2, String string, int n3, byte by2, int n4, int n5, int n6, bg[] bgArray, int n7, boolean bl2, short s2, long l2, short s3, byte by3, byte by4, int n8, byte by5, byte by6) {
        this.i = string;
        this.g = string;
        this.t = n3;
        this.V = n2;
        this.A = by2;
        if (this.A > 0) {
            this.g = this.g + " +" + this.A;
        }
        this.U = n4;
        this.T = n5;
        this.u = n6;
        this.j = bgArray;
        this.ab = n7;
        this.v = s2;
        this.q = l2;
        this.ac = s3;
        this.y = by3;
        this.z = by4;
        this.p = n8;
        this.C = by6;
        this.E = n8 > 0 ? er.au : 0L;
        this.Z = by5;
        if (this.j != null && this.j.length > 0 || this.q > 0L || this.E > 0L) {
            if (this.j != null && this.j.length > 0) {
                bgArray = fa.a(bgArray);
            }
            if (!bl2) {
                this.h();
            } else {
                this.g();
            }
        }
        this.D = (byte)10;
        this.L = new String[]{"", ""};
    }

    public static bh a(int n2, String string, int n3, byte by2, int n4, bg[] bgArray, boolean bl2, short s2, long l2, byte by3, byte by4, byte by5) {
        return new bh(n2, string, n3, by2, n4, bgArray, bl2, s2, l2, by3, by4, by5);
    }

    public static bh a(int n2, String string, byte by2, short s2, byte by3, byte[] byArray, long[] lArray, String[] stringArray, String[] stringArray2, byte[] byArray2) {
        int n3;
        bh bh2 = new bh();
        bh2.V = n2;
        bh2.v = (short)n2;
        bh2.g = string;
        bh2.t = s2;
        bh2.ae = by2;
        bh2.af = by3;
        bh2.u = 11;
        bh2.q = 0L;
        int n4 = lArray == null ? 0 : lArray.length;
        int n5 = stringArray2 == null ? 0 : stringArray2.length;
        bh2.k = new String[n4 + n5];
        bh2.m = new int[n4 + n5];
        bh2.s = 60;
        int n6 = m.s.a(string);
        if (n6 > bh2.s - 10) {
            bh2.s = n6 + 10;
        }
        for (int i2 = 0; i2 < n4; ++i2) {
            bh2.k[i2] = fr.bt + ": " + bh.a(lArray[i2]) + " " + stringArray[i2];
            n3 = 2;
            if (byArray[i2] == 1) {
                n3 = 5;
            } else if (byArray[i2] == 2) {
                n3 = 4;
            }
            bh2.m[i2] = n3;
            if (lArray[i2] <= bh2.q) continue;
            bh2.q = lArray[i2];
        }
        String string2 = "";
        for (n3 = 0; n3 < n5; ++n3) {
            bh2.k[n4 + n3] = stringArray2[n3];
            int n7 = byArray2[n3];
            if (n7 < 0 || n7 > 8) {
                n7 = 0;
            }
            bh2.m[n4 + n3] = n7;
            string2 = string2 + (n3 > 0 ? ", " : "") + stringArray2[n3];
        }
        bh2.ag = string2;
        for (n3 = 0; n3 < bh2.k.length; ++n3) {
            n6 = m.w.a(bh2.k[n3]);
            if (n6 <= bh2.s - 10) continue;
            bh2.s = n6 + 10;
        }
        bh2.l = null;
        bh2.n = null;
        return bh2;
    }

    public bh(int n2, String string, int n3, byte by2, int n4, bg[] bgArray, boolean bl2, short s2, long l2, byte by3, byte by4, byte by5) {
        this.g = string;
        this.t = n3;
        this.V = n2;
        this.A = by2;
        this.u = n4;
        this.j = bgArray;
        this.v = s2;
        this.q = l2;
        this.Z = by3;
        this.y = by4;
        this.z = by5;
        if (this.j != null) {
            bgArray = fa.a(bgArray);
            this.o();
        }
        this.D = 1;
    }

    public bh(int n2, long l2) {
        this.V = n2;
        this.q = l2;
        this.Z = 1;
        this.u = 8;
        this.g = fr.fu;
        this.a(fr.fv);
        this.D = 1;
    }

    public static bh b(int n2, String string, int n3, int n4, long l2, byte by2, String string2, int n5, byte by3, short s2, byte by4, byte by5) {
        return new bh(n2, string, n3, n4, l2, by2, string2, n5, by3, s2, by4, by5);
    }

    public bh n() {
        bh bh2 = new bh();
        bh2.g = this.g;
        bh2.t = this.t;
        bh2.V = this.V;
        bh2.u = this.u;
        bh2.q = this.q;
        bh2.Z = this.Z;
        bh2.Y = this.Y;
        bh2.y = this.y;
        bh2.z = this.z;
        bh2.h = this.h;
        bh2.B = this.B;
        if (this.h != null) {
            bh2.a(this.h);
        }
        bh2.D = (byte)2;
        return bh2;
    }

    public bh(int n2, String string, int n3, int n4, long l2, byte by2, String string2, int n5, byte by3, short s2, byte by4, byte by5) {
        this.g = string;
        this.t = n3;
        this.V = n2;
        this.u = n4;
        this.q = l2;
        this.Z = by2;
        this.Y = n5;
        this.N = s2;
        this.y = by4;
        this.z = by5;
        this.h = string2;
        this.B = by3;
        if (string2 != null) {
            this.a(string2);
        }
        this.D = (byte)2;
    }

    public bh(int n2, String string, int n3, String string2, byte by2, byte by3) {
        this.V = n2;
        this.t = n2;
        this.g = string;
        this.N = n3;
        this.u = 5;
        this.y = by2;
        this.z = by3;
        this.a(string2);
        this.D = (byte)3;
    }

    public bh(int n2, String string, int n3, int n4, byte by2, String string2, bg[] bgArray, byte by3, byte by4, short s2, byte by5, byte by6, byte by7) {
        this.V = n2;
        this.g = string;
        this.N = n3;
        this.t = n4;
        this.u = by2;
        this.U = by3;
        this.j = bgArray;
        this.T = by4;
        this.ac = s2;
        this.y = by6;
        this.z = by7;
        this.A = by5;
        if (this.A > 0) {
            this.g = this.g + " +" + this.A;
        }
        if (string2 != null) {
            this.a(string2);
        } else {
            this.h();
        }
        this.D = (byte)4;
    }

    public bh(String string, int n2, int n3, byte by2, byte by3, byte by4) {
        this.U = by4;
        this.g = string;
        this.N = n3;
        this.t = n2;
        this.u = by2;
        this.A = by3;
        if (this.A > 0) {
            this.g = this.g + " +" + this.A;
        }
    }

    public void o() {
        int n2;
        if (this.g == null) {
            this.g = null;
            return;
        }
        int n3 = this.j.length;
        this.k = new String[n3];
        this.m = new int[n3];
        int n4 = m.s.a(this.g);
        if (n4 > this.s - 10) {
            this.s = n4 + 10;
        }
        for (n2 = 0; n2 < n3; ++n2) {
            bg bg2 = this.j[n2];
            this.k[n2] = ax.d[bg2.a] + ": " + ax.a((int)ax.f[bg2.a], bg2.b);
            this.m[n2] = ax.e[bg2.a];
            n4 = m.w.a(this.k[n2]);
            if (n4 <= this.s - 10) continue;
            this.s = n4 + 10;
        }
        n2 = 0;
        if (++n2 > 0) {
            this.l = new String[n2];
            this.n = new int[n2];
            n2 = 0;
            if (this.q > 0L) {
                this.l[n2] = fr.bt + ": " + this.q + this.j();
                this.n[n2] = 2;
                ++n2;
            } else {
                this.l[n2] = fr.ex;
                this.n[n2] = 2;
                ++n2;
            }
        } else {
            this.l = null;
            this.n = null;
        }
    }

    public static String a(long l2) {
        String string = "" + l2;
        int n2 = string.length() / 3;
        if (string.length() % 3 == 0) {
            --n2;
        }
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3 = string.length() - (i2 + 1) * 3 - i2;
            string = string.substring(0, n3) + "." + string.substring(n3, string.length());
        }
        return string;
    }

    public static String g(int n2) {
        if (n2 % 100 == 0) {
            return n2 / 100 + "";
        }
        if (n2 % 10 == 0) {
            return n2 / 100 + "." + n2 % 100 / 10;
        }
        return n2 / 100 + "." + n2 % 100 / 10 + "" + n2 % 10;
    }

    public void a(n n2) {
    }

    public void a(n n2, int n3, int n4, int n5) {
    }

    public void a(n n2, int n3, int n4, int n5, int n6, int n7) {
        super.a(n2, n3, n4, n5, n6, n7);
    }

    public void d(n n2, int n3, int n4, int n5, int n6, int n7) {
        super.b(n2, n3, n4, n5, n6, n7);
    }

    public void c(n n2, int n3, int n4, int n5, int n6, int n7) {
        super.c(n2, n3, n4, n5, n6, n7);
    }

    public static void a(byte by2, boolean bl2) {
        fx fx2 = null;
        if (by2 == 0) {
            fx2 = cm.z[cm.d][4];
        } else if (by2 == 1) {
            fx2 = cm.z[cm.d][3];
        }
        if (fx2 == null || fx2.c != fx.e) {
            fx2 = new fx();
            fx2.c = fx.e;
        }
        for (int i2 = 0; i2 < ax.ai.a(); ++i2) {
            bh bh2 = (bh)ax.ai.a(i2);
            if (bh2.u != 4 || bh2.O != by2 || !(fx2.a < bh2.V && bl2 || fx2.a > bh2.V && !bl2) && fx2.c != fx.e) continue;
            fx2.a(bh2.V, fx.g, by2);
        }
    }

    public void a(byte by2) {
        this.G = by2;
    }

    public void b(byte by2) {
        this.J = by2;
    }

    public boolean k() {
        return this.u == 7 && bj.c(this.V);
    }
}

