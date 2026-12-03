/*
 * Decompiled with CFR 0.152.
 */
public class ck
extends ch {
    public byte gI;
    public int gJ;
    public int gK;
    public boolean gL;
    public static final byte gM = 0;
    public static final byte gN = 1;
    public static final byte gO = 2;
    public static final byte gP = 3;
    public int gQ;
    public int gR = 0;

    public ck(bj bj2, short s2, byte by2, byte by3, byte by4) {
        super(s2, by2, by3, by4);
        this.gF = bj2;
        this.cQ = (byte)9;
        this.cP = bj2.cP;
        this.D = bj2.bg;
        this.E = bj2.bh;
        this.bg = bj2.bg;
        this.bh = bj2.bh;
        this.gw = bj2.bg;
        this.gx = bj2.bh;
        this.bl = -1;
        this.bm = -1;
        this.A = 48;
        this.dc = 0;
        this.bq = 4;
        this.db = 0;
        this.gs = 0;
        this.x = fa.d(200, 250);
        this.O = 0;
        this.B = 10;
        this.V = 0;
        this.fZ = true;
    }

    public ck(short s2, int n2, byte by2, byte by3, byte by4) {
        super(s2, by2, by3, by4);
        this.gF = null;
        this.cQ = (byte)9;
        this.cP = n2;
        int n3 = this.gl[fa.g((int)this.gl.length)].c;
        int n4 = this.gl[fa.g((int)this.gl.length)].d;
        this.D = n3;
        this.E = n4;
        this.bg = n3;
        this.bh = n4;
        this.gw = n3;
        this.gx = n4;
        this.bl = -1;
        this.bm = -1;
        this.A = 48;
        this.dc = 0;
        this.bq = 4;
        this.db = 0;
        this.gI = 0;
        this.gs = 0;
        this.x = fa.d(200, 250);
        this.O = 3;
        this.B = 10;
        this.V = 0;
        this.fZ = true;
    }

    public ck() {
    }

    public void b(n n2) {
        t t2 = new t();
        t t3 = (t)ch.ga.a("" + this.gr);
        if (t3 != null) {
            t2 = t3;
        }
        if (t2.a() == 0) {
            return;
        }
        try {
            ao ao2 = (ao)t2.a(0);
            if (ao2 != null) {
                this.e(n2, this.bg, this.bh);
                int n3 = this.gI;
                if (this.gs == 2 && this.gL) {
                    n3 = 3;
                }
                int n4 = 0;
                int n5 = this.db;
                if (this.aP()) {
                    n4 = 35;
                    n2.a(bj.dz, this.bg, this.bh - 6, 3, false);
                } else {
                    if (!this.dt) {
                        n2.a(bj.dz, this.bg, this.bh, 3, false);
                    }
                    if (this.dt) {
                        n2.a(bj.dB, 0, (n5 != 0 ? 2 : 0) * 17 + er.at / 2 % 2 * 17, 28, 17, 0, this.bg + 1 + this.gA, this.bh + this.bt - 4, 3, false);
                    }
                }
                fj fj2 = cb.l(this.gr);
                t t4 = (t)ch.ga.a("" + this.gr);
                if (t4 != null && fj2 != null && fj2.a != null) {
                    ao2.b(n2, ao2.a(this.cv, n3, this.gJ), this.bg, this.bh - n4, this.gK, fj2.a);
                }
                this.f(n2, this.bg, this.bh);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aO() {
        t t2 = new t();
        t t3 = (t)ch.ga.a("" + this.gr);
        if (t3 != null) {
            t2 = t3;
        }
        ao ao2 = null;
        if (t2.a() > 0) {
            ao2 = (ao)t2.a(0);
            int n2 = this.gI;
            if (this.gs == 2 && this.gL) {
                n2 = 3;
            }
            this.cv = (byte)((this.cv + 1) % ao2.b((int)n2, (int)this.gJ).a.length);
            if (this.gR == 0) {
                this.gR = ao2.b((int)3, (int)this.gJ).a.length;
            }
        }
    }

    public void h() {
        this.aO();
        try {
            super.h();
            int n2 = er.u.a(this.bg + this.bj, this.bh + this.bk);
            this.d(this.O, n2);
            if (this.gF != null) {
                if (bj.c(this.bg, this.bh, this.bn, this.bo) <= 10) {
                    this.gE.b(0);
                }
                this.D = this.gF.bg;
                this.E = this.gF.bh;
                this.gy = this.gF.bg;
                this.gz = this.gF.bh;
            }
            ++this.eY;
            switch (this.gs) {
                case 0: {
                    this.aH();
                    break;
                }
                case 1: {
                    this.gI = (byte)2;
                    this.aJ();
                    break;
                }
                case 2: {
                    this.aK();
                    break;
                }
                case 3: {
                    this.gI = (byte)2;
                    this.aL();
                    break;
                }
                case 4: {
                    this.gI = 0;
                    this.aM();
                    break;
                }
            }
            if (this.gs != this.gt) {
                this.gt = this.gs;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    protected void aL() {
        this.bq = this.gF.bq;
        this.bn = this.gF.bg;
        this.bo = this.gF.bh;
        this.h(this.bn, this.bo);
        this.U();
        if (bj.c(this.bg, this.bh, this.D, this.E) < 40 && this.gF.db != 2) {
            this.b((byte)0);
        }
    }

    protected void aK() {
        this.bq = 12;
        if (this.Y != null && this.Y.a() > 0) {
            cd cd2 = (cd)this.Y.a(0);
            bj bj2 = bj.a(cd2.a, cd2.b);
            if (bj2 == null) {
                this.ds = false;
                this.b((byte)4);
                return;
            }
            if (bj.c(this.bg + this.bj, this.bh + this.bk, bj2.bg, bj2.bh) > 30 && !this.gL && bj2.bD > 0) {
                this.bn = bj2.bg;
                this.bo = bj2.bh;
                this.h(this.bn, this.bo);
                this.U();
                this.gI = (byte)2;
            } else {
                this.gL = true;
            }
            ++this.gQ;
            if (this.gQ > this.gR && this.gL) {
                try {
                    this.h(bj2.bg, bj2.bh);
                    switch (this.gu) {
                        case 11: {
                            for (int i2 = 0; i2 < this.Y.a(); ++i2) {
                                bj bj3;
                                cd cd3 = (cd)this.Y.a(i2);
                                if (cd3 == null || (bj3 = bj.a(cd3.a, cd3.b)) == null) continue;
                                cy.a(15, this, bj3, this.bg, this.bh, -1 * cd3.c, (short)163, 163, 24);
                            }
                            break;
                        }
                        case 12: {
                            for (int i3 = 0; i3 < this.Y.a(); ++i3) {
                                bj bj4;
                                cd cd4 = (cd)this.Y.a(i3);
                                if (cd4 == null || (bj4 = bj.a(cd4.a, cd4.b)) == null) continue;
                                cy.a(57, 21, bj4.bg, bj4.bh);
                                cy.a("-" + cd4.c, bj4.bg, bj4.bh - bj4.bm, 2, bj4.cP);
                            }
                            break;
                        }
                    }
                }
                catch (Exception exception) {
                    // empty catch block
                }
                this.gQ = 0;
                this.gL = false;
                this.b((byte)4);
            }
        }
    }

    protected void aH() {
        this.bq = 1;
        if (this.db == 1) {
            if (this.eY > this.x || fa.g(16) == 0 || bj.c(this.bg + this.bj, this.bh + this.bk, this.D, this.E) >= this.A) {
                this.eY = 0;
                this.db = 0;
                this.gI = 0;
                this.bj = 0;
                this.bk = 0;
            }
        } else if (this.db == 0) {
            this.bj = 0;
            this.bk = 0;
            if (this.eY > this.x / 2 || fa.g(12) == 0) {
                this.eY = 0;
                this.db = 1;
                this.gI = (byte)2;
                this.dc = fa.g(4);
                this.p(this.bq);
            }
        }
        if (this.gF != null) {
            if (this.gF.db == 1 && bj.c(this.bg, this.bh, this.gy, this.gz) > 40) {
                this.b((byte)1);
            }
            if (this.gF.db == 0 && bj.c(this.bg, this.bh, this.gy, this.gz) > this.A * 2) {
                this.b((byte)3);
            }
        } else {
            int n2 = bj.c(this.bg, this.bh, cy.g.bg, cy.g.bh);
            if (n2 < 80 && n2 > 40 && fa.g(6) == 0) {
                this.b((byte)6);
            }
        }
    }

    public void p(int n2) {
        int n3 = fa.h(3);
        if (fa.f(n3) > 1) {
            --n2;
        }
        switch (this.dc) {
            case 1: {
                this.bk = -n2;
                this.bj = n3;
                break;
            }
            case 0: {
                this.bk = n2;
                this.bj = n3;
                break;
            }
            case 2: {
                this.bk = n3;
                this.bj = -n2;
                break;
            }
            case 3: {
                this.bk = n3;
                this.bj = n2;
            }
        }
        if (this.bj == 0 && fa.g(3) == 0) {
            this.eY = 0;
            this.db = 0;
            this.bj = 0;
            this.bk = 0;
            this.gI = 0;
        }
        this.dc = this.bj > 0 ? 3 : 2;
        this.gJ = (byte)(this.bh > this.bo ? 1 : 0);
        this.gK = (byte)(this.bg - this.bn > 0 ? 0 : 2);
        this.gK = 0;
        if (this.dc == 3) {
            this.gK = 2;
        } else if (this.dc != 2) {
            if (this.dc == 0) {
                this.gJ = 0;
            } else if (this.dc == 1) {
                this.gJ = 1;
            }
        }
    }

    protected void aJ() {
        this.bq = this.gF.bq;
        this.db = 1;
        if (bj.c(this.gw, this.gx, this.gy, this.gz) > 40) {
            fo fo2 = new fo(this.gy, this.gz);
            this.gw = this.gy;
            this.gx = this.gz;
            this.gE.a(fo2);
        } else if (bj.c(this.bg, this.bh, this.D, this.E) < 40) {
            this.gE.b();
            this.b((byte)4);
        }
        if (this.gE.a(0) != null) {
            this.bn = ((fo)this.gE.a((int)0)).c;
            this.bo = ((fo)this.gE.a((int)0)).d;
            this.h(this.bn, this.bo);
            this.U();
        }
    }

    public void h(int n2, int n3) {
        this.gJ = (byte)(this.bh > n3 ? 1 : 0);
        this.gK = (byte)(this.bg - n2 > 0 ? 0 : 2);
        this.gK = 0;
        if (this.dc == 3) {
            this.gK = 2;
        } else if (this.dc != 2) {
            if (this.dc == 0) {
                this.gJ = 0;
            } else if (this.dc == 1) {
                this.gJ = 1;
            }
        }
    }

    public boolean aP() {
        ao ao2;
        t t2 = new t();
        t t3 = (t)ch.ga.a("" + this.gr);
        if (t3 != null) {
            t2 = t3;
        }
        return (ao2 = (ao)t2.a(0)) != null && ao2.g <= -5;
    }
}

