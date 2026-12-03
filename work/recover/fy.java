/*
 * Decompiled with CFR 0.152.
 */
public class fy
extends ga {
    bj a;
    bj b;
    int c;
    int d;
    int e;
    int f;
    t g;
    public byte h = (byte)-1;
    public byte i = 0;
    public static short j = 0;
    public static long k = 0L;
    public static long l;
    public static int m;

    public void a(bj bj2, t t2, int n2, byte by2) {
        if (t2 == null || t2.a() <= 0) {
            return;
        }
        if (n2 > ga.am[bj2.bK].length - 1) {
            return;
        }
        this.h = by2;
        this.a = bj2;
        cd cd2 = (cd)t2.a(0);
        this.b = bj.a(cd2.a, cd2.b);
        this.g = t2;
        if (this.a == null || this.a.db == 4 || this.b == null || this.b.db == 4) {
            bj2.cV = -1;
            bj2.do = -1;
            bj2.dp = null;
            return;
        }
        this.c = bj2.cQ == 9 ? ga.am[6][n2] : ga.am[bj2.bK][n2];
        this.f = n2;
        bj2.cV = n2;
        this.d = ga.ap[this.c];
        this.e = ga.aq[this.c];
        if (bj2.bK == 3) {
            this.d /= 2;
            this.e /= 2;
        }
        if (bj2 == cy.g) {
            this.a(ga.d(n2));
        } else {
            this.a(ga.ao[this.c]);
        }
    }

    public void a(t t2) {
        this.g = t2;
    }

    public void a(int n2) {
        int n3 = bj.c(this.a.bg, this.a.bh, this.b.bg, this.b.bh - this.b.bm / 4);
        if (n3 <= n2 || this.a.cQ == 9) {
            if (this.a != cy.g || this.e()) {
                this.a.bn = this.a.bg;
                this.a.bo = this.a.bh;
                this.a.bj = 0;
                this.a.bk = 0;
                if (this.a.cQ != 9) {
                    this.a.n();
                    this.a.dE.a(this.d);
                    this.a.cV = -1;
                    this.a.dc = this.c == 53 ? 1 : this.a(this.a, this.b);
                    this.d();
                }
            }
        } else {
            int n4;
            int n5;
            int n6;
            int n7 = fa.a(this.a.bg - this.b.bg, this.a.bh - this.b.bh);
            int n8 = 0;
            do {
                n5 = this.b.bg + fa.b(fa.e(n7 % 360)) * (n2 - 5) / 1000;
                n4 = this.b.bh + fa.a(fa.e(n7 % 360)) * (n2 - 5) / 1000;
                n6 = er.u.a(n5, n4);
                n7 += fa.h(90);
                if (++n8 <= 12) continue;
                n6 = 0;
                this.a.dl = null;
                er.c(fr.bc);
                this.a.cV = -1;
                this.a.do = -1;
                this.a.dp = null;
                this.a();
                return;
            } while (n6 == -1 || n6 == 1);
            if (this.a == cy.g) {
                this.a.bn = this.a.bg;
                this.a.bo = this.a.bh;
                cy.g.cG = 0;
                cy.g.cH = 0;
                this.a.dl = er.e.a(n5 / ge.C, n4 / ge.C, this.a.bg / ge.C, this.a.bh / ge.C, 12);
                cm.T = -1;
                cm.U = -1;
                if (this.a.dl == null) {
                    this.a.bn = n5;
                    this.a.bo = n4;
                    this.a.bv = n5;
                    this.a.bw = n4;
                    this.a.dl = null;
                } else if (this.a.dl.length > 12) {
                    this.a.dl = null;
                    er.c(fr.bc);
                    this.a();
                    this.a.cV = -1;
                    this.a.do = -1;
                    this.a.dp = null;
                } else {
                    this.a.bv = n5;
                    this.a.bw = n4;
                    cy.g.cG = this.a.bv;
                    cy.g.cH = this.a.bw;
                }
                this.a.de = 0;
            } else {
                this.a.bn = n5;
                this.a.bv = n5;
                this.a.bo = n4;
                this.a.bw = n4;
            }
            if (this.a.cQ == 1) {
                this.a.do = this.b.cP;
            } else {
                this.a.dp = this.g;
            }
        }
    }

    public void a() {
        if (this.a == cy.g && cm.p == 1 && cm.fX) {
            this.b.ea = true;
            this.a.bn = this.a.bg;
            this.a.bo = this.a.bh;
            this.a.cG = cm.X;
            this.a.cH = cm.Y;
            this.a.dl = er.e.a(this.a.cG / ge.C, this.a.cH / ge.C, this.a.bg / ge.C, this.a.bh / ge.C, 20);
            cm.T = -1;
            cm.U = -1;
            if (this.a.dl != null && this.a.dl.length > 20) {
                this.a.dl = null;
            }
        }
    }

    public void b() {
        if (this.a == null || this.b == null) {
            this.a.cV = -1;
            this.a.do = -1;
            this.a.dp = null;
            return;
        }
        if (this.a != cy.g || this.e()) {
            this.a.bn = this.a.bg;
            this.a.bo = this.a.bh;
            this.a.bj = 0;
            this.a.bk = 0;
            this.a.n();
            this.a.dE.a(this.d);
            this.a.cV = -1;
            this.a.dc = this.c == 53 ? 1 : this.a(this.a, this.b);
            this.d();
        }
    }

    public void c() {
        if (this.a == null || this.b == null) {
            this.a.cV = -1;
            this.a.do = -1;
            this.a.dp = null;
            return;
        }
        if (this.a.cQ == 9) {
            if (this.h > -1) {
                cy.a(ga.ar[this.c], this.a.cP, this.a.cQ, this.g, (byte)ga.an[this.h][this.f], 500);
                ch ch2 = (ch)this.a;
                ch2.b((byte)4);
            }
        } else if (this.a.dn == this.e) {
            if (this.a == cy.g) {
                gc gc2 = ga.e(this.f);
                long l2 = er.au - k;
                if (l2 > (long)j) {
                    j = gc2.k;
                    k = er.au;
                    this.h();
                }
            }
            if (this.h > -1) {
                cy.a(ga.ar[this.c], this.a.cP, this.a.cQ, this.g, (byte)ga.an[this.h][this.f], 1250);
            } else {
                cy.a(ga.ar[this.c], this.a.cP, this.a.cQ, this.g);
            }
        }
    }

    public void d() {
        if (this.a == cy.g) {
            cy.g.i(this.c, this.f);
        }
        switch (this.c) {
            case 23: 
            case 41: {
                cy.a(29, this.a.cP, this.a.cQ, this.g, 300, 0);
                break;
            }
            case 22: 
            case 36: 
            case 44: {
                cy.a(29, this.a.cP, this.a.cQ, this.g, 300, 3);
                break;
            }
            case 20: 
            case 46: {
                cy.a(29, this.a.cP, this.a.cQ, this.g, 300, 4);
                break;
            }
            case 18: 
            case 19: {
                cy.a(29, this.a.cP, this.a.cQ, this.g, 300, 1);
                break;
            }
            case 5: 
            case 21: {
                cy.a(29, this.a.cP, this.a.cQ, this.g, 400, 0);
                break;
            }
            case 27: 
            case 37: {
                cy.a(29, this.a.cP, this.a.cQ, this.g, 400, 3);
                break;
            }
            case 39: 
            case 51: {
                cy.a(29, this.a.cP, this.a.cQ, this.g, 400, 4);
                break;
            }
            case 24: 
            case 40: {
                cy.a(29, this.a.cP, this.a.cQ, this.g, 400, 1);
                break;
            }
            case 42: 
            case 43: {
                cy.a(29, this.a.cP, this.a.cQ, this.g, 600, 0);
                break;
            }
            case 14: 
            case 34: {
                cy.a(29, this.a.cP, this.a.cQ, this.g, 600, 3);
                break;
            }
            case 6: 
            case 47: 
            case 48: {
                cy.a(29, this.a.cP, this.a.cQ, this.g, 600, 4);
                break;
            }
            case 49: 
            case 50: {
                cy.a(29, this.a.cP, this.a.cQ, this.g, 400, 1);
                break;
            }
            case 52: {
                cy.a(29, this.a.cP, this.a.cQ, this.g, 600, 1);
                break;
            }
            case 53: {
                cy.a(30, this.a.cP, this.a.cQ, this.g, 600, 1);
                break;
            }
            case 56: 
            case 61: 
            case 62: 
            case 66: {
                cy.a(29, this.a.cP, this.a.cQ, this.g, 300, 4);
                break;
            }
            case 54: 
            case 58: 
            case 64: 
            case 68: {
                cy.a(29, this.a.cP, this.a.cQ, this.g, 600, 0);
                break;
            }
            case 55: 
            case 59: 
            case 65: 
            case 69: {
                cy.a(29, this.a.cP, this.a.cQ, this.g, 600, 3);
                break;
            }
            case 57: 
            case 60: 
            case 63: 
            case 67: {
                cy.a(29, this.a.cP, this.a.cQ, this.g, 400, 1);
                break;
            }
        }
    }

    public boolean e() {
        return true;
    }

    public boolean a(int n2, int n3, int n4, int n5) {
        short[] sArray = cy.b().a(n3 / ge.C, n5 / ge.C, n2 / ge.C, n4 / ge.C, 12);
        if (sArray == null) {
            int n6 = er.u.a(n3, n5);
            if (n6 != -1 && n6 != 1) {
                return this.b(n2, n3, n4, n5);
            }
            er.c(fr.bc);
            this.a();
            this.a.cV = -1;
            this.a.do = -1;
            this.a.dp = null;
            return false;
        }
        if (sArray.length > 12) {
            er.c(fr.bc);
            this.a();
            this.a.cV = -1;
            this.a.do = -1;
            this.a.dp = null;
            return false;
        }
        return true;
    }

    public boolean b(int n2, int n3, int n4, int n5) {
        int n6 = 0;
        int n7 = 0;
        int n8 = 0;
        int n9 = 0;
        int n10 = 0;
        int n11 = fa.f(n2 - n3);
        int n12 = fa.f(n4 - n5);
        if (n11 >= 4) {
            n6 = n2 > n3 ? -6 : 6;
        }
        if (n12 >= 4) {
            n7 = n4 > n5 ? -6 : 6;
        }
        n8 = n11 / 6;
        n9 = n12 / 6;
        n10 = n11 > n12 ? n8 : n9;
        for (int i2 = 0; i2 < n10; ++i2) {
            int n13;
            if (i2 < n8) {
                n2 += n6;
            }
            if (i2 < n9) {
                n4 += n7;
            }
            if ((n13 = er.u.a(n2, n4)) != 1 && n13 != -1) continue;
            er.c(fr.bc);
            this.a();
            this.a.cV = -1;
            this.a.do = -1;
            return false;
        }
        return true;
    }

    public static void f() {
        l = System.currentTimeMillis();
    }

    public static boolean g() {
        long l2 = System.currentTimeMillis();
        long l3 = l2 - l;
        return l3 > (long)m;
    }

    public void h() {
        t t2;
        this.g = t2 = cy.g.a(this.f, this.b);
        if (this.h > -1) {
            this.b(t2);
        } else if (this.b.cQ == 1) {
            gr.a().a(t2, (byte)this.f);
        } else if (this.b.cQ == 0) {
            gr.a().b(t2, (byte)this.f);
        }
    }

    public void b(t t2) {
        gr.a().a((byte)this.f, this.b.cQ, t2);
    }

    public boolean b(int n2) {
        for (int i2 = 0; i2 < this.a.dD.a(); ++i2) {
            bb bb2 = (bb)this.a.dD.a(i2);
            if (bb2.m != n2) continue;
            return false;
        }
        return true;
    }

    static {
        m = 600;
    }
}

