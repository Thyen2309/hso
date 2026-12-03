/*
 * Decompiled with CFR 0.152.
 */
public class ci
extends ch {
    public byte[] gI = new byte[]{0, 5, 5};
    public byte gJ = 0;
    int gK = 0;
    int gL = 0;
    int gM;
    int gN;

    public ci(bj bj2, short s2, byte by2, byte by3, byte by4) {
        super(s2, by2, by3, by4);
        this.gF = bj2;
        this.cQ = (byte)9;
        this.cP = bj2.cP;
        this.D = bj2.bg;
        this.E = bj2.bh;
        this.bg = bj2.bg;
        this.bh = bj2.bh;
        this.gw = bj2.bg;
        this.gx = bj2.bh;
        this.bl = -1;
        this.bm = -1;
        this.A = 48;
        this.dc = 0;
        this.bq = 4;
        this.db = 0;
        this.gs = 0;
        this.x = fa.d(200, 250);
        this.O = 0;
        this.B = 10;
        this.V = 0;
        this.gC = (short)50;
        this.gJ = by3 == 3 || by3 == 9 ? (byte)0 : (byte)6;
    }

    public ci(short s2, int n2, byte by2, byte by3, byte by4) {
        super(s2, by2, by3, by4);
        this.gF = null;
        this.cQ = (byte)9;
        this.cP = n2;
        int n3 = this.gl[fa.g((int)this.gl.length)].c;
        int n4 = this.gl[fa.g((int)this.gl.length)].d;
        this.D = n3;
        this.E = n4;
        this.bg = n3;
        this.bh = n4;
        this.gw = n3;
        this.gx = n4;
        this.bl = -1;
        this.bm = -1;
        this.A = 48;
        this.dc = 0;
        this.bq = 4;
        this.db = 0;
        this.gs = 0;
        this.x = fa.d(200, 250);
        this.O = 3;
        this.B = 10;
        this.V = 0;
        this.gC = (short)50;
        this.gJ = by3 == 3 || by3 == 9 ? (byte)0 : (byte)6;
    }

    protected void aH() {
        switch (this.gD) {
            case 2: {
                this.bq = 1;
                if (this.db == 1) {
                    if ((this.eY > this.x || bj.c(this.bg + this.bj, this.bh + this.bk, this.D, this.E) >= this.A) && this.gC >= 50) {
                        if (this.ac > 20 && !this.dt) {
                            this.eY = 0;
                            this.bj = 0;
                            this.bk = 0;
                            this.db = 0;
                            this.ac = 0;
                        }
                        if (this.ac <= 20) {
                            ++this.ac;
                        }
                    }
                } else if (this.db == 0) {
                    this.bj = 0;
                    this.bk = 0;
                    if (this.gC >= 0) {
                        this.gC = (short)(this.gC - 5);
                    }
                    if (er.at % 30 == 0) {
                        this.dc = fa.g(4);
                    }
                    if (this.eY > this.x && this.gC <= 0) {
                        this.eY = 0;
                        this.p(this.bq);
                        this.db = 1;
                    }
                }
                if (this.gF != null) {
                    if (this.gF.db == 1) {
                        if (bj.c(this.bg, this.bh, this.gy, this.gz) <= 40) break;
                        this.b((byte)1);
                        break;
                    }
                    if (this.gF.db != 0 || bj.c(this.bg, this.bh, this.gy, this.gz) <= this.A * 2) break;
                    this.b((byte)3);
                    break;
                }
                int n2 = bj.c(this.bg, this.bh, cy.g.bg, cy.g.bh);
                if (n2 >= 80 || n2 <= 40 || fa.g(6) != 0) break;
                this.b((byte)6);
                break;
            }
            case 1: {
                this.bq = 1;
                if (this.db == 1) {
                    if (this.eY > this.x || fa.g(16) == 0 || bj.c(this.bg + this.bj, this.bh + this.bk, this.D, this.E) >= this.A) {
                        this.eY = 0;
                        this.db = 0;
                        this.bj = 0;
                        this.bk = 0;
                    }
                } else if (this.db == 0) {
                    this.bj = 0;
                    this.bk = 0;
                    if (this.eY > this.x / 2 || fa.g(12) == 0) {
                        this.eY = 0;
                        this.db = 1;
                        this.dc = fa.g(4);
                        this.p(this.bq);
                    }
                }
                if (this.gF != null) {
                    if (this.gF.db == 1 && bj.c(this.bg, this.bh, this.gy, this.gz) > 40) {
                        this.b((byte)1);
                    }
                    if (this.gF.db != 0 || bj.c(this.bg, this.bh, this.gy, this.gz) <= this.A * 2) break;
                    this.b((byte)3);
                    break;
                }
                int n3 = bj.c(this.bg, this.bh, cy.g.bg, cy.g.bh);
                if (n3 >= 80 || n3 <= 40 || fa.g(6) != 0) break;
                this.b((byte)6);
                break;
            }
        }
    }

    public void b(n n2) {
        try {
            this.e(n2, this.bg, this.bh);
            this.c(n2);
            if (this.gs == 1 && (this.dc == 1 || this.dc == 0)) {
                this.dc = this.dd;
            }
            fj fj2 = cb.l(this.gr);
            if (fj2.a != null) {
                if (this.bl < 0) {
                    this.bm = p.b(fj2.a.a) / this.T;
                    this.bl = p.a(fj2.a.a) / 2;
                }
                n2.a(bj.dz, this.bg + this.gA, this.bh - this.gJ, 3, false);
                if (this.dt && this.gC <= 0) {
                    n2.a(fj2.a, this.gK, this.gL, this.bl, this.bm, this.dc > 2 ? 2 : 0, this.bg + this.gA, this.bh + this.bt + 8, 33, false);
                    n2.a(bj.dB, 0, (this.db != 0 ? 2 : 0) * 17 + er.at / 2 % 2 * 17, 28, 17, 0, this.bg + this.gA, this.bh + this.bt - 8, 3, false);
                } else {
                    n2.a(fj2.a, this.gK, this.gL, this.bl, this.bm, this.dc > 2 ? 2 : 0, this.bg + this.gA, this.bh - this.gC, 33, false);
                }
            }
            this.a(n2);
            this.f(n2, this.bg, this.bh);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    protected void aK() {
        this.bq = 12;
        if (this.Y != null && this.Y.a() > 0) {
            cd cd2 = (cd)this.Y.a(this.gv);
            bj bj2 = bj.a(cd2.a, cd2.b);
            if (bj2 == null || bj2.bD <= 0) {
                this.ds = false;
                this.b((byte)4);
                return;
            }
            this.bn = bj2.bg;
            this.bo = bj2.bh;
            this.U();
            if (bj.c(this.bg + this.bj, this.bh + this.bk, bj2.bg, bj2.bh) < 30) {
                if (this.gC >= 15) {
                    this.gC = (short)(this.gC - 15);
                }
                this.bi = 4;
                if (this.gC <= 15) {
                    this.aN();
                    this.b((byte)4);
                }
            } else if (this.gC <= 50) {
                this.gC = (short)(this.gC + 5);
            }
        }
    }

    public void h() {
        this.gM = this.db;
        if (this.gM > this.w.length - 1) {
            this.gM = 0;
        }
        if (this.bi > this.w[this.gM][this.dc > 2 ? 2 : this.dc].length - 1) {
            this.bi = 0;
        }
        this.gN = this.w[this.gM][this.dc > 2 ? 2 : this.dc][this.bi] / 3;
        this.gK = (this.gN > 1 ? 1 : this.gN) * this.bl;
        this.gN = this.w[this.gM][this.dc > 2 ? 2 : this.dc][this.bi];
        this.gL = this.gN % 3 * this.bm;
        if (this.gK == -1) {
            this.gK = 0;
        }
        if (this.gL == -1) {
            this.gL = 0;
        }
        if (this.gC <= 0) {
            this.gL = 0;
            this.gK = 0;
        }
        if ((this.bj < 0 && this.bk > 0 || this.bj > 0 && this.bk > 0) && this.gs == 0 && this.gC >= 30) {
            this.bi = 3;
            this.bj = this.bj < 0 ? -3 : 3;
            this.bk = this.bk < 0 ? -3 : 3;
        }
        super.h();
    }
}

