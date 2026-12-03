/*
 * Decompiled with CFR 0.152.
 */
public class da
extends df {
    int a;
    int b;
    int c;
    int d;
    int e;
    int f;
    dw g;
    String h;
    t i = new t("List_Ip_Server_Screen vecchoice");

    public da() {
        boolean bl2 = de.f();
        this.h = de.d + ":" + s.c.length + (bl2 ? "" : "!");
        this.f = er.ai;
        this.c = er.ae - 20;
        if (this.c > 180) {
            this.c = 180;
        }
        this.d = s.c.length * this.f;
        int n2 = 0;
        if (this.d > er.af / 5 * 4) {
            n2 = this.d - er.af / 5 * 4;
            this.d = er.af / 5 * 4;
        }
        this.a = er.ag - this.c / 2;
        this.b = er.ah - this.d / 2 + this.f / 2;
        this.i.b();
        for (int i2 = 0; i2 < s.c.length; ++i2) {
            this.i.a(new eo(s.c[i2][0], 0, i2, (ez)this));
        }
        if (er.I) {
            this.e = -1;
        }
        this.g = new dw(this.a, this.b, this.c, this.d, this.f, s.c.length, n2, this.e, this.i);
    }

    public void b() {
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                if (e.a().d) {
                    e.a().c();
                }
                er.P = (byte)n3;
                dd.l();
                er.d.a();
                boolean bl2 = er.L;
                boolean bl3 = er.L = er.U[er.P] == 0;
                if (er.L != bl2) {
                    de.i();
                    er.a(fr.hq);
                }
                dd.k = er.L;
                if (a.a) {
                    dd.k = false;
                    er.r = new ft();
                    de.i();
                    if (s.q) {
                        // empty if block
                    }
                }
                if (b.a) {
                    dd.k = false;
                    if (er.P == 0) {
                        er.r = new fs();
                    } else if (er.P == 1) {
                        er.r = new fu();
                    }
                    de.i();
                }
                er.d.a(er.P);
            }
        }
    }

    public void b(n n2) {
        ev.a(n2);
        if (dh.bm == 0) {
            if (!s.q) {
                n2.a(ez.hw, 0, 0, 0, false);
            }
        } else if (dh.bm == 1) {
            dh.m(n2);
        }
        ev.b(n2);
        this.a(n2, this.a, this.b - this.f, this.c, this.d + this.f, fr.gF + " [" + this.h + "]");
        n2.a(this.a, this.b, this.c, this.d);
        n2.e();
        n2.b(this.a, this.b, this.c, this.d);
        n2.a(0, -this.g.i);
        if (this.e > -1) {
            this.a(n2);
        }
        for (int i2 = 0; i2 < this.i.a(); ++i2) {
            eo eo2 = (eo)this.i.a(i2);
            m.s.a(n2, eo2.a, this.a + this.c / 2, this.b + this.f / 2 + i2 * this.f - 6, 2, true);
            if (i2 >= this.i.a() - 1) continue;
            n2.a(ez.hK[4]);
            n2.c(this.a + 8, this.b + (i2 + 1) * this.f - 1, this.c - 16, 1, true);
        }
        n.a(n2);
        n2.d();
        n2.c();
    }

    public void a(n n2) {
        n2.a(-3689060);
        n2.c(this.a + 5, this.b + this.e * this.f + this.f / 2 - 11, this.c - 10, 22, false);
    }

    public void h() {
        this.g.c();
        this.e = this.g.g;
        if (this.e >= this.i.a()) {
            this.e = -1;
            this.g.g = -1;
        }
        ev.c();
    }
}

