/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class ge {
    public static final int a = -1;
    public static final int b = 0;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 0;
    public static final int f = 1;
    public static final int g = 2;
    public static final int h = 3;
    public static t i = new t("LoadMap vecMapItem");
    public static t j = new t("LoadMap vecPointChange");
    public static t k = new t("LoadMap mItemMap");
    public static int[] l = new int[]{5, 4, 1, 0};
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t = er.ae / C + 1;
    public int u = er.af / C + 1;
    public int v;
    public int w;
    public static byte x = 0;
    public static byte y = 0;
    public static byte z = 1;
    public static int A = -1;
    public String B = "";
    public static int C = 24;
    public int[] D;
    public int[] E;
    public static int[] F;
    public byte[][] G;
    public static p H;
    public static p I;
    public static p J;
    public static int K;
    public static byte L;
    public static byte M;
    public static byte N;
    public p O;
    public p P;
    public p Q;
    public static long R;
    int S;
    int T;
    int U;
    int V;
    public static t W;
    public static ex[] X;
    public int Y;
    public int Z;
    public int[] aa;
    public p ab;

    public ge() {
        this.c();
    }

    public void a() {
        this.t = er.ae / C + 1;
        this.u = er.af / C + 1;
        if (this.v <= 0 || this.w <= 0 || df.aW == null) {
            return;
        }
        this.q = this.v - er.ae;
        this.r = this.w - er.af;
        ge.a(df.aW, this.q, this.r);
    }

    private static void a(fw fw2, int n2, int n3) {
        int n4 = fw2.b;
        int n5 = fw2.c;
        if (cy.g != null) {
            n4 = cy.g.bg - er.ag;
            n5 = cy.g.bh - er.ah;
        }
        fw2.a(n2, n3, n4, n5);
    }

    public boolean b() {
        return cy.ar;
    }

    public void c() {
        try {
            DataInputStream dataInputStream = p.e("/table_item");
            short s2 = dataInputStream.readShort();
            for (short s3 = 0; s3 < s2; s3 = (short)(s3 + 1)) {
                short s4 = dataInputStream.readShort();
                dataInputStream.readByte();
                short s5 = dataInputStream.readShort();
                short s6 = dataInputStream.readShort();
                int n2 = dataInputStream.readByte();
                int[][] nArray = s.a(n2, 2);
                for (int i2 = 0; i2 < n2; ++i2) {
                    nArray[i2][0] = dataInputStream.readByte();
                    nArray[i2][1] = dataInputStream.readByte();
                }
                i.a(new ex(s3, s4, s5, s6, nArray));
            }
        }
        catch (Exception exception) {
            s.b("loi load map 1");
            exception.printStackTrace();
        }
    }

    public static void a(byte[] byArray) {
        try {
            i.b();
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
            DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
            short s2 = dataInputStream.readShort();
            for (short s3 = 0; s3 < s2; s3 = (short)(s3 + 1)) {
                short s4 = dataInputStream.readShort();
                dataInputStream.readByte();
                short s5 = dataInputStream.readShort();
                short s6 = dataInputStream.readShort();
                int n2 = dataInputStream.readByte();
                int[][] nArray = s.a(n2, 2);
                for (int i2 = 0; i2 < n2; ++i2) {
                    nArray[i2][0] = dataInputStream.readByte();
                    nArray[i2][1] = dataInputStream.readByte();
                }
                i.a(new ex(s3, s4, s5, s6, nArray));
            }
        }
        catch (Exception exception) {
            s.c("loi load map 1");
        }
    }

    public void b(byte[] byArray) {
        try {
            Object object;
            W.b();
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
            DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
            this.o = dataInputStream.readByte();
            this.p = dataInputStream.readByte();
            byte by2 = dataInputStream.readByte();
            if (A != by2) {
                A = by2;
                H = null;
                I = null;
                J = null;
                H = p.c("/tile" + A + ".png");
                if (H == null || ge.H.a == null) {
                    H = ge.a((byte)100, (short)A);
                }
                if (H == null || ge.H.a == null) {
                    gr.a().e((short)(A + 10400));
                }
                if ((I = p.c("/tilewater" + A + ".png")) == null || ge.I.a == null) {
                    I = ge.a((byte)102, (short)A);
                }
                if (I == null || ge.I.a == null) {
                    gr.a().e((short)(A + 10500));
                }
                if ((J = p.c("/tile_small" + A + ".png")) == null || ge.J.a == null) {
                    J = ge.a((byte)101, (short)A);
                }
                if (J == null || ge.J.a == null) {
                    gr.a().e((short)(A + 10600));
                }
                DataInputStream dataInputStream2 = p.e("/tile_map_info_" + A);
                if (!s.i) {
                    this.T = ((InputStream)dataInputStream2).read();
                    this.S = ((InputStream)dataInputStream2).read();
                    if (ge.g()) {
                        if (A == 9) {
                            this.T = 127;
                            this.S = 19;
                            this.U = 19;
                            this.V = 26;
                        } else if (A == 10) {
                            this.T = 127;
                            this.S = 5;
                            this.U = 4;
                            this.V = 25;
                        } else if (A == 11) {
                            this.T = 127;
                            this.S = 21;
                            this.U = 20;
                            this.V = 37;
                        } else if (A == 12) {
                            this.T = 127;
                            this.S = 34;
                            this.U = 35;
                            this.V = 44;
                        } else if (A == 13) {
                            this.T = 0;
                            this.S = 47;
                            this.U = 0;
                            this.V = 0;
                        } else if (A == 14) {
                            this.T = 0;
                            this.S = 26;
                            this.U = 0;
                            this.V = 0;
                        } else if (A == 15) {
                            this.T = 0;
                            this.S = 9;
                            this.U = 0;
                            this.V = 0;
                        } else if (A == 16) {
                            this.T = 0;
                            this.S = 42;
                            this.U = 0;
                            this.V = 0;
                        }
                    }
                } else {
                    DataInputStream dataInputStream3 = new DataInputStream(dataInputStream2);
                    byte[] byArray2 = new byte[dataInputStream3.available()];
                    dataInputStream3.read(byArray2);
                    for (int i2 = 0; i2 < byArray2.length; ++i2) {
                        byArray2[i2] = (byte)(byArray2[i2] ^ 3);
                    }
                    object = new DataInputStream(new ByteArrayInputStream(byArray2));
                    this.T = ((FilterInputStream)object).read();
                    this.S = ((FilterInputStream)object).read();
                    if (ge.g()) {
                        if (A == 9) {
                            this.T = 127;
                            this.S = 19;
                            this.U = 19;
                            this.V = 26;
                        } else if (A == 10) {
                            this.T = 127;
                            this.S = 5;
                            this.U = 4;
                            this.V = 25;
                        } else if (A == 11) {
                            this.T = 127;
                            this.S = 21;
                            this.U = 20;
                            this.V = 37;
                        } else if (A == 12) {
                            this.T = 127;
                            this.S = 34;
                            this.U = 35;
                            this.V = 44;
                        } else if (A == 13) {
                            this.T = 0;
                            this.S = 47;
                            this.U = 0;
                            this.V = 0;
                        } else if (A == 14) {
                            this.T = 0;
                            this.S = 26;
                            this.U = 0;
                            this.V = 0;
                        } else if (A == 15) {
                            this.T = 0;
                            this.S = 9;
                            this.U = 0;
                            this.V = 0;
                        } else if (A == 16) {
                            this.T = 0;
                            this.S = 42;
                            this.U = 0;
                            this.V = 0;
                        }
                    }
                }
            }
            this.v = this.o * C;
            this.w = this.p * C;
            this.q = this.v - er.ae;
            this.r = this.w - er.af;
            df.aW.a(this.q, this.r, cy.g.bg - er.ag, cy.g.bh - er.ah);
            this.D = new int[this.o * this.p];
            this.E = new int[this.o * this.p];
            this.G = new byte[this.o][this.p];
            this.s = this.o * this.p;
            for (int i3 = 0; i3 < this.o * this.p; ++i3) {
                byte by3 = dataInputStream.readByte();
                this.D[i3] = by3;
                if (!ge.g()) {
                    if (by3 >= this.S || by3 == 0) {
                        this.E[i3] = 1;
                        continue;
                    }
                    if (by3 >= this.T) {
                        this.E[i3] = 2;
                        continue;
                    }
                    this.E[i3] = 0;
                    continue;
                }
                if (A == 9) {
                    if (by3 == 27 || by3 == 28 || by3 == 29 || by3 == 30 || by3 == 31) {
                        object = new co(by3 - 27, i3 % this.o * 24, i3 / this.o * 24);
                        W.a(object);
                    }
                } else if (A == 10) {
                    if (by3 == 18 || by3 == 19) {
                        object = new co(by3 - 18 + 5, i3 % this.o * 24, i3 / this.o * 24);
                        W.a(object);
                    }
                } else if (A == 11) {
                    if (by3 == 38 || by3 == 39) {
                        object = new co(by3 - 38 + 7, i3 % this.o * 24, i3 / this.o * 24);
                        W.a(object);
                    }
                } else if (A == 12 || A == 13 || A == 14) {
                    // empty if block
                }
                this.E[i3] = by3 >= this.S || by3 == 0 ? 1 : 0;
            }
            x = y;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            s.c("loi load map 2");
        }
    }

    public void c(byte[] byArray) {
        try {
            int n2;
            Object object;
            int n3;
            int n4;
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
            DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
            k.b();
            int n5 = dataInputStream.readShort();
            int n6 = 0;
            for (n4 = 0; n4 < n5; ++n4) {
                n3 = dataInputStream.readShort();
                ex ex2 = this.a(n3);
                if (ex2 == null) {
                    n3 = 85;
                    ex2 = this.a(n3);
                }
                object = new ew(ex2.D, ex2.E, ex2.F, ex2.G, ex2.M);
                short s2 = dataInputStream.readShort();
                n2 = dataInputStream.readShort();
                if (er.J && ex2.M.length <= 0) continue;
                this.a(s2, n2, ex2.M);
                ((ew)object).a(s2 * C, n2 * C);
                k.a(object);
                ++n6;
            }
            if (dataInputStream.available() > 0 && !er.J) {
                n4 = dataInputStream.readShort();
                for (n3 = 0; n3 < n4; ++n3) {
                    int n7 = dataInputStream.readByte();
                    object = "";
                    for (int i2 = 0; i2 < n7; ++i2) {
                        object = (String)object + (char)dataInputStream.readByte();
                    }
                    n7 = dataInputStream.readByte();
                    String string = "";
                    for (n2 = 0; n2 < n7; ++n2) {
                        string = string + (char)dataInputStream.readByte();
                    }
                    if (s.l) continue;
                    k.a(cy.a((String)object, string));
                }
            }
            fa.b(k);
        }
        catch (Exception exception) {
            s.b("loi load map 3");
            exception.printStackTrace();
        }
    }

    public void a(n n2) {
        try {
            int n3 = df.aW.b / C - 1;
            int n4 = df.aW.c / C - 1;
            if (n3 < 0) {
                n3 = 0;
            }
            if (n4 < 0) {
                n4 = 0;
            }
            int n5 = n3 + this.t + 2;
            int n6 = n4 + this.u + 2;
            if (n5 > this.o) {
                n5 = this.o;
            }
            if (n6 > this.p) {
                n6 = this.p;
            }
            for (int i2 = n3; i2 < n5; ++i2) {
                for (int i3 = n4; i3 < n6 && dc.d; ++i3) {
                    int n7 = this.D[i3 * this.o + i2] - 1;
                    if (!ge.g()) {
                        if (n7 >= this.T - 1 && n7 < this.S - 1 && (er.at % 14 < 7 && i2 % 2 == 0 || er.at % 14 > 7 && i2 % 2 != 0)) {
                            if (I == null || ge.I.a == null) continue;
                            n2.a(I, (n7 - (this.T - 1)) / 10 * C, (n7 - (this.T - 1)) % 10 * C, C, C, 0, i2 * C, i3 * C, 0, false);
                            continue;
                        }
                        if (n7 <= -1 || H == null || ge.H.a == null) continue;
                        n2.a(H, 0, n7 * C, C, C, 0, i2 * C, i3 * C, 0, false);
                        continue;
                    }
                    if (n7 >= this.U - 1 && n7 < this.V && (er.at % 14 < 7 && i2 % 2 == 0 || er.at % 14 > 7 && i2 % 2 != 0)) {
                        if (I == null || ge.I.a == null) continue;
                        n2.a(I, (n7 - (this.U - 1)) / 10 * C, (n7 - (this.U - 1)) % 10 * C, C, C, 0, i2 * C, i3 * C, 0, false);
                        continue;
                    }
                    if (n7 <= -1 || H == null || ge.H.a == null) continue;
                    n2.a(H, 0, n7 * C, C, C, 0, i2 * C, i3 * C, 0, false);
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void d() {
    }

    public int a(int n2, int n3) {
        int n4 = n3 / C * this.o + n2 / C;
        if (n4 > this.s || n2 < 0 || n2 >= this.q + er.ae || n3 < 0 || n3 >= this.r + er.af) {
            return 1;
        }
        return this.E[n4];
    }

    public int b(int n2, int n3) {
        return n3 / C * this.o + n2 / C;
    }

    public ex a(int n2) {
        for (int i2 = 0; i2 < i.a(); ++i2) {
            ex ex2 = (ex)i.a(i2);
            if (ex2.D != n2) continue;
            return ex2;
        }
        return null;
    }

    public void a(int n2, int n3, int[][] nArray) {
        try {
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                if (n2 + nArray[i2][0] < 0 || n2 + nArray[i2][0] >= this.o || n3 + nArray[i2][1] < 0 || n3 + nArray[i2][1] >= this.p) continue;
                this.E[(n3 + nArray[i2][1]) * this.o + (n2 + nArray[i2][0])] = 1;
            }
        }
        catch (Exception exception) {
            s.b("loi load map 4");
            exception.printStackTrace();
        }
    }

    public void a(int n2, int n3, int n4, int n5) {
        if (this.o == 0) {
            this.o = 1;
        }
        int n6 = this.b(n2, n3);
        for (int i2 = 0; i2 < n4; ++i2) {
            for (int i3 = 0; i3 < n5; ++i3) {
                if (n6 % this.o - n4 / 2 + i2 < 0 || n6 % this.o - n4 / 2 + i2 >= this.o || n6 / this.o - n5 / 2 + i3 < 0 || n6 / this.o - n5 / 2 >= this.p) continue;
                this.E[(n6 / this.o - n5 / 2 + i3) * this.o + (n6 % this.o - n4 / 2 + i2)] = 1;
            }
        }
    }

    public void b(int n2, int n3, int n4, int n5) {
        if (this.o == 0) {
            this.o = 1;
        }
        int n6 = this.b(n2, n3);
        for (int i2 = 0; i2 < n4; ++i2) {
            for (int i3 = 0; i3 < n5; ++i3) {
                if (n6 % this.o - n4 / 2 + i2 < 0 || n6 % this.o - n4 / 2 + i2 >= this.o || n6 / this.o - n5 / 2 + i3 < 0 || n6 / this.o - n5 / 2 >= this.p) continue;
                this.E[(n6 / this.o - n5 / 2 + i3) * this.o + (n6 % this.o + i2)] = 1;
            }
        }
    }

    public static byte e() {
        return (byte)(L + 1);
    }

    public static String f() {
        String string = "";
        long l2 = (cy.ai - s.a()) / 1000L;
        if (l2 <= 0L) {
            return "";
        }
        long l3 = l2 / 3600L;
        long l4 = l2 / 60L;
        long l5 = l2;
        string = l3 > 0L ? l3 + "h" + l2 % 3600L / 60L + "'" : (l4 > 0L ? l4 + "p" + l2 % 60L + "s" : l5 + "s");
        return cy.ah + "" + string;
    }

    public static p a(byte by2, short s2) {
        p p2 = new p();
        R = er.au;
        gr.a().a(by2, s2);
        return p2;
    }

    public static boolean g() {
        return A >= 9;
    }

    public static String a(long l2) {
        String string = "";
        long l3 = (l2 + 3600000L - s.a()) / 1000L;
        if (l3 <= 0L) {
            return "";
        }
        long l4 = l3 / 60L;
        long l5 = l3;
        string = l4 > 0L ? (l4 < 10L ? (l3 % 60L >= 0L && l3 % 60L < 10L ? "0" + l4 + ":" + "0" + l3 % 60L : "0" + l4 + ":" + l3 % 60L) : (l3 % 60L >= 0L && l3 % 60L < 10L ? l4 + ":" + "0" + l3 % 60L : l4 + ":" + l3 % 60L)) : (l5 < 10L ? "0" + l5 + "s" : l5 + "s");
        return string;
    }

    public static String b(long l2) {
        int n2 = (int)(l2 / 1000L) % 60;
        int n3 = (int)(l2 / 60000L % 60L);
        int n4 = (int)(l2 / 3600000L % 24L);
        if (n2 <= 0 && n4 <= 0 && n3 <= 0) {
            return "0h: 0': 0";
        }
        return n4 + "h: " + n3 + "': " + n2;
    }

    public static String a(long l2, int n2) {
        String string = "";
        long l3 = (l2 + (long)(n2 * 1000) - s.a()) / 1000L;
        if (l3 <= 0L) {
            return "";
        }
        long l4 = l3 / 60L;
        long l5 = l3;
        string = l4 > 0L ? (l4 < 10L ? (l3 % 60L >= 0L && l3 % 60L < 10L ? "0" + l4 + ":" + "0" + l3 % 60L : "0" + l4 + ":" + l3 % 60L) : (l3 % 60L >= 0L && l3 % 60L < 10L ? l4 + ":" + "0" + l3 % 60L : l4 + ":" + l3 % 60L)) : (l5 < 10L ? "0" + l5 + "s" : l5 + "s");
        return string;
    }

    public static String b(int n2) {
        int n3 = n2 % 60;
        int n4 = n2 / 60;
        int n5 = n4 % 60;
        int n6 = n4 / 60;
        if (n6 > 0) {
            return n6 + ":" + n5;
        }
        if (n5 > 0) {
            return n5 + ":" + n3;
        }
        if (n3 < 10) {
            return "0:" + n3;
        }
        return n3 + "";
    }

    static {
        K = 0;
        L = 0;
        M = (byte)10;
        N = 0;
        R = 0L;
        W = new t("LoadMap Thacnuoc");
        X = new ex[0];
    }
}

