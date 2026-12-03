/*
 * Decompiled with CFR 0.152.
 */
public class y {
    private byte h;
    private byte i;
    private byte j;
    private byte k;
    public int a;
    public byte b;
    private int l;
    private int m;
    public static final byte c = 0;
    public static final byte d = 1;
    public static final byte e = 2;
    private long n;
    private int o;
    private int p;
    private int q;
    public static byte[][] f = new byte[][]{{0, 1, 2, 3, 4, 3, 2, 1, 0, 1, 2, 3, 4, 3, 2, 1, 0, 1, 2, 3, 4, 3, 2, 1, 0, 1, 2, 3, 4}, {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3}, {0, 0, 1, 1, 2, 2, 1, 3, 3, 3, 0, 0, 1, 1, 2, 2, 1, 3, 3, 3}};
    int g;

    public y(byte by2, int n2) {
        this.a = n2;
        this.b = by2;
        this.n = s.a();
        switch (this.b) {
            case 0: {
                this.p = 5;
                this.q = -25;
                this.o = 1;
                break;
            }
            case 1: {
                this.p = 0;
                this.q = -12;
                this.o = 2;
                break;
            }
            case 2: {
                this.p = 5;
                this.q = 0;
                this.o = 3;
            }
        }
    }

    public void a(n n2, int n3, int n4) {
        p p2 = et.a(this.a);
        if (p2 != null && p2.a != null) {
            if (this.l == 0 || this.m == 0) {
                this.l = ac.bm[this.a][0];
                this.m = ac.bm[this.a][1];
            }
            if (this.n - s.a() < 0L) {
                switch (this.b) {
                    case 0: {
                        if (this.g == 0) {
                            n2.a(p2, 0, this.j * this.m, this.l, this.m, 0, n3 + this.p, n4 + this.q, 3, false);
                            break;
                        }
                        n2.a(p2, 0, this.k * this.m, this.l, this.m, 0, n3 - this.p, n4 + this.q, 3, false);
                        break;
                    }
                    case 1: {
                        n2.a(p2, 0, this.j * this.m, this.l, this.m, 0, n3 + this.p, n4 + this.q, 3, false);
                        break;
                    }
                    case 2: {
                        n2.a(p2, 0, this.j * this.m, this.l, this.m, 0, n3 + this.p, n4 + this.q, 3, false);
                        n2.a(p2, 0, this.k * this.m, this.l, this.m, 0, n3 - this.p, n4 + this.q, 3, false);
                    }
                }
            }
        }
    }

    public void a() {
        if (this.n - s.a() < 0L) {
            switch (this.b) {
                case 0: {
                    if (er.at % 2 == 0) {
                        this.h = (byte)(this.h + 1);
                    }
                    if (this.h > f[this.b].length - 1) {
                        this.h = 0;
                        this.o = fa.g(10);
                        this.n = (long)(this.o * 1000) + s.a();
                        this.g = this.o % 2 == 0 ? 0 : 1;
                    }
                    this.j = f[this.b][this.h];
                    if (er.at % 4 == 0) {
                        this.i = (byte)(this.i + 1);
                    }
                    if (this.i > f[this.b].length - 1) {
                        this.i = 0;
                    }
                    this.k = f[this.b][this.i];
                    break;
                }
                case 1: {
                    this.h = (byte)(this.h + 1);
                    if (this.h > f[this.b].length - 1) {
                        this.h = 0;
                        this.o = fa.g(10);
                        this.n = (long)(this.o * 1000) + s.a();
                    }
                    this.j = f[this.b][this.h];
                    break;
                }
                case 2: {
                    if (er.at % 2 == 0) {
                        this.h = (byte)(this.h + 1);
                    }
                    if (this.h > f[this.b].length - 1) {
                        this.h = 0;
                        this.o = fa.g(10);
                        this.n = (long)(this.o * 1000) + s.a();
                    }
                    this.j = f[this.b][this.h];
                    if (er.at % 3 == 0) {
                        this.i = (byte)(this.i + 1);
                    }
                    if (this.i > f[this.b].length - 1) {
                        this.i = 0;
                    }
                    this.k = f[this.b][this.i];
                }
            }
        }
    }
}

