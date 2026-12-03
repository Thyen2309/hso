/*
 * Decompiled with CFR 0.152.
 */
public class cm
extends bj {
    public static eo a;
    public static eo b;
    public static eo c;
    public static int d;
    public static int e;
    public static int f;
    public static int g;
    public static int h;
    public static int i;
    public static long j;
    public static boolean k;
    public static boolean l;
    public static boolean m;
    public static boolean n;
    public static boolean o;
    public static byte p;
    public static byte q;
    public static al r;
    public static boolean s;
    public static long t;
    public static aq[] u;
    public static aq[] v;
    public static int w;
    public static int x;
    public static int[][] y;
    public static fx[][] z;
    public static short A;
    public static short B;
    public static short C;
    public static byte D;
    public byte E;
    public long F;
    public boolean G;
    public boolean H;
    public int I;
    public static byte[] J;
    private ea fY;
    public int K = 1000000;
    public int L = 1000000;
    public static int[] M;
    public static int[] N;
    public static int[] O;
    public String[] P = new String[5];
    public bg[] Q;
    public bl R;
    public static bk S;
    public static int T;
    public static int U;
    public static int V;
    public static int W;
    public static int X;
    public static int Y;
    public static short[] Z;
    public en aa;
    int ab;
    public static byte ac;
    long fJ;
    public static short fK;
    int fL;
    int fM;
    int fN;
    int fO = 0;
    public static int fP;
    public static int fQ;
    public static int fR;
    public static byte fS;
    public static byte fT;
    int fU = 0;
    public static boolean fV;
    public static int fW;
    public static boolean fX;

    public boolean r() {
        return true;
    }

    public void b() {
        this.K = 1000000;
        this.L = 1000000;
    }

    public cm(int n2, byte by2, String string, int n3, int n4) {
        super(n2, by2, string, n3, n4);
        int n5;
        S = null;
        this.cQ = 0;
        this.bm = 40;
        this.bl = 30;
        this.bq = 6;
        this.cX = string;
        this.bp = 140;
        a = new eo(fr.af, 0, this);
        b = new eo(fr.cG, 1, this);
        b.a(eo.w / 2, er.af - eo.x / 2 - 2, null, cm.b.a);
        c = new eo(fr.bY, 2, this);
        c.a(er.ae - eo.w / 2, er.af - eo.x / 2 - 2, null, cm.c.a);
        this.dE = new gd();
        this.dF = new fy();
        k = false;
        this.bx = 1;
        this.by = 2;
        for (n5 = 0; n5 < u.length; ++n5) {
            cm.u[n5] = new aq();
            cm.u[n5].c = 0;
            cm.u[n5].b = s.a();
        }
        for (n5 = 0; n5 < v.length; ++n5) {
            cm.v[n5] = new aq();
            cm.v[n5].c = 0;
            cm.v[n5].b = s.a();
        }
        this.F = s.a();
        this.I = -1;
    }

    public void c() {
        em em2 = new em(ax.ai, 0, fr.ek, -1, em.aQ);
        t t2 = new t("Player (init) v");
        t2.a(em2);
        ei ei2 = new ei(fr.ea);
        t2.a(ei2);
        eg eg2 = new eg(fr.eb);
        t2.a(eg2);
        this.aa = new en(fr.ec);
        t2.a(this.aa);
        ek ek2 = new ek(fr.ed);
        t2.a(ek2);
        t t3 = new t("Player mcmdTest");
        if (er.I) {
            ee ee2 = new ee(fr.ef, t3, 11);
            t2.a(ee2);
        } else {
            ee ee3 = new ee(fr.ee, t3, 7);
            t2.a(ee3);
            ee ee4 = new ee(fr.ef, t3, 11);
            t2.a(ee4);
        }
        er.B.a(t2);
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                this.i();
                break;
            }
            case 1: {
                gr.a().c((byte)1);
                er.a(fr.aQ);
                break;
            }
            case 2: {
                er.c(fr.bZ, new eo(cm.c.a, 3, this));
                break;
            }
            case 3: {
                gr.a().c((byte)0);
                er.l();
                break;
            }
            case 4: {
                gr.a().a(4, null, "", (short)0, 0, (byte)0);
                break;
            }
            case 5: {
                er.l();
            }
        }
    }

    public void a(byte by2, boolean bl2) {
        this.E = by2;
        this.H = bl2;
    }

    public void b(n n2) {
        this.c(n2, 100);
        this.j(n2);
        this.b(n2, this.bg, this.bh);
    }

    public void b(n n2, int n3, int n4) {
        if (this.fY != null && !this.fY.i.equals("")) {
            this.fY.b(n2);
        }
    }

    public void h(n n2, int n3, int n4) {
    }

    public void h() {
        try {
            if (this.bZ && this.bj == 0 && this.bk == 0) {
                this.bZ = false;
            }
            if (this.bZ) {
                if (this.bj != 0) {
                    this.bj = 0;
                }
                if (this.bk != 0) {
                    this.bk = 0;
                }
                this.cw = fa.d(0, 4);
            }
            this.R();
            if (this.R == null) {
                this.g();
            }
            this.b(true);
            this.aL();
            this.T();
            if (S != null && S.a()) {
                S = null;
            }
            this.k();
            this.Q();
            if (h > 0) {
                --h;
            }
            if (!(this.bj == 0 && this.bk == 0 || this.bV || er.at % 3 != 0)) {
                if (!this.dt && !this.ca) {
                    if (this.dc == 2) {
                        cy.b(this.bg + fa.c(0, 3), this.bh + fa.c(0, 3) + s.m, 0, this.dc);
                    } else if (this.dc == 3) {
                        cy.b(this.bg + fa.c(0, 3), this.bh + fa.c(0, 3) - s.m, 0, this.dc);
                    } else {
                        cy.b(this.bg + fa.c(0, 3), this.bh + fa.c(0, 3), 0, this.dc);
                    }
                } else {
                    cy.b(this.bg, this.bh, 1, this.dc);
                }
            }
            this.av();
            this.ax();
            if (this.fY != null) {
                this.fY.d(this.bg, this.bh - this.bm - 30);
            }
            super.h();
            if (this.E > 0) {
                this.G = true;
                this.E = (byte)(this.E - 1);
            } else {
                this.G = false;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private void aL() {
        if (l && this.db != 4 && er.at % 5 == 0) {
            ax ax2;
            fx fx2;
            if (this.bD * 100 / this.bE < dz.ag[0]) {
                fx2 = z[d][4];
                if (fx2.c == fx.g && fx2.d == 0 && (ax2 = ax.a(4, fx2.a)) != null && ax2.O < 2 && cm.v[ax2.O].c <= 0) {
                    gr.a().f((short)ax2.V);
                    cm.v[ax2.O].c = 2000;
                    cm.v[ax2.O].d = 2000;
                    cm.v[ax2.O].b = s.a();
                }
            }
            if (this.bF * 100 / this.bG < dz.ag[1] && (fx2 = z[d][3]) != null && fx2.c == fx.g && fx2.d == 1 && (ax2 = ax.a(4, fx2.a)) != null && cm.v[ax2.O].c <= 0) {
                gr.a().f((short)ax2.V);
                cm.v[ax2.O].c = 2000;
                cm.v[ax2.O].d = 2000;
                cm.v[ax2.O].b = s.a();
            }
        }
        if (this.cV != -1) {
            if (fa.f(this.bg - this.bv) <= 4 && fa.f(this.bh - this.bw) <= 4) {
                ++this.bU;
                this.dl = null;
                this.dF.a(this, this.dp, this.cV, (byte)-1);
                if (this.bU > 5) {
                    this.dF.b();
                    this.bU = 0;
                    this.cV = -1;
                }
            }
            if (this.dl == null && (fa.f(this.bg - this.bv) > 4 || fa.f(this.bh - this.bw) > 4)) {
                this.X();
            }
        } else {
            this.bU = 0;
        }
        if (this.bD <= 0 && this.db != 4) {
            this.ad();
            this.db = 4;
            if (ge.N == 1) {
                cy.b().gU = c;
                c.a(er.ag, er.af - eo.x / 2 - 2, null, cm.c.a);
            } else if (ge.N == 2) {
                cy.b().gU = b;
                b.a(er.ag, er.af - eo.x / 2 - 2, null, cm.b.a);
            } else if (!cy.t.o()) {
                cy.b().gS = b;
                cy.b().gT = c;
                b.a(eo.w / 2, er.af - eo.x / 2 - 2, null, cm.b.a);
                c.a(er.ae - eo.w / 2, er.af - eo.x / 2 - 2, null, cm.c.a);
            }
            cy.a(11, this.bg, this.bh);
        }
        if (this.R == null) {
            if (this.db == 4 && !cy.t.o()) {
                if (ge.N == 1) {
                    if (cy.b().gU != c) {
                        cy.b().gU = c;
                        c.a(er.ag, er.af - eo.x / 2 - 2, null, cm.c.a);
                    }
                } else if (ge.N == 2) {
                    if (cy.b().gU != b) {
                        cy.b().gU = b;
                        b.a(er.ag, er.af - eo.x / 2 - 2, null, cm.b.a);
                    }
                } else {
                    if (cy.b().gS != b) {
                        cy.b().gS = b;
                        b.a(eo.w / 2, er.af - eo.x / 2 - 2, null, cm.b.a);
                    }
                    if (cy.b().gT != c) {
                        cy.b().gT = c;
                        c.a(er.ae - eo.w / 2, er.af - eo.x / 2 - 2, null, cm.c.a);
                    }
                }
            } else if (er.I) {
                if (ge.N == 1) {
                    if (cy.b().gU == c) {
                        cy.b().gU = null;
                    }
                } else if (ge.N == 2) {
                    if (cy.b().gU == b) {
                        cy.b().gU = null;
                    }
                } else {
                    if (cy.b().gS == b) {
                        cy.b().gS = null;
                    }
                    if (cy.b().gT == c) {
                        cy.b().gT = null;
                    }
                }
            } else {
                if (this.gU == b) {
                    this.gU = null;
                }
                if (cy.b().gT == null || cy.b().gT != a) {
                    cy.b().gT = a;
                }
                if (cy.b().gS != cy.b().u) {
                    cy.b().gS = cy.b().u;
                }
            }
        }
        if (this.dl != null && !this.bZ) {
            if (this.bX) {
                return;
            }
            if (fa.f(this.bg - this.bn) <= 6 && fa.f(this.bh - this.bo) <= 6) {
                if (this.de > this.dl.length - 1) {
                    this.de = 0;
                    this.dl = null;
                    fQ = 0;
                    this.cG = 0;
                    this.cH = 0;
                } else {
                    if (this.de == this.dl.length - 1 && this.cG > 0 && this.cH > 0) {
                        this.bn = this.cG;
                        this.bo = this.cH;
                    } else {
                        byte by2 = (byte)(this.dl[this.de] >> 8);
                        byte by3 = (byte)(this.dl[this.de] & 0xFF);
                        this.bn = by2 * ge.C + ge.C / 2;
                        this.bo = by3 * ge.C + ge.C / 2;
                    }
                    ++this.de;
                }
            }
            this.U();
        } else {
            if (!n) {
                n = true;
                this.cD = this.bg;
                this.cE = this.bh;
            }
            if (m && !cy.s.c_(0, -4) && !cy.s.c_(0, -2)) {
                m = false;
            }
        }
        int n2 = bj.c(this.cD, this.cE, this.bg, this.bh);
        boolean bl2 = false;
        if (s.a() - this.F > 250L && fQ <= 0) {
            bl2 = true;
        }
        if (this.dl != null && s.a() - this.F > 250L) {
            bl2 = true;
        }
        if (bl2 || fQ > 20 && n2 >= 5 && this.dl == null) {
            if (n && !this.fh) {
                gr.a().a((short)this.bg, (short)this.bh);
                this.F = s.a();
            }
            this.cD = this.bg;
            this.cE = this.bh;
            this.cF = 0;
        }
        if (r != null && er.at % 5 == 0) {
            this.aM();
        }
        if (p == 1 && this.dl == null) {
            if (e <= 0) {
                p = 0;
            }
            if (p == 1) {
                this.ab = this.db == 0 ? ++this.ab : 0;
                if (this.ab > 500) {
                    er.c(fr.bc);
                    this.cV = -1;
                    this.do = -1;
                    this.dp = null;
                    this.ab = 0;
                    this.aF();
                }
            }
            if (this.db != 2 && this.db != 4 && (bj.c(this.bg, this.bh, X, Y) > this.bp * 3 / 2 || fK > 100)) {
                this.bn = this.bg;
                this.bo = this.bh;
                this.cG = X;
                this.cH = Y;
                this.dl = er.e.a(this.cG / ge.C, this.cH / ge.C, this.bg / ge.C, this.bh / ge.C, 20);
                T = -1;
                U = -1;
                if (this.dl != null && this.dl.length > 20) {
                    this.dl = null;
                }
            }
            if (this.dl == null && this.db != 2 && this.db != 4) {
                this.d();
            }
            if (this.db == 4) {
                cm.aK();
            }
        }
        if (cy.i != null) {
            fS = cy.i.cQ;
            fT = 0;
        } else if (fT < 20) {
            fT = (byte)(fT + 1);
        }
        if ((this.bj != 0 || this.bk != 0) && fW < 5) {
            fW = 10;
        }
        if (!fV && fW > 5 && ++fW > 60) {
            fV = true;
            fW = 0;
        }
        if (p == 1 && cy.i != null && bj.c(X, Y, cy.i.bg, cy.i.bh) > 240) {
            this.e();
        }
    }

    private void aM() {
        int n2;
        if (er.at % 200 == 0) {
            n2 = ax.ai.a();
            if (s) {
                if (n2 < A) {
                    s = false;
                } else {
                    er.c(fr.es);
                    if (cy.i != null && (cy.i.cQ == 4 || cy.i.cQ == 3 || cy.i.cQ == 5 || cy.i.cQ == 7 || cy.i.cQ == 3)) {
                        this.i();
                    }
                }
            } else if (n2 >= A) {
                s = true;
            }
        }
        for (n2 = 0; n2 < cy.k.a(); ++n2) {
            bj bj2 = (bj)cy.k.a(n2);
            if (bj2 == null || bj2.ea || bj2.cQ != 4 && bj2.cQ != 3 && bj2.cQ != 5 && bj2.cQ != 7) continue;
            if (this.g(bj2) && bj.c(this.bg, this.bh, bj2.bg, bj2.bh) < this.bp) {
                gr.a().a((short)bj2.cP, bj2.cQ);
            }
            bj2.ea = true;
        }
    }

    public boolean c(bj bj2) {
        return bj2.cQ == 4 || bj2.cQ == 3 || bj2.cQ == 5 || bj2.cQ == 7;
    }

    private boolean g(bj bj2) {
        switch (bj2.cQ) {
            case 3: {
                if (s) {
                    return false;
                }
                if (cm.r.a == -1) {
                    return false;
                }
                if (bj2.cO < cm.r.a) break;
                return true;
            }
            case 4: {
                if (bj2.cO == 0) {
                    if (cm.r.c != al.e && cm.r.c != al.d) break;
                    return true;
                }
                if (bj2.cO == 1) {
                    if (cm.r.c != al.f && cm.r.c != al.d) break;
                    return true;
                }
                if (bj2.cO == 2) {
                    return true;
                }
                if (bj2.cO == 6) {
                    return true;
                }
                return true;
            }
            case 5: 
            case 7: {
                return true;
            }
        }
        return false;
    }

    public void d() {
        Object object;
        int n2;
        if (!fy.g()) {
            return;
        }
        long l2 = System.currentTimeMillis();
        bj bj2 = cy.i;
        if (bj2 == null || bj2.db == 4 || bj2.cQ != 1 || bj2.ea || bj2.dH) {
            if (bj2 != null && bj2.dH) {
                cy.i = null;
            }
            this.e();
        }
        if (cy.i == null || cy.i.cQ != 1 || cy.i.cT == 2) {
            return;
        }
        if (q == 1 && (l2 - this.fJ) / (long)fy.m > 2L) {
            this.fJ = l2;
            for (n2 = 0; n2 < dz.r; ++n2) {
                if (dz.ap[n2][1] == 0 || !this.h(dz.ap[n2][0], -1)) continue;
                object = ga.e(dz.ap[n2][0]);
                if (((gc)object).e != 1) continue;
                this.a((int)((gc)object).g, dz.ap[n2][0], cy.i);
            }
        }
        if (ac < z[0].length - 1) {
            for (n2 = ac + 1; n2 < z[0].length; ++n2) {
                object = z[d][n2];
                if (((fx)object).c != fx.f || !this.h(((fx)object).a, -1)) continue;
                this.a(n2, false);
                t = l2;
                ac = (byte)n2;
                return;
            }
        }
        if (ac > 0) {
            for (n2 = 0; n2 <= ac; ++n2) {
                object = z[d][n2];
                if (((fx)object).c != fx.f || !this.h(((fx)object).a, -1)) continue;
                this.a(n2, false);
                t = l2;
                ac = (byte)n2;
                return;
            }
        }
        if (this.h(0, -1)) {
            this.a(-1, false);
            t = l2;
        }
    }

    public void e() {
        if (!fX) {
            p = (byte)-1;
            return;
        }
        int n2 = this.bp * 3 / 2;
        bj bj2 = null;
        for (int i2 = 0; i2 < cy.k.a(); ++i2) {
            int n3;
            bj bj3 = (bj)cy.k.a(i2);
            if (bj3 == null || bj3.db == 4 || bj3.ea || bj3.cQ != 1 || bj3.w() || (n3 = bj.c(this.bg, this.bh, bj3.bg, bj3.bh)) >= n2 && bj3.cT != 2) continue;
            n2 = n3;
            bj2 = bj3;
            if (bj3.cT == 2) break;
        }
        if (bj2 != null) {
            dh.az = true;
            cy.i = bj2;
            fK = 0;
        } else {
            dh.az = false;
            fK = (short)(fK + 1);
        }
    }

    public void f() {
        if (!this.N()) {
            return;
        }
        if (ge.x == ge.z) {
            return;
        }
        if (m) {
            return;
        }
        if (this.R != null) {
            if (!er.t.a) {
                if (++fR > 100) {
                    this.R = null;
                    cy.b().gU = null;
                    er.o();
                    er.aa = false;
                }
            } else {
                fR = 0;
            }
        } else {
            if (this.db != 4 && !this.bV) {
                if (!(this.bX || this.em || this.el || this.fh || this.bY || this.db == 2 || this.db == 3)) {
                    this.bj = 0;
                    this.bk = 0;
                    if (er.h(2)) {
                        if (!this.aw()) {
                            this.db = 1;
                            this.dc = 2;
                            this.bj = -(this.bq + this.aq());
                            this.bk = 0;
                            this.m();
                            this.a(0);
                        } else {
                            t t2 = new t();
                            t2.a(new eo(fr.hf, 4, this));
                            t2.a(new eo(fr.aC, 5, this));
                            er.a(fr.x, t2);
                        }
                    } else if (er.h(3)) {
                        if (!this.aw()) {
                            this.db = 1;
                            this.dc = 3;
                            this.bj = this.bq + this.aq();
                            this.bk = 0;
                            this.m();
                            this.a(0);
                        } else {
                            t t3 = new t();
                            t3.a(new eo(fr.hf, 4, this));
                            t3.a(new eo(fr.aC, 5, this));
                            er.a(fr.x, t3);
                        }
                    } else if (er.h(1)) {
                        if (!this.aw()) {
                            this.db = 1;
                            this.dc = 1;
                            this.bk = -(this.bq + this.aq());
                            this.bj = 0;
                            this.m();
                            this.a(0);
                        } else {
                            t t4 = new t();
                            t4.a(new eo(fr.hf, 4, this));
                            t4.a(new eo(fr.aC, 5, this));
                            er.a(fr.x, t4);
                        }
                    } else if (er.h(0)) {
                        if (!this.aw()) {
                            this.db = 1;
                            this.dc = 0;
                            this.bk = this.bq + this.aq();
                            this.bj = 0;
                            this.m();
                            this.a(0);
                        } else {
                            t t5 = new t();
                            t5.a(new eo(fr.hf, 4, this));
                            t5.a(new eo(fr.aC, 5, this));
                            er.a(fr.x, t5);
                        }
                    }
                    fQ = this.bj == 0 && this.bk == 0 ? ++fQ : 0;
                }
                if (er.ax[10] && !er.I) {
                    er.g(10);
                    boolean bl2 = dp.c = !dp.c;
                }
                if (er.ax[11] && !er.I) {
                    er.g(11);
                    er.j.f();
                    er.j.a(er.b);
                }
            }
            if (er.av[21]) {
                this.a(0, true);
            } else if (er.av[23]) {
                this.a(1, true);
            } else if (er.ax[5] || er.av[25]) {
                this.a(2, true);
            } else if (er.av[27]) {
                this.a(3, true);
            } else if (er.av[29]) {
                this.a(4, true);
            }
        }
        if (er.ax[20]) {
            if ((cy.i == null || cy.i.cT != 2) && dh.af == 0) {
                dh.af = 1;
            }
            er.g(20);
        }
    }

    public void g() {
        if (p == 1) {
            return;
        }
        if (cy.i != null && (cy.i.cT == 2 || cy.i.w())) {
            return;
        }
        if (cy.i != null) {
            if (cy.i.db == 4 && cy.i.cQ != 0 || bj.c(cy.i.bg, cy.i.bh, this.bg, this.bh) > this.bp + 20 || cy.i.dH && cy.i.cQ == 1) {
                if (!cy.t.o()) {
                    cy.i = null;
                    dh.az = false;
                }
            } else if (!(er.I || cy.i.cQ != 2 && (cy.i.cQ != 0 || this.e(cy.i) || cy.b().gU == cy.b().v || this.cR != -1 && this.cR != 10 && !er.u.b()))) {
                cy.b().gU = cy.b().v;
            }
        }
        if (cy.i == null) {
            int n2;
            if (cy.b().gU != null) {
                cy.b().gU = null;
            }
            if (this.fU > (n2 = cy.k.a()) - 1) {
                this.fU = n2 - 1;
            }
            int n3 = 1000;
            int n4 = -1;
            bj bj2 = null;
            for (int i2 = 0; i2 < n2; ++i2) {
                int n5 = 0;
                bj bj3 = (bj)cy.k.a((i2 + this.fU) % n2);
                if (bj3 != null) {
                    n5 = bj.c(bj3.bg, bj3.bh, this.bg, this.bh);
                }
                if (n5 > this.bp) continue;
                int n6 = this.b(bj3.cQ);
                if (bj3.cP == cy.g.cP || bj3.db == 4 && bj3.cQ != 0 || bj3.dg || n6 < n4 || bj3.dH && bj3.cQ == 1 || bj3.cQ == 9 || bj3.w() || bj3.bY || n5 >= this.bp && (bj2 == null || bj2.cQ != 0 && bj2.cQ != 2 || bj3.cQ != 3 && bj3.cQ != 1 && bj3.cQ != 4 && bj3.cQ != 5 && bj3.cQ != 7) || n5 >= n3 && n6 <= n4 || (bj3.cQ == 0 || bj3.cQ == 2) && fT < 20 && fS != 0 && fS != 2) continue;
                bj2 = bj3;
                n3 = n5;
                this.fU = i2;
                n4 = n6;
            }
            if (bj2 != null) {
                if (!bj2.am()) {
                    return;
                }
                cy.i = bj2;
                if (!er.I) {
                    if (cy.i != null && cy.i.cQ == 2 || cy.i.cQ == 0 && !this.e(cy.i) && (this.cR == -1 || this.cR == 10 || er.u.b())) {
                        cy.b().gU = cy.b().v;
                    } else if (cy.b().gU == cy.b().v) {
                        cy.b().gU = null;
                    }
                    cy.b().gT = a;
                }
            } else if (cy.b().gT == a) {
                cy.b().gT = null;
            }
        }
    }

    public boolean d(bj bj2) {
        if (er.u.b()) {
            return true;
        }
        if (bj2.cQ == 2) {
            return true;
        }
        if (this.cR == -1 || this.cR == 10) {
            return true;
        }
        if (bj2.cQ == 1 && bj2.dG == 7) {
            return true;
        }
        if (bj2.s()) {
            return true;
        }
        if (bj2.cQ != 0) {
            return false;
        }
        if (bj2.cR == 0 || bj2.cR == 10) {
            return true;
        }
        if (bj2.cR != this.cR && bj2.cR != -1) {
            return true;
        }
        return this.cR == 0;
    }

    private int b(int n2) {
        int n3 = -1;
        switch (n2) {
            case 0: 
            case 2: {
                n3 = 0;
                break;
            }
            case 1: {
                n3 = 1;
                break;
            }
            case 3: 
            case 4: 
            case 5: 
            case 7: {
                n3 = 2;
            }
        }
        return n3;
    }

    public void i() {
        bj bj2;
        int n2;
        if (cy.i != null && cy.i.cT == 2) {
            return;
        }
        this.a(0);
        bj bj3 = null;
        int n3 = -1;
        int n4 = -1;
        if (fV) {
            for (n2 = 0; n2 < cy.k.a(); ++n2) {
                bj2 = (bj)cy.k.a(n2);
                if (cy.t.i(er.u.m) && bj2.cR == this.cR && bj2.cQ == 0 || !bj2.ak()) continue;
                if (cy.i != null && bj2 == cy.i) {
                    n4 = n2;
                    continue;
                }
                if (bj3 != null && n4 < 0 || bj.c(bj2.bg, bj2.bh, this.bg, this.bh) >= this.bp) continue;
                bj3 = bj2;
                n3 = n2;
                this.fU = n2;
                cy.i = bj3;
                if (!er.I) {
                    if (bj3.cQ == 2 || cy.i != null && cy.i.cQ == 0 && !this.e(cy.i) && (this.cR == -1 || this.cR == 10 || er.u.b())) {
                        cy.b().gU = cy.b().v;
                    } else if (cy.b().gU == cy.b().v) {
                        cy.b().gU = null;
                    }
                }
                fV = false;
                return;
            }
        }
        bj3 = null;
        n3 = -1;
        n4 = -1;
        for (n2 = 0; n2 < cy.k.a(); ++n2) {
            bj2 = (bj)cy.k.a(n2);
            if (bj2 == cy.g || bj2.db == 4 && bj2.cQ != 0 || !this.d(bj2) || bj2.cQ == 9 || bj2.cQ == 10 || bj2.w() || bj2.bY || !bj2.am() || dh.k(er.u.m) && bj2.cQ == 0 && !bj2.aw() || this.c(bj2) && r != null) continue;
            if (cy.i != null && bj2 == cy.i) {
                n4 = n2;
            } else if ((bj3 == null || n4 >= 0) && bj.c(bj2.bg, bj2.bh, this.bg, this.bh) < this.bp) {
                bj3 = bj2;
                n3 = n2;
            }
            if (n4 < 0 || n3 <= n4) continue;
            this.fU = n2;
            cy.i = bj3;
            if (!er.I) {
                if (bj3.cQ == 2 || cy.i.cQ == 0 && !this.e(cy.i) && (this.cR == -1 || this.cR == 10 || er.u.b())) {
                    cy.b().gU = cy.b().v;
                } else if (cy.b().gU == cy.b().v) {
                    cy.b().gU = null;
                }
            }
            return;
        }
        if (bj3 != null) {
            cy.i = bj3;
            if (!er.I) {
                if (bj3.cQ == 2 || cy.i.cQ == 0 && !this.e(cy.i) && (this.cR == -1 || this.cR == 10 || er.u.b())) {
                    cy.b().gU = cy.b().v;
                } else if (cy.b().gU == cy.b().v) {
                    cy.b().gU = null;
                }
            }
        }
    }

    public void a(int n2, boolean bl2) {
        fx fx2;
        er.q();
        if (this.db != 4 && cy.i != null && cy.i.cQ == 1 && cy.i.cT == 2) {
            if (n2 >= 0 && n2 <= 5) {
                gr.a().h((byte)n2);
            }
            return;
        }
        if (cy.i != null && cy.i.cQ == 1) {
            if (cy.i.s()) {
                if (cy.i.q().equals(this.cX)) {
                    cy.b().U.a();
                    return;
                }
                if (!cy.i.q().equals(this.cX)) {
                    if (this.cR != 0 && !this.v()) {
                        return;
                    }
                    if (this.cR == 11 ? !cy.i.u() : (this.cR == 12 ? !cy.i.t() : this.cR == 13 && !cy.i.u())) {
                        return;
                    }
                }
            }
            if (cy.i.az()) {
                cy.b().W.a();
                return;
            }
        }
        if (n2 == -1) {
            fx2 = new fx();
            fx2.a(0, fx.f, (byte)0);
        } else {
            fx2 = z[d][n2];
        }
        if (fx2.c == fx.f) {
            W = fx2.a;
        }
        if (fx2.c == fx.g) {
            ax ax2 = ax.a(4, fx2.a);
            if (ax2 != null && ax2.O < 2) {
                if (!(cm.v[ax2.O].c > 0 || ax2.O == 0 && this.bD == this.bE || ax2.O == 1 && this.bF == this.bG)) {
                    gr.a().f((short)ax2.V);
                    cm.v[ax2.O].c = 2000;
                    cm.v[ax2.O].d = 2000;
                    cm.v[ax2.O].b = s.a();
                }
            } else if (cy.i != null && cy.i.cQ == 2 && n2 == 2) {
                cy.b().v.a();
                return;
            }
            return;
        }
        if (cy.i == null) {
            if (fx2.c == fx.f && this.h(fx2.a, n2)) {
                gc gc2 = ga.e(fx2.a);
                if (gc2.e == 1 && (gc2.g == 1 || gc2.g == 2)) {
                    this.dl = null;
                    this.do = this.cP;
                    t t2 = new t("Player vec");
                    cd cd2 = new cd((short)this.cP, this.cQ);
                    t2.a(cd2);
                    this.dF.a(this, t2, (int)fx2.a, (byte)-1);
                }
            }
        } else {
            if (cy.i.cQ == 3 || cy.i.cQ == 4 || cy.i.cQ == 5 || cy.i.cQ == 7) {
                if (!cy.i.ea) {
                    gr.a().a((short)cy.i.cP, cy.i.cQ);
                    cy.i.ea = true;
                }
                return;
            }
            if (cy.i.cQ == 2 && n2 == 2) {
                cy.b().v.a();
                return;
            }
            if (this.db == 2 || this.db == 4 || this.R != null || this.bV) {
                if (this.db == 4 && cy.i.cQ == 0 && n2 == 2 && (this.cR == -1 || this.cR == 10 || er.u.b())) {
                    cy.b().v.a();
                }
                return;
            }
            if (fx2.c == fx.f && this.h(fx2.a, n2)) {
                gc gc3 = ga.e(fx2.a);
                if (gc3.e == 1) {
                    if (this.a((int)gc3.g, (int)fx2.a, cy.i)) {
                        return;
                    }
                } else if (gc3.e == 0 && cy.i.db != 4 && cy.i.cQ != 2) {
                    if (this.e(cy.i)) {
                        this.b((int)fx2.a, bl2);
                        return;
                    }
                    if (cy.i.cQ == 1 && cy.i.dG == 7 && this.dm != null && cy.i.dm != null && this.dm.b == cy.i.dm.b) {
                        t t3 = new t("Player vec2");
                        cd cd3 = new cd((short)cy.i.cP, cy.i.cQ);
                        t3.a(cd3);
                        s.b("Att 1");
                        gr.a().a(t3, (byte)0);
                        if (p == 1) {
                            cm.aK();
                        }
                        return;
                    }
                }
            }
            if (cy.i != null && cy.i.cQ == 0 && n2 == 2 && !this.e(cy.i)) {
                if (cy.i.aw()) {
                    cy.b().V.a();
                } else if (this.cR == -1 || this.cR == 10 || er.u.b()) {
                    cy.b().v.a();
                    return;
                }
            }
        }
    }

    public void b(int n2, boolean bl2) {
        this.dl = null;
        if (cy.i == null) {
            return;
        }
        this.do = cy.i.cP;
        t t2 = new t("Player vec8");
        cd cd2 = new cd((short)cy.i.cP, cy.i.cQ);
        t2.a(cd2);
        this.dF.a(this, t2, n2, (byte)-1);
        t = System.currentTimeMillis();
        if (cy.i.cQ == 1 && p == 0) {
            p = 1;
            fX = true;
            X = this.bg;
            Y = this.bh;
        }
    }

    public boolean h(int n2, int n3) {
        if (N[n2] - 1 < 0) {
            if (n3 >= 0) {
                if (n3 == 2) {
                    z[d][n3].a(0, fx.f, (byte)0);
                } else {
                    cm.z[cm.d][n3].c = fx.e;
                }
            }
            return false;
        }
        if (cm.u[n2].c > 0) {
            return false;
        }
        short s2 = ga.e((int)n2).l[cm.N[n2] + cm.O[n2] - 1].a;
        if (this.bF < s2) {
            return false;
        }
        if (this.fn == 0) {
            er.c(fr.V);
            return false;
        }
        return this.cV != n2;
    }

    public t a(int n2, bj bj2) {
        t t2;
        block7: {
            gc gc2;
            byte by2;
            cd cd2;
            block6: {
                t2 = new t("Player vec7");
                cd2 = new cd((short)bj2.cP, bj2.cQ);
                t2.a(cd2);
                by2 = bj2.cQ;
                gc2 = ga.e(n2);
                if (N[gc2.b] == 0) {
                    return t2;
                }
                if (gc2.e != 1) break block6;
                this.dF.h = this.bK;
                this.dF.i = gc2.g;
                if (gc2.l[cm.N[gc2.b] + cm.O[gc2.b] - 1].j <= 0 || by2 != 0 && gc2.g != 3) break block7;
                byte by3 = 1;
                for (int i2 = 0; i2 < cy.k.a(); ++i2) {
                    bj bj3 = (bj)cy.k.a(i2);
                    if (bj3.cP == bj2.cP || bj3 == cy.g || by2 != bj3.cQ || bj3.db == 4 || by2 == 0 && (gc2.g == 3 && !this.e(bj3) || gc2.g == 2 && this.e(bj3))) continue;
                    if (bj.c(bj2.bg, bj2.bh, bj3.bg, bj3.bh) <= gc2.l[cm.N[gc2.b] + cm.O[gc2.b] - 1].f) {
                        cd2 = new cd((short)bj3.cP, bj3.cQ);
                        t2.a(cd2);
                        ++by3;
                    }
                    if (by3 < gc2.l[cm.N[gc2.b] + cm.O[gc2.b] - 1].j) continue;
                    return t2;
                }
                break block7;
            }
            if (gc2.l[cm.N[gc2.b] + cm.O[gc2.b] - 1].j > 1) {
                byte by4 = 1;
                for (int i3 = 0; i3 < cy.k.a(); ++i3) {
                    bj bj4 = (bj)cy.k.a(i3);
                    if (bj4.cP == bj2.cP || bj4 == cy.g || by2 != bj4.cQ || bj4.db == 4 || by2 == 0 && !this.e(bj4)) continue;
                    if (bj.c(bj2.bg, bj2.bh, bj4.bg, bj4.bh) <= gc2.l[cm.N[gc2.b] + cm.O[gc2.b] - 1].f) {
                        cd2 = new cd((short)bj4.cP, bj4.cQ);
                        t2.a(cd2);
                        ++by4;
                    }
                    if (by4 < gc2.l[cm.N[gc2.b] + cm.O[gc2.b] - 1].j) continue;
                    return t2;
                }
            }
        }
        return t2;
    }

    public void i(int n2, int n3) {
        if (n2 == 35) {
            for (int i2 = 0; i2 < M.length; ++i2) {
                cm.u[i2].c = 2000;
                cm.u[i2].d = 2000;
                cm.u[i2].b = s.a();
            }
        } else if (M[n3] == n2) {
            gc gc2;
            fz fz2 = ga.e((int)n3).l[N[n3] + O[n3] - 1];
            cm.u[n3].c = fz2.a();
            cm.u[n3].d = fz2.a();
            cm.u[n3].a = fx.f;
            cm.u[n3].b = s.a();
            if (fz2.a > 0) {
                this.bF -= fz2.a;
            }
            if ((gc2 = ga.e(n3)) != null && gc2.e == 0) {
                cm.u[n3].e = true;
            }
        }
    }

    public void j() {
        for (int i2 = 0; i2 < u.length; ++i2) {
            if (!cm.u[i2].e) continue;
            cm.u[i2].c = 0;
        }
    }

    public void k() {
        int n2;
        for (n2 = 0; n2 < u.length; ++n2) {
            if (u[n2] == null || cm.u[n2].c <= -150) continue;
            cm.u[n2].c -= (int)(s.a() - cm.u[n2].b);
            cm.u[n2].b = s.a();
        }
        for (n2 = 0; n2 < v.length; ++n2) {
            if (cm.v[n2].c <= -150) continue;
            cm.v[n2].c -= (int)(s.a() - cm.v[n2].b);
            cm.v[n2].b = s.a();
        }
    }

    public void m() {
        if (this.cV != -1) {
            this.cV = -1;
            this.dl = null;
            this.bn = this.bg;
            this.bo = this.bh;
            this.cG = 0;
            this.cH = 0;
        }
    }

    public boolean e(bj bj2) {
        if (bj2.aE()) {
            return true;
        }
        if (bj2.w()) {
            return false;
        }
        if (er.u.b()) {
            return false;
        }
        if (bj2 == null) {
            return false;
        }
        if (this.el || this.bY) {
            return false;
        }
        if (bj2.em) {
            return true;
        }
        if (bj2.fh) {
            return true;
        }
        if (bj2.cQ == 0 && bj2.cU == 1) {
            if (bj2.cR >= 1 && bj2.cR <= 9 && this.cR >= 1 && this.cR <= 9 && bj2.cR == this.cR) {
                return false;
            }
            return bj2.dm == null || cy.g.dm == null || bj2.dm.b != cy.g.dm.b;
        }
        if (this.db == 4 || bj2.db == 4) {
            return false;
        }
        if (bj2.cQ == 0) {
            if (bj2.cR >= 1 && bj2.cR <= 9 && this.cR >= 1 && this.cR <= 9 && bj2.cR == this.cR) {
                return false;
            }
            if (this.cW >= 2000) {
                return false;
            }
            if (this.cR == 12 && (bj2.cR == 13 || bj2.cR == 11)) {
                return true;
            }
            if (this.cR == 12 && bj2.cR == 12) {
                return false;
            }
            if (this.cR == 13 && bj2.cR == 12) {
                return true;
            }
            if (this.cR == 13 && (bj2.cR == 13 || bj2.cR == 11)) {
                return false;
            }
            if (this.cR == 11 && bj2.cR == 12) {
                return true;
            }
            if (this.cR == 11 && (bj2.cR == 11 || bj2.cR == 13)) {
                return false;
            }
            if (this.cR == 10 && this.a((short)bj2.cP)) {
                return true;
            }
            if (bj2.cR == 0 || bj2.cR == 10) {
                return true;
            }
            if (bj2.cR != -1 && this.cR != -1 && this.cR != bj2.cR && this.cR != 10) {
                return true;
            }
            return bj2.bM > 10 && this.cR == 0;
        }
        if (e <= 0) {
            er.c(fr.dY);
            return false;
        }
        return bj2.cQ != 1 || bj2.dG != 7 || this.dm == null || bj2.dm == null || this.dm.b != bj2.dm.b;
    }

    public boolean a(short s2) {
        for (int i2 = 0; i2 < Z.length; ++i2) {
            if (s2 != Z[i2]) continue;
            return true;
        }
        return false;
    }

    public void aF() {
        if (p == 0) {
            p = 1;
            X = this.bg;
            Y = this.bh;
            h = 60;
            fX = true;
        } else if (p == -1) {
            er.av[25] = true;
            er.av[5] = true;
            p = 1;
            X = this.bg;
            Y = this.bh;
            h = 60;
            fX = false;
        }
    }

    public void aG() {
        p = 1;
        X = this.bg;
        Y = this.bh;
        h = 60;
        fX = true;
    }

    public void aH() {
        if (cy.i == null) {
            return;
        }
        if (cy.i.cT == 2) {
            return;
        }
        if (cy.i.ak()) {
            cy.b().v.a();
            if (p == 1) {
                cm.aK();
            }
            er.aa = false;
            return;
        }
        if (cy.i.cQ == 0) {
            if (this.e(cy.i)) {
                fx fx2 = z[d][ac];
                if (fx2.c != fx.f) {
                    for (int i2 = 0; i2 < z[d].length; ++i2) {
                        fx2 = z[d][i2];
                        if (fx2.c != fx.f) continue;
                        ac = (byte)i2;
                        if (p != 1) break;
                        cm.aK();
                        break;
                    }
                }
                this.a((int)ac, false);
            } else if (cy.i.aw()) {
                cy.b().V.a();
            } else if (this.cR == -1 || this.cR == 10 || er.u.b()) {
                cy.b().v.a(cy.i.bg - df.aW.b, cy.i.bh - df.aW.c - cy.i.bm - 30, dh.Q, "");
                cy.b().v.y = cy.i.cP;
                cy.Y = (byte)60;
            }
            return;
        }
        if (cy.i.cQ == 4 || cy.i.cQ == 3 || cy.i.cQ == 5 || cy.i.cQ == 7) {
            if (!cy.i.ea) {
                gr.a().a((short)cy.i.cP, cy.i.cQ);
                cy.i.ea = true;
            }
            return;
        }
        if (cy.i.cQ == 1) {
            if (cy.i.db == 4) {
                return;
            }
            if (cy.i.az()) {
                cy.b().W.a();
                return;
            }
            if (!cy.i.s()) {
                this.aF();
            } else if (cy.i.s()) {
                if (cy.i.q().equals(this.cX)) {
                    cy.b().U.a();
                } else if (!cy.i.q().equals(this.cX)) {
                    if (this.cR == 0) {
                        this.aF();
                    } else if (this.cR == 11 || this.cR == 13) {
                        if (cy.i.u()) {
                            this.aF();
                        }
                    } else if (this.cR == 12 && cy.i.t()) {
                        this.aF();
                    }
                }
            }
        }
    }

    public void aI() {
        S = null;
        this.R = null;
        this.dI = null;
    }

    public void a(int n2) {
        if (p != -1 && (p = fX ? (byte)n2 : (byte)-1) == 0) {
            X = -1;
            Y = -1;
        }
    }

    public boolean a(int n2, int n3, bj bj2) {
        if (bj2 == null) {
            this.dl = null;
            this.do = this.cP;
            t t2 = new t("Player vec3");
            cd cd2 = new cd((short)this.cP, this.cQ);
            t2.a(cd2);
            this.dF.a(this, t2, n3, (byte)-1);
            return true;
        }
        if (n2 == 2) {
            this.dl = null;
            this.do = this.cP;
            t t3 = new t("Player vec4");
            cd cd3 = null;
            cd3 = bj2.db == 4 || bj2.cQ == 2 || this.cR == 0 || bj2.cR == 0 || bj2.cR == 10 || bj2.cR != -1 && this.cR != -1 && this.cR != bj2.cR ? new cd((short)this.cP, this.cQ) : new cd((short)bj2.cP, bj2.cQ);
            t3.a(cd3);
            this.dF.a(this, t3, n3, (byte)-1);
            return true;
        }
        if (n2 == 1) {
            this.dl = null;
            this.do = this.cP;
            t t4 = new t("Player vec5");
            cd cd4 = new cd((short)this.cP, this.cQ);
            t4.a(cd4);
            this.dF.a(this, t4, n3, (byte)-1);
            return true;
        }
        if (n2 == 3 && bj2.db != 4 && bj2.cQ != 2 && this.e(bj2)) {
            this.dl = null;
            this.do = bj2.cP;
            t t5 = new t("Player vec6");
            cd cd5 = new cd((short)bj2.cP, bj2.cQ);
            t5.a(cd5);
            this.dF.a(this, t5, n3, (byte)-1);
            return true;
        }
        return false;
    }

    public static boolean f(bj bj2) {
        if (bj2 == null) {
            return false;
        }
        return bj2.cQ == 0 && bj2.cU == 1 && (bj2.dm == null || cy.g.dm == null || bj2.dm.b != cy.g.dm.b);
    }

    public boolean aJ() {
        if (cy.i == null) {
            return false;
        }
        if (cy.i.cQ == 2) {
            return true;
        }
        if (cy.i.cQ == 1 && (cy.i.dm == null || cy.g.dm == null || cy.i.dm.b != cy.g.dm.b)) {
            return false;
        }
        return !this.e(cy.i);
    }

    public void U() {
        if (this.aw()) {
            this.bn = this.bg;
            this.bo = this.bh;
            this.dl = null;
            t t2 = new t();
            t2.a(new eo(fr.hf, 4, this));
            t2.a(new eo(fr.aC, 5, this));
            er.a(fr.x, t2);
            return;
        }
        if (!this.N() || this.bX) {
            this.bn = this.bg;
            this.bo = this.bh;
            return;
        }
        if (this.fh) {
            return;
        }
        if (this.bg != this.bn) {
            this.bk = 0;
            this.db = 1;
            if (fa.f(this.bg - this.bn) > this.bq + this.aq()) {
                if (this.bg > this.bn) {
                    this.bj = -(this.bq + this.aq());
                    this.dd = this.dc;
                    this.dc = 2;
                } else {
                    this.bj = this.bq + this.aq();
                    this.dd = this.dc;
                    this.dc = 3;
                }
            } else if (fa.f(this.bg - this.bn) < this.bq + this.aq()) {
                if (this.bg > this.bn) {
                    this.bj = -fa.f(this.bg - this.bn);
                    this.dd = this.dc;
                    this.dc = 2;
                } else {
                    this.bj = fa.f(this.bg - this.bn);
                    this.dd = this.dc;
                    this.dc = 3;
                }
            } else if (this.bg > this.bn) {
                this.bj = -(this.bq + this.aq());
                this.dd = this.dc;
                this.dc = 2;
            } else {
                this.bj = this.bq + this.aq();
                this.dd = this.dc;
                this.dc = 3;
            }
        } else if (this.bh != this.bo) {
            this.bj = 0;
            this.db = 1;
            if (fa.f(this.bh - this.bo) > this.bq + this.aq()) {
                if (this.bh > this.bo) {
                    this.bk = -(this.bq + this.aq());
                    this.dd = this.dc;
                    this.dc = 1;
                } else {
                    this.bk = this.bq + this.aq();
                    this.dd = this.dc;
                    this.dc = 0;
                }
            } else if (fa.f(this.bh - this.bo) < this.bq + this.aq()) {
                if (this.bh > this.bo) {
                    this.bk = -fa.f(this.bh - this.bo);
                    this.dd = this.dc;
                    this.dc = 1;
                } else {
                    this.bk = fa.f(this.bh - this.bo);
                    this.dd = this.dc;
                    this.dc = 0;
                }
            } else if (this.bh > this.bo) {
                this.bk = -(this.bq + this.aq());
                this.dd = this.dc;
                this.dc = 1;
            } else {
                this.bk = this.bq + this.aq();
                this.dd = this.dc;
                this.dc = 0;
            }
        } else {
            this.bj = 0;
            this.bk = 0;
            this.db = 0;
        }
    }

    public void g(int n2, int n3) {
        y y2 = new y((byte)n2, n3);
        this.dX.a(y2);
    }

    public static void aK() {
        p = fX ? (byte)0 : (byte)-1;
    }

    public void au() {
        this.fY = null;
    }

    public void b(String string) {
        if (this.fY == null) {
            this.fY = new ea();
        }
        this.fY.a(string, this.dj);
        this.fY.d(this.bg, this.bh - this.bm - 30);
    }

    public boolean aw() {
        return this.fY != null;
    }

    static {
        d = 0;
        e = 0;
        f = 21;
        g = 0;
        h = 0;
        i = 0;
        k = false;
        l = false;
        m = false;
        n = true;
        o = false;
        p = 1;
        q = 0;
        s = false;
        u = new aq[f];
        v = new aq[3];
        w = 0;
        x = 0;
        y = s.a(2, 4);
        z = new fx[3][];
        A = (short)42;
        B = (short)20;
        C = (short)24;
        D = 0;
        for (int i2 = 0; i2 < z.length; ++i2) {
            cm.z[i2] = new fx[5];
        }
        M = new int[f];
        N = new int[f];
        O = new int[f];
        T = -1;
        U = -1;
        V = 0;
        W = 0;
        X = -1;
        Y = -1;
        Z = new short[0];
        ac = 0;
        fK = 0;
        fP = 0;
        fQ = 0;
        fS = (byte)-1;
        fT = 0;
        fV = false;
        fW = 0;
        fX = false;
    }
}

