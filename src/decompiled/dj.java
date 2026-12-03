/*
 * Decompiled with CFR 0.152.
 */
public class dj
extends df {
    public static dj a;
    public byte b = (byte)-1;
    public byte c = 1;
    public x d;
    public int e = 1;
    public short f;
    public long g;
    public long h;
    public long i;
    public long j;
    public boolean k;
    eo l;
    String m;
    public int n;
    public int o;
    public short p;
    long q = 0L;

    public static dj b() {
        if (a == null) {
            a = new dj();
        }
        return a;
    }

    public void a(short s2) {
        this.k = false;
        this.gS = null;
        this.gT = null;
        this.gU = this.l = new eo(fr.ho, -1, this);
        this.j = s.a();
        this.f = s2;
        this.i = this.j + (long)(s2 * 1000);
        this.n = 0;
        this.o = er.af * 2 / 3;
        this.e = 0;
        this.p = 0;
        this.b = (byte)50;
        this.d = new x(this.b, this.n, this.o, 0, 0, 1, 0);
        this.q = s2 * 1000 / (er.ae + 120);
    }

    public void h() {
        this.m = ge.a(this.j, (int)this.f);
        ev.c();
        this.f();
        if (this.k || this.i - s.a() <= 10000L) {
            this.gU = null;
        }
        cy.g.bt = 0;
        cy.g.db = 0;
        cy.g.bg = this.n + this.e + 30;
        cy.g.bh = this.o - 40;
        cy.g.dc = 3;
        cy.g.R();
        super.h();
    }

    public void f() {
        this.h = s.a();
        if (!this.k) {
            if (this.h - this.g >= this.q) {
                ++this.e;
                this.g = this.h;
            }
            if (this.i - s.a() <= 0L) {
                this.i = s.a() + 20000L;
                gr.a().n(this.c);
            }
        } else {
            this.e += 2;
            if (this.n + this.e >= er.ae) {
                this.i = s.a() + 20000L;
                gr.a().n(this.c);
            }
        }
        if (this.d != null) {
            this.d.d();
            this.d.H = this.e;
        }
    }

    public void b(n n2) {
        if (er.b != this) {
            return;
        }
        n2.a(-13286542);
        n2.c(0, 0, er.ae, er.af, true);
        ev.k(n2);
        this.a(n2);
        cy.g.c(n2, -1);
        ev.j(n2);
        super.b(n2);
    }

    public void a(n n2) {
        if (this.d != null) {
            this.d.b(n2);
        }
    }

    public void a() {
        this.aV = er.e;
        super.a();
        er.q();
        cy.t.r();
    }

    public void a_() {
        super.a_();
    }

    public void b_() {
        super.b_();
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                gr.a().n((byte)2);
            }
        }
    }
}

