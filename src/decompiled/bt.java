/*
 * Decompiled with CFR 0.152.
 */
public class bt
extends bi {
    static byte[][][] fJ = new byte[][][]{new byte[][]{{0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0}}, new byte[][]{{0, 0, 1, 1, 0, 0, 2, 2}, {1, 1, 0, 0, 2, 2, 0, 0}, {2, 2, 0, 0, 1, 1, 0, 0}}, new byte[][]{{2, 2, 2, 3, 3, 3}, {2, 2, 2, 3, 3, 3}, {2, 2, 2, 3, 3, 3}}, new byte[][]{{4, 4, 4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4, 4, 4}}, new byte[][]{{4, 4, 4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4, 4, 4}}};
    static byte[][][] fK = new byte[][][]{new byte[][]{{0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0}}, new byte[][]{{0, 0, 1, 1, 2, 2}, {1, 1, 0, 0, 2, 2}, {2, 2, 0, 0, 1, 1}}, new byte[][]{{2, 2, 2, 3, 3, 3}, {2, 2, 2, 3, 3, 3}, {2, 2, 2, 3, 3, 3}}, new byte[][]{{4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4}}, new byte[][]{{4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4}}};
    static byte[][][] fL = new byte[][][]{new byte[][]{{0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0}}, new byte[][]{{1, 1, 1, 0, 0, 0}, {1, 1, 1, 0, 0, 0}, {1, 1, 1, 0, 0, 0}}, new byte[][]{{2, 2, 2, 3, 3, 3}, {2, 2, 2, 3, 3, 3}, {2, 2, 2, 3, 3, 3}}, new byte[][]{{4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4}}, new byte[][]{{4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4}}};
    static byte[][][] fM = new byte[][][]{new byte[][]{{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}}, new byte[][]{{0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2}, {1, 1, 1, 1, 0, 0, 0, 0, 2, 2, 2, 2}, {2, 2, 2, 2, 0, 0, 0, 0, 1, 1, 1, 1}}, new byte[][]{{2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3}, {2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3}, {2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3}}, new byte[][]{{4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}}, new byte[][]{{4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}}};
    static byte[][][] fN = new byte[][][]{new byte[][]{{4, 4, 4, 4, 5, 5, 5, 5, 4, 4, 4, 4}, {4, 4, 4, 4, 5, 5, 5, 5, 4, 4, 4, 4}, {4, 4, 4, 4, 5, 5, 5, 5, 4, 4, 4, 4}}, new byte[][]{{0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3}, {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3}, {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3}}, new byte[][]{{4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}}, new byte[][]{{4, 4, 4, 4, 5, 5, 5, 5, 4, 4, 4, 4}, {4, 4, 4, 4, 5, 5, 5, 5, 4, 4, 4, 4}, {4, 4, 4, 4, 5, 5, 5, 5, 4, 4, 4, 4}}, new byte[][]{{4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}}};

    public boolean ai() {
        return this.dG == 12;
    }

    public boolean aF() {
        return this.dG == 16;
    }

    public boolean aj() {
        return this.dG == 13;
    }

    public bt(int n2, int n3, int n4, String string, int n5, int n6, int n7, int n8) {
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
        this.T = 5;
        this.bm = -1;
        this.bl = -1;
        this.bq = 3;
        this.A = 60;
        this.x = fa.d(50, 70);
        this.B = 50;
        this.bx = 0;
        this.by = -2;
        switch (n4) {
            case 0: {
                if (!this.t(this.y)) {
                    this.w = fK;
                    break;
                }
                this.w = fM;
                break;
            }
            case 17: {
                this.w = fN;
                break;
            }
            case 2: {
                this.w = fJ;
                break;
            }
            case 1: {
                this.w = fL;
                break;
            }
            case 4: {
                this.O = 0;
                this.w = fK;
                break;
            }
            case 6: {
                this.B = 80;
                this.w = fK;
                break;
            }
            case 9: {
                this.O = 0;
                this.w = fK;
                this.B = 80;
                break;
            }
            case 12: 
            case 16: 
            case 18: {
                this.w = new byte[][][]{new byte[][]{{0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0}}, new byte[][]{{0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0}}, new byte[][]{{0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0}}, new byte[][]{{0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0}}, new byte[][]{{0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0}}};
                this.T = 1;
            }
        }
        this.dw = s.a();
    }

    public void b(n n2) {
        if (this.et == 1 && (this.y == 103 || this.y == 149)) {
            return;
        }
        if (this.dG == 18) {
            return;
        }
        if (!this.dH) {
            this.e(n2, this.bg, this.bh);
            this.c(n2);
            fj fj2 = cb.c((short)this.y);
            int n3 = this.db;
            if (n3 > this.w.length - 1) {
                n3 = 0;
            }
            if (this.bi > this.w[n3][this.dc > 2 ? 2 : this.dc].length - 1) {
                this.bi = 0;
            }
            if (fj2.a != null) {
                if (this.bl < 0) {
                    if (this.y <= 92 || this.dG == 16) {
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
                this.g(n2, this.bg, this.bh);
                if (this.ai()) {
                    this.dc = 0;
                    n2.a(fj2.a, n4, n5, this.bl, this.bm, this.dc > 2 ? 2 : 0, this.bg, this.bh - this.br + this.bt - this.J, 33, false);
                } else {
                    n2.a(fj2.a, n4, n5, this.bl, this.bm, this.dc > 2 ? 2 : 0, this.bg, this.bh - this.br + this.bt - this.J, 33, false);
                }
                if (this.dt && this.br == 0) {
                    int n6 = 1;
                    n2.a(bj.dB, 0, (n3 != 0 ? 2 : 0) * 17 + er.at / 2 % 2 * 17, 28, 17, 0, this.bg + n6, this.bh + this.bt - 4, 3, false);
                }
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

    public void aG() {
        if (!this.c_() || cy.g.bj == 0 && cy.g.bk == 0 || cy.g.bZ) {
            cy.g.bZ = false;
            return;
        }
        if (fa.a(this.bg - this.bl / 3, this.bg + this.bl / 3, cy.g.bg - cy.g.bl / 3, cy.g.bg + cy.g.bl / 3, this.bh - this.bm, this.bh - this.bm / 3, cy.g.bh - cy.g.bm, cy.g.bh - cy.g.bm / 3)) {
            if (cy.g.db == 1 && !cy.g.bZ) {
                cy.g.bZ = true;
            }
        } else {
            cy.g.bZ = false;
        }
    }

    public void e() {
        if (this.ef && this.y == 103) {
            return;
        }
        if (this.cT == 5) {
            return;
        }
        if (this.bX || this.bY) {
            return;
        }
        if (this.eg) {
            bj bj2 = bj.a(this.do, (byte)0);
            if (bj2 == null) {
                this.ds = false;
                return;
            }
            if (bj2.db != 4) {
                this.bn = bj2.bg;
                this.bo = bj2.bh;
                this.bj = 0;
                this.bk = 0;
                this.db = 0;
                this.bn = this.bg;
                this.bo = this.bh;
                if (fa.g(30) == 0) {
                    this.C = 20;
                }
                this.dc = this.bg > bj2.bg ? 2 : 3;
            }
            return;
        }
        if (this.Y != null && this.Y.a() > 0 && !this.eg) {
            cd cd2 = (cd)this.Y.a(0);
            if (er.au - this.X > (long)this.V) {
                this.do = cd2.a;
                cd2.h = this.dN;
                this.n();
                this.m();
            } else {
                bj bj3 = bj.a(cd2.a, cd2.b);
                if (bj3 == null) {
                    this.ds = false;
                    return;
                }
                if (bj3.db != 4) {
                    this.bn = bj3.bg;
                    this.bo = bj3.bh;
                    int n2 = cd2.h.d;
                    if (bj.c(this.bg + this.bj, this.bh + this.bk, bj3.bg, bj3.bh) <= n2) {
                        this.do = cd2.a;
                        this.n();
                        this.m();
                    } else if (fa.f(this.bg - this.bn) >= 4 || fa.f(this.bh - this.bo) >= 4) {
                        this.aa();
                    }
                } else {
                    this.aa();
                }
            }
        } else {
            bj bj4 = bj.a(this.do, (byte)0);
            if (bj4 == null) {
                this.ds = false;
                return;
            }
            if (bj4.db != 4) {
                this.bn = bj4.bg;
                this.bo = bj4.bh;
                if (bj.c(this.bg + this.bj, this.bh + this.bk, bj4.bg, bj4.bh) <= this.B) {
                    this.bj = 0;
                    this.bk = 0;
                    this.db = 0;
                    this.bn = this.bg;
                    this.bo = this.bh;
                    if (fa.g(30) == 0) {
                        this.C = 20;
                    }
                    this.dc = this.bg > bj4.bg ? 2 : 3;
                } else if (fa.f(this.bg - this.bn) >= 4 || fa.f(this.bh - this.bo) >= 4) {
                    this.aa();
                }
            }
        }
    }

    public void U() {
        if (!this.N() || this.bX) {
            this.bn = this.bg;
            this.bo = this.bh;
            return;
        }
        if (this.fh) {
            return;
        }
        if (fa.f(this.bg - this.bn) > this.bq + this.aq()) {
            this.bk = 0;
            this.db = 1;
            if (fa.f(this.bg - this.bn) > this.bq + this.aq()) {
                if (this.bg > this.bn) {
                    this.bj = -(this.bq + this.aq());
                    this.dd = this.dc;
                    this.dc = 2;
                } else {
                    this.bj = this.bq + this.aq();
                    this.dd = this.dc;
                    this.dc = 3;
                }
            } else {
                this.bj = this.bn - this.bg;
            }
        } else if (fa.f(this.bh - this.bo) > this.bq + this.aq()) {
            this.bj = 0;
            this.db = 1;
            if (fa.f(this.bh - this.bo) > this.bq + this.aq()) {
                if (this.bh > this.bo) {
                    this.bk = -(this.bq + this.aq());
                    this.dd = this.dc;
                    this.dc = 1;
                } else {
                    this.bk = this.bq + this.aq();
                    this.dd = this.dc;
                    this.dc = 0;
                }
            } else {
                this.bk = this.bo - this.bh;
            }
        } else {
            if (this.ee) {
                cy.a(43, this.bg, this.bh);
                ge.K = 10;
                this.dj = true;
            }
            this.bj = 0;
            this.bk = 0;
            if ((this.y == 103 || this.y == 149) && this.et == 0) {
                cy.a(54, this.bg, this.bh - 20);
                this.et = 1;
            }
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
        this.i();
        if (!this.N()) {
            return;
        }
        this.b();
        if (this.db != 4 && this.db != 3 && this.db != 2) {
            if (this.ds && !this.dQ) {
                if (this.C > 0) {
                    if (!(this.eg || this.ai() && this.aj() && this.aF())) {
                        this.d();
                    }
                } else if (!(this.ai() || this.aj() || this.p() || this.aF())) {
                    this.e();
                }
            } else if (!(this.eg || this.ai() || this.aj() || this.p() || this.aF())) {
                this.c();
            }
        }
        int n2 = er.u.a(this.bg + this.bj, this.bh + this.bk);
        if (!(this.eg || this.ai() || this.aj() || this.p())) {
            this.d(this.O, n2);
        }
    }

    public boolean t(int n2) {
        return n2 == 101 || n2 == 83 || n2 == 84;
    }
}

