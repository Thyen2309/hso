/*
 * Decompiled with CFR 0.152.
 */
public class bq
extends bi {
    public bq(int n2, int n3, int n4, String string, int n5, int n6, int n7, int n8) {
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
        this.bM = (byte)n8;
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
        this.dw = s.a();
    }

    public void b() {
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
        this.b();
    }

    public boolean aj() {
        return true;
    }

    public void b(n n2) {
        if (this.dH) {
            return;
        }
        fj fj2 = cb.c((short)this.y);
        if (fj2 != null && fj2.a != null) {
            n2.a(fj2.a, this.bg, this.bh, 33, false);
        }
    }

    public void U() {
    }

    public void aa() {
    }

    public void Y() {
    }

    public void Z() {
    }
}

