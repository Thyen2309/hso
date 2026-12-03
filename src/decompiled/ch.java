/*
 * Decompiled with CFR 0.152.
 */
public class ch
extends bi {
    public static final byte fJ = 0;
    public static final byte fK = 1;
    public static final byte fL = 2;
    public static final byte fM = 3;
    public static final byte fN = 4;
    public static final byte fO = 5;
    public static final byte fP = 6;
    public static final byte fQ = 0;
    public static final byte fR = 1;
    public static final byte fS = 2;
    public static final byte fT = 3;
    public static final byte fU = 4;
    public static final byte fV = 5;
    public static final byte fW = 10;
    public static final byte fX = 11;
    public static final byte fY = 12;
    public boolean fZ;
    public static o ga = new o();
    public static final byte gb = 0;
    public static final byte gc = 1;
    public static final byte gd = 2;
    public static final byte ge = 3;
    public static byte[][][] gf = new byte[][][]{new byte[][]{{0, 0, 0, 0, 1, 1, 1, 1}, {0, 0, 0, 0, 1, 1, 1, 1}, {0, 0, 0, 0, 1, 1, 1, 1}}, new byte[][]{{0, 0, 0, 0, 1, 1, 1, 1}, {0, 0, 0, 0, 1, 1, 1, 1}, {0, 0, 0, 0, 1, 1, 1, 1}}, new byte[][]{{2, 2, 2, 2, 2, 3, 3, 3}, {2, 2, 2, 2, 2, 3, 3, 3}, {2, 2, 2, 2, 2, 3, 3, 3}}, new byte[][]{{2, 2, 2, 2, 2, 3, 3, 3}, {2, 2, 2, 2, 2, 3, 3, 3}, {2, 2, 2, 2, 2, 3, 3, 3}}, new byte[][]{{0, 0, 0, 0, 1, 1, 1, 1}, {0, 0, 0, 0, 1, 1, 1, 1}, {0, 0, 0, 0, 1, 1, 1, 1}}};
    public static byte[][][] gg = new byte[][][]{new byte[][]{{0, 0, 0, 0, 1, 1, 1, 1}, {0, 0, 0, 0, 1, 1, 1, 1}, {0, 0, 0, 0, 1, 1, 1, 1}}, new byte[][]{{2, 2, 2, 3, 3, 3, 4, 4}, {2, 2, 2, 3, 3, 3, 4, 4}, {2, 2, 2, 3, 3, 3, 4, 4}}, new byte[][]{{5, 5, 5, 5, 5, 5, 1, 1}, {5, 5, 5, 5, 5, 5, 1, 1}, {5, 5, 5, 5, 5, 5, 1, 1}}, new byte[][]{{5, 5, 5, 5, 5, 5, 1, 1}, {5, 5, 5, 5, 5, 5, 1, 1}, {5, 5, 5, 5, 5, 5, 1, 1}}, new byte[][]{{6, 6, 6, 6, 6, 6, 6, 6}, {6, 6, 6, 6, 6, 6, 6, 6}, {6, 6, 6, 6, 6, 6, 6, 6}}};
    public static byte[][][] gh = new byte[][][]{new byte[][]{{2, 2, 2, 3, 3, 3, 4, 4, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3, 3}}, new byte[][]{{2, 2, 2, 3, 3, 3, 4, 4, 3, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3, 3}}, new byte[][]{{5, 5, 5, 5, 5, 5, 1, 1}, {5, 5, 5, 5, 5, 5}, {5, 5, 5, 5, 5, 5}}, new byte[][]{{5, 5, 5, 5, 5, 5}, {5, 5, 5, 5, 5, 5, 1, 1}, {5, 5, 5, 5, 5, 5, 1, 1}}, new byte[][]{{6, 6, 6, 6, 6, 6, 6, 6}, {6, 6, 6, 6, 6, 6, 6, 6}, {6, 6, 6, 6, 6, 6, 6, 6}}};
    public static byte[][][] gi = new byte[][][]{new byte[][]{{2, 2, 2, 3, 3, 3, 4, 4, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3, 3}}, new byte[][]{{2, 2, 2, 3, 3, 3, 4, 4, 3, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3, 3}}, new byte[][]{{5, 5, 5, 5, 5, 5, 1, 1}, {5, 5, 5, 5, 5, 5}, {5, 5, 5, 5, 5, 5}}, new byte[][]{{5, 5, 5, 5, 5, 5}, {5, 5, 5, 5, 5, 5, 1, 1}, {5, 5, 5, 5, 5, 5, 1, 1}}, new byte[][]{{6, 6, 6, 6, 6, 6, 6, 6}, {6, 6, 6, 6, 6, 6, 6, 6}, {6, 6, 6, 6, 6, 6, 6, 6}}};
    public static byte[][][] gj = new byte[][][]{new byte[][]{{1, 1, 1, 1, 1}, {1, 1, 1, 1, 1}, {1, 1, 1, 1, 1}}, new byte[][]{{2, 2, 2, 3, 3, 3, 4, 4, 3, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3, 3}}, new byte[][]{{2, 2, 2, 3, 3, 3, 4, 4, 3, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3, 3}}, new byte[][]{{5, 2, 2, 2, 3, 3, 3, 4, 4, 3, 3}, {5, 5, 5, 5, 5, 5, 5}, {5, 5, 5, 5, 5, 5, 5}}, new byte[][]{{6, 6, 6, 6, 6, 6, 6, 6}, {6, 6, 6, 6, 6, 6, 6, 6}, {6, 6, 6, 6, 6, 6, 6, 6}}};
    public static byte[][][] gk = new byte[][][]{new byte[][]{{1, 1, 1, 1, 1}, {1, 1, 1, 1, 1}, {1, 1, 1, 1, 1}}, new byte[][]{{2, 2, 2, 3, 3, 3, 4, 4, 3, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3, 3}}, new byte[][]{{2, 2, 2, 3, 3, 3, 4, 4, 3, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3, 3}}, new byte[][]{{5, 2, 2, 2, 3, 3, 3, 4, 4, 3, 3}, {5, 5, 5, 5, 5, 5, 5}, {5, 5, 5, 5, 5, 5, 5}}, new byte[][]{{6, 6, 6, 6, 6, 6, 6, 6}, {6, 6, 6, 6, 6, 6, 6, 6}, {6, 6, 6, 6, 6, 6, 6, 6}}};
    protected fo[] gl = new fo[]{new fo(13 * ge.C, 12 * ge.C), new fo(11 * ge.C, 21 * ge.C), new fo(22 * ge.C, 20 * ge.C), new fo(23 * ge.C, 16 * ge.C), new fo(16 * ge.C, 14 * ge.C), new fo(13 * ge.C, 22 * ge.C)};
    protected final byte gm = (byte)80;
    protected final byte gn = (byte)40;
    protected boolean go;
    protected boolean gp;
    protected short gq;
    protected byte gr;
    protected byte gs;
    protected byte gt;
    protected byte gu;
    protected int gv;
    protected int gw;
    protected int gx;
    protected int gy;
    protected int gz;
    public int gA;
    public int gB = 6;
    public short gC;
    public byte gD;
    protected t gE = new t("Pet wayPoint");
    protected bj gF;
    public static o gG = new o();
    public static byte[] gH = new byte[]{2, 1, 0, 2, 0, 1};

    public static ch a(short s2, int n2, byte by2, byte by3) {
        ch ch2 = null;
        byte by4 = 0;
        by4 = gH[s2];
        switch (by4) {
            case 0: {
                ch2 = new cl(s2, n2, by2, by3, by4);
                break;
            }
            case 1: 
            case 2: {
                ch2 = new ci(s2, n2, by2, by3, by4);
                break;
            }
            case 3: {
                ch2 = new ck(s2, n2, by2, by3, by4);
                break;
            }
        }
        return ch2;
    }

    public static ch a(bj bj2, short s2, byte by2, byte by3) {
        ch ch2 = null;
        byte by4 = 0;
        by4 = gH[s2];
        switch (by4) {
            case 0: {
                ch2 = new cl(bj2, s2, by2, by3, by4);
                break;
            }
            case 1: 
            case 2: {
                ch2 = new ci(bj2, s2, by2, by3, by4);
                break;
            }
            case 3: {
                ch2 = new ck(bj2, s2, by2, by3, by4);
                break;
            }
        }
        return ch2;
    }

    public ch() {
    }

    public ch(short s2, byte by2, byte by3, byte by4) {
        this.T = by2;
        this.gq = s2;
        this.gr = by3;
        this.gp = false;
        this.dF = new fy();
        this.gD = by4;
        this.aF();
    }

    public void aF() {
        switch (this.gD) {
            case 0: {
                this.w = gg;
                break;
            }
            case 1: {
                this.w = gh;
                break;
            }
            case 2: {
                this.w = gj;
                break;
            }
        }
    }

    public void aG() {
        this.gE.b();
    }

    public void b(byte by2) {
        this.gs = by2;
    }

    protected void aH() {
        this.bq = 1;
        if (this.db == 1) {
            if (this.eY > this.x || fa.g(16) == 0 || bj.c(this.bg + this.bj, this.bh + this.bk, this.D, this.E) >= this.A) {
                this.eY = 0;
                this.db = 0;
                this.bj = 0;
                this.bk = 0;
            }
        } else if (this.db == 0) {
            this.bj = 0;
            this.bk = 0;
            if (this.eY > this.x / 2 || fa.g(12) == 0) {
                this.eY = 0;
                this.db = 1;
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

    protected void aI() {
        this.bj = 0;
        this.bk = 0;
        this.db = 4;
        if (this.gF != null && this.gF.db == 0) {
            this.b((byte)0);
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
            this.U();
        }
    }

    public void U() {
        super.U();
        if (!(this.gs == 3 || this.gF.dc != 1 && this.gF.dc != 0 || this.fZ)) {
            this.gA += this.gB;
            if (this.gB > 0) {
                this.dc = 3;
            }
            if (this.gB < 0) {
                this.dc = 2;
            }
            if (this.gA + this.gB >= 48 && this.gB > 0 || this.gA + this.gB < -48 && this.gB < 0) {
                this.gB *= -1;
            }
        }
    }

    public void c(byte by2) {
        try {
            this.gu = by2;
            this.ds = true;
            this.X = er.au;
            this.gv = 0;
            this.go = false;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    protected void aK() {
        if (this.go) {
            if (this.gv == 3) {
                this.gp = false;
                this.b((byte)4);
                this.gv = 0;
            }
        } else if (this.gp) {
            this.gp = false;
            this.b((byte)4);
        }
    }

    protected void aL() {
        this.bq = this.gF.bq;
        this.bn = this.gF.bg;
        this.bo = this.gF.bh;
        this.U();
        if (bj.c(this.bg, this.bh, this.D, this.E) < 40 && this.gF.db != 2) {
            this.b((byte)0);
        }
    }

    protected void aM() {
        this.bj = 0;
        this.bk = 0;
        this.db = this.gD == 1 || this.gD == 2 ? 1 : 0;
        if (this.gF != null) {
            if (this.gF.db == 0) {
                this.gE.b();
                this.b((byte)0);
            } else if (this.gF.db == 1 && bj.c(this.bg, this.bh, this.D, this.E) > 40) {
                this.gE.b();
                this.b((byte)1);
            }
        }
    }

    public void aN() {
        if (this.Y != null && this.Y.a() > 0) {
            switch (this.gu) {
                case 0: {
                    cy.a(10, this.bg, this.bh);
                    for (int i2 = 0; i2 < this.Y.a(); ++i2) {
                        cd cd2 = (cd)this.Y.a(i2);
                        bj bj2 = bj.a(cd2.a, cd2.b);
                        if (bj2 != null && cd2.c > 0) {
                            cy.a("-" + cd2.c, bj2.bg, bj2.bh - bj2.bm, 0, this.gF.cP);
                        }
                        t t2 = new t("Pet target");
                        t2.a(cd2);
                        cy.a(89, this.gF.cP, this.gF.cQ, t2);
                    }
                    ++this.gv;
                    break;
                }
                case 1: {
                    cy.a(51, this.bg, this.bh - 8);
                    for (int i3 = 0; i3 < this.Y.a(); ++i3) {
                        cd cd3 = (cd)this.Y.a(i3);
                        bj bj3 = bj.a(cd3.a, cd3.b);
                        if (bj3 != null && cd3.c > 0) {
                            cy.a("-" + cd3.c, bj3.bg, bj3.bh - bj3.bm, 0, this.gF.cP);
                        }
                        t t3 = new t("Pet target2");
                        t3.a(cd3);
                        cy.a(92, this.gF.cP, this.gF.cQ, t3);
                    }
                    ++this.gv;
                    break;
                }
                case 2: {
                    cy.a(50, this.cP, (byte)9, this.Y);
                    ++this.gv;
                    break;
                }
                case 3: {
                    cy.a(91, this.cP, this.cQ, this.Y);
                    ++this.gv;
                    break;
                }
                case 4: {
                    cy.a(90, this.cP, this.cQ, this.Y);
                    ++this.gv;
                    break;
                }
                case 5: {
                    cy.a(81, this.bg, this.bh - 20, 200, (short)0, (byte)0);
                    ++this.gv;
                    break;
                }
                case 10: {
                    for (int i4 = 0; i4 < this.Y.a(); ++i4) {
                        cd cd4 = (cd)this.Y.a(i4);
                        bj bj4 = bj.a(cd4.a, cd4.b);
                        if (bj4 == null || cd4.c <= 0) continue;
                        cy.a("-" + cd4.c, bj4.bg, bj4.bh - bj4.bm, 0, this.gF.cP);
                    }
                    break;
                }
            }
        }
    }

    private void aO() {
        this.bq = 3;
        this.db = 1;
        this.bn = cy.g.bg;
        this.bo = cy.g.bh;
        this.U();
        if (bj.c(this.bg, this.bh, this.bn, this.bo) < 40) {
            this.b((byte)0);
        }
    }

    private void aP() {
        ++this.bi;
        if (this.bi > this.w[this.db][this.dc > 2 ? 2 : this.dc].length - 1) {
            this.bi = 0;
            if (this.db == 3 || this.db == 2) {
                this.db = 0;
                this.bj = 0;
                this.bk = 0;
                this.gp = true;
            }
        }
    }

    public void h() {
        try {
            super.h();
            this.aP();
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
            if ((this.gD == 1 || this.gD == 2) && this.db != 0 && this.gC < 50) {
                this.gC = (short)(this.gC + 3);
            }
            switch (this.gs) {
                case 0: {
                    this.aH();
                    break;
                }
                case 1: {
                    this.aJ();
                    break;
                }
                case 2: {
                    this.aK();
                    break;
                }
                case 3: {
                    this.aL();
                    break;
                }
                case 4: {
                    this.aM();
                    break;
                }
                case 6: {
                    this.aO();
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

    public boolean b(bj bj2) {
        return this.gF.equals(bj2);
    }
}

