/*
 * Decompiled with CFR 0.152.
 */
public class el
extends dx {
    byte aQ = 0;
    public static byte aR = 0;
    public static byte aS = 1;
    public static byte aT = (byte)2;
    public static byte aU = (byte)3;
    public static byte aV = (byte)4;
    public static byte aW = (byte)5;
    public static byte aX = (byte)6;
    public static byte aY = 0;
    public static byte aZ = 1;
    public static byte ba = (byte)2;
    public static String[] bb = new String[]{"", "", "", "", ""};
    public static byte[] bc = new byte[]{0, 0, 0, 0, 0};
    int bd;
    int be;
    int bf = 12;
    int bg = 140;
    int[][] bh;
    public static String[] bi;
    int bj;
    int bk;
    public static dq[] bl;
    public static bh bm;
    public static bh bn;
    public static bh bo;
    public static bh bp;
    public static int[] bq;
    public static short[] br;
    public static int[] bs;
    public static dq[] bt;
    public static int bu;
    public static int bv;
    public static String bw;
    public static int bx;
    public static short by;
    public static short bz;
    public static String bA;
    public static String bB;
    public static byte bC;
    public static byte bD;
    public static boolean bE;
    public static boolean bF;
    eo bG;
    eo bH;
    eo bI;
    eo bJ;
    eo bK;
    eo bL;
    eo bM;
    public static t bN;
    public static String bO;
    t bP = new t("TabRebuildItem vecListCmd");
    public static t bQ;
    public static boolean bR;
    public byte bS;
    public static boolean bT;
    ec bU = new ec();
    public boolean bV = false;
    public static ax bW;
    int bX;
    long bY;
    public static byte bZ;

    public el(String string, byte by2) {
        bT = false;
        this.as = false;
        this.ar = null;
        this.aQ = by2;
        this.a = (byte)10;
        this.Z = string;
        this.X = this.D + dx.aa + dx.ab * 3;
        this.Y = this.E + er.af / 5 + dx.aa;
        this.bd = (dx.U - 8) / 32;
        this.be = (dx.V - 8) / 32;
        if (dx.al > 0) {
            this.bg = dx.al;
            this.bj = dx.am;
            this.bk = dx.an + dx.aa / 2;
        } else {
            this.bj = this.X + dx.U / 2 - this.bg / 2;
            this.bk = this.Y + 4;
            if (this.bk > er.af - er.ai - 150 - er.ai) {
                this.bk = er.af - er.ai - 150 - er.ai;
            }
        }
        if (er.K) {
            this.bk = er.af - er.ai - 150 - er.ai;
        }
        this.ak = new eo(fr.al, -1, this);
        this.bH = new eo(fr.ch, 1, this);
        if (er.I) {
            this.ak.a = fr.ac;
        }
        if (this.aQ == aR || this.aQ == aU || this.aQ == aW || this.aQ == aV || this.aQ == aX) {
            this.bh = s.a(6, 2);
            this.bh[4][0] = this.X + dx.U / 2;
            this.bh[4][1] = this.Y + dx.V / 2 - 52;
            this.bh[2][0] = this.X + dx.U / 2 + 52;
            this.bh[2][1] = this.Y + dx.V / 2 - 16;
            this.bh[1][0] = this.X + dx.U / 2 + 32;
            this.bh[1][1] = this.Y + dx.V / 2 + 45;
            this.bh[3][0] = this.X + dx.U / 2 - 32;
            this.bh[3][1] = this.Y + dx.V / 2 + 45;
            this.bh[0][0] = this.X + dx.U / 2 - 52;
            this.bh[0][1] = this.Y + dx.V / 2 - 16;
            this.bh[5][0] = this.X + dx.U / 2;
            this.bh[5][1] = this.Y + dx.V / 2;
            bE = false;
            this.gT = null;
            bF = false;
            this.bG = new eo(fr.fa, 0, this);
            this.bM = new eo(fr.i, 9, this);
            if (dx.al > 0) {
                int n2 = dx.an + this.G;
                int n3 = dx.am;
                if (dx.aq) {
                    this.bG.a(n3 + dx.al / 2, n2 - 10, dh.P, this.bG.a);
                    this.bM.a(n3 + dx.al / 2, n2 - 10, dh.P, this.bM.a);
                } else {
                    this.bG.a(n3 + dx.al / 2, n2 - 15, null, this.bG.a);
                    this.bM.a(n3 + dx.al / 2, n2 - 15, null, this.bM.a);
                }
            } else if (er.I) {
                this.bG.a(eo.w / 2 + 2, er.af - eo.x / 2 - 2, null, this.bG.a);
                this.bM.a(eo.w / 2 + 2, er.af - eo.x / 2 - 2, null, this.bM.a);
                this.bH.a(er.ae - eo.w / 2 - 2, er.af - eo.x / 2 - 2, null, this.bH.a);
            }
        } else if (this.aQ == aS) {
            this.bh = s.a(2, 2);
            this.bh[1][0] = this.X + dx.U / 2 + 52;
            this.bh[1][1] = this.Y + dx.V / 2 - 16;
            this.bh[0][0] = this.X + dx.U / 2 - 52;
            this.bh[0][1] = this.Y + dx.V / 2 - 16;
            this.bJ = new eo(fr.gi, 3, this);
            if (dx.al > 0) {
                int n4 = dx.an + this.G;
                int n5 = dx.am;
                if (dx.aq) {
                    this.bJ.a(n5 + dx.al / 2, n4 - 10, dh.P, this.bJ.a);
                } else {
                    this.bJ.a(n5 + dx.al / 2, n4 - 15, null, this.bJ.a);
                }
            } else if (er.I) {
                this.bJ.a(eo.w / 2 + 2, er.af - eo.x / 2 - 2, null, this.bJ.a);
                this.bH.a(er.ae - eo.w / 2 - 2, er.af - eo.x / 2 - 2, null, this.bH.a);
            }
        } else if (this.aQ == aT) {
            this.bh = s.a(7, 2);
            this.bh[1][0] = this.X + dx.U / 2;
            this.bh[1][1] = this.Y + dx.V / 2 - 52;
            this.bh[5][0] = this.X + dx.U / 2 + 46;
            this.bh[5][1] = this.Y + dx.V / 2 - 26;
            this.bh[2][0] = this.X + dx.U / 2 + 46;
            this.bh[2][1] = this.Y + dx.V / 2 + 26;
            this.bh[4][0] = this.X + dx.U / 2;
            this.bh[4][1] = this.Y + dx.V / 2 + 52;
            this.bh[0][0] = this.X + dx.U / 2 - 46;
            this.bh[0][1] = this.Y + dx.V / 2 + 26;
            this.bh[3][0] = this.X + dx.U / 2 - 46;
            this.bh[3][1] = this.Y + dx.V / 2 - 26;
            this.bh[6][0] = this.X + dx.U / 2;
            this.bh[6][1] = this.Y + dx.V / 2;
            this.bK = new eo(fr.gy, 4, this);
            if (dx.al > 0) {
                int n6 = dx.an + this.G;
                int n7 = dx.am;
                if (dx.aq) {
                    this.bK.a(n7 + dx.al / 2, n6 - 10, dh.P, this.bK.a);
                } else {
                    this.bK.a(n7 + dx.al / 2, n6 - 15, null, this.bK.a);
                }
            } else if (er.I) {
                this.bK.a(eo.w / 2 + 2, er.af - eo.x / 2 - 2, null, this.bK.a);
                this.bH.a(er.ae - eo.w / 2 - 2, er.af - eo.x / 2 - 2, null, this.bH.a);
            }
        }
        this.b();
        if (this.aQ == aW || this.aQ == aV || this.aQ == aU || this.aQ == aR || this.aQ == aS || this.aQ == aX) {
            this.ar = p.c("/interface/rebuild.img");
        } else if (this.aQ == aT) {
            this.ar = p.c("/interface/rebuild2.img");
        }
    }

    public void g() {
        this.aD = null;
        this.aE = null;
        this.aF = null;
        if (bm != null && el.bm.g != null) {
            this.aJ = el.bm.g;
        }
        this.ap = null;
        if (bm != null) {
            int n2 = 1;
            this.aD = el.bm.k;
            this.aO = el.bm.M;
            this.aF = el.bm.l;
            this.aI = el.bm.n;
            this.aG = el.bm.m;
            this.aL = el.bm.U;
            if (el.bm.k != null) {
                n2 += this.aD.length;
            }
            if (el.bm.l != null) {
                n2 += el.bm.l.length;
            }
            if (n2 * er.aj > dx.W - 30) {
                this.ap = new du(dx.am, dx.an, dx.al, dx.W, 0, 0, n2 * er.aj - (dx.W - 30));
            } else if (er.I) {
                this.ap = new du(dx.am, dx.an, dx.al, dx.W, 0, 0, 0);
            }
            return;
        }
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                this.c();
                break;
            }
            case 0: 
            case 9: {
                if (n2 == 9) {
                    bT = true;
                }
                if (this.aQ == aX) {
                    if (this.aw && bm != null) {
                        gr.a().c((byte)4, (short)el.bm.V, (byte)el.bm.u);
                        bQ.b();
                        return;
                    }
                    if (this.av) {
                        gr.a().o((byte)3);
                        bQ.b();
                        break;
                    }
                    if (bQ.a() > 0) {
                        bh bh2 = (bh)bQ.a(0);
                        if (bh2 == null) break;
                        gr.a().c((byte)2, (short)bh2.V, (byte)bh2.u);
                        bQ.b();
                        break;
                    }
                    er.a(fr.v);
                    break;
                }
                if (this.aQ == aW) {
                    int n4 = -1;
                    if (bm != null && bQ.a() > 0) {
                        bh bh3 = (bh)bQ.a(0);
                        if (bh3 != null) {
                            n4 = bh3.V;
                        }
                        gr.a().a(ba, el.bm.V, n4, -1, -1);
                        break;
                    }
                    er.a(fr.J);
                    break;
                }
                if (this.aQ == aV) {
                    if (bQ.a() > 0) {
                        bh bh4 = (bh)bQ.a(0);
                        if (bh4 == null) break;
                        gr.a().a(aZ, bh4.V, -1, -1, -1);
                        break;
                    }
                    er.a(fr.M);
                    break;
                }
                if (this.aQ == aU) {
                    if (bm != null && bQ.a() > 0) {
                        int[] nArray = new int[]{-1, -1, -1};
                        for (int i2 = 0; i2 < bQ.a(); ++i2) {
                            bh bh5 = (bh)bQ.a(i2);
                            if (bh5 == null) continue;
                            nArray[i2] = bh5.V;
                        }
                        gr.a().a(aY, el.bm.V, nArray[0], nArray[1], nArray[2]);
                        break;
                    }
                    er.a(fr.Q);
                    break;
                }
                if (bm == null) break;
                String string = "";
                int n5 = 0;
                t t2 = new t("TabRebuildItem menu");
                if (el.bl[el.bm.A].e != 0) {
                    t2.a(new eo(fr.cl, 2, 0, (ez)this));
                    string = fr.ff + bh.a((long)el.bl[el.bm.A].e) + " " + fr.cl + "?";
                    ++n5;
                }
                if (el.bl[el.bm.A].f != 0) {
                    t2.a(new eo(fr.cm, 2, 1, (ez)this));
                    string = fr.ff + el.bl[el.bm.A].f + " " + fr.cm + "?";
                    ++n5;
                }
                if (n5 == 2) {
                    string = fr.fb + bh.a((long)el.bl[el.bm.A].e) + " " + fr.cl + fr.fc + el.bl[el.bm.A].f + " " + fr.cm + "?";
                }
                er.t.a(t2, string, fn.H, (byte)2, false, 0);
                break;
            }
            case 1: {
                if (dx.al != 0) break;
                bF = bm != null && (this.aQ == aR || this.aQ == aU) || bn != null && bo != null && this.aQ == aS || this.aQ == aT && bt != null || this.aQ == aX ? !bF : false;
                if (bF) {
                    if (!er.I) {
                        this.bH.a = fr.ac;
                        break;
                    }
                    this.bH.a(this.bj + this.bg - 12, this.bk + 10, dh.N, "");
                    break;
                }
                if (!er.I) {
                    this.bH.a = fr.ch;
                    break;
                }
                this.bH.a = fr.ch;
                this.bH.a(er.ae - eo.w / 2, er.af - eo.x / 2, null, this.bH.a);
                break;
            }
            case 2: {
                if (bm == null) break;
                er.t.k();
                gr.a().b((byte)2, (short)0, (byte)n3);
                if (dx.al == 0) {
                    bF = false;
                    if (!er.I) {
                        this.bH.a = fr.ch;
                    } else {
                        this.bH.a = fr.ch;
                        this.bH.a(er.ae - eo.w / 2, er.af - eo.x / 2, null, this.bH.a);
                    }
                }
                er.a(fr.aQ, new eo(fr.ac, -1));
                break;
            }
            case 3: {
                if (bo == null || bn == null) break;
                gr.a().b((byte)1, (short)0);
                er.a(fr.aQ, new eo(fr.ac, -1));
                break;
            }
            case 4: {
                t t3 = new t("TabRebuildItem menu2");
                String string = "";
                if (bp == null) {
                    string = fr.gw + this.Z + "? " + fr.gh + ": " + bh.a((long)bu) + " " + fr.cl + ", " + fr.cc + by + ", " + fr.gu + dh.a(bv) + ".";
                    t3.a(new eo(fr.gv, 5, 0, (ez)this));
                } else {
                    string = fr.gE + bw + "? " + fr.gh + ": " + bh.a((long)bu) + " " + fr.cl + ", " + fr.cc + by + ", " + fr.gu + dh.a(bv) + ".";
                    t3.a(new eo(fr.gy, 6, 0, (ez)this));
                }
                er.t.a(t3, string, fn.H, (byte)2, false, 0);
                break;
            }
            case 5: {
                er.t.k();
                gr.a().a((byte)1, bx, (short)0);
                break;
            }
            case 6: {
                er.t.k();
                if (bp == null) break;
                gr.a().a((byte)3, bx, (short)el.bp.V);
                break;
            }
            case 7: {
                er.t.k();
                gr.a().b((byte)5, (short)el.bm.V, (byte)el.bm.u);
                if (dx.al == 0) {
                    bF = false;
                    if (!er.I) {
                        this.bH.a = fr.ch;
                    } else {
                        this.bH.a = fr.ch;
                        this.bH.a(er.ae - eo.w / 2, er.af - eo.x / 2, null, this.bH.a);
                    }
                }
                er.a(fr.aQ, new eo(fr.ac, -1));
            }
        }
        super.a(n2, n3);
    }

    public void b() {
        this.bH.a = fr.ch;
        if (this.aQ == aR || this.aQ == aU || this.aQ == aV || this.aQ == aW || this.aQ == aX) {
            this.p();
        } else if (this.aQ == aS) {
            this.o();
        } else if (this.aQ == aT) {
            this.q();
        }
    }

    private void o() {
        dx.aC = 0;
        if (dx.al > 0) {
            bF = true;
        }
        if (!er.I) {
            if (bn != null && bo != null && !bR) {
                this.gS = this.bH;
                this.gU = this.bJ;
            }
            this.gT = this.ak;
        } else {
            this.bP.b();
            if (!bR && bn != null && bo != null) {
                if (dx.al > 0) {
                    this.bP.a(this.bJ);
                } else {
                    this.bP.a(this.bH);
                    this.bP.a(this.bJ);
                }
            }
        }
        this.ap = null;
        bN.b();
        bC = 0;
        bD = (byte)-1;
        if (bR) {
            bo = null;
            bn = null;
            bR = false;
        }
        if (bn == null && bo == null) {
            er.t.a(null, fr.gl, fn.H, (byte)2, false, 0);
        }
    }

    private void p() {
        bT = false;
        dx.aC = 0;
        if (dx.al > 0) {
            bF = true;
        }
        if (!er.I) {
            if (bm != null || this.aQ == aV || this.aQ == aX) {
                this.gS = this.bH;
                this.gU = this.bG;
            }
            this.gT = this.ak;
        } else {
            this.bP.b();
            if (bm != null) {
                if (dx.al > 0) {
                    this.bP.a(this.bG);
                } else {
                    this.bP.a(this.bH);
                    this.bP.a(this.bG);
                }
            }
            if (this.aQ == aV) {
                this.bP.a(this.bG);
                this.bG.a = fr.N;
            }
            if (this.aQ == aX) {
                this.bP.a(this.bG);
                this.bG.a = fr.u;
            }
        }
        this.ap = null;
        bN.b();
        bC = 0;
        bD = 0;
        if (bm == null && this.aQ != aV && this.aQ != aX) {
            String string = this.as ? fr.hh : fr.fe;
            er.t.a(null, string, fn.H, (byte)2, false, 0);
        }
    }

    private void q() {
        dx.aC = 0;
        if (dx.al > 0) {
            bF = true;
        }
        if (!er.I) {
            if (!bR && bt != null) {
                this.gS = this.bH;
                this.bK.a = fr.gy;
                if (bp == null) {
                    this.bK.a = fr.gv;
                }
                this.gU = this.bK;
            }
            this.gT = this.ak;
        } else {
            this.bP.b();
            if (!bR && bt != null) {
                this.bK.a = fr.gy;
                if (bp == null) {
                    this.bK.a = fr.gv;
                }
                if (dx.al > 0) {
                    this.bP.a(this.bK);
                } else {
                    this.bP.a(this.bH);
                    this.bP.a(this.bK);
                }
            }
        }
        this.ap = null;
        bN.b();
        bC = 0;
        bD = 0;
        if (bR) {
            bp = null;
            bR = false;
        }
    }

    public void c() {
        if (dx.al == 0) {
            bF = false;
        }
        dx.aC = 0;
        dx.ac = 0;
        bN.b();
        super.c();
    }

    public void b(n n2) {
        Object object;
        int n3;
        if (bC == 0 && !er.I && dx.ac == 1) {
            n2.c(this.X + 2, this.Y + 2, dx.U - 4, dx.V - 4, false);
        }
        if (er.J) {
            dx.a(n2, this.X + 4, this.Y + 4, dx.U - 8, dx.V - 8, 4);
        } else {
            this.g(n2);
        }
        n2.a(this.ar, this.X + dx.U / 2 - 54, this.Y + dx.V / 2 - 52, 0, false);
        n2.a(this.ar, 0, 0, 54, 105, 2, this.X + dx.U / 2, this.Y + dx.V / 2 - 52, 0, false);
        if (this.aQ == aX) {
            this.a(n2);
        } else if (this.aQ == aW) {
            this.e(n2);
        } else if (this.aQ == aV) {
            this.c(n2);
        } else if (this.aQ == aU) {
            this.d(n2);
        } else if (this.aQ == aR) {
            this.f(n2);
        } else if (this.aQ == aS) {
            this.h(n2);
        } else if (this.aQ == aT) {
            this.i(n2);
        }
        for (n3 = 0; n3 < bN.a(); ++n3) {
            object = (ae)bN.a(n3);
            ((ae)object).a(n2);
        }
        if (bF || dx.al > 0) {
            this.a(n2, this.bj, this.bk);
        }
        if (!(er.t.a || er.x != null || er.y != null || dx.ac != 1 && dx.al <= 0 || this.bP == null)) {
            for (n3 = 0; n3 < this.bP.a(); ++n3) {
                object = (eo)this.bP.a(n3);
                ((eo)object).a(n2, ((eo)object).r, ((eo)object).s);
            }
        }
    }

    private void i(n n2) {
        for (int i2 = 0; i2 < this.bh.length; ++i2) {
            if (er.J) {
                dx.a(n2, this.bh[i2][0] - 10, this.bh[i2][1] - 10, 20, 20, 2);
            } else {
                n2.a(dx.af[2], 0, 0, 20, 20, 0, this.bh[i2][0], this.bh[i2][1], 3, false);
            }
            if (i2 == 6) {
                if (bp != null) {
                    bp.a(n2, this.bh[6][0], this.bh[6][1], 21, 1, 0);
                    if (bC == 0) {
                        m.x.a(n2, "Lv " + el.bp.A, this.bh[6][0], this.bh[6][1] - 22, 2, false);
                    }
                }
            } else if (bt != null && i2 < bt.length && bC == 0) {
                bh bh2 = ax.c(el.bt[i2].a);
                if (bh2 != null) {
                    bh2.a(n2, this.bh[i2][0], this.bh[i2][1], 21, 0, 0);
                    if (bs[i2] >= el.bt[i2].b) {
                        m.x.a(n2, "" + el.bt[i2].b, this.bh[i2][0], this.bh[i2][1] + 11, 2, false);
                    } else {
                        m.A.a(n2, "" + el.bt[i2].b, this.bh[i2][0], this.bh[i2][1] + 11, 2, false);
                    }
                } else {
                    ax.d(el.bt[i2].a);
                }
            }
            n2.a(ez.hk, this.bh[i2][0], this.bh[i2][1], 3, false);
        }
    }

    public static void b(bh bh2) {
        bQ.a(bh2);
    }

    public static void a(ax ax2) {
        for (int i2 = 0; i2 < bQ.a(); ++i2) {
            bh bh2 = (bh)bQ.a(i2);
            if (bh2 == null || bh2.V != ax2.V) continue;
            bQ.d(bh2);
        }
    }

    public static boolean b(ax ax2) {
        for (int i2 = 0; i2 < bQ.a(); ++i2) {
            bh bh2 = (bh)bQ.a(i2);
            if (bh2 == null || bh2.V != ax2.V) continue;
            return true;
        }
        return false;
    }

    public void a(n n2) {
        bh bh2;
        int n3;
        for (n3 = 0; n3 < this.bh.length; ++n3) {
            if (bC != 0 && n3 != 5) continue;
            if (er.J) {
                dx.a(n2, this.bh[n3][0] - 10, this.bh[n3][1] - 10, 20, 20, 2);
            } else {
                n2.a(dx.af[2], 0, 0, 20, 20, 0, this.bh[n3][0], this.bh[n3][1], 3, false);
            }
            if (bm != null && n3 == 5 && (bC != 5 || this.bY > 15L)) {
                if (el.bm.u == 7) {
                    bh2 = ax.c(el.bm.V);
                    if (bh2 != null) {
                        bh2.a(n2, this.bh[n3][0], this.bh[n3][1], 21, 1, 0);
                    } else {
                        ax.d(el.bm.V);
                    }
                } else {
                    bm.a(n2, this.bh[n3][0], this.bh[n3][1], 21, 1, 0);
                }
            }
            n2.a(ez.hk, this.bh[n3][0], this.bh[n3][1], 3, false);
        }
        for (n3 = 0; n3 < bQ.a(); ++n3) {
            bh2 = (bh)bQ.a(n3);
            if (bh2 == null) continue;
            bh bh3 = ax.c(bh2.V);
            if (bh3 != null) {
                bh3.c(n2, this.bh[n3][0], this.bh[n3][1], 21, 0, 0);
            } else {
                ax.d(bh2.V);
            }
            if (bb[n3].equals("")) continue;
        }
    }

    public void c(n n2) {
        bh bh2;
        int n3;
        for (n3 = 0; n3 < this.bh.length; ++n3) {
            if (bC != 0 && n3 != 5) continue;
            if (er.J) {
                dx.a(n2, this.bh[n3][0] - 10, this.bh[n3][1] - 10, 20, 20, 2);
            } else {
                n2.a(dx.af[2], 0, 0, 20, 20, 0, this.bh[n3][0], this.bh[n3][1], 3, false);
            }
            if (bm != null && n3 == 5 && (bC != 5 || this.bY > 15L)) {
                bh2 = ax.c(el.bm.V);
                if (bh2 != null) {
                    bh2.a(n2, this.bh[n3][0], this.bh[n3][1], 21, 1, 0);
                } else {
                    ax.d(el.bm.V);
                }
            }
            n2.a(ez.hk, this.bh[n3][0], this.bh[n3][1], 3, false);
        }
        for (n3 = 0; n3 < bQ.a(); ++n3) {
            bh2 = (bh)bQ.a(n3);
            if (bh2 == null) continue;
            bh2.c(n2, this.bh[n3][0], this.bh[n3][1], 21, 0, 0);
        }
    }

    public void i() {
        if (bm != null && bZ > 0) {
            this.g();
        }
        if (bZ > 0) {
            bZ = (byte)(bZ - 1);
        }
        if (bC == 1) {
            if (dx.al == 0) {
                bF = false;
            }
            er.l();
            if (!er.I) {
                this.gS = null;
                this.gU = null;
            } else {
                this.bP.b();
            }
            if (bm != null) {
                bN.b();
                int n2 = el.bm.A;
                if (n2 > 14) {
                    n2 = 14;
                }
                for (int i2 = 0; i2 < el.bl[n2].g.length; ++i2) {
                    if (el.bl[n2].g[i2] <= 0) continue;
                    el.a(31, this.bh[i2][0], this.bh[i2][1], this.bh[5][0], this.bh[5][1], 1);
                }
                if (bE) {
                    el.a(31, this.bh[4][0], this.bh[4][1], this.bh[5][0], this.bh[5][1], 1);
                }
            }
            bC = (byte)2;
            this.bY = 0L;
        } else if (bC == 2) {
            if (this.bY < 10L) {
                ++this.bY;
                if (this.bY == 10L) {
                    r.b(24, r.b);
                }
            } else {
                if (er.au - this.bY > 12000L) {
                    this.bY = er.au;
                    this.a(29, this.bh[5][0], this.bh[5][1], 12100);
                }
                if (er.au - this.bY > 3700L && (bD == 3 || bD == 4)) {
                    bC = bD;
                    this.bY = 0L;
                }
            }
        } else if (bC == 3) {
            r.b(26, r.b);
            bN.b();
            el.a(32, this.bh[5][0], this.bh[5][1] - 11);
            el.a(33, this.bh[5][0], this.bh[5][1]);
            el.a(34, this.bh[5][0], this.bh[5][1]);
            bC = (byte)5;
            this.bY = 0L;
        } else if (bC == 4) {
            r.b(27, r.b);
            bN.b();
            el.a(11, this.bh[5][0], this.bh[5][1]);
            this.a(69, this.bh[5][0], this.bh[5][1] - 11, 300);
            this.a(69, this.bh[5][0], this.bh[5][1] - 11, 300);
            bC = (byte)5;
            this.bY = 0L;
        } else if (bC == 5) {
            ++this.bY;
            if (bN.a() == 0 || this.bY >= 100L) {
                er.t.a(null, bO, fn.H, (byte)2, false, 0);
                this.bY = 0L;
                bC = (byte)6;
                this.bV = true;
            }
        } else if (bC == 6) {
            if (el.bm.A == 15) {
                bm = null;
            }
            if (this.as && bm != null) {
                bm = null;
            }
            bC = 0;
            if (!er.I) {
                this.gS = this.bH;
                this.gU = this.bG;
                dx.ac = 0;
            } else {
                this.bP.b();
                if (bm != null) {
                    if (dx.al > 0) {
                        this.bP.a(this.bG);
                    } else {
                        this.bP.a(this.bH);
                        this.bP.a(this.bG);
                    }
                }
            }
        }
    }

    public void j() {
        if (bC == 1) {
            if (dx.al == 0) {
                bF = false;
            }
            er.l();
            if (!er.I) {
                this.gS = null;
                this.gU = null;
            } else {
                this.bP.b();
            }
            if (bm != null) {
                bN.b();
                for (int i2 = 0; i2 < el.bl[el.bm.A].g.length; ++i2) {
                    if (el.bl[el.bm.A].g[i2] <= 0) continue;
                    el.a(31, this.bh[i2][0], this.bh[i2][1], this.bh[5][0], this.bh[5][1], 1);
                }
                if (bE) {
                    el.a(31, this.bh[4][0], this.bh[4][1], this.bh[5][0], this.bh[5][1], 1);
                }
            }
            bC = (byte)2;
            this.bY = 0L;
        } else if (bC == 2) {
            if (this.bY < 10L) {
                ++this.bY;
                if (this.bY == 10L) {
                    r.b(24, r.b);
                }
            } else {
                if (er.au - this.bY > 12000L) {
                    this.bY = er.au;
                    this.a(29, this.bh[5][0], this.bh[5][1], 12100);
                }
                if (er.au - this.bY > 3700L && (bD == 3 || bD == 4)) {
                    bC = bD;
                    this.bY = 0L;
                }
            }
        } else if (bC == 3) {
            r.b(26, r.b);
            bN.b();
            el.a(32, this.bh[5][0], this.bh[5][1] - 11);
            el.a(33, this.bh[5][0], this.bh[5][1]);
            el.a(34, this.bh[5][0], this.bh[5][1]);
            bC = (byte)5;
            this.bY = 0L;
        } else if (bC == 5) {
            ++this.bY;
            if (bN.a() == 0 || this.bY >= 100L) {
                er.t.a(null, bO, fn.H, (byte)2, false, 0);
                this.bY = 0L;
                bC = (byte)6;
                this.bV = true;
            }
        } else if (bC == 6) {
            if (el.bm.A == 15) {
                bm = null;
            }
            if (this.as && bm != null) {
                bm = null;
            }
            bC = 0;
            if (!er.I) {
                this.gS = this.bH;
                this.gU = this.bG;
                dx.ac = 0;
            } else {
                this.bP.b();
                if (bm != null) {
                    if (dx.al > 0) {
                        this.bP.a(this.bG);
                    } else {
                        this.bP.a(this.bH);
                        this.bP.a(this.bG);
                    }
                }
            }
        }
    }

    public void d(n n2) {
        int n3;
        for (n3 = 0; n3 < this.bh.length; ++n3) {
            if (bC != 0 && n3 != 5) continue;
            if (er.J) {
                dx.a(n2, this.bh[n3][0] - 10, this.bh[n3][1] - 10, 20, 20, 2);
            } else {
                n2.a(dx.af[2], 0, 0, 20, 20, 0, this.bh[n3][0], this.bh[n3][1], 3, false);
            }
            if (bm != null && n3 == 5 && (bC != 5 || this.bY > 15L)) {
                bm.a(n2, this.bh[n3][0], this.bh[n3][1], 21, 1, 0);
            }
            n2.a(ez.hk, this.bh[n3][0], this.bh[n3][1], 3, false);
        }
        for (n3 = 0; n3 < bQ.a(); ++n3) {
            bh bh2 = (bh)bQ.a(n3);
            if (bh2 == null) continue;
            bh2.c(n2, this.bh[n3][0], this.bh[n3][1], 21, 0, 0);
        }
    }

    public void e(n n2) {
        int n3;
        for (n3 = 0; n3 < this.bh.length; ++n3) {
            if (bC != 0 && n3 != 5) continue;
            if (er.J) {
                dx.a(n2, this.bh[n3][0] - 10, this.bh[n3][1] - 10, 20, 20, 2);
            } else {
                n2.a(dx.af[2], 0, 0, 20, 20, 0, this.bh[n3][0], this.bh[n3][1], 3, false);
            }
            if (bm != null && n3 == 5 && (bC != 5 || this.bY > 15L)) {
                bm.a(n2, this.bh[n3][0], this.bh[n3][1], 21, 1, 0);
            }
            n2.a(ez.hk, this.bh[n3][0], this.bh[n3][1], 3, false);
        }
        for (n3 = 0; n3 < bQ.a(); ++n3) {
            bh bh2 = (bh)bQ.a(n3);
            if (bh2 == null) continue;
            bh2.c(n2, this.bh[n3][0], this.bh[n3][1], 21, 0, 0);
        }
    }

    public void f(n n2) {
        for (int i2 = 0; i2 < this.bh.length; ++i2) {
            if (bC != 0 && i2 != 5) continue;
            if (er.J) {
                dx.a(n2, this.bh[i2][0] - 10, this.bh[i2][1] - 10, 20, 20, 2);
            } else {
                n2.a(dx.af[2], 0, 0, 20, 20, 0, this.bh[i2][0], this.bh[i2][1], 3, false);
            }
            if (bm != null) {
                bh bh2;
                if (this.as) {
                    if (i2 < 5) {
                        bm.a(n2, this.bh[i2][0], this.bh[i2][1], 21, 1, 0);
                    } else if (el.bm.az != null) {
                        bh2 = ax.c(el.bm.az.V);
                        if (bh2 != null) {
                            bh2.a(n2, this.bh[i2][0], this.bh[i2][1], 21, 1, 0);
                        } else {
                            ax.d(el.bm.az.V);
                        }
                    }
                } else if (i2 < 5) {
                    bh2 = ax.c(br[i2]);
                    if (bh2 != null) {
                        if (bh2.B == 11 && bE || i2 < 4 && el.bl[el.bm.A].g[i2] > 0) {
                            if (bh2.B == 11 && bE && bW != null) {
                                bW.b(n2, this.bh[i2][0], this.bh[i2][1], 21, 0, 0);
                            } else {
                                bh2.b(n2, this.bh[i2][0], this.bh[i2][1], 21, 0, 0);
                            }
                        }
                    } else {
                        ax.d(br[i2]);
                    }
                } else if (i2 == 5) {
                    if (bC != 5 || this.bY > 15L) {
                        bm.a(n2, this.bh[i2][0], this.bh[i2][1], 21, 1, 0);
                    }
                    if (bC == 0) {
                        m.x.a(n2, "Lv " + el.bm.A, this.bh[i2][0], this.bh[i2][1] - 22, 2, false);
                    }
                }
            }
            n2.a(ez.hk, this.bh[i2][0], this.bh[i2][1], 3, false);
            if (bm == null) continue;
            if (i2 < 4 && el.bl[el.bm.A].g[i2] > bq[i2]) {
                n2.a(ez.hl, this.bh[i2][0], this.bh[i2][1], 3, false);
                continue;
            }
            if (i2 != 5 || bC != 5 || bD != 4) continue;
            n2.a(ez.hl, this.bh[i2][0], this.bh[i2][1], 3, false);
        }
    }

    public void g(n n2) {
        for (int i2 = 0; i2 <= this.bd; ++i2) {
            for (int i3 = 0; i3 <= this.be; ++i3) {
                this.bf = 12;
                if (i3 == 0) {
                    this.bf = 12;
                }
                if (i2 == this.bd) {
                    if (i3 == this.be) {
                        n2.a(dx.af[this.bf], this.X + 4 + (dx.U - 8) - 32, this.Y + 4 + dx.V - 8 - 32, 0, false);
                        continue;
                    }
                    n2.a(dx.af[this.bf], this.X + 4 + (dx.U - 8) - 32, this.Y + 4 + i3 * 32, 0, false);
                    continue;
                }
                if (i3 == this.be) {
                    n2.a(dx.af[this.bf], this.X + 4 + i2 * 32, this.Y + 4 + dx.V - 8 - 32, 0, false);
                    continue;
                }
                n2.a(dx.af[this.bf], this.X + 4 + i2 * 32, this.Y + 4 + i3 * 32, 0, false);
            }
        }
    }

    public void a(n n2, int n3, int n4) {
        if (this.aQ == aX) {
            this.c(n2, n3, n4);
            if (bm == null && this.av || bm != null && this.aw) {
                this.d(n2, n3, n4 - 10);
            }
        } else if (this.aQ == aV) {
            this.e(n2, n3, n4);
        } else if (this.aQ == aU || this.aQ == aW) {
            this.b(n2, n3, n4);
        } else if (this.aQ == aR) {
            this.f(n2, n3, n4);
        } else if (this.aQ == aS) {
            if (!bR) {
                this.i(n2, n3, n4);
            }
        } else if (this.aQ == aT) {
            this.h(n2, n3, n4);
        }
    }

    private void h(n n2, int n3, int n4) {
        if (bt == null) {
            return;
        }
        int n5 = er.aj;
        if (dx.al > 0) {
            dx.a(n2, n3 + dx.al / 2, n4 - dx.aa / 4, dx.al, bw, 5);
            n4 += dx.aa - er.aj + er.aj / 4;
            n3 += 4;
        } else {
            this.a(n2, n3, n4, this.bg, 150, bw);
            n4 += er.ai + 2;
            n3 += 4;
        }
        m.x.a(n2, fr.cc + by, n3, n4, 0, false);
        m.x.a(n2, fr.gu + dh.a(bv), n3, n4 += n5, 0, false);
        n4 += n5;
        for (int i2 = 0; i2 < bt.length; ++i2) {
            bh bh2 = ax.c(el.bt[i2].a);
            if (bh2 != null) {
                m m2 = m.x;
                if (el.bt[i2].b > bs[i2]) {
                    m2 = m.A;
                }
                if (bh2.g != null) {
                    m2.a(n2, bh2.g, n3 + 4, n4, 0, false);
                }
                m2.a(n2, el.bt[i2].b + "/" + bs[i2], n3 + this.bg / 2 + 10, n4, 0, false);
                n4 += n5;
                continue;
            }
            ax.d(el.bt[i2].a);
        }
    }

    private void i(n n2, int n3, int n4) {
        if (bn == null || bo == null) {
            return;
        }
        int n5 = er.aj;
        if (dx.al > 0) {
            m.s.a(n2, fr.gi, n3 + dx.al / 2, n4 - dx.aa / 4, 2, false);
            n4 += dx.aa - er.aj + er.aj / 4;
            n3 += 4;
        } else {
            this.a(n2, n3, n4, this.bg, 100, fr.gi);
            n4 += er.ai + 2;
            n3 += 4;
        }
        dx.b(el.bn.U).a(n2, el.bn.g, n3, n4, 0, false);
        dx.b(el.bo.U).a(n2, el.bo.g, n3, n4 += n5, 0, false);
        m.x.a(n2, fr.go, n3, n4 += n5, 0, false);
        m.s.a(n2, el.bn.A - 2 + " > " + el.bn.A, n3, n4 += n5, 0, false);
    }

    public void b(n n2, int n3, int n4) {
        if (bm == null) {
            return;
        }
        this.c(n2, false);
    }

    public void c(n n2, int n3, int n4) {
        if (bm == null) {
            return;
        }
        if (dx.al > 0 && el.bm.g != null) {
            dx.a(n2, n3 + dx.al / 2, n4 - dx.aa / 4, dx.al, el.bm.g, el.bm.U);
            n4 += dx.aa - er.aj + er.aj / 4;
            n3 += 4;
        } else {
            if (el.bm.g != null) {
                this.a(n2, n3, n4, this.bg, 150, el.bm.g);
            }
            n4 += er.ai + 2;
            n3 += 4;
        }
    }

    public void d(n n2, int n3, int n4) {
        int n5 = er.aj - 2;
        if (dx.al > 0) {
            n4 += dx.aa - er.aj + er.aj / 4;
            n3 += 4;
        } else {
            String string = fr.ch;
            if (bm != null && el.bm.g != null) {
                string = el.bm.g;
            }
            this.a(n2, n3, n4, this.bg, 150, string);
            n4 += er.ai + 2;
            n3 += 4;
        }
        n4 += n5;
        int n6 = 0;
        if (!er.I) {
            n6 = 20;
        }
        er.a(n2);
        if (er.I) {
            this.bU.a(bQ.a() + 2, er.aj + 2, n3, n4 - er.aj * 2, this.bg, n5 * (bQ.a() + 2) * 2, true, 1);
            this.bU.a(n2, n3, n4, this.bg, n5 * (bQ.a() + 2) * 2);
        }
        m.s.a(n2, fr.eX, n3, n4 - n6, 0, false);
        n4 += n5;
        for (int i2 = 0; i2 < bQ.a(); ++i2) {
            bh bh2 = (bh)bQ.a(i2);
            if (bh2 == null) continue;
            bh bh3 = ax.c(bh2.V);
            if (bh3 != null) {
                m m2 = m.C;
                if (bh3.g != null && !bh3.g.equals("")) {
                    dx.c(bh3.U).a(n2, bh3.g, n3 + 4, n4 - n6, 0, true);
                }
                if (bc[i2] == 0) {
                    m2 = m.A;
                }
                m.x.a(n2, fr.fX + " ", n3 + 4, (n4 += n5) - n6, 0, true);
                m2.a(n2, bb[i2], n3 + 50, n4 - n6, 0, true);
                n4 += n5;
                continue;
            }
            ax.d(bh2.V);
        }
        er.a(n2);
    }

    public void e(n n2, int n3, int n4) {
        if (bm == null) {
            return;
        }
        if (dx.al > 0 && el.bm.g != null) {
            dx.a(n2, n3 + dx.al / 2, n4 - dx.aa / 4, dx.al, el.bm.g, el.bm.U);
            n4 += dx.aa - er.aj + er.aj / 4;
            n3 += 4;
        } else {
            if (el.bm.g != null) {
                this.a(n2, n3, n4, this.bg, 150, el.bm.g);
            }
            n4 += er.ai + 2;
            n3 += 4;
        }
    }

    public void f(n n2, int n3, int n4) {
        if (bm == null) {
            return;
        }
        int n5 = er.aj - 2;
        if (dx.al > 0) {
            if (el.bm.g != null) {
                dx.a(n2, n3 + dx.al / 2, n4 - dx.aa / 4, dx.al, el.bm.g, el.bm.U);
            }
            if (el.bm.A >= 15) {
                return;
            }
            n4 += dx.aa - er.aj + er.aj / 4;
            n3 += 4;
        } else {
            this.a(n2, n3, n4, this.bg, 150, el.bm.g);
            n4 += er.ai + 2;
            n3 += 4;
        }
        if (this.as) {
            if (el.bm.az == null) {
                return;
            }
            String[] stringArray = null;
            int n6 = 0;
            int n7 = m.o.a(el.bm.L[0]);
            stringArray = m.o.b(el.bm.L[0], dx.al == 0 ? (this.bd - 1) * 32 : dx.al);
            n6 = stringArray.length;
            for (int i2 = 0; i2 < n6; ++i2) {
                m.o.a(n2, stringArray[i2], n3, n4, 0, false);
                n4 += n5;
            }
            m.s.a(n2, fr.eW, n3, n4, 0, false);
            m.x.a(n2, el.bm.L[1], n3 + 4, n4 += n5 - 2, 0, false);
            return;
        }
        if (el.bm.A < 15) {
            m.o.a(n2, "+" + el.bm.A + " > +" + (el.bm.A + 1), n3, n4, 0, false);
        }
        m.s.a(n2, fr.eX, n3, n4 += n5, 0, false);
        n4 += n5;
        for (int i3 = 0; i3 < el.bl[el.bm.A].g.length; ++i3) {
            bh bh2;
            m m2 = m.x;
            if (el.bl[el.bm.A].g[i3] > bq[i3]) {
                m2 = m.A;
            }
            if ((bh2 = ax.c(br[i3])) != null) {
                el.bi[i3] = bh2.g;
            } else {
                ax.d(br[i3]);
            }
            if (bi[i3] != null) {
                m2.a(n2, bi[i3], n3 + 4, n4, 0, false);
            }
            m2.a(n2, el.bl[el.bm.A].g[i3] + "/" + bq[i3], n3 + this.bg / 2 + 10, n4, 0, false);
            n4 += n5;
        }
        m.s.a(n2, fr.eY, n3, n4, 0, false);
        m.x.a(n2, bA, n3 + 4, n4 += n5, 0, false);
        m.s.a(n2, fr.eW, n3, n4 += n5, 0, false);
        this.g(n2, n3, n4 += n5 - 2);
    }

    public void g(n n2, int n3, int n4) {
        if (el.bl[el.bm.A].e == 0) {
            m.x.a(n2, el.bl[el.bm.A].f + " " + fr.cm, n3 + 4, n4, 0, false);
            return;
        }
        if (el.bl[el.bm.A].f == 0) {
            m.x.a(n2, el.bl[el.bm.A].e + " " + fr.cl, n3 + 4, n4, 0, false);
            return;
        }
        m.x.a(n2, el.bl[el.bm.A].e + " " + fr.cl + fr.eZ + el.bl[el.bm.A].f + " " + fr.cm, n3 + 4, n4, 0, false);
    }

    public void h(n n2) {
        for (int i2 = 0; i2 < this.bh.length; ++i2) {
            if (er.J) {
                dx.a(n2, this.bh[i2][0] - 10, this.bh[i2][1] - 10, 20, 20, 2);
            } else {
                n2.a(dx.af[2], 0, 0, 20, 20, 0, this.bh[i2][0], this.bh[i2][1], 3, false);
            }
            if (bn != null && i2 == 0) {
                bn.a(n2, this.bh[0][0], this.bh[0][1], 21, 1, 0);
                if (bC == 0) {
                    m.x.a(n2, "Lv " + el.bn.A, this.bh[0][0], this.bh[0][1] - 22, 2, false);
                }
            }
            if (bo != null && i2 == 1) {
                bo.a(n2, this.bh[1][0], this.bh[1][1], 21, 1, 0);
                if (bC == 0) {
                    m.x.a(n2, "Lv " + el.bo.A, this.bh[1][0], this.bh[1][1] - 22, 2, false);
                }
            }
            n2.a(ez.hk, this.bh[i2][0], this.bh[i2][1], 3, false);
        }
    }

    public void a_() {
        if (bC != 0) {
            return;
        }
        if (er.ax[4] || er.ax[6]) {
            dx.ac = 0;
            er.o();
        }
        super.a_();
    }

    public void h() {
        if (this.aQ == aR) {
            this.m();
            if (this.as) {
                this.bG.a = fr.hi;
                this.bG.f = (byte)7;
            } else {
                this.bG.a = fr.fa;
                this.bG.f = 0;
            }
        } else if (this.aQ == aS) {
            this.s();
        } else if (this.aQ == aT) {
            this.r();
        } else if (this.aQ == aU) {
            this.k();
            this.bG.a = fr.S;
            this.bG.f = 0;
        } else if (this.aQ == aV) {
            this.j();
            this.bG.a = fr.N;
            this.bG.f = 0;
        } else if (this.aQ == aW) {
            this.l();
            this.bG.a = fr.K;
            this.bG.f = 0;
        } else if (this.aQ == aX) {
            this.i();
            ed ed2 = this.bU.b();
            if (ed2.a || ed2.c) {
                // empty if block
            }
            if (ed2.c || er.e(5)) {
                // empty if block
            }
            this.bU.c();
            this.bG.a = fr.u;
            this.bG.f = 0;
        }
        for (int i2 = 0; i2 < bN.a(); ++i2) {
            ae ae2 = (ae)bN.a(i2);
            ae2.d();
            if (!ae2.dt) continue;
            bN.d(ae2);
        }
    }

    private void r() {
        if (bC == 1) {
            if (dx.al == 0) {
                bF = false;
            }
            er.l();
            if (!er.I) {
                this.gS = null;
                this.gU = null;
            } else {
                this.bP.b();
            }
            if (bt != null) {
                bN.b();
                for (int i2 = 0; i2 < bt.length; ++i2) {
                    el.a(31, this.bh[i2][0], this.bh[i2][1], this.bh[6][0], this.bh[6][1], 1);
                }
            }
            bC = (byte)2;
            this.bY = 0L;
        } else if (bC == 2) {
            if (this.bY < 10L) {
                ++this.bY;
                if (this.bY == 10L) {
                    r.b(24, r.b);
                }
            } else {
                if (er.au - this.bY > 12000L) {
                    this.bY = er.au;
                    this.a(29, this.bh[6][0], this.bh[6][1], 12100);
                }
                if (er.au - this.bY > 3700L) {
                    bC = (byte)3;
                    this.bY = 0L;
                }
            }
        } else if (bC == 3) {
            r.b(26, r.b);
            bN.b();
            if (bp != null) {
                el.a(32, this.bh[6][0], this.bh[6][1] - 11);
            }
            el.a(33, this.bh[6][0], this.bh[6][1]);
            el.a(34, this.bh[6][0], this.bh[6][1]);
            bC = (byte)5;
            this.bY = 0L;
        } else if (bC == 5) {
            ++this.bY;
            bh bh2 = (bh)ax.a(3, bz);
            bp = bh2 != null ? bh.a(bh2.V, bh2.i, bh2.t, bh2.A, bh2.U, bh2.T, bh2.u, bh2.j, bh2.ab, false, bh2.v, bh2.q, (short)bh2.ac, bh2.y, bh2.z, bh2.p, (byte)0, (byte)0) : null;
            if (bN.a() == 0 || this.bY >= 100L) {
                er.t.a(null, bO, fn.H, (byte)2, false, 0);
                this.bY = 0L;
                bC = (byte)6;
            }
        } else if (bC == 6) {
            bt = null;
            bR = true;
            bC = 0;
            if (!er.I) {
                this.gS = null;
                this.gU = null;
                dx.ac = 0;
            } else {
                this.bP.b();
            }
        }
    }

    private void s() {
        if (bC == 1) {
            if (bn == null || bo == null) {
                bC = 0;
                return;
            }
            if (dx.al == 0) {
                bF = false;
            }
            er.l();
            if (!er.I) {
                this.gS = null;
                this.gU = null;
            } else {
                this.bP.b();
            }
            bN.b();
            el.a(37, this.bh[0][0], this.bh[0][1], this.bh[1][0], this.bh[1][1], (int)el.bn.A);
            this.bX = el.bn.A * 120;
            bC = (byte)2;
            this.bY = 0L;
        } else if (bC == 2) {
            if (this.bY < 10L) {
                ++this.bY;
                if (this.bY == 10L) {
                    r.b(24, r.b);
                }
            } else {
                if (this.bY == 10L) {
                    this.bY = er.au;
                    this.a(29, this.bh[1][0], this.bh[1][1], 1200 + this.bX);
                }
                if (er.au - this.bY > (long)(2000 + this.bX)) {
                    bN.b();
                    bC = (byte)3;
                    this.bY = 0L;
                }
            }
        } else if (bC == 3) {
            bh bh2;
            r.b(26, r.b);
            er.t.a(null, bO, fn.H, (byte)2, false, 0);
            if (bn != null) {
                bh2 = (bh)ax.a(el.bn.u, (short)el.bn.V);
                bn = bh2 != null ? bh.a(bh2.V, bh2.i, bh2.t, bh2.A, bh2.U, bh2.T, bh2.u, bh2.j, bh2.ab, false, bh2.v, bh2.q, (short)bh2.ac, bh2.y, bh2.z, bh2.p, (byte)0, (byte)0) : null;
            }
            if (bo != null) {
                bh2 = (bh)ax.a(el.bo.u, (short)el.bo.V);
                bo = bh2 != null ? bh.a(bh2.V, bh2.i, bh2.t, bh2.A, bh2.U, bh2.T, bh2.u, bh2.j, bh2.ab, false, bh2.v, bh2.q, (short)bh2.ac, bh2.y, bh2.z, bh2.p, (byte)0, (byte)0) : null;
            }
            bC = 0;
            bR = true;
            this.bP.b();
            bF = false;
            this.gU = null;
            this.gS = null;
        }
    }

    public void k() {
        if (bm != null && bZ > 0) {
            this.g();
        }
        if (bZ > 0) {
            bZ = (byte)(bZ - 1);
        }
        if (bC == 1) {
            if (dx.al == 0) {
                bF = false;
            }
            er.l();
            if (!er.I) {
                this.gS = null;
                this.gU = null;
            } else {
                this.bP.b();
            }
            if (bm != null) {
                bN.b();
                int n2 = el.bm.A;
                if (n2 > 14) {
                    n2 = 14;
                }
                for (int i2 = 0; i2 < el.bl[n2].g.length; ++i2) {
                    if (el.bl[n2].g[i2] <= 0) continue;
                    el.a(31, this.bh[i2][0], this.bh[i2][1], this.bh[5][0], this.bh[5][1], 1);
                }
                if (bE) {
                    el.a(31, this.bh[4][0], this.bh[4][1], this.bh[5][0], this.bh[5][1], 1);
                }
            }
            bC = (byte)2;
            this.bY = 0L;
        } else if (bC == 2) {
            if (this.bY < 10L) {
                ++this.bY;
                if (this.bY == 10L) {
                    r.b(24, r.b);
                }
            } else {
                if (er.au - this.bY > 12000L) {
                    this.bY = er.au;
                    this.a(29, this.bh[5][0], this.bh[5][1], 12100);
                }
                if (er.au - this.bY > 3700L && (bD == 3 || bD == 4)) {
                    bC = bD;
                    this.bY = 0L;
                }
            }
        } else if (bC == 3) {
            r.b(26, r.b);
            bN.b();
            el.a(32, this.bh[5][0], this.bh[5][1] - 11);
            el.a(33, this.bh[5][0], this.bh[5][1]);
            el.a(34, this.bh[5][0], this.bh[5][1]);
            bC = (byte)5;
            this.bY = 0L;
        } else if (bC == 4) {
            r.b(27, r.b);
            bN.b();
            el.a(11, this.bh[5][0], this.bh[5][1]);
            this.a(69, this.bh[5][0], this.bh[5][1] - 11, 300);
            this.a(69, this.bh[5][0], this.bh[5][1] - 11, 300);
            bC = (byte)5;
            this.bY = 0L;
        } else if (bC == 5) {
            ++this.bY;
            bh bh2 = (bh)ax.a(el.bm.u, (short)el.bm.V);
            if (!this.as) {
                bm = bh2 != null ? bh.a(bh2.V, bh2.i, bh2.t, bh2.A, bh2.U, bh2.T, bh2.u, bh2.j, bh2.ab, false, bh2.v, bh2.q, (short)bh2.ac, bh2.y, bh2.z, bh2.p, (byte)0, (byte)0) : null;
            }
            bA = bB;
            if (bN.a() == 0 || this.bY >= 100L) {
                er.t.a(null, bO, fn.H, (byte)2, false, 0);
                this.bY = 0L;
                bC = (byte)6;
            }
            bZ = 1;
        } else if (bC == 6) {
            if (el.bm.A == 15) {
                bm = null;
            }
            if (this.as && bm != null) {
                bm = null;
            }
            bC = 0;
            if (!er.I) {
                this.gS = this.bH;
                this.gU = this.bG;
                dx.ac = 0;
            } else {
                this.bP.b();
                if (bm != null) {
                    if (dx.al > 0) {
                        this.bP.a(this.bG);
                    } else {
                        this.bP.a(this.bH);
                        this.bP.a(this.bG);
                    }
                }
            }
        }
    }

    public void l() {
        if (bm != null && bZ > 0) {
            this.g();
        }
        if (bZ > 0) {
            bZ = (byte)(bZ - 1);
        }
        if (bC == 1) {
            if (dx.al == 0) {
                bF = false;
            }
            er.l();
            if (!er.I) {
                this.gS = null;
                this.gU = null;
            } else {
                this.bP.b();
            }
            if (bm != null) {
                bN.b();
                int n2 = el.bm.A;
                if (n2 > 14) {
                    n2 = 14;
                }
                for (int i2 = 0; i2 < el.bl[n2].g.length; ++i2) {
                    if (el.bl[n2].g[i2] <= 0) continue;
                    el.a(31, this.bh[i2][0], this.bh[i2][1], this.bh[5][0], this.bh[5][1], 1);
                }
                if (bE) {
                    el.a(31, this.bh[4][0], this.bh[4][1], this.bh[5][0], this.bh[5][1], 1);
                }
            }
            bC = (byte)2;
            this.bY = 0L;
        } else if (bC == 2) {
            if (this.bY < 10L) {
                ++this.bY;
                if (this.bY == 10L) {
                    r.b(24, r.b);
                }
            } else {
                if (er.au - this.bY > 12000L) {
                    this.bY = er.au;
                    this.a(29, this.bh[5][0], this.bh[5][1], 12100);
                }
                if (er.au - this.bY > 3700L && (bD == 3 || bD == 4)) {
                    bC = bD;
                    this.bY = 0L;
                }
            }
        } else if (bC == 3) {
            r.b(26, r.b);
            bN.b();
            el.a(32, this.bh[5][0], this.bh[5][1] - 11);
            el.a(33, this.bh[5][0], this.bh[5][1]);
            el.a(34, this.bh[5][0], this.bh[5][1]);
            bC = (byte)5;
            this.bY = 0L;
        } else if (bC == 4) {
            r.b(27, r.b);
            bN.b();
            el.a(11, this.bh[5][0], this.bh[5][1]);
            this.a(69, this.bh[5][0], this.bh[5][1] - 11, 300);
            this.a(69, this.bh[5][0], this.bh[5][1] - 11, 300);
            bC = (byte)5;
            this.bY = 0L;
        } else if (bC == 5) {
            ++this.bY;
            bh bh2 = (bh)ax.a(el.bm.u, (short)el.bm.V);
            if (!this.as) {
                bm = bh2 != null ? bh.a(bh2.V, bh2.i, bh2.t, bh2.A, bh2.U, bh2.T, bh2.u, bh2.j, bh2.ab, false, bh2.v, bh2.q, (short)bh2.ac, bh2.y, bh2.z, bh2.p, (byte)0, (byte)0) : null;
            }
            bA = bB;
            if (bN.a() == 0 || this.bY >= 100L) {
                er.t.a(null, bO, fn.H, (byte)2, false, 0);
                this.bY = 0L;
                bC = (byte)6;
            }
            bZ = 1;
        } else if (bC == 6) {
            if (el.bm.A == 15) {
                bm = null;
            }
            if (this.as && bm != null) {
                bm = null;
            }
            bC = 0;
            if (!er.I) {
                this.gS = this.bH;
                this.gU = this.bG;
                dx.ac = 0;
            } else {
                this.bP.b();
                if (bm != null) {
                    if (dx.al > 0) {
                        this.bP.a(this.bG);
                    } else {
                        this.bP.a(this.bH);
                        this.bP.a(this.bG);
                    }
                }
            }
        }
    }

    public void m() {
        if (bT && bC == 2) {
            bC = bD;
            this.bY = 0L;
        }
        if (bC == 1) {
            if (dx.al == 0) {
                bF = false;
            }
            er.l();
            if (!er.I) {
                this.gS = null;
                this.gU = null;
            } else {
                this.bP.b();
            }
            if (bm != null) {
                bN.b();
                for (int i2 = 0; i2 < el.bl[el.bm.A].g.length; ++i2) {
                    if (el.bl[el.bm.A].g[i2] <= 0) continue;
                    el.a(31, this.bh[i2][0], this.bh[i2][1], this.bh[5][0], this.bh[5][1], 1);
                }
                if (bE) {
                    el.a(31, this.bh[4][0], this.bh[4][1], this.bh[5][0], this.bh[5][1], 1);
                }
            }
            bC = (byte)2;
            this.bY = 0L;
        } else if (bC == 2) {
            if (this.bY < 10L) {
                ++this.bY;
                if (this.bY == 10L) {
                    r.b(24, r.b);
                }
            } else {
                if (er.au - this.bY > 12000L) {
                    this.bY = er.au;
                    this.a(29, this.bh[5][0], this.bh[5][1], 12100);
                }
                if (er.au - this.bY > 3700L && (bD == 3 || bD == 4)) {
                    bC = bD;
                    this.bY = 0L;
                }
            }
        } else if (bC == 3) {
            r.b(26, r.b);
            bN.b();
            el.a(32, this.bh[5][0], this.bh[5][1] - 11);
            el.a(33, this.bh[5][0], this.bh[5][1]);
            el.a(34, this.bh[5][0], this.bh[5][1]);
            bC = (byte)5;
            this.bY = 0L;
        } else if (bC == 4) {
            r.b(27, r.b);
            bN.b();
            el.a(11, this.bh[5][0], this.bh[5][1]);
            this.a(69, this.bh[5][0], this.bh[5][1] - 11, 300);
            this.a(69, this.bh[5][0], this.bh[5][1] - 11, 300);
            bC = (byte)5;
            this.bY = 0L;
        } else if (bC == 5) {
            ++this.bY;
            bh bh2 = (bh)ax.a(el.bm.u, (short)el.bm.V);
            if (!this.as) {
                bm = bh2 != null ? bh.a(bh2.V, bh2.i, bh2.t, bh2.A, bh2.U, bh2.T, bh2.u, bh2.j, bh2.ab, false, bh2.v, bh2.q, (short)bh2.ac, bh2.y, bh2.z, bh2.p, (byte)0, (byte)0) : null;
            }
            bA = bB;
            if (bN.a() == 0 || this.bY >= 100L) {
                if (!bT) {
                    er.t.a(null, bO, fn.H, (byte)2, false, 0);
                } else if (bD == 3) {
                    er.c(fr.g);
                } else if (bD == 4) {
                    er.c(fr.h);
                }
                this.bY = 0L;
                bC = (byte)6;
            }
        } else if (bC == 6) {
            bT = false;
            if (el.bm.A == 15) {
                bm = null;
            }
            if (this.as && bm != null) {
                bm = null;
            }
            bC = 0;
            if (bE) {
                this.n();
            }
            if (!er.I) {
                this.gS = this.bH;
                this.gU = this.bG;
                dx.ac = 0;
            } else {
                this.bP.b();
                if (bm != null) {
                    if (dx.al > 0) {
                        this.bP.a(this.bG);
                    } else {
                        this.bP.a(this.bH);
                        this.bP.a(this.bG);
                    }
                }
            }
        }
    }

    public void b_() {
        if (bC != 0) {
            return;
        }
        if (!(this.bP == null || er.t.a || er.x != null || er.y != null || dx.ac != 1 && dx.al <= 0)) {
            for (int i2 = 0; i2 < this.bP.a(); ++i2) {
                eo eo2 = (eo)this.bP.a(i2);
                eo2.c();
            }
        }
        super.b_();
    }

    public static void a(int n2, int n3, int n4, int n5, int n6, int n7) {
        z z2 = new z(n2, n3, n4, n5, n6, n7);
        bN.a(z2);
    }

    public static void a(int n2, int n3, int n4) {
        z z2 = new z(n2, n3, n4);
        bN.a(z2);
    }

    public void a(int n2, int n3, int n4, int n5) {
        ac ac2 = new ac(n2, n3, n4, n5, 0, 0);
        bN.a(ac2);
    }

    public void n() {
        for (int i2 = 0; i2 < ax.ai.a(); ++i2) {
            bh bh2 = (bh)ax.ai.a(i2);
            if (bh2.u != 7 || bh2.B != 11 || bW == null || el.bW.V != bh2.V) continue;
            gr.a().b((byte)0, (short)bh2.V, (byte)bh2.u);
            return;
        }
        bE = false;
    }

    static {
        bu = 0;
        bw = "";
        bx = 0;
        by = 0;
        bz = 0;
        bA = "test nao";
        bC = 0;
        bD = 0;
        bE = false;
        bN = new t("TabRebuildItem vecEffRe");
        bO = "";
        bQ = new t("TabRebuildItem vecGem");
        bR = false;
        bT = false;
        bW = null;
        bZ = 0;
    }
}

