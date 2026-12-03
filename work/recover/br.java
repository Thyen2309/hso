/*
 * Decompiled with CFR 0.152.
 */
public class br
extends bi {
    p fJ;
    int fK = 0;
    static byte[][][] fL = new byte[][][]{new byte[][]{{0, 0, 1, 1, 2, 2}, {1, 1, 0, 0, 2, 2}, {2, 2, 0, 0, 1, 1}}, new byte[][]{{0, 0, 1, 1, 2, 2}, {1, 1, 0, 0, 2, 2}, {2, 2, 0, 0, 1, 1}}, new byte[][]{{2, 2, 2, 3, 3, 3}, {2, 2, 2, 3, 3, 3}, {2, 2, 2, 3, 3, 3}}, new byte[][]{{4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4}}, new byte[][]{{4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4}}};
    static byte[][][] fM = new byte[][][]{new byte[][]{{0, 0, 1, 1, 0, 0, 2, 2}, {1, 1, 0, 0, 2, 2, 0, 0}, {2, 2, 0, 0, 1, 1, 0, 0}}, new byte[][]{{0, 0, 1, 1, 0, 0, 2, 2}, {1, 1, 0, 0, 2, 2, 0, 0}, {2, 2, 0, 0, 1, 1, 0, 0}}, new byte[][]{{2, 2, 2, 2, 3, 3, 3, 3}, {2, 2, 2, 2, 3, 3, 3, 3}, {2, 2, 2, 2, 3, 3, 3, 3}}, new byte[][]{{4, 4, 4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4, 4, 4}}, new byte[][]{{4, 4, 4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4, 4, 4}}};
    static byte[][][] fN = new byte[][][]{new byte[][]{{0, 0, 1, 1, 2, 2}, {1, 1, 0, 0, 2, 2}, {2, 2, 0, 0, 1, 1}}, new byte[][]{{0, 0, 1, 1, 2, 2}, {1, 1, 0, 0, 2, 2}, {2, 2, 0, 0, 1, 1}}, new byte[][]{{2, 2, 2, 3, 3, 3}, {2, 2, 2, 3, 3, 3}, {2, 2, 2, 3, 3, 3}}, new byte[][]{{4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4}}, new byte[][]{{4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4}}};

    public br(int n2, int n3, int n4, String string, int n5, int n6, int n7, int n8) {
        this.dZ = 0;
        this.dG = n4;
        this.cQ = 1;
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
        this.dc = 0;
        this.O = 0;
        this.bm = -1;
        this.bl = -1;
        this.T = 5;
        this.bq = 3;
        this.A = 70;
        this.bx = 0;
        this.by = -2;
        this.x = fa.d(60, 85);
        this.B = 50;
        switch (n4) {
            case 5: 
            case 19: {
                this.w = fM;
                break;
            }
            case 3: {
                this.w = fL;
                break;
            }
            case 8: {
                this.w = fL;
                this.B = 80;
                break;
            }
            case 10: {
                this.w = fN;
            }
        }
        this.dw = s.a();
    }

    public void b(n n2) {
        if (!this.dH) {
            if (this.cT == 2 && bj.dC != null) {
                ez.a(n2, bj.dP, this.bg, this.bh - this.br - this.fK - this.bm - 20 - 30, 2);
                n2.a(bj.dC, this.bg, this.bh - this.br - this.J - this.bm - 20, 33, false);
            }
            this.e(n2, this.bg, this.bh);
            this.g(n2, this.bg, this.bh);
            this.c(n2);
            fj fj2 = cb.c((short)this.y);
            int n3 = this.db;
            if (n3 > this.w.length - 1) {
                n3 = 0;
            }
            if (this.bi > this.w[n3][this.dc > 2 ? 2 : this.dc].length - 1) {
                this.bi = 0;
            }
            n2.a(bj.dz, this.bg, this.bh - this.br - this.fK, 3, false);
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
                int n4 = 0;
                int n5 = this.w[n3][this.dc > 2 ? 2 : this.dc][this.bi] * this.bm;
                if (this.y > 92) {
                    n4 = this.w[n3][this.dc > 2 ? 2 : this.dc][this.bi] / 3 * this.bl;
                    n5 = this.w[n3][this.dc > 2 ? 2 : this.dc][this.bi] % 3 * this.bm;
                }
                n2.a(fj2.a, n4, n5, this.bl, this.bm, this.dc > 2 ? 2 : 0, this.bg, this.bh - 8 - this.br - this.J, 33, false);
                this.ew = true;
            } else {
                this.ew = false;
            }
            this.b(n2, this.bg - 1, this.bh - this.by - this.br + this.bt - this.bm - 20, 2);
            this.f(n2, this.bg, this.bh);
            this.a(n2);
            super.b(n2);
        }
    }

    public void h() {
        long l2;
        long l3;
        super.h();
        if (!this.du && (l3 = (l2 = s.a()) - this.dw) >= 5000L) {
            this.dw = l2;
            gr.a().c((short)this.cP);
        }
        this.Q();
        this.i();
        if (this.db == 4) {
            this.fK += 3;
            if (this.fK > 11) {
                this.fK = 11;
            }
        } else {
            this.fK = 0;
        }
        if (!this.N() || this.bX) {
            return;
        }
        this.b();
        if (this.db != 4 && this.db != 3 && this.db != 2) {
            if (this.ds && !this.dQ) {
                if (this.C > 0) {
                    if (!this.eg) {
                        this.d();
                    }
                } else if (!this.p()) {
                    this.e();
                }
            } else if (!this.eg) {
                this.c();
            }
        }
        int n2 = er.u.a(this.bg + this.bj, this.bh + this.bk);
        if (!this.eg) {
            this.d(this.O, n2);
        }
        if (this.cT == 2) {
            this.aF();
        }
    }

    public void aF() {
        if (bj.dC == null) {
            if (this.dM > 0) {
                --this.dM;
            }
            if (this.dM <= 0) {
                s.a("lay hinh capchar");
                gr.a().e((short)9999);
                this.dM = 120;
            }
        }
    }
}

