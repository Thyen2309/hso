/*
 * Decompiled with CFR 0.152.
 */
public class cl
extends ch {
    public cl(bj bj2, short s2, byte by2, byte by3, byte by4) {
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
        this.A = 60;
        this.dc = 0;
        this.bq = 4;
        this.db = 0;
        this.gs = 0;
        this.x = fa.d(50, 70);
        this.O = 0;
        this.B = 30;
        this.V = 0;
    }

    public cl(short s2, int n2, byte by2, byte by3, byte by4) {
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
        this.A = 120;
        this.dc = 0;
        this.bq = 4;
        this.db = 0;
        this.gs = 0;
        this.x = fa.d(50, 70);
        this.O = 3;
        this.B = 200;
        this.V = 0;
    }

    public void b(n n2) {
        try {
            int n3;
            this.e(n2, this.bg, this.bh);
            this.c(n2);
            fj fj2 = cb.l(this.gr);
            if (this.gs == 1 && (this.dc == 1 || this.dc == 0)) {
                this.dc = this.dd;
            }
            if ((n3 = this.db) > this.w.length - 1) {
                n3 = 0;
            }
            if (this.bi > this.w[n3][this.dc > 2 ? 2 : this.dc].length - 1) {
                this.bi = 0;
            }
            if (fj2.a != null) {
                if (this.bl < 0) {
                    this.bm = p.b(fj2.a.a) / this.T;
                    this.bl = p.a(fj2.a.a) / 2;
                }
                int n4 = 0;
                int n5 = 0;
                n4 = this.w[n3][this.dc > 2 ? 2 : this.dc][this.bi] / 3 * this.bl;
                n5 = this.w[n3][this.dc > 2 ? 2 : this.dc][this.bi] % 3 * this.bm;
                if (this.dt) {
                    n2.a(fj2.a, n4, n5, this.bl, this.bm, this.dc > 2 ? 2 : 0, this.bg + this.gA, this.bh + this.bt + 4, 33, false);
                    int n6 = 1;
                    n2.a(bj.dB, 0, (n3 != 0 ? 2 : 0) * 17 + er.at / 2 % 2 * 17, 28, 17, 0, this.bg + n6 + this.gA, this.bh + this.bt - 4, 3, false);
                } else {
                    n2.a(fj2.a, n4, n5, this.bl, this.bm, this.dc > 2 ? 2 : 0, this.bg + this.gA, this.bh, 33, false);
                }
            }
            this.a(n2);
            this.f(n2, this.bg, this.bh);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            exception.toString();
        }
    }

    protected void aK() {
        if (this.dN == null) {
            this.dN = new gb(2);
        }
        this.bq = 9;
        if (this.Y != null && this.Y.a() > 0) {
            cd cd2 = (cd)this.Y.a(this.gv);
            bj bj2 = bj.a(cd2.a, cd2.b);
            if (bj2 == null) {
                this.ds = false;
                return;
            }
            if (bj.c(this.bg + this.bj, this.bh + this.bk, bj2.bg, bj2.bh) > this.B && bj2.bD > 0) {
                this.bn = bj2.bg;
                this.bo = bj2.bh;
                this.U();
            } else if (er.au - this.X > (long)this.V) {
                this.do = cd2.a;
                cd2.h = this.dN;
                this.n();
                this.aN();
                this.V = 200;
                this.X = er.au;
                if (this.gu == 2) {
                    if (this.gv >= this.Y.a() - 1) {
                        this.gp = false;
                        this.b((byte)4);
                        this.gv = 0;
                    }
                } else if (this.gu == 5 && this.gv == 3) {
                    this.gp = false;
                    this.b((byte)4);
                    this.gv = 0;
                }
            }
        }
    }
}

