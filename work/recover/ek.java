/*
 * Decompiled with CFR 0.152.
 */
public class ek
extends dx {
    ec aQ = new ec();
    int aR;
    int aS;
    int aT;
    static ek aU;
    int aV;
    int aW;
    int aX;
    int aY;
    int aZ = 0;
    eo ba;
    eo bb;
    eo bc;
    eo bd;
    int be;
    int bf;
    public static String[] bg;
    t bh = new t("TabQuest vecListCmd");
    bl bi;
    boolean bj = false;
    int bk = 0;

    public ek(String string) {
        this.a = (byte)4;
        aU = this;
        this.Z = "";
        this.aY = er.aj;
        if (er.I) {
            this.aY = er.ai;
        }
        this.X = this.D + dx.aa + dx.ab * 3;
        this.Y = this.E + er.af / 5 + dx.aa;
        this.b();
        this.ba = new eo(fr.aI, 0, this);
        this.bb = new eo(fr.aH, 1, this);
        this.bc = new eo(fr.al, -1, this);
        this.bd = new eo(fr.aC, 2, this);
        int n2 = dx.an + this.G;
        int n3 = dx.am;
        this.bd.a(n3 + dx.al / 2, n2 - 15, null, this.bd.a);
        if (dx.aq) {
            this.bd.a(this.bd.r, n2 - 10, dh.P, this.bd.a);
        }
        if (er.I) {
            this.bc.a = fr.ac;
        }
    }

    public void b() {
        this.a(true);
        this.aV = (dx.U - this.aW * 2) / 2;
        if (!er.I) {
            this.gT = this.bc;
        }
        this.aJ = null;
        this.aD = null;
        this.aF = null;
        this.bi = null;
        this.ap = null;
        super.b();
    }

    public void c() {
        dx.ac = 0;
        this.aR = 0;
        super.c();
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                dg.f().a();
                break;
            }
            case 1: {
                bl bl2 = this.i();
                if (bl2 == null) break;
                er.a(bl2);
                break;
            }
            case -1: {
                this.c();
                break;
            }
            case 2: {
                if (this.bi == null) {
                    return;
                }
                er.c(fr.aO + this.bi.u, new eo(fr.aC, 3, this));
                break;
            }
            case 3: {
                if (this.bi == null) {
                    return;
                }
                gr.a().a((short)this.bi.n, (byte)(!this.bi.t ? 1 : 0), (byte)2);
                s.b("huy nhiem vu ");
                this.a(true);
                er.l();
            }
        }
        super.a(n2, n3);
    }

    public bl i() {
        bl bl2;
        block12: {
            int n2;
            block11: {
                bl2 = null;
                n2 = bl.k.a();
                if (this.aR < 0 || this.aR >= n2 + bl.l.a()) {
                    return null;
                }
                if (this.aR >= n2) break block11;
                bl2 = (bl)bl.k.a(this.aR);
                bl2.C = bl2.w;
                if (bl2.m == 0 || bl2.m == 1) {
                    bl2.C = bl2.C + "\n " + fr.dx;
                    for (int i2 = 0; i2 < bl2.D.length; ++i2) {
                        String string = "";
                        if (bl2.m == 1) {
                            am am2 = bi.b(bl2.D[i2]);
                            if (am2 != null) {
                                string = am2.e;
                            }
                        } else if (bg != null) {
                            string = bg[bl2.D[i2]];
                        }
                        bl2.C = bl2.C + "\n " + string + (string.equals("") ? "" : ": ") + bl2.F[i2] + "/" + bl2.E[i2];
                    }
                }
                break block12;
            }
            bl2 = (bl)bl.l.a(this.aR - n2);
            bl2.C = bl2.w;
            if (bl2.m != 0 && bl2.m != 1) break block12;
            bl2.C = bl2.C + "\n " + fr.dx;
            for (int i3 = 0; i3 < bl2.D.length; ++i3) {
                String string = "";
                if (bl2.m == 1) {
                    am am3;
                    string = "";
                    if (bi.b(bl2.D[i3]) != null && (am3 = bi.b(bl2.D[i3])) != null) {
                        string = am3.e;
                    }
                } else {
                    string = bg[bl2.D[i3]];
                }
                bl2.C = bl2.C + "\n " + string + (string.equals("") ? "" : ": ") + bl2.F[i3] + "/" + bl2.E[i3];
            }
        }
        return bl2;
    }

    public void j() {
        if (dx.al == 0) {
            return;
        }
        this.bh.b();
        this.bi = this.i();
        if (this.bi != null) {
            this.aJ = this.bi.u;
            this.aD = m.x.b(this.bi.C, dx.al - 8);
            int n2 = this.bi.C.length() * er.aj - (dx.W - eo.x * 2);
            if (n2 < 0) {
                n2 = 0;
            }
            this.ap = new du(dx.am, dx.an, dx.al, dx.W, 0, 0, n2);
            if (er.I) {
                this.bh.a(this.bd);
            }
            this.aF = null;
        } else {
            this.aJ = null;
            this.aD = null;
            this.aF = null;
            this.bi = null;
        }
    }

    public void b(n n2) {
        Object object;
        int n3;
        int n4 = this.D + dx.aa + dx.ab * 3 + this.aV;
        int n5 = this.E + er.af / 5 + dx.ab;
        if (this.aZ == 0) {
            this.b(n2, n4 + this.aW, n5 - 1, this.aW);
            m.x.a(n2, fr.hF[1], n4 + this.aW + this.aW / 2, n5 + dx.aa / 2 - 7, 2, false);
        } else {
            this.b(n2, n4, n5 - 1, this.aW);
            m.x.a(n2, fr.hF[0], n4 + this.aW / 2, n5 + dx.aa / 2 - 7, 2, false);
            n4 += this.aW;
        }
        this.aX = n4;
        this.a(n2, this.aX, n5 - 1, this.aW);
        m m2 = m.s;
        if (dx.ac == 0) {
            m2 = m.x;
        }
        m2.a(n2, fr.hF[this.aZ], this.aX + this.aW / 2, n5 + dx.aa / 2 - 7, 2, false);
        n2.a(this.X, this.Y, dx.U, dx.V);
        n2.a(0, -df.aX.c);
        n5 = this.Y + 4;
        n4 = this.X + 4;
        int n6 = 0;
        if (this.aS == 0) {
            this.a(n2, n4 + dx.U / 2 - 4, n5 + dx.ab);
            n5 += this.aY;
        } else if (this.aZ == 1) {
            for (n3 = 0; n3 < bl.j.a(); ++n3) {
                if (dx.ac == 1 && this.aR == n3) {
                    n2.a(ez.hf, 0, 0, 12, 16, 4, n4 - er.at % 3, n5, 0, true);
                }
                object = (bl)bl.j.a(n3);
                m.s.a(n2, ((bl)object).u, n4 + 18, n5, 0, true);
                if (dx.ac == 1 && this.aR == n3) {
                    for (int i2 = 0; i2 < ((bl)object).z.length; ++i2) {
                        m.x.a(n2, ((bl)object).z[i2], n4 + 25, n5 += er.aj, 0, true);
                    }
                }
                n5 += this.aY;
                ++n6;
            }
        } else {
            if (bl.k.a() > 0) {
                ez.a(n2, fr.ax, n4, n5, 0);
                n5 += this.aY;
                for (n3 = 0; n3 < bl.k.a(); ++n3) {
                    if (dx.ac == 1 && this.aR == n6) {
                        n2.a(ez.hf, 0, 0, 12, 16, 4, n4 - er.at % 3, n5, 0, false);
                    }
                    object = (bl)bl.k.a(n3);
                    m.s.a(n2, ((bl)object).u, n4 + 18, n5, 0, false);
                    n5 += this.aY;
                    ++n6;
                }
            }
            if (bl.l.a() > 0) {
                ez.a(n2, fr.ay, n4, n5, 0);
                n5 += this.aY;
                for (n3 = 0; n3 < bl.l.a(); ++n3) {
                    object = (bl)bl.l.a(n3);
                    if (dx.ac == 1 && this.aR == n6) {
                        n2.a(ez.hf, 0, 0, 12, 16, 4, n4 - er.at % 3, n5, 0, false);
                    }
                    m.s.a(n2, ((bl)object).u, n4 + 18, n5, 0, false);
                    n5 += this.aY;
                    ++n6;
                }
            }
        }
        n5 += this.aY / 2;
        if (dx.ac == 1 && this.aR == n6) {
            n2.a(dx.ax[3]);
            n2.c(this.X + dx.U / 2 - 49, n5 - 1, 98, 18, false);
        }
        this.be = this.X + dx.U / 2 - 48;
        this.bf = n5;
        if (er.J) {
            dx.a(n2, this.be, this.bf, 96, 16, 4);
        } else {
            for (n3 = 0; n3 < 4; ++n3) {
                n2.a(dx.af[8], 0, 0, 24, 16, 0, this.be + 24 * n3, this.bf, 0, false);
            }
        }
        m.x.a(n2, fr.az, this.X + dx.U / 2, n5 + 2, 2, false);
        if (dx.al > 0 && dx.ac == 1 && this.aJ != null) {
            this.a(n2);
            if (this.bh != null) {
                for (n3 = 0; n3 < this.bh.a(); ++n3) {
                    object = (eo)this.bh.a(n3);
                    ((eo)object).a(n2, ((eo)object).r, ((eo)object).s);
                }
            }
        }
        n2.c();
    }

    public void a(n n2) {
        int n3;
        int n4 = 4;
        dm.g = 10;
        er.a(n2);
        int n5 = dx.am;
        int n6 = n3 = dx.an;
        dx.a(n2, n5 + dx.al / 2, n6 + dx.aa / 2 - 5, dx.al, this.aJ, this.aL);
        n2.a(n5 + 1, n6 + 1, dx.al - 2, this.G - 2);
        n2.e();
        n2.b(n5, n6 + dx.aa + 2 - er.aj + (dx.aa - er.aj + er.aj / 4), dx.al, dx.W - dx.aa - 2 - eo.x / 2);
        er.a(n2);
        this.aQ.a(this.aD.length + 2, er.aj + 2, n5, (n6 += dx.aa - er.aj + er.aj / 4) + dx.aa + 2 - er.aj * 2, dx.al, dx.W + er.aj, true, 1);
        this.aQ.a(n2, n5, n6 + dx.aa + 2 - er.aj, dx.al, dx.W - dx.aa - 2 - eo.x / 2);
        if (this.aD != null) {
            for (int i2 = 0; i2 < this.aD.length; ++i2) {
                if (this.aD[i2] == null) continue;
                m m2 = null;
                m2 = this.aG != null ? dx.b(this.aG[i2]) : m.x;
                m2.a(n2, this.aD[i2], n5 + n4, n6 + 2 + (i2 + 1) * er.aj, 0, true);
                if (this.aE == null) continue;
                int n7 = m2.a(this.aD[i2]) + 5;
                m2 = dx.b(this.aH[i2]);
                m2.a(n2, this.aE[i2], n5 + n7 + n4, n6 + 2 + (i2 + 1) * er.aj, 0, true);
            }
        }
        n.a(n2);
        n2.d();
        n2.c();
        er.a(n2);
    }

    public void a(n n2, int n3, int n4, int n5) {
        if (er.J) {
            dx.a(n2, n3, n4, n5, 32, 2);
        } else {
            for (int i2 = 0; i2 <= n5 / 32; ++i2) {
                if (i2 == 0) {
                    n2.a(dx.af[9], n3, n4, 0, false);
                    continue;
                }
                if (i2 == n5 / 32) {
                    n2.a(dx.af[9], 0, 0, 32, 32, 2, n3 + n5 - 32, n4, 0, false);
                    continue;
                }
                n2.a(dx.af[2], n3 + i2 * 32, n4, 0, false);
            }
        }
    }

    public void b(n n2, int n3, int n4, int n5) {
        if (er.J) {
            dx.a(n2, n3, n4, n5, dx.aa - dx.ab + 1, 3);
        } else {
            for (int i2 = 0; i2 <= n5 / 32; ++i2) {
                if (i2 == 0) {
                    n2.a(dx.af[11], 0, 0, 32, dx.aa - dx.ab + 1, 0, n3, n4, 0, false);
                    continue;
                }
                if (i2 == n5 / 32) {
                    n2.a(dx.af[11], 0, 0, 32, dx.aa - dx.ab + 1, 2, n3 + n5 - 32, n4, 0, false);
                    continue;
                }
                n2.a(dx.af[10], 0, 0, 32, dx.aa - dx.ab + 1, 0, n3 + i2 * 32, n4, 0, false);
            }
        }
    }

    public void h() {
        ed ed2 = this.aQ.b();
        if (ed2.a || ed2.c) {
            // empty if block
        }
        if (ed2.c || er.e(5)) {
            // empty if block
        }
        this.aQ.c();
        df.aX.a();
        super.h();
    }

    public void a_() {
        if (dx.ac == 1) {
            int n2 = this.aR--;
            if (er.ax[2]) {
                er.g(2);
            } else if (er.ax[8]) {
                ++this.aR;
                er.g(8);
            }
            if (er.ax[4]) {
                if (this.aZ == 0) {
                    dx.ac = 0;
                    this.aR = 0;
                } else {
                    this.aZ = 0;
                    this.a(true);
                }
                er.g(4);
            } else if (er.ax[6]) {
                if (this.aZ == 1) {
                    this.aZ = 0;
                    this.a(true);
                } else {
                    this.aZ = 1;
                    this.a(true);
                }
                er.g(6);
            }
            this.aR = this.aS > 0 ? this.a(this.aR, this.aS, true) : 0;
            this.j();
            if (this.aZ == 1) {
                if (!er.I) {
                    if (this.aR < this.aS) {
                        if (this.gU != null) {
                            this.gU = null;
                        }
                    } else if (this.gU != this.ba) {
                        this.gU = this.ba;
                        dm.g = 10;
                    }
                    if (this.gS != null) {
                        this.gS = null;
                    }
                }
                if (n2 != this.aR) {
                    this.a(false);
                    if (this.aR == this.aS) {
                        df.aX.c(0, df.aX.g);
                    } else {
                        bl bl2 = (bl)bl.j.a(this.aR);
                        df.aX.c(0, this.aR * this.aY + bl2.z.length * er.aj - dx.V / 2);
                    }
                }
            } else if (this.aR < this.aS) {
                if (!er.I) {
                    if (this.gU != this.bb) {
                        this.gU = this.bb;
                        dm.g = 10;
                    }
                    if (n2 != this.aR) {
                        df.aX.c(0, (this.aR + 2) * this.aY - dx.V / 2);
                    }
                }
            } else if (this.gU != this.ba && !er.I) {
                this.gU = this.ba;
                dm.g = 10;
                if (n2 != this.aR) {
                    df.aX.c(0, df.aX.g);
                }
                if (this.gS != null) {
                    this.gS = null;
                }
            }
        }
        super.a_();
    }

    public void a(boolean bl2) {
        dm.g = 10;
        int n2 = 0;
        if (this.aZ == 0) {
            this.aS = bl.k.a() + bl.l.a();
            n2 = this.aS + (bl.k.a() > 0 ? 1 : 0) + (bl.l.a() > 0 ? 1 : 0) + 2;
        } else {
            this.aS = bl.j.a();
            if (this.aR < this.aS) {
                bl bl3 = (bl)bl.j.a(this.aR);
                n2 = this.aS + 2 + bl3.z.length;
            } else {
                n2 = this.aS + 2;
            }
        }
        this.aT = n2 * this.aY - dx.V + 5;
        if (this.aT < 0) {
            this.aT = 0;
        }
        this.aW = dx.aa * 3;
        if (bl2) {
            df.aX.a(0, this.aT, 0, 0);
        } else {
            df.aX.g = this.aT;
        }
    }

    private void a(n n2, int n3, int n4) {
        m.x.a(n2, fr.gt, n3, n4, 2, false);
    }

    public void b_() {
        int n2;
        int n3;
        if (er.aa) {
            n3 = this.D + dx.aa + dx.ab * 3 + this.aV;
            n2 = this.E + er.af / 5 + dx.ab;
            if (er.c(n3, n2, this.aW, dx.aa - dx.ab + 1)) {
                if (this.aZ != 0) {
                    this.aZ = 0;
                    this.a(true);
                }
                er.aa = false;
            } else if (er.c(n3 + this.aW, n2, this.aW, dx.aa - dx.ab + 1)) {
                if (this.aZ != 1) {
                    this.aZ = 1;
                    this.a(true);
                }
                er.aa = false;
            }
        }
        if (er.aa && er.c(this.be, this.bf - df.aX.c - 4, 96, 24)) {
            er.aa = false;
            this.ba.a();
        }
        if (this.aS > 0) {
            if (er.b(this.X, this.Y, dx.U, dx.V)) {
                if (this.aZ == 0) {
                    n3 = this.Y + 4 + this.aY;
                    n2 = (er.aq - n3 + df.aX.c) / this.aY;
                    if (bl.k.a() > 0 && bl.l.a() > 0) {
                        if (n2 == bl.k.a()) {
                            n2 = -1;
                        } else if (n2 > bl.k.a()) {
                            --n2;
                        }
                    }
                    if (n2 > -1 && n2 <= this.aS) {
                        if (n2 == this.aR) {
                            if (dx.al == 0 && this.aR < this.aS) {
                                this.bb.a();
                            }
                        } else {
                            this.aR = n2;
                            this.aR = this.a(this.aR, this.aS, false);
                        }
                        er.aa = false;
                    }
                    this.j();
                } else {
                    n3 = (er.aq - this.Y + df.aX.c) / this.aY;
                    if (n3 < this.aR) {
                        this.aR = n3;
                    } else if (this.aR < this.aS) {
                        bl bl2 = (bl)bl.j.a(this.aR);
                        int n4 = this.Y + this.aR * this.aY + bl2.z.length * er.aj;
                        if (n4 < er.aq + df.aX.c) {
                            this.aR = n3 = (er.aq + df.aX.c - n4) / this.aY + this.aR;
                            this.aR = this.a(this.aR, this.aS, false);
                            er.aa = false;
                        }
                    }
                    this.j();
                }
            }
            if (er.ab) {
                if (this.aT > 0 && er.ar > this.X && er.ar < this.X + dx.U && er.as > this.Y && er.as < this.Y + dx.V) {
                    if (!this.bj) {
                        this.bj = true;
                        this.bk = df.aX.c;
                    } else {
                        df.aX.e = this.bk + er.as - er.aq;
                        if (df.aX.e > df.aX.g) {
                            df.aX.e = df.aX.g;
                        }
                        if (df.aX.e < 0) {
                            df.aX.e = 0;
                        }
                        dm.g = 10;
                    }
                }
            } else {
                this.bj = false;
                this.bk = 0;
            }
            if (this.bh != null && dx.ac == 1 && this.aJ != null) {
                for (n3 = 0; n3 < this.bh.a(); ++n3) {
                    eo eo2 = (eo)this.bh.a(n3);
                    eo2.c();
                }
            }
        }
        super.b_();
    }

    static {
        bg = null;
    }
}

