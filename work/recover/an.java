/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;

public class an {
    public static o a = new o();
    public byte b;
    public short c;
    public long d = 0L;
    public long e = 0L;
    public int[][] f;
    public int[][] g;
    public int[][] h;
    public int[][] i;
    public int[][] j;
    public int[][] k;
    public byte[] l;
    public p m = null;
    int n;
    int o;
    int p;
    int q;
    int r;
    int s;
    public static final byte[][] t = new byte[][]{{0, 0, 1, 2, 3, 4}, {0, 0, 1, 2, 3, 4}, {0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0}, {0, 1, 0, 1, 0, 1}};

    public void a(byte[] byArray, int n2, int n3) {
        fd.a(byArray);
        this.m = fd.a(n3 + "");
        InputStream inputStream = fd.a.e(n3 + ".d");
        fd.a();
        this.p = fa.a(inputStream);
        this.q = fa.a(inputStream);
        this.r = fa.a(inputStream);
        this.s = fa.a(inputStream);
        this.n = fa.a(inputStream);
        this.o = fa.a(inputStream);
        try {
            for (int i2 = 0; i2 < 4; ++i2) {
                int n4;
                for (n4 = 0; n4 < this.f[i2].length; ++n4) {
                    this.f[i2][n4] = inputStream.read();
                    this.g[i2][n4] = inputStream.read();
                    this.h[i2][n4] = inputStream.read();
                    this.i[i2][n4] = inputStream.read();
                }
                for (n4 = 0; n4 < 6; ++n4) {
                    this.j[i2][n4] = fa.a(inputStream);
                    this.k[i2][n4] = fa.a(inputStream);
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
            s.b("loi CharPart 1");
        }
    }

    public void a(byte by2, short s2) {
        DataInputStream dataInputStream;
        Object object;
        if (s.n && this.e == 0L) {
            this.e = er.au;
            object = null;
            try {
                object = p.c("/c/" + fd.c[by2] + "/b" + s2 + "_" + fd.c[by2] + ".png");
            }
            catch (Exception exception) {
                object = null;
            }
            if (object != null && ((p)object).a != null) {
                dataInputStream = null;
                try {
                    dataInputStream = p.e("/c/" + fd.c[by2] + "/b" + s2 + "_" + fd.c[by2] + "_data");
                }
                catch (Exception exception) {
                    // empty catch block
                }
                if (dataInputStream != null) {
                    this.m = object;
                    fd.a();
                    try {
                        int n2;
                        int n3;
                        for (n3 = 0; n3 < 3; ++n3) {
                            for (n2 = 0; n2 < this.f[n3].length; ++n2) {
                                this.f[n3][n2] = ((InputStream)dataInputStream).read();
                                this.g[n3][n2] = ((InputStream)dataInputStream).read();
                                this.h[n3][n2] = ((InputStream)dataInputStream).read();
                                this.i[n3][n2] = ((InputStream)dataInputStream).read();
                            }
                        }
                        for (n3 = 0; n3 < 4; ++n3) {
                            for (n2 = 0; n2 < 6; ++n2) {
                                this.j[n3][n2] = fa.a(dataInputStream);
                                this.k[n3][n2] = fa.a(dataInputStream);
                            }
                        }
                    }
                    catch (Exception exception) {
                        s.b("loi ham char par" + exception.toString());
                        exception.printStackTrace();
                    }
                    return;
                }
            }
        }
        if ((object = (fk)a.a(by2 + "_" + s2)) == null) {
            this.d = er.au;
            object = new fk();
            a.a(by2 + "_" + s2, object);
            this.b(by2, s2);
        } else if (((fk)object).a != null) {
            this.m = ((fk)object).a;
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(((fk)object).g);
            dataInputStream = new DataInputStream(byteArrayInputStream);
            fd.a();
            try {
                int n4;
                int n5;
                for (n5 = 0; n5 < 3; ++n5) {
                    for (n4 = 0; n4 < this.f[n5].length; ++n4) {
                        this.f[n5][n4] = ((InputStream)dataInputStream).read();
                        this.g[n5][n4] = ((InputStream)dataInputStream).read();
                        this.h[n5][n4] = ((InputStream)dataInputStream).read();
                        this.i[n5][n4] = ((InputStream)dataInputStream).read();
                    }
                }
                for (n5 = 0; n5 < 4; ++n5) {
                    for (n4 = 0; n4 < 6; ++n4) {
                        this.j[n5][n4] = fa.a(dataInputStream);
                        this.k[n5][n4] = fa.a(dataInputStream);
                    }
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
                s.c("loi CharPart 3");
            }
            a.c(object);
        } else if ((er.au - this.d) / 1000L >= 15L) {
            this.b(by2, s2);
        }
    }

    public an(byte by2, short s2) {
        this.b = by2;
        this.c = s2;
        this.j = s.a(4, 6);
        this.k = s.a(4, 6);
        int n2 = 0;
        switch (by2) {
            case 0: 
            case 1: {
                n2 = 5;
                break;
            }
            case 2: 
            case 3: 
            case 4: 
            case 5: {
                n2 = 1;
                break;
            }
            case 6: {
                n2 = 2;
                break;
            }
        }
        this.f = s.a(4, n2);
        this.g = s.a(4, n2);
        this.h = s.a(4, n2);
        this.i = s.a(4, n2);
        this.a(by2, s2);
    }

    public void a(n n2, int n3, int n4, int n5, int n6) {
        try {
            if (this.b < 0) {
                return;
            }
            int n7 = n5;
            if (n7 > 2) {
                n7 = 2;
            }
            if (this.m != null && this.m.a != null) {
                int n8 = this.j[n5][n6];
                int n9 = this.k[n5][n6];
                if (n5 > 2) {
                    n8 = -this.j[n7][n6] - this.h[n7][t[this.b][n6]];
                    n9 = this.k[n7][n6];
                }
                n2.a(this.m, this.f[n7][t[this.b][n6]], this.g[n7][t[this.b][n6]], this.h[n7][t[this.b][n6]], this.i[n7][t[this.b][n6]], n5 > 2 ? 2 : 0, n3 + n8, n4 + n9, 0, true);
                this.d = er.au;
            } else {
                this.a(this.b, this.c);
            }
        }
        catch (Exception exception) {
            s.b("loi day ne " + this.c);
        }
    }

    public void b(n n2, int n3, int n4, int n5, int n6) {
        if (this.b < 0) {
            return;
        }
        int n7 = n5;
        if (n7 > 2) {
            n7 = 2;
        }
        if (this.m != null && this.m.a != null) {
            n2.a(this.m, this.f[n7][t[this.b][n6]], this.g[n7][t[this.b][n6]], this.h[n7][t[this.b][n6]], this.i[n7][t[this.b][n6]], n5 > 2 ? 2 : 0, n3 + this.j[n5][n6], n4 - this.i[n7][t[this.b][n6]] / 2, 0, true);
            this.d = er.au;
        } else {
            this.a(this.b, this.c);
            n2.a(ez.hi, 0, er.at % 12 * 16, 16, 16, 0, n3, n4, 3, true);
        }
    }

    public void a(n n2, short s2, short s3, int n3) {
        if (this.m != null && this.m.a != null) {
            n2.a(this.m, this.p, this.q, this.r, this.s, 0, s2 + this.n, s3 + this.o, 0, true);
        }
    }

    public void b(byte by2, short s2) {
        this.d = er.au;
        gr.a().a(by2, s2);
    }
}

