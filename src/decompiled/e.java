/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class e
implements gl {
    protected static e a = new e();
    private DataOutputStream r;
    public DataInputStream b;
    public gk c;
    private q s;
    public boolean d;
    public boolean e;
    private final i t = new i(this);
    public Thread f;
    public Thread g;
    public Thread h;
    public int i;
    public int j;
    boolean k;
    public byte[] l = null;
    private byte u;
    private byte v;
    long m;
    public String n = "";
    public static boolean o;
    int p = 0;
    public static int q;

    public static e a() {
        return a;
    }

    public boolean b() {
        return this.d;
    }

    public void a(gk gk2) {
        this.c = gk2;
    }

    public void a(String string, int n2) {
        System.out.println("------------IP host:" + string + "--port:" + n2);
        if (this.d || this.e) {
            return;
        }
        this.t.a();
        this.k = false;
        this.s = null;
        this.f = new Thread(new g(this, string, n2));
        this.f.start();
    }

    public void a(gm gm2) {
        this.t.a(gm2);
    }

    private synchronized void b(gm gm2) {
        byte[] byArray = gm2.a();
        try {
            int n2;
            if (this.k) {
                n2 = this.b(gm2.a);
                this.r.writeByte(n2);
            } else {
                this.r.writeByte(gm2.a);
            }
            if (byArray != null) {
                int n3;
                n2 = byArray.length;
                if (this.k) {
                    n3 = this.b((byte)(n2 >> 8));
                    this.r.writeByte(n3);
                    byte by2 = this.b((byte)(n2 & 0xFF));
                    this.r.writeByte(by2);
                } else {
                    this.r.writeShort(n2);
                }
                if (this.k) {
                    for (n3 = 0; n3 < byArray.length; ++n3) {
                        byArray[n3] = this.b(byArray[n3]);
                    }
                }
                ((OutputStream)this.r).write(byArray);
                this.i += 5 + byArray.length;
            } else {
                this.r.writeShort(0);
                this.i += 5;
            }
            this.r.flush();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    private byte a(byte by2) {
        byte by3 = this.u;
        this.u = (byte)(by3 + 1);
        byte by4 = (byte)(this.l[by3] & 0xFF ^ by2 & 0xFF);
        if (this.u >= this.l.length) {
            this.u = (byte)(this.u % this.l.length);
        }
        return by4;
    }

    private byte b(byte by2) {
        byte by3 = this.v;
        this.v = (byte)(by3 + 1);
        byte by4 = (byte)(this.l[by3] & 0xFF ^ by2 & 0xFF);
        if (this.v >= this.l.length) {
            this.v = (byte)(this.v % this.l.length);
        }
        return by4;
    }

    public void c() {
        this.d();
    }

    private void d() {
        this.l = null;
        this.u = 0;
        this.v = 0;
        try {
            this.d = false;
            this.e = false;
            if (this.s != null) {
                this.s.a();
                this.s = null;
            }
            if (this.r != null) {
                this.r.close();
                this.r = null;
            }
            if (this.b != null) {
                this.b.close();
                this.b = null;
            }
            this.h = null;
            this.g = null;
            System.gc();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void a(String string, String string2) {
    }

    static q a(e e2) {
        return e2.s;
    }

    static q a(e e2, q q2) {
        e2.s = q2;
        return e2.s;
    }

    static DataOutputStream a(e e2, DataOutputStream dataOutputStream) {
        e2.r = dataOutputStream;
        return e2.r;
    }

    static i b(e e2) {
        return e2.t;
    }

    static void a(e e2, gm gm2) {
        e2.b(gm2);
    }

    static void c(e e2) {
        e2.d();
    }

    static byte a(e e2, byte by2) {
        return e2.a(by2);
    }

    static {
        q = 0;
    }
}

