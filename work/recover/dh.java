/*
 * Decompiled with CFR 0.152.
 */
public class dh {
    public short a = (short)-1;
    public short b = (short)-1;
    int c = 0;
    int d = 0;
    int e = 0;
    int f = 0;
    int g = 2;
    int h = 2;
    int i;
    int j;
    public int k;
    public int l;
    public int m;
    public int n = 22;
    boolean o;
    public static int p = 55;
    public static int q = er.af - 55;
    public static int r;
    public static int s;
    public static int t;
    public static int u;
    public static int v;
    public static int w;
    public static int x;
    public static int y;
    public static p[] z;
    public static p[] A;
    public static p[] B;
    public static p C;
    public static p D;
    public static p E;
    public static p F;
    public static p G;
    public static fe H;
    public static fe I;
    public static fe J;
    public static fe K;
    public static fe L;
    public static fe M;
    public static fe N;
    public static fe O;
    public static fe P;
    public static fe Q;
    public static fe R;
    public static fe[] S;
    int[] T = new int[]{2, 0, 3, 1};
    int[] U = new int[]{4, 6, 2, 8};
    public static int[] V;
    public static int[] W;
    public static String[] X;
    int[] Y = new int[]{100, 101, 102, 103};
    public static int[][] Z;
    public static int[][] aa;
    public static int[][] ab;
    public static int[][] ac;
    public static int ad;
    public static int ae;
    public static int af;
    public static int ag;
    public static int ah;
    public static int ai;
    public static int aj;
    public static String ak;
    public static int al;
    public static int am;
    public static int an;
    public static int ao;
    static int ap;
    static int aq;
    static int ar;
    static int as;
    public String at = null;
    public String au;
    public String av;
    int aw = 0;
    public static boolean ax;
    public static boolean ay;
    public static boolean az;
    public static byte aA;
    public static int aB;
    public static boolean aC;
    public static long aD;
    public static int aE;
    static int aF;
    static int aG;
    static int aH;
    public static int aI;
    public static int[] aJ;
    public static int[] aK;
    public static long aL;
    public static int aM;
    public static int aN;
    int aO = 0;
    int aP;
    int aQ;
    public static int aR;
    be aS = null;
    private long bp = -1L;
    private int bq = 0;
    public short[] aT;
    int aU;
    int aV;
    int aW;
    boolean aX = true;
    public static t aY;
    public static int aZ;
    public static int ba;
    public static boolean bb;
    byte[] bc = new byte[]{0, 0, 0, 0};
    short[] bd = new short[]{0, 0, 0, 0};
    short be = 0;
    byte[] bf = new byte[]{1, 4, 5, 2, 0};
    public static fe bg;
    byte[] bh = new byte[]{3, 2, 0, 1, 4};
    public boolean bi = false;
    public x bj;
    int bk = 0;
    int bl = 0;
    public static byte bm;
    public static int bn;
    public static String bo;

    public static void a() {
        dh.s();
        if (er.I) {
            dh.d();
            aE = er.ag;
        }
        aR = 130;
    }

    public static void b() {
        q = er.af - 55;
        al = er.ae - 35;
        am = er.af - 50;
        ar = er.ag - 60;
        as = er.af - er.ai - 14;
        dh.s();
        if (er.I) {
            dh.t();
            aE = er.ag;
        }
    }

    private static void s() {
        v = er.ae * 2 / 3 - 63;
        w = er.ag - er.ag / 3;
        u = er.af / 4 - (er.I ? 75 : 30);
        if (u < 1) {
            u = 1;
        }
        aE = er.ae - 52;
        aF = 0;
        aG = 2;
        aH = 60;
        r = 70;
        s = 45;
    }

    public static void c() {
        aa = s.a(4, 2);
        for (int i2 = 0; i2 < aa.length; ++i2) {
            dh.aa[i2][0] = p + (i2 < 2 ? -x + x * 2 * (i2 % 2) : 0);
            dh.aa[i2][1] = q + (i2 > 1 ? -x + x * 2 * (i2 % 2) : 0);
        }
    }

    public static void d() {
        int n2;
        dh.t();
        B = new p[5];
        for (n2 = 0; n2 < B.length; ++n2) {
            dh.B[n2] = p.c("/point/other_" + n2 + ".img");
            dh.ac[n2][0] = p.a(dh.B[n2].a);
            dh.ac[n2][1] = p.b(dh.B[n2].a) / 2;
        }
        z = new p[3];
        for (n2 = 0; n2 < z.length; ++n2) {
            if (n2 == 1) continue;
            dh.z[n2] = p.c("/point/move_" + n2 + ".img");
        }
        dh.u();
    }

    private static void t() {
        int n2;
        an = 32;
        int n3 = ap;
        for (n2 = 0; n2 < Z.length; ++n2) {
            dh.Z[n2][0] = al + fa.b(fa.e(n3)) * aq / 1000;
            dh.Z[n2][1] = am + fa.a(fa.e(n3)) * aq / 1000;
            n3 -= 45;
        }
        ar = er.ae - an * 6;
        as = er.af - 24;
        dh.ab[0][0] = 8;
        dh.ab[0][1] = 43;
        dh.ab[1][0] = aA == 0 ? 8 : 38;
        dh.ab[1][1] = 73;
        dh.ab[2][0] = er.ae - 27;
        dh.ab[2][1] = er.af - 145;
        dh.ab[3][0] = er.ae - 27;
        dh.ab[3][1] = er.af - 175;
        if (s.j) {
            dh.ab[3][0] = er.ae - 60;
            dh.ab[3][1] = er.af - 146;
        }
        dh.ab[4][0] = er.ag - 20;
        dh.ab[4][1] = er.af - 16;
        dh.n();
        r = 45;
        s = 45;
        for (n2 = 0; n2 < aa.length; ++n2) {
            dh.aa[n2][0] = p + (n2 < 2 ? -x + x * 2 * (n2 % 2) : 0);
            dh.aa[n2][1] = q + (n2 > 1 ? -x + x * 2 * (n2 % 2) : 0);
        }
    }

    private static void u() {
        int n2;
        A = new p[2];
        for (n2 = 0; n2 < A.length; ++n2) {
            dh.A[n2] = p.c("/point/fire_" + n2 + ".img");
        }
        H = new fe(p.c("/point/close.img"), 14, 14);
        N = new fe(p.c("/point/closemenu.img"), 21, 21);
        J = new fe(p.c("/point/buttonback.png"), 57, 30);
        K = new fe(p.c("/point/buttonmenu.img"), 32, 32);
        L = new fe(p.c("/point/button.img"), 80, 30);
        P = new fe(p.c("/point/button2.img"), 60, 19);
        Q = new fe(p.c("/point/contact.img"), 26, 26);
        S = new fe[11];
        for (n2 = 0; n2 < S.length; ++n2) {
            dh.S[n2] = new fe(p.c("/point/quick_" + n2 + ".png"), 30, 30);
        }
        G = p.c("/point/backquick.img");
        F = p.c("/interface/move.img");
    }

    public static void a(n n2, boolean bl2) {
        int n3;
        aI = bl2 ? 0 : 10;
        n2.a(ez.gX[0], 0, 0, aJ[0], aK[0], 0, er.ae - aJ[0] + aI, -aI, 0, false);
        n2.a(ez.gX[0], 0, 0, aJ[0], aK[0], 1, er.ae - aJ[0] + aI, er.af - aK[0] + aI, 0, false);
        n2.a(ez.gX[0], 0, 0, aJ[0], aK[0], 2, -aI, -aI, 0, false);
        n2.a(ez.gX[0], 0, 0, aJ[0], aK[0], 4, -aI, er.af - aK[0] + aI, 0, false);
        int n4 = (er.ae + aI - 2 * aJ[0]) / aJ[1] + 1;
        for (n3 = 0; n3 < n4; ++n3) {
            n2.a(ez.gX[1], 0, 0, aJ[1], aK[1], 0, aJ[0] + aJ[1] * n3 - aI, -aI, 0, false);
            n2.a(ez.gX[1], 0, 0, aJ[1], aK[1], 1, aJ[0] + aJ[1] * n3 - aI, er.af - aK[1] + aI, 0, false);
        }
        n3 = (er.ae + aI - 2 * aK[0]) / aK[2] + 1;
        for (int i2 = 0; i2 < n3; ++i2) {
            n2.a(ez.gX[2], 0, 0, aJ[2], aK[2], 0, -aI, aK[0] + aK[2] * i2 - aI, 0, false);
            n2.a(ez.gX[2], 0, 0, aJ[2], aK[2], 2, er.ae - aJ[2] + aI, aK[0] + aK[2] * i2 - aI, 0, false);
        }
    }

    public void a(n n2) {
        if (af == 0) {
            int n3 = as + aB;
            if (cy.i != null && cy.i.cT == 2) {
                for (int i2 = 0; i2 < 5; ++i2) {
                    n2.a(ez.hk, ar + i2 * an, n3 - 5, 0, false);
                    if (!er.I && j.E) {
                        ez.a(n2, X[i2] + "", ar + i2 * an + 11, n3, 2);
                        continue;
                    }
                    ez.a(n2, W[i2] + "", ar + i2 * an + 11, n3, 2);
                }
                return;
            }
            n3 = 5 - aB;
            for (int i3 = 0; i3 < cm.z[0].length; ++i3) {
                n2.a(ez.hk, ar + i3 * an, as - n3, 0, false);
                fx fx2 = cm.z[cm.d][i3];
                aq aq2 = null;
                if (fx2.c == fx.f) {
                    gc gc2 = ga.e(fx2.a);
                    if (gc2 != null) {
                        gc2.a(n2, ar + i3 * an + 11, as - n3 + 11, 3);
                    }
                    aq2 = cm.u[fx2.a];
                } else if (fx2.c == fx.g && fm.e) {
                    ax ax2 = ax.a(4, fx2.a);
                    if (ax2 != null && ax2.O < 2) {
                        ax2.a(n2, ar + i3 * an + 11, as + 11 - n3, dx.aa, 0, 3);
                        aq2 = cm.v[ax2.O];
                    } else {
                        fx2.a(0, fx.e, (byte)0);
                        bh.a((byte)1, false);
                        bh.a((byte)0, false);
                    }
                }
                if (fx2.c != fx.e && aq2 != null && aq2.d > 0) {
                    if (aq2.c > 0) {
                        int n4 = aq2.c * 20 / aq2.d;
                        if (n4 < 1) {
                            n4 = 1;
                        }
                        n2.a(ez.hh, 0, 0, 20, n4, 0, ar + i3 * an + 1, as + 1 - n3, 0, false);
                        int n5 = aq2.c / 1000;
                        String string = "";
                        string = n5 == 0 ? "0." + aq2.c % 1000 / 100 : "" + n5;
                        m.s.a(n2, string, ar + i3 * an + 11, as + 5 - n3, 2, false);
                    } else if (aq2.c > -150) {
                        n2.a(-1118516);
                        n2.b(ar + i3 * an + 1, as - n3 + 1, 20, 20, 4, 4, false);
                    }
                }
                if (er.I) continue;
                if (j.E) {
                    m.s.a(n2, X[i3] + "", ar + i3 * an + 12, as - n3 - 11, 2, false);
                    continue;
                }
                m.s.a(n2, W[i3] + "", ar + i3 * an + 12, as - n3 - 11, 2, false);
            }
        } else {
            this.o(n2);
        }
    }

    public void b(n n2) {
        for (int i2 = 0; i2 < cy.g.dD.a(); ++i2) {
            bb bb2 = (bb)cy.g.dD.a(i2);
        }
    }

    private void o(n n2) {
        for (int i2 = 0; i2 < 10; ++i2) {
            Object object;
            int n3 = -5;
            int n4 = cm.d;
            if (i2 < 5) {
                n3 = af * 8;
            } else {
                n3 = 64 - af * 8;
                n4 = cm.d == 0 ? 1 : 0;
            }
            n2.a(ez.hk, ar + i2 % 5 * an - 1, n3 + as - 1, 0, false);
            fx fx2 = cm.z[n4][i2 % 5];
            if (fx2.c == fx.f) {
                object = ga.e(fx2.a);
                ((gc)object).a(n2, ar + i2 % 5 * an + 11, n3 + as + 11, 3);
                continue;
            }
            if (fx2.c != fx.g || (object = ax.a(4, fx2.a)) == null) continue;
            ((ax)object).a(n2, ar + i2 % 5 * an + 11, n3 + as + 11, dx.aa, 0, 3);
        }
    }

    public void a(n n2, int n3, int n4) {
        if (!this.o()) {
            return;
        }
        er.a(n2);
        if (this.a != -1) {
            bj bj2 = cy.a(this.a, (byte)0);
            if (bj2 != null) {
                int n5;
                int n6 = er.ae / 2 - 20;
                int n7 = n6 / (aM / 2);
                if (n7 < 0) {
                    n7 = 1;
                }
                if (n7 == 1) {
                    n2.a(ez.ht, 0, 0, aM, 9, 0, n3, n4 + 3, 0, false);
                } else {
                    n2.a(ez.ht, 0, 0, aM - 2, 9, 0, n3, n4 + 3, 0, true);
                    n2.a(ez.ht, 2, 0, aM - 2, 9, 0, n3 + n6 - (aM - 2) + 2, n4 + 3, 0, true);
                    n5 = (n6 - (aM - 2) * 2) / 5;
                    if (n5 <= 0) {
                        n5 = 1;
                    }
                    for (int i2 = 0; i2 < n5 + 1; ++i2) {
                        n2.a(ez.ht, 10, 0, 15, 9, 0, n3 + aM - 4 + i2 * 5, n4 + 3, 0, true);
                    }
                }
                if (bj2.bD > 0) {
                    long l2 = bj2.bE;
                    long l3 = bj2.bD;
                    long l4 = n6;
                    long l5 = l3 * l4;
                    n5 = (int)(l5 / l2);
                    int n8 = n6 + 1;
                    n2.a(n3, n4 + 4, n8 - (n6 - n5), 7);
                    n2.e();
                    n2.b(n3, n4 + 4, n8 - (n6 - n5), 7);
                    int n9 = n6 / (aN / 2);
                    if (n9 < 0) {
                        n9 = 1;
                    }
                    if (n9 == 1) {
                        n2.a(ez.hb, 0, 0, aN, 7, 0, n3 + 1, n4 + 4, 0, true);
                    } else {
                        n2.a(ez.hb, 0, 0, aN - 2, 7, 0, n3 + 1, n4 + 4, 0, true);
                        n2.a(ez.hb, 2, 0, aN - 2, 7, 0, n3 + 1 + n6 - (aN - 2), n4 + 4, 0, true);
                        int n10 = (n6 - (aN - 2) * 2) / 5;
                        if (n10 <= 0) {
                            n10 = 1;
                        }
                        for (int i3 = 0; i3 < n10 + 1; ++i3) {
                            n2.a(ez.hb, 10, 0, 15, 7, 0, n3 + aN - 2 + i3 * 5, n4 + 4, 0, true);
                        }
                    }
                }
                if (bj2.bF > 0) {
                    // empty if block
                }
                n2.d();
                n2.c();
                er.a(n2);
                ez.a(n2, bj2.cX.toUpperCase() + " Lv: " + bj2.bM, n3 + 2, n4 + 24 - 10, 0, (byte)0);
                if (!bj2.dS) {
                    m.x.a(n2, bj2.bD + "/" + bj2.bE, n6 / 2, n4 + 2, 2, true);
                } else {
                    m m2 = m.x;
                    if (bj.dU > 5) {
                        m2 = m.A;
                    }
                    m2.a(n2, bj2.bD + "/" + bj2.bE, n6 / 2, n4 + 2, 2, true);
                }
                if (aL - s.a() / 1000L > 0L) {
                    long l6 = aL - s.a() / 1000L;
                    n2.a(ez.hd, 0, 0, 140, 20, 0, er.ae / 2, n4 + 35, 3, false);
                    m.x.a(n2, fr.I + l6, er.ae / 2, n4 + 30, 2, false);
                }
            }
        } else {
            int n11;
            int n12;
            int n13;
            int n14;
            long l7;
            long l8;
            long l9;
            int n15;
            int n16 = er.ae / 2 - 20;
            int n17 = n16 / (aM / 2);
            if (n17 < 0) {
                n17 = 1;
            }
            if (n17 == 1) {
                n2.a(ez.ht, 0, 0, aM, 9, 0, n3, n4 + 3, 0, false);
                n2.a(ez.ht, 0, 9, aM, 9, 0, n3, n4 + 15, 0, false);
            } else {
                n2.a(ez.ht, 0, 0, aM - 2, 9, 0, n3, n4 + 3, 0, true);
                n2.a(ez.ht, 0, 9, aM - 2, 9, 0, n3, n4 + 15, 0, true);
                n2.a(ez.ht, 2, 0, aM - 2, 9, 0, n3 + n16 - (aM - 2) + 2, n4 + 3, 0, true);
                n2.a(ez.ht, 2, 9, aM - 2, 9, 0, n3 + n16 - (aM - 2) + 2, n4 + 15, 0, true);
                n15 = (n16 - (aM - 2) * 2) / 5;
                if (n15 <= 0) {
                    n15 = 1;
                }
                for (int i4 = 0; i4 < n15 + 1; ++i4) {
                    n2.a(ez.ht, 10, 0, 15, 9, 0, n3 + aM - 4 + i4 * 5, n4 + 3, 0, true);
                    n2.a(ez.ht, 10, 9, 15, 9, 0, n3 + aM - 4 + i4 * 5, n4 + 15, 0, true);
                }
            }
            if (cy.g.bD > 0) {
                long l10 = cy.g.bE;
                l9 = cy.g.bD;
                l8 = n16;
                l7 = l9 * l8;
                n15 = (int)(l7 / l10);
                n14 = n16 + 1;
                n2.a(n3, n4 + 4, n14 - (n16 - n15), 7);
                n2.e();
                n2.b(n3, n4 + 4, n14 - (n16 - n15), 7);
                n13 = n16 / (aN / 2);
                if (n13 < 0) {
                    n13 = 1;
                }
                if (n13 == 1) {
                    n2.a(ez.hb, 0, 0, aN, 7, 0, n3 + 1, n4 + 4, 0, true);
                } else {
                    n2.a(ez.hb, 0, 0, aN - 2, 7, 0, n3 + 1, n4 + 4, 0, true);
                    n2.a(ez.hb, 2, 0, aN - 2, 7, 0, n3 + 1 + n16 - (aN - 2), n4 + 4, 0, true);
                    n12 = (n16 - (aN - 2) * 2) / 5;
                    if (n12 <= 0) {
                        n12 = 1;
                    }
                    for (n11 = 0; n11 < n12 + 1; ++n11) {
                        n2.a(ez.hb, 10, 0, 15, 7, 0, n3 + aN - 2 + n11 * 5, n4 + 4, 0, true);
                    }
                }
                n2.d();
            }
            if (cy.g.bF > 0) {
                long l11 = cy.g.bG;
                l9 = cy.g.bF;
                l8 = n16;
                l7 = l9 * l8;
                n14 = n16 + 2;
                n15 = (int)(l7 / l11);
                n2.a(n3, n4 + 16, n14 - (n16 - n15), 7);
                n2.e();
                n2.b(n3, n4 + 16, n14 - (n16 - n15), 7);
                n13 = n16 / (aN / 2);
                if (n13 < 0) {
                    n13 = 1;
                }
                if (n13 == 1) {
                    n2.a(ez.hb, 0, 7, aN, 7, 0, n3 + 1, n4 + 16, 0, true);
                } else {
                    n2.a(ez.hb, 0, 7, aN - 2, 7, 0, n3 + 1, n4 + 16, 0, true);
                    n2.a(ez.hb, 2, 7, aN - 2, 7, 0, n3 + 1 + n16 - (aN - 2), n4 + 16, 0, true);
                    n12 = (n16 - (aN - 2) * 2) / 5;
                    if (n12 <= 0) {
                        n12 = 1;
                    }
                    for (n11 = 0; n11 < n12 + 1; ++n11) {
                        n2.a(ez.hb, 10, 7, 15, 7, 0, n3 + aN - 2 + n11 * 5, n4 + 16, 0, true);
                    }
                }
                n2.d();
            }
            n2.c();
            er.a(n2);
            ez.a(n2, cy.g.cX.toUpperCase() + " Lv: " + cy.g.bM, n3 + 2, n4 + 24, 0, (byte)0);
            if (!cy.g.dS) {
                m.x.a(n2, cy.g.bD + "/" + cy.g.bE, n16 / 2, n4 + 2, 2, true);
            } else {
                m m3 = m.x;
                if (bj.dU > 5) {
                    m3 = m.A;
                }
                m3.a(n2, cy.g.bD + "/" + cy.g.bE, n16 / 2, n4 + 2, 2, true);
            }
            if (!cy.g.dR) {
                m.x.a(n2, cy.g.bF + "/" + cy.g.bG, n16 / 2, n4 + 14, 2, false);
            } else {
                m m4 = m.x;
                if (bj.dU > 5) {
                    m4 = m.B;
                }
                m4.a(n2, cy.g.bF + "/" + cy.g.bG, n16 / 2, n4 + 14, 2, true);
            }
            if (aL - s.a() / 1000L > 0L) {
                long l12 = aL - s.a() / 1000L;
                n2.a(ez.hd, 0, 0, 140, 20, 0, er.ae / 2, n4 + 35, 3, false);
                m.x.a(n2, fr.I + l12, er.ae / 2, n4 + 30, 2, false);
            }
        }
    }

    public void b(n n2, int n3, int n4) {
        if (!this.o()) {
            return;
        }
        if (this.b != -1) {
            bj bj2 = cy.a(this.b, (byte)0);
            if (bj2 != null) {
                int n5;
                er.a(n2);
                int n6 = er.ae / 2 - 20;
                int n7 = n6 / (aM / 2);
                if (n7 < 0) {
                    n7 = 1;
                }
                if (n7 == 1) {
                    n2.a(ez.ht, 0, 0, aM, 9, 0, n3, n4 + 3, 0, true);
                } else {
                    n2.a(ez.ht, 0, 0, aM - 2, 9, 0, n3, n4 + 3, 0, true);
                    n2.a(ez.ht, 2, 0, aM - 2, 9, 0, er.ae - aM, n4 + 3, 0, true);
                    n5 = (n6 - (aM - 2) * 2) / 5;
                    if (n5 <= 0) {
                        n5 = 1;
                    }
                    for (int i2 = 0; i2 < n5 + 1; ++i2) {
                        n2.a(ez.ht, 10, 0, 15, 9, 0, n3 + aM - 4 + i2 * 5, n4 + 3, 0, true);
                    }
                }
                if (bj2.bD > 0) {
                    long l2 = bj2.bE;
                    long l3 = bj2.bD;
                    long l4 = n6;
                    long l5 = l3 * l4;
                    n5 = (int)(l5 / l2);
                    n2.a(n3 + (n6 - n5), n4 + 4, er.ae / 2 - (n6 - n5), 7);
                    n2.e();
                    n2.b(n3 + (n6 - n5), n4 + 4, er.ae / 2 - (n6 - n5), 7);
                    int n8 = n6 / (aN / 2);
                    if (n8 < 0) {
                        n8 = 1;
                    }
                    if (n8 == 1) {
                        n2.a(ez.hb, 0, 0, aN, 7, 0, n3 + 1, n4 + 4, 0, true);
                    } else {
                        n2.a(ez.hb, 0, 0, aN - 2, 7, 0, n3 + 1, n4 + 4, 0, true);
                        n2.a(ez.hb, 2, 0, aN - 2, 7, 0, er.ae - aM, n4 + 4, 0, true);
                        int n9 = (n6 - (aN - 2) * 2) / 5;
                        if (n9 <= 0) {
                            n9 = 1;
                        }
                        for (int i3 = 0; i3 < n9 + 1; ++i3) {
                            n2.a(ez.hb, 10, 0, 15, 7, 0, n3 + aN - 2 + i3 * 5, n4 + 4, 0, true);
                        }
                    }
                }
                if (bj2.bF <= 0 || bj2.bG > 0) {
                    // empty if block
                }
                n2.d();
                n2.c();
                er.a(n2);
                ez.a(n2, bj2.cX.toUpperCase() + " Lv: " + bj2.bM, n3 + n6 - 2, n4 + 24 - 10, 1, (byte)0);
                if (!bj2.dS) {
                    m.x.a(n2, bj2.bD + "/" + bj2.bE, n3 + n6 / 2, n4 + 2, 2, true);
                } else {
                    m m2 = m.x;
                    if (bj.dU > 5) {
                        m2 = m.A;
                    }
                    m2.a(n2, bj2.bD + "/" + bj2.bE, n3 + n6 / 2, n4 + 2, 2, true);
                }
            }
        } else {
            int n10;
            int n11;
            int n12;
            long l6;
            long l7;
            long l8;
            int n13;
            if (cy.i == null || cy.i != null && cy.i.cQ != 0) {
                return;
            }
            er.a(n2);
            int n14 = er.ae / 2 - 20;
            int n15 = n14 / (aM / 2);
            if (n15 < 0) {
                n15 = 1;
            }
            if (n15 == 1) {
                n2.a(ez.ht, 0, 0, aM, 9, 0, n3, n4 + 3, 0, true);
                n2.a(ez.ht, 0, 9, aM, 9, 0, n3, n4 + 15, 0, false);
            } else {
                n2.a(ez.ht, 0, 0, aM - 2, 9, 0, n3, n4 + 3, 0, true);
                n2.a(ez.ht, 0, 9, aM - 2, 9, 0, n3, n4 + 15, 0, true);
                n2.a(ez.ht, 2, 0, aM - 2, 9, 0, er.ae - aM, n4 + 3, 0, true);
                n2.a(ez.ht, 2, 9, aM - 2, 9, 0, er.ae - aM, n4 + 15, 0, true);
                n13 = (n14 - (aM - 2) * 2) / 5;
                if (n13 <= 0) {
                    n13 = 1;
                }
                for (int i4 = 0; i4 < n13 + 1; ++i4) {
                    n2.a(ez.ht, 10, 0, 15, 9, 0, n3 + aM - 4 + i4 * 5, n4 + 3, 0, true);
                    n2.a(ez.ht, 10, 9, 15, 9, 0, n3 + aM - 4 + i4 * 5, n4 + 15, 0, true);
                }
            }
            if (cy.i.bD > 0) {
                long l9 = cy.i.bE;
                l8 = cy.i.bD;
                l7 = n14;
                l6 = l8 * l7;
                n13 = (int)(l6 / l9);
                n2.a(n3 + (n14 - n13), n4 + 4, er.ae / 2 - (n14 - n13), 7);
                n2.e();
                n2.b(n3 + (n14 - n13), n4 + 4, er.ae / 2 - (n14 - n13), 7);
                n12 = n14 / (aN / 2);
                if (n12 < 0) {
                    n12 = 1;
                }
                if (n12 == 1) {
                    n2.a(ez.hb, 0, 0, aN, 7, 0, n3 + 1, n4 + 4, 0, true);
                } else {
                    n2.a(ez.hb, 0, 0, aN - 2, 7, 0, n3 + 1, n4 + 4, 0, true);
                    n2.a(ez.hb, 2, 0, aN - 2, 7, 0, er.ae - aM, n4 + 4, 0, true);
                    n11 = (n14 - (aN - 2) * 2) / 5;
                    if (n11 <= 0) {
                        n11 = 1;
                    }
                    for (n10 = 0; n10 < n11 + 1; ++n10) {
                        n2.a(ez.hb, 10, 0, 15, 7, 0, n3 + aN - 2 + n10 * 5, n4 + 4, 0, true);
                    }
                }
                n2.d();
            }
            if (cy.i.bF > 0 && cy.i.bG > 0) {
                long l10 = cy.i.bG;
                l8 = cy.i.bF;
                l7 = n14;
                l6 = l8 * l7;
                n13 = (int)(l6 / l10);
                n2.a(n3 + (n14 - n13), n4 + 16, er.ae / 2 - (n14 - n13), 7);
                n2.e();
                n2.b(n3 + (n14 - n13), n4 + 16, er.ae / 2 - (n14 - n13), 7);
                n12 = n14 / (aN / 2);
                if (n12 < 0) {
                    n12 = 1;
                }
                if (n12 == 1) {
                    n2.a(ez.hb, 0, 7, aN, 7, 0, n3 + 1, n4 + 16, 0, true);
                } else {
                    n2.a(ez.hb, 0, 7, aN - 2, 7, 0, n3 + 1, n4 + 16, 0, true);
                    n2.a(ez.hb, 2, 7, aN - 2, 7, 0, er.ae - aM, n4 + 16, 0, true);
                    n11 = (n14 - (aN - 2) * 2) / 5;
                    if (n11 <= 0) {
                        n11 = 1;
                    }
                    for (n10 = 0; n10 < n11 + 1; ++n10) {
                        n2.a(ez.hb, 10, 7, 15, 7, 0, n3 + aN - 2 + n10 * 5, n4 + 16, 0, true);
                    }
                }
                n2.d();
            }
            n2.c();
            er.a(n2);
            ez.a(n2, cy.i.cX.toUpperCase() + " Lv: " + cy.i.bM, n3 + n14 - 2, n4 + 24, 1, (byte)0);
            if (!cy.i.dS) {
                m.x.a(n2, cy.i.bD + "/" + cy.i.bE, n3 + n14 / 2, n4 + 2, 2, true);
            } else {
                m m3 = m.x;
                if (bj.dU > 5) {
                    m3 = m.A;
                }
                m3.a(n2, cy.i.bD + "/" + cy.i.bE, n3 + n14 / 2, n4 + 2, 2, true);
            }
            if (!cy.i.dR) {
                m.x.a(n2, cy.i.bF + "/" + cy.i.bG, n3 + n14 / 2, n4 + 14, 2, false);
            } else {
                m m4 = m.x;
                if (bj.dU > 5) {
                    m4 = m.B;
                }
                m4.a(n2, cy.i.bF + "/" + cy.i.bG, n3 + n14 / 2, n4 + 14, 2, true);
            }
        }
    }

    public void a(n n2, int n3, int n4, boolean bl2, m m2) {
        m m3;
        int n5;
        if (this.o()) {
            return;
        }
        if (bl2) {
            n2.a(ez.gZ, 0, 0, 16, 42, 0, n3 + 1, n4 + 2, 0, false);
            n2.a(ez.gZ, 0, 84, 16, 42, 0, n3 + 96, n4 + 2, 24, false);
            for (n5 = 0; n5 < 4; ++n5) {
                n2.a(ez.gZ, 0, 42, 16, 42, 0, n3 + 17 + 16 * n5, n4 + 2, 0, false);
            }
            n3 += 8;
            n4 += 4;
        }
        n2.a(ez.ha, n3 + 2, n4 + 3, 0, false);
        n2.a(ez.ht, 0, 0, 62, 9, 0, n3 + 19, n4 + 3, 0, false);
        n2.a(ez.ht, 0, 9, 62, 9, 0, n3 + 19, n4 + 15, 0, false);
        n5 = 0;
        int n6 = 0;
        if (cy.g.bD > 0) {
            n5 = cy.g.bD * 60 / cy.g.bE;
            if (n5 <= 0) {
                n5 = 1;
            } else if (n5 > 60) {
                n5 = 60;
            }
            n2.a(ez.hb, 0, 0, n5, 7, 0, n3 + 20, n4 + 4, 0, false);
        }
        if (cy.g.bF > 0) {
            n6 = cy.g.bF * 60 / cy.g.bG;
            if (n6 <= 0) {
                n6 = 1;
            } else if (n6 > 60) {
                n6 = 60;
            }
            n2.a(ez.hb, 0, 7, n6, 7, 0, n3 + 20, n4 + 16, 0, false);
        }
        m2.a(n2, "Lv." + cy.g.bM + " + " + cy.g.bN / 10 + "," + cy.g.bN % 10 + "%", n3 + 3, n4 + 24, 0, false);
        int n7 = 0;
        if (cy.g.bN > 0) {
            n7 = cy.g.bN / 10 * 77 / 100;
            n2.a(-13263058);
            n2.c(n3 + 3, n4 + 35, n7, 2, false);
        }
        if (!cy.g.dS) {
            m.x.a(n2, cy.g.bD + "/" + cy.g.bE, n3 + 50, n4 + 2, 2, false);
        } else {
            m3 = m.x;
            if (bj.dU > 5) {
                m3 = m.A;
            }
            m3.a(n2, cy.g.bD + "/" + cy.g.bE, n3 + 50, n4 + 2, 2, false);
        }
        if (!cy.g.dR) {
            m.x.a(n2, cy.g.bF + "/" + cy.g.bG, n3 + 50, n4 + 14, 2, false);
        } else {
            m3 = m.x;
            if (bj.dU > 5) {
                m3 = m.B;
            }
            m3.a(n2, cy.g.bF + "/" + cy.g.bG, n3 + 50, n4 + 14, 2, false);
        }
    }

    public void c(n n2) {
        int n3;
        er.a(n2);
        int n4 = u;
        int n5 = 0;
        if (er.I) {
            n5 = 25;
        }
        if (this.at != null) {
            n2.a(er.ag - v / 2, n4, v - n5, 20);
            n2.e();
            n2.b(er.ag - v / 2, n4, v - n5, 20);
            for (n3 = 0; n3 < v / 140 + 1; ++n3) {
                if (n3 == v / 140) {
                    n2.a(ez.hd, 0, 0, v % 140, 20, 0, er.ag - v / 2 + n3 * 140, n4, 0, false);
                    continue;
                }
                n2.a(ez.hd, er.ag - v / 2 + n3 * 140, n4, 0, false);
            }
            m.y.a(n2, this.at, er.ag + v / 2 - this.c, n4 + 4, 0, true);
            n4 += this.n;
            n2.d();
            n2.c();
        }
        if (this.av != null) {
            n2.a(er.ag - v / 2, n4, v - n5, 20);
            n2.e();
            n2.b(er.ag - v / 2, n4, v - n5, 20);
            for (n3 = 0; n3 < v / 140 + 1; ++n3) {
                if (n3 == v / 140) {
                    n2.a(ez.hd, 0, 0, v % 140, 20, 0, er.ag - v / 2 + n3 * 140, n4, 0, false);
                    continue;
                }
                n2.a(ez.hd, er.ag - v / 2 + n3 * 140, n4, 0, false);
            }
            m.s.a(n2, this.av, er.ag + v / 2 - this.d, n4 + 4, 0, true);
            n4 += this.n;
            n2.d();
            n2.c();
        }
        if (this.au != null) {
            n2.a(er.ag - 70, n4, 140, 20);
            n2.e();
            n2.b(er.ag - 70, n4, 140, 20);
            n2.a(ez.hd, er.ag - 70, n4 + this.m, 0, false);
            m.x.a(n2, this.au, er.ag, n4 + 4 + this.m, 2, true);
            n2.d();
            n2.c();
        }
        er.a(n2);
    }

    public void d(n n2) {
        int n3 = 102;
        int n4 = 8 - aB;
        if (er.K) {
            n3 = 90;
            n4 = 7 - aB;
        }
        if (cm.w > 0 && !this.o()) {
            O.b(er.at / 4 % 2, n3, n4, 0, 3, n2);
        }
        if (cm.x > 0 && !this.o()) {
            O.b(2 + er.at / 4 % 2, n3, n4 + 14, 0, 3, n2);
        }
        if (cm.p > -1) {
            n2.a(D, n3 + 1, n4 + 28, 3, false);
        }
        if (cm.D == 1) {
            if (er.at % 200 < 100) {
                n2.a(E, n3 + 1, n4 + 42, 3, false);
            } else {
                m.C.a(n2, this.e(), n3 - 7, n4 + 36, 0, false);
            }
        }
    }

    public String e() {
        if (cm.g > 0 && (er.au - cm.j) / 1000L > 60L) {
            cm.j += 60000L;
            --cm.g;
        }
        return dh.a(cm.g);
    }

    public static String a(int n2) {
        if (n2 >= 60) {
            return n2 / 60 + "h" + n2 % 60 + "'";
        }
        return n2 + "'";
    }

    public static String b(int n2) {
        String string = n2 / 60 + "'";
        return string;
    }

    public void f() {
        if (cy.l.a() > 0) {
            if (this.at == null) {
                int n2;
                this.at = (String)cy.l.a(0);
                if (this.at != null && this.at.trim().length() > 0) {
                    er.i.a(fr.dg, fr.gr, this.at, (byte)1, false);
                }
                this.g = (n2 = cy.l.a()) < 2 ? 2 : (n2 < 5 ? 3 : 4);
                this.c = 0;
                this.e = m.x.a(this.at) + v;
                if (this.e < v) {
                    this.e = v;
                }
            } else {
                if (this.c >= this.e) {
                    ++this.i;
                    this.i = 0;
                    this.at = null;
                    cy.l.b(0);
                }
                this.c += this.g;
            }
        }
    }

    public void g() {
        if (cy.m.a() > 0) {
            if (this.av == null) {
                this.av = (String)cy.m.a(0);
                int n2 = cy.m.a();
                this.h = n2 < 2 ? 2 : (n2 < 5 ? 3 : 4);
                this.d = 0;
                this.f = m.s.a(this.av) + v;
                if (this.f < v) {
                    this.f = v;
                }
            } else {
                if (this.d >= this.f) {
                    this.j = 0;
                    this.av = null;
                    cy.m.b(0);
                }
                this.d += this.h;
            }
        }
    }

    public void e(n n2) {
        if (this.o()) {
            return;
        }
        if (!az && ax) {
            return;
        }
        if (cy.i != null) {
            int n3;
            int n4 = 0;
            int n5 = aF - aB + 2;
            n4 = aE;
            if (this.p()) {
                n4 = er.ae - 62;
                n5 = aF - aB + 2 + er.aj;
            }
            bj bj2 = cy.i;
            if (bj2.cQ == 3) {
                ez.a(n2, bj2.cX, n4 + 48, n5 + 2, 1, bj2.cO);
            } else if (bj2.cQ == 0 || bj2.cQ == 1) {
                if (bj2.dm != null && bj2.cU == 0) {
                    n3 = m.s.a(bj2.cX) + 1;
                    bj2.b(n2, n4 + 48 - n3 / 2, n5 + 7, 2);
                    n5 += 12;
                }
                if (bj2.cQ == 1) {
                    n3 = bj2.cO;
                    ez.a(n2, bj2.cX, n4 + 48, n5 + 2, 1, (byte)7, (byte)n3);
                } else {
                    ez.a(n2, bj2.cX, n4 + 48, n5 + 2, 1);
                }
                ez.a(n2, fr.aq + bj2.bM, n4 + 48, (n5 += 10) + 2, 1, (byte)7, bj2.cO);
            } else {
                ez.a(n2, bj2.cX, n4 + 48, n5 + 2, 1);
            }
            if (bj2.cQ == 0 || bj2.cQ == 1 || bj2.cQ == 2) {
                n2.a(ez.hu, n4 - 4, n5 + 14, 0, false);
                n3 = 0;
                if (bj2.bE > 0 && bj2.bD > 0) {
                    long l2 = 50L;
                    long l3 = bj2.bD;
                    long l4 = l2 * l3;
                    n3 = (int)(l4 / (long)bj2.bE);
                    if (n3 <= 0) {
                        n3 = 1;
                    } else if (n3 > 50) {
                        n3 = 50;
                    }
                    n2.a(ez.hv, 0, 0, n3 + 1, 7, 0, n4 - 4, n5 + 14, 0, false);
                }
                m.x.a(n2, bj2.bD + "/" + bj2.bE, n4 + 48, n5 + 20, 1, false);
            }
        }
    }

    public void h() {
        if (this.au != null) {
            ++this.k;
            if (this.k >= 120) {
                this.k = 0;
                this.au = null;
            }
            if (this.m > 0) {
                this.m -= 2;
            }
        }
        if (!er.I && af > 0 && ++af > 8) {
            af = 0;
            if (++cm.d > 2) {
                cm.d = 0;
            }
        }
        if (ag > 0) {
            if (ag == 20) {
                ai = 10;
            } else if (ag < 20 && ai > -20) {
                ai -= 4;
            }
            if (aj > -30) {
                aj += ai;
            } else {
                ag = 0;
            }
        }
    }

    public void i() {
        if (cx.q.a() > 0) {
            if (this.aS == null) {
                this.aS = (be)cx.q.a(0);
                this.aO = 100;
                this.aQ = 0;
            } else {
                --this.aO;
                if (this.aO <= 0) {
                    this.aS = null;
                    cx.q.b(0);
                }
                if (this.aQ < 35) {
                    this.aQ += 10;
                }
                if (this.aQ > 35) {
                    this.aQ = 35;
                }
            }
            if (er.b(er.ag - aR / 2, 0, aR, 35)) {
                be be2 = cx.a(this.aS.e, (byte)this.aS.b);
                if (be2 != null) {
                    er.j.a(false, be2);
                }
                if (this.aO > 40) {
                    this.aO = 40;
                }
                er.aa = false;
            }
            if (er.ax[11]) {
                er.g(11);
                int n2 = cx.c(this.aS.e, (byte)this.aS.b);
                if (n2 >= 0) {
                    er.j.l = n2;
                }
                er.j.f();
                er.j.a(er.b);
            }
        } else if (this.aQ > 0) {
            this.aQ -= 20;
        }
    }

    public void f(n n2) {
        if (this.aS != null || this.aQ > 0) {
            er.a(n2);
            int n3 = er.ag - aR / 2;
            int n4 = 2;
            if (er.at % 16 > 7) {
                n4 = 12;
            }
            ez.c(n2, n3, -5, aR, this.aQ + 5, n4);
            if (this.aS != null) {
                R.b(this.aS.b * 2, n3 + 20, -35 + this.aQ + 17 + 3, 0, 3, n2);
                m.s.a(n2, this.aS.e, n3 + 35, -35 + this.aQ + 5, 0, false);
                m.x.a(n2, this.aS.f, n3 + 42, -35 + this.aQ + 18, 0, false);
            }
        }
    }

    public void g(n n2) {
        int n3;
        int n4;
        int n5;
        int n6;
        int n7;
        if (!er.I) {
            return;
        }
        for (n7 = 0; n7 < ab.length; ++n7) {
            if (n7 == 3 && ax) continue;
            n6 = 0;
            if (ad > 0 && ae == 100 + n7) {
                n6 = 1;
            }
            if (cy.g.db == 4) continue;
            n5 = ab[n7][0];
            n4 = ab[n7][1];
            if (n7 == 0) {
                n4 -= aB;
            } else if (n7 == 1) {
                n5 -= aB;
            } else if (n7 == 4) {
                n4 += aB;
            } else {
                n5 += aB;
            }
            n3 = 1;
            if (n7 == 0 && cy.g.bM > 10) {
                n3 = 0;
            }
            if (n3 == 0) continue;
            if (n7 != 1) {
                n2.a(B[n7], 0, n6 * ac[n7][1], ac[n7][0], ac[n7][1], 0, n5, n4, 0, false);
                continue;
            }
            n2.a(B[n7], 0, 0, ac[n7][0], ac[n7][1], 0, n5, n4, 0, true);
            if (this.bp != -1L && s.a() - this.bp >= 100L) {
                if (er.at % 2 == 0) {
                    ++this.bq;
                }
                if (this.bq >= ac[n7][1]) {
                    this.bq = ac[n7][1];
                }
            }
            n2.a(n5, n4, ac[n7][0], this.bq);
            n2.e();
            n2.b(n5, n4, ac[n7][0], this.bq);
            n2.a(B[n7], 0, ac[n7][1], ac[n7][0], ac[n7][1], 0, n5, n4, 0, true);
            n2.d();
            er.a(n2);
        }
        if (cy.g.db == 4) {
            return;
        }
        if (ax) {
            this.a(n2);
        } else {
            n2.a(z[0], p - aB, q, 3, false);
            for (n7 = 0; n7 < 4; ++n7) {
                if (ad <= 0 || this.U[n7] != ae) continue;
                n2.a(z[2], 0, 0, 32, 56, this.T[n7] + (n7 > 1 ? 4 : 0), aa[n7][0] - aB, aa[n7][1], 3, false);
            }
            n7 = 0;
            if (ad > 0 && ae == 5) {
                n7 = 1;
            }
            n2.a(ez.hk, al + aB, am, 3, false);
            if (af == 0) {
                int n8;
                ax ax2;
                if (cy.i != null && cy.i.cT == 2) {
                    for (n6 = 0; n6 < 5; ++n6) {
                        n5 = 0;
                        if (ad > 0 && ae == W[n6]) {
                            n5 = 1;
                        }
                        n4 = 0;
                        n3 = 0;
                        if (n6 == 2) {
                            n4 = al + aB;
                            n3 = am;
                        } else {
                            n4 = Z[n6 - (n6 > 2 ? 1 : 0)][0] + aB;
                            n3 = Z[n6 - (n6 > 2 ? 1 : 0)][1];
                        }
                        n2.a(A[1], 0, n5, 50, 50, 0, n4, n3, 3, false);
                        n2.a(ez.hk, n4, n3, 3, false);
                        ez.a(n2, W[n6] + "", n4, n3 - 5, 2);
                    }
                    return;
                }
                fx fx2 = cm.z[cm.d][2];
                if (cy.g.aJ()) {
                    n2.a(ez.ho, al + aB, am, 3, false);
                } else if (fx2 != null && fx2.c == fx.f) {
                    gc gc2 = ga.e(fx2.a);
                    if (gc2 != null) {
                        gc2.a(n2, al + aB, am, 3);
                    }
                } else if (fx2 != null && fx2.c == fx.g && (ax2 = ax.a(4, fx2.a)) != null) {
                    ax2.a(n2, al + aB, am, dx.aa, 0, 3);
                }
                for (n8 = 0; n8 < Z.length; ++n8) {
                    Object object;
                    n4 = 0;
                    if (ad > 0 && ae == V[n8]) {
                        n4 = 1;
                    }
                    n2.a(A[1], 0, n4 * 50, 50, 50, 0, Z[n8][0] + aB, Z[n8][1], 3, false);
                    n2.a(ez.hk, Z[n8][0] + aB, Z[n8][1], 3, false);
                    fx2 = cm.z[cm.d][n8 + (n8 > 1 ? 1 : 0)];
                    if (fx2 != null && fx2.c == fx.f) {
                        object = ga.e(fx2.a);
                        if (object == null) continue;
                        ((gc)object).a(n2, Z[n8][0] + aB, Z[n8][1], 3);
                        continue;
                    }
                    if (fx2 == null || fx2.c != fx.g || !fm.e) continue;
                    object = ax.a(4, fx2.a);
                    if (object != null) {
                        if (!fm.e) continue;
                        ((ax)object).a(n2, Z[n8][0] + aB, Z[n8][1], dx.aa, 0, 3);
                        continue;
                    }
                    fx2.a(0, fx.e, (byte)0);
                    bh.a((byte)1, false);
                    bh.a((byte)0, false);
                }
                for (n8 = 0; n8 < 5; ++n8) {
                    ax ax3;
                    fx fx3 = cm.z[cm.d][n8];
                    if (fx3 == null || fx3.c == fx.e) continue;
                    int n9 = 0;
                    int n10 = 0;
                    if (n8 == 2) {
                        n9 = al + aB;
                        n10 = am;
                    } else {
                        n9 = Z[n8 - (n8 > 2 ? 1 : 0)][0] + aB;
                        n10 = Z[n8 - (n8 > 2 ? 1 : 0)][1];
                    }
                    aq aq2 = null;
                    if (fx3 != null && fx3.c == fx.f) {
                        aq2 = cm.u[fx3.a];
                    } else if (fx3 != null && fx3.c == fx.g && fm.e && (ax3 = ax.a(4, fx3.a)) != null && ax3.O < 2) {
                        aq2 = cm.v[ax3.O];
                    }
                    if (aq2 == null || aq2.d <= 0) continue;
                    if (aq2.c > 0) {
                        int n11 = aq2.c * 20 / aq2.d;
                        if (n11 < 1) {
                            n11 = 1;
                        }
                        n2.a(ez.hh, 0, 0, 20, n11, 0, n9 - 10, n10 - 10, 0, false);
                        int n12 = aq2.c / 1000;
                        String string = "";
                        string = n12 == 0 ? "0." + aq2.c % 1000 / 100 : "" + n12;
                        m.s.a(n2, string, n9, n10 - 5, 2, false);
                        continue;
                    }
                    if (aq2.c <= -150) continue;
                    n2.a(-1118516);
                    n2.b(n9 - 10, n10 - 10, 20, 20, 4, 4, false);
                }
            } else {
                this.h(n2);
            }
            n2.a(A[0], 0, n7 * 50, 50, 50, 0, al + aB, am, 3, false);
        }
    }

    public void j() {
        boolean bl2;
        block39: {
            block40: {
                Object object;
                int n2;
                block42: {
                    block41: {
                        if (ad > 0) {
                            --ad;
                        }
                        if (af > 0 && ++af > 6) {
                            af = 0;
                            if (++cm.d > 2) {
                                cm.d = 0;
                            }
                        }
                        if (ge.x == ge.z) {
                            return;
                        }
                        bl2 = true;
                        if (!er.aa) break block40;
                        if (!ax) break block41;
                        if (!er.c(ar + 11 - an / 2, as + 11 - an / 2, 5 * an, an)) break block42;
                        n2 = (er.ap - ar + 11) / an;
                        er.aa = false;
                        if (n2 >= 0 && n2 < cm.z[cm.d].length) {
                            object = cm.z[cm.d][n2];
                            if (ax) {
                                if (((fx)object).c == fx.f) {
                                    if (cy.i != null) {
                                        cy.g.a(n2, false);
                                    }
                                } else {
                                    ae = n2 == 2 ? 5 : V[n2 > 1 ? n2 - 1 : n2];
                                    er.av[20 + dh.ae] = true;
                                }
                            }
                            ad = 3;
                            bl2 = false;
                        }
                        break block42;
                    }
                    if (er.c(al - ao / 2, am - ao / 2, ao, ao)) {
                        er.aa = false;
                        ae = 5;
                        ad = 3;
                        er.av[25] = true;
                        er.av[5] = true;
                        bl2 = false;
                    } else {
                        for (n2 = 0; n2 < Z.length; ++n2) {
                            if (!er.c(Z[n2][0] - an / 2, Z[n2][1] - an / 2, an, an)) continue;
                            er.aa = false;
                            ae = V[n2];
                            er.av[20 + dh.ae] = true;
                            ad = 3;
                            bl2 = false;
                            break;
                        }
                    }
                }
                if (er.aa) {
                    for (n2 = 0; n2 < ab.length; ++n2) {
                        if (n2 == 3 && ax || !er.c(ab[n2][0] - 2, ab[n2][1] - 2, ac[n2][0] + 4, ac[n2][1] + 4)) continue;
                        er.aa = false;
                        if (n2 == 1 && this.bp == -1L) {
                            this.bp = s.a();
                        }
                        this.c(n2);
                        bl2 = false;
                        break;
                    }
                    if (er.c(dx.a().L, dx.a().M, 90, 35)) {
                        er.aa = false;
                        this.c(0);
                        bl2 = false;
                        return;
                    }
                    if (er.c(r - 4, s - 4, 24, 20)) {
                        er.aa = false;
                        this.c(-1);
                    }
                    if (er.c(er.ae - 50, er.v.b * gh.c - 8, 50, 30)) {
                        er.aa = false;
                        this.c(-2);
                    } else if (er.c(er.ae - er.v.a * gh.c, 0, er.v.a * gh.c, er.v.b * gh.c) && !this.o()) {
                        er.aa = false;
                        this.c(-4);
                    }
                    if (er.c(95, 0, 24, 40)) {
                        er.aa = false;
                        this.c(-3);
                    }
                    for (n2 = 0; n2 < ge.j.a(); ++n2) {
                        object = (fo)ge.j.a(n2);
                        int n3 = ((fo)object).c - df.aW.b;
                        int n4 = ((fo)object).d - df.aW.c;
                        if (!er.c(n3 - 12, n4 - 12, 24, 24)) continue;
                        cy.g.bn = cy.g.bg;
                        cy.g.bo = cy.g.bh;
                        this.aT = er.e.a(((fo)object).c / ge.C, ((fo)object).d / ge.C, cy.g.bg / ge.C, cy.g.bh / ge.C, 16);
                        if (this.aT != null && this.aT.length > 16) {
                            this.aT = null;
                        }
                        cy.g.dl = this.aT;
                        cm.T = ((fo)object).c;
                        cm.U = ((fo)object).d;
                        cm.V = 9;
                        er.aa = false;
                        if (cm.p != 1) break block39;
                        cm.aK();
                        break block39;
                    }
                }
                break block39;
            }
            if (!ax) {
                if (er.Y || er.ab) {
                    int n5;
                    for (n5 = 0; n5 < ab.length; ++n5) {
                        if (!er.c(ab[n5][0] - 4, ab[n5][1] - 4, ac[n5][0] + 8, ac[n5][1] + 8)) continue;
                        if (n5 == 1 && this.bp == -1L) {
                            this.bp = s.a();
                        }
                        ae = 100 + n5;
                        ad = 3;
                        break;
                    }
                    if (er.d(p - 2 * x, q - 2 * x, x * 4, x * 4)) {
                        n5 = fa.a(er.ap - p, er.aq - q);
                        int n6 = 0;
                        n6 = n5 > 45 && n5 <= 135 ? 3 : (n5 > 135 && n5 <= 225 ? 0 : (n5 > 225 && n5 <= 315 ? 2 : 1));
                        er.o();
                        er.Y = true;
                        er.aa = false;
                        ae = this.U[n6];
                        er.ax[dh.ae] = true;
                        ad = 3;
                        bl2 = false;
                        if (cm.p == 1) {
                            cm.aK();
                        }
                    }
                }
            } else if (ax && (er.Y || er.ab)) {
                for (int i2 = 0; i2 < ab.length; ++i2) {
                    if (!er.c(ab[i2][0] - 4, ab[i2][1] - 4, ac[i2][0] + 8, ac[i2][1] + 8)) continue;
                    if (i2 == 1 && this.bp == -1L) {
                        this.bp = s.a();
                    }
                    ae = 100 + i2;
                    ad = 3;
                    break;
                }
            }
        }
        if (bl2) {
            this.k();
        }
        if (ax && er.b == er.e) {
            if (er.ab) {
                if (!(cy.Z || fa.f(er.ap - er.ar) <= 36 && fa.f(er.aq - er.as) <= 36)) {
                    cy.Z = true;
                }
                cy.ab = er.ap - er.ar;
                cy.ac = er.aq - er.as;
                cy.af = 40;
            } else if (er.Y) {
                cy.ad = df.aW.b;
                cy.ae = df.aW.c;
                cy.ab = 0;
                cy.ac = 0;
            }
        }
    }

    public void k() {
        if (er.aa) {
            if (!ax && (er.c(al - aq - 25, am - aq - 25, aq * 2 + 50, aq * 2 + 50) || er.c(p - x - 30, q - x - 30, x * 2 + 60, x * 2 + 60)) && cy.g.db != 4) {
                er.aa = false;
                er.Y = false;
                return;
            }
            int n2 = er.ap + df.aW.b;
            int n3 = er.aq + df.aW.c;
            bj bj2 = null;
            if (!(cy.i != null && cy.i.cT == 2 || bj.c(n2, n3, cy.g.bg, cy.g.bh) > cy.g.bp - 15 && cy.g.db != 4 || (bj2 = this.a(n2, n3)) == null || bj2.cQ == 1 || cm.p != 1)) {
                cm.aK();
            }
            if (this.aX && er.I) {
                if (bj2 != null) {
                    if (!bj2.am()) {
                        return;
                    }
                    if (dh.k(er.u.m) && !bj2.aw() && bj2.cQ == 0) {
                        return;
                    }
                    bj2.dL = 5;
                    cy.i = bj2;
                    er.aa = false;
                    if (bj.c(bj2.bg, bj2.bh, cy.g.bg, cy.g.bh) <= cy.g.bp) {
                        cy.g.aH();
                        az = true;
                        cy.a(68, cy.g.cP, (byte)0, cy.i.cP, cy.i.cQ, 0, cy.i.bD, (byte)(cy.i.cQ != 1 ? 1 : 0));
                        this.aT = null;
                    }
                    if (er.aa) {
                        int n4 = er.u.a(n2, n3);
                        if (n4 != -1 && n4 != 1) {
                            cy.g.bn = cy.g.bg;
                            cy.g.bo = cy.g.bh;
                            this.aT = er.e.a(n2 / ge.C, n3 / ge.C, cy.g.bg / ge.C, cy.g.bh / ge.C, 100);
                            if (this.aT != null && this.aT.length > 100) {
                                this.aT = null;
                            }
                            this.aU = 3;
                            er.aa = false;
                            cm.T = n2;
                            cm.U = n3;
                        } else {
                            this.aT = null;
                        }
                    }
                } else {
                    if (cy.g.db == 4) {
                        return;
                    }
                    int n5 = er.u.a(n2, n3);
                    if (n5 != -1 && n5 != 1) {
                        cy.g.bn = cy.g.bg;
                        cy.g.bo = cy.g.bh;
                        this.aT = er.e.a(n2 / ge.C, n3 / ge.C, cy.g.bg / ge.C, cy.g.bh / ge.C, 100);
                        if (this.aT != null && this.aT.length > 100) {
                            this.aT = null;
                        }
                        this.aU = cy.g.dl != null ? 1 : 3;
                        er.aa = false;
                        cm.T = n2;
                        cm.U = n3;
                    } else {
                        this.aT = null;
                        er.aa = false;
                    }
                }
            } else if (!(ax || bj2 == null || bj2.cQ == 9 || bj2.cQ == 10 || bj2.w() || bj2.bY)) {
                aY.b();
                if (cy.i == bj2) {
                    if (cm.z[cm.d][2].c == fx.f) {
                        er.av[25] = true;
                        er.av[5] = true;
                    }
                    this.aU = 0;
                    this.aT = null;
                } else {
                    if (!bj2.am()) {
                        return;
                    }
                    bj2.dL = 5;
                    cy.i = bj2;
                }
                er.aa = false;
            }
        }
        if (ax && this.aU > 0) {
            if (this.aU == 1 && this.aT != null && cy.g.db != 4 && cy.g.db != 2 && cy.g.R == null) {
                cy.g.cG = 0;
                cy.g.cH = 0;
                if (cy.g.dl != null) {
                    cy.g.de = 1;
                }
                cy.g.m();
                cy.g.dl = this.aT;
                this.aT = null;
                cm.V = 9;
                if (cm.h <= 0 && cm.p == 1) {
                    cm.aK();
                }
            }
            --this.aU;
        }
    }

    public bj a(int n2, int n3) {
        bj bj2 = null;
        bj bj3 = null;
        int n4 = 40;
        boolean bl2 = false;
        for (int i2 = 0; i2 < cy.k.a(); ++i2) {
            int n5;
            bj bj4 = (bj)cy.k.a(i2);
            if (!cy.t.i(er.u.m) ? bj4 == null || bj4 == cy.g || bj4.cQ == 9 || bj4.bY || bj4.cQ == 10 || bj4.ah() || bj4.w() : (bj4.cR == cy.g.cR || bj4 == null || bj4 == cy.g || bj4.cQ == 9 || bj4.w() || bj4.cQ == 10 || bj4.bY) && bj4.cQ != 2) continue;
            if (bj4.db == 4 && bj4.cQ == 1 || (n5 = bj.c(n2, n3, bj4.bg, bj4.bh - bj4.bm / 4)) >= n4 && (!er.u.b() || bj4.cQ != 2 || n5 >= 40 || !cm.fV)) continue;
            if (!bl2) {
                bl2 = true;
                bj3 = bj4;
            }
            boolean bl3 = true;
            for (int i3 = 0; i3 < aY.a(); ++i3) {
                bj bj5 = (bj)aY.a(i3);
                if (bj5 == null || bj4.cP != bj5.cP) continue;
                bl3 = false;
                break;
            }
            if (bl3) {
                bj2 = bj4;
                n4 = n5;
            }
            if (bj4.cQ != 2 || !cm.fV) continue;
            aY.a(bj2);
            cm.fV = false;
            cm.fW = 0;
            return bj2;
        }
        if (bl2 && bj2 == null) {
            aY.b();
            bj2 = bj3;
        }
        if (bj2 != null) {
            aY.a(bj2);
        } else {
            aY.b();
        }
        return bj2;
    }

    public void h(n n2) {
        int n3 = ap;
        if (af > 0) {
            n3 -= af * 30;
        }
        for (int i2 = 0; i2 < 8; ++i2) {
            Object object;
            fx fx2;
            int n4 = al + fa.b(fa.e(n3)) * aq / 1000 + aB;
            int n5 = am + fa.a(fa.e(n3)) * aq / 1000;
            n2.a(ez.hk, n4, n5, 3, false);
            int n6 = cm.d;
            if (i2 > 3) {
                n6 = cm.d == 0 ? 1 : 0;
            }
            if ((fx2 = cm.z[n6][i2 % 4 + (i2 % 4 > 1 ? 1 : 0)]) != null && fx2.c == fx.f) {
                object = ga.e(fx2.a);
                ((gc)object).a(n2, n4, n5, 3);
            } else if (fx2 != null && fx2.c == fx.g && (object = ax.a(4, fx2.a)) != null) {
                ((ax)object).a(n2, n4, n5, dx.aa, 0, 3);
            }
            n3 -= 45;
        }
    }

    public void c(int n2) {
        switch (n2) {
            case -4: {
                if (this.p()) break;
                gi.b().a();
                r.b(41, r.b);
                break;
            }
            case -3: {
                if (cm.w > 0) {
                    r.b(41, r.b);
                    er.B.a(er.b);
                    er.B.a = 2;
                    return;
                }
                if (cm.x <= 0) break;
                r.b(41, r.b);
                er.B.a(er.b);
                er.B.a = 3;
                return;
            }
            case -2: {
                break;
            }
            case -1: {
                if (t <= 0) break;
                r.b(41, r.b);
                er.j.f();
                er.j.a(er.b);
                break;
            }
            case 0: {
                if (cy.Z) {
                    cy.Z = false;
                    break;
                }
                cy.b().u.a();
                break;
            }
            case 1: {
                r.b(41, r.b);
                if (s.a() - this.bp <= 500L) {
                    dp.a().b();
                    this.bp = -1L;
                    this.bq = 0;
                    break;
                }
                cy.b().T.a();
                this.bp = -1L;
                this.bq = 0;
                break;
            }
            case 2: {
                if (cy.i != null && cy.i.cT == 2 || af != 0) break;
                r.b(41, r.b);
                af = 1;
                break;
            }
            case 3: {
                if (cy.i == null) break;
                cm.a.a();
                break;
            }
            case 4: {
                if (dp.c) break;
                er.t.a();
                break;
            }
            case 5: {
                r.b(41, r.b);
                cy.b().T.a();
            }
        }
    }

    public void i(n n2) {
        if (cm.S != null) {
            for (int i2 = 0; i2 < cm.S.b.a(); ++i2) {
                cc cc2 = (cc)cm.S.b.a(i2);
                if (cc2.b.compareTo(cy.g.cX) != 0 && !cc2.i) continue;
            }
        }
    }

    public void j(n n2) {
        if (ag > 0) {
            --ag;
            ez.b(n2, er.ag - ah / 2 - 10, aj, ah + 20, 35, 12);
            m.s.a(n2, ak, er.ag, aj + 7, 2, false);
            m.x.a(n2, "- " + fr.dj + ge.e() + " -", er.ag, aj + 20, 2, false);
        }
    }

    public void a(n n2, String string) {
        if (ag > 0) {
            --ag;
            ez.b(n2, er.ag - ah / 2 - 10, aj, ah + 20, 20, 12);
            m.s.a(n2, string, er.ag, aj + 4, 2, false);
        }
    }

    public void a(String string) {
        ag = 80;
        ah = m.s.a(string);
        aj = er.af / 8;
        ai = 0;
        if (ah < 80) {
            ah = 80;
        }
    }

    public static void l() {
        ag = 80;
        ak = "map";
        if (dn.l != null && er.u.m < dn.l.length) {
            ak = dn.l[er.u.m];
        }
        ah = m.s.a(ak);
        aj = er.af / 8;
        ai = 0;
        if (ah < 80) {
            ah = 80;
        }
    }

    public void m() {
        if (aC) {
            if (er.K) {
                if ((er.au - aD) / 1000L > 15L) {
                    aC = false;
                }
            } else if ((er.au - aD) / 1000L > 2L) {
                aC = false;
            }
            if (aB > 0 && (aB -= 20) < 0) {
                aB = 0;
            }
        } else if (aB < 100) {
            aB += 10;
        }
    }

    public static void n() {
        if (ax) {
            dh.ab[2][1] = er.af - 31;
            dh.ab[4][0] = 0;
        } else {
            dh.ab[2][1] = er.af - 145;
            dh.ab[4][0] = er.ag - 20;
        }
    }

    public boolean d(int n2) {
        return n2 == 59 || n2 == 57 || n2 == 55 || n2 == 53;
    }

    public boolean e(int n2) {
        return n2 == 61 || n2 == 60 || n2 == 58 || n2 == 56 || n2 == 54;
    }

    public boolean f(int n2) {
        return n2 == 50;
    }

    public boolean g(int n2) {
        return n2 == 51 || n2 >= 37 && n2 <= 41;
    }

    public boolean h(int n2) {
        return n2 == 52 || n2 == 62 || n2 >= 42 && n2 <= 45;
    }

    public boolean i(int n2) {
        return this.e(n2) || this.d(n2);
    }

    public boolean o() {
        return cy.aq;
    }

    public boolean p() {
        return er.u.m == 83 || er.u.m == 84 || er.u.m == 85 || er.u.m == 86 || er.u.m == 87;
    }

    public boolean j(int n2) {
        return n2 == 60 || n2 == 58 || n2 == 56 || n2 == 54;
    }

    public void a(int n2, long l2, int n3) {
        if (this.d(n2)) {
            bb = true;
            ba = (int)(l2 / 1000L + (long)n3);
        } else {
            bb = false;
            aZ = 0;
        }
    }

    public void q() {
        if (bb) {
            if (aZ >= 0) {
                aZ = (int)((long)ba - s.a() / 1000L);
            } else {
                bb = false;
                aZ = 0;
            }
        }
    }

    public void k(n n2) {
        if (bb && aZ >= 0) {
            ez.a(n2, fr.hk + aZ + "s", 70 - er.ae, ab[0][1] + 15, 0);
        }
    }

    public void a(byte by2, byte by3, short s2) {
        if (by2 == -1) {
            return;
        }
        int n2 = 0;
        n2 = by2 == 4 ? 1 : (by2 == 5 ? 2 : (by2 == 2 ? 3 : 0));
        if (by3 != -1) {
            this.bc[n2] = by3;
        }
        if (s2 != -1) {
            this.bd[n2] = s2;
        }
    }

    public void a(n n2, int n3, int n4, int n5, int n6) {
        ez.a(n2, fr.hl, n3 - 5, n4 - 2 * n6, 0);
        bg.b(this.bh[4], n3, n4 - n6, 0, 3, n2);
        ez.a(n2, "" + cy.g.ej, n3 + n5, n4 - n6 - 3, 0);
        for (int i2 = 0; i2 < this.bc.length; ++i2) {
            if (this.bc[i2] > 0) {
                ez.hz.b(this.bf[i2] * 3 + er.at / 3 % 3, n3, n4 + i2 * n6 + 2, 0, 3, n2);
            } else {
                ez.hz.b(this.bf[4] * 3 + er.at / 3 % 3, n3, n4 + i2 * n6, 0, 3, n2);
            }
            bg.b(this.bh[i2], n3 + n5, n4 + i2 * n6 - 2, 0, 3, n2);
            ez.a(n2, "" + this.bc[i2], n3 + n5 + 10, n4 + i2 * n6 - 3, 0);
            n2.a(dx.af[3], 0, 32, 16, 16, 0, n3 + 3 * n5, n4 + i2 * n6, 3, false);
            ez.a(n2, "" + this.bd[i2], n3 + 3 * n5 + 10, n4 + i2 * n6 - 3, 0);
        }
    }

    public void r() {
        this.bj = null;
        this.bi = false;
    }

    public void l(n n2) {
        if (er.u.m == 19) {
            if (this.bj == null) {
                this.bj = new x(50, 1080, 96, 0, 0, 1, 0);
            } else {
                this.bj.d();
                if (!this.bi) {
                    this.bj.b(n2);
                } else {
                    this.bj.H += 2;
                    this.bj.b(n2);
                    cy.g.bt = 0;
                    cy.g.db = 0;
                    cy.g.dc = 3;
                    cy.g.bg = this.bj.H + 30;
                    cy.g.bh = this.bj.I - 40;
                    cy.g.R();
                    cy.g.c(n2, -1);
                    if (this.bj.H > 1200) {
                        dj.b().c = 1;
                        dj.b().a();
                    }
                }
            }
        } else if (er.u.m == 67) {
            if (this.bj == null) {
                this.bj = new x(50, 360, 672, 0, 0, 1, 0);
            } else {
                this.bj.d();
                if (!this.bi) {
                    this.bj.b(n2);
                } else {
                    this.bj.H += 2;
                    this.bj.b(n2);
                    cy.g.bt = 0;
                    cy.g.db = 0;
                    cy.g.dc = 3;
                    cy.g.bg = this.bj.H + 30;
                    cy.g.bh = this.bj.I - 40;
                    cy.g.R();
                    cy.g.c(n2, -1);
                    if (this.bj.H > 480) {
                        dj.b().c = (byte)3;
                        dj.b().a();
                    }
                }
            }
        }
    }

    public static boolean k(int n2) {
        return n2 == 82;
    }

    public void c(n n2, int n3, int n4) {
        if (this.o()) {
            return;
        }
        this.bk = cy.g.bg / ge.C;
        this.bl = cy.g.bh / ge.C;
        m.y.a(n2, this.bk + ":" + this.bl, n3, n4, 1, false);
    }

    public static void m(n n2) {
        if (bm == 0) {
            return;
        }
        er.a(n2);
        int n3 = 110;
        if (er.b != er.e) {
            n3 = 0;
        }
        int n4 = m.x.a("18+ Ch?i quá 180 phút m?i ngày s? h?i s?c kh?e.");
        n2.a(0, 0.6f);
        n2.c(n3, 0, n4, 12, false);
        m.x.a(n2, "18+ Ch?i quá 180 phút m?i ngày s? h?i s?c kh?e.", n3, 0, 0, false);
    }

    public void n(n n2) {
        if (this.p() && bn != -1) {
            fj fj2 = cb.i((short)bn);
            if (fj2.a != null) {
                ez.a(n2, bo.toUpperCase(), er.ae / 2, 5, 2, (byte)0);
                n2.a(fj2.a, er.ae / 2 + m.w.a(bo), 10, 3, false);
            }
        }
    }

    static {
        x = 30;
        y = 38;
        V = new int[]{1, 3, 7, 9};
        W = new int[]{1, 3, 5, 7, 9};
        X = new String[]{"R", "T", "Y", "U", "I"};
        Z = s.a(4, 2);
        aa = s.a(4, 2);
        ab = s.a(5, 2);
        ac = s.a(5, 2);
        ad = 0;
        ak = "";
        al = er.ae - 35;
        am = er.af - 50;
        an = 24;
        ao = 50;
        ap = 285;
        aq = 50;
        ar = er.ag - 60;
        as = er.af - er.ai - 14;
        ax = false;
        ay = true;
        az = false;
        aB = 0;
        aC = true;
        aD = 0L;
        aJ = new int[3];
        aK = new int[3];
        aY = new t("PaintInfoGameScr vecfocus");
        bm = 0;
        bn = -1;
    }
}

