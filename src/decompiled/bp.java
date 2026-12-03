/*
 * Decompiled with CFR 0.152.
 */
public class bp
extends bi {
    public byte fJ;
    byte fK = 0;
    public byte[][][] fL = new byte[][][]{new byte[][]{{7, 7, 7, 8, 8, 8, 9, 9, 9, 6, 6, 6, 6}, {12, 12, 12, 13, 13, 13, 14, 14, 14, 11, 11, 11, 11}, {2, 2, 2, 3, 3, 3, 4, 4, 4, 1, 1, 1, 1}, {2, 2, 2, 3, 3, 3, 4, 4, 4, 1, 1, 1, 1}}, new byte[][]{{7, 7, 7, 7, 8, 8, 8, 8, 9, 9, 9, 9, 6, 6, 6, 6}, {12, 12, 12, 12, 13, 13, 13, 13, 14, 14, 14, 14, 11, 11, 11, 11}, {2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 1, 1, 1, 1}, {2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 1, 1, 1, 1}}, new byte[][]{{7, 7, 7, 7, 8, 8, 8, 8, 9, 9, 9, 9, 6, 6, 6, 6}, {12, 12, 12, 12, 13, 13, 13, 13, 14, 14, 14, 14, 11, 11, 11, 11}, {2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 1, 1, 1, 1}, {2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 1, 1, 1, 1}}};
    public byte[][] fM = new byte[][]{{5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6}, {10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}};
    public byte[] fN = new byte[]{-11, -7, -4};
    byte fO;
    byte fP;
    byte fQ = 0;
    byte fR = 0;

    public bp(int n2, int n3, int n4, String string, int n5, int n6, int n7, int n8) {
        this.dG = n4;
        this.cP = n2;
        this.y = n3;
        this.cQ = 1;
        this.cX = string;
        this.bg = n5;
        this.bh = n6;
        this.bm = -1;
        this.bl = -1;
        this.bE = n7;
        this.bM = (short)n8;
        this.fK = this.aF();
        this.db = 0;
        this.O = 0;
        this.fO = (byte)3;
        this.fP = (byte)5;
        this.T = this.fO * this.fP;
        this.dw = s.a();
    }

    public boolean az() {
        return true;
    }

    public void d(int n2) {
        this.bq = n2;
        this.fJ = (byte)n2;
        this.fQ = (byte)(n2 + 1);
    }

    public String q() {
        return this.aa;
    }

    protected byte aF() {
        return 2;
    }

    public void b(n n2) {
        fj fj2 = cb.c((short)this.y);
        if (fj2 != null && !this.bY && fj2.a != null) {
            this.fR = this.dc == 3 ? (byte)2 : (this.dc == 2 ? (byte)-2 : (byte)0);
            if (this.bl < 0) {
                this.bl = p.a(fj2.a.a) / this.fO;
                this.bm = p.b(fj2.a.a) / this.fP;
                this.bA = this.bm / 2;
            }
            if (this.fo >= 0 && this.fo < this.T) {
                int n3 = 0;
                int n4 = 0;
                n3 = this.fo / this.fP * this.bl;
                n4 = this.fo % this.fP * this.bm;
                if (this.dt) {
                    n2.a(fj2.a, n3, n4, this.bl, this.bm, this.dc > 2 ? 2 : 0, this.bg, this.bh - this.by - this.br + this.bt, 33, true);
                    n2.a(bj.dB, 0, (this.db != 0 ? 2 : 0) * 17 + er.at / 2 % 2 * 17, 28, 17, 0, this.bg + this.fR, this.bh + this.bt - 8, 3, false);
                } else {
                    bj.a(n2, this.dc, this.bg + this.fR, this.bh - this.by + this.fN[this.fK]);
                    n2.a(fj2.a, n3, n4, this.bl, this.bm, this.dc > 2 ? 2 : 0, this.bg, this.bh - this.by - this.br + this.bt, 33, true);
                }
            }
        }
        m.x.a(n2, this.aa.equals("") ? this.cX : this.aa, this.bg, this.bh - this.bm - 8 - (this.bY ? 5 : 0), 2, false);
        super.b(n2);
    }

    public void aG() {
        this.fp = (byte)(this.fp + 1);
        if (this.db == 0) {
            if (this.fp > this.fM[this.dc].length - 1) {
                this.fp = 0;
            }
            this.fo = this.fM[this.dc][this.fp];
        } else if (this.db == 1) {
            if (this.fp > this.fL[this.fK][this.dc].length - 1) {
                this.fp = 0;
            }
            this.fo = this.fL[this.fK][this.dc][this.fp];
        }
    }

    public void h() {
        long l2;
        long l3;
        super.h();
        this.aG();
        int n2 = er.u.a(this.bg + this.bj, this.bh + this.bk);
        this.d(this.O, n2);
        if (!this.N() || this.bX) {
            return;
        }
        if (!this.du && (l3 = (l2 = s.a()) - this.dw) >= 5000L) {
            this.dw = l2;
            gr.a().c((short)this.cP);
        }
        if (this.bj == 0 && this.bk == 0) {
            this.db = 0;
        }
        if (bj.c(this.bg, this.bh, this.bn, this.bo) >= ge.C * 3 && bj.c(this.bg, this.bh, this.bn, this.bo) <= ge.C * 4) {
            this.fJ = this.fQ;
        }
        if (bj.c(this.bg, this.bh, this.bn, this.bo) < ge.C * 3) {
            this.bq = (byte)(this.fQ - 1);
        }
        if (this.fJ > 1) {
            this.bq = this.fo == 3 || this.fo == 8 || this.fo == 13 ? this.fJ - 1 : (int)this.fJ;
        }
    }

    public void c(String string) {
        this.aa = string;
    }
}

