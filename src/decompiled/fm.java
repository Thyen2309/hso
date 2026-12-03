/*
 * Decompiled with CFR 0.152.
 */
public class fm {
    public int a;
    public int b;
    public String c;
    int d;
    public static boolean e = true;
    public int f;
    public int g;
    public int h;
    public int[] i;
    public byte[] j;
    public int k;
    public int l;
    public byte m;
    public long n;
    public byte o;
    public String p;
    public byte q;
    public byte r;
    public static final byte s = 0;
    public static final byte t = 1;
    public static final byte u = 2;
    public static final byte v = 3;
    public static final byte w = 4;
    public static final byte x = 5;
    public static final byte y = 6;
    public static final byte z = 7;
    public static final byte A = 8;
    public static final byte B = 9;
    public static final byte C = 10;
    public static final byte D = 11;
    public static final byte E = 14;
    public static final byte F = 0;
    public static final byte G = 1;
    public static final byte H = 2;
    public static final byte I = 3;
    public static final byte J = 4;
    public static final byte K = 5;
    public static final byte L = 6;
    public static final byte M = 7;
    public static final byte N = 8;
    public static final byte O = 9;
    public static final byte P = 10;
    public static final byte Q = 12;
    public static final byte R = 13;
    public static final byte S = 14;
    boolean T = false;
    public static int[] U = new int[]{-1, 0, 3, 4, 5, 12, 2, 1, 6, 4, 7, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2};
    public static int[] V = new int[]{1, 7, 6, 2, -1, 4, 8, 10, 0, 0, 0, 0, 5};
    public static o W = new o();
    public static o X = new o();
    public static o Y = new o();
    public static o Z = new o();
    public static o aa = new o();

    public fm() {
    }

    public fm(short s2, String string, byte by2, byte by3, byte by4, short s3, int[] nArray, byte[] byArray) {
        this.a = s2;
        this.b = s3;
        this.c = string;
        this.f = by2;
        this.g = by3;
        this.h = by4;
        this.i = nArray;
        this.j = byArray;
    }

    public fm(short s2, short s3, long l2, String string, String string2, byte by2, byte by3, byte by4, short s4, boolean bl2) {
        this.a = s2;
        this.b = s3;
        this.n = l2;
        this.c = string;
        this.p = string2;
        this.o = by2;
        this.m = by3;
        this.k = by4;
        this.l = s4;
        this.T = bl2;
    }

    public static void a(int n2) {
        for (int i2 = 0; i2 < ax.ai.a(); ++i2) {
            ax ax2 = (ax)ax.ai.a(i2);
            if (ax2.u != n2) continue;
            ax.ai.d(ax2);
            --i2;
        }
    }

    public static void b(int n2) {
        for (int i2 = 0; i2 < ax.aj.a(); ++i2) {
            ax ax2 = (ax)ax.aj.a(i2);
            if (ax2.u != n2) continue;
            ax.ai.d(ax2);
            --i2;
        }
    }

    public static void a(int n2, t t2) {
        for (int i2 = 0; i2 < t2.a(); ++i2) {
            ax ax2 = (ax)t2.a(i2);
            if (ax2.u != n2) continue;
            t2.d(ax2);
            --i2;
        }
    }

    public static fm a(short s2) {
        fm fm2 = (fm)Z.a("" + s2);
        if (fm2 == null) {
            fm2 = new fm();
            Z.a("" + s2, fm2);
            gr.a().g(s2);
        }
        if (fm2.c == null) {
            ++fm2.d;
            if (fm2.d >= 200) {
                gr.a().g(s2);
                fm2.d = 0;
            }
        }
        return fm2;
    }

    public static fm b(short s2) {
        fm fm2 = (fm)W.a("" + s2);
        return fm2;
    }
}

