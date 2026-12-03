/*
 * Decompiled with CFR 0.152.
 */
public class dp
extends ez {
    public j a = new j();
    public static dp b;
    public static boolean c;

    public static dp a() {
        return b == null ? (b = new dp()) : b;
    }

    public void b() {
        boolean bl2 = c = !c;
        if (c) {
            this.a.k();
        }
    }

    public void b(int n2, int n3) {
        switch (n2) {
            case 0: {
                this.a.b("");
                c = false;
                if (er.I) break;
                this.a.a(true);
                break;
            }
            case 1: {
                this.f();
            }
        }
    }

    protected dp() {
        this.a.l = false;
        this.a.a(true);
        this.c();
        this.a.d = (er.ae - this.a.f) / 2;
        this.a.e(70);
        this.a.a(fr.aE);
        if (!er.I) {
            this.gS = new eo(fr.ac, 0);
            this.gU = new eo(fr.aE, 1);
            this.gT = this.a.a();
        }
    }

    public void c() {
        this.a.e = er.af - eo.x - this.a.h - 5;
        this.a.f = er.ae - j.X * 2 - 10;
    }

    public void a(int n2) {
        this.a.d(n2);
    }

    public void a_() {
        this.a.h();
        super.a_();
    }

    public void b(n n2) {
        super.b(n2);
        if (!s.j) {
            this.a.b(n2);
        }
    }

    public void b_() {
        this.a.g();
        super.b_();
    }

    public void f() {
        if (this.a.l().length() > 0) {
            cy.g.da = this.a.l();
            gr.a().b(this.a.l());
            this.a.b("");
        }
        if (er.I) {
            c = false;
        }
    }

    static {
        c = false;
    }
}

