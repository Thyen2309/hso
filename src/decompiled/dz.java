/*
 * Decompiled with CFR 0.152.
 */
import com.silverknight.TemMidlet;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;

public class dz
extends dv {
    dz a;
    String b;
    String c = "";
    String d;
    int e;
    public static int f;
    public int g;
    int h = 0;
    int i;
    int j;
    int k;
    int l;
    int m;
    int n;
    byte o;
    boolean p = false;
    boolean q = false;
    public static byte r;
    public static final byte s = 0;
    public static final byte B = 1;
    public static final byte C = 2;
    public static final byte D = 3;
    public static final byte E = 4;
    public static final byte F = 5;
    public static final byte G = 6;
    public static final byte H = 7;
    public static final byte I = 8;
    public static final byte J = 9;
    public static final byte K = 10;
    public static final byte L = 11;
    public static final byte M = 12;
    public static final byte N = 13;
    public static final byte O = 14;
    public static final byte P = 15;
    t Q = new t("MsgChat cmdList");
    eo R = new eo(fr.ac, -1, this);
    eo S = new eo(fr.aC, 10, this);
    eo T;
    eo U;
    eo V;
    public static fe W;
    fw X = new fw();
    du Y;
    int Z = 0;
    int aa;
    int ab = 0;
    public static int ac;
    public static int ad;
    bl ae;
    public static int af;
    public static int[] ag;
    int ah = -1;
    byte[] ai = new byte[3];
    public static byte[] aj;
    public static t ak;
    int al;
    int am;
    int an;
    int ao = 0;
    public static int[][] ap;
    m aq = m.x;
    byte ar;
    int as = 1;
    short at = 0;
    long au = 0L;
    bh[] av;
    bh aw;
    int ax = 0;
    int ay;
    int[][] az;
    bh[] aA;
    int aB;
    int aC = 0;
    int aD = 0;
    byte aE = 0;
    public static final byte aF = 0;
    public static final byte aG = 1;
    public static int aH;
    public static int aI;
    public static int aJ;
    public static int aK;
    public static cj aL;
    public static byte aM;
    public static final byte aN = 0;
    public static final byte aO = 1;
    int aP;
    int aQ;
    boolean aR = false;
    int aS = 0;
    public static boolean aT;

    public void b(int n2, int n3) {
        er.o();
        er.n();
        switch (n2) {
            case -1: 
            case 7: {
                this.l();
                gp.c = 0L;
                gp.b = false;
                gp.d = false;
                aT = false;
                break;
            }
            case 6: {
                cy.g.aI();
                er.d.a();
                this.l();
                gp.c = 0L;
                gp.b = false;
                gp.d = false;
                aT = false;
                break;
            }
            case 0: {
                if (er.b != er.d && er.b != er.f) {
                    if (di.k) {
                        er.d.a();
                        byte[] byArray = fa.a("user_pass");
                        if (byArray != null) {
                            try {
                                dd.m();
                            }
                            catch (Exception exception) {
                                // empty catch block
                            }
                            er.r();
                            gr.a().a(dd.m.l(), dd.n.l(), es.a, "0", "0", "0", di.j, ge.L);
                            cy.g.aI();
                            if (dn.l == null || ek.bg == null) {
                                gr.a().i((byte)61);
                            }
                            this.l();
                        } else {
                            er.d.a();
                            this.l();
                        }
                    }
                } else {
                    if (er.b != er.d) {
                        er.d.a();
                    }
                    this.l();
                }
                gp.c = 0L;
                gp.b = false;
                gp.d = false;
                aT = false;
                break;
            }
            case 2: {
                gr.a().a((short)this.i, this.o, (byte)this.j);
                this.l();
                break;
            }
            case 1: {
                this.l();
                break;
            }
            case 3: {
                er.g.a(er.e);
                this.l();
                break;
            }
            case 4: {
                this.k();
                break;
            }
            case 5: {
                cm.l = true;
                cm.z[cm.d][4].c = fx.e;
                cm.z[cm.d][3].c = fx.e;
                bh.a((byte)1, af != 0);
                bh.a((byte)0, af != 0);
                bm.b();
                en.j();
                this.l();
                break;
            }
            case 8: {
                if (cm.S == null) {
                    return;
                }
                if (cy.g.cX.compareTo(cm.S.a) == 0) {
                    this.o();
                    break;
                }
                t t2 = new t("MsgChat menu");
                eo eo2 = new eo(fr.bi, 8, this);
                t2.a(eo2);
                eo eo3 = new eo(fr.gg, 15, this);
                t2.a(eo3);
                er.t.a(t2, 2, fr.dG, false, null);
                break;
            }
            case 9: {
                int n4 = -1;
                if (this.ai[0] < (byte)(fr.hR[0].length - 1)) {
                    n4 = this.ai[0];
                }
                cm.r = new al((byte)n4, this.ai[1], this.ai[2]);
                bm.b();
                this.l();
                break;
            }
            case 10: {
                if (this.k < 0 || this.k >= r) break;
                this.c(this.k);
                break;
            }
            case 11: {
                dz.n();
                this.l();
                break;
            }
            case 15: {
                this.l();
                gr.a().m((byte)n2);
                break;
            }
            case 16: {
                this.l();
                cy.g.ad();
                e.a().c();
                er.d.a();
                cy.g = new cm(0, 0, "unname", 0, 0);
                di.l = false;
                di.m = false;
                break;
            }
            default: {
                this.l();
            }
        }
    }

    public void a(int n2, int n3) {
        er.o();
        er.n();
        cc cc2 = null;
        switch (n2) {
            case -1: {
                this.l();
                break;
            }
            case 6: {
                if (cm.S == null) {
                    return;
                }
                cc2 = (cc)cm.S.b.a(this.k);
                gr.a().b((byte)3, cc2.b);
                break;
            }
            case 7: {
                this.l();
                gr.a().b((byte)4, "");
                break;
            }
            case 8: {
                this.l();
                gr.a().b((byte)5, "");
                break;
            }
            case 9: {
                if (cm.S == null) {
                    return;
                }
                cc2 = (cc)cm.S.b.a(this.k);
                gr.a().a((byte)0, cc2.b);
                break;
            }
            case 2: {
                if (cm.S == null) {
                    return;
                }
                if (this.k < 0 || this.k >= cm.S.b.a()) break;
                cc2 = (cc)cm.S.b.a(this.k);
                er.c(fr.by + cc2.b + "?", new eo(fr.bm, 0, this));
                break;
            }
            case 3: {
                if (cm.S == null) {
                    return;
                }
                if (this.k < 0 || this.k >= cm.S.b.a()) break;
                er.c(fr.bz, new eo(fr.bm, 1, this));
                break;
            }
            case 10: {
                if (this.ae == null) {
                    return;
                }
                er.c(fr.aO + this.ae.u, new eo(fr.aC, 11, this));
                break;
            }
            case 11: {
                if (this.ae == null) {
                    return;
                }
                gr.a().a((short)this.ae.n, (byte)(!this.ae.t ? 1 : 0), (byte)2);
                ek.aU.a(true);
                if (cy.s.c_(9, 0)) break;
                this.l();
                this.l();
                break;
            }
            case 12: {
                if (this.c.length() <= 0) break;
                TemMidlet.openUrl(this.c);
                break;
            }
            case 14: {
                if (cm.S == null) {
                    return;
                }
                cc2 = (cc)cm.S.b.a(this.k);
                er.i.a(cc2.b, "", "", (byte)0, true);
                er.j();
                break;
            }
            case 15: {
                er.i.a(fr.bd, "", "", (byte)0, true);
                er.j();
                break;
            }
            case 16: {
                t t2 = new t("MsgChat vec");
                em em2 = new em(ax.ai, 0, fr.gK, -1, em.ba);
                em2.bM = aL;
                t2.a(em2);
                er.D = new dm();
                er.D.a = 0;
                er.D.a(t2);
                er.D.a(er.b);
            }
        }
    }

    public void a() {
        cy.g.ae();
        this.gS = null;
        this.gT = null;
        this.gU = null;
        this.Q.b();
    }

    public void a(String string, eo eo2, boolean bl2) {
        int n2;
        this.a();
        if (eo2 == null) {
            er.x = null;
        }
        this.p = false;
        this.q = false;
        this.z = 0;
        this.t = er.ae - 30;
        if (this.t > 200) {
            this.t = 200;
        }
        this.Q = new t("MsgChat cmdlist2");
        this.Q.a(eo2);
        if (!bl2) {
            this.Q.a(this.R);
        }
        if (this.t < (n2 = this.Q.a()) * eo.w + (n2 - 1) * 10 + 10) {
            this.t = n2 * eo.w + (n2 - 1) * 10 + 10;
        }
        if (this.t > er.ae) {
            this.t = er.ae;
        }
        this.A = this.aq.b(string, this.t - 20);
        this.u = 15 * this.A.length + ac;
        this.v = er.ag - this.t / 2;
        this.w = er.af - er.ai * 2 - this.u - 5;
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        this.b(0);
    }

    public void a(String string, String string2, boolean bl2) {
        this.a();
        this.c = string2;
        this.p = false;
        this.q = false;
        this.z = 0;
        this.t = er.ae - 30;
        if (this.t > 200) {
            this.t = 200;
        }
        this.Q = new t("MsgChat cmdlist3");
        eo eo2 = new eo(fr.hf, 12, this);
        this.Q.a(eo2);
        this.Q.a(this.R);
        int n2 = this.Q.a();
        if (this.t < n2 * eo.w + (n2 - 1) * 10 + 10) {
            this.t = n2 * eo.w + (n2 - 1) * 10 + 10;
        }
        if (this.t > er.ae) {
            this.t = er.ae;
        }
        this.A = this.aq.b(string, this.t - 20);
        this.u = 15 * this.A.length + ac;
        this.v = er.ag - this.t / 2;
        this.w = er.af - er.ai * 2 - this.u - 5;
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        this.b(0);
    }

    public void a(String string, eo eo2) {
        this.a();
        this.p = true;
        this.q = false;
        this.z = 0;
        this.t = er.ae - 30;
        if (this.t > 200) {
            this.t = 200;
        }
        this.Q = new t("MsgChat cmdList7");
        this.aa = 0;
        if (eo2 != null) {
            this.Q.a(eo2);
            this.aa = eo.x;
        }
        this.A = this.aq.b(string, this.t - 20);
        this.u = 15 * this.A.length + ac + this.aa;
        this.v = er.ag - this.t / 2;
        this.w = er.af - er.ai * 2 - this.u - 5;
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        this.b(0);
    }

    public void a(String string, t t2) {
        this.a();
        if (t2 == null || t2.a() <= 0) {
            er.x = null;
        }
        this.p = false;
        this.q = false;
        this.z = 0;
        this.Q = t2;
        this.t = er.ae - 30;
        if (this.t > 200) {
            this.t = 200;
        }
        int n2 = this.Q.a();
        if (this.t < 2 * eo.w + 10) {
            this.t = 2 * eo.w + 10;
        }
        if (this.t > er.ae) {
            this.t = er.ae;
        }
        int n3 = 0;
        if (this.Q.a() > 2) {
            n3 = eo.x;
        }
        this.A = this.aq.b(string, this.t - 20);
        this.u = 15 * this.A.length + ac + n3;
        this.v = er.ag - this.t / 2;
        this.w = er.af - er.ai * 2 - this.u - 5 + (n2 > 2 ? eo.x + 5 : 0);
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        this.b(0);
    }

    public void a(String string, String string2, int n2, int n3, byte by2) {
        this.a();
        this.ab = 2;
        this.i = n2;
        this.j = n3;
        this.o = by2;
        this.q = true;
        eo eo2 = new eo(fr.aA, 2);
        if (n3 == 1) {
            eo2.a = fr.aB;
            this.Q.a(eo2);
        } else {
            this.Q.a(eo2);
            eo eo3 = new eo(fr.ac, 1);
            if (by2 == 1) {
                this.Q.a(eo3);
            }
        }
        this.b = string2;
        this.e = m.s.a(string2) + 20;
        this.p = false;
        this.z = 1;
        this.as = 1;
        this.t = er.ae / 5 * 4;
        if (this.t > 200) {
            this.t = 200;
        }
        this.A = m.x.b(string, this.t - 20);
        this.u = er.aj * (this.A.length + 1) + ac + 20 + (this.Q.a() > 2 ? eo.x + 5 : 0);
        if (this.u > er.af / 2 + 10) {
            this.u = er.af / 2 + 10;
        }
        this.X.a(0, er.aj * (this.A.length + 1) + 30 - this.u, 0, 0);
        this.v = er.ag - this.t / 2;
        this.w = er.ah - er.ai - this.u / 2;
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        this.b(0);
    }

    public void a(bl bl2) {
        this.a();
        this.ab = 2;
        this.b = bl2.u;
        this.ae = bl2;
        this.q = true;
        this.e = m.s.a(this.b) + 20;
        this.p = false;
        this.z = 1;
        this.as = 2;
        this.t = er.ae / 5 * 4;
        if (this.t > 200) {
            this.t = 200;
        }
        eo eo2 = new eo(fr.az, 3);
        this.Q.a(eo2);
        this.Q.a(this.S);
        this.Q.a(this.R);
        if (!er.I) {
            eo eo3;
            this.gT = eo3 = new eo(fr.al, -1, this);
        }
        this.A = m.x.b(bl2.C, this.t - 20);
        this.u = er.aj * (this.A.length + 1) + ac + 15 + (this.Q.a() > 2 ? eo.x + 5 : 0);
        if (!er.I && this.u > er.af * 6 / 7) {
            this.u = er.af * 6 / 7;
        }
        this.X.a(0, er.aj * (this.A.length + 1) + 45 - this.u + eo.x * this.as, 0, 0);
        this.v = er.ag - this.t / 2;
        this.w = er.ah - this.u / 2;
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        this.b(4);
    }

    public void b() {
        this.a();
        ad = 0;
        this.p = false;
        this.q = true;
        this.z = 2;
        this.Z = er.ai + 5;
        this.t = er.ae / 4 * 3;
        if (this.t > 180) {
            this.t = 180;
        }
        f = cm.S != null ? cm.S.b.a() : 0;
        this.u = this.Z * f + ac - 10 + er.ai;
        eo eo2 = new eo(fr.ar, 4);
        this.T = new eo(fr.dG, 8);
        this.v = er.ag - this.t / 2;
        this.w = er.ah - er.ai - this.u / 2 + (er.I ? er.ai : 0);
        eo eo3 = this.R;
        if (er.I) {
            this.Q.a(this.T);
            this.b(4);
            eo3.a(this.v + this.t - 12, this.w + 10, dh.N, "");
            this.Q.a(eo3);
        } else {
            this.Q.a(this.T);
            this.Q.a(eo2);
            this.b(0);
            this.gT = eo3;
        }
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
    }

    public void c() {
        this.a();
        ad = 0;
        this.p = false;
        this.q = false;
        this.z = 4;
        this.Z = er.ai;
        this.t = er.ae;
        if (this.t > 220) {
            this.t = 220;
        }
        this.u = this.Z * 3 + ac + er.ai - 5;
        if (!er.I) {
            this.u -= eo.x;
        }
        eo eo2 = new eo("Ok", 5);
        this.v = er.ag - this.t / 2;
        this.w = er.ah - er.ai - this.u / 2;
        eo eo3 = this.R;
        if (er.I) {
            eo3.a(this.v + this.t - 12, this.w + 10, dh.N, "");
            this.Q.a(eo3);
            eo2.a(this.v + this.t / 2, this.w + this.u - eo.x + 7 - this.ab, null, eo2.a);
            this.Q.a(eo2);
        } else {
            this.gT = eo3;
            this.gS = eo2;
        }
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
    }

    public void f() {
        this.a();
        ad = 0;
        this.p = false;
        this.q = false;
        this.z = 7;
        this.Z = er.ai;
        this.t = er.ae;
        if (this.t > 220) {
            this.t = 220;
        }
        this.u = this.Z * 3 + ac - 5 + er.ai;
        if (!er.I) {
            this.u -= eo.x;
        }
        eo eo2 = new eo("Ok", 9);
        this.v = er.ag - this.t / 2;
        this.w = er.ah - er.ai - this.u / 2;
        eo eo3 = this.R;
        if (er.I) {
            eo3.a(this.v + this.t - 12, this.w + 10, dh.N, "");
            this.Q.a(eo3);
            eo2.a(this.v + this.t / 2, this.w + this.u - eo.x + 7 - this.ab, null, eo2.a);
            this.Q.a(eo2);
        } else {
            this.gT = eo3;
            this.gS = eo2;
        }
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
    }

    public void g() {
        this.a();
        ad = 0;
        this.p = false;
        this.q = false;
        this.z = 13;
        this.Z = er.ai;
        this.t = er.ae;
        if (this.t > 180) {
            this.t = 180;
        }
        this.u = this.Z * 2 + ac - 5 + er.ai;
        if (!er.I) {
            this.u -= eo.x;
        }
        eo eo2 = new eo("Ok", 11);
        this.v = er.ag - this.t / 2;
        this.w = er.ah - this.u / 2;
        eo eo3 = this.R;
        if (er.I) {
            eo3.a(this.v + this.t - 12, this.w + 10, dh.N, "");
            this.Q.a(eo3);
            eo2.a(this.v + this.t / 2, this.w + this.u - eo.x + 7 - this.ab, null, eo2.a);
            this.Q.a(eo2);
        } else {
            this.gT = eo3;
            this.gS = eo2;
        }
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
    }

    public void a(String string, eo eo2, int n2, int n3, int n4, boolean bl2, int n5) {
        this.a();
        if (eo2 == null) {
            er.x = null;
        }
        this.p = false;
        this.q = false;
        this.z = 5;
        this.t = n5;
        this.U = eo2;
        this.Q = new t("MsgChat cmdlist");
        this.U.a(er.ag, er.af - eo.x / 2, null, this.U.a);
        this.Q.a(this.U);
        this.A = m.x.b(string, this.t - 4);
        this.u = er.aj * this.A.length;
        this.v = n2;
        this.w = n3;
        if (n4 == 5 || n4 == 3 || n4 == 4 || n4 == 6) {
            this.w += this.u;
        }
        if (n4 == 8) {
            this.v -= this.t;
        }
        this.ah = n4;
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
    }

    public void a(String string, eo eo2, boolean bl2, String string2) {
        int n2;
        this.a();
        if (eo2 == null) {
            er.x = null;
        }
        this.d = string2;
        this.p = false;
        this.q = false;
        this.z = 6;
        this.t = er.ae - 30;
        if (this.t > 200) {
            this.t = 200;
        }
        this.Q = new t("MsgChat cmdlist4");
        this.Q.a(eo2);
        if (!bl2) {
            this.Q.a(this.R);
        }
        if (!er.I) {
            eo eo3 = new eo(fr.al, -1, this);
            this.gT = eo2;
        }
        if (this.t < (n2 = this.Q.a()) * eo.w + (n2 - 1) * 10 + 10) {
            this.t = n2 * eo.w + (n2 - 1) * 10 + 10;
        }
        if (this.t > er.ae) {
            this.t = er.ae;
        }
        this.A = m.x.b(string, this.t - 20);
        this.u = er.aj * (this.A.length + 1) + eo.x + 20;
        if (this.u > er.af - er.ai) {
            this.u = er.af - er.ai;
            this.v = er.ag - this.t / 2;
            this.w = er.ah - this.u / 2;
            this.Y = new du(this.v, this.w, this.t, this.u, 0, 0, er.aj * (this.A.length + 1) + eo.x + 20 - this.u);
        } else {
            this.v = er.ag - this.t / 2;
            this.w = er.ah - this.u / 2;
            this.Y = new du(this.v, this.w, this.t, this.u, 0, 0, 0);
        }
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        this.b(er.I ? 4 : 0);
    }

    public void i() {
        this.a();
        ad = 0;
        this.p = false;
        this.q = false;
        this.z = 8;
        this.Z = er.ai;
        this.t = r * 60;
        if (this.t > 220) {
            this.t = 220;
        }
        this.ao = this.t / r;
        this.u = this.Z * 2 + er.ai;
        this.v = er.ag - this.t / 2;
        this.w = er.ah - er.ai - this.u / 2;
        if (er.I) {
            this.R.a(this.v + this.t - 12, this.w + 10, dh.N, "");
            this.Q.a(this.R);
        } else {
            eo eo2;
            this.gS = eo2 = new eo(fr.ab, 10);
            this.gT = this.R;
        }
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
    }

    public void a(String string, short s2) {
        this.a();
        this.p = false;
        this.q = false;
        this.z = 9;
        this.at = s2;
        this.au = er.au;
        this.t = er.ae - 30;
        if (this.t > 200) {
            this.t = 200;
        }
        this.Q = new t("MsgChat cmdlist5");
        this.Q.a(this.R);
        this.A = this.aq.b(string, this.t - 20);
        this.u = 15 * this.A.length + ac + this.aa;
        this.v = er.ag - this.t / 2;
        this.w = er.af - er.ai * 2 - this.u - 5;
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        this.b(0);
    }

    public void a(String string, String string2, bh[] bhArray, bh bh2) {
        el.bN.b();
        this.a();
        this.p = false;
        this.q = false;
        this.d = string;
        this.av = bhArray;
        this.aw = bh2;
        this.ax = 0;
        this.ay = 0;
        this.z = 10;
        this.t = er.ae - 30;
        if (this.t > 240) {
            this.t = 240;
        }
        this.Q = new t("MsgDiaLog cmdList2");
        this.A = this.aq.b(string2, this.t - 20);
        this.u = 15 * this.A.length + ac + 50;
        this.v = er.ag - this.t / 2;
        this.w = er.ah - this.u / 2;
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        this.az = new int[bhArray.length + 1][2];
        int n2 = 0;
        if (bhArray.length > 4) {
            n2 = 30;
        } else if (bhArray.length > 2) {
            n2 = 15;
        }
        for (int i2 = 0; i2 < this.az.length; ++i2) {
            if (i2 == this.az.length - 1) {
                this.az[i2][0] = this.v + this.t / 2;
                this.az[i2][1] = this.w + this.u - er.ai - 35;
                continue;
            }
            this.az[i2][0] = this.v + this.t / 6 + i2 % 2 * (this.t / 3) * 2;
            this.az[i2][1] = this.w + this.u - er.ai - 35 + n2 - i2 / 2 * 30;
            el.a(34, this.az[i2][0], this.az[i2][1]);
        }
    }

    public void a(String string, bh[] bhArray, String string2, byte by2, byte by3) {
        el.bN.b();
        this.a();
        this.p = false;
        this.q = false;
        this.ar = by3;
        this.aE = by2;
        this.d = string;
        this.aA = bhArray;
        this.ax = 0;
        this.ay = 0;
        this.aC = 0;
        this.aD = 0;
        this.z = 11;
        this.t = er.ae - 30;
        if (this.t > 240) {
            this.t = 240;
        }
        this.A = string2 != null ? this.aq.b(string2, this.t - 20) : null;
        this.Q = new t("MsgDiaLog cmdList3");
        this.u = ac + 60;
        if (this.A != null) {
            this.u += this.A.length * er.aj;
        }
        this.v = er.ag - this.t / 2;
        this.w = er.ah - this.u / 2;
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        this.aB = 55;
        if (this.aB * (bhArray.length - 1) > this.t - 30) {
            this.aB = 30;
        }
        int n2 = 0;
        if (bhArray.length % 2 == 0) {
            n2 = this.aB / 2;
        }
        n2 += (bhArray.length - 1) / 2 * this.aB;
        this.az = new int[this.aA.length][2];
        for (int i2 = 0; i2 < this.az.length; ++i2) {
            this.az[i2][0] = this.v + this.t / 2 - n2 + i2 * this.aB;
            this.az[i2][1] = this.w + this.u - er.ai - 45;
        }
    }

    public void j() {
        this.d = fr.gc;
        aI = 0;
        aH = 20;
        this.a();
        this.p = false;
        this.q = false;
        this.z = 12;
        this.t = er.ae - 30;
        if (this.t > 240) {
            this.t = 240;
        }
        aJ = this.t / 4 * 3;
        aK = 16;
        this.Q = new t("MsgDiaLog cmdList4");
        this.A = this.aq.b(fr.gC, this.t - 20);
        this.u = 30 + ac;
        this.v = er.ag - this.t / 2;
        this.w = er.ah - this.u / 2;
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
    }

    public void a(cj cj2, byte by2) {
        if (by2 != -1) {
            aM = by2;
        }
        aL = cj2;
        this.d = cj2.g;
        this.Z = er.aj;
        this.a();
        this.p = false;
        this.q = false;
        this.z = 14;
        this.t = er.ae - 30;
        aK = 8;
        if (this.t > 200) {
            this.t = 200;
        }
        aJ = this.t / 2;
        this.V = new eo(fr.gK, 16, this);
        this.Q = new t("MsgDiaLog cmdList");
        this.Q.a(this.V);
        int n2 = (7 + cj2.k.length) * er.aj + ac + 10;
        if (n2 > er.af - er.ai * 2) {
            this.u = er.af - er.ai * 2;
            this.v = er.ag - this.t / 2;
            this.w = er.ah - this.u / 2;
            this.Y = new du(this.v, this.w, this.t, this.u, 0, 0, n2 - this.u);
        } else {
            this.u = n2;
            this.v = er.ag - this.t / 2;
            this.w = er.ah - this.u / 2;
            this.Y = new du(this.v, this.w, this.t, this.u, 0, 0, 0);
        }
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        if (er.I) {
            this.b(4);
        }
        this.Q.a(this.R);
        if (er.I) {
            this.R.a(this.v + this.t - 12, this.w + 10, dh.N, "");
        } else {
            this.b(0);
        }
    }

    public void b(int n2) {
        this.m = 0;
        if (this.Q.a() > 0) {
            int n3 = this.Q.a();
            if (n3 == 1) {
                this.aP = this.v + this.t / 2;
                this.aQ = 0;
            } else if (n3 == 2) {
                this.aQ = 10;
                this.aP = this.v + this.t / 2 - this.aQ / 2 - eo.w / 2;
            } else {
                this.aQ = 10;
                this.aP = this.v + this.t / 2 - this.aQ / 2 - eo.w / 2;
            }
            for (int i2 = 0; i2 < n3; ++i2) {
                eo eo2 = (eo)this.Q.a(i2);
                eo2.h = false;
                if (n3 == 3 && i2 == 2) {
                    eo2.a(this.v + this.t / 2, this.w + this.u - eo.x - (n3 - 1) / 2 * (eo.x + 5) + 7 - this.ab + i2 / 2 * (eo.x + 5) - (this.q ? 4 : 0) + n2, null, eo2.a);
                } else {
                    eo2.a(this.aP + i2 % 2 * (eo.w + this.aQ), this.w + this.u - eo.x - (n3 - 1) / 2 * (eo.x + 5) + 7 - this.ab + i2 / 2 * (eo.x + 5) - (this.q ? 4 : 0) + n2, null, eo2.a);
                }
                if (i2 != 0) continue;
                eo2.h = true;
            }
        }
    }

    public void b(n n2) {
        int n3;
        er.a(n2);
        switch (this.z) {
            case 0: {
                ez.b(n2, this.v, this.w, this.t, this.u, 12);
                for (n3 = 0; n3 < this.A.length; ++n3) {
                    this.aq.a(n2, this.A[n3], er.ae / 2, this.w + 12 + n3 * 15, 2, true);
                }
                if (!this.p) break;
                W.b(this.h % dz.W.c, er.ag, this.w + 25 + this.A.length * 15, 0, 3, n2);
                break;
            }
            case 1: {
                ez.a(n2, this.v, this.w, this.t, this.u, true, (byte)0);
                if (er.J) {
                    dx.a(n2, er.ag - 32, this.w + 11, 64, 14, 2);
                } else {
                    for (n3 = 0; n3 < 2; ++n3) {
                        n2.a(dx.af[2], 0, 0, 32, 14, 0, er.ag - 32 + n3 * 32, this.w + 11, 0, true);
                    }
                }
                m.s.a(n2, fr.aD, er.ag, this.w + 12, 2, false);
                m.p.a(n2, this.b, this.v + 10, this.w + 27, 0, true);
                n2.a(this.v + 3, this.w + 39, this.t - 6, this.u - 55 - eo.x * this.as);
                n2.e();
                n2.b(this.v + 3, this.w + 39, this.t - 6, this.u - 55 - eo.x * this.as);
                n2.a(0, -this.X.c);
                for (n3 = 0; n3 < this.A.length; ++n3) {
                    m.w.a(n2, this.A[n3], this.v + 11, this.w + 27 + (n3 + 1) * er.aj, 0, true);
                }
                n.a(n2);
                n2.d();
                n2.c();
                if (er.I) break;
                this.l(n2);
                break;
            }
            case 2: {
                int n4;
                this.a(n2, this.v, this.w, this.t, this.u, fr.bd);
                int n5 = this.w + er.ai + 3;
                n3 = 2;
                if (cm.S != null) {
                    if (!er.I || ad > 0) {
                        n2.a(-4873075);
                        n2.c(this.v + 9, n5 - 2 + this.k * this.Z, this.t - 17, this.Z - 1, true);
                    }
                    if (cm.S != null) {
                        for (n4 = 0; n4 < cm.S.b.a(); ++n4) {
                            cc cc2 = (cc)cm.S.b.a(n4);
                            if (cc2.b.compareTo(cm.S.a) == 0) {
                                ez.a(n2, cc2.b + " " + fr.aq + cc2.a, this.v + 11, n5, 0, (byte)7, (byte)0);
                            } else {
                                m.s.a(n2, cc2.b + " " + fr.aq + cc2.a, this.v + 11, n5, 0, true);
                            }
                            if (cc2.b.compareTo(cy.g.cX) == 0) {
                                cc2.g = cy.g.bD;
                                cc2.h = cy.g.bE;
                            }
                            n2.a(0);
                            n2.c(this.v + 11, n5 + 14 - n3, 42, 4, true);
                            n2.a(-8714722);
                            n2.c(this.v + 12, n5 + 15 - n3, 40, 2, true);
                            n2.a(-579511);
                            n2.c(this.v + 12, n5 + 15 - n3, 40 * cc2.g / cc2.h, 2, true);
                            String string = "map";
                            if (dn.l != null && cc2.d < dn.l.length) {
                                string = dn.l[cc2.d];
                            }
                            m.x.a(n2, string + " - " + fr.dj + (cc2.c + 1), this.v + 11, n5 + 20 - n3 * 2, 0, true);
                            n5 += this.Z;
                            if (n4 >= cm.S.b.a() - 1) continue;
                            n2.a(ez.hK[4]);
                            n2.c(this.v + 12, n5 - 3, this.t - 24, 1, true);
                        }
                    }
                } else {
                    m.w.a(n2, fr.bf, this.v + this.t / 2, n5, 2, true);
                }
                super.b(n2);
                break;
            }
            case 4: {
                int n6;
                this.a(n2, this.v, this.w, this.t, this.u, fr.dq);
                int n4 = this.w + this.Z + 11;
                int n7 = this.v + 30 - (er.I ? 10 : 0);
                n2.a(dx.ax[0]);
                for (int i2 = 0; i2 < fr.hy.length; ++i2) {
                    m.x.a(n2, fr.hy[i2], n7, n4, 0, true);
                    n6 = m.w.a(fr.hy[0]);
                    n2.c(n7 + n6, n4 - 3, 35, 18, true);
                    m.x.a(n2, "  " + ag[i2] + "%", n7 + 3 + n6, n4, 0, true);
                    n4 += this.Z;
                }
                m.x.a(n2, fr.hz[af], n7, n4, 0, true);
                if (!er.I) {
                    n2.a(ez.hf, 0, 0, 12, 16, 4, n7 - 4 + er.at % 3, this.w + this.Z + 17 + this.k * this.Z, 10, true);
                }
                er.a(n2);
                this.k(n2);
                break;
            }
            case 5: {
                bf.a(n2, this.v, this.w, this.t, this.u, this.ah, this.A);
                break;
            }
            case 6: {
                this.a(n2, this.v, this.w, this.t, this.u, this.d);
                n2.a(this.v, this.w + er.ai + 2, this.t, this.u - er.ai - eo.x - 8);
                n2.e();
                n2.b(this.v, this.w + er.ai + 2, this.t, this.u - er.ai - eo.x - 8);
                n2.a(0, -this.Y.i);
                for (int i3 = 0; i3 < this.A.length; ++i3) {
                    m.x.a(n2, this.A[i3], this.v + 8, this.w + er.ai + 2 + i3 * er.aj, 0, true);
                }
                n.a(n2);
                n2.d();
                n2.c();
                if (er.I) break;
                this.l(n2);
                break;
            }
            case 7: {
                int n8;
                int n9;
                this.a(n2, this.v, this.w, this.t, this.u, fr.dq);
                int n10 = this.w + this.Z + 11;
                int n6 = this.v + 30 - (er.I ? 10 : 0);
                n2.a(dx.ax[3]);
                for (n9 = 0; n9 < fr.hB.length; ++n9) {
                    m.s.a(n2, fr.hB[n9], n6, n10, 0, true);
                    n8 = m.s.a(fr.hB[n9]);
                    m.x.a(n2, "< " + fr.hR[n9][this.ai[n9]] + " >", n6 + 3 + n8, n10, 0, true);
                    n10 += this.Z;
                }
                if (!er.I) {
                    n2.a(ez.hf, 0, 0, 12, 16, 4, n6 - 4 + er.at % 3, this.w + this.Z + 17 + this.k * this.Z, 10, true);
                }
                er.a(n2);
                this.k(n2);
                break;
            }
            case 8: {
                int n11;
                this.a(n2, this.v, this.w, this.t, this.u, fr.dq);
                int n9 = this.w + er.ai + this.Z;
                int n8 = this.v + this.ao / 2;
                if (!er.I) {
                    n2.a(-1054968);
                    n2.c(n8 - 12 + this.k * this.ao, n9 - 12, 24, 24, true);
                }
                for (n11 = 0; n11 < r; ++n11) {
                    gc gc2 = (gc)en.bd.a(ap[n11][2]);
                    gc2.a(n2, n8, n9, 3);
                    if (ap[n11][1] == 0) {
                        n2.a(ez.hh, 0, 0, 20, 20, 0, n8, n9, 3, true);
                    }
                    n8 += this.ao;
                }
                er.a(n2);
                this.k(n2);
                break;
            }
            case 9: {
                int n11;
                ez.b(n2, this.v, this.w, this.t, this.u, 12);
                for (n11 = 0; n11 < this.A.length; ++n11) {
                    if (n11 == this.A.length - 1) {
                        this.aq.a(n2, this.A[n11] + " " + (this.at > 0 ? this.at + "" : "") + "'.", er.ae / 2, this.w + 12 + n11 * 15, 2, true);
                        continue;
                    }
                    this.aq.a(n2, this.A[n11], er.ae / 2, this.w + 12 + n11 * 15, 2, true);
                }
                break;
            }
            case 10: {
                int n11;
                this.a(n2, this.v, this.w, this.t, this.u, this.d);
                if (this.ax < 2) {
                    for (n11 = 0; n11 < this.az.length; ++n11) {
                        n2.a(ez.hk, this.az[n11][0], this.az[n11][1], 3, true);
                    }
                    if (this.ax == 0) {
                        for (n11 = 0; n11 < this.av.length; ++n11) {
                            if (this.ay < 4 || this.av[n11] == null) continue;
                            this.av[n11].a(n2, this.az[n11][0], this.az[n11][1], 21, 1, 0);
                        }
                    }
                } else if (this.ax == 2) {
                    for (n11 = 0; n11 < this.A.length; ++n11) {
                        m.x.a(n2, this.A[n11], this.v + 8, this.w + er.ai + 2 + n11 * er.aj, 0, true);
                    }
                    n11 = this.az.length - 1;
                    if (this.aw != null) {
                        this.aw.a(n2, this.az[n11][0], this.az[n11][1], 21, 1, 0);
                    }
                    n2.a(ez.hk, this.az[n11][0], this.az[n11][1], 3, true);
                }
                for (n11 = 0; n11 < el.bN.a(); ++n11) {
                    ae ae2 = (ae)el.bN.a(n11);
                    ae2.a(n2);
                }
                break;
            }
            case 11: {
                int n11;
                this.a(n2, this.v, this.w, this.t, this.u, this.d);
                if (this.A != null) {
                    for (n11 = 0; n11 < this.A.length; ++n11) {
                        m.x.a(n2, this.A[n11], this.v + 8, this.w + er.ai + 2 + n11 * er.aj, 0, true);
                    }
                }
                for (n11 = 0; n11 < this.az.length; ++n11) {
                    if (this.aC != -1 && n11 > this.aC) continue;
                    n2.a(ez.hk, this.az[n11][0], this.az[n11][1], 3, true);
                }
                for (n11 = 0; n11 < this.aA.length; ++n11) {
                    if (this.aA[n11].y == 0) continue;
                    this.aA[n11].a(n2, this.az[n11][0], this.az[n11][1], 21, 1, 0);
                    if (this.ar == 0) {
                        if (this.aA[n11].u != 3) continue;
                        dx.c(this.aA[n11].U).a(n2, this.aA[n11].g, this.az[n11][0], this.az[n11][1] + 14, 2, true);
                        continue;
                    }
                    if (n11 != 1) continue;
                    dx.c(this.aA[n11].U).a(n2, this.aA[n11].g, this.az[n11][0], this.az[n11][1] + 14, 2, true);
                }
                for (n11 = 0; n11 < el.bN.a(); ++n11) {
                    ae ae3 = (ae)el.bN.a(n11);
                    ae3.a(n2);
                }
                break;
            }
            case 12: {
                int n11;
                this.a(n2, this.v, this.w, this.t, this.u, this.d);
                for (n11 = 0; n11 < this.A.length; ++n11) {
                    m.x.a(n2, this.A[n11], this.v + 8, this.w + er.ai + 4 + n11 * er.aj, 0, true);
                }
                n11 = this.v + this.t / 2 - aJ / 2;
                int n12 = aK - 10;
                int n5 = this.w + this.u - n12 - 25;
                int n13 = n5 - 5;
                n2.a(2698542);
                n2.c(n11 - 4, n13 + 15, aJ + 2, n12, true);
                n2.c(n11 - 4 + 1, n13 + 14, aJ, 1, true);
                n2.c(n11 - 4 + 1, n13 + 15 + n12, aJ, 1, true);
                n2.a(0x2E3233);
                n2.c(n11 - 4 + 1, n13 + 15, aJ, n12, true);
                int n14 = 0;
                if (aH > 0 && aI > 0) {
                    n14 = aI * aJ / aH;
                    if (n14 <= 0) {
                        n14 = 1;
                    } else if (n14 > aJ) {
                        n14 = aJ;
                    }
                    n2.a(-6437568);
                    n2.c(n11 - 4 + 1, n13 + 15, n14, n12, true);
                }
                int n15 = aI * 100 / aH;
                m.s.a(n2, n15 + "%", this.v + this.t / 2, n13, 2, true);
                break;
            }
            case 13: {
                int n16;
                int n17;
                this.a(n2, this.v, this.w, this.t, this.u, fr.gG);
                int n18 = this.w + this.Z + 11;
                int n19 = this.v + 30 - (er.I ? 10 : 0);
                n2.a(dx.ax[3]);
                for (n17 = 0; n17 < fr.hE.length; ++n17) {
                    m.s.a(n2, fr.hE[n17], n19, n18, 0, true);
                    n16 = m.s.a(fr.hE[n17]);
                    m.x.a(n2, "< " + (aj[n17] == 0 ? fr.db : fr.dc) + " >", n19 + 3 + n16, n18, 0, true);
                    n18 += this.Z;
                }
                if (!er.I) {
                    n2.a(ez.hf, 0, 0, 12, 16, 4, n19 - 4 + er.at % 3, this.w + this.Z + 17 + this.k * this.Z, 10, true);
                }
                er.a(n2);
                this.k(n2);
                break;
            }
            case 14: {
                int n20;
                if (aL == null) {
                    return;
                }
                this.a(n2, this.v, this.w, this.t, this.u, this.d);
                int n17 = this.w + this.Z * 2;
                int n16 = this.v + 10;
                n2.a(this.v, this.w + er.ai + 2, this.t, this.u - er.ai - eo.x - 8);
                n2.e();
                n2.b(this.v, this.w + er.ai + 2, this.t, this.u - er.ai - eo.x - 8);
                n2.a(0, -this.Y.i);
                aL.a(n2, n16 + dx.aa / 2, n17 + dx.aa / 2 + dx.aa / 4, dx.aa, dx.aa / 2, 0, 1);
                m.x.a(n2, fr.ai + dz.aL.ac + " + " + dz.aL.aE / 10 + "," + dz.aL.aE % 10 + "%", n16 + 40, n17, 0, true);
                int n21 = dz.aL.aF / 24;
                int n22 = dz.aL.aF % 24;
                m.x.a(n2, fr.gI + n21 + "d " + n22 + "h", n16 + 40, n17 += er.aj, 0, true);
                dx.b(ax.e[dz.aL.aO.a]).a(n2, ax.d[dz.aL.aO.a] + ": " + dz.aL.aO.b + "-" + dz.aL.aO.c, n16 + 40, n17 += er.aj, 0, true);
                m.x.a(n2, fr.gK, n16 + 8, n17 += this.Z, 0, true);
                this.a(n2, dz.aL.aH, n16 + 65, n17 + 1, dz.aL.aI);
                n17 += this.Z;
                for (n20 = 0; n20 < fr.hG.length; ++n20) {
                    m.x.a(n2, fr.hG[n20], n16 + 8, n17, 0, true);
                    this.a(n2, dz.aL.aP[n20], n16 + 65, n17 + 1, dz.aL.aN);
                    n17 += this.Z;
                }
                for (n20 = 0; n20 < dz.aL.j.length; ++n20) {
                    if (dz.aL.j[n20].a <= 6) continue;
                    String string = ax.d[dz.aL.j[n20].a] + ": " + ax.a((int)ax.f[dz.aL.j[n20].a], dz.aL.j[n20].b);
                    dx.b(ax.e[dz.aL.j[n20].a]).a(n2, string, n16 + 8, n17, 0, true);
                    n17 += this.Z;
                }
                n.a(n2);
                n2.d();
                n2.c();
                er.a(n2);
                this.k(n2);
            }
        }
        er.a(n2);
        if (this.Q != null) {
            for (n3 = 0; n3 < this.Q.a(); ++n3) {
                eo eo2 = (eo)this.Q.a(n3);
                eo2.a(n2, eo2.r, eo2.s);
            }
        }
    }

    public void a(n n2, int n3, int n4, int n5, int n6) {
        n2.a(-14078674);
        n2.c(n4 - 4, n5 + 1, aJ + 2, aK, true);
        n2.c(n4 - 4 + 1, n5, aJ, 1, true);
        n2.c(n4 - 4 + 1, n5 + 1 + aK, aJ, 1, true);
        n2.a(-13749709);
        n2.c(n4 - 4 + 1, n5 + 1, aJ, aK, true);
        int n7 = 0;
        if (n3 * 100 / n6 > 0) {
            n7 = n3 * 100 / n6 * aJ / 100;
            if (n7 <= 0) {
                n7 = 1;
            } else if (n7 > aJ) {
                n7 = aJ;
            }
            n2.a(-6437568);
            n2.c(n4 - 4 + 1, n5 + 1, n7, aK, true);
        }
        m.s.a(n2, n3 + "", n4 + aJ / 2, n5, 2, true);
    }

    public void h() {
        Object object;
        if (this.p) {
            ++this.h;
            if (this.h > 1200) {
                if (e.a().b() && er.b != er.d && er.b != er.f) {
                    er.a(fr.cA);
                } else {
                    object = new t("MsgDiaLog vec");
                    if (di.k && er.b != er.d) {
                        ((t)object).a(new eo(fr.dt, 0));
                    }
                    ((t)object).a(new eo(fr.co, 6));
                    er.a(fr.cO, (t)object);
                    gp.b = true;
                    gp.c = s.a() + 30000L;
                }
            }
        }
        if (this.z == 6 || this.z == 14) {
            this.Y.d();
        }
        if (this.z == 6) {
            cm.fQ = 1;
        }
        if (gp.b && gp.c - s.a() <= 0L) {
            this.m();
        }
        this.a_();
        this.b_();
        if (this.z == 2) {
            if (cm.S != null) {
                if (cm.S.b.a() != f || f == -1) {
                    f = cm.S.b.a();
                    this.u = this.Z * f + ac - 10 + er.ai;
                    this.w = er.ah - er.ai - this.u / 2 + (er.I ? er.ai : 0);
                    this.y = (this.u - 6) / 32;
                    this.Q.b();
                    object = new eo(fr.ar, 4);
                    this.T = new eo(fr.bi, 8);
                    if (cy.g.cX.compareTo(cm.S.a) == 0) {
                        this.T.a = fr.dG;
                    }
                    eo eo2 = this.R;
                    if (er.I) {
                        this.Q.a(this.T);
                        this.b(4);
                        eo2.a(this.v + this.t - 12, this.w + 10, dh.N, "");
                        this.Q.a(eo2);
                    } else {
                        this.Q.a(this.T);
                        this.Q.a(object);
                        this.b(4);
                        this.gT = eo2;
                    }
                }
                if (ad > 0) {
                    --ad;
                }
            } else {
                this.Q.b();
                object = this.R;
                if (er.I) {
                    ((eo)object).a(this.v + this.t - 6, this.w + 4, dh.N, "");
                    this.Q.a(object);
                } else {
                    this.gT = object;
                }
            }
        } else if (this.z == 3 || this.z == 6 || this.z == 14) {
            this.X.a();
        } else if (this.z == 9) {
            if ((er.au - this.au) / 1000L > 1L) {
                this.au += 1000L;
                this.at = (short)(this.at - 1);
                if (this.at <= 0) {
                    this.R.a();
                }
            }
        } else if (this.z == 10) {
            ++this.ay;
            if (this.ax == 0) {
                if (this.ay == 30) {
                    this.ay = 0;
                    this.ax = 1;
                }
            } else if (this.ax == 1) {
                if (this.ay == 1) {
                    r.b(29, r.b);
                    for (int i2 = 0; i2 < this.az.length - 1; ++i2) {
                        el.a(41, this.az[i2][0], this.az[i2][1], this.az[this.az.length - 1][0], this.az[this.az.length - 1][1], 1);
                    }
                }
                if (this.ay >= 16) {
                    r.b(26, r.b);
                    this.ax = 2;
                    this.ay = 0;
                    this.Q.a(this.R);
                    this.b(0);
                    el.a(33, this.az[this.az.length - 1][0], this.az[this.az.length - 1][1]);
                    el.a(34, this.az[this.az.length - 1][0], this.az[this.az.length - 1][1]);
                }
            } else if (this.ax == 2) {
                // empty if block
            }
            for (int i3 = 0; i3 < el.bN.a(); ++i3) {
                ae ae2 = (ae)el.bN.a(i3);
                ae2.d();
                if (!ae2.dt) continue;
                el.bN.d(ae2);
            }
        } else if (this.z == 11) {
            ++this.ay;
            if (this.ax == 0) {
                if (this.aC >= 0 && this.ay % 5 == 1) {
                    el.a(34, this.az[this.aC][0], this.az[this.aC][1]);
                    this.aC = this.aC < this.aA.length - 1 ? ++this.aC : -1;
                }
                if (this.ay > 5 && this.ay % 5 == 1) {
                    if (this.aE == 0) {
                        el.a(33, this.az[this.aD][0], this.az[this.aD][1]);
                    }
                    this.aA[this.aD].y = 1;
                    if (this.aD < this.aA.length - 1) {
                        ++this.aD;
                        r.b(29, r.b);
                    } else {
                        r.b(29, r.b);
                        this.aD = -1;
                        this.aC = -1;
                        this.ay = 0;
                        this.ax = 1;
                        this.Q.a(this.R);
                        this.b(0);
                    }
                }
            }
            for (int i4 = 0; i4 < el.bN.a(); ++i4) {
                ae ae3 = (ae)el.bN.a(i4);
                ae3.d();
                if (!ae3.dt) continue;
                el.bN.d(ae3);
            }
        } else if (this.z == 12) {
            if (e.a().b()) {
                if (aI >= aH && er.at % 40 == 20) {
                    er.a(fr.gD);
                }
            } else {
                er.b(fr.cO, new eo(fr.co, -1));
            }
        }
    }

    public void a_() {
        if (this.z == 1) {
            this.X.a();
            if (er.ax[2]) {
                this.X.e -= er.aj;
                if (this.X.e < 0) {
                    this.X.e = 0;
                }
                er.g(2);
            } else if (er.ax[8]) {
                this.X.e += er.aj;
                if (this.X.e > this.X.g) {
                    this.X.e = this.X.g;
                }
                er.g(8);
            }
        } else if (this.z == 2) {
            if (cm.S != null) {
                if (er.ax[2]) {
                    --this.k;
                    er.g(2);
                } else if (er.ax[8]) {
                    ++this.k;
                    er.g(8);
                }
                this.k = this.a(this.k, cm.S.b.a() - 1, true);
            } else {
                this.gS = null;
            }
        } else if (this.z == 6 || this.z == 14) {
            if (er.ax[2]) {
                this.Y.h -= er.aj;
                er.g(2);
            } else if (er.ax[8]) {
                this.Y.h += er.aj;
                er.g(8);
            }
            if (this.Y.h > this.Y.l) {
                this.Y.h = this.Y.l;
            }
            if (this.Y.h < 0) {
                this.Y.h = 0;
            }
        } else if (this.z == 4) {
            if (er.ax[2]) {
                --this.k;
                er.g(2);
            } else if (er.ax[8]) {
                ++this.k;
                er.g(8);
            }
            this.k = this.a(this.k, 2, true);
            if (er.ax[4]) {
                switch (this.k) {
                    case 0: {
                        if (ag[0] <= 10) break;
                        ag[0] = ag[0] - 10;
                        break;
                    }
                    case 1: {
                        if (ag[1] <= 10) break;
                        ag[1] = ag[1] - 10;
                        break;
                    }
                    case 2: {
                        if (af != 1) break;
                        af = 0;
                    }
                }
                er.g(4);
            } else if (er.ax[6]) {
                switch (this.k) {
                    case 0: {
                        if (ag[0] >= 90) break;
                        ag[0] = ag[0] + 10;
                        break;
                    }
                    case 1: {
                        if (ag[1] >= 90) break;
                        ag[1] = ag[1] + 10;
                        break;
                    }
                    case 2: {
                        if (af != 0) break;
                        af = 1;
                    }
                }
                er.g(6);
            }
        } else if (this.z == 7) {
            if (er.ax[2]) {
                --this.k;
                er.g(2);
            } else if (er.ax[8]) {
                ++this.k;
                er.g(8);
            }
            this.k = this.a(this.k, 2, true);
            if (er.ax[4]) {
                if (this.ai[this.k] == 0) {
                    this.ai[this.k] = (byte)(fr.hR[this.k].length - 1);
                } else {
                    int n2 = this.k;
                    this.ai[n2] = (byte)(this.ai[n2] - 1);
                }
                er.g(4);
            } else if (er.ax[6]) {
                if (this.ai[this.k] == (byte)(fr.hR[this.k].length - 1)) {
                    this.ai[this.k] = 0;
                } else {
                    int n3 = this.k;
                    this.ai[n3] = (byte)(this.ai[n3] + 1);
                }
                er.g(6);
            }
        } else if (this.z == 13) {
            if (er.ax[2]) {
                --this.k;
                er.g(2);
            } else if (er.ax[8]) {
                ++this.k;
                er.g(8);
            }
            this.k = this.a(this.k, 1, true);
            if (er.ax[4]) {
                if (this.ai[this.k] == 0) {
                    this.ai[this.k] = 1;
                } else {
                    int n4 = this.k;
                    this.ai[n4] = (byte)(this.ai[n4] - 1);
                }
                er.g(4);
            } else if (er.ax[6]) {
                if (this.ai[this.k] == 1) {
                    this.ai[this.k] = 0;
                } else {
                    int n5 = this.k;
                    this.ai[n5] = (byte)(this.ai[n5] + 1);
                }
                er.g(6);
            }
        } else if (this.z == 8) {
            if (er.ax[4]) {
                --this.k;
                er.g(4);
            } else if (er.ax[6]) {
                ++this.k;
                er.g(6);
            }
            this.k = this.a(this.k, r - 1, true);
        }
        if (this.Q != null) {
            int n6 = this.Q.a();
            if (!er.I && n6 > 0) {
                eo eo2;
                int n7 = this.m--;
                if (er.ax[4]) {
                    er.g(4);
                } else if (er.ax[6]) {
                    ++this.m;
                    er.g(6);
                }
                this.m = this.a(this.m, n6 - 1, false);
                if (this.j == 2 && (eo2 = (eo)this.Q.a(this.m)) == this.R) {
                    this.m = 0;
                }
                if (n7 != this.m) {
                    for (int i2 = 0; i2 < n6; ++i2) {
                        eo eo3 = (eo)this.Q.a(i2);
                        eo3.h = i2 == this.m;
                    }
                }
            }
        }
        if (er.ax[5]) {
            er.g(5);
            if (this.Q != null && this.m < this.Q.a()) {
                ((eo)this.Q.a(this.m)).a();
            }
        }
        super.a_();
    }

    public void b_() {
        int n2;
        int n3;
        if (this.z == 2) {
            if (cm.S != null && er.b(this.v, this.w + er.ai, this.t, this.u - er.ai) && (n3 = (er.aq - (this.w + er.ai)) / this.Z) >= 0 && n3 <= cm.S.b.a() - 1) {
                r.b(42, r.b);
                this.k = n3;
                this.k = this.a(this.k, cm.S.b.a() - 1, false);
                ad = 3;
                this.k();
                er.aa = false;
            }
        } else if (this.z == 4) {
            n3 = this.w + this.Z + 11;
            n2 = this.v + 30 - (er.I ? 10 : 0) + m.w.a(fr.hy[0]);
            if (er.b(n2, n3 - 5, 40, 20)) {
                r.b(42, r.b);
                ag[0] = ag[0] < 90 ? ag[0] + 10 : 10;
                er.aa = false;
            } else if (er.b(n2, n3 + this.Z - 5, 40, 20)) {
                r.b(42, r.b);
                ag[1] = ag[1] < 90 ? ag[1] + 10 : 10;
                er.aa = false;
            } else if (er.b(this.v + 30 - (er.I ? 10 : 0), n3 + this.Z * 2, 120, 20)) {
                r.b(42, r.b);
                af = af == 0 ? 1 : 0;
                er.aa = false;
            }
        } else if (this.z == 7) {
            n2 = this.v;
            n3 = this.w + this.Z + 11;
            if (er.b(n2, n3 - 4, this.t, 20)) {
                r.b(42, r.b);
                this.ai[0] = this.ai[0] == (byte)(fr.hR[0].length - 1) ? (byte)0 : (byte)(this.ai[0] + 1);
                er.aa = false;
            } else if (er.b(n2, n3 + this.Z - 4, this.t, 20)) {
                r.b(42, r.b);
                this.ai[1] = this.ai[1] == (byte)(fr.hR[1].length - 1) ? (byte)0 : (byte)(this.ai[1] + 1);
                er.aa = false;
            } else if (er.b(n2, n3 + this.Z * 2, this.t, 20)) {
                r.b(42, r.b);
                this.ai[2] = this.ai[2] == (byte)(fr.hR[2].length - 1) ? (byte)0 : (byte)(this.ai[2] + 1);
                er.aa = false;
            }
        } else if (this.z == 13) {
            n2 = this.v;
            n3 = this.w + this.Z + 11;
            if (er.b(n2, n3 - 4, this.t, 20)) {
                r.b(42, r.b);
                dz.aj[0] = aj[0] == 1 ? (byte)0 : (byte)(aj[0] + 1);
                er.aa = false;
            } else if (er.b(n2, n3 + this.Z - 4, this.t, 20)) {
                r.b(42, r.b);
                dz.aj[1] = aj[1] == 1 ? (byte)0 : (byte)(aj[1] + 1);
                er.aa = false;
            }
        } else if (this.z == 6 || this.z == 14) {
            this.Y.b();
        } else if (this.z == 8) {
            n3 = this.w + er.ai + this.Z;
            n2 = this.v + this.ao / 2;
            for (int i2 = 0; i2 < r; ++i2) {
                if (!er.b(n2 + i2 * this.ao - 20, n3 - 20, 40, 40)) continue;
                r.b(42, r.b);
                er.aa = false;
                this.c(i2);
                break;
            }
        } else if (this.z == 5 && er.b(0, 0, er.ae, er.af)) {
            this.U.a();
            er.aa = false;
        }
        if (this.Q != null) {
            for (n3 = 0; n3 < this.Q.a(); ++n3) {
                eo eo2 = (eo)this.Q.a(n3);
                eo2.c();
            }
        }
    }

    public void k() {
        if (cm.S == null) {
            return;
        }
        cc cc2 = (cc)cm.S.b.a(this.k);
        if (cc2.b.compareTo(cy.g.cX) == 0) {
            return;
        }
        t t2 = new t("MsgDiaLog menu");
        eo eo2 = new eo(fr.bk, 9, this);
        t2.a(eo2);
        eo eo3 = new eo(fr.ci, 14, this);
        t2.a(eo3);
        if (cy.g.cX.compareTo(cm.S.a) == 0) {
            String string = cc2.b;
            if (string.length() > 8) {
                string = string.substring(0, 7) + "...";
            }
            eo eo4 = new eo(fr.bF + string + " " + fr.bi, 6, this);
            t2.a(eo4);
        }
        er.t.a(t2, 2, cc2.b, false, null);
    }

    private void o() {
        eo eo2;
        Object object;
        if (cm.S == null) {
            return;
        }
        cc cc2 = (cc)cm.S.b.a(this.k);
        t t2 = new t("MsgChat menu2");
        if (cc2.b.compareTo(cy.g.cX) != 0) {
            object = cc2.b;
            if (((String)object).length() > 8) {
                object = ((String)object).substring(0, 7) + "...";
            }
            eo2 = new eo(fr.bF + " " + (String)object + " " + fr.bi, 6, this);
            t2.a(eo2);
        }
        object = new eo(fr.bi, 8, this);
        t2.a(object);
        eo2 = new eo(fr.bj, 7, this);
        t2.a(eo2);
        eo eo3 = new eo(fr.gg, 15, this);
        t2.a(eo3);
        er.t.a(t2, 2, fr.dG, false, null);
    }

    public void l() {
        if (er.x != null) {
            er.x = null;
        } else {
            er.y = null;
        }
    }

    public void c(int n2) {
        if (ap[n2][1] == 0) {
            if (cm.N[ap[n2][0]] > 0) {
                dz.ap[n2][1] = 1;
                cm.q = 1;
            } else {
                er.a(fr.bE);
            }
        } else {
            dz.ap[n2][1] = 0;
            cm.q = 0;
            for (int i2 = 0; i2 < ap.length; ++i2) {
                if (ap[i2][1] != 1) continue;
                cm.q = 1;
                break;
            }
        }
        bm.b();
    }

    public void m() {
        gp.b = true;
        gp.c = s.a() + 30000L;
        if (er.b.u()) {
            if (di.k) {
                er.d.a();
                byte[] byArray = fa.a("user_pass");
                if (byArray != null) {
                    try {
                        dd.m();
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                    er.r();
                    gr.a().a(dd.m.l(), dd.n.l(), es.a, "0", "0", "0", di.j, ge.L);
                    aT = true;
                    cy.g.aI();
                    if (dn.l == null || ek.bg == null) {
                        gr.a().i((byte)61);
                    }
                    this.l();
                } else {
                    er.d.a();
                    this.l();
                }
            }
        } else {
            byte[] byArray = fa.a("user_pass");
            if (byArray != null) {
                try {
                    dd.m();
                }
                catch (Exception exception) {
                    // empty catch block
                }
                er.r();
                gr.a().a(dd.m.l(), dd.n.l(), es.a, "0", "0", "0", di.j, ge.L);
                aT = true;
                cy.g.aI();
                if (dn.l == null || ek.bg == null) {
                    gr.a().i((byte)61);
                }
                this.l();
            } else {
                er.d.a();
                this.l();
            }
        }
        er.a(fr.cp, new eo(fr.ac, 7));
        er.V = s.a();
    }

    public static void n() {
        if (aj != null) {
            r.f = aj[0] == 0;
            boolean bl2 = r.g = aj[1] == 0;
            if (!r.f) {
                r.b();
            } else if (dd.y == 0) {
                r.a(0, r.c, true);
            } else {
                r.a(1, r.c, true);
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeByte(aj[0]);
                dataOutputStream.writeByte(aj[1]);
                fa.a("isVolume", byteArrayOutputStream.toByteArray());
                dataOutputStream.close();
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    static {
        r = 0;
        ac = 52;
        ad = 0;
        af = 0;
        ag = new int[]{50, 50};
        aj = null;
        ak = new t("MsgDiaLog vecListEvent");
        aM = 0;
        aT = false;
    }
}

