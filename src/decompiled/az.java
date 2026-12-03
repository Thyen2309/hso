/*
 * Decompiled with CFR 0.152.
 */
public class az
extends av {
    public int a;
    public int b;
    public short c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int l;
    public int m;
    public int n;
    bj o;
    bj p;
    public ba q = new ba();
    byte r;
    private fe s;

    public void a(int n2) {
        this.q.a(n2);
    }

    public void a(int n2, int n3) {
        this.m = n2;
        this.n = n3;
    }

    public void a(int n2, int n3, int n4, int n5, short s2, bj bj2, bj bj3) {
        this.q.a(n2, n3, n4, bj2.aD(), bj3);
        this.b = n2;
        this.o = bj2;
        this.c = s2;
        if (n2 == 20) {
            n2 = 2;
        }
        this.d = n5;
        this.m = -1;
        this.n = -1;
        this.a = n5;
        this.k = false;
        this.s = new fe(s2);
        this.p = bj3;
    }

    public void b() {
        this.q.a();
        this.j = this.q.e;
        this.l = this.q.f;
        if (this.m != -1) {
            z z2 = new z(57, this.m, this.j, this.l);
            fc.a(z2);
        }
        if (this.q.n) {
            this.a();
        }
    }

    public void a() {
        if (this.n != -1) {
            if (this.a < 0) {
                cy.a("" + this.a, this.p.bg, this.p.bh - this.p.bm, 2, this.p.cP);
            }
            if (this.a > 0) {
                cy.a("+" + this.a, this.p.bg, this.p.bh - this.p.bm, 0, this.p.cP);
            }
            cy.a(57, this.n, this.j, this.l);
        }
        this.k = true;
    }

    public void a(n n2) {
        if (this.s != null) {
            this.s.c(this.r, this.j, this.l, this.q.m, 3, n2);
        }
    }

    public void c(int n2) {
        this.f = n2;
    }
}

