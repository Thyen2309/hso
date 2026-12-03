/*
 * Decompiled with CFR 0.152.
 */
public class ab
extends ae {
    public static final byte a = 0;
    public static final byte b = 1;
    public static final byte c = 2;
    public static final byte d = 3;
    public static final byte e = 4;
    public static final byte f = 5;
    public static final byte g = 6;
    public static final byte h = 7;
    public static final byte i = 8;
    public static final byte j = 9;
    public static final byte k = 10;
    public static final byte l = 11;
    String m;
    int n;
    int o;
    m p;
    boolean q = false;

    public ab(String string, int n2, int n3, int n4) {
        this.q = false;
        this.m = string;
        this.cW = n2;
        this.cX = n3 + fa.h(5);
        this.n = n4;
        this.p = m.s;
        if (this.n < 0) {
            this.p = dx.c(-n4);
        } else {
            switch (n4) {
                case 1: {
                    this.p = m.C;
                    break;
                }
                case 2: 
                case 6: 
                case 7: 
                case 9: {
                    this.q = true;
                    break;
                }
                case 3: {
                    break;
                }
                case 4: {
                    break;
                }
                case 5: {
                    this.p = m.x;
                    break;
                }
                case 8: {
                    this.p = dx.b(n4);
                    break;
                }
                case 10: {
                    this.p = m.q;
                    break;
                }
                case 11: {
                    this.p = m.r;
                }
            }
        }
        if (this.q) {
            this.dg = -fa.d(11, 14);
            this.o = fa.d(20, 25);
        } else {
            this.dg = -fa.d(2, 4);
            this.o = fa.d(24, 32);
        }
    }

    public ab(String string, int n2, int n3, int n4, int n5) {
        this.m = string;
        this.cW = n2;
        this.cX = n3 + fa.h(5);
        this.n = n4;
        this.p = m.s;
        this.dg = -fa.d(11, 14);
        this.q = true;
        this.o = fa.d(20, 25);
        if (this.n < 0) {
            this.p = dx.c(-n5);
        } else {
            switch (n4) {
                case 8: {
                    this.p = dx.b(n5);
                }
            }
        }
    }

    public void a(n n2) {
        switch (this.n) {
            case 2: {
                ez.a(n2, this.m, this.cW, this.cX, 2);
                break;
            }
            case 6: {
                ez.a(n2, this.m, this.cW, this.cX, 2, (byte)4);
                break;
            }
            case 7: {
                ez.a(n2, this.m, this.cW, this.cX, 2, (byte)2);
                break;
            }
            case 4: {
                ez.a(n2, this.m, this.cW, this.cX, 2, (byte)1);
                break;
            }
            case 3: {
                ez.a(n2, this.m, this.cW, this.cX, 2, (byte)5);
                break;
            }
            case 1: 
            case 5: {
                this.p.a(n2, this.m, this.cW, this.cX, 2, false);
                break;
            }
            case 9: {
                ez.a(n2, this.m, this.cW, this.cX, 2, (byte)6);
                break;
            }
            default: {
                this.p.a(n2, this.m, this.cW, this.cX, 2, false);
            }
        }
    }

    public void d() {
        ++this.da;
        if (this.q) {
            ++this.dg;
        }
        super.d();
        if (this.da >= this.o) {
            this.dt = true;
        }
    }
}

