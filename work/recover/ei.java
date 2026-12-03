/*
 * Decompiled with CFR 0.152.
 */
public class ei
extends dx {
    int aQ;
    int aR;
    public static int aS = 12;
    int aT;
    int aU;
    public static int aV = 0;
    byte aW;
    int aX;
    int aY;
    public static bg[] aZ;
    public static bg[] ba;
    int[] bb;
    t bc = new t("TabMySeftNew vecItemMenu");
    public static String[] bd;
    boolean be = false;
    int bf;
    int bg;
    int bh;
    int bi;
    int bj;
    boolean bk = false;
    t bl = new t("vec List cmd");
    private byte bw;
    eo bm;
    eo bn;
    eo bo;
    eo bp;
    eo bq;
    eo br;
    eo bs;
    eo bt;
    du bu;
    int bv = dx.aa;

    public ei(String string) {
        this.a = 1;
        if (er.K) {
            aV = 10;
        }
        this.X = this.D + dx.aa + dx.ab * 3;
        this.Y = this.E + er.af / 5 + dx.aa;
        this.aT = dx.V / 12;
        this.aU = dx.U / 5;
        this.aQ = dx.U / dx.aa;
        if (this.aQ > 6) {
            this.aQ = 6;
        }
        this.aX = this.X + dx.U / 2 - this.aQ * dx.aa / 2 + (er.K ? 0 : this.aQ / 2);
        this.aY = this.Y + this.aT * 10 - dx.aa;
        this.aR = aS / this.aQ;
        this.Z = string;
        if (string == null || string.length() == 0) {
            this.Z = "Name Tab";
        }
        this.bo = new eo(fr.ac, -2, this);
        this.ak = new eo(fr.al, -1, this);
        if (er.I) {
            this.ak.a = fr.ac;
        }
        this.bm = new eo(fr.aJ, 0, this);
        this.bn = new eo(fr.aK, 1, this);
        this.bp = new eo(fr.ch, 2, this);
        this.bq = new eo(fr.gK, 3, this);
        this.br = new eo(fr.s, 4, this);
        this.bs = new eo(fr.r, 5, this);
        this.bt = new eo(fr.hV, 6, this);
        if (!er.I) {
            this.gS = this.br;
        }
        this.bw = 0;
    }

    public void b() {
        this.aW = er.I ? (byte)-1 : (byte)0;
        this.be = false;
        this.ap = null;
        if (!er.I) {
            this.gT = this.ak;
            this.gU = this.bm;
        }
        dx.aC = 0;
        super.b();
    }

    public void c() {
        dx.ac = 0;
        this.aW = er.I ? (byte)-1 : (byte)0;
        super.c();
    }

    public void a(int n2, int n3) {
        if (this.aW == -1 && n2 != -1) {
            return;
        }
        switch (n2) {
            case -1: {
                this.c();
                break;
            }
            case 0: {
                s.a("Command pointer tab myself index = " + n2);
                int n4 = fm.U[this.aW + this.bw];
                ax ax2 = (ax)ax.ah.a("" + (this.aW + this.bw));
                if (ax2 == null) {
                    if (n4 == -2) {
                        return;
                    }
                    if (n4 == -1) {
                        n4 = cy.g.bK == 2 ? 11 : (cy.g.bK == 3 ? 10 : 8 + cy.g.bK);
                    }
                } else {
                    n4 = ax2.ab;
                }
                if (n4 == 14) {
                    if (ax2 != null) {
                        er.a((cj)ax2, (byte)1);
                    }
                    return;
                }
                this.d(n4);
                if (this.bc != null && this.bc.a() > 0) {
                    dm.g = 10;
                    this.bf = this.bc.a();
                    if (this.bf > this.aQ) {
                        this.bf = this.aQ;
                    }
                    int n5 = this.aX + this.aW % this.aQ * this.bv - this.bf * this.bv / 2 + dx.aa / 2;
                    int n6 = this.aY + this.aW / this.aQ * this.bv + dx.aa + dx.ab;
                    if (n5 < this.X + dx.ab * 2) {
                        n5 = this.X + dx.ab * 2;
                    } else if (n5 + this.bf * this.bv + dx.ab > this.X + dx.U - dx.ab) {
                        n5 = this.X + dx.U - dx.ab - (this.bf * this.bv + dx.ab);
                    }
                    if (n6 + dx.aa + dx.ab * 2 > er.af - er.ai / 2) {
                        n6 = er.af - er.ai / 2 - dx.aa - dx.ab * 2;
                    }
                    this.bh = n5;
                    this.bi = n6;
                    df.aX.b((this.bc.a() - this.bf) * this.bv, 0, 0, 0);
                    this.bu = new du(this.bh, this.bi, this.bf * this.bv, this.bv, 0, 0, (this.bc.a() - this.bf) * this.bv);
                    this.be = true;
                    aZ = null;
                    ba = null;
                    if (!er.I) {
                        this.gU = this.bn;
                        this.gT = !er.I ? this.bo : null;
                    }
                    dx.aC = 0;
                    break;
                }
                if (!er.I) {
                    this.gT = this.ak;
                    this.gU = this.bm;
                }
                this.be = false;
                er.a(fr.aV);
                break;
            }
            case 1: {
                ax ax3 = (ax)this.bc.a(this.bg);
                if (ax3.f()) {
                    return;
                }
                gr.a().b((byte)ax3.V, this.aW);
                dx.aC = 0;
                dm.g = 10;
                if (!er.I) {
                    this.gT = this.ak;
                    this.gU = this.bm;
                }
                this.be = false;
                this.bc.b();
                this.bg = 0;
                break;
            }
            case -2: {
                dx.aC = 0;
                dm.g = 10;
                if (!er.I) {
                    this.gT = this.ak;
                    this.gU = this.bm;
                }
                this.be = false;
                this.bc.b();
                this.bg = 0;
                break;
            }
            case 2: {
                ax ax4 = (ax)ax.ah.a("" + this.aW);
                if (ax4 == null || ax4.u != 9) break;
                er.a((cj)ax4, (byte)1);
                break;
            }
            case 3: {
                ax ax5 = (ax)ax.ah.a("" + this.aW);
                if (ax5 != null && ax5.u == 9) {
                    er.a((cj)ax5, (byte)1);
                }
                t t2 = new t("TabMySeftNew vecItemMenu");
                em em2 = new em(ax.ai, 0, fr.gK, -1, em.ba);
                em2.bM = dz.aL;
                t2.a(em2);
                er.D = new dm();
                er.D.a = 0;
                er.D.a(t2);
                er.D.a(er.b);
                break;
            }
            case 4: {
                this.bw = (byte)12;
                if (er.I) {
                    this.bl = this.a((ax)null);
                    this.a(this.bl);
                }
                if (er.I && (!s.l || !er.I)) break;
                this.gS = this.bs;
                break;
            }
            case 5: {
                this.bw = 0;
                if (er.I) {
                    this.bl = this.a((ax)null);
                    this.a(this.bl);
                }
                if (er.I && (!s.l || !er.I)) break;
                this.gS = this.br;
                break;
            }
            case 6: {
                gr.a().p((byte)0);
            }
        }
        super.a(n2, n3);
    }

    public void b(n n2) {
        int n3;
        cy.g.c(n2, this.X + this.aU + aV / 2, this.Y + this.aT * 5 / 2 + 15, 0);
        n2.a(dx.ax[1]);
        if (!er.K) {
            n2.c(this.X + this.aU / 4, this.Y + this.aT * 6 - this.aT / 2, this.aU * 2 - this.aU / 2 + aV, 1, false);
            n2.c(this.X + this.aU * 2 + aV + this.aU / 4, this.Y + this.aT * 6 - this.aT / 2, this.aU * 2 + aV + this.aU / 2, 1, false);
        }
        n2.c(this.X + this.aU * 2 + aV, this.Y + this.aT / 4, 1, this.aT * 8 - this.aT / 2, false);
        m.z.a(n2, "" + cy.g.cW, this.X + 15, this.Y + this.aT * 6 - this.aT / 2 + 4 - (er.K ? 8 : 0), 0, false);
        m.z.a(n2, "" + cm.e, this.X + 15, this.Y + this.aT * 6 - this.aT / 2 + er.aj + 4 - (er.K ? 12 : 0), 0, false);
        n2.a(dx.ah, this.X + 4, this.Y + this.aT * 6 - this.aT / 2 + 4 - (er.K ? 8 : 0), 0, false);
        n2.a(dx.ag, this.X + 4, this.Y + this.aT * 6 - this.aT / 2 + er.aj + 4 - (er.K ? 12 : 0), 0, false);
        if (!er.K) {
            for (n3 = 0; n3 < 5; ++n3) {
                n2.a(dx.af[5], 0, n3 * 10, 10, 10, 0, this.X + this.aU * 2 + aV + 10 + n3 % 3 * this.aU + 3, this.Y + this.aT * 6 - this.aT / 2 + 9 + n3 / 3 * this.aT, 10, false);
                String string = "";
                if (this.be) {
                    if (ba != null) {
                        string = bd[n3] + "";
                    }
                } else {
                    string = cy.g.P[n3];
                }
                m.x.a(n2, string, this.X + this.aU * 2 + aV + 14 + n3 % 3 * this.aU, this.Y + this.aT * 6 - this.aT / 2 + 3 + n3 / 3 * this.aT, 0, false);
            }
        }
        this.c(n2);
        n2.a(dx.ax[4]);
        for (n3 = 0; n3 < aS; n3 = (int)((byte)(n3 + 1))) {
            int n4 = this.aX + n3 % this.aQ * this.bv;
            int n5 = this.aY + n3 / this.aQ * this.bv;
            ax ax2 = (ax)ax.ah.a("" + (n3 + this.bw));
            if (ax2 != null) {
                if (ax2.V > -1) {
                    ax2.a(n2, n4 + dx.aa / 2, n5 + dx.aa / 2, dx.aa, 0, 0);
                } else if (this.bw <= 0) {
                    n2.a(dx.af[6], 0, n3 * 20, 20, 20, 0, n4 + dx.aa / 2, n5 + dx.aa / 2, 3, false);
                }
            } else if (this.bw <= 0) {
                n2.a(dx.af[6], 0, n3 * 20, 20, 20, 0, n4 + dx.aa / 2, n5 + dx.aa / 2, 3, false);
            }
            n2.a(dx.ax[4]);
            n2.b(n4, n5, this.bv, this.bv, false);
        }
        n2.a(dx.ax[3]);
        if (dx.ac == 1 && this.aW >= 0) {
            n3 = this.aX + this.aW % this.aQ * this.bv;
            int n6 = this.aY + this.aW / this.aQ * this.bv;
            n2.b(n3, n6, this.bv, this.bv, false);
            n2.a(dx.ax[2]);
            n2.b(n3 + 1, n6 + 1, this.bv - 2, this.bv - 2, false);
        }
        if (this.be) {
            if (ba != null) {
                this.a(n2, this.X + this.aU * 2 + 4 + aV, this.Y + 4, ba, this.bk);
            } else {
                m.x.a(n2, fr.aN, this.X + this.aU * 2 + 4 + aV, this.Y + 4, 0, false);
            }
        } else {
            this.a(n2, this.X + this.aU * 2 + 4 + aV, this.Y + 4, cy.g.Q, true);
        }
        if (dx.ac == 1) {
            if ((dx.aC > dx.ao || this.be && dx.aC > 5) && !er.t.a && er.x == null) {
                this.a(n2, dx.al > 0 ? false : this.be);
            }
            if (this.be) {
                this.a(n2);
            }
        }
        if (this.bl != null) {
            for (n3 = 0; n3 < this.bl.a(); ++n3) {
                eo eo2 = (eo)this.bl.a(n3);
                eo2.a(n2, eo2.r, eo2.s);
            }
        }
    }

    public void a(n n2) {
        int n3 = this.bc.a();
        int n4 = dx.aa + dx.ab * 2;
        if (n4 < 32) {
            n4 = 32;
        }
        ez.b(n2, this.bh - this.bf / 2 - dx.ab, this.bi - dx.ab, this.bf * dx.aa + dx.ab * 2, n4, 12);
        n2.a(this.bh + (n3 == 1 ? 1 : 0), this.bi, this.bf * this.bv + 2, dx.aa + dx.ab * 2);
        n2.e();
        n2.b(this.bh + (n3 == 1 ? 1 : 0), this.bi, this.bf * this.bv + 2, dx.aa + dx.ab * 2);
        n2.a(-df.aX.b, 0);
        for (int i2 = 0; i2 < n3; ++i2) {
            ax ax2 = (ax)this.bc.a(i2);
            ax2.a(n2, this.bh + i2 * this.bv + dx.aa / 2 + (n3 == 1 ? 1 : 0), this.bi + dx.aa / 2, dx.aa, 0, 0);
        }
        if (n3 > 0) {
            n2.a(dx.ax[2]);
            n2.b(this.bh + this.bg * this.bv + (n3 == 1 ? 1 : 0), this.bi + 1, this.bv, this.bv, false);
        }
        n.a(n2);
        n2.d();
        n2.c();
        er.a(n2);
    }

    public void a(n n2, int n3, int n4, bg[] bgArray, boolean bl2) {
        if (bgArray != null) {
            for (int i2 = 0; i2 < bgArray.length; ++i2) {
                int n5;
                Object object;
                bg bg2 = bgArray[i2];
                if (bg2 == null || bg2.a > 4 && bg2.a != 40 && bg2.a != 14 || bg2.b == 0) continue;
                m m2 = m.x;
                m2 = !bl2 ? m.w : dx.b(ax.e[bg2.a]);
                String string = ax.d[bg2.a] + ": " + ax.a((int)ax.f[bg2.a], bg2.b);
                m2.a(n2, string, n3, n4, 0, false);
                int n6 = 0;
                if (cy.g.dD != null && !er.K) {
                    for (int i3 = 0; i3 < cy.g.dD.a(); ++i3) {
                        object = (bb)cy.g.dD.a(i3);
                        if (((bb)object).r == null) continue;
                        for (n5 = 0; n5 < ((bb)object).r.length; ++n5) {
                            if (bg2.a != ((bb)object).r[n5].a) continue;
                            n6 += ((bb)object).r[n5].b;
                        }
                    }
                }
                if (n6 != 0) {
                    String string2 = "";
                    object = m.C;
                    if (n6 > 0) {
                        string2 = " +" + ax.a((int)ax.f[bg2.a], n6);
                    } else {
                        string2 = " " + ax.a((int)ax.f[bg2.a], n6);
                        object = m.A;
                    }
                    n5 = m.x.a(string);
                    ((m)object).a(n2, " " + string2, n3 + n5, n4, 0, false);
                }
                n4 += er.aj;
            }
        }
    }

    public void h() {
        if (dx.ac == 1) {
            if (this.ap != null) {
                this.ap.d();
            }
            if (this.be) {
                if (er.I) {
                    this.bu.d();
                } else {
                    df.aX.a();
                }
            }
            this.i();
        } else {
            dx.aC = 0;
        }
        cy.g.T();
    }

    public void i() {
        if (this.aW == -1) {
            return;
        }
        if (dx.aC < dx.ao + 2) {
            ++dx.aC;
            if (this.be) {
                if (dx.aC == 5) {
                    this.g();
                }
            } else if (dx.aC == dx.ao) {
                this.g();
            }
        } else if (this.be && !this.bk) {
            if (aZ == null) {
                bh bh2;
                ++this.bj;
                if (this.bj % 100 == 3 && (bh2 = (bh)this.bc.a(this.bg)) != null) {
                    gr.a().a(this.aW, (byte)bh2.V);
                }
            } else {
                this.bb = new int[aZ.length];
                block0: for (int i2 = 0; i2 < aZ.length; ++i2) {
                    bg bg2 = aZ[i2];
                    this.bb[i2] = 0;
                    for (int i3 = 0; i3 < cy.g.Q.length; ++i3) {
                        bg bg3 = cy.g.Q[i2];
                        if (bg2.a != bg3.a) continue;
                        if (bg2.b > bg3.b) {
                            this.bb[i2] = 2;
                            continue block0;
                        }
                        if (bg2.b >= bg3.b) continue block0;
                        this.bb[i2] = 3;
                        continue block0;
                    }
                }
                this.bk = true;
            }
        }
    }

    public void a_() {
        if (dx.ac == 1) {
            if (this.be) {
                if (this.ap != null) {
                    if (er.ax[2]) {
                        this.ap.h = this.ap.h > 0 ? (this.ap.h -= er.aj) : 0;
                        er.g(2);
                    } else if (er.ax[8]) {
                        this.ap.h = this.ap.h < this.ap.l ? (this.ap.h += er.aj) : this.ap.l;
                        er.g(8);
                    }
                }
                int n2 = this.bg--;
                if (er.ax[4]) {
                    er.g(4);
                } else if (er.ax[6]) {
                    ++this.bg;
                    er.g(6);
                }
                this.bg = this.a(this.bg, this.bc.a() - 1, true);
                if (n2 != this.bg) {
                    df.aX.c(this.bg * this.bv - this.bf * this.bv / 2, 0);
                    dx.aC = 0;
                }
            } else {
                byte by2 = this.aW;
                if (this.ap != null) {
                    if (er.ax[2]) {
                        this.ap.h = this.ap.h > 0 ? (this.ap.h -= er.aj) : 0;
                        er.g(2);
                    } else if (er.ax[8]) {
                        this.ap.h = this.ap.h < this.ap.l ? (this.ap.h += er.aj) : this.ap.l;
                        er.g(8);
                    }
                } else if (er.ax[2]) {
                    if (this.aW >= this.aQ) {
                        this.aW = (byte)(this.aW - this.aQ);
                    }
                    er.g(2);
                } else if (er.ax[8]) {
                    if (this.aW < aS - this.aQ) {
                        this.aW = (byte)(this.aW + this.aQ);
                    }
                    er.g(8);
                }
                if (er.ax[4]) {
                    if (this.aW % this.aQ == 0) {
                        dx.ac = 0;
                    } else {
                        this.aW = (byte)(this.aW - 1);
                    }
                    er.g(4);
                } else if (er.ax[6]) {
                    this.aW = (byte)(this.aW + 1);
                    er.g(6);
                }
                if (this.aW >= 0) {
                    this.aW = (byte)this.a(this.aW, aS - 1, false);
                } else {
                    this.aW = (byte)-1;
                    this.bl = null;
                }
                if (by2 != this.aW) {
                    dx.aC = 0;
                    this.ap = null;
                }
            }
        }
        super.a_();
    }

    public void g() {
        if (this.aW == -1 && !this.be) {
            return;
        }
        ax ax2 = null;
        ax2 = this.be ? (ax)this.bc.a(this.bg) : (ax)ax.ah.a("" + (this.aW + this.bw));
        if (ax2 == null) {
            dx.aC = 0;
            return;
        }
        if (ax2.f()) {
            dx.aC = 0;
            return;
        }
        if (ax2.u == 9) {
            dz.aL = (cj)ax2;
            this.T = true;
        } else {
            this.T = false;
        }
        int n2 = 0;
        this.aD = ax2.k;
        this.aO = ax2.M;
        this.aF = ax2.l;
        this.aI = ax2.n;
        this.aG = ax2.m;
        this.aJ = ax2.g;
        this.aL = ax2.U;
        if (this.be) {
            aZ = null;
            this.bj = 0;
            this.bk = false;
            int n3 = m.s.a(ax2.g) + 8;
            if (n3 < 40) {
                n3 = 40;
            }
            this.aK = n3;
        }
        this.ap = null;
        if (dx.al > 0) {
            n2 = this.aD == null ? ++n2 : (n2 += this.aD.length);
            if (this.aF != null) {
                n2 += this.aF.length;
            }
            if (n2 * er.aj > dx.W) {
                this.ap = new du(dx.am, dx.an, dx.al, dx.W, 0, 0, n2 * er.aj - dx.W + 4 * er.aj);
            } else if (er.I) {
                this.ap = new du(dx.am, dx.an, dx.al, dx.W, 0, 0, 4 * er.aj);
            }
            return;
        }
        n2 = this.aD == null ? ++n2 : (n2 += this.aD.length);
        if (this.aF != null) {
            n2 += this.aF.length;
        }
        if (this.be) {
            this.aN = this.bi - er.aj * 2 + dx.ab / 2;
            this.aE = null;
            this.aD = null;
            this.aF = null;
            this.aM = this.bh + this.bf * dx.aa / 2 - this.aK / 2;
        } else {
            this.aN = this.aY + this.aW / this.aQ * dx.aa - 9 - (n2 + 1) * er.aj;
            this.aK = ax2.s;
            this.aM = this.aW % this.aQ < 2 ? this.aX + dx.aa / 2 + this.aW % this.aQ * dx.aa : (this.aW % this.aQ < 4 ? this.aX + dx.aa / 2 + this.aW % this.aQ * dx.aa - 45 : this.aX + dx.aa / 2 + this.aW % this.aQ * dx.aa - 90);
        }
        if (this.aN + df.aX.c < 2) {
            this.aN = 2 - df.aX.c;
        }
        if ((n2 + 1) * er.aj > dx.W) {
            this.ap = new du(this.aM, this.aN, this.aK, dx.W, 0, 0, (n2 + 1) * er.aj - dx.W);
        }
    }

    public void d(int n2) {
        this.bc.b();
        for (int i2 = 0; i2 < ax.ai.a(); ++i2) {
            ax ax2 = (ax)ax.ai.a(i2);
            if (ax2.u != 3 || ax2.ab != n2 || ax2.T != cy.g.bK && ax2.T <= 3) continue;
            this.bc.a(ax2);
        }
    }

    public void b_() {
        Object object;
        int n2;
        boolean bl2 = false;
        if (this.be) {
            if (this.ap != null && er.c(this.ap.e, this.ap.f, this.ap.a, this.ap.c)) {
                this.ap.b();
                bl2 = true;
            }
            if (er.I && !bl2) {
                this.bu.c();
                df.aX.b = this.bu.i;
            }
            if (er.aa && !bl2) {
                if (er.c(this.bh, this.bi, this.bv * this.bf, dx.aa)) {
                    n2 = (byte)((df.aX.b + er.ap - this.bh) / this.bv);
                    if (n2 >= 0 && n2 < this.bc.a()) {
                        if (n2 == this.bg) {
                            this.bn.a();
                        } else {
                            this.bg = n2;
                            dx.aC = 0;
                        }
                        this.ap = null;
                    }
                    er.aa = false;
                } else if (!er.c(0, er.af - er.ai, er.ae, er.ai)) {
                    this.bo.a();
                    er.aa = false;
                }
            }
        } else {
            if (this.ap != null && er.c(this.ap.e, this.ap.f, this.ap.a, this.ap.c)) {
                this.ap.b();
                bl2 = true;
            }
            if (er.b(this.aX, this.aY, this.bv * this.aQ, this.bv * this.aR) && !bl2) {
                er.aa = false;
                n2 = (byte)((er.ap - this.aX) / this.bv + (er.aq - this.aY) / this.bv * this.aQ);
                if (n2 >= 0 && n2 < aS) {
                    if (n2 == this.aW) {
                        this.bm.a();
                    } else {
                        this.aW = (byte)n2;
                        dx.aC = 0;
                        if (this.aW >= 0) {
                            object = (ax)ax.ah.a("" + (this.aW + this.bw));
                            if (object != null) {
                                if (dx.al > 0) {
                                    this.bl = this.a((ax)object);
                                    this.a(this.bl);
                                }
                            } else if (this.bw > 0) {
                                this.bl = this.a((ax)object);
                                this.a(this.bl);
                            }
                        }
                    }
                    this.ap = null;
                    if (dx.ac != 1) {
                        dx.ac = 1;
                    }
                }
            }
        }
        if (this.bl != null) {
            for (n2 = 0; n2 < this.bl.a(); ++n2) {
                object = (eo)this.bl.a(n2);
                if (object == null) continue;
                ((eo)object).c();
            }
        }
        super.b_();
    }

    public t a(ax ax2) {
        t t2 = new t("TabMySeftNew menu");
        if (this.bw <= 0) {
            t2.a(this.br);
        } else if (this.bw > 0) {
            t2.a(this.bs);
        }
        if (ax2 != null && ax2.ab == 14) {
            t2.a(this.bq);
        }
        if (this.aW == 9 && this.bw == 12) {
            t2.a(this.bt);
        }
        return t2;
    }

    public void c(n n2) {
        if (!er.K) {
            int n3 = 5;
            n2.a(dx.ai, 0, 0, 10, 9, 0, this.X + this.aU * 2 + aV + 10 + n3 % 3 * this.aU + 3, this.Y + this.aT * 6 - this.aT / 2 + 9 + n3 / 3 * this.aT, 10, false);
            m.z.a(n2, "" + cm.i, this.X + this.aU * 2 + aV + 14 + n3 % 3 * this.aU, this.Y + this.aT * 6 - this.aT / 2 + 3 + n3 / 3 * this.aT, 0, false);
        } else {
            m.z.a(n2, "" + cm.i, this.X + 15, this.Y + this.aT * 6 - this.aT / 2 + 2 * er.aj + 3 - (er.K ? 16 : 0), 0, false);
            n2.a(dx.ai, this.X + 4, this.Y + this.aT * 6 - this.aT / 2 + 2 * er.aj + 4 - (er.K ? 16 : 0), 0, false);
        }
    }

    static {
        bd = new String[5];
    }
}

