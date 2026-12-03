/*
 * Decompiled with CFR 0.152.
 */
public class eh
extends dx {
    public static final byte aQ = 0;
    public static final byte aR = 1;
    private final int aU = 20;
    private final int aV = 30;
    private final int aW = 16;
    private int aX;
    private int aY;
    private int aZ = 12;
    private int ba = 140;
    private int bb = 6;
    private int bc = 6;
    private int bd;
    private int be = 60;
    private int bf = 0;
    private int bg;
    private int bh;
    private int bi;
    private int bj;
    private static boolean bk;
    private static boolean bl;
    private boolean bm;
    private boolean bn;
    public static boolean aS;
    private fv[] bo;
    private fv[] bp;
    private fv[] bq;
    private fv br;
    private static eo bs;
    private static eo bt;
    private static eo bu;
    private static eo bv;
    private static eo bw;
    private static t bx;
    private t by = new t("TabLottery vecEffEnd");
    private t bz = new t("TabLottery vecRewardList");
    private int[] bA = new int[]{-1, -1, -1, -1};
    private fv bB;
    private fv bC;
    private fv bD;
    private fv bE;
    private float bF;
    private float bG;
    private float bH;
    private int bI;
    private int bJ;
    private static byte bK;
    private static byte bL;
    private int bM;
    private du bN;
    public static boolean aT;

    public static void a(byte by2) {
        bK = by2;
        eh.i();
    }

    public static void b(byte by2) {
        bL = by2;
    }

    private static void i() {
        if (er.I) {
            bx.b();
            if (bK == 0) {
                bx.a(bt);
            } else if (bk) {
                bx.a(bu);
                bx.a(bv);
            } else if (!bl) {
                bx.a(bs);
            }
        }
    }

    public eh(String string, t t2, byte by2) {
        this.Z = string;
        bk = false;
        bl = false;
        this.bm = false;
        aS = false;
        this.bn = true;
        aT = false;
        this.bg = 0;
        this.bF = 0.0f;
        this.bG = 1.0f;
        this.bH = 1.0f;
        this.bh = -1;
        this.bi = -1;
        this.bM = -1;
        bL = (byte)-1;
        this.bz = t2;
        bK = by2;
        this.a = 0;
        this.X = this.D + dx.aa + dx.ab * 3;
        this.Y = this.E + er.af / 5 + dx.aa;
        this.aX = (dx.U - 8) / 32;
        this.aY = (dx.V - 8) / 32;
        this.bq = new fv[5];
        this.bq[0] = new fv(this.X + dx.U / 2 - 52, this.Y + dx.V / 2 - 16);
        this.bq[1] = new fv(this.X + dx.U / 2 - 32, this.Y + dx.V / 2 + 45);
        this.bq[2] = new fv(this.X + dx.U / 2 + 32, this.Y + dx.V / 2 + 45);
        this.bq[3] = new fv(this.X + dx.U / 2 + 52, this.Y + dx.V / 2 - 16);
        this.bq[4] = new fv(this.X + dx.U / 2, this.Y + dx.V / 2 - 52);
        this.bo = new fv[5];
        this.bo[0] = new fv(this.X + dx.U / 2 - 52, this.Y + dx.V / 2 - 16);
        this.bo[1] = new fv(this.X + dx.U / 2 - 32, this.Y + dx.V / 2 + 45);
        this.bo[2] = new fv(this.X + dx.U / 2 + 32, this.Y + dx.V / 2 + 45);
        this.bo[3] = new fv(this.X + dx.U / 2 + 52, this.Y + dx.V / 2 - 16);
        this.bo[4] = new fv(this.X + dx.U / 2, this.Y + dx.V / 2 - 52);
        this.bp = new fv[5];
        this.bp[0] = new fv(this.X + dx.U / 2 - 52, this.Y + dx.V / 2 - 16);
        this.bp[1] = new fv(this.X + dx.U / 2 - 32, this.Y + dx.V / 2 + 45);
        this.bp[2] = new fv(this.X + dx.U / 2 + 32, this.Y + dx.V / 2 + 45);
        this.bp[3] = new fv(this.X + dx.U / 2 + 52, this.Y + dx.V / 2 - 16);
        this.bp[4] = new fv(this.X + dx.U / 2, this.Y + dx.V / 2 - 52);
        this.br = new fv(this.X + dx.U / 2, this.Y + dx.V / 2);
        bs = new eo(fr.gX, 0, this);
        bt = new eo(fr.ab, 1, this);
        bu = new eo(fr.ha, 2, this);
        bv = new eo(fr.gY, 4, this);
        bw = new eo(fr.ab, 3, this);
        this.ak = new eo(fr.al, -1, this);
        if (er.I) {
            this.ak.a = fr.ac;
        }
        if (dx.al > 0) {
            int n2 = dx.an + this.G;
            int n3 = dx.am;
            if (dx.aq) {
                bs.a(n3 + dx.al / 2, n2 - 10, dh.P, eh.bs.a);
                bt.a(n3 + dx.al / 2, n2 - 10, dh.P, eh.bt.a);
                bu.a(n3 + dx.al / 2 - 30, n2 - 10, dh.P, eh.bu.a);
                bv.a(n3 + dx.al / 2 + 30, n2 - 10, dh.P, eh.bv.a);
            } else {
                bs.a(n3 + dx.al / 2, n2 - 15, null, eh.bs.a);
                bt.a(n3 + dx.al / 2, n2 - 15, null, eh.bt.a);
                bu.a(n3 + dx.al / 2 - 42, n2 - 15, null, eh.bu.a);
                bv.a(n3 + dx.al / 2 + 42, n2 - 15, null, eh.bv.a);
            }
        } else if (er.I) {
            bs.a(eo.w / 2 + 2, er.af - eo.x / 2 - 2, null, eh.bs.a);
            bt.a(eo.w / 2 + 2, er.af - eo.x / 2 - 2, null, eh.bt.a);
            bu.a(eo.w / 2 + 2 - 42, er.af - eo.x / 2 - 2, null, eh.bu.a);
            bv.a(eo.w / 2 + 2 + 42, er.af - eo.x / 2 - 2, null, eh.bv.a);
        }
        this.b();
    }

    public void b() {
        this.bN = new du(this.X, this.Y, dx.U, dx.V, 0, 0, df.aX.g);
        eh.i();
        if (!er.I) {
            this.gU = bt;
            this.gT = this.ak;
        }
        this.by.b();
        this.ar = p.c("/interface/rebuild.img");
    }

    public void b(n n2) {
        if (bK == 0) {
            this.a(n2);
        } else if (bK == 1) {
            this.c(n2);
            m.s.a(n2, fr.hs, this.X + 5, this.Y + 5, 0, false);
        }
    }

    private void a(n n2) {
        try {
            Object object;
            int n3;
            er.a(n2);
            n2.a(this.X - dx.ab, this.Y, dx.U + dx.ab * 2, dx.V - dx.ab / 2 + 1);
            n2.e();
            n2.b(this.X - dx.ab, this.Y, dx.U + dx.ab * 2, dx.V - dx.ab / 2 + 1);
            n2.a(-df.aX.b, -df.aX.c);
            for (n3 = 0; n3 < this.bz.a(); ++n3) {
                object = (ax)this.bz.a(n3);
                if (object == null) continue;
                if (((ax)object).u == 7) {
                    bh bh2 = ax.c(((ax)object).V);
                    if (bh2 != null) {
                        ((ax)object).a(bh2.g, bh2.t, 7, bh2.q, bh2.Z, bh2.h, (short)bh2.Y, bh2.B, (short)1, bh2.y, bh2.z);
                        ((ax)object).a(n2, this.X + dx.aa / 2 + n3 % this.bb * dx.aa, this.Y + dx.aa / 2 + n3 / this.bb * dx.aa, dx.aa, 0, 0);
                        if (((ax)object).p <= 0) continue;
                        n2.a(ez.hh, 0, 0, dx.aa - 1, dx.aa - 1, 0, this.X + dx.aa / 2 + n3 % this.bb * dx.aa, this.Y + dx.aa / 2 + n3 / this.bb * dx.aa, 3, true);
                        continue;
                    }
                    ax.d(((ax)object).V);
                    continue;
                }
                ((ax)object).a(n2, this.X + dx.aa / 2 + n3 % this.bb * dx.aa, this.Y + dx.aa / 2 + n3 / this.bb * dx.aa, dx.aa, 0, 0);
                if (((ax)object).p <= 0) continue;
                n2.a(ez.hh, 0, 0, dx.aa - 1, dx.aa - 1, 0, this.X + dx.aa / 2 + n3 % this.bb * dx.aa, this.Y + dx.aa / 2 + n3 / this.bb * dx.aa, 3, true);
            }
            n2.a(dx.ax[1]);
            n2.b(this.X, this.Y, dx.U, dx.aa * this.bc, true);
            for (n3 = 0; n3 < this.bb / 2; ++n3) {
                n2.b(this.X + dx.aa + n3 * dx.aa * 2, this.Y, (int)dx.aa, dx.aa * this.bc, true);
            }
            for (n3 = 0; n3 < this.bc / 2; ++n3) {
                n2.b(this.X, this.Y + dx.aa + n3 * dx.aa * 2, dx.U, (int)dx.aa, true);
            }
            if (this.bj > -1 && dx.ac == 1) {
                n2.a(dx.ax[2]);
                n2.b(this.X + this.bj % this.bb * dx.aa + 1, this.Y + this.bj / this.bb * dx.aa + 1, dx.aa - 2, dx.aa - 2, true);
                n2.a(dx.ax[3]);
                n2.b(this.X + this.bj % this.bb * dx.aa, this.Y + this.bj / this.bb * dx.aa, (int)dx.aa, (int)dx.aa, true);
            }
            n.a(n2);
            n2.d();
            n2.c();
            if (!er.t.a && er.x == null && er.y == null && dx.ac == 1 && dx.aC > dx.ao) {
                this.a(n2, false);
                if (bx != null) {
                    for (n3 = 0; n3 < bx.a(); ++n3) {
                        object = (eo)bx.a(n3);
                        ((eo)object).a(n2, ((eo)object).r, ((eo)object).s);
                    }
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private void c(n n2) {
        try {
            Object object;
            int n3;
            n2.c(this.X + 2, this.Y + 2, dx.U - 4, dx.V - 4, true);
            if (er.J) {
                dx.a(n2, this.X + 4, this.Y + 4, dx.U - 8, dx.V - 8, 4);
            } else {
                this.d(n2);
            }
            n2.a(this.ar, this.X + dx.U / 2 - 54, this.Y + dx.V / 2 - 52, 0, true);
            n2.a(this.ar, 0, 0, 54, 105, 2, this.X + dx.U / 2, this.Y + dx.V / 2 - 52, 0, true);
            ax ax2 = (ax)this.bz.a(this.bj);
            if (aS || ax2 != null) {
                // empty if block
            }
            for (n3 = 0; n3 < this.bp.length; ++n3) {
                if (this.bM == -1) {
                    n2.a(ez.hp, (int)this.bp[n3].a, (int)this.bp[n3].b, 3, true);
                } else if (aT) {
                    if (bL == n3) {
                        n2.a(ez.hk, (int)this.bq[n3].a, (int)this.bq[n3].b, 3, true);
                        ax2.a(n2, (int)this.bq[n3].a, (int)this.bq[n3].b, 20, 0, 0);
                    } else {
                        n2.a(ez.hp, (int)this.bq[n3].a, (int)this.bq[n3].b, 3, true);
                    }
                } else if (bL == n3) {
                    n2.a(ez.hk, (int)this.bq[n3].a, (int)this.bq[n3].b, 3, true);
                    ax2.a(n2, (int)this.bq[n3].a, (int)this.bq[n3].b, 20, 0, 0);
                } else {
                    if (this.bM == n3) continue;
                    n2.a(ez.hp, (int)this.bq[n3].a, (int)this.bq[n3].b, 3, true);
                }
                if (er.I || !this.bm || this.bi <= -1) continue;
                if (bj.cB == 0) {
                    bj.cB = p.a(bj.dy.a);
                    bj.cC = p.b(bj.dy.a) / 10;
                }
                n2.a(bj.dy, 0, 0, bj.cB, bj.cC, 0, (int)this.bq[this.bi].a, (int)this.bq[this.bi].b - er.at % 5 - 10, 3, true);
            }
            for (n3 = 0; n3 < this.by.a(); ++n3) {
                object = (ae)this.by.a(n3);
                ((ae)object).a(n2);
            }
            if (!(er.t.a || er.x != null || er.y != null || dx.ac != 1 && dx.al <= 0 || bx == null)) {
                for (n3 = 0; n3 < bx.a(); ++n3) {
                    object = (eo)bx.a(n3);
                    ((eo)object).a(n2, ((eo)object).r, ((eo)object).s);
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private void d(n n2) {
        for (int i2 = 0; i2 <= this.aX; ++i2) {
            for (int i3 = 0; i3 <= this.aY; ++i3) {
                this.aZ = 12;
                if (i3 == 0) {
                    this.aZ = 12;
                }
                if (i2 == this.aX) {
                    if (i3 == this.aY) {
                        n2.a(dx.af[this.aZ], this.X + 4 + (dx.U - 8) - 32, this.Y + 4 + dx.V - 8 - 32, 0, true);
                        continue;
                    }
                    n2.a(dx.af[this.aZ], this.X + 4 + (dx.U - 8) - 32, this.Y + 4 + i3 * 32, 0, true);
                    continue;
                }
                if (i3 == this.aY) {
                    n2.a(dx.af[this.aZ], this.X + 4 + i2 * 32, this.Y + 4 + dx.V - 8 - 32, 0, true);
                    continue;
                }
                n2.a(dx.af[this.aZ], this.X + 4 + i2 * 32, this.Y + 4 + i3 * 32, 0, true);
            }
        }
    }

    public void h() {
        try {
            if (bK == 0) {
                if (dx.ac == 1) {
                    if (this.ap != null) {
                        this.ap.d();
                    }
                    if (er.I) {
                        this.bN.d();
                    } else {
                        df.aX.a();
                    }
                    t t2 = this.bz;
                    if (t2.a() == 0) {
                        dx.ac = 0;
                        return;
                    }
                    this.a(t2, this.bj);
                } else {
                    dx.aC = 0;
                }
            } else if (bK == 1) {
                for (int i2 = 0; i2 < this.by.a(); ++i2) {
                    ae ae2 = (ae)this.by.a(i2);
                    ae2.d();
                    if (!ae2.dt) continue;
                    this.by.d(ae2);
                }
                if (this.bh > -1) {
                    z z2 = new z(34, (int)this.bq[this.bh].a, (int)this.bq[this.bh].b);
                    this.by.a(z2);
                    gr.a().d((byte)2, (byte)this.bh);
                    this.bM = this.bh;
                    this.bh = -1;
                    this.bm = false;
                    bk = true;
                    eh.i();
                }
                if (!aS) {
                    fv fv2 = fv.b(this.br, this.bo[bL]);
                    fv2.b();
                    this.bH += 0.5f;
                    this.br.a(fv2.a * this.bH, fv2.b * this.bH);
                    if (this.a(this.br, this.bo[bL])) {
                        bL = (byte)-1;
                        aS = true;
                    }
                }
                if (this.bg >= 30) {
                    bl = false;
                }
                if (bl) {
                    er.aa = false;
                    this.bn = true;
                    this.bm = true;
                    if (this.bn) {
                        int n2 = 0;
                        int n3 = 2;
                        if (this.bg > 16) {
                            n2 = fa.d(0, 2);
                        }
                        n3 = n2 == 0 ? 2 : 4;
                        int n4 = 0;
                        while (n4 < n3) {
                            boolean bl2 = false;
                            int n5 = fa.d(0, 5);
                            for (int i3 = 0; i3 < this.bA.length; ++i3) {
                                if (n5 != this.bA[i3]) continue;
                                bl2 = true;
                            }
                            if (bl2) continue;
                            this.bA[n4] = n5;
                            ++n4;
                        }
                        this.bB = fv.b(this.bp[this.bA[0]], this.bp[this.bA[1]]);
                        this.bC = fv.b(this.bp[this.bA[1]], this.bp[this.bA[0]]);
                        this.bB.b();
                        this.bC.b();
                        if (this.bA[2] > -1 && this.bA[3] > -1) {
                            this.bD = fv.b(this.bp[this.bA[2]], this.bp[this.bA[3]]);
                            this.bE = fv.b(this.bp[this.bA[3]], this.bp[this.bA[2]]);
                            this.bD.b();
                            this.bE.b();
                        }
                        this.bn = false;
                        this.bF = this.bg < 16 ? (float)this.bg : 16.0f;
                    } else {
                        if (this.bF < 16.0f) {
                            this.bF += this.bG;
                        }
                        this.bp[this.bA[0]].a(this.bB.a * this.bF, this.bB.b * this.bF);
                        this.bp[this.bA[1]].a(this.bC.a * this.bF, this.bC.b * this.bF);
                        if (this.bA[2] > -1 && this.bA[3] > -1) {
                            this.bp[this.bA[2]].a(this.bD.a * this.bF, this.bD.b * this.bF);
                            this.bp[this.bA[3]].a(this.bE.a * this.bF, this.bE.b * this.bF);
                        }
                        if (this.a(this.bp[this.bA[0]], this.bo[this.bA[1]])) {
                            this.bp[this.bA[0]].a(this.bo[this.bA[1]]);
                            this.bp[this.bA[1]].a(this.bo[this.bA[0]]);
                            this.bo[this.bA[0]].a(this.bp[this.bA[0]]);
                            this.bo[this.bA[1]].a(this.bp[this.bA[1]]);
                            if (this.bA[2] > -1 && this.bA[3] > -1) {
                                this.bp[this.bA[2]].a(this.bo[this.bA[3]]);
                                this.bp[this.bA[3]].a(this.bo[this.bA[2]]);
                                this.bo[this.bA[2]].a(this.bp[this.bA[2]]);
                                this.bo[this.bA[3]].a(this.bp[this.bA[3]]);
                            }
                            if (this.bg == 29) {
                                this.bm = true;
                                this.bi = 0;
                                if (!er.I) {
                                    this.gU = bw;
                                }
                            }
                            this.bn = true;
                            ++this.bg;
                            for (int i4 = 0; i4 < this.bA.length; ++i4) {
                                this.bA[i4] = -1;
                            }
                        }
                    }
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private void a(t t2, int n2) {
        if (dx.aC < dx.ao + 2 && ++dx.aC == dx.ao) {
            this.g();
        }
        if (this.aD == null && n2 >= 0 && n2 < t2.a()) {
            ax ax2 = (ax)t2.a(n2);
            if (ax2.u != 5) {
                if (ax2.k == null) {
                    if (ax2.o % 100 == 3) {
                        if (this.a == 0) {
                            gr.a().a((byte)0, (byte)ax2.V);
                        }
                        ++ax2.o;
                    } else {
                        ++ax2.o;
                    }
                } else {
                    this.aD = ax2.k;
                    this.aG = ax2.m;
                    this.a(ax2);
                }
            }
        }
    }

    public void a(ax ax2) {
        int n2 = 0;
        if (df.aX.c > 0) {
            n2 = df.aX.c / dx.aa;
        }
        int n3 = 1;
        this.aD = ax2.k;
        this.aG = ax2.m;
        if (ax2.k != null) {
            n3 += this.aD.length;
        }
        if (ax2.l != null) {
            n3 += ax2.l.length;
        }
        if (this.bj / this.bb < this.bd / 2 + n2) {
            this.aN = this.Y + (this.bj / this.bb + 1) * dx.aa + 2;
            if (this.aN - df.aX.c + (n3 + 1) * er.aj > er.af - (er.ai - 5)) {
                this.aN = er.af - (er.ai - 5) - ((n3 + 1) * er.aj - df.aX.c);
            }
        } else {
            this.aN = this.Y + this.bj / this.bb * dx.aa - 7 - n3 * er.aj - df.aX.c;
            if (this.aN - df.aX.c < 6) {
                this.aN = 6 + df.aX.c;
            }
        }
        if ((n3 + 1) * er.aj > dx.W - this.bf) {
            this.ap = new du(this.aM, this.aN, this.aK, dx.W, 0, 0, (n3 + 1) * er.aj - (dx.W - this.bf));
        }
    }

    public void g() {
        t t2 = this.bz;
        this.aD = null;
        this.aE = null;
        this.aF = null;
        if (this.bj >= t2.a() || this.bj < 0) {
            if (this.bj > t2.a() - 1) {
                this.bj = t2.a() - 1;
            }
            dx.aC = 0;
            return;
        }
        ax ax2 = (ax)t2.a(this.bj);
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
        this.aJ = ax2.g;
        this.aL = ax2.U;
        if (ax2.u == 3 || this.a == 8) {
            this.aF = ax2.l;
            this.aI = ax2.n;
        }
        this.ap = null;
        if (dx.al > 0) {
            int n2 = 1;
            this.aD = ax2.k;
            this.aG = ax2.m;
            if (ax2.k != null) {
                n2 += this.aD.length;
            }
            if (ax2.l != null) {
                n2 += ax2.l.length;
            }
            if (n2 * er.aj > dx.W) {
                this.ap = new du(dx.am, dx.an, dx.al, dx.W, 0, 0, n2 * er.aj - dx.W);
            } else if (er.I) {
                this.ap = new du(dx.am, dx.an, dx.al, dx.W, 0, 0, 0);
            }
            return;
        }
        this.aK = ax2.s;
        this.a(ax2);
        this.aM = this.bj % this.bb < 2 ? this.X + dx.aa / 2 + this.bj % this.bb * dx.aa : (this.bj % this.bb < 5 ? this.X + dx.aa / 2 + this.bj % this.bb * dx.aa - this.aK / 2 : this.X + dx.aa / 2 + this.bj % this.bb * dx.aa - this.aK);
    }

    public void c() {
        dx.ac = 0;
        super.c();
    }

    private boolean a(fv fv2, fv fv3) {
        float f2 = fv.a(fv2, fv3);
        return f2 < 20.0f;
    }

    public void a_() {
        t t2 = this.bz;
        if (dx.ac == 1) {
            int n2 = this.bj;
            boolean bl2 = false;
            if (bK == 1) {
                if (this.bm) {
                    if (er.ax[4]) {
                        --this.bi;
                        if (this.bi < 0) {
                            this.bi = 4;
                        }
                        er.g(4);
                    } else if (er.ax[6]) {
                        ++this.bi;
                        if (this.bi > 4) {
                            this.bi = 0;
                        }
                        er.g(6);
                    }
                }
            } else {
                if (this.ap != null) {
                    if (er.ax[2]) {
                        this.ap.h = this.ap.h > 0 ? (this.ap.h -= er.aj) : 0;
                        er.g(2);
                    } else if (er.ax[8]) {
                        this.ap.h = this.ap.h < this.ap.l ? (this.ap.h += er.aj) : this.ap.l;
                        er.g(8);
                    }
                } else if (er.ax[2]) {
                    this.bj -= this.bb;
                    er.g(2);
                    bl2 = true;
                } else if (er.ax[8]) {
                    this.bj += this.bb;
                    er.g(8);
                    bl2 = true;
                }
                if (er.ax[4]) {
                    if (this.bj % this.bb == 0) {
                        dx.ac = 0;
                    } else {
                        --this.bj;
                    }
                    er.g(4);
                    bl2 = true;
                } else if (er.ax[6]) {
                    ++this.bj;
                    er.g(6);
                    bl2 = true;
                }
                if (bl2) {
                    this.ap = null;
                    this.bj = this.a(this.bj, t2.a() - 1, false);
                    if (er.I || this.a == 0 || this.a == 9) {
                        // empty if block
                    }
                    dm.g = 10;
                }
                if (n2 != this.bj) {
                    df.aX.c(0, (this.bj / this.bb - 1) * dx.aa);
                    dx.aC = 0;
                }
            }
        }
        super.a_();
    }

    public void b_() {
        int n2;
        int n3;
        if (bK == 1) {
            n3 = p.a(ez.hp.a);
            n2 = p.b(ez.hp.a);
            if (this.bm) {
                for (int i2 = 0; i2 < this.bo.length; ++i2) {
                    if (!er.b((int)this.bq[i2].a - n3 / 2, (int)this.bq[i2].b - n2 / 2, n3, n2)) continue;
                    this.bh = i2;
                    er.aa = false;
                    break;
                }
            }
        } else if (bK == 0) {
            n3 = 0;
            if (this.ap != null && er.c(this.ap.e, this.ap.f, this.ap.a, this.ap.c)) {
                this.ap.b();
                n3 = 1;
            }
            if (er.I && n3 == 0) {
                this.bN.b();
                df.aX.c = this.bN.i;
            }
            if (er.b(this.X, this.Y, this.bb * dx.aa, dx.V - dx.ab / 2) && n3 == 0) {
                n2 = (er.ap - this.X) / dx.aa + (er.aq - this.Y + df.aX.c) / dx.aa * this.bb;
                if (n2 >= 0 && n2 < this.bz.a()) {
                    er.aa = false;
                    dx.aC = 0;
                    this.bj = n2;
                    if (dx.ac != 1) {
                        dx.ac = 1;
                    }
                } else {
                    dx.aC = 0;
                    this.bj = -1;
                }
            }
        }
        if (!(bx == null || er.t.a || er.x != null || er.y != null || dx.ac != 1 && dx.al <= 0)) {
            for (n3 = 0; n3 < bx.a(); ++n3) {
                eo eo2 = (eo)bx.a(n3);
                eo2.c();
            }
        }
        super.b_();
    }

    public void b(int n2, int n3) {
        super.b(n2, n3);
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                if (bk) {
                    er.e.a();
                    break;
                }
                this.c();
                break;
            }
            case 0: {
                if (bl || this.bm) {
                    return;
                }
                bl = true;
                this.bg = 0;
                this.bF = 0.0f;
                if (!er.I) {
                    this.gU = null;
                    this.gT = null;
                    this.gS = null;
                }
                eh.i();
                break;
            }
            case 1: {
                if (bk) break;
                gr.a().d((byte)1, (byte)this.bj);
                if (er.I) break;
                this.gU = bs;
                this.gT = null;
                this.gS = null;
                break;
            }
            case 2: {
                gr.a().d((byte)0, (byte)0);
                break;
            }
            case 3: {
                this.bh = this.bi;
                if (er.I) break;
                this.gU = bv;
                this.gS = bu;
                this.ak.a = fr.ac;
                this.gT = this.ak;
                break;
            }
            case 4: {
                gr.a().d((byte)1, (byte)this.bj);
                if (!er.I) {
                    this.gU = bs;
                    this.gT = null;
                    this.gS = null;
                }
                bk = false;
                bl = false;
                this.bm = false;
                this.bn = true;
                aT = false;
                this.bg = 0;
                this.bh = -1;
                this.bi = -1;
                this.bM = -1;
                bL = (byte)-1;
                this.bH = 1.0f;
                this.br = new fv(this.X + dx.U / 2, this.Y + dx.V / 2);
            }
        }
        super.a(n2, n3);
    }

    static {
        bx = new t("TabLottery vecListCmd");
    }
}

