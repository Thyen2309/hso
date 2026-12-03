/*
 * Decompiled with CFR 0.152.
 */
public class eg
extends dx {
    int aQ;
    int aR;
    int aS;
    int aT;
    int aU = 20;
    int aV = 0;
    int aW = 30;
    eo aX;
    eo aY;
    eo aZ;
    eo ba;
    int bb = 0;
    dt bc;
    du bd;
    String be = "";

    public eg(String string) {
        this.a = (byte)2;
        this.Z = string;
        if (er.I) {
            this.aU = 22;
        }
        if (er.af <= 200) {
            this.aU = 18;
        }
        this.aV = this.aU - 20;
        this.X = this.D + dx.aa + dx.ab * 3;
        this.Y = this.E + er.af / 5 + dx.aa;
        this.aQ = dx.U / 4;
        this.b();
        this.ak = new eo(fr.al, -1, this);
        if (er.I) {
            this.ak.a = fr.ac;
        }
        this.aX = new eo(fr.aL, 0, this);
        this.ba = new eo(fr.aM, 3, this);
        this.aY = new eo(fr.aM, 1, this);
        this.aZ = new eo(fr.aM, 2, this);
    }

    public void b() {
        int n2 = this.Y + 4 + er.aj + this.aU * fr.hv.length + 2;
        int n3 = dx.V - (er.aj + 2 + this.aU * fr.hv.length);
        this.aS = cy.g.Q.length * er.aj - n3 + 5;
        this.bd = new du(this.X, n2, dx.U, n3, 0, 0, this.aS);
        if (dx.al > 0) {
            this.bd.e = dx.am;
            this.bd.f = dx.an + dx.aa;
            this.bd.a = dx.al;
            this.bd.c = dx.V - dx.aa;
            this.bd.l = cy.g.Q.length * er.aj - this.G + dx.aa + 10;
        }
        if (this.aS < 0) {
            this.aS = 0;
        }
        df.aX.a(0, this.bd.l, 0, 0);
        if (!er.I) {
            this.gT = this.ak;
            if (cm.w > 0) {
                this.gU = this.aX;
            }
        }
        this.bb = 0;
        super.b();
        if (er.K) {
            for (int i2 = 0; i2 < cy.g.Q.length; ++i2) {
                bg bg2 = cy.g.Q[i2];
                if (bg2.a >= 23 && bg2.a <= 26) continue;
                this.be = this.be + ax.d[bg2.a] + ": " + ax.a((int)ax.f[bg2.a], bg2.b) + "\n";
            }
        }
    }

    public void c() {
        dx.ac = 0;
        this.aR = 0;
        super.c();
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                this.c();
                break;
            }
            case 0: {
                if (cm.w == 1) {
                    er.c(fr.aW + fr.hv[this.aR] + fr.cE + this.d(1), this.aZ);
                    break;
                }
                if (cm.w <= 0) break;
                this.bc = new dt();
                this.bc.a(fr.aX + fr.hv[this.aR] + " (" + fr.aY + cm.w + ") ", this.ba, true, fr.bX);
                er.x = this.bc;
                break;
            }
            case 1: {
                short s2 = 0;
                try {
                    s2 = Short.parseShort(this.bc.a.l());
                }
                catch (Exception exception) {
                    s2 = 0;
                }
                if (s2 < 1) {
                    return;
                }
                if (s2 > cm.w) {
                    er.a(fr.dh + cm.w);
                    break;
                }
                gr.a().a((byte)0, (byte)this.aR, s2);
                er.l();
                if (!cy.s.c_(7, 6)) break;
                ++cy.s.b;
                cy.s.e();
                break;
            }
            case 2: {
                gr.a().a((byte)0, (byte)this.aR, (short)1);
                if (cy.s.c_(7, 6)) {
                    ++cy.s.b;
                }
                er.l();
                break;
            }
            case 3: {
                short s3 = 0;
                try {
                    s3 = Short.parseShort(this.bc.a.l());
                }
                catch (Exception exception) {
                    s3 = 0;
                }
                if (s3 < 1) {
                    return;
                }
                if (s3 > cm.w) {
                    er.a(fr.dh + cm.w);
                    break;
                }
                er.c(s3 + fr.cF + fr.hv[this.aR] + fr.cE + this.d(s3), this.aY);
            }
        }
        super.a(n2, n3);
    }

    public void b(n n2) {
        int n3;
        int n4;
        int n5;
        int n6 = this.Y + 4;
        int n7 = this.X + 4;
        m.x.a(n2, fr.au + cm.w, n7, n6, 0, false);
        n6 += er.aj + 2;
        for (n5 = 0; n5 < fr.hv.length; ++n5) {
            n4 = this.X + this.aQ - this.aQ / 4 + this.aW;
            n3 = n6 + this.aU * n5 + this.aV;
            if (er.J) {
                dx.a(n2, n4 + 2 - this.aV / 2, n3 - 1 - this.aV / 2, 24 + this.aV, 13 + this.aV, 4);
            } else {
                n2.a(dx.af[12], 0, 0, 24 + this.aV, 13 + this.aV, 0, n4 + 2 - this.aV / 2, n3 - 1 - this.aV / 2, 0, false);
            }
            m.s.a(n2, fr.hv[n5] + ":", n4 - this.aV / 2 - this.aW - this.aQ / 2 - (er.K ? 4 : 0), n3, 0, true);
            m.s.a(n2, cm.y[0][n5] + "", n4 + 14, n3, 2, true);
            if (cm.y[1][n5] <= 0) continue;
            m.o.a(n2, "+" + cm.y[1][n5], n4 + 26 + this.aV, n3, 0, false);
        }
        n2.a(dx.ax[3]);
        if (!(this.aR == 4 || this.bb <= 0 && er.I || dx.ac != 1)) {
            n5 = this.X + this.aQ - this.aQ / 4 + this.aW + 2 - this.aV / 2;
            n4 = n6 + this.aU * this.aR + this.aV / 2 - 1;
            n2.b(n5, n4, 24 + this.aV, 13 + this.aV, false);
        }
        n6 += this.aU * fr.hv.length;
        n5 = dx.am;
        n4 = dx.an + dx.aa + 4;
        n3 = dx.al;
        int n8 = this.G - dx.aa - 6;
        if (dx.al > 0) {
            m.s.a(n2, fr.ch, dx.am + dx.al / 2, dx.an + dx.aa / 4, 2, false);
        }
        n2.e();
        n2.b(n5, n4, n3, n8);
        if (dx.al > 0) {
            er.a(n2);
            n2.a(dx.am, dx.an + dx.aa + 4, dx.al, this.G - dx.aa - 6);
            n2.a(dx.am, dx.an + dx.aa);
            n2.a(0, -df.aX.c);
            n7 = 4;
            n6 = 4;
        } else {
            if (!er.K && this.aR == 4) {
                if (df.aX.c > 0) {
                    n2.a(dx.af[7], 0, 0, 13, 8, 0, this.X + dx.U - 16, n6 - 2 + er.at % 3, 0, false);
                }
                if (df.aX.c < df.aX.g) {
                    n2.a(dx.af[7], 0, 8, 13, 8, 0, this.X + dx.U - 16, this.Y + dx.V - 10 - er.at % 3, 0, false);
                }
            }
            if (!er.K) {
                n2.a(this.X, n6 - 5, dx.U, this.Y + dx.V - n6 + 3);
                n5 = this.X;
                n4 = n6 - 5;
                n3 = dx.U;
                n8 = this.Y + dx.V - n6 + 3;
                n2.a(0, -df.aX.c);
            }
        }
        if (!er.K) {
            for (int i2 = 0; i2 < cy.g.Q.length; ++i2) {
                int n9;
                Object object;
                bg bg2 = cy.g.Q[i2];
                if (bg2.a >= 23 && bg2.a <= 26) continue;
                m m2 = m.x;
                m2 = dx.b(ax.e[bg2.a]);
                String string = ax.d[bg2.a] + ": " + ax.a((int)ax.f[bg2.a], bg2.b);
                m2.a(n2, string, n7, n6, 0, true);
                int n10 = 0;
                if (cy.g.dD != null) {
                    for (int i3 = 0; i3 < cy.g.dD.a(); ++i3) {
                        object = (bb)cy.g.dD.a(i3);
                        if (((bb)object).r == null) continue;
                        for (n9 = 0; n9 < ((bb)object).r.length; ++n9) {
                            if (bg2.a != ((bb)object).r[n9].a) continue;
                            n10 += ((bb)object).r[n9].b;
                        }
                    }
                }
                if (n10 != 0) {
                    String string2 = "";
                    object = m.C;
                    if (n10 > 0) {
                        string2 = " +" + ax.a((int)ax.f[bg2.a], n10);
                    } else {
                        string2 = " " + ax.a((int)ax.f[bg2.a], n10);
                        object = m.A;
                    }
                    n9 = m.x.a(string);
                    ((m)object).a(n2, " " + string2, n7 + n9, n6, 0, true);
                }
                n6 += er.aj;
            }
        } else {
            m.s.a(n2, fr.ch, n7 + dx.U / 2, n6 - er.aj / 2, 2, true);
        }
        n.a(n2);
        n2.d();
        n2.c();
    }

    public void h() {
        if (er.I) {
            this.bd.d();
            this.bd.b();
            df.aX.c = this.bd.i;
        } else {
            df.aX.a();
        }
        if (!er.I) {
            if (cm.w > 0 && this.aR != 4) {
                if (this.gU == null) {
                    this.gU = this.aX;
                }
            } else if (this.gU != null) {
                this.gU = null;
            }
        }
        if (this.bb > 0 && er.x == null) {
            --this.bb;
        }
    }

    public void a_() {
        if (dx.ac == 1) {
            if (this.aR == 4) {
                if (er.K) {
                    this.aR = 3;
                    er.b(this.be, fr.ch);
                } else if (er.ax[2]) {
                    this.aT -= er.aj;
                    if (this.aT < 0) {
                        this.aR = 3;
                    }
                    er.g(2);
                    df.aX.c(0, this.aT);
                } else if (er.ax[8]) {
                    this.aT += er.aj;
                    if (this.aT > this.aS) {
                        this.aT = this.aS;
                    }
                    er.g(8);
                    df.aX.c(0, this.aT);
                }
            } else {
                if (er.ax[2]) {
                    --this.aR;
                    er.g(2);
                } else if (er.ax[8]) {
                    ++this.aR;
                    er.g(8);
                } else if (er.ax[4] || er.ax[6]) {
                    dx.ac = 0;
                    er.g(4);
                    er.g(6);
                }
                int n2 = fr.hv.length - 1;
                if (this.aS > 0) {
                    ++n2;
                }
                this.aR = this.a(this.aR, n2, false);
                this.aT = 0;
            }
        }
        super.a_();
    }

    public void b_() {
        if (er.aa) {
            for (int i2 = 0; i2 < 4; ++i2) {
                int n2 = this.X + this.aQ - this.aQ / 4 + this.aW;
                int n3 = this.Y + er.aj + 4 + this.aU * i2 + this.aV + 2;
                if (!er.c(n2 - 2 - this.aV / 2, n3 - 5 - this.aV / 2, 32 + this.aV, 21 + this.aV)) continue;
                this.aR = i2;
                this.aX.a();
                er.aa = false;
                this.bb = 10;
                break;
            }
        }
        super.b_();
    }

    public String d(int n2) {
        String string = "";
        switch (this.aR) {
            case 0: {
                string = string + "\n" + fr.dI + this.e(2, n2);
                string = string + "\n" + fr.dJ + this.e(20, n2);
                if (cy.g.bK == 0) {
                    string = string + "\n" + fr.dK + "+" + 4 * n2;
                    string = string + "\n" + fr.dL + "+" + 4 * n2;
                    break;
                }
                if (cy.g.bK != 1) break;
                string = string + "\n" + fr.dK + "+" + 4 * n2;
                string = string + "\n" + fr.dM + "+" + 4 * n2;
                break;
            }
            case 1: {
                string = string + "\n" + fr.dO + this.e(2, n2);
                string = string + "\n" + fr.dP + this.e(10, n2);
                if (cy.g.bK == 3) {
                    string = string + "\n" + fr.dP + "+" + 22 * n2;
                    break;
                }
                if (cy.g.bK == 1) {
                    string = string + "\n" + fr.dP + "+" + 22 * n2;
                    break;
                }
                string = string + "\n" + fr.dP + "+" + 20 * n2;
                break;
            }
            case 2: {
                string = string + "\n" + fr.el + this.e(2, n2);
                if (cy.g.bK == 0) {
                    string = string + "\n" + fr.em + "+" + 320 * n2;
                    break;
                }
                if (cy.g.bK == 2) {
                    string = string + "\n" + fr.em + "+" + 310 * n2;
                    string = string + "\n" + fr.bG + "+" + 1 * n2;
                    break;
                }
                string = string + "\n" + fr.em + "+" + 300 * n2;
                if (cy.g.bK != 2) break;
                string = string + "\n" + fr.en + this.e(5, n2);
                break;
            }
            case 3: {
                string = string + "\n" + fr.eo + this.e(2, n2);
                if (cy.g.bK == 2) {
                    string = string + "\n" + fr.bG + "+" + 11 * n2;
                    string = string + "\n" + fr.dK + "+" + 4 * n2;
                    string = string + "\n" + fr.ep + "+" + 4 * n2;
                    string = string + "\n" + fr.dK + this.e(18, n2);
                    string = string + "\n" + fr.ep + this.e(18, n2);
                    break;
                }
                if (cy.g.bK == 3) {
                    string = string + "\n" + fr.bG + "+" + 11 * n2;
                    string = string + "\n" + fr.dK + "+" + 4 * n2;
                    string = string + "\n" + fr.dN + "+" + 4 * n2;
                    string = string + "\n" + fr.dK + this.e(18, n2);
                    string = string + "\n" + fr.dN + this.e(18, n2);
                    break;
                }
                string = string + "\n" + fr.bG + "+" + 10 * n2;
            }
        }
        return string;
    }

    public String e(int n2, int n3) {
        String string = "";
        int n4 = n2 * n3;
        string = n4 % 100 == 0 ? "+" + n4 / 100 + "%" : (n4 % 10 == 0 ? "+" + n4 / 100 + "." + n4 % 100 / 10 + "%" : "+" + n4 / 100 + "." + n4 % 100 / 10 + "" + n4 % 10 + "%");
        return string;
    }
}

