/*
 * Decompiled with CFR 0.152.
 */
public class dk
extends df {
    String[] a;
    int b;
    int c;
    int d = 0;
    int e;
    eb f = new eb();
    public static int[] g = null;
    private eo h;

    public static void b() {
        g = !er.L && !a.a ? new int[]{0, 0, 0} : new int[]{0, 0};
    }

    public void f() {
        if (this.h == null) {
            this.h = new eo(fr.af, -1, this);
            this.h.a = fr.af;
            this.h.a(er.ag, er.af - eo.x, null, this.h.a);
            this.gU = this.h;
        }
    }

    public void g() {
        this.f();
        if (this.d >= g.length) {
            er.e.a();
            er.ao = er.ah;
            this.d = 0;
            if (bl.i != null) {
                for (int i2 = 0; i2 < bl.i.a(); ++i2) {
                    bl bl2 = (bl)bl.i.a(i2);
                    bl2.a();
                    cy.g.dc = 1;
                }
            }
            return;
        }
        int n2 = 220;
        if (n2 > er.ae) {
            n2 = er.ae - 10;
        }
        if (g[this.d] == 0) {
            this.a = m.s.b(fr.hw[this.d], n2);
            this.b = 180 + this.a.length * er.aj;
            this.e = 1;
            if (this.a.length < 4) {
                this.e = 2;
            }
        } else {
            this.f.a(fr.hw[this.d], 0, er.ag - n2 / 2, er.ah, 220, m.s);
        }
        ++this.d;
    }

    public void b(n n2) {
        n2.a(0);
        n2.c(0, 0, er.ae, er.af, false);
        n2.a(0, er.ah - 90, er.ae, 180);
        if (this.a != null) {
            for (int i2 = 0; i2 < this.a.length; ++i2) {
                m.s.a(n2, this.a[i2], er.ag, er.ah + 80 + i2 * er.aj - this.c, 2, true);
            }
        } else if (this.f.e != null) {
            this.f.a(n2);
            er.a(n2);
            ez.a(n2, fr.af, er.ag, er.af - er.ai / 2 - 4, 2);
        }
        n2.c();
        super.b(n2);
    }

    public void h() {
        if (this.a != null) {
            this.c += this.e;
            if (this.c > this.b) {
                this.a = null;
                this.g();
                this.c = 0;
            }
        } else if (this.f.e != null) {
            this.f.c();
        }
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                this.d = g.length;
                this.g();
            }
        }
    }

    public void a_() {
        if (er.av[5]) {
            this.d = g.length;
            this.g();
            er.f(5);
        }
        if (this.f.e != null) {
            if (er.ax[5] && this.f.b()) {
                this.f.e = null;
                this.g();
                er.g(5);
            }
            super.a_();
        }
    }
}

