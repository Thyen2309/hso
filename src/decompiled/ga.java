/*
 * Decompiled with CFR 0.152.
 */
public class ga {
    public static ga n;
    int o;
    int p;
    public static final byte q = 5;
    public static final byte r = 6;
    public static final byte s = 14;
    public static final byte t = 15;
    public static final byte u = 18;
    public static final byte v = 19;
    public static final byte w = 20;
    public static final byte x = 21;
    public static final byte y = 22;
    public static final byte z = 23;
    public static final byte A = 24;
    public static final byte B = 27;
    public static final byte C = 31;
    public static final byte D = 34;
    public static final byte E = 35;
    public static final byte F = 36;
    public static final byte G = 37;
    public static final byte H = 39;
    public static final byte I = 40;
    public static final byte J = 41;
    public static final byte K = 42;
    public static final byte L = 43;
    public static final byte M = 44;
    public static final byte N = 45;
    public static final byte O = 46;
    public static final byte P = 47;
    public static final byte Q = 48;
    public static final byte R = 49;
    public static final byte S = 50;
    public static final byte T = 51;
    public static final byte U = 52;
    public static final byte V = 53;
    public static final byte W = 54;
    public static final byte X = 55;
    public static final byte Y = 56;
    public static final byte Z = 57;
    public static final byte aa = 58;
    public static final byte ab = 59;
    public static final byte ac = 60;
    public static final byte ad = 61;
    public static final byte ae = 62;
    public static final byte af = 63;
    public static final byte ag = 64;
    public static final byte ah = 65;
    public static final byte ai = 66;
    public static final byte aj = 67;
    public static final byte ak = 68;
    public static final byte al = 69;
    public static int[][] am;
    public static int[][] an;
    static int[] ao;
    static int[] ap;
    static int[] aq;
    public static int[] ar;

    public static ga i() {
        if (n == null) {
            n = new ga();
        }
        return n;
    }

    public static void j() {
        ar = new int[ap.length];
        ga.ar[5] = 11;
        ga.ar[6] = 12;
        ga.ar[14] = 20;
        ga.ar[15] = 21;
        ga.ar[18] = 22;
        ga.ar[19] = 23;
        ga.ar[20] = 25;
        ga.ar[21] = 26;
        ga.ar[22] = 27;
        ga.ar[23] = 28;
        ga.ar[24] = 31;
        ga.ar[27] = 34;
        ga.ar[31] = 38;
        ga.ar[34] = 40;
        ga.ar[35] = 38;
        ga.ar[36] = 46;
        ga.ar[37] = 47;
        ga.ar[39] = 49;
        ga.ar[40] = 51;
        ga.ar[41] = 52;
        ga.ar[42] = 53;
        ga.ar[43] = 54;
        ga.ar[44] = 55;
        ga.ar[45] = 57;
        ga.ar[46] = 59;
        ga.ar[47] = 60;
        ga.ar[48] = 61;
        ga.ar[49] = 62;
        ga.ar[50] = 82;
        ga.ar[51] = 64;
        ga.ar[52] = 65;
        ga.ar[53] = 66;
        ga.ar[54] = 110;
        ga.ar[55] = 112;
        ga.ar[56] = 109;
        ga.ar[57] = 111;
        ga.ar[58] = 0;
        ga.ar[59] = 0;
        ga.ar[60] = 0;
        ga.ar[61] = 0;
        ga.ar[62] = 119;
        ga.ar[63] = 118;
        ga.ar[64] = 116;
        ga.ar[65] = 117;
        ga.ar[66] = 123;
        ga.ar[67] = 122;
        ga.ar[68] = 120;
        ga.ar[69] = 121;
    }

    public static void c(int n2) {
        cm.M = new int[en.bd.a()];
        for (int i2 = 0; i2 < cm.M.length; ++i2) {
            cm.M[i2] = am[n2][i2];
        }
    }

    public int a(bj bj2, bj bj3) {
        int n2 = bj2.bg - bj3.bg;
        int n3 = bj2.bh - bj3.bh;
        int n4 = fa.f(n2) > fa.f(n3) ? (n2 > 0 ? 2 : 3) : (n3 > 0 ? 1 : 0);
        return n4;
    }

    public static int d(int n2) {
        gc gc2 = ga.e(n2);
        if (gc2 != null) {
            return gc2.i;
        }
        return 50;
    }

    public static gc e(int n2) {
        for (int i2 = 0; i2 < en.bd.a(); ++i2) {
            gc gc2 = (gc)en.bd.a(i2);
            if (gc2.b != n2) continue;
            return gc2;
        }
        return null;
    }

    static {
        am = new int[][]{{15, 23, 41, 21, 5, 42, 43, 42, 5, 0, 0, 0, 0, 45, 45, 0, 0, 54, 58, 64, 68}, {15, 44, 36, 22, 37, 27, 34, 27, 14, 0, 0, 0, 0, 45, 45, 0, 0, 55, 60, 65, 69}, {31, 46, 20, 39, 51, 6, 48, 47, 48, 0, 0, 0, 0, 45, 45, 0, 0, 56, 61, 62, 66}, {31, 19, 18, 24, 40, 49, 50, 52, 53, 0, 0, 0, 0, 45, 45, 0, 0, 57, 59, 63, 67}, {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 70, 70, 70, 70}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {45, 45, 45, 45, 45, 45, 45, 45, 45, 45, 45, 45, 45, 45, 45, 45, 45, 45}};
        an = new int[][]{{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 5, 0, 0, 0, 0, 0, 0, 9, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 6, 0, 0, 0, 0, 0, 0, 9, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 7, 0, 0, 0, 0, 0, 0, 9, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 8, 0, 0, 0, 0, 0, 0, 9, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28, 29, 30, 31}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10}};
        ao = new int[]{200, 60, 200, 50, 200, 110, 110, 70, 100, 200, 200, 200, 200, 200, 110, 60, 30, 110, 110, 110, 110, 110, 75, 60, 110, 100, 120, 110, 160, 140, 120, 70, 60, 100, 110, 50, 60, 110, 110, 110, 110, 60, 110, 110, 60, 120, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110};
        ap = new int[]{0, 0, 0, 0, 0, 5, 7, 0, 0, 0, 0, 0, 0, 0, 7, 0, 0, 0, 16, 16, 1, 5, 1, 1, 11, 2, 5, 4, 10, 7, 0, 0, 0, 12, 7, 14, 1, 5, 0, 5, 6, 1, 7, 7, 1, 9, 1, 7, 2, 13, 11, 5, 10, 10, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        aq = new int[]{5, 5, 5, 5, 5, 11, 15, 5, 5, 5, 5, 5, 5, 5, 15, 5, 5, 5, 9, 9, 9, 11, 9, 9, 11, 5, 5, 9, 5, 5, 5, 5, 5, 5, 15, 5, 9, 11, 5, 11, 11, 9, 15, 15, 9, 5, 9, 15, 15, 11, 11, 11, 20, 20, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5};
    }
}

