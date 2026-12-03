/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;

public class gn {
    public gl a = e.a();
    protected gm b;
    public static final byte c = -91;
    public static final byte d = -76;
    public static final byte e = -75;
    public static final byte f = -57;
    public static final byte g = -56;
    public static final byte h = -54;
    public static final byte i = -53;
    public static final byte j = -52;
    public static final byte k = -51;
    public static final byte l = -50;
    public static final byte m = -49;
    public static final byte n = -44;
    public static final byte o = -31;
    public static final byte p = -32;
    public static final byte q = -30;
    public static final byte r = -28;
    public static final byte s = 1;
    public static final byte t = 2;
    public static final byte u = 3;
    public static final byte v = 4;
    public static final byte w = 5;
    public static final byte x = 6;
    public static final byte y = 7;
    public static final byte z = 8;
    public static final byte A = 9;
    public static final byte B = 10;
    public static final byte C = 11;
    public static final byte D = 12;
    public static final byte E = 13;
    public static final byte F = 13;
    public static final byte G = 14;
    public static final byte H = 15;
    public static final byte I = 16;
    public static final byte J = 17;
    public static final byte K = 18;
    public static final byte L = 19;
    public static final byte M = 20;
    public static final byte N = 21;
    public static final byte O = 22;
    public static final byte P = 23;
    public static final byte Q = 24;
    public static final byte R = 25;
    public static final byte S = 26;
    public static final byte T = 27;
    public static final byte U = 28;
    public static final byte V = 29;
    public static final byte W = 30;
    public static final byte X = 31;
    public static final byte Y = 32;
    public static final byte Z = 33;
    public static final byte aa = 34;
    public static final byte ab = 35;
    public static final byte ac = 36;
    public static final byte ad = 37;
    public static final byte ae = 39;
    public static final byte af = 40;
    public static final byte ag = 41;
    public static final byte ah = 42;
    public static final byte ai = 44;
    public static final byte aj = 45;
    public static final byte ak = 48;
    public static final byte al = 49;
    public static final byte am = 50;
    public static final byte an = 51;
    public static final byte ao = 52;
    public static final byte ap = 53;
    public static final byte aq = 54;
    public static final byte ar = 55;
    public static final byte as = 56;
    public static final byte at = 57;
    public static final byte au = 59;
    public static final byte av = 60;
    public static final byte aw = 61;
    public static final byte ax = 62;
    public static final byte ay = 63;
    public static final byte az = 64;
    public static final byte aA = 65;
    public static final byte aB = 67;
    public static final byte aC = 68;
    public static final byte aD = 69;
    public static final byte aE = 70;
    public static final byte aF = 71;
    public static final byte aG = 73;
    public static final byte aH = 74;
    public static final byte aI = 75;
    public static final byte aJ = 76;
    public static final byte aK = 77;
    public static final byte aL = 78;
    public static final byte aM = 84;
    public static final byte aN = 85;
    public static final byte aO = 86;
    public static final byte aP = 87;
    public static final byte aQ = 90;
    public static final byte aR = -93;
    public static final byte aS = -92;
    public static final byte aT = -94;
    public static final byte aU = -95;
    public static final byte aV = -96;
    public static final byte aW = -97;
    public static final byte aX = -98;
    public static final byte aY = -99;
    public static final byte aZ = -100;
    public static final byte ba = -101;
    public static final byte bb = -102;
    public static final byte bc = -103;
    public static final byte bd = -104;
    public static final byte be = -105;
    public static final byte bf = -106;
    public static final byte bg = -107;
    public static final byte bh = -108;
    public static final byte bi = -109;
    public static final byte bj = -110;

    protected void a(int n2) {
        try {
            this.b.c().writeInt(n2);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    protected void b(int n2) {
        try {
            this.b.c().writeByte(n2);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    protected void c(int n2) {
        try {
            this.b.c().writeShort(n2);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    public void a(String string) {
        try {
            this.b.c().writeUTF(string);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    protected void a(boolean bl2) {
        try {
            this.b.c().writeBoolean(bl2);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    public void a(gl gl2) {
        this.a = null;
        this.a = gl2;
    }

    public void d() {
        this.a.a(this.b);
        this.b.d();
    }

    public void a(byte by2) {
        this.b = new gm(by2);
    }
}

