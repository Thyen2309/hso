/*
 * Decompiled with CFR 0.152.
 */
public class ay
extends bj {
    long a;
    int b;
    int c;

    public ay(int n2, byte by2, String string, int n3, int n4, short s2, byte by3) {
        this.cP = n2;
        this.cQ = by2;
        this.cX = string;
        if (n3 < 48) {
            n3 = 48;
        }
        if (n3 > er.u.v - 48) {
            n3 = er.u.v - 48;
        }
        if (n4 < 48) {
            n4 = 48;
        }
        if (n4 > er.u.w - 48) {
            n4 = er.u.w - 48;
        }
        this.bg = n3;
        this.bh = n4;
        this.dq = s2;
        this.cO = by3;
        this.bj = fa.c(1, 5);
        this.bk = -fa.d(3, 10);
        this.bq = 16;
        this.eY = fa.d(3, 9);
        this.a = er.au;
        this.b = 60;
        this.ea = false;
    }

    public void b(n n2) {
        fj fj2 = null;
        switch (this.cQ) {
            case 3: {
                fj2 = cb.d((short)this.dq);
                break;
            }
            case 4: {
                fj2 = cb.e((short)this.dq);
                break;
            }
            case 5: {
                fj2 = cb.f((short)this.dq);
                break;
            }
            case 7: {
                fj2 = cb.g((short)this.dq);
            }
        }
        if (fj2.a != null) {
            if (this.bm == 0) {
                this.bm = p.b(fj2.a.a);
            }
            n2.a(fj2.a, this.bg, this.bh, 33, false);
            if (this.cQ == 3 && this.cO > 1) {
                ax.w.b((this.cO - 1) * 3 + er.at / 3 % 3, this.bg + 6, this.bh - 14, 0, 3, n2);
            }
        }
        if (this.dt) {
            n2.a(bj.dB, 0, er.at / 2 % 2 * 17, 28, 17, 0, this.bg, this.bh - 2 + this.bt, 3, false);
        }
        if (dh.ax) {
            byte by2 = 0;
            if (this.cQ == 3) {
                by2 = this.cO;
            }
            this.d(n2, (int)by2);
        }
    }

    public void a_(n n2, int n3, int n4) {
        fj fj2 = null;
        switch (this.cQ) {
            case 3: {
                fj2 = cb.d((short)this.dq);
                break;
            }
            case 4: {
                fj2 = cb.e((short)this.dq);
                break;
            }
            case 5: {
                fj2 = cb.f((short)this.dq);
                break;
            }
            case 7: {
                fj2 = cb.g((short)this.dq);
            }
        }
        if (fj2.a != null) {
            if (this.bm == 0) {
                this.bm = p.b(fj2.a.a);
            }
            n2.a(fj2.a, n3 - 1, n4, 3, false);
        }
    }

    public void h() {
        if (this.eY > 0) {
            this.bg += this.bj;
            this.bh += this.bk;
            this.bk += 2;
            --this.eY;
        }
        if (this.eY == 0) {
            int n2 = er.u.a(this.bg, this.bh);
            if (n2 == 2) {
                this.dt = true;
            }
            this.ds = false;
            this.eY = -1;
        }
        if (this.ds) {
            ++this.c;
            this.bg += this.bj;
            this.bh += this.bk;
            if (this.c >= this.bU) {
                this.dg = true;
                this.ds = false;
            }
        }
        if (this.ea) {
            ++this.eb;
            if (this.eb > 40) {
                this.ea = false;
                this.eb = 0;
            }
        }
        if ((er.au - this.a) / 1000L >= (long)this.b) {
            this.dg = true;
        }
    }
}

