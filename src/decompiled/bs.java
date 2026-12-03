/*
 * Decompiled with CFR 0.152.
 */
public class bs
extends bi {
    int fJ = 0;
    boolean fK = false;
    static byte[] fL = new byte[]{0, 1, 2, 3, 4, 5, 5, 5, 5, 4, 3, 2, 1, 0};
    static byte[][] fM = new byte[][]{{0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, -1, -1, 0, 0, 1, 1}};
    int fN = 0;
    int fO;

    public bs(int n2, int n3, int n4, String string, int n5, int n6, int n7, int n8) {
        this.cQ = 1;
        this.dG = n4;
        this.cP = n2;
        this.y = n3;
        this.D = n5;
        this.E = n6;
        this.bg = n5;
        this.bh = n6;
        this.cX = string;
        this.bE = n7;
        this.bD = n7;
        this.bM = (short)n8;
        this.O = 1;
        this.dc = 0;
        this.T = 6;
        this.bm = -1;
        this.bl = -1;
        this.by = -2;
    }

    public void b(n n2) {
        if (!this.dH) {
            fj fj2 = cb.c((short)this.y);
            if (fj2.a != null) {
                if (this.bl < 0) {
                    if (this.y <= 92) {
                        this.bm = p.b(fj2.a.a) / this.T;
                        this.bl = p.a(fj2.a.a);
                    } else {
                        this.bm = p.b(fj2.a.a) / 3;
                        this.bl = p.a(fj2.a.a) / 2;
                    }
                }
                int n3 = 0;
                int n4 = fL[this.bi / 3] * this.bm;
                if (this.y > 92) {
                    n3 = fL[this.bi / 3] / 3 * this.bl;
                    n4 = fL[this.bi / 3] % 3 * this.bm;
                }
                if (this.fK) {
                    if (this.ch > this.fN) {
                        n2.a(fj2.a, n3, n4, this.bl, this.fO, 0, this.bg, this.bh - this.bm / 2, 33, false);
                        n2.a(fj2.a, n3, n4 + this.bm - this.fO, this.bl, this.fO, 0, this.bg, this.bh - this.bm / 2 + this.fO, 33, false);
                    }
                } else {
                    n2.a(fj2.a, n3, n4, this.bl, this.bm, 0, this.bg + fM[0][this.fJ / 3], this.bh + fM[1][this.fJ / 3], 33, false);
                }
            }
            if (this.db != 4 && !this.fK) {
                this.d(n2, 0);
            }
        }
    }

    public void h() {
        this.i();
        if (this.db != 4) {
            if (this.fK) {
                ++this.ch;
                this.fO += 2;
                if (this.fO >= (this.bm - 1) / 2) {
                    this.fK = false;
                    this.ch = 0;
                    this.fO = 10;
                }
            }
            ++this.bi;
            if (this.bi / 3 > fL.length - 1) {
                this.bi = 0;
            }
            ++this.fJ;
            if (this.fJ / 3 > fM[0].length - 1) {
                this.fJ = 0;
            }
        }
        super.h();
    }

    public void i() {
        if (this.db == 4) {
            if (fa.g(3) == 1) {
                if (fa.g(2) == 1) {
                    ge.K = 103;
                }
                int n2 = fa.d(1, 3);
                for (int i2 = 0; i2 < n2; ++i2) {
                    int n3 = fa.h(20);
                    int n4 = fa.h(30);
                    cy.a(36, this.bg + n3, this.bh + n4 - this.bm / 2);
                    if (fa.g(3) != 1) continue;
                    cy.a(9, this.bg + n3, this.bh + n4 - this.bm / 2);
                }
            }
            if (this.ec >= 0 && (er.au - this.be) / 1000L > (long)(this.ec - 1)) {
                this.g();
                this.fK = true;
                this.ch = 0;
                this.fO = 10;
                cy.a(81, this.bg, this.bh - 20, 200, (short)0, (byte)0);
                cy.a(39, this.bg, this.bh - this.bm / 2);
            }
        } else if (this.bD <= 0) {
            this.bD = 0;
            this.db = 4;
            this.ab();
            this.be = er.au;
        }
    }
}

