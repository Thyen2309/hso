/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.util.Enumeration;

public class ap {
    public boolean a;
    public t b = new t();
    public t c = new t();
    public cn[] d;
    public byte[][] e = new byte[][]{{0}, {0}, {0}, {0}};
    public byte[] f;
    public byte g;
    public byte h;
    public static byte i = 0;
    public static byte j = 1;
    public static byte k = (byte)2;
    public boolean l;
    public short m;
    public short n;
    public long o;
    public byte p;
    int q = 0;
    int r;
    int s;
    public int t = 112;
    public byte u;
    public boolean v;
    public boolean w;
    private boolean J;
    int x;
    p y;
    public static o z = new o();
    public static final int A = 2;
    public static final int B = 1;
    public static final int C = 4;
    public static final int D = 7;
    public static final int E = 0;
    public static final int F = 3;
    public static final int G = 6;
    public static final int H = 5;
    private byte K;
    private long L;
    public long I;

    public ap(byte[] byArray, short s2, int n2, int n3) {
        this.q = s2;
        this.r = n2;
        this.s = n3;
        this.a(byArray);
    }

    public ap(byte[] byArray, short s2, int n2, int n3, long l2, byte by2) {
        this.q = s2;
        this.r = n2;
        this.s = n3;
        this.u = by2;
        this.I = l2;
        this.v = true;
        this.a(byArray);
    }

    public ap(short s2, int n2, int n3, byte[] byArray) {
        this.q = s2;
        this.m = (short)n2;
        this.n = (short)n3;
        this.a(byArray);
        this.w = true;
    }

    public ap(int n2) {
        this.q = n2;
    }

    public ap(int n2, int n3) {
        this.q = n2;
        try {
            DataInputStream dataInputStream = p.e("/x1/wp/e" + n2);
            DataInputStream dataInputStream2 = new DataInputStream(dataInputStream);
            byte[] byArray = new byte[dataInputStream2.available()];
            dataInputStream2.read(byArray);
            this.a(byArray);
            this.y = p.c("/wp/e" + n2 + ".png");
        }
        catch (Exception exception) {
            s.b("loi load pp " + exception.toString());
        }
        this.x = n3;
    }

    public boolean a() {
        if (this.J) {
            return true;
        }
        this.a(null);
        return false;
    }

    public void a(byte[] byArray) {
        try {
            Object object;
            if (byArray == null || byArray.length == 0) {
                object = (as)z.a("" + (this.q + au.a));
                if (object != null && ((as)object).a != null) {
                    byArray = ((as)object).a;
                    ((as)object).b = er.au;
                }
                if (object == null) {
                    object = new as((short)(this.q + au.a));
                    z.a("" + (this.q + au.a), object);
                    au.b((short)(this.q + au.a), this.t);
                    ((as)object).b = (int)(s.a() / 1000L);
                }
            }
            if (byArray != null && byArray.length > 0) {
                int n2;
                int n3;
                int n4;
                object = new DataInputStream(new ByteArrayInputStream(byArray));
                int n5 = ((DataInputStream)object).readByte();
                this.d = new cn[n5];
                for (n4 = 0; n4 < n5; ++n4) {
                    this.d[n4] = new cn(((DataInputStream)object).readUnsignedByte(), ((DataInputStream)object).readUnsignedByte(), ((DataInputStream)object).readUnsignedByte(), ((DataInputStream)object).readUnsignedByte(), ((DataInputStream)object).readUnsignedByte());
                }
                n4 = ((DataInputStream)object).readShort();
                for (n3 = 0; n3 < n4; ++n3) {
                    n2 = ((DataInputStream)object).readByte();
                    t t2 = new t();
                    t t3 = new t();
                    for (int i2 = 0; i2 < n2; ++i2) {
                        cg cg2 = new cg(((DataInputStream)object).readShort(), ((DataInputStream)object).readShort(), ((DataInputStream)object).readByte());
                        cg2.c = ((DataInputStream)object).readByte();
                        cg2.d = ((DataInputStream)object).readByte();
                        if (cg2.d == 0) {
                            t2.a(cg2);
                            continue;
                        }
                        t3.a(cg2);
                    }
                    this.b.a(new at(t2, t3));
                }
                n3 = (short)((DataInputStream)object).readUnsignedByte();
                this.f = new byte[n3];
                for (n2 = 0; n2 < n3; ++n2) {
                    this.f[n2] = (byte)((DataInputStream)object).readShort();
                }
                this.p = ((DataInputStream)object).readByte();
                n3 = ((DataInputStream)object).readByte();
                this.e[0] = new byte[n3];
                for (n2 = 0; n2 < n3; ++n2) {
                    this.e[0][n2] = ((DataInputStream)object).readByte();
                }
                n3 = ((DataInputStream)object).readByte();
                this.e[1] = new byte[n3];
                for (n2 = 0; n2 < n3; ++n2) {
                    this.e[1][n2] = ((DataInputStream)object).readByte();
                }
                n3 = ((DataInputStream)object).readByte();
                this.e[3] = new byte[n3];
                for (n2 = 0; n2 < n3; ++n2) {
                    this.e[3][n2] = ((DataInputStream)object).readByte();
                }
                this.J = true;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public static int[] a(int n2, int n3, int n4, int n5) {
        int n6 = n2;
        int n7 = n4;
        int n8 = n5;
        if (n6 == 0) {
            return new int[]{n3, n4, n5};
        }
        if (n3 == 0) {
            n6 = 2;
            n7 = n4;
            n8 = n5;
        } else if (n3 == 2) {
            n6 = 0;
            n7 = -n4;
        } else if (n3 == 1) {
            n6 = 3;
            n8 = -n5;
        } else if (n3 == 4) {
            n6 = 5;
            n7 = -n4;
            n8 = -n5;
        } else if (n3 == 7) {
            n6 = 2;
            n7 = n4;
            n8 = n5;
        } else if (n3 == 3) {
            n6 = 5;
            n8 = -n5;
            n7 = -n4;
        } else if (n3 == 6) {
            n6 = 0;
            n7 = -n4;
        } else if (n3 == 5) {
            n6 = 3;
            n8 = -n5;
        }
        return new int[]{n6, n7, n8};
    }

    public static int a(int n2, int n3, int n4) {
        switch (n2) {
            case 0: {
                return n3;
            }
            case 1: {
                return n3;
            }
            case 4: {
                return n4;
            }
            case 7: {
                return n4;
            }
            case 3: {
                return n3;
            }
            case 5: {
                return n4;
            }
            case 6: {
                return n4;
            }
            case 2: {
                return n3;
            }
        }
        return n3;
    }

    public static int b(int n2, int n3, int n4) {
        switch (n2) {
            case 0: {
                return n4;
            }
            case 1: {
                return n4;
            }
            case 4: {
                return n3;
            }
            case 7: {
                return n3;
            }
            case 3: {
                return n4;
            }
            case 5: {
                return n3;
            }
            case 6: {
                return n3;
            }
            case 2: {
                return n4;
            }
        }
        return n4;
    }

    public void a(n n2, int n3, int n4) {
        if (!this.a()) {
            return;
        }
        if (this.g < this.b.a()) {
            at at2 = (at)this.b.a(this.g);
            try {
                t t2 = at2.b;
                t2 = at2.c;
                for (int i2 = 0; i2 < t2.a(); ++i2) {
                    cg cg2 = (cg)t2.a(i2);
                    cn cn2 = this.d[cg2.e];
                    if (this.y == null) continue;
                    int n5 = cg2.a;
                    int n6 = cn2.d;
                    int n7 = cn2.e;
                    short s2 = cn2.b;
                    short s3 = cn2.c;
                    int[] nArray = ap.a(cg2.c, this.x, cg2.a, cg2.b);
                    n6 = ap.a(nArray[0], cn2.d, cn2.e);
                    n7 = ap.b(nArray[0], cn2.d, cn2.e);
                    int n8 = p.a(this.y.a);
                    int n9 = p.b(this.y.a);
                    if (s2 > n8) {
                        s2 = 0;
                    }
                    if (s3 > n9) {
                        s3 = 0;
                    }
                    if (s2 + n6 > n8) {
                        n6 = n8 - s2;
                    }
                    if (s3 + n7 > n9) {
                        n7 = n9 - s3;
                    }
                    n5 = nArray[1];
                    n2.a(this.y, s2, s3, n6, n7, nArray[0], n3 + n5 + this.r, n4 + nArray[2] + this.s, 0, false);
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public void b(n n2, int n3, int n4) {
        if (!this.a()) {
            return;
        }
        if (this.g < this.b.a()) {
            at at2 = (at)this.b.a(this.g);
            try {
                t t2 = at2.b;
                t2 = at2.c;
                for (int i2 = 0; i2 < t2.a(); ++i2) {
                    cg cg2 = (cg)t2.a(i2);
                    cn cn2 = this.d[cg2.e];
                    aw aw2 = au.a((short)(this.q + au.a), this.t);
                    if (aw2 == null || aw2.a == null) continue;
                    short s2 = cg2.a;
                    int n5 = cn2.d;
                    int n6 = cn2.e;
                    short s3 = cn2.b;
                    short s4 = cn2.c;
                    int n7 = p.a(aw2.a.a);
                    int n8 = p.b(aw2.a.a);
                    if (s3 > n7) {
                        s3 = 0;
                    }
                    if (s4 > n8) {
                        s4 = 0;
                    }
                    if (s3 + n5 > n7) {
                        n5 = n7 - s3;
                    }
                    if (s4 + n6 > n8) {
                        n6 = n8 - s4;
                    }
                    n2.a(aw2.a, s3, s4, n5, n6, cg2.c == 1 ? 2 : 0, n3 + s2 + this.r, n4 + cg2.b + this.s, 0, false);
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public void c(n n2, int n3, int n4) {
        if (!this.a()) {
            return;
        }
        if (this.g < this.b.a()) {
            at at2 = (at)this.b.a(this.g);
            try {
                t t2 = at2.b;
                for (int i2 = 0; i2 < t2.a(); ++i2) {
                    cg cg2 = (cg)t2.a(i2);
                    cn cn2 = this.d[cg2.e];
                    aw aw2 = au.a((short)(this.q + au.a), this.t);
                    if (this.y == null) continue;
                    int n5 = cg2.a;
                    int n6 = cn2.d;
                    int n7 = cn2.e;
                    short s2 = cn2.b;
                    short s3 = cn2.c;
                    int[] nArray = ap.a(cg2.c, this.x, cg2.a, cg2.b);
                    n6 = ap.a(nArray[0], cn2.d, cn2.e);
                    n7 = ap.b(nArray[0], cn2.d, cn2.e);
                    int n8 = p.a(this.y.a);
                    int n9 = p.b(this.y.a);
                    if (s2 > n8) {
                        s2 = 0;
                    }
                    if (s3 > n9) {
                        s3 = 0;
                    }
                    if (s2 + n6 > n8) {
                        n6 = n8 - s2;
                    }
                    if (s3 + n7 > n9) {
                        n7 = n9 - s3;
                    }
                    n5 = nArray[1];
                    n2.a(this.y, s2, s3, n6, n7, nArray[0], n3 + n5 + this.r, n4 + nArray[2] + this.s, 0, false);
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public void d(n n2, int n3, int n4) {
        if (!this.a()) {
            return;
        }
        if (this.g < this.b.a()) {
            at at2 = (at)this.b.a(this.g);
            try {
                t t2 = at2.b;
                for (int i2 = 0; i2 < t2.a(); ++i2) {
                    cg cg2 = (cg)t2.a(i2);
                    cn cn2 = this.d[cg2.e];
                    aw aw2 = au.a((short)(this.q + au.a), this.t);
                    if (aw2 == null || aw2.a == null) continue;
                    short s2 = cg2.a;
                    int n5 = cn2.d;
                    int n6 = cn2.e;
                    short s3 = cn2.b;
                    short s4 = cn2.c;
                    int n7 = p.a(aw2.a.a);
                    int n8 = p.b(aw2.a.a);
                    if (s3 > n7) {
                        s3 = 0;
                    }
                    if (s4 > n8) {
                        s4 = 0;
                    }
                    if (s3 + n5 > n7) {
                        n5 = n7 - s3;
                    }
                    if (s4 + n6 > n8) {
                        n6 = n8 - s4;
                    }
                    n2.a(aw2.a, s3, s4, n5, n6, cg2.c == 1 ? 2 : 0, n3 + s2 + this.r, n4 + cg2.b + this.s, 0, false);
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public void a(n n2, int n3, int n4, int n5, int n6) {
        if (!this.a()) {
            return;
        }
        if (n5 < this.b.a()) {
            at at2 = (at)this.b.a(n5);
            try {
                t t2 = at2.b;
                for (int i2 = 0; i2 < t2.a(); ++i2) {
                    int n7;
                    cg cg2 = (cg)t2.a(i2);
                    cn cn2 = this.d[cg2.e];
                    aw aw2 = au.a((short)(this.q + au.a), this.t);
                    if (aw2 == null || aw2.a == null) continue;
                    int n8 = cg2.a;
                    int n9 = cn2.d;
                    int n10 = cn2.e;
                    short s2 = cn2.b;
                    short s3 = cn2.c;
                    int n11 = p.a(aw2.a.a);
                    int n12 = p.b(aw2.a.a);
                    if (s2 > n11) {
                        s2 = 0;
                    }
                    if (s3 > n12) {
                        s3 = 0;
                    }
                    if (s2 + n9 > n11) {
                        n9 = n11 - s2;
                    }
                    if (s3 + n10 > n12) {
                        n10 = n12 - s3;
                    }
                    int n13 = n7 = cg2.c == 1 ? 2 : 0;
                    if (n6 == 2 || n6 == 6) {
                        n7 = n7 == 2 ? 0 : 2;
                        n8 = -(n8 + n9);
                    }
                    n2.a(aw2.a, s2, s3, n9, n10, n7, n3 + n8 + this.r, n4 + cg2.b + this.s, 0, false);
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public void b(n n2, int n3, int n4, int n5, int n6) {
        if (!this.a()) {
            return;
        }
        if (n5 < this.b.a()) {
            at at2 = (at)this.b.a(n5);
            try {
                t t2 = at2.b;
                for (int i2 = 0; i2 < t2.a(); ++i2) {
                    int n7;
                    cg cg2 = (cg)t2.a(i2);
                    cn cn2 = this.d[cg2.e];
                    aw aw2 = au.a((short)(this.q + au.a), this.t);
                    if (aw2 == null || aw2.a == null) continue;
                    int n8 = cg2.a;
                    int n9 = cn2.d;
                    int n10 = cn2.e;
                    short s2 = cn2.b;
                    short s3 = cn2.c;
                    int n11 = p.a(aw2.a.a);
                    int n12 = p.b(aw2.a.a);
                    if (s2 > n11) {
                        s2 = 0;
                    }
                    if (s3 > n12) {
                        s3 = 0;
                    }
                    if (s2 + n9 > n11) {
                        n9 = n11 - s2;
                    }
                    if (s3 + n10 > n12) {
                        n10 = n12 - s3;
                    }
                    int n13 = n7 = cg2.c == 1 ? 2 : 0;
                    if (n6 == 2 || n6 == 6) {
                        n7 = n7 == 2 ? 0 : 2;
                        n8 = -(n8 + n9);
                    }
                    n2.a(aw2.a, s2, s3, n9, n10, n7, n3 + n8 + this.r, n4 + cg2.b + this.s, 0, false);
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public void c(n n2, int n3, int n4, int n5, int n6) {
        if (!this.a()) {
            return;
        }
        if (n5 < this.b.a()) {
            at at2 = (at)this.b.a(n5);
            try {
                t t2 = at2.b;
                for (int i2 = 0; i2 < t2.a(); ++i2) {
                    int n7;
                    cg cg2 = (cg)t2.a(i2);
                    cn cn2 = this.d[cg2.e];
                    aw aw2 = au.a((short)(this.q + au.a), this.t);
                    if (aw2 == null || aw2.a == null) continue;
                    int n8 = cg2.a;
                    int n9 = cn2.d;
                    int n10 = cn2.e;
                    short s2 = cn2.b;
                    short s3 = cn2.c;
                    int n11 = p.a(aw2.a.a);
                    int n12 = p.b(aw2.a.a);
                    if (s2 > n11) {
                        s2 = 0;
                    }
                    if (s3 > n12) {
                        s3 = 0;
                    }
                    if (s2 + n9 > n11) {
                        n9 = n11 - s2;
                    }
                    if (s3 + n10 > n12) {
                        n10 = n12 - s3;
                    }
                    int n13 = n7 = cg2.c == 1 ? 2 : 0;
                    if (n6 == 2 || n6 == 6) {
                        n7 = n7 == 2 ? 0 : 2;
                        n8 = -(n8 + n9);
                    }
                    n2.a(aw2.a, s2, s3, n9, n10, n7, n3 + n8 + this.r, n4 + cg2.b + this.s, 0, false);
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public void d(n n2, int n3, int n4, int n5, int n6) {
        if (!this.a()) {
            return;
        }
        if (n5 < this.b.a()) {
            at at2 = (at)this.b.a(n5);
            try {
                t t2 = at2.b;
                for (int i2 = 0; i2 < t2.a(); ++i2) {
                    int n7;
                    cg cg2 = (cg)t2.a(i2);
                    cn cn2 = this.d[cg2.e];
                    aw aw2 = au.a((short)(this.q + au.a), this.t);
                    if (aw2 == null || aw2.a == null) continue;
                    int n8 = cg2.a;
                    int n9 = cn2.d;
                    int n10 = cn2.e;
                    short s2 = cn2.b;
                    short s3 = cn2.c;
                    int n11 = p.a(aw2.a.a);
                    int n12 = p.b(aw2.a.a);
                    if (s2 > n11) {
                        s2 = 0;
                    }
                    if (s3 > n12) {
                        s3 = 0;
                    }
                    if (s2 + n9 > n11) {
                        n9 = n11 - s2;
                    }
                    if (s3 + n10 > n12) {
                        n10 = n12 - s3;
                    }
                    int n13 = n7 = cg2.c == 1 ? 2 : 0;
                    if (n6 == 2 || n6 == 6) {
                        n7 = n7 == 2 ? 0 : 2;
                        n8 = -(n8 + n9);
                    }
                    n2.a(aw2.a, s2, s3, n9, n10, n7, n3 + n8 + this.r, n4 + cg2.b + this.s, 0, false);
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public void e(n n2, int n3, int n4, int n5, int n6) {
        if (!this.a()) {
            return;
        }
        if (n5 < this.b.a()) {
            at at2 = (at)this.b.a(n5);
            try {
                t t2 = at2.b;
                for (int i2 = 0; i2 < t2.a(); ++i2) {
                    int n7;
                    cg cg2 = (cg)t2.a(i2);
                    cn cn2 = this.d[cg2.e];
                    aw aw2 = au.a((short)(this.q + au.a), this.t);
                    if (aw2 == null || aw2.a == null) continue;
                    int n8 = cg2.a;
                    int n9 = cn2.d;
                    int n10 = cn2.e;
                    short s2 = cn2.b;
                    short s3 = cn2.c;
                    int n11 = p.a(aw2.a.a);
                    int n12 = p.b(aw2.a.a);
                    if (s2 > n11) {
                        s2 = 0;
                    }
                    if (s3 > n12) {
                        s3 = 0;
                    }
                    if (s2 + n9 > n11) {
                        n9 = n11 - s2;
                    }
                    if (s3 + n10 > n12) {
                        n10 = n12 - s3;
                    }
                    int n13 = n7 = cg2.c == 1 ? 2 : 0;
                    if (n6 == 2 || n6 == 6) {
                        n7 = n7 == 2 ? 0 : 2;
                        n8 = -(n8 + n9);
                    }
                    n2.a(aw2.a, s2, s3, n9, n10, n7, n3 + n8 + this.r, n4 + cg2.b + this.s, 0, false);
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public void f(n n2, int n3, int n4, int n5, int n6) {
        if (!this.a()) {
            return;
        }
        if (n5 < this.b.a()) {
            at at2 = (at)this.b.a(n5);
            try {
                t t2 = at2.b;
                for (int i2 = 0; i2 < t2.a(); ++i2) {
                    int n7;
                    cg cg2 = (cg)t2.a(i2);
                    cn cn2 = this.d[cg2.e];
                    aw aw2 = au.a((short)(this.q + au.a), this.t);
                    if (aw2 == null || aw2.a == null) continue;
                    int n8 = cg2.a;
                    int n9 = cn2.d;
                    int n10 = cn2.e;
                    short s2 = cn2.b;
                    short s3 = cn2.c;
                    int n11 = p.a(aw2.a.a);
                    int n12 = p.b(aw2.a.a);
                    if (s2 > n11) {
                        s2 = 0;
                    }
                    if (s3 > n12) {
                        s3 = 0;
                    }
                    if (s2 + n9 > n11) {
                        n9 = n11 - s2;
                    }
                    if (s3 + n10 > n12) {
                        n10 = n12 - s3;
                    }
                    int n13 = n7 = cg2.c == 1 ? 2 : 0;
                    if (n6 == 2 || n6 == 6) {
                        n7 = n7 == 2 ? 0 : 2;
                        n8 = -(n8 + n9);
                    }
                    n2.a(aw2.a, s2, s3, n9, n10, n7, n3 + n8 + this.r, n4 + cg2.b + this.s, 0, false);
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public void g(n n2, int n3, int n4, int n5, int n6) {
        if (!this.a()) {
            return;
        }
        if (n5 < this.b.a()) {
            at at2 = (at)this.b.a(n5);
            try {
                t t2 = at2.b;
                for (int i2 = 0; i2 < t2.a(); ++i2) {
                    int n7;
                    cg cg2 = (cg)t2.a(i2);
                    cn cn2 = this.d[cg2.e];
                    aw aw2 = au.a((short)(this.q + au.a), this.t);
                    if (aw2 == null || aw2.a == null) continue;
                    int n8 = cg2.a;
                    int n9 = cn2.d;
                    int n10 = cn2.e;
                    short s2 = cn2.b;
                    short s3 = cn2.c;
                    int n11 = p.a(aw2.a.a);
                    int n12 = p.b(aw2.a.a);
                    if (s2 > n11) {
                        s2 = 0;
                    }
                    if (s3 > n12) {
                        s3 = 0;
                    }
                    if (s2 + n9 > n11) {
                        n9 = n11 - s2;
                    }
                    if (s3 + n10 > n12) {
                        n10 = n12 - s3;
                    }
                    int n13 = n7 = cg2.c == 1 ? 2 : 0;
                    if (n6 == 2 || n6 == 6) {
                        n7 = n7 == 2 ? 0 : 2;
                        n8 = -(n8 + n9);
                    }
                    n2.a(aw2.a, s2, s3, n9, n10, n7, n3 + n8 + this.r, n4 + cg2.b + this.s, 0, false);
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public void h(n n2, int n3, int n4, int n5, int n6) {
        if (!this.a()) {
            return;
        }
        if (n5 < this.b.a()) {
            at at2 = (at)this.b.a(n5);
            try {
                t t2 = at2.b;
                for (int i2 = 0; i2 < t2.a(); ++i2) {
                    int n7;
                    cg cg2 = (cg)t2.a(i2);
                    cn cn2 = this.d[cg2.e];
                    aw aw2 = au.a((short)(this.q + au.a), this.t);
                    if (aw2 == null || aw2.a == null) continue;
                    int n8 = cg2.a;
                    int n9 = cn2.d;
                    int n10 = cn2.e;
                    short s2 = cn2.b;
                    short s3 = cn2.c;
                    int n11 = p.a(aw2.a.a);
                    int n12 = p.b(aw2.a.a);
                    if (s2 > n11) {
                        s2 = 0;
                    }
                    if (s3 > n12) {
                        s3 = 0;
                    }
                    if (s2 + n9 > n11) {
                        n9 = n11 - s2;
                    }
                    if (s3 + n10 > n12) {
                        n10 = n12 - s3;
                    }
                    int n13 = n7 = cg2.c == 1 ? 2 : 0;
                    if (n6 == 2 || n6 == 6) {
                        n7 = n7 == 2 ? 0 : 2;
                        n8 = -(n8 + n9);
                    }
                    n2.a(aw2.a, s2, s3, n9, n10, n7, n3 + n8 + this.r, n4 + cg2.b + this.s, 0, false);
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public void i(n n2, int n3, int n4, int n5, int n6) {
        if (!this.a()) {
            return;
        }
        if (n5 < this.b.a()) {
            at at2 = (at)this.b.a(n5);
            try {
                t t2 = at2.c;
                for (int i2 = 0; i2 < t2.a(); ++i2) {
                    int n7;
                    cg cg2 = (cg)t2.a(i2);
                    cn cn2 = this.d[cg2.e];
                    aw aw2 = au.a((short)(this.q + au.a), this.t);
                    if (aw2 == null || aw2.a == null) continue;
                    int n8 = cg2.a;
                    int n9 = cn2.d;
                    int n10 = cn2.e;
                    short s2 = cn2.b;
                    short s3 = cn2.c;
                    int n11 = p.a(aw2.a.a);
                    int n12 = p.b(aw2.a.a);
                    if (s2 > n11) {
                        s2 = 0;
                    }
                    if (s3 > n12) {
                        s3 = 0;
                    }
                    if (s2 + n9 > n11) {
                        n9 = n11 - s2;
                    }
                    if (s3 + n10 > n12) {
                        n10 = n12 - s3;
                    }
                    int n13 = n7 = cg2.c == 1 ? 2 : 0;
                    if (n6 == 2 || n6 == 6) {
                        n7 = n7 == 2 ? 0 : 2;
                        n8 = -(n8 + n9);
                    }
                    n2.a(aw2.a, s2, s3, n9, n10, n7, n3 + n8 + this.r, n4 + cg2.b + this.s, 0, false);
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public void j(n n2, int n3, int n4, int n5, int n6) {
        if (!this.a()) {
            return;
        }
        if (n5 < this.b.a()) {
            at at2 = (at)this.b.a(n5);
            try {
                t t2 = at2.c;
                for (int i2 = 0; i2 < t2.a(); ++i2) {
                    int n7;
                    cg cg2 = (cg)t2.a(i2);
                    cn cn2 = this.d[cg2.e];
                    aw aw2 = au.a((short)(this.q + au.a), this.t);
                    if (aw2 == null || aw2.a == null) continue;
                    int n8 = cg2.a;
                    int n9 = cn2.d;
                    int n10 = cn2.e;
                    short s2 = cn2.b;
                    short s3 = cn2.c;
                    int n11 = p.a(aw2.a.a);
                    int n12 = p.b(aw2.a.a);
                    if (s2 > n11) {
                        s2 = 0;
                    }
                    if (s3 > n12) {
                        s3 = 0;
                    }
                    if (s2 + n9 > n11) {
                        n9 = n11 - s2;
                    }
                    if (s3 + n10 > n12) {
                        n10 = n12 - s3;
                    }
                    int n13 = n7 = cg2.c == 1 ? 2 : 0;
                    if (n6 == 2 || n6 == 6) {
                        n7 = n7 == 2 ? 0 : 2;
                        n8 = -(n8 + n9);
                    }
                    n2.a(aw2.a, s2, s3, n9, n10, n7, n3 + n8 + this.r, n4 + cg2.b + this.s, 0, false);
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public void k(n n2, int n3, int n4, int n5, int n6) {
        if (!this.a()) {
            return;
        }
        if (n5 < this.b.a()) {
            at at2 = (at)this.b.a(n5);
            try {
                t t2 = at2.c;
                for (int i2 = 0; i2 < t2.a(); ++i2) {
                    int n7;
                    cg cg2 = (cg)t2.a(i2);
                    cn cn2 = this.d[cg2.e];
                    aw aw2 = au.a((short)(this.q + au.a), this.t);
                    if (aw2 == null || aw2.a == null) continue;
                    int n8 = cg2.a;
                    int n9 = cn2.d;
                    int n10 = cn2.e;
                    short s2 = cn2.b;
                    short s3 = cn2.c;
                    int n11 = p.a(aw2.a.a);
                    int n12 = p.b(aw2.a.a);
                    if (s2 > n11) {
                        s2 = 0;
                    }
                    if (s3 > n12) {
                        s3 = 0;
                    }
                    if (s2 + n9 > n11) {
                        n9 = n11 - s2;
                    }
                    if (s3 + n10 > n12) {
                        n10 = n12 - s3;
                    }
                    int n13 = n7 = cg2.c == 1 ? 2 : 0;
                    if (n6 == 2 || n6 == 6) {
                        n7 = n7 == 2 ? 0 : 2;
                        n8 = -(n8 + n9);
                    }
                    n2.a(aw2.a, s2, s3, n9, n10, n7, n3 + n8 + this.r, n4 + cg2.b + this.s, 0, false);
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public void l(n n2, int n3, int n4, int n5, int n6) {
        if (!this.a()) {
            return;
        }
        if (n5 < this.b.a()) {
            at at2 = (at)this.b.a(n5);
            try {
                t t2 = at2.c;
                for (int i2 = 0; i2 < t2.a(); ++i2) {
                    int n7;
                    cg cg2 = (cg)t2.a(i2);
                    cn cn2 = this.d[cg2.e];
                    aw aw2 = au.a((short)(this.q + au.a), this.t);
                    if (aw2 == null || aw2.a == null) continue;
                    int n8 = cg2.a;
                    int n9 = cn2.d;
                    int n10 = cn2.e;
                    short s2 = cn2.b;
                    short s3 = cn2.c;
                    int n11 = p.a(aw2.a.a);
                    int n12 = p.b(aw2.a.a);
                    if (s2 > n11) {
                        s2 = 0;
                    }
                    if (s3 > n12) {
                        s3 = 0;
                    }
                    if (s2 + n9 > n11) {
                        n9 = n11 - s2;
                    }
                    if (s3 + n10 > n12) {
                        n10 = n12 - s3;
                    }
                    int n13 = n7 = cg2.c == 1 ? 2 : 0;
                    if (n6 == 2 || n6 == 6) {
                        n7 = n7 == 2 ? 0 : 2;
                        n8 = -(n8 + n9);
                    }
                    n2.a(aw2.a, s2, s3, n9, n10, n7, n3 + n8 + this.r, n4 + cg2.b + this.s, 0, false);
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public void m(n n2, int n3, int n4, int n5, int n6) {
        if (!this.a()) {
            return;
        }
        if (n5 < this.b.a()) {
            at at2 = (at)this.b.a(n5);
            try {
                t t2 = at2.c;
                for (int i2 = 0; i2 < t2.a(); ++i2) {
                    int n7;
                    cg cg2 = (cg)t2.a(i2);
                    cn cn2 = this.d[cg2.e];
                    aw aw2 = au.a((short)(this.q + au.a), this.t);
                    if (aw2 == null || aw2.a == null) continue;
                    int n8 = cg2.a;
                    int n9 = cn2.d;
                    int n10 = cn2.e;
                    short s2 = cn2.b;
                    short s3 = cn2.c;
                    int n11 = p.a(aw2.a.a);
                    int n12 = p.b(aw2.a.a);
                    if (s2 > n11) {
                        s2 = 0;
                    }
                    if (s3 > n12) {
                        s3 = 0;
                    }
                    if (s2 + n9 > n11) {
                        n9 = n11 - s2;
                    }
                    if (s3 + n10 > n12) {
                        n10 = n12 - s3;
                    }
                    int n13 = n7 = cg2.c == 1 ? 2 : 0;
                    if (n6 == 2 || n6 == 6) {
                        n7 = n7 == 2 ? 0 : 2;
                        n8 = -(n8 + n9);
                    }
                    n2.a(aw2.a, s2, s3, n9, n10, n7, n3 + n8 + this.r, n4 + cg2.b + this.s, 0, false);
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public void n(n n2, int n3, int n4, int n5, int n6) {
        if (!this.a()) {
            return;
        }
        if (n5 < this.b.a()) {
            at at2 = (at)this.b.a(n5);
            try {
                t t2 = at2.c;
                for (int i2 = 0; i2 < t2.a(); ++i2) {
                    int n7;
                    cg cg2 = (cg)t2.a(i2);
                    cn cn2 = this.d[cg2.e];
                    aw aw2 = au.a((short)(this.q + au.a), this.t);
                    if (aw2 == null || aw2.a == null) continue;
                    int n8 = cg2.a;
                    int n9 = cn2.d;
                    int n10 = cn2.e;
                    short s2 = cn2.b;
                    short s3 = cn2.c;
                    int n11 = p.a(aw2.a.a);
                    int n12 = p.b(aw2.a.a);
                    if (s2 > n11) {
                        s2 = 0;
                    }
                    if (s3 > n12) {
                        s3 = 0;
                    }
                    if (s2 + n9 > n11) {
                        n9 = n11 - s2;
                    }
                    if (s3 + n10 > n12) {
                        n10 = n12 - s3;
                    }
                    int n13 = n7 = cg2.c == 1 ? 2 : 0;
                    if (n6 == 2 || n6 == 6) {
                        n7 = n7 == 2 ? 0 : 2;
                        n8 = -(n8 + n9);
                    }
                    n2.a(aw2.a, s2, s3, n9, n10, n7, n3 + n8 + this.r, n4 + cg2.b + this.s, 0, false);
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public void o(n n2, int n3, int n4, int n5, int n6) {
        if (!this.a()) {
            return;
        }
        if (n5 < this.b.a()) {
            at at2 = (at)this.b.a(n5);
            try {
                t t2 = at2.c;
                for (int i2 = 0; i2 < t2.a(); ++i2) {
                    int n7;
                    cg cg2 = (cg)t2.a(i2);
                    cn cn2 = this.d[cg2.e];
                    aw aw2 = au.a((short)(this.q + au.a), this.t);
                    if (aw2 == null || aw2.a == null) continue;
                    int n8 = cg2.a;
                    int n9 = cn2.d;
                    int n10 = cn2.e;
                    short s2 = cn2.b;
                    short s3 = cn2.c;
                    int n11 = p.a(aw2.a.a);
                    int n12 = p.b(aw2.a.a);
                    if (s2 > n11) {
                        s2 = 0;
                    }
                    if (s3 > n12) {
                        s3 = 0;
                    }
                    if (s2 + n9 > n11) {
                        n9 = n11 - s2;
                    }
                    if (s3 + n10 > n12) {
                        n10 = n12 - s3;
                    }
                    int n13 = n7 = cg2.c == 1 ? 2 : 0;
                    if (n6 == 2 || n6 == 6) {
                        n7 = n7 == 2 ? 0 : 2;
                        n8 = -(n8 + n9);
                    }
                    n2.a(aw2.a, s2, s3, n9, n10, n7, n3 + n8 + this.r, n4 + cg2.b + this.s, 0, false);
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public void p(n n2, int n3, int n4, int n5, int n6) {
        if (!this.a()) {
            return;
        }
        if (n5 < this.b.a()) {
            at at2 = (at)this.b.a(n5);
            try {
                t t2 = at2.c;
                for (int i2 = 0; i2 < t2.a(); ++i2) {
                    int n7;
                    cg cg2 = (cg)t2.a(i2);
                    cn cn2 = this.d[cg2.e];
                    aw aw2 = au.a((short)(this.q + au.a), this.t);
                    if (aw2 == null || aw2.a == null) continue;
                    int n8 = cg2.a;
                    int n9 = cn2.d;
                    int n10 = cn2.e;
                    short s2 = cn2.b;
                    short s3 = cn2.c;
                    int n11 = p.a(aw2.a.a);
                    int n12 = p.b(aw2.a.a);
                    if (s2 > n11) {
                        s2 = 0;
                    }
                    if (s3 > n12) {
                        s3 = 0;
                    }
                    if (s2 + n9 > n11) {
                        n9 = n11 - s2;
                    }
                    if (s3 + n10 > n12) {
                        n10 = n12 - s3;
                    }
                    int n13 = n7 = cg2.c == 1 ? 2 : 0;
                    if (n6 == 2 || n6 == 6) {
                        n7 = n7 == 2 ? 0 : 2;
                        n8 = -(n8 + n9);
                    }
                    n2.a(aw2.a, s2, s3, n9, n10, n7, n3 + n8 + this.r, n4 + cg2.b + this.s, 0, false);
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public boolean b() {
        return this.u == 1;
    }

    public boolean c() {
        return this.u == 2;
    }

    public boolean d() {
        return this.u == 17;
    }

    public void e() {
        if (!this.a()) {
            return;
        }
        this.h = (byte)((this.h + 1) % this.f.length);
        this.g = this.f[this.h];
    }

    public void f() {
        try {
            if (!this.a()) {
                return;
            }
            if (this.v && this.I - s.a() < 0L) {
                this.l = true;
            }
            this.h = (byte)(this.h + 1);
            if (this.h >= this.f.length) {
                if (this.w) {
                    this.l = true;
                }
                if (this.v) {
                    this.h = 0;
                }
                if (!this.v && s.a() - this.L > (long)(this.K * 1000)) {
                    this.h = 0;
                    this.L = s.a();
                    this.K = (byte)fa.d(1, 8);
                }
            }
            if (this.h > 0 && this.h < this.f.length) {
                this.g = this.f[this.h];
            }
        }
        catch (Exception exception) {
            s.b("loi update me day");
            exception.printStackTrace();
        }
    }

    public static void g() {
        Enumeration enumeration = z.c();
        while (enumeration.hasMoreElements()) {
            String string = (String)enumeration.nextElement();
            as as2 = (as)z.a(string);
            if ((er.au - as2.b) / 1000L <= 60L) continue;
            z.c(string);
        }
    }
}

