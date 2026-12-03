/*
 * Decompiled with CFR 0.152.
 */
public class by
extends bj {
    public short a;
    public short b;
    public short c;
    int d;
    int e;
    int f;
    int g = -1;
    int h = -1;

    public void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                if (n3 < 0 || n3 > bl.i.a()) break;
                bl bl2 = (bl)bl.i.a(n3);
                bl2.a();
                break;
            }
            case 1: {
                if (n3 < 0 || n3 > bl.j.a()) break;
                bl bl3 = (bl)bl.j.a(n3);
                bl3.a();
                break;
            }
            case 2: {
                if (n3 < 0 || n3 > bl.k.a()) break;
                bl bl4 = (bl)bl.k.a(n3);
                bl4.b();
                break;
            }
            case 3: {
                if (n3 < 0 || n3 > bl.l.a()) break;
                bl bl5 = (bl)bl.l.a(n3);
                bl5.b();
                break;
            }
            case 4: {
                gr.a().b((byte)this.cP);
                break;
            }
            case 5: {
                this.c();
            }
        }
        super.a(n2, n3);
    }

    public by(String string, String string2, byte by2, byte by3, short s2, short s3, byte by4, byte by5, byte by6) {
        this.cX = string;
        this.cY = string2;
        this.cP = by2;
        this.a = by3;
        this.bg = s2 + 12;
        this.bh = s3;
        this.b = by4;
        this.c = by5;
        this.d = by6;
        this.bD = 100;
        this.bE = 100;
        this.by = 0;
        er.u.a(s2, s3 - 24, by4, by5);
        this.d();
    }

    public void b(n n2) {
        if (this.a != -1) {
            fj fj2 = cb.a(this.a);
            if (fj2.a != null) {
                if (this.bl == 0) {
                    this.bm = p.b(fj2.a.a) / this.d;
                    this.bl = p.a(fj2.a.a);
                }
                n2.a(fj2.a, 0, er.at / 7 % this.d * this.bm, this.bl, this.bm, 0, this.bg, this.bh, 33, false);
            }
        }
        if (cy.i == null || cy.i != null && this != cy.i || dh.ax) {
            this.d(n2, 0);
        }
    }

    public void h() {
        if (this.da != null) {
            this.a(this.da, true);
            this.da = null;
        }
        if (this.dI != null) {
            this.dI.d(this.bg, this.bh - this.bm - 30);
            if (this.dI.a()) {
                this.dI = null;
            }
        }
        if (this.dQ && this.df < 70) {
            int n2;
            int n3;
            int n4;
            ++this.df;
            if (fa.g(3) == 1) {
                if (fa.g(2) == 1) {
                    ge.K = 103;
                }
                n4 = fa.d(1, 3);
                for (n3 = 0; n3 < n4; ++n3) {
                    n2 = fa.h(25);
                    int n5 = fa.h(30);
                    cy.a(36, this.bg + n2, this.bh + n5 - this.bm / 2);
                    if (fa.g(3) != 1) continue;
                    cy.a(9, this.bg + n2, this.bh + n5 - this.bm / 2);
                }
            }
            if (this.df >= 70) {
                for (n4 = 0; n4 < 6; ++n4) {
                    n3 = fa.h(25);
                    n2 = fa.h(30);
                    cy.a(36, this.bg + n3, this.bh + n2 - this.bm / 2);
                    if (fa.g(3) != 1) continue;
                    cy.a(9, this.bg + n3, this.bh + n2 - this.bm / 2);
                }
                cy.a(81, this.bg, this.bh - 20, 200, (short)0, (byte)0);
                this.dg = true;
                this.dQ = false;
            }
        }
        if (this.g >= 0 && er.at % this.h == 0 && bj.a(this)) {
            if (this.g == 44) {
                if (this.e() >= 5) {
                    r.b(this.g, r.b);
                }
            } else {
                r.b(this.g, r.b);
            }
        }
    }

    public void a_(n n2, int n3, int n4) {
        fj fj2 = cb.a(this.a);
        if (fj2.a != null) {
            if (this.e <= 0) {
                if (this.bl < 0) {
                    this.bm = p.b(fj2.a.a) / this.d;
                    this.bl = p.a(fj2.a.a);
                }
                this.e = this.bl;
                this.f = this.bm;
                if (this.e > 26) {
                    this.e = 26;
                }
                if (this.f > 26) {
                    this.f = 26;
                }
            }
            n2.a(fj2.a, this.bl / 2 - this.e / 2, 0, this.e, this.f, 0, n3, n4, 3, false);
        }
    }

    public void h(n n2, int n3, int n4) {
        fj fj2 = cb.a((short)this.dr);
        if (fj2.a != null) {
            n2.a(fj2.a, n3, n4, 40, false);
        }
    }

    public boolean ak() {
        return true;
    }

    public void ac() {
        eo eo2;
        bj.a(cy.g, this);
        if (this.cK == 0) {
            gr.a().b((byte)this.cP);
            return;
        }
        t t2 = new t("NPC menu");
        if (this.cY.length() > 0) {
            eo2 = new eo(this.cY, 4, this);
            t2.a(eo2);
        }
        if (this.b()) {
            eo2 = new eo(fr.aD, 5, this);
            t2.a(eo2);
        }
        er.t.a(t2, this.cZ, this.cP, (byte)2, false, 0);
        r.b(39, r.b);
    }

    public boolean b() {
        bl bl2;
        int n2;
        for (n2 = 0; n2 < bl.i.a(); ++n2) {
            bl2 = (bl)bl.i.a(n2);
            if (bl2.p != this.cP) continue;
            return true;
        }
        for (n2 = 0; n2 < bl.j.a(); ++n2) {
            bl2 = (bl)bl.j.a(n2);
            if (bl2.o != this.cP) continue;
            return true;
        }
        for (n2 = 0; n2 < bl.k.a(); ++n2) {
            bl2 = (bl)bl.k.a(n2);
            if (bl2.o != this.cP) continue;
            return true;
        }
        for (n2 = 0; n2 < bl.l.a(); ++n2) {
            bl2 = (bl)bl.l.a(n2);
            if (bl2.o != this.cP) continue;
            return true;
        }
        return false;
    }

    public void c() {
        eo eo2;
        bl bl2;
        int n2;
        t t2 = new t("NPC menu2");
        for (n2 = 0; n2 < bl.i.a(); ++n2) {
            bl2 = (bl)bl.i.a(n2);
            if (bl2.p != this.cP) continue;
            eo2 = new eo(bl2.u, 0, n2, (ez)this);
            eo2.a(ez.hB, 1, 1);
            t2.a(eo2);
        }
        for (n2 = 0; n2 < bl.j.a(); ++n2) {
            bl2 = (bl)bl.j.a(n2);
            if (bl2.o != this.cP) continue;
            eo2 = new eo(bl2.u, 1, n2, (ez)this);
            eo2.a(ez.hB, 1, 3);
            t2.a(eo2);
        }
        for (n2 = 0; n2 < bl.k.a(); ++n2) {
            bl2 = (bl)bl.k.a(n2);
            if (bl2.o != this.cP) continue;
            eo2 = new eo(bl2.u, 2, n2, (ez)this);
            eo2.a(ez.hB, 1, 2);
            t2.a(eo2);
        }
        for (n2 = 0; n2 < bl.l.a(); ++n2) {
            bl2 = (bl)bl.l.a(n2);
            if (bl2.o != this.cP) continue;
            eo2 = new eo(bl2.u, 3, n2, (ez)this);
            eo2.a(ez.hB, 1, 2);
            t2.a(eo2);
        }
        if (t2.a() == 0) {
            er.o();
            er.n();
            er.t.k();
        } else {
            er.t.k();
            er.o();
            er.n();
            er.t.a(t2, 2, fr.aD, false, null);
        }
    }

    public void d() {
        switch (this.cP) {
            case -21: 
            case -5: {
                this.g = 43;
                this.h = 150;
                break;
            }
            case -36: 
            case -20: 
            case -3: {
                this.g = 44;
                this.h = 150;
                break;
            }
        }
    }

    public int e() {
        int n2 = 0;
        for (int i2 = 0; i2 < cy.k.a(); ++i2) {
            bj bj2 = (bj)cy.k.a(i2);
            if (bj2.cQ != 0 || bj.c(this.bg, this.bh, bj2.bg, bj2.bh) > 120) continue;
            ++n2;
        }
        return n2;
    }
}

