/*
 * Decompiled with CFR 0.152.
 */
public class gd {
    public int a = 0;
    public int b;
    boolean c = false;
    public static final byte d = 0;
    public static final byte e = 1;
    public static final byte f = 2;
    public static final byte g = 3;
    public static final byte h = 4;
    public static final byte i = 5;
    public static final byte j = 6;
    public static final byte k = 7;
    public static final byte l = 8;
    public static final byte m = 9;
    public static final byte n = 10;
    public static final byte o = 11;
    public static final byte p = 12;
    public static final byte q = 13;
    public static final byte r = 14;
    public static final byte s = 15;
    public static final byte t = 16;

    public void a(int n2) {
        this.a = n2;
        this.c = false;
        switch (this.a) {
            case 0: {
                this.b = 4;
                break;
            }
            case 1: {
                this.b = 6;
                break;
            }
            case 6: {
                this.b = 30;
                this.c = true;
                break;
            }
            case 2: {
                this.b = 12;
                break;
            }
            case 5: {
                this.b = 8;
                break;
            }
            case 10: {
                this.b = 22;
                this.c = true;
                break;
            }
            case 7: {
                this.b = 16;
                break;
            }
            case 8: {
                this.b = 10;
                break;
            }
            case 11: {
                this.b = 11;
                this.c = true;
                break;
            }
            case 16: {
                this.b = 6;
                this.c = true;
            }
        }
    }

    public void a(bj bj2) {
        switch (this.a) {
            case 3: {
                if (bj2.dn < 2) {
                    bj2.cv = 5;
                    bj2.fa = 4;
                    break;
                }
                bj2.q(1);
                bj2.fa = bj2.dn + 2;
                if (bj2.dn < 6) {
                    bj2.cv = 4;
                    break;
                }
                bj2.db = 0;
                bj2.cv = 0;
                bj2.bi = 0;
                bj2.fa = 0;
                break;
            }
            case 13: {
                if (bj2.dn < 12) {
                    bj2.cv = 5;
                    bj2.fa = 4;
                    break;
                }
                if (bj2.dn < 30) {
                    if (bj2.dn < 14) {
                        bj2.fa = bj2.dn - 8;
                        bj2.cv = 4;
                        break;
                    }
                    if (bj2.dn % 2 == 0) {
                        bj2.q(1);
                        bj2.fa = 4;
                        bj2.cv = 5;
                        break;
                    }
                    bj2.fa = 7;
                    bj2.cv = 4;
                    break;
                }
                bj2.db = 0;
                bj2.cv = 0;
                bj2.bi = 0;
                bj2.fa = 0;
                break;
            }
            case 15: {
                if (bj2.dn < 26) {
                    bj2.cv = 5;
                    bj2.fa = 4;
                    if (bj2.dn < 12) break;
                    bj2.q(1);
                    break;
                }
                if (bj2.dn < 30) {
                    bj2.fa = bj2.dn - 22;
                    bj2.cv = 4;
                    if (bj2.fa <= 7) break;
                    bj2.fa = 7;
                    break;
                }
                bj2.db = 0;
                bj2.cv = 0;
                bj2.bi = 0;
                bj2.fa = 0;
                break;
            }
            case 4: {
                if (bj2.dn < 4) {
                    bj2.cv = 4;
                    bj2.fa = 4;
                    break;
                }
                bj2.q(1);
                bj2.fa = bj2.dn;
                if (bj2.dn < 10) {
                    bj2.cv = 5;
                    break;
                }
                bj2.db = 0;
                bj2.cv = 0;
                bj2.bi = 0;
                bj2.fa = 0;
                break;
            }
            case 12: {
                if (bj2.dn < 30) break;
                bj2.db = 0;
                bj2.cv = 0;
                bj2.bi = 0;
                bj2.fa = 0;
                break;
            }
            case 14: {
                if (bj2.bK == 3) {
                    if (bj2.dn < 2) {
                        bj2.cv = 5;
                        bj2.fa = 4;
                        break;
                    }
                    bj2.q(1);
                    bj2.fa = bj2.dn + 2;
                    if (bj2.dn < 6) {
                        bj2.cv = 4;
                        break;
                    }
                    bj2.db = 0;
                    bj2.cv = 0;
                    bj2.bi = 0;
                    bj2.fa = 0;
                    break;
                }
                if (bj2.dn < 4) {
                    bj2.cv = 4;
                    bj2.fa = 4;
                    break;
                }
                bj2.q(1);
                bj2.fa = bj2.dn;
                if (bj2.dn < 8) {
                    bj2.cv = 5;
                    break;
                }
                bj2.db = 0;
                bj2.cv = 0;
                bj2.bi = 0;
                bj2.fa = 0;
                break;
            }
            case 9: {
                if (bj2.dn < 30) {
                    bj2.cv = 4;
                    if (bj2.bK == 3) {
                        bj2.cv = 5;
                    }
                    bj2.fa = 4;
                    break;
                }
                bj2.db = 0;
                bj2.cv = 0;
                bj2.bi = 0;
                bj2.fa = 0;
                break;
            }
            default: {
                if (bj2.dn < this.b) {
                    bj2.cv = 4;
                    if (this.c) {
                        bj2.cv = 5;
                    }
                    bj2.fa = 4;
                    if (bj2.fa <= 4) break;
                    bj2.fa = 4;
                    break;
                }
                bj2.q(1);
                bj2.fa = bj2.dn - (this.b - 4);
                if (bj2.dn < this.b + 4) {
                    bj2.cv = 5;
                    if (!this.c) break;
                    bj2.cv = 4;
                    break;
                }
                bj2.db = 0;
                bj2.cv = 0;
                bj2.bi = 0;
                bj2.fa = 0;
            }
        }
        ++bj2.dn;
    }
}

