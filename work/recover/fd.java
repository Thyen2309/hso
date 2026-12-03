/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

public class fd {
    public static fd a;
    public String[] b;
    private int[] f;
    private int[] g;
    private byte[] h;
    private int i;
    private String j;
    private byte[] k = new byte[]{78, 103, 117, 121, 101, 110, 86, 97, 110, 77, 105, 110, 104};
    private int l = this.k.length;
    public static final String[] c;
    public static final String d = "/wps/";
    public static final String e = "/weapon/";
    private DataInputStream m;

    public fd() {
    }

    public static void a() {
        if (a != null) {
            a.b();
        }
        a = null;
        System.gc();
    }

    public fd(String string, byte[] byArray) {
        int n2 = 0;
        int n3 = 0;
        this.j = string;
        if (byArray == null) {
            this.c();
        } else {
            this.c(byArray);
        }
        if (this.m == null) {
            a = null;
            return;
        }
        try {
            this.i = this.a(this.m.readUnsignedByte());
            this.b = new String[this.i];
            this.f = new int[this.i];
            this.g = new int[this.i];
            for (int i2 = 0; i2 < this.i; ++i2) {
                int n4 = this.a(this.m.readByte());
                byte[] byArray2 = new byte[n4];
                this.m.read(byArray2);
                this.b(byArray2);
                this.b[i2] = new String(byArray2);
                this.f[i2] = n2;
                this.g[i2] = this.a(this.m.readUnsignedShort());
                n2 += this.g[i2];
                n3 += this.g[i2];
            }
            this.h = new byte[n3];
            this.m.readFully(this.h);
            this.b(this.h);
        }
        catch (Exception exception) {
            s.c("loi FilePack 1");
            exception.printStackTrace();
        }
        this.b();
    }

    public static p a(String string) {
        return a.d(string + ".png");
    }

    public static void b(String string) {
        a = new fd(string, null);
    }

    public static void a(byte[] byArray) {
        a = new fd("", byArray);
    }

    private int a(int n2) {
        return n2;
    }

    private void b(byte[] byArray) {
        int n2 = byArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            byArray[i2] = (byte)(byArray[i2] ^ this.k[i2 % this.l]);
        }
    }

    private void c() {
        this.m = new DataInputStream(this.getClass().getResourceAsStream(this.j));
    }

    private void c(byte[] byArray) {
        this.m = new DataInputStream(new ByteArrayInputStream(byArray));
    }

    public void b() {
        try {
            if (this.m != null) {
                this.m.close();
            }
        }
        catch (IOException iOException) {
            s.c("loi FilePack 1");
            iOException.printStackTrace();
        }
    }

    public byte[] c(String string) {
        for (int i2 = 0; i2 < this.i; ++i2) {
            if (this.b[i2].compareTo(string) != 0) continue;
            byte[] byArray = new byte[this.g[i2]];
            System.arraycopy(this.h, this.f[i2], byArray, 0, this.g[i2]);
            return byArray;
        }
        throw new Exception("File '" + string + "' not found!");
    }

    public p d(String string) {
        for (int i2 = 0; i2 < this.i; ++i2) {
            if (this.b[i2].compareTo(string) != 0) continue;
            return p.a(this.h, this.f[i2], this.g[i2], string);
        }
        return null;
    }

    public InputStream e(String string) {
        for (int i2 = 0; i2 < this.i; ++i2) {
            if (this.b[i2].compareTo(string) != 0) continue;
            byte[] byArray = new byte[this.g[i2]];
            System.arraycopy(this.h, this.f[i2], byArray, 0, this.g[i2]);
            return new ByteArrayInputStream(byArray);
        }
        return null;
    }

    public byte[] f(String string) {
        for (int i2 = 0; i2 < this.i; ++i2) {
            if (this.b[i2].compareTo(string) != 0) continue;
            byte[] byArray = new byte[this.g[i2]];
            System.arraycopy(this.h, this.f[i2], byArray, 0, this.g[i2]);
            return byArray;
        }
        s.c("File '" + string + "' not found!");
        return null;
    }

    static {
        c = new String[]{"leg", "body", "head", "hat", "eye", "hair", "wing"};
    }
}

