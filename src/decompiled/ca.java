/*
 * Decompiled with CFR 0.152.
 */
public class ca
extends bj {
    public short a;
    public short b;
    public short c;
    public short d;
    public short e;
    int f;
    int g;
    int h;
    int i = -1;
    int j = -1;
    int k;
    int l;
    ce m = null;
    p n;
    fe o;
    byte p = (byte)127;
    byte[] q;
    byte r;

    public ca(byte by2, short s2, short s3, byte by3, byte by4, byte by5, String string, String string2, short s4, short s5, byte by6, byte by7, byte[] byArray, byte[] byArray2, byte[] byArray3) {
        this.a = by2;
        this.bg = s2;
        this.bh = s3;
        this.k = by3;
        this.l = by4;
        this.f = by5;
        this.cX = string2;
        this.cY = string;
        this.b = by6;
        this.c = by7;
        this.d = s4;
        this.e = s5;
        this.dj = false;
        this.dg = false;
        String string3 = "npc_server" + this.a;
        this.n = p.a(byArray2, 0, byArray2.length, string3);
        this.o = new fe(this.n, p.a(this.n.a), p.b(this.n.a) / this.f);
        this.q = byArray3;
        er.u.b(this.d - 12, this.e, this.b, this.c);
        if (this.a != this.p) {
            this.m = new ce(this.a, 0, this.cX, this.bg, this.bh);
            this.m.bK = 1;
            this.m.dc = 0;
            this.m.a((int)byArray[12], (int)byArray[13], (int)byArray[14]);
            this.m.b(byArray);
            gh.a(new bz(by2, this.bg, this.bh));
            this.d();
            this.m.bg = this.bg + this.k;
            this.m.bh = this.bh + this.l;
            this.m.bn = this.m.bg;
            this.m.bo = this.m.bh;
            this.bm = p.b(this.n.a) + this.m.bm - 10;
            this.bD = 100;
            this.bE = 100;
            this.bM = 1;
        }
    }

    public void a(byte by2, short s2, short s3, byte by3, byte by4, byte by5, String string, String string2, short s4, short s5, byte by6, byte by7, byte[] byArray, byte[] byArray2, byte[] byArray3) {
        this.m = null;
        this.n = null;
        this.o = null;
        this.a = by2;
        this.bg = s2;
        this.bh = s3;
        this.k = by3;
        this.l = by4;
        this.f = by5;
        this.cX = string2;
        this.cY = string;
        this.b = by6;
        this.c = by7;
        this.d = s4;
        this.e = s5;
        this.dj = false;
        this.dg = false;
        String string3 = "npc_server" + this.a;
        this.n = p.a(byArray2, 0, byArray2.length, string3);
        this.o = new fe(this.n, p.a(this.n.a), p.b(this.n.a) / this.f);
        this.q = byArray3;
        er.u.b(this.d - 12, this.e, this.b, this.c);
        if (this.a != this.p) {
            this.m = new ce(this.a, 0, this.cX, this.bg, this.bh);
            this.m.bK = 1;
            this.m.dc = 0;
            this.m.a((int)byArray[12], (int)byArray[13], (int)byArray[14]);
            this.m.b(byArray);
            gh.a(new bz(by2, this.bg, this.bh));
            this.d();
            this.m.bg = this.bg + this.k;
            this.m.bh = this.bh + this.l;
            this.m.bn = this.m.bg;
            this.m.bo = this.m.bh;
            this.bm = p.b(this.n.a) + this.m.bm - 10;
        }
    }

    public void b(n n2) {
        if (this.o != null) {
            this.o.b(this.q[this.r], this.bg, this.bh, 0, 33, n2);
        }
        if (this.m != null) {
            this.m.b(n2);
            this.d(n2, 2);
        }
    }

    public void d(n n2, int n3) {
        m m2 = m.x;
        m2 = dx.b(n3);
        m2.a(n2, this.cY, this.m.bg, this.m.bh - 70, 2, false);
    }

    public void h() {
        this.r = (byte)(this.r + 1);
        if (this.r > this.q.length - 1) {
            this.r = 0;
        }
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
        if (this.i >= 0 && er.at % this.j == 0 && bj.a(this)) {
            if (this.i == 44) {
                if (this.e() >= 5) {
                    r.b(this.i, r.b);
                }
            } else {
                r.b(this.i, r.b);
            }
        }
    }

    public void a_(n n2, int n3, int n4) {
        fj fj2 = cb.a(this.a);
        if (fj2.a != null) {
            if (this.g <= 0) {
                if (this.bl < 0) {
                    this.bm = p.b(fj2.a.a) / this.f;
                    this.bl = p.a(fj2.a.a);
                }
                this.g = this.bl;
                this.h = this.bm;
                if (this.g > 26) {
                    this.g = 26;
                }
                if (this.h > 26) {
                    this.h = 26;
                }
            }
            n2.a(fj2.a, this.bl / 2 - this.g / 2, 0, this.g, this.h, 0, n3, n4, 3, false);
        }
    }

    public void h(n n2, int n3, int n4) {
        fj fj2 = cb.a((short)this.dr);
        if (fj2.a != null) {
            n2.a(fj2.a, n3, n4, 40, false);
        }
    }

    public boolean am() {
        return this.a != this.p;
    }

    public boolean ak() {
        return this.a != this.p;
    }

    public void e(n n2) {
    }

    public boolean an() {
        return true;
    }

    public int al() {
        return this.a;
    }

    public void ac() {
        if (this.ak()) {
            eo eo2;
            bj.a(cy.g, this);
            if (this.cK == 0) {
                gr.a().b((byte)this.al());
                return;
            }
            t t2 = new t("NPCserver menu");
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
        t t2 = new t("NPCserver menu2");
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
                this.i = 43;
                this.j = 150;
                break;
            }
            case -36: 
            case -20: 
            case -3: {
                this.i = 44;
                this.j = 150;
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
}

