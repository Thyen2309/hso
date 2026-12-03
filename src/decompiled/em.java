/*
 * Decompiled with CFR 0.152.
 */
public class em
extends dx {
    public static byte aQ = 0;
    public static byte aR = 1;
    public static byte aS = (byte)2;
    public static byte aT = (byte)3;
    public static byte aU = (byte)4;
    public static byte aV = (byte)5;
    public static byte aW = (byte)6;
    public static byte aX = (byte)7;
    public static byte aY = (byte)7;
    public static byte aZ = (byte)8;
    public static byte ba = (byte)9;
    public static byte bb = (byte)10;
    public static byte bc = (byte)11;
    public static byte bd = (byte)12;
    public static byte be = (byte)13;
    public static byte bf = (byte)14;
    public static byte bg = (byte)15;
    public static byte bh = (byte)16;
    public static byte bi = (byte)17;
    public static byte bj = (byte)18;
    public static byte bk = (byte)19;
    public static byte bl = (byte)-1;
    public static byte bm = 0;
    public static byte bn = 1;
    public static byte bo = (byte)2;
    public static byte bp = 0;
    public static byte bq = 1;
    public static boolean br;
    public static short bs;
    public static short bt;
    public static short bu;
    public static short bv;
    public static short bw;
    public static short bx;
    public static short by;
    public static short bz;
    public static boolean bA;
    int bB;
    int bC = 6;
    int bD = 6;
    int bE;
    int bF = 60;
    int bG = 0;
    int bH = 0;
    dt bI;
    String bJ = "";
    t bK = new t("TabShopNew vecShop");
    public static int bL;
    public cj bM = null;
    public byte bN;
    public static short bO;
    public boolean bP = false;
    private byte cY;
    public static byte bQ;
    public static o bR;
    eo bS;
    eo bT;
    eo bU;
    eo bV;
    eo bW;
    eo bX;
    eo bY;
    eo bZ;
    eo ca;
    eo cb;
    eo cc;
    eo cd;
    eo ce;
    eo cf;
    eo cg;
    eo ch;
    eo ci;
    eo cj;
    eo ck;
    eo cl;
    eo cm;
    eo cn;
    eo co;
    eo cp;
    eo cq;
    eo cr;
    eo cs;
    eo ct;
    eo cu;
    eo cv;
    eo cw;
    eo cx;
    eo cy;
    eo cz;
    eo cA;
    eo cB;
    eo cC;
    eo cD;
    eo cE;
    eo cF;
    eo cG;
    eo cH;
    eo cI;
    eo cJ;
    eo cK;
    eo cL;
    eo cM;
    eo cN;
    eo cO;
    eo cP;
    eo cQ;
    eo cR;
    dt cS;
    du cT;
    t cU = new t("list cmd");
    byte cV = 0;
    String cW = "";
    boolean cX;

    public em(t t2, byte by2, String string, int n2, byte by3) {
        this.a = by2;
        this.cX = false;
        this.X = this.D + dx.aa + dx.ab * 3;
        this.Y = this.E + er.af / 5 + dx.aa + 1;
        this.bC = dx.U / dx.aa;
        this.bE = dx.V / dx.aa;
        this.bF = t2.a();
        if (this.bF % this.bC != 0) {
            this.bF += this.bC - this.bF % this.bC;
        }
        if (this.a == 0 || this.a == 16) {
            this.bK = ax.ai;
            if (this.bF < cm.A) {
                this.bF = cm.A;
            }
        } else if (this.a == 15) {
            this.bK = ax.an;
        } else if (this.a == 9) {
            this.bK = ax.aj;
            if (this.bF < cm.B) {
                this.bF = cm.B;
            }
        } else if (this.a == 13) {
            this.bK = ax.ak;
            if (this.bF < cm.C) {
                this.bF = cm.B;
            }
        } else if (this.a == 12) {
            this.bK = ax.al;
        } else {
            this.bK = t2;
            bL = n2;
            this.cX = true;
        }
        this.bF = 42;
        this.cY = 0;
        bQ = (byte)(cm.A / 42);
        if (this.a == 13) {
            bQ = (byte)(cm.C / 42);
        }
        if (this.cX) {
            this.bF = this.bK.a();
        }
        this.bD = (this.bF - 1) / this.bC + 1;
        this.Z = string;
        this.bB = n2;
        this.cV = by3;
        if (by3 == bd) {
            this.bN = (byte)2;
        }
        if (by3 == be || by3 == bh) {
            this.bN = (byte)5;
        }
        if (string == null || string.length() == 0) {
            this.Z = "Name Tab";
        }
        this.bS = new eo(fr.at, 0, this);
        this.bT = new eo(fr.bC, 6, this);
        this.ak = new eo(fr.al, -1, this);
        if (er.I) {
            this.ak.a = fr.ac;
        }
        this.bU = new eo(fr.at, 2, this);
        this.bV = new eo(fr.at, 3, this);
        this.bW = new eo(fr.ck, 4, this);
        this.bX = new eo(fr.ck, 5, this);
        this.bY = new eo(fr.ab, 7, this);
        this.bZ = new eo(fr.ba, 8, this);
        this.ca = new eo(fr.ca, 11, this);
        this.cb = new eo(fr.ca, 10, this);
        this.cc = new eo(fr.eL, 13, this);
        this.cd = new eo(fr.eM, 14, this);
        this.ce = new eo(fr.eL, 15, this);
        this.cf = new eo(fr.eM, 16, this);
        this.cg = new eo(fr.eP, 17, this);
        this.ch = new eo(fr.fa, 20, this);
        this.ci = new eo(fr.eL, 21, this);
        this.cj = new eo(fr.af, 22, this);
        this.ck = new eo(fr.gi, 23, this);
        this.cl = new eo(fr.gy, 24, this);
        this.cm = new eo(fr.gv, 3, this);
        this.cn = new eo(fr.gT, 25, this);
        this.co = new eo(fr.bC, 26, this);
        this.cp = new eo(fr.gK, 27, this);
        this.cq = new eo(fr.ch, 28, this);
        this.cr = new eo(fr.gK, 29, this);
        this.ct = new eo(fr.hi, 30, this);
        this.cu = new eo(fr.at + " 1", 31, this);
        this.cv = new eo(fr.at + " 10", 32, this);
        this.cw = new eo(fr.at + " 30", 33, this);
        this.cx = new eo(fr.S, 36, this);
        this.cA = new eo(fr.R, 37, this);
        this.cz = new eo(fr.R, 38, this);
        this.cB = new eo(fr.eL, 39, this);
        this.cC = new eo(fr.L, 0, this);
        this.cy = new eo(fr.K, 40, this);
        this.cD = new eo(fr.E, 41, this);
        this.cE = new eo(fr.E, 42, this);
        this.cF = new eo(fr.A, 44, this);
        this.cG = new eo(fr.A, 45, this);
        this.cH = new eo(fr.at, 46, this);
        this.cI = new eo(fr.aC, 47, this);
        this.cJ = new eo(fr.y, 48, this);
        this.cK = new eo(fr.gr, 49, this);
        this.cM = new eo(fr.u, 52, this);
        this.cN = new eo(fr.eL, 53, this);
        this.cP = new eo(fr.R, 54, this);
        this.cO = new eo(fr.E, 55, this);
        this.cQ = new eo(fr.ek, 56, this);
        this.cR = new eo(fr.e, 57, this);
        this.b();
    }

    public static boolean a(String string, t t2) {
        try {
            if (er.C == null || er.b != er.C) {
                return false;
            }
            t t3 = er.C.b;
            for (int i2 = 0; i2 < t3.a(); ++i2) {
                int n2;
                Object object = t3.a(i2);
                if (!(object instanceof em)) continue;
                em em2 = (em)object;
                if (em2.cV != bk || em2.bB != gs.C || em2.Z == null || !em2.Z.equals(string)) continue;
                em2.bK.b();
                for (n2 = 0; n2 < t2.a(); ++n2) {
                    em2.bK.a(t2.a(n2));
                }
                n2 = em2.bF;
                em2.bF = em2.bK.a();
                em2.bD = (em2.bF - 1) / em2.bC + 1;
                if (em2.bD < 1) {
                    em2.bD = 1;
                }
                if (n2 != em2.bF) {
                    df.aX.a(0, em2.bD * dx.aa - dx.V - dx.ab + 8, 0, 0);
                }
                if (em2.bG >= em2.bK.a()) {
                    em2.bG = em2.bK.a() - 1;
                }
                em2.aD = null;
                em2.aF = null;
                em2.ap = null;
                dx.aC = 0;
                return true;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return false;
    }

    public void a(String string) {
        this.cW = string;
        this.bS.a = string;
        this.bV.a = string;
    }

    public void b() {
        this.bG = er.I ? -1 : 0;
        dx.aC = 0;
        int n2 = 0;
        if (this.a == 0 || this.a == 16) {
            if (bA) {
                ax.ai = fa.e(ax.ai);
                bA = false;
            }
            n2 = ax.ai.a();
        } else {
            n2 = this.a == 15 ? ax.an.a() : (this.a == 9 ? ax.aj.a() : (this.a == 12 ? ax.al.a() : (this.a == 13 ? ax.ak.a() : this.bK.a())));
        }
        df.aX.a(0, this.bD * dx.aa - dx.V - dx.ab + 8, 0, 0);
        this.cT = new du(this.X, this.Y, dx.U, dx.V, 0, 0, df.aX.g);
        this.ap = null;
        if (n2 == 0) {
            dx.ac = 0;
        } else if (!er.I) {
            if (this.a == 8) {
                this.gU = this.cV == aU ? this.bY : (this.cV == aY ? this.cm : this.bS);
            } else if (this.a == 9 || this.a == 15) {
                if (ax.aj.a() > 0) {
                    this.gU = this.bY;
                }
            } else if (this.a == 12) {
                if (ax.al.a() > 0) {
                    this.gU = this.bY;
                }
            } else if (this.a == 0 || this.a == 16) {
                if (ax.ai.a() > 0) {
                    this.gU = this.bY;
                }
            } else if (this.a == 13 && ax.ak.a() > 0) {
                this.gU = this.bY;
            }
            this.gT = this.ak;
        }
        this.cY = 0;
        super.b();
    }

    public void c() {
        dx.ac = 0;
        this.bG = 0;
        super.c();
    }

    public void a(int n2, Object object) {
        Object var3_3 = null;
        s.a("commandPointer index = " + n2);
        t t2 = this.a == 15 ? ax.an : (this.a == 0 || this.a == 16 ? ax.ai : (this.a == 9 ? ax.aj : (this.a == 13 ? ax.ak : (this.a == 12 ? ax.al : this.bK))));
        if (this.bG < 0 && n2 > 0) {
            return;
        }
        if (dx.al == 0) {
            dx.aC = 0;
        }
        switch (n2) {
            case 43: {
                bh bh2 = (bh)t2.a(this.bG);
                if (bh2 != null) {
                    ct ct2 = (ct)object;
                    int n3 = 0;
                    short s2 = 1;
                    try {
                        if (ct2 != null) {
                            n3 = ct2.a;
                            s2 = ct2.c;
                        }
                    }
                    catch (Exception exception) {
                        er.a(fr.B);
                        n3 = 0;
                        return;
                    }
                    short s3 = (short)bh2.V;
                    ct ct3 = new ct(s3, n3, s2, bh2.u);
                    ax.ao.a(ct3);
                    if (bh2.u == 4) {
                        bh bh3 = bh2.l();
                        bh3.N = s2;
                        ax.an.a(bh3);
                    } else if (bh2.u == 7) {
                        bh bh4 = bh2.n();
                        bh4.N = s2;
                        ax.an.a(bh4);
                    } else {
                        ax.an.a(bh2);
                    }
                }
                if (this.cU != null) {
                    this.cU.b();
                }
                er.l();
                break;
            }
            case 41: {
                break;
            }
        }
        if (object != null) {
            object = null;
        }
    }

    public void a(int n2, int n3) {
        ax ax2 = null;
        s.a("commandPointer index = " + n2);
        t t2 = this.a == 15 ? ax.an : (this.a == 0 || this.a == 16 ? ax.ai : (this.a == 9 ? ax.aj : (this.a == 13 ? ax.ak : (this.a == 12 ? ax.al : this.bK))));
        if (this.bG < 0 && n2 > 0) {
            return;
        }
        if (dx.al == 0) {
            dx.aC = 0;
        }
        switch (n2) {
            case -1: {
                this.c();
                break;
            }
            case 0: {
                ax2 = (ax)t2.a(this.bG);
                if (ax2 == null || ax2.f()) {
                    return;
                }
                if (this.cV == bg && (!er.I || er.I && s.l)) {
                    this.cH.a();
                    return;
                }
                if (ax2.ad != "") {
                    er.c(ax2.ad, this.bV);
                    return;
                }
                if (ax2.u == 4 || ax2.u == 7) {
                    this.cS = new dt();
                    this.cS.a(fr.aU, this.bU, true, -1, ax2.q, fr.bp, ax2.j());
                    er.x = this.cS;
                    break;
                }
                if (ax2.u == 3) {
                    this.bV.a = fr.at;
                    er.c(fr.aP + "1 " + ax2.g + ". " + fr.de + ax2.q + ax2.j() + "?", this.bV);
                    break;
                }
                if (ax2.u == 11) {
                    if (ax2.af == 2) {
                        String string = ax2.g;
                        if (ax2.ag != null && ax2.ag.length() > 0) {
                            string = string + ": " + ax2.ag;
                        }
                        er.a(string);
                        break;
                    }
                    gr.a().a(gs.C, (short)ax2.V, (short)1);
                    break;
                }
                if (ax2.u == 6) {
                    if (ax2.q > 0L) {
                        this.bV.a = fr.at;
                        er.c(fr.aP + ax2.g + ". " + fr.de + ax2.q + ax2.j() + "?", this.bV);
                        break;
                    }
                    if (ax2.t == cy.g.cs) {
                        er.a(fr.ew);
                        break;
                    }
                    this.bV.a = fr.bC;
                    er.c(fr.bB, this.bV);
                    break;
                }
                if (ax2.u != 8) break;
                this.bV.a = fr.ab;
                er.c(fr.ft, this.bV);
                break;
            }
            case 1: {
                ax ax3 = (ax)t2.a(this.bG);
                if (ax3 == null) {
                    return;
                }
                er.c(fr.bB, new eo(fr.bC, 6, this));
                break;
            }
            case 2: {
                bh bh2 = (bh)t2.a(this.bG);
                if (bh2 == null) {
                    return;
                }
                int n4 = 1;
                try {
                    n4 = Integer.parseInt(this.cS.a.l());
                }
                catch (Exception exception) {
                    n4 = 1;
                }
                gr.a().a((byte)this.bB, (short)bh2.V, (short)n4);
                er.l();
                break;
            }
            case 3: 
            case 31: {
                ax2 = (bh)t2.a(this.bG);
                if (ax2 == null || ax2.f()) {
                    return;
                }
                gr.a().a((byte)this.bB, (short)ax2.V, (short)1);
                er.l();
                break;
            }
            case 4: {
                ax2 = (bh)t2.a(this.bG);
                if (ax2 == null || ax2.f()) {
                    return;
                }
                er.c(fr.aT + ax2.g + "?", this.bX);
                break;
            }
            case 5: {
                ax2 = (bh)t2.a(this.bG);
                if (ax2 == null || ax2.f()) {
                    return;
                }
                gr.a().a((byte)ax2.u, (short)ax2.V, (byte)0);
                dx.aC = 0;
                er.l();
                break;
            }
            case 6: {
                bh bh3 = (bh)t2.a(this.bG);
                if (bh3 == null) {
                    return;
                }
                if (bh3.u == 5) {
                    er.a(fr.gN);
                    return;
                }
                if (bh3.u == 4) {
                    if (bh3.O > 1 || cm.v[bh3.O].c <= 0) {
                        if (cy.s.c_(2, 4) && bh3.O == 0) {
                            ++cy.s.b;
                            cy.s.e();
                        }
                        if (bh3.O >= 2 || (bh3.O != 0 || cy.g.bD != cy.g.bE) && (bh3.O != 1 || cy.g.bF != cy.g.bG)) {
                            if (bh3.O == ax.c) {
                                if (!cy.g.aw()) {
                                    cy.b().k();
                                }
                            } else {
                                gr.a().f((short)bh3.V);
                                if (bh3.O < 2) {
                                    cm.v[bh3.O].c = 2000;
                                    cm.v[bh3.O].d = 2000;
                                    cm.v[bh3.O].b = s.a();
                                }
                            }
                        }
                    }
                } else {
                    int n5 = 0;
                    if (bh3.ab < 12) {
                        n5 = fm.V[bh3.ab];
                    }
                    if (n5 == -1) {
                        fj fj2;
                        Object object;
                        Object object2;
                        t t3 = new t("TabShopNew menu");
                        eo eo2 = new eo(fr.aR, 12, 0, (ez)this);
                        ax ax4 = (ax)ax.ah.a("3");
                        if (ax4 != null && (object2 = cb.d((short)ax4.t)) != null && ((fj)object2).a != null) {
                            if (((fj)object2).b == 0 || ((fj)object2).c == 0) {
                                ((fj)object2).c = (short)p.b(((fj)object2).a.a);
                                ((fj)object2).b = (short)p.a(((fj)object2).a.a);
                            }
                            object = new fe(((fj)object2).a, ((fj)object2).b, ((fj)object2).c);
                            eo2.a((fe)object);
                        }
                        object2 = new eo(fr.aS, 12, 1, (ez)this);
                        object = (ax)ax.ah.a("9");
                        if (object != null && (fj2 = cb.d((short)((ax)object).t)) != null && fj2.a != null) {
                            if (fj2.b == 0 || fj2.c == 0) {
                                fj2.c = (short)p.b(fj2.a.a);
                                fj2.b = (short)p.a(fj2.a.a);
                            }
                            fe fe2 = new fe(fj2.a, fj2.b, fj2.c);
                            ((eo)object2).a(fe2);
                        }
                        t3.a(eo2);
                        t3.a(object2);
                        er.t.a(t3, 2, fr.dE, false, null);
                    } else {
                        if (bh3.u == 7) {
                            gr.a().i((short)bh3.V);
                        } else {
                            gr.a().b((byte)bh3.V, (byte)n5);
                        }
                        if (cy.s.c_(3, 4)) {
                            ++cy.s.b;
                            cy.s.e();
                        }
                    }
                }
                dx.aC = 0;
                if (cy.s.c_(2, 5) || cy.s.c_(3, 5)) break;
                er.l();
                break;
            }
            case 7: {
                ax2 = (ax)t2.a(this.bG);
                if (ax2 == null) {
                    return;
                }
                t t4 = new t("TabShopNew menu2");
                t4 = this.a(ax2);
                String string = fr.bA;
                if (this.cV == aU) {
                    string = fr.fu;
                }
                er.t.a(t4, 2, string, false, null);
                if (!cy.s.c_(2, 9) && !cy.s.c_(2, 4) && !cy.s.c_(3, 4)) break;
                fn.v = true;
                break;
            }
            case 8: {
                t t5 = new t("TabShopNew menu3");
                for (int i2 = 0; i2 < 5; ++i2) {
                    eo eo3 = !er.I ? (j.E ? new eo(fr.ap + dh.X[i2], 9, i2, (ez)this) : new eo(fr.ap + dh.W[i2], 9, i2, (ez)this)) : new eo(fr.cI + (i2 + 1), 9, i2, (ez)this);
                    t5.a(eo3);
                }
                er.t.a(t5, 2, fr.ba, false, null);
                if (cy.s.a < 0 || !cy.s.c_(2, 9)) break;
                cy.s.b = 10;
                fn.v = true;
                break;
            }
            case 9: {
                ax2 = (bh)t2.a(this.bG);
                if (ax2 == null || ax2.O > 1) {
                    return;
                }
                if (n3 == 2) {
                    er.a(fr.eJ);
                    return;
                }
                cm.z[cm.d][n3].a(ax2.V, fx.g, ax2.O);
                en.j();
                if (cy.s.a < 0 || !cy.s.c_(2, 9) && !cy.s.c_(2, 10)) break;
                cy.s.b = 11;
                cy.s.e();
                break;
            }
            case 10: {
                ax2 = (bh)t2.a(this.bG);
                if (ax2 == null || ax2.f()) {
                    return;
                }
                gr.a().a((byte)ax2.u, (short)ax2.V, (byte)1);
                if (er.I) {
                    this.bG = -1;
                }
                dx.aC = 0;
                er.l();
                break;
            }
            case 11: {
                ax2 = (bh)t2.a(this.bG);
                if (ax2 == null || ax2.f()) {
                    return;
                }
                int n6 = 0;
                if (ax2.u == 3) {
                    n6 = (1 + ax2.ac / bu) * bt * (100 + ax2.U * bv) / 100;
                    if (n6 > bx) {
                        n6 = bx;
                    }
                } else {
                    n6 = ax2.u == 5 ? ax2.N * bw : bs;
                }
                if (ax2.u == 3) {
                    if (ax2.U == 0) {
                        n6 = 1;
                    }
                    if (ax2.U == 1) {
                        n6 = 3;
                    }
                }
                er.c(fr.cb + ax2.g + "? " + fr.de + n6 + " " + fr.cl + ".", this.cb);
                break;
            }
            case 12: {
                ax2 = (bh)t2.a(this.bG);
                if (ax2 == null) break;
                if (n3 == 0) {
                    gr.a().b((byte)ax2.V, (byte)3);
                    break;
                }
                if (n3 != 1) break;
                gr.a().b((byte)ax2.V, (byte)9);
                break;
            }
            case 13: {
                ax2 = (bh)t2.a(this.bG);
                if (ax2 != null) {
                    int n7 = 1;
                    if (ax2.u == 4 || ax2.u == 7) {
                        try {
                            n7 = Integer.parseInt(this.cS.a.l());
                        }
                        catch (Exception exception) {
                            n7 = 1;
                        }
                    }
                    gr.a().a(bm, (short)ax2.V, (byte)ax2.u, (short)n7);
                    if (er.I) {
                        this.bG = -1;
                    }
                }
                er.l();
                break;
            }
            case 14: {
                ax2 = (bh)t2.a(this.bG);
                if (ax2 != null) {
                    int n8 = 1;
                    if (ax2.u == 4 || ax2.u == 7) {
                        try {
                            n8 = Integer.parseInt(this.cS.a.l());
                        }
                        catch (Exception exception) {
                            n8 = 1;
                        }
                    }
                    gr.a().a(bn, (short)ax2.V, (byte)ax2.u, (short)n8);
                    if (er.I) {
                        this.bG = -1;
                    }
                }
                er.l();
                break;
            }
            case 15: {
                ax2 = (bh)t2.a(this.bG);
                if (ax2 == null || ax2.u != 4 && ax2.u != 7) break;
                this.cS = new dt();
                this.cS.a(fr.eN, this.cc, true, fr.fg);
                er.x = this.cS;
                break;
            }
            case 16: {
                ax2 = (bh)t2.a(this.bG);
                if (ax2 == null || ax2.u != 4 && ax2.u != 7) break;
                this.cS = new dt();
                this.cS.a(fr.eO, this.cd, true, fr.ek);
                er.x = this.cS;
                break;
            }
            case 17: {
                t t6 = new t("TabShopNew menusell");
                t6.a(new eo(fr.eR, 19, 0, (ez)this));
                t6.a(new eo(fr.eQ, 19, 1, (ez)this));
                er.t.a(t6, 2, fr.ca, false, null);
                break;
            }
            case 18: {
                for (int i3 = 0; i3 < ax.ai.a(); ++i3) {
                    bh bh4 = (bh)ax.ai.a(i3);
                    if (n3 == 0) {
                        if (bh4.u != 3 || bh4.U != 0 || bh4.A != 0) continue;
                        gr.a().a((byte)bh4.u, (short)bh4.V, (byte)1);
                        continue;
                    }
                    if (n3 != 1 || bh4.u != 3 || bh4.U != 1 || bh4.A != 0) continue;
                    gr.a().a((byte)bh4.u, (short)bh4.V, (byte)1);
                }
                if (er.I) {
                    this.bG = -1;
                }
                er.l();
                break;
            }
            case 19: {
                int n9 = 0;
                for (int i4 = 0; i4 < ax.ai.a(); ++i4) {
                    bh bh5 = (bh)ax.ai.a(i4);
                    if (n3 == 0) {
                        if (bh5.u != 3 || bh5.U != 0) continue;
                        ++n9;
                        continue;
                    }
                    if (n3 != 1 || bh5.u != 3 || bh5.U != 1) continue;
                    ++n9;
                }
                if (n9 == 0) {
                    if (n3 == 0) {
                        er.a(fr.eS);
                        break;
                    }
                    if (n3 != 1) break;
                    er.a(fr.eT);
                    break;
                }
                if (n3 == 0) {
                    er.c(fr.cb + n9 + fr.eU, new eo(fr.ca, 18, 0, (ez)this));
                    break;
                }
                if (n3 != 1) break;
                er.c(fr.cb + n9 + fr.eV, new eo(fr.ca, 18, 1, (ez)this));
                break;
            }
            case 20: {
                ax2 = (bh)ax.ai.a(this.bG);
                if (ax2 == null) break;
                gr.a().b((byte)0, (short)ax2.V, (byte)ax2.u);
                if (dx.al <= 0) break;
                this.bG = -1;
                dx.aC = 0;
                break;
            }
            case 21: {
                ax2 = (bh)ax.ai.a(this.bG);
                if (ax2 == null) break;
                byte by2 = bj.c(ax2.V) ? (byte)6 : 1;
                gr.a().b(by2, (short)ax2.V, (byte)ax2.u);
                if (dx.al <= 0) break;
                this.bG = -1;
                dx.aC = 0;
                break;
            }
            case 22: {
                gr.a().k((byte)8);
                er.a(fr.aQ, new eo(fr.ac, -1));
                break;
            }
            case 23: {
                ax2 = (bh)ax.ai.a(this.bG);
                if (ax2 == null) break;
                gr.a().b((byte)0, (short)ax2.V);
                break;
            }
            case 24: {
                ax2 = (bh)ax.ai.a(this.bG);
                if (ax2 == null) break;
                gr.a().a((byte)2, 0, (short)ax2.V);
                break;
            }
            case 25: {
                s.a("Deposit pet ------- ");
                ax2 = (ax)t2.a(this.bG);
                if (ax2 != null) {
                    int n10 = 1;
                    gr.a().b(bq, (short)ax2.V, (byte)ax2.u, (short)n10);
                    s.b("ap trung " + ax2.V + " " + ax2.u + " " + n10);
                    if (er.I) {
                        this.bG = -1;
                    }
                }
                er.l();
                break;
            }
            case 26: {
                s.a("withdraw pet ------- ");
                ax2 = (ax)t2.a(this.bG);
                if (ax2 != null) {
                    boolean bl2 = true;
                    gr.a().b(bp, (short)ax2.V, (byte)ax2.u, (short)(bl2 ? 1 : 0));
                    if (er.I) {
                        this.bG = -1;
                    }
                } else {
                    s.b("null cmnr");
                }
                er.l();
                break;
            }
            case 27: {
                if (this.bM == null) {
                    return;
                }
                ax2 = (ax)t2.a(this.bG);
                gr.a().a((short)this.bM.V, (short)ax2.V, (byte)ax2.u, dz.aM);
                break;
            }
            case 28: {
                ax2 = (ax)t2.a(this.bG);
                if (ax2 == null || ax2.u != 9) break;
                er.a((cj)ax2, (byte)0);
                break;
            }
            case 29: {
                ax2 = (ax)ax.ak.a(this.bG);
                if (ax2 != null && ax2.u == 9) {
                    er.a((cj)ax2, (byte)0);
                }
                t t7 = new t("TabShopNew vectab");
                em em2 = new em(ax.ai, 0, fr.gK, -1, ba);
                em2.bM = dz.aL;
                t7.a(em2);
                er.D = new dm();
                er.D.a = 0;
                er.D.a(t7);
                er.D.a(er.b);
                break;
            }
            case 30: {
                ax2 = (bh)ax.ai.a(this.bG);
                if (ax2 == null) break;
                gr.a().b((byte)4, (short)ax2.V, (byte)ax2.u);
                if (dx.al <= 0) break;
                this.bG = -1;
                dx.aC = 0;
                break;
            }
            case 32: {
                ax2 = (bh)t2.a(this.bG);
                if (ax2 == null || ax2.f()) {
                    return;
                }
                t t8 = new t("TabShopNew menu4");
                String string = fr.aP + " " + 10 + " " + ax2.g + " " + fr.de + " " + ax2.q * 10L + " " + (ax2.Z == 0 ? fr.cl : fr.cm);
                t8.a(new eo(fr.hf, 34, 10, (ez)this));
                t8.a(new eo(fr.aC, 35, this));
                er.a(string, t8);
                break;
            }
            case 33: {
                ax2 = (bh)t2.a(this.bG);
                if (ax2 == null || ax2.f()) {
                    return;
                }
                t t9 = new t("TabShopNew menu5");
                String string = fr.aP + " " + 30 + " " + ax2.g + " " + fr.de + " " + ax2.q * 30L + " " + (ax2.Z == 0 ? fr.cl : fr.cm);
                t9.a(new eo(fr.hf, 34, 30, (ez)this));
                t9.a(new eo(fr.aC, 35, this));
                er.a(string, t9);
                break;
            }
            case 34: {
                ax2 = (bh)t2.a(this.bG);
                if (ax2 == null || ax2.f()) {
                    return;
                }
                gr.a().a((byte)this.bB, (short)ax2.V, (short)n3);
                er.l();
                break;
            }
            case 35: {
                er.l();
                break;
            }
            case 36: 
            case 40: {
                bh bh6 = (bh)ax.ai.a(this.bG);
                if (bh6 == null) break;
                el.bm = bh6;
                el.bZ = 1;
                if (dx.al <= 0) break;
                this.bG = -1;
                dx.aC = 0;
                break;
            }
            case 37: {
                bh bh7 = (bh)ax.ai.a(this.bG);
                if (bh7 == null) break;
                if (el.bQ.a() > this.bN) {
                    er.a(fr.P);
                    return;
                }
                el.b(bh7);
                if (dx.al <= 0) break;
                this.bG = -1;
                dx.aC = 0;
                break;
            }
            case 38: {
                el.bQ.b();
                el.bm = null;
                bh bh8 = (bh)ax.ai.a(this.bG);
                if (bh8 == null) break;
                if (bh8.N < this.bN) {
                    er.a(fr.O);
                    return;
                }
                for (int i5 = 0; i5 < this.bN; ++i5) {
                    el.b(bh8);
                    if (dx.al <= 0) continue;
                    this.bG = -1;
                    dx.aC = 0;
                }
                break;
            }
            case 39: {
                ax2 = (bh)t2.a(this.bG);
                if (ax2 == null) {
                    return;
                }
                if (this.cV == bd) {
                    if (!el.b(ax2)) break;
                    el.a(ax2);
                    break;
                }
                if (this.cV != be) break;
                el.bQ.b();
                break;
            }
            case 41: {
                this.cS = new dt();
                String[] stringArray = new String[]{fr.D};
                this.cS.a(stringArray, this.cE, (short)-1, (short)0, fr.E);
                er.x = this.cS;
                break;
            }
            case 42: {
                bh bh9 = (bh)t2.a(this.bG);
                if (bh9 == null) {
                    return;
                }
                int n11 = 1;
                int n12 = 1;
                String[] stringArray = this.cS.b();
                if (stringArray != null) {
                    try {
                        if (stringArray.length == 1) {
                            if (stringArray[0] != null) {
                                n11 = Integer.parseInt(stringArray[0]);
                            }
                        } else if (stringArray.length == 2) {
                            if (stringArray[0] != null) {
                                n11 = Integer.parseInt(stringArray[0]);
                            }
                            if (stringArray[1] != null) {
                                n12 = Integer.parseInt(stringArray[1]);
                            }
                        }
                    }
                    catch (Exception exception) {
                        er.a(fr.B);
                        n11 = 1;
                        return;
                    }
                }
                String string = fr.C + bh9.g + " " + fr.de + " " + bh.a((long)n11) + " " + fr.cl + " ?";
                if (n12 > 1) {
                    string = fr.C + " " + n12 + " " + bh9.g + " " + fr.de + " " + bh.a((long)n11) + " " + fr.cl + " ?";
                }
                ct ct2 = new ct();
                ct2.a = n11;
                ct2.c = (short)n12;
                t t10 = new t();
                t10.a(new eo(fr.hf, 43, ct2, (ez)this));
                t10.a(new eo(fr.aC, 35, this));
                er.a(string, t10);
                break;
            }
            case 44: {
                this.cS = new dt();
                this.cS.a(fr.z, this.cG, false, -1, 0L, "");
                er.x = this.cS;
                break;
            }
            case 45: {
                gr.a().a(0, ax.ao, this.cS.a.l(), (short)0, 0, (byte)0);
                er.l();
                if (this.cU == null) break;
                this.cU.b();
                this.cU.a(this.cJ);
                this.a(this.cU);
                break;
            }
            case 46: {
                bh bh10 = (bh)t2.a(this.bG);
                if (bh10 == null) break;
                if (bh10.u == 3) {
                    gr.a().a(2, null, "", bO, bh10.V, (byte)bh10.u);
                    break;
                }
                if (bh10.u == 7) {
                    gr.a().a(2, null, "", bO, bh10.V, (byte)bh10.u);
                    break;
                }
                if (bh10.u != 4) break;
                gr.a().a(2, null, "", bO, bh10.V, (byte)bh10.u);
                break;
            }
            case 47: {
                ax.ao.b();
                ax.an.b();
                break;
            }
            case 48: {
                gr.a().a(4, null, "", (short)0, 0, (byte)0);
                break;
            }
            case 49: {
                this.bI = new dt();
                this.bI.a(fr.gf, new eo(fr.aE, 50, this), false, fr.gq);
                er.x = this.bI;
                break;
            }
            case 50: {
                this.bJ = this.bI.a.l();
                if (this.bJ == null || this.bJ.length() <= 0) break;
                er.c(fr.ge + " (" + fr.gh + bz + " " + fr.cm + ")" + fr.gp + "\n" + this.bJ, new eo(fr.aE, 51, this));
                break;
            }
            case 51: {
                gr.a().c(this.bJ);
                er.l();
                break;
            }
            case 52: {
                bh bh11 = (bh)ax.ai.a(this.bG);
                if (bh11 != null) {
                    if (el.bm != null) {
                        el.bm = null;
                    }
                    gr.a().c((byte)0, (short)bh11.V, (byte)bh11.u);
                }
                this.cU.b();
                break;
            }
            case 53: {
                bh bh12 = (bh)ax.ai.a(this.bG);
                if (bh12 != null) {
                    gr.a().c((byte)1, (short)bh12.V, (byte)bh12.u);
                }
                this.cU.b();
                break;
            }
            case 54: {
                bh bh13 = (bh)ax.ai.a(this.bG);
                if (bh13 != null) {
                    el.bm = bh13;
                    gr.a().c((byte)0, (short)bh13.V, (byte)bh13.u);
                }
                this.cU.b();
                break;
            }
            case 55: {
                this.cS = new dt();
                String[] stringArray = new String[]{fr.D, fr.fX};
                this.cS.a(stringArray, this.cE, (short)-1, (short)0, fr.E);
                er.x = this.cS;
                break;
            }
            case 56: {
                this.cY = (byte)(this.cY + 1);
                if (this.cY > bQ - 1) {
                    this.cY = 0;
                }
                if (er.I) break;
                if (this.cY == 0) {
                    this.bG = 0;
                }
                if (this.cY != 1) break;
                this.bG = 42;
                break;
            }
            case 57: {
                bh bh14 = (bh)t2.a(this.bG);
                if (bh14 == null) break;
                gr.a().b((byte)6, (byte)bh14.u, (short)bh14.V);
            }
        }
    }

    public t a(ax ax2) {
        t t2 = new t("TabShopNew menu7");
        if (this.a == 9 && (bQ = (byte)(cm.B / 42)) == 1 && ax.aj.a() > 42) {
            bQ = (byte)2;
        }
        if (this.a == 0) {
            bQ = (byte)(cm.A / 42);
        }
        if (this.a != 8 && bQ > 1) {
            t2.a(this.cQ);
        }
        if (this.cV == bj) {
            t2.a(this.cP);
            return t2;
        }
        if (this.cV == bi) {
            return t2;
        }
        if (this.cV == bj) {
            return t2;
        }
        if (cy.g.aw()) {
            t2.a(this.cJ);
            t2.a(this.cK);
            return t2;
        }
        if (this.cV == bg) {
            t2.a(this.cH);
            return t2;
        }
        if (this.a == 15) {
            t2.a(this.cF);
            t2.a(this.cI);
            return t2;
        }
        if (this.a == 16) {
            if (ax.an.a() > 0) {
                for (int i2 = 0; i2 < ax.an.a(); ++i2) {
                    bh bh2 = (bh)ax.an.a(i2);
                    if (bh2.V != ax2.V) continue;
                    return t2;
                }
            }
            if (ax2.u == 3) {
                t2.a(this.cD);
            } else {
                t2.a(this.cO);
            }
        } else if (this.a == 0 && !this.bP) {
            if (this.cV == bg) {
                t2.a(this.cH);
            } else if (this.cV == bf) {
                if (ax2.u == 7 && ax2.B == ax.b) {
                    t2.a(this.cA);
                }
                if (ax2.u == 3) {
                    t2.a(this.cy);
                }
            } else if (this.cV == bh) {
                if (ax2.u == 7) {
                    if (el.bQ.a() > 0) {
                        bh bh3 = (bh)el.bQ.a(0);
                        if (bh3.V == ax2.V) {
                            t2.a(this.cN);
                            return t2;
                        }
                    }
                    t2.a(this.cM);
                }
            } else if (this.cV == be) {
                if (ax2.u == 7 && ax2.B == ax.a) {
                    if (!el.b(ax2)) {
                        t2.a(this.cz);
                    }
                    if (el.b(ax2)) {
                        t2.a(this.cB);
                    }
                }
            } else if (this.cV == bd) {
                if (ax2.u == 3) {
                    if (!(br || el.bm != null && el.bm.V == ax2.V && el.bm.u == ax2.u)) {
                        t2.a(this.cx);
                    }
                } else if (ax2.u == 7 && ax2.B == 49) {
                    t2.a(this.cA);
                    if (el.b(ax2)) {
                        t2.a(this.cB);
                    }
                }
            } else if (this.cV == aT) {
                if (ax2.u == 3) {
                    if (!br) {
                        if (el.bm == null || el.bm.V != ax2.V || el.bm.u != ax2.u) {
                            t2.a(this.ch);
                        } else {
                            t2.a(this.ci);
                        }
                    }
                } else if (ax2.u == 7) {
                    if (ax2.B == 11) {
                        if (!br) {
                            if (!el.bE) {
                                el.bW = ax2;
                                t2.a(this.ch);
                            } else {
                                t2.a(this.ci);
                            }
                        }
                    } else if (bj.c((short)ax2.V) && br) {
                        if (el.bm == null || el.bm.V != ax2.V || el.bm.u != ax2.u) {
                            t2.a(this.ct);
                        } else {
                            t2.a(this.ci);
                        }
                    }
                }
            } else if (this.cV == aW) {
                if (ax2.u == 3) {
                    t2.a(this.ck);
                }
            } else if (this.cV == aS) {
                if (ax2.u != 5) {
                    if (ax2.u == 4 || ax2.u == 7) {
                        t2.a(this.cf);
                    } else {
                        t2.a(this.cd);
                    }
                }
            } else if (this.cV == aZ) {
                if (ax2.u == 3 && ax2.ab == 14) {
                    t2.a(this.cn);
                }
            } else if (this.cV == aX) {
                if (ax2.u == 3 && ax2.ab == 7) {
                    t2.a(this.cl);
                }
            } else if (this.cV == ba) {
                t2.a(this.cp);
            } else {
                if (er.b == er.C && ax2.y == 1) {
                    t2.a(this.ca);
                    if (ax2.u == 3) {
                        t2.a(this.cg);
                    }
                }
                if (er.b != er.C) {
                    t2.a(this.bT);
                    if (ax2.u == 4 && ax2.O < 2) {
                        t2.a(this.bZ);
                    }
                }
                if (er.b == er.B) {
                    t2.a(this.bW);
                }
            }
        } else if (this.a == 9) {
            if (ax2.u == 4 || ax2.u == 7) {
                t2.a(this.ce);
            } else {
                t2.a(this.cc);
            }
        } else if (this.a != 15) {
            if (this.a == 13) {
                if (this.cV == aZ && ax2.u == 9) {
                    t2.a(this.cr);
                    t2.a(this.co);
                }
            } else if (this.a == 12) {
                t2.a(this.bT);
            } else {
                t t3;
                this.bS.a = fr.at;
                if (this.bB == gs.g) {
                    this.bS.a = this.cW;
                }
                if (ax2.u == 6 && ax2.q <= 0L) {
                    this.bS.a = fr.bC;
                }
                if (ax2.u == 11 && ax2.af > 0) {
                    this.bS.a = fr.bC;
                }
                if (this.cV == aY) {
                    t2.a(this.cm);
                } else if (!(this.cV == bc || this.bP || (ax2 = (ax)(t3 = this.bK).a(this.bG)) == null && ax2.f())) {
                    if (ax2.u == 4 || ax2.u == 7) {
                        t2.a(this.cu);
                        t2.a(this.cv);
                        t2.a(this.cw);
                        t2.a(this.cC);
                    } else {
                        t2.a(this.bS);
                    }
                }
                if (this.cV == aU) {
                    this.bS.a = fr.ab;
                    t2.a(this.cj);
                }
            }
        }
        if (this.a == 0) {
            t2.a(this.cR);
        }
        return t2;
    }

    public void b(n n2) {
        ct ct2;
        Object object;
        int n3;
        t t2 = this.a == 15 ? ax.an : (this.a == 0 || this.a == 16 ? ax.ai : (this.a == 9 ? ax.aj : (this.a == 13 ? ax.ak : (this.a == 12 ? ax.al : this.bK))));
        er.a(n2);
        n2.a(this.X - dx.ab, this.Y, dx.U + dx.ab * 2, dx.V - dx.ab / 2 + 1);
        n2.e();
        n2.b(this.X - dx.ab, this.Y, dx.U + dx.ab * 2, dx.V - dx.ab / 2 + 1);
        n2.a(-df.aX.b, -df.aX.c);
        int n4 = t2.a();
        if (n4 > 42) {
            n4 = 42;
        }
        if (this.cX) {
            n4 = this.bK.a();
        }
        int n5 = n4 * this.cY;
        for (n3 = 0; n3 < n4; ++n3) {
            bh bh2;
            object = (ax)t2.a(n3 + n5);
            if (object == null) continue;
            if (((ax)object).u == 7) {
                bh bh3 = ax.c(((ax)object).V);
                if (bh3 != null) {
                    ((ax)object).a(bh3.g, bh3.t, 7, ((ax)object).q, ((ax)object).Z, bh3.h, (short)bh3.Y, bh3.B, (short)1, bh3.y, bh3.z);
                    ((ax)object).f(bh3.U);
                    ((ax)object).a(n2, this.X + dx.aa / 2 + n3 % this.bC * dx.aa, this.Y + dx.aa / 2 + n3 / this.bC * dx.aa, dx.aa, 0, 0);
                } else {
                    ax.d(((ax)object).V);
                }
            } else {
                ((ax)object).a(n2, this.X + dx.aa / 2 + n3 % this.bC * dx.aa, this.Y + dx.aa / 2 + n3 / this.bC * dx.aa, dx.aa, 0, 0);
            }
            if (((ax)object).p > 0) {
                n2.a(ez.hh, 0, 0, dx.aa - 1, dx.aa - 1, 0, this.X + dx.aa / 2 + n3 % this.bC * dx.aa, this.Y + dx.aa / 2 + n3 / this.bC * dx.aa, 3, true);
            }
            if (this.a == 16 && !cy.g.aw() && ax.an.a() > 0) {
                for (int i2 = 0; i2 < ax.an.a(); ++i2) {
                    bh2 = (bh)ax.an.a(i2);
                    if (bh2.V != ((ax)object).V) continue;
                    n2.a(-2737107);
                    n2.b(this.X + dx.aa / 2 + n3 % this.bC * dx.aa - dx.aa / 2 + 4, this.Y + dx.aa / 2 + n3 / this.bC * dx.aa - dx.aa / 2 + 4, dx.aa - 8, dx.aa - 8, true);
                }
            }
            if (this.cV == bj || this.cV == bh || this.cV == bd || this.cV == be || this.cV == bf) {
                if (el.bm != null && ((ax)object).V == el.bm.V && ((ax)object).u == el.bm.u) {
                    n2.a(-397307);
                    n2.b(this.X + dx.aa / 2 + n3 % this.bC * dx.aa - dx.aa / 2 + 4, this.Y + dx.aa / 2 + n3 / this.bC * dx.aa - dx.aa / 2 + 4, dx.aa - 8, dx.aa - 8, true);
                }
                if (el.bQ.a() > 0) {
                    for (int i3 = 0; i3 < el.bQ.a(); ++i3) {
                        bh2 = (bh)el.bQ.a(i3);
                        n2.a(-397307);
                        if (bh2 == null || ((ax)object).B != ax.a && ((ax)object).B != ax.b && this.cV != bh || ((ax)object).V != bh2.V || ((ax)object).u != bh2.u) continue;
                        n2.b(this.X + dx.aa / 2 + n3 % this.bC * dx.aa - dx.aa / 2 + 4, this.Y + dx.aa / 2 + n3 / this.bC * dx.aa - dx.aa / 2 + 4, dx.aa - 8, dx.aa - 8, true);
                    }
                }
            } else if (this.cV == aT) {
                if (el.bm != null && (((ax)object).V == el.bm.V && ((ax)object).u == el.bm.u || ((ax)object).u == 7 && ((ax)object).B == 11 && el.bE)) {
                    n2.a(-397307);
                    n2.b(this.X + dx.aa / 2 + n3 % this.bC * dx.aa - dx.aa / 2 + 4, this.Y + dx.aa / 2 + n3 / this.bC * dx.aa - dx.aa / 2 + 4, dx.aa - 8, dx.aa - 8, true);
                }
            } else if (this.cV == aW) {
                if (el.bo != null && ((ax)object).V == el.bo.V && ((ax)object).u == el.bo.u) {
                    n2.a(-397307);
                    n2.b(this.X + dx.aa / 2 + n3 % this.bC * dx.aa - dx.aa / 2 + 4, this.Y + dx.aa / 2 + n3 / this.bC * dx.aa - dx.aa / 2 + 4, dx.aa - 8, dx.aa - 8, true);
                }
                if (el.bn != null && ((ax)object).V == el.bn.V && ((ax)object).u == el.bn.u) {
                    n2.a(-2737107);
                    n2.b(this.X + dx.aa / 2 + n3 % this.bC * dx.aa - dx.aa / 2 + 4, this.Y + dx.aa / 2 + n3 / this.bC * dx.aa - dx.aa / 2 + 4, dx.aa - 8, dx.aa - 8, true);
                }
            } else if (this.cV == aX && el.bp != null && ((ax)object).V == el.bp.V && ((ax)object).u == el.bp.u) {
                n2.a(-397307);
                n2.b(this.X + dx.aa / 2 + n3 % this.bC * dx.aa - dx.aa / 2 + 4, this.Y + dx.aa / 2 + n3 / this.bC * dx.aa - dx.aa / 2 + 4, dx.aa - 8, dx.aa - 8, true);
            }
            if (((ax)object).u != 4 || ((ax)object).O >= 2 || this.a != 0 || cm.v[((ax)object).O].c <= 0) continue;
            n2.a(ez.hh, 0, 0, dx.aa - 1, dx.aa - 1, 0, this.X + dx.aa / 2 + n3 % this.bC * dx.aa, this.Y + dx.aa / 2 + n3 / this.bC * dx.aa, 3, false);
        }
        n2.a(dx.ax[1]);
        n2.b(this.X, this.Y, dx.U, dx.aa * this.bD, true);
        for (n3 = 0; n3 < this.bC / 2; ++n3) {
            n2.b(this.X + dx.aa + n3 * dx.aa * 2, this.Y, (int)dx.aa, dx.aa * this.bD, true);
        }
        for (n3 = 0; n3 < this.bD / 2; ++n3) {
            n2.b(this.X, this.Y + dx.aa + n3 * dx.aa * 2, dx.U, (int)dx.aa, true);
        }
        if (this.bG > -1 && dx.ac == 1) {
            n2.a(dx.ax[2]);
            n2.b(this.X + (this.bG - this.cY * 42) % this.bC * dx.aa + 1, this.Y + (this.bG - this.cY * 42) / this.bC * dx.aa + 1, dx.aa - 2, dx.aa - 2, true);
            n2.a(dx.ax[3]);
            n2.b(this.X + (this.bG - this.cY * 42) % this.bC * dx.aa, this.Y + (this.bG - this.cY * 42) / this.bC * dx.aa, (int)dx.aa, (int)dx.aa, true);
        }
        n.a(n2);
        n2.d();
        n2.c();
        if (!er.t.a && er.x == null && er.y == null && dx.ac == 1 && dx.aC > dx.ao) {
            this.a(n2, false);
            if (this.cU != null) {
                for (n3 = 0; n3 < this.cU.a(); ++n3) {
                    object = (eo)this.cU.a(n3);
                    ((eo)object).a(n2, ((eo)object).r, ((eo)object).s);
                }
            }
        }
        if (cy.s.a >= 0) {
            ax ax2 = null;
            if (this.bG > -1 && dx.ac == 1) {
                ax2 = (ax)t2.a(this.bG);
            }
            if (!er.t.a && er.x == null && er.y == null) {
                cy.s.a(n2, ax2, this.a);
            }
        }
        if (this.cV == bk) {
            ax ax3 = null;
            if (this.bG > -1 && this.bG < t2.a() && dx.ac == 1) {
                ax3 = (ax)t2.a(this.bG);
            }
            this.bS.a = ax3 != null && ax3.u == 11 ? (ax3.af > 0 ? fr.bC : fr.at) : fr.at;
            if (!er.K) {
                er.a(n2);
                if (ax3 != null && ax3.u == 11) {
                    cy.g.a(n2, er.ag, er.af / 10 + 15, ax3.ae, ax3.t);
                } else {
                    cy.g.a(n2, er.ag, er.af / 10 + 15, -1, -1);
                }
            }
        }
        if (!er.K && this.cV == aR) {
            ax ax4 = null;
            if (this.bG > -1 && dx.ac == 1) {
                ax4 = (ax)t2.a(this.bG);
            }
            int n6 = cy.g.cs;
            if (ax4 != null) {
                n6 = ax4.t;
            }
            this.a(n2, n6);
        }
        if (!cy.g.aw() && this.a == 15 && this.bG >= 0 && this.bG < ax.ao.a() && (ct2 = (ct)ax.ao.a(this.bG)) != null) {
            m.y.a(n2, fr.bt + ": " + bh.a((long)ct2.a) + " " + fr.cl, this.X, this.Y + dx.aa * 6, 0, false);
        }
    }

    public void h() {
        if (this.a != aQ && this.a != 16 && this.a != 9 && this.a != 13 && this.cY != 0) {
            this.cY = 0;
        }
        if (cy.s.a > 0) {
            cy.s.g();
        }
        if (dx.ac == 1) {
            if (this.ap != null) {
                this.ap.d();
            }
            if (er.I) {
                this.cT.d();
            } else {
                df.aX.a();
            }
            t t2 = this.a == 15 ? ax.an : (this.a == 0 || this.a == 16 ? ax.ai : (this.a == 9 ? ax.aj : (this.a == 12 ? ax.al : this.bK)));
            if (t2.a() == 0) {
                dx.ac = 0;
                return;
            }
            if (this.bG >= t2.a()) {
                if (er.I) {
                    this.bG = -1;
                    this.cU = null;
                } else {
                    this.bG = t2.a() - 1;
                }
            }
            if (this.a != aU) {
                this.a(t2, this.bG);
            }
        } else {
            dx.aC = 0;
        }
        if (this.cY == 0 && this.bG > 42 && !this.cX) {
            this.bG = -1;
        }
    }

    public void a(t t2, int n2) {
        if (dx.aC < dx.ao + 2 && ++dx.aC == dx.ao) {
            this.g();
        }
        if (this.aD == null && n2 >= 0 && n2 < t2.a()) {
            ax ax2 = (ax)t2.a(n2);
            if (ax2.u != 5) {
                if (ax2.k == null) {
                    if (ax2.o % 100 == 3) {
                        if (this.a == 0 || this.a == 16) {
                            gr.a().a((byte)0, (byte)ax2.V);
                        }
                        ++ax2.o;
                    } else {
                        ++ax2.o;
                    }
                } else {
                    this.aO = ax2.M;
                    this.aD = ax2.k;
                    this.aG = ax2.m;
                    this.b(ax2);
                }
            }
        }
    }

    public void a_() {
        t t2 = this.a == 15 ? ax.an : (this.a == 0 || this.a == 16 ? ax.ai : (this.a == 9 ? ax.aj : (this.a == 12 ? ax.al : this.bK)));
        if (dx.ac == 1) {
            int n2 = this.bG;
            boolean bl2 = false;
            if (this.ap != null) {
                if (er.ax[2]) {
                    this.ap.h = this.ap.h > 0 ? (this.ap.h -= er.aj) : 0;
                    er.g(2);
                } else if (er.ax[8]) {
                    this.ap.h = this.ap.h < this.ap.l ? (this.ap.h += er.aj) : this.ap.l;
                    er.g(8);
                }
            } else if (er.ax[2]) {
                this.bG -= this.bC;
                er.g(2);
                bl2 = true;
            } else if (er.ax[8]) {
                this.bG += this.bC;
                er.g(8);
                bl2 = true;
            }
            if (er.ax[4]) {
                if (this.bG % this.bC == 0 && this.cY == 0) {
                    dx.ac = 0;
                } else {
                    --this.bG;
                }
                if (this.cY == 1 && this.bG == 41) {
                    this.cY = (byte)(this.cY - 1);
                }
                if (this.cY == 2 && this.bG == 82) {
                    this.cY = (byte)(this.cY - 1);
                }
                er.g(4);
                bl2 = true;
            } else if (er.ax[6]) {
                ++this.bG;
                er.g(6);
                if (bQ > 1 && this.bG > 0 && this.bG % 42 == 0) {
                    this.cY = (byte)(this.cY + 1);
                    if (this.cY > bQ - 1) {
                        this.cY = 0;
                        this.bG = 0;
                    }
                }
                bl2 = true;
            }
            if (bl2) {
                this.ap = null;
                this.bG = this.a(this.bG, t2.a() - 1, false);
                if (!(er.I || this.a != 0 && this.a != 16 && this.a != 9 && this.a != 15)) {
                    this.gU = this.bY;
                }
                dm.g = 10;
            }
            if (n2 != this.bG) {
                df.aX.c(0, (this.bG / this.bC - 1) * dx.aa);
                dx.aC = 0;
            }
        }
        super.a_();
    }

    public void g() {
        try {
            bh bh2;
            this.aD = null;
            this.aE = null;
            this.aF = null;
            t t2 = this.a == 15 ? ax.an : (this.a == 0 || this.a == 16 ? ax.ai : (this.a == 9 ? ax.aj : (this.a == 12 ? ax.al : this.bK)));
            if (this.bG >= t2.a() || this.bG < 0) {
                if (this.bG > t2.a() - 1) {
                    this.bG = t2.a() - 1;
                }
                dx.aC = 0;
                return;
            }
            ax ax2 = (ax)t2.a(this.bG);
            if (ax2 != null && ax2.f()) {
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
            if (ax2.u == 7 && (bh2 = ax.c(ax2.V)) != null) {
                this.aL = bh2.U;
                if (this.a == 15 && ax2.K) {
                    this.aF = ax2.l;
                    this.aI = ax2.n;
                }
            }
            this.aO = ax2.M;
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
                if (n2 * er.aj > dx.W - this.bH) {
                    this.ap = new du(dx.am, dx.an, dx.al, dx.W, 0, 0, n2 * er.aj - (dx.W - this.bH));
                } else if (er.I) {
                    this.ap = new du(dx.am, dx.an, dx.al, dx.W, 0, 0, 0);
                }
                this.c(ax2);
                return;
            }
            this.aK = ax2.s;
            this.b(ax2);
            this.aM = this.bG % this.bC < 2 ? this.X + dx.aa / 2 + this.bG % this.bC * dx.aa : (this.bG % this.bC < 5 ? this.X + dx.aa / 2 + this.bG % this.bC * dx.aa - this.aK / 2 : this.X + dx.aa / 2 + this.bG % this.bC * dx.aa - this.aK);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void b(ax ax2) {
        int n2 = 0;
        if (df.aX.c > 0) {
            n2 = df.aX.c / dx.aa;
        }
        int n3 = 1;
        this.aD = ax2.k;
        this.aO = ax2.M;
        this.aG = ax2.m;
        if (ax2.k != null) {
            n3 += this.aD.length;
        }
        if (ax2.l != null) {
            n3 += ax2.l.length;
        }
        if (this.bG / this.bC < this.bE / 2 + n2) {
            this.aN = this.Y + (this.bG / this.bC + 1) * dx.aa + 2;
            if (this.aN - df.aX.c + (n3 + 1) * er.aj > er.af - (er.ai - 5)) {
                this.aN = er.af - (er.ai - 5) - ((n3 + 1) * er.aj - df.aX.c);
            }
        } else if (s.l) {
            int n4 = this.bG;
            if (this.cY > 0) {
                n4 -= 42;
            }
            this.aN = this.Y + (n4 / this.bC + 1) * dx.aa + 2;
            if (this.aN - df.aX.c + (n3 + 1) * er.aj > er.af - (er.ai - 5)) {
                this.aN = er.af - (er.ai - 5) - ((n3 + 1) * er.aj - df.aX.c);
            }
        } else {
            this.aN = this.Y + (this.bG / this.bC + 1) * dx.aa - 7 - n3 * er.aj - df.aX.c;
            if (this.aN - df.aX.c < 6) {
                this.aN = 6 + df.aX.c;
            }
        }
        if (s.l && this.aN >= er.af / 4) {
            this.aN = er.af / 2;
        }
        if ((n3 + 1) * er.aj > dx.W - this.bH) {
            this.ap = new du(this.aM, this.aN, this.aK, dx.W, 0, 0, (n3 + 1) * er.aj - (dx.W - this.bH));
        }
        this.c(ax2);
    }

    public void c(ax ax2) {
        if (this.a == 0 && ax2.u == 3 && (ax2.T == 4 || ax2.T == cy.g.bK) && ax2.ab < 12) {
            int n2;
            Object object;
            int n3;
            int n4;
            byte by2 = (byte)fm.V[ax2.ab];
            Object object2 = null;
            if (by2 == -1) {
                n4 = 0;
                n3 = 0;
                ax ax3 = (ax)ax.ah.a("3");
                object = (ax)ax.ah.a("9");
                if (ax3 == null) {
                    object2 = object;
                } else if (object == null) {
                    object2 = ax3;
                } else {
                    for (n2 = 0; n2 < ax3.j.length; ++n2) {
                        n4 += ax3.j[n2].b;
                    }
                    for (n2 = 0; n2 < ((ax)object).j.length; ++n2) {
                        n3 += ((ax)object).j[n2].b;
                    }
                    object2 = n4 >= n3 ? object : ax3;
                }
            } else {
                object2 = (ax)ax.ah.a("" + by2);
            }
            if (object2 != null && ((ax)object2).ab == ax2.ab && this.aD != null && ((ax)object2).M.a() <= 0) {
                this.aE = new String[this.aD.length];
                this.aH = new int[this.aD.length];
                block2: for (n4 = 0; n4 < this.aE.length; ++n4) {
                    this.aE[n4] = "";
                    this.aH[n4] = 0;
                    for (n3 = 0; n3 < ((ax)object2).j.length; ++n3) {
                        if (ax2.j[n4].a != ((ax)object2).j[n3].a) continue;
                        int n5 = ax2.j[n4].b - ((ax)object2).j[n3].b;
                        if (n5 >= 0) {
                            this.aH[n4] = 5;
                            this.aE[n4] = "+";
                        } else {
                            this.aE[n4] = "-";
                            this.aH[n4] = 6;
                        }
                        int n6 = n4;
                        this.aE[n6] = this.aE[n6] + ax.a((int)ax.f[ax2.j[n4].a], fa.f(n5));
                        object = ax.d[ax2.j[n4].a] + ": " + ax.a((int)ax.f[ax2.j[n4].a], ax2.j[n4].b);
                        n2 = m.w.a((String)object + " " + this.aE[n4]);
                        if (this.aK >= n2 + 10) continue block2;
                        this.aK = n2 + 10;
                        continue block2;
                    }
                }
            }
        }
    }

    public void b_() {
        int n2;
        boolean bl2 = false;
        if (this.ap != null && er.c(this.ap.e, this.ap.f, this.ap.a, this.ap.c)) {
            this.ap.b();
            bl2 = true;
        }
        if (er.I && !bl2) {
            this.cT.b();
            df.aX.c = this.cT.i;
        }
        if (er.b(this.X, this.Y, this.bC * dx.aa, dx.V - dx.ab / 2) && !bl2) {
            n2 = (er.ap - this.X) / dx.aa + (er.aq - this.Y + df.aX.c) / dx.aa * this.bC;
            int n3 = 0;
            n3 = this.a == 15 ? ax.an.a() : (this.a == 0 || this.a == 16 ? ax.ai.a() : (this.a == 9 ? ax.aj.a() : (this.a == 12 ? ax.al.a() : (this.a == 13 ? ax.ak.a() : this.bK.a()))));
            if (n2 >= 0 && n2 < n3) {
                er.aa = false;
                int n4 = this.bG;
                if (this.cY == 1) {
                    n4 -= 42;
                }
                if (n2 == n4) {
                    if (dx.al == 0) {
                        if (this.a == 0 || this.a == 16 || this.a == 9 || this.a == 15 || this.a == 12 || this.a == 8 && this.cV == aU || this.a == 13) {
                            this.bY.a();
                        } else if (this.cV == aY) {
                            this.cm.a();
                        } else {
                            this.bS.a();
                        }
                    }
                } else {
                    dx.aC = 0;
                    this.bG = n2 + 42 * this.cY;
                    if (this.cY == 0 && this.bG == 42) {
                        this.bG = -1;
                    }
                    if (this.cY == 1 && this.bG == 84) {
                        this.bG = -1;
                    }
                    if (this.cY == 3 && this.bG == 126) {
                        this.bG = -1;
                    }
                    if (this.cX) {
                        this.bG = n2;
                    }
                    this.i();
                    this.ap = null;
                }
                if (dx.ac != 1) {
                    dx.ac = 1;
                }
            } else {
                this.bG = -1;
                dx.aC = 0;
                this.ap = null;
            }
        }
        if (this.cU != null && dx.ac == 1 && dx.aC > dx.ao) {
            for (n2 = 0; n2 < this.cU.a(); ++n2) {
                eo eo2 = (eo)this.cU.a(n2);
                eo2.c();
            }
        }
        super.b_();
    }

    public void i() {
        if (dx.al > 0 && er.I) {
            this.bH = 0;
            t t2 = this.a == 15 ? ax.an : (this.a == 0 || this.a == 16 ? ax.ai : (this.a == 9 ? ax.aj : this.bK));
            if (this.bG >= 0 && this.bG < t2.a()) {
                ax ax2 = (ax)t2.a(this.bG);
                this.cU = this.a(ax2);
                this.a(this.cU);
                this.bH = (this.cU.a() + 1) / 2 * eo.x;
            }
        }
    }

    public void b(t t2) {
        this.bK.b();
        this.bK = t2;
    }

    static {
        bw = 1;
        bz = 0;
        bA = false;
        bL = -1;
        bO = 0;
        bR = new o();
    }
}

