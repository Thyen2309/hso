/*
 * Decompiled with CFR 0.152.
 */
public class bw
extends bj {
    public static byte[][] a = new byte[][]{{5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6}, {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}};

    public bw(byte by2, byte by3, int n2, int n3) {
        this.fn = by2;
        this.bg = n2;
        this.bh = n3;
        this.dc = by3;
        this.db = 0;
        this.cQ = (byte)10;
    }

    public void as() {
        this.fo = (byte)(this.fo + 1);
        if (this.fo > a[this.dc].length - 1) {
            this.fo = 0;
        }
    }

    public void b(n n2) {
        if (this.fn == -1) {
            return;
        }
        fe fe2 = fe.a(this.fn, 3, 5, 0);
        if (fe2 != null) {
            n2.a(bj.dz, this.bg, this.bh - 8, 3, false);
            fe2.a(a[this.dc][this.fo], this.bg + this.fl, this.bh - this.by - this.br + this.fm, this.dc > 2 ? 2 : 0, 33, n2);
        }
    }
}

