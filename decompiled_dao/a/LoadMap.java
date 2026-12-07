/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.MainScreen;
import a.ak;
import a.aq;
import a.bx;
import a.cE;
import a.cR;
import a.cT;
import a.dw;
import a.eg;
import a.fs;
import a.mVector;
import a.v;
import a.z;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class LoadMap {
    private static mVector y = new mVector("LoadMap vecMapItem");
    public static mVector a = new mVector("LoadMap vecPointChange");
    public static mVector b = new mVector("LoadMap mItemMap");
    public static int[] c;
    public int d;
    public int e;
    public int f;
    private int z;
    private int A;
    private int B;
    private int C = cT.W / l + 1;
    private int D = cT.X / l + 1;
    public int g;
    public int h;
    public static byte i;
    private static byte E;
    public static byte j;
    public static int k;
    public static int l;
    public int[] m;
    public int[] n;
    public static int[] o;
    public byte[][] p;
    public static aq q;
    public static aq r;
    public static aq s;
    public static int t;
    public static byte u;
    public static byte v;
    public static byte w;
    private int F;
    private int G;
    private int H;
    private int I;
    public static mVector x;

    static {
        int[] nArray = new int[4];
        nArray[0] = 5;
        nArray[1] = 4;
        nArray[2] = 1;
        c = nArray;
        i = 0;
        E = 0;
        j = 1;
        k = -1;
        l = 24;
        t = 0;
        u = 0;
        v = (byte)10;
        w = 0;
        x = new mVector("LoadMap Thacnuoc");
    }

    public LoadMap() {
        LoadMap.d();
    }

    public static boolean a() {
        return cR.aP;
    }

    private static void d() {
        try {
            DataInputStream dataInputStream = aq.b("/table_item");
            short s = dataInputStream.readShort();
            short s2 = 0;
            while (s2 < s) {
                short s3 = dataInputStream.readShort();
                dataInputStream.readByte();
                short s4 = dataInputStream.readShort();
                short s5 = dataInputStream.readShort();
                int n = dataInputStream.readByte();
                int[][] nArray = dw.a(n, 2);
                int n2 = 0;
                while (n2 < n) {
                    nArray[n2][0] = dataInputStream.readByte();
                    nArray[n2][1] = dataInputStream.readByte();
                    ++n2;
                }
                y.add(new z(s2, s3, s4, s5, nArray));
                s2 = (short)(s2 + 1);
            }
            return;
        }
        catch (Exception exception) {
            dw.a("loi load map 1");
            exception.printStackTrace();
            return;
        }
    }

    public static void a(byte[] object) {
        try {
            y.d();
            object = new ByteArrayInputStream((byte[])object);
            DataInputStream dataInputStream = new DataInputStream((InputStream)object);
            object = dataInputStream;
            short s = dataInputStream.readShort();
            short s2 = 0;
            while (s2 < s) {
                short s3 = ((DataInputStream)object).readShort();
                ((DataInputStream)object).readByte();
                short s4 = ((DataInputStream)object).readShort();
                short s5 = ((DataInputStream)object).readShort();
                int n = ((DataInputStream)object).readByte();
                int[][] nArray = dw.a(n, 2);
                int n2 = 0;
                while (n2 < n) {
                    nArray[n2][0] = ((DataInputStream)object).readByte();
                    nArray[n2][1] = ((DataInputStream)object).readByte();
                    ++n2;
                }
                y.add(new z(s2, s3, s4, s5, nArray));
                s2 = (short)(s2 + 1);
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final void b(byte[] object) {
        try {
            x.d();
            object = new ByteArrayInputStream((byte[])object);
            DataInputStream dataInputStream = new DataInputStream((InputStream)object);
            this.e = dataInputStream.readByte();
            this.f = dataInputStream.readByte();
            byte by2 = dataInputStream.readByte();
            if (k != by2) {
                k = by2;
                q = null;
                r = null;
                s = null;
                q = aq.a("/tile" + k + ".png");
                if (q == null || LoadMap.q.a == null) {
                    q = LoadMap.a((byte)100, (short)k);
                }
                if (q == null || LoadMap.q.a == null) {
                    cE.gI().d((short)(k + 10400));
                }
                if ((r = aq.a("/tilewater" + k + ".png")) == null || LoadMap.r.a == null) {
                    r = LoadMap.a((byte)102, (short)k);
                }
                if (r == null || LoadMap.r.a == null) {
                    cE.gI().d((short)(k + 10500));
                }
                if ((s = aq.a("/tile_small" + k + ".png")) == null || LoadMap.s.a == null) {
                    s = LoadMap.a((byte)101, (short)k);
                }
                if (s == null || LoadMap.s.a == null) {
                    cE.gI().d((short)(k + 10600));
                }
                DataInputStream dataInputStream2 = aq.b("/tile_map_info_" + k);
                this.G = ((InputStream)dataInputStream2).read();
                this.F = ((InputStream)dataInputStream2).read();
                if (LoadMap.e()) {
                    if (k == 9) {
                        this.G = 127;
                        this.F = 19;
                        this.H = 19;
                        this.I = 26;
                    } else if (k == 10) {
                        this.G = 127;
                        this.F = 5;
                        this.H = 4;
                        this.I = 25;
                    } else if (k == 11) {
                        this.G = 127;
                        this.F = 21;
                        this.H = 20;
                        this.I = 37;
                    } else if (k == 12) {
                        this.G = 127;
                        this.F = 34;
                        this.H = 35;
                        this.I = 44;
                    } else if (k == 13) {
                        this.G = 0;
                        this.F = 47;
                        this.H = 0;
                        this.I = 0;
                    } else if (k == 14) {
                        this.G = 0;
                        this.F = 26;
                        this.H = 0;
                        this.I = 0;
                    } else if (k == 15) {
                        this.G = 0;
                        this.F = 9;
                        this.H = 0;
                        this.I = 0;
                    } else if (k == 16) {
                        this.G = 0;
                        this.F = 42;
                        this.H = 0;
                        this.I = 0;
                    }
                }
            }
            this.g = this.e * l;
            this.h = this.f * l;
            this.z = this.g - cT.W;
            this.A = this.h - cT.X;
            MainScreen.d.a(this.z, this.A, cR.f.x - cT.Y, cR.f.y - cT.Z);
            this.m = new int[this.e * this.f];
            this.n = new int[this.e * this.f];
            this.p = new byte[this.e][this.f];
            this.B = this.e * this.f;
            int n = 0;
            while (n < this.e * this.f) {
                byte by3 = dataInputStream.readByte();
                this.m[n] = by3;
                if (!LoadMap.e()) {
                    this.n[n] = by3 >= this.F || by3 == 0 ? 1 : (by3 >= this.G ? 2 : 0);
                } else {
                    fs fs2;
                    if (k == 9) {
                        if (by3 == 27 || by3 == 28 || by3 == 29 || by3 == 30 || by3 == 31) {
                            fs2 = new fs(by3 - 27, n % this.e * 24, n / this.e * 24);
                            x.add(fs2);
                        }
                    } else if (k == 10) {
                        if (by3 == 18 || by3 == 19) {
                            fs2 = new fs(by3 - 18 + 5, n % this.e * 24, n / this.e * 24);
                            x.add(fs2);
                        }
                    } else if (k == 11 && (by3 == 38 || by3 == 39)) {
                        fs2 = new fs(by3 - 38 + 7, n % this.e * 24, n / this.e * 24);
                        x.add(fs2);
                    }
                    this.n[n] = by3 >= this.F || by3 == 0 ? 1 : 0;
                }
                ++n;
            }
            i = 0;
            return;
        }
        catch (IOException iOException) {
            object = iOException;
            iOException.printStackTrace();
            return;
        }
    }

    public final void c(byte[] object) {
        try {
            int n;
            int n2;
            Object object2;
            int n3;
            object = new ByteArrayInputStream((byte[])object);
            object = new DataInputStream((InputStream)object);
            b.d();
            int n4 = ((DataInputStream)object).readShort();
            int n5 = 0;
            while (n5 < n4) {
                n3 = ((DataInputStream)object).readShort();
                z z2 = LoadMap.b(n3);
                if (z2 == null) {
                    z2 = LoadMap.b(85);
                }
                object2 = new v(z2.d, z2.e, z2.f, z2.g, z2.m);
                n2 = ((DataInputStream)object).readShort();
                n = ((DataInputStream)object).readShort();
                if (!cT.B || z2.m.length > 0) {
                    this.a(n2, n, z2.m);
                    ((v)object2).a(n2 * l, n * l);
                    b.add(object2);
                }
                ++n5;
            }
            if (((FilterInputStream)object).available() > 0 && !cT.B) {
                n5 = ((DataInputStream)object).readShort();
                n3 = 0;
                while (n3 < n5) {
                    int n6 = ((DataInputStream)object).readByte();
                    object2 = "";
                    n2 = 0;
                    while (n2 < n6) {
                        object2 = String.valueOf(object2) + (char)((DataInputStream)object).readByte();
                        ++n2;
                    }
                    n6 = ((DataInputStream)object).readByte();
                    String string = "";
                    n = 0;
                    while (n < n6) {
                        string = String.valueOf(string) + (char)((DataInputStream)object).readByte();
                        ++n;
                    }
                    if (!dw.g) {
                        b.add(cR.a((String)object2, (String)string));
                    }
                    ++n3;
                }
            }
            ak.b(b);
            return;
        }
        catch (Exception exception) {
            dw.a("loi load map 3");
            exception.printStackTrace();
            return;
        }
    }

    public final void a(bx bx2) {
        try {
            int n = MainScreen.d.a / l - 1;
            int n2 = MainScreen.d.b / l - 1;
            if (n < 0) {
                n = 0;
            }
            if (n2 < 0) {
                n2 = 0;
            }
            int n3 = n + this.C + 2;
            int n4 = n2 + this.D + 2;
            if (n3 > this.e) {
                n3 = this.e;
            }
            if (n4 > this.f) {
                n4 = this.f;
            }
            while (n < n3) {
                int n5 = n2;
                while (n5 < n4) {
                    if (!eg.g) break;
                    int n6 = this.m[n5 * this.e + n] - 1;
                    if (!LoadMap.e()) {
                        if (n6 >= this.G - 1 && n6 < this.F - 1 && (cT.ai % 14 < 7 && n % 2 == 0 || cT.ai % 14 > 7 && n % 2 != 0)) {
                            if (r != null && LoadMap.r.a != null) {
                                bx2.a(r, (n6 - (this.G - 1)) / 10 * l, (n6 - (this.G - 1)) % 10 * l, l, l, 0, n * l, n5 * l, 0);
                            }
                        } else if (n6 > -1 && q != null && LoadMap.q.a != null) {
                            bx2.a(q, 0, n6 * l, l, l, 0, n * l, n5 * l, 0);
                        }
                    } else if (n6 >= this.H - 1 && n6 < this.I && (cT.ai % 14 < 7 && n % 2 == 0 || cT.ai % 14 > 7 && n % 2 != 0)) {
                        if (r != null && LoadMap.r.a != null) {
                            bx2.a(r, (n6 - (this.H - 1)) / 10 * l, (n6 - (this.H - 1)) % 10 * l, l, l, 0, n * l, n5 * l, 0);
                        }
                    } else if (n6 > -1 && q != null && LoadMap.q.a != null) {
                        bx2.a(q, 0, n6 * l, l, l, 0, n * l, n5 * l, 0);
                    }
                    ++n5;
                }
                ++n;
            }
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    public final int a(int n, int n2) {
        int n3 = n2 / l * this.e + n / l;
        if (n3 > this.B || n < 0 || n >= this.z + cT.W || n2 < 0 || n2 >= this.A + cT.X) {
            return 1;
        }
        return this.n[n3];
    }

    public final int b(int n, int n2) {
        return n2 / l * this.e + n / l;
    }

    private static z b(int n) {
        int n2 = 0;
        while (n2 < y.c()) {
            z z2 = (z)y.a(n2);
            if (z2.d == n) {
                return z2;
            }
            ++n2;
        }
        return null;
    }

    private void a(int n, int n2, int[][] nArray) {
        try {
            int n3 = 0;
            while (n3 < nArray.length) {
                if (n + nArray[n3][0] >= 0 && n + nArray[n3][0] < this.e && n2 + nArray[n3][1] >= 0 && n2 + nArray[n3][1] < this.f) {
                    this.n[(n2 + nArray[n3][1]) * this.e + (n + nArray[n3][0])] = 1;
                }
                ++n3;
            }
            return;
        }
        catch (Exception exception) {
            dw.a("loi load map 4");
            exception.printStackTrace();
            return;
        }
    }

    public final void a(int n, int n2, int n3, int n4) {
        if (this.e == 0) {
            this.e = 1;
        }
        n = this.b(n, n2);
        n2 = 0;
        while (n2 < n3) {
            int n5 = 0;
            while (n5 < n4) {
                if (n % this.e - n3 / 2 + n2 >= 0 && n % this.e - n3 / 2 + n2 < this.e && n / this.e - n4 / 2 + n5 >= 0 && n / this.e - n4 / 2 < this.f) {
                    this.n[(n / this.e - n4 / 2 + n5) * this.e + (n % this.e - n3 / 2 + n2)] = 1;
                }
                ++n5;
            }
            ++n2;
        }
    }

    public final void b(int n, int n2, int n3, int n4) {
        if (this.e == 0) {
            this.e = 1;
        }
        n = this.b(n, n2);
        n2 = 0;
        while (n2 < n3) {
            int n5 = 0;
            while (n5 < n4) {
                if (n % this.e - n3 / 2 + n2 >= 0 && n % this.e - n3 / 2 + n2 < this.e && n / this.e - n4 / 2 + n5 >= 0 && n / this.e - n4 / 2 < this.f) {
                    this.n[(n / this.e - n4 / 2 + n5) * this.e + (n % this.e + n2)] = 1;
                }
                ++n5;
            }
            ++n2;
        }
    }

    public static byte b() {
        return (byte)(u + 1);
    }

    public static String c() {
        String string = null;
        long l = (cR.T - dw.a()) / 1000L;
        if (l <= 0L) {
            return "";
        }
        long l2 = l / 3600L;
        long l3 = l / 60L;
        long l4 = l;
        string = l2 > 0L ? String.valueOf(l2) + "h" + l % 3600L / 60L + "'" : (l3 > 0L ? String.valueOf(l3) + "p" + l % 60L + "s" : String.valueOf(l4) + "s");
        return String.valueOf(cR.S) + string;
    }

    private static aq a(byte by2, short s) {
        aq aq2 = new aq();
        cE.gI().a(by2, s);
        return aq2;
    }

    private static boolean e() {
        return k >= 9;
    }

    public static String a(long l) {
        String string = null;
        long l2 = (l + 3600000L - dw.a()) / 1000L;
        if (l2 <= 0L) {
            return "";
        }
        long l3 = l2 / 60L;
        long l4 = l2;
        string = l3 > 0L ? (l3 < 10L ? (l2 % 60L >= 0L && l2 % 60L < 10L ? "0" + l3 + ":" + "0" + l2 % 60L : "0" + l3 + ":" + l2 % 60L) : (l2 % 60L >= 0L && l2 % 60L < 10L ? String.valueOf(l3) + ":" + "0" + l2 % 60L : String.valueOf(l3) + ":" + l2 % 60L)) : (l4 < 10L ? "0" + l4 + "s" : String.valueOf(l4) + "s");
        return string;
    }

    public static String b(long l) {
        int n = (int)(l / 1000L) % 60;
        int n2 = (int)(l / 60000L % 60L);
        int n3 = (int)(l / 3600000L % 24L);
        if (n <= 0 && n3 <= 0 && n2 <= 0) {
            return "0h: 0': 0";
        }
        return String.valueOf(n3) + "h: " + n2 + "': " + n;
    }

    public static String a(long l, int n) {
        String string = null;
        long l2 = (l + (long)(n * 1000) - dw.a()) / 1000L;
        if (l2 <= 0L) {
            return "";
        }
        long l3 = l2 / 60L;
        long l4 = l2;
        string = l3 > 0L ? (l3 < 10L ? (l2 % 60L >= 0L && l2 % 60L < 10L ? "0" + l3 + ":" + "0" + l2 % 60L : "0" + l3 + ":" + l2 % 60L) : (l2 % 60L >= 0L && l2 % 60L < 10L ? String.valueOf(l3) + ":" + "0" + l2 % 60L : String.valueOf(l3) + ":" + l2 % 60L)) : (l4 < 10L ? "0" + l4 + "s" : String.valueOf(l4) + "s");
        return string;
    }

    public static String a(int n) {
        int n2 = n % 60;
        int n3 = (n /= 60) % 60;
        if ((n /= 60) > 0) {
            return String.valueOf(n) + ":" + n3;
        }
        if (n3 > 0) {
            return String.valueOf(n3) + ":" + n2;
        }
        if (n2 < 10) {
            return "0:" + n2;
        }
        return String.valueOf(n2);
    }
}
