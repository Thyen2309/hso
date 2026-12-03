/*
 * Decompiled with CFR 0.152.
 */
public class ar
extends bj {
    public static o a = new o();
    public short b;
    public long c = -1L;
    byte d = 0;
    public byte e = 0;

    public ar(int n2) {
        this.b = (short)n2;
    }

    public void a(n n2, int n3, int n4) {
        aw aw2;
        ao ao2 = (ao)a.a(this.b + "");
        if (ao2 != null && (aw2 = au.a((short)(this.b + 8700), 112)) != null && aw2.a != null) {
            byte[] byArray = ar.a(this.b);
            ao2.a(n2, byArray[this.d], n3, n4, 0, aw2.a);
        }
    }

    public static void a(byte[][] byArray) {
        for (int i2 = 0; i2 < byArray.length; ++i2) {
            ao ao2 = new ao(byArray[i2]);
            a.a(i2 + "", ao2);
        }
    }

    public static byte[] a(int n2) {
        ao ao2 = (ao)a.a(n2 + "");
        if (ao2 != null) {
            return ao2.d;
        }
        return null;
    }

    public boolean a() {
        if (this.c == -1L) {
            return false;
        }
        return System.currentTimeMillis() - this.c >= 0L && this.d == 0;
    }

    public void h() {
        try {
            byte[] byArray = ar.a(this.b);
            if (byArray != null) {
                this.d = (byte)((this.d + 1) % byArray.length);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        if (this.a()) {
            this.dg = true;
        }
    }

    public void b(n n2) {
        aw aw2;
        ao ao2 = (ao)a.a(this.b + "");
        if (ao2 != null && (aw2 = au.a((short)(this.b + 8700), 112)) != null && aw2.a != null) {
            byte[] byArray = ar.a(this.b);
            ao2.a(n2, byArray[this.d], this.bg, this.bh, 0, aw2.a);
        }
    }

    public void a(short s2, short s3) {
    }
}

