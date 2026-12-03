/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;
import java.io.IOException;

public class bx {
    public short a = (short)-1;
    private static bx[] w = new bx[0];
    public short b;
    public short c;
    public short d;
    public byte e;
    public String f = "";
    public static final byte g = 0;
    public static final byte h = 1;
    public static final byte i = 2;
    public static final byte j = 3;
    public static final byte k = 4;
    public static bx l;
    public static byte[] m;
    public static byte[][] n;
    public static byte[][] o;
    public static byte[][] p;
    public static byte[][] q;
    public static byte[] r;
    public static byte[][] s;
    public static byte[][] t;
    public static byte[][] u;
    public static byte[][] v;

    public static void a(DataInputStream dataInputStream) {
        w = new bx[0];
        try {
            int n2 = dataInputStream.readUnsignedByte();
            bx[] bxArray = new bx[n2];
            for (int i2 = 0; i2 < n2; ++i2) {
                bxArray[i2] = new bx();
                bxArray[i2].a = dataInputStream.readShort();
            }
            w = bxArray;
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    public static short a(int n2) {
        if (n2 < 0 || n2 >= w.length) {
            return -1;
        }
        return bx.w[n2].a;
    }

    public static bx a() {
        return l == null ? (l = new bx()) : l;
    }
}

