/*
 * Decompiled with CFR 0.152.
 */
public class bc {
    public short a;
    public int b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public long n;
    public byte o = 0;
    public byte p;
    public short q = 0;
    public bo[] r = null;
    public static final byte s = 127;
    public static final byte t = 126;
    public static final byte u = 125;
    public static final byte v = 124;
    public static final byte w = 123;
    public static final byte x = 122;
    public static final byte y = 121;
    public static final byte z = 0;
    public static final byte A = 1;
    public static final byte B = 2;
    public static final byte C = 3;
    public static final byte D = 4;
    public static final byte E = 5;
    public static final byte F = 6;
    public static final byte G = 7;
    public static final byte H = 8;
    public static final byte I = 9;
    public static final byte J = 10;
    public static final byte K = 11;
    public static final byte L = 12;
    public static final byte M = 13;
    public static final byte N = 14;
    public static final byte O = 15;
    public static final byte P = 16;
    public static final byte Q = 17;
    public static final byte R = 18;
    public static final byte S = 19;
    public static final byte T = 20;
    public static final byte U = 21;
    public static final byte V = 22;
    public boolean W = false;

    public bc(int n2, short s2, String string, byte by2) {
        this.b = n2;
        this.a = s2;
        this.c = string.toUpperCase();
        this.o = by2;
    }

    public void a(String string, short s2, short s3, short s4, short s5, short s6, String string2, String string3, String string4, long l2, int n2, bo[] boArray) {
        this.d = string;
        this.j = s2;
        this.m = s3;
        this.k = s4;
        this.h = s5;
        this.i = s6;
        this.e = string2;
        this.g = string3;
        this.f = string4;
        this.n = l2;
        this.l = n2;
        this.r = boArray;
    }

    public boolean a() {
        return this.o == 127 || this.o == 126;
    }

    public int b() {
        if (this.o == 127) {
            return 13;
        }
        if (this.o == 126) {
            return 7;
        }
        return -1;
    }

    public boolean c() {
        return this.o == 127 || this.o == 126 || this.o == 125;
    }

    public static String a(byte by2) {
        if (by2 >= 121 && by2 <= 127) {
            return fr.hD[127 - by2];
        }
        return "";
    }
}

