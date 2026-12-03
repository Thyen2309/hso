/*
 * Decompiled with CFR 0.152.
 */
import com.silverknight.TemMidlet;

public class fn
extends ez {
    public boolean a;
    public t b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public static int k;
    public static int l;
    public static int m;
    public static int n;
    public static int o;
    public static int p;
    int q;
    int r;
    String s = "";
    String[] t;
    public eb u;
    public static boolean v;
    public static boolean w;
    public static boolean x;
    public static boolean y;
    public static byte z;
    public static final byte A = 0;
    public static final byte B = 1;
    public static final byte C = 2;
    t D;
    public static bj E;
    int F;
    int G;
    public static int H;
    byte I;
    byte J = 0;
    int K;
    int L;
    boolean M;
    public boolean N = false;
    int O;
    boolean P = false;
    eo Q;
    eo R;
    public eo S;
    int T;
    int U;
    public int V;
    int W = 0;
    boolean X = false;
    private int aa;
    private int ab;
    private int[] ac = new int[3];
    private boolean ad;
    private boolean ae;
    private int af;
    private int ag;
    int Y;
    int Z;

    public void a(t t2, int n2, String string, boolean bl2, t t3) {
        y = false;
        this.N = false;
        this.af = 0;
        this.u = null;
        this.gT = null;
        z = 0;
        w = bl2;
        this.D = t3;
        this.d = 0;
        if (w && (this.D == null || this.D.a() == 0)) {
            return;
        }
        this.s = string;
        v = false;
        this.M = false;
        this.c = 0;
        this.q = n2;
        if (t2 == null || t2.a() == 0) {
            return;
        }
        this.b = t2;
        this.a = true;
        if (n2 == -1) {
            this.b.a(new eo(fr.ac, 1, this));
            this.j = 0;
            this.g = 60;
            this.h = 60;
            for (int i2 = 0; i2 < t2.a(); ++i2) {
                eo eo2 = (eo)t2.a(i2);
                int n3 = m.y.a(eo2.a);
                if (n3 <= this.g - 8) continue;
                eo2.c = m.q.b(eo2.a, this.g - 8);
            }
            this.V = t2.a() * this.g - 1;
            if (this.V > er.ae - 2) {
                this.V = er.ae - 2;
            }
            this.e = er.ag - this.V / 2;
            if (this.e < 1) {
                this.e = 1;
            }
            this.f = er.af - this.h - (er.ai + 1);
            if (er.I) {
                this.f -= 3;
            }
            this.f += 27;
            this.i = this.f;
            o = this.b.a() * this.g - er.ae;
            if (o < 0) {
                o = 0;
            }
            k = 0;
            l = 0;
            p = 50;
        } else {
            if (w) {
                E = (bj)this.D.a(0);
            }
            this.g = er.ai;
            if (er.I) {
                this.g = 32;
            }
            this.r = er.af / 4 * 3 / this.g - (bl2 ? 2 : 1);
            if (er.I) {
                ++this.r;
            }
            this.V = er.ae / 3;
            if (this.V < m.s.a(string) + 30) {
                this.V = m.s.a(string) + 30;
            }
            this.j = er.ai;
            if (bl2) {
                this.j += this.g;
            }
            int n4 = 120;
            int n5 = 30;
            if (bl2) {
                n5 = 50;
            }
            for (int i3 = 0; i3 < t2.a(); ++i3) {
                eo eo3 = (eo)t2.a(i3);
                int n6 = m.s.a(eo3.a) + n5;
                if (n6 <= n4) continue;
                n4 = n6;
            }
            if (this.V < n4) {
                this.V = n4;
            }
            if (this.V > er.ae) {
                this.V = er.ae;
            }
            k = 0;
            l = 0;
            eo eo4 = null;
            eo4 = er.I ? new eo(fr.ac, 1, this) : new eo(fr.al, 1, this);
            if (t2.a() > this.r) {
                this.h = this.r * this.g + 8;
                o = (t2.a() - this.r) * this.g;
            } else {
                this.h = t2.a() * this.g + 8;
                o = 0;
            }
            this.f();
            this.i = this.f;
            if (eo4 != null) {
                if (er.I) {
                    eo4.a(this.e + this.V - 11, this.f - this.j + er.ai / 2 - 2, dh.N, "");
                }
                this.gT = eo4;
            }
        }
        if (er.I) {
            this.c = -1;
        }
        y = true;
        this.b();
    }

    public void b(t t2, int n2, String string, boolean bl2, t t3) {
        this.N = true;
        y = false;
        this.af = 0;
        this.u = null;
        this.gT = null;
        z = 0;
        w = bl2;
        this.D = t3;
        this.d = 0;
        if (w && (this.D == null || this.D.a() == 0)) {
            return;
        }
        this.s = string;
        v = false;
        this.M = false;
        this.c = 0;
        this.q = n2;
        if (t2 == null || t2.a() == 0) {
            return;
        }
        this.b = t2;
        this.a = true;
        if (n2 == -1) {
            this.b.a(new eo(fr.ac, 1, this));
            this.j = 0;
            this.g = 60;
            this.h = 60;
            for (int i2 = 0; i2 < t2.a(); ++i2) {
                eo eo2 = (eo)t2.a(i2);
                int n3 = m.y.a(eo2.a);
                if (n3 <= this.g - 8) continue;
                eo2.c = m.q.b(eo2.a, this.g - 8);
            }
            this.V = t2.a() * this.g - 1;
            if (this.V > er.ae - 2) {
                this.V = er.ae - 2;
            }
            this.e = er.ag - this.V / 2;
            if (this.e < 1) {
                this.e = 1;
            }
            this.f = er.af - this.h - (er.ai + 1);
            if (er.I) {
                this.f -= 3;
            }
            this.f += 27;
            this.i = this.f;
            o = this.b.a() * this.g - er.ae;
            if (o < 0) {
                o = 0;
            }
            k = 0;
            l = 0;
            p = 50;
        } else {
            if (w) {
                E = (bj)this.D.a(0);
            }
            this.g = er.ai;
            if (er.I) {
                this.g = 32;
            }
            this.r = er.af / 4 * 3 / this.g - (bl2 ? 2 : 1);
            if (er.I) {
                ++this.r;
            }
            this.V = er.ae / 3;
            if (this.V < m.s.a(string) + 30) {
                this.V = m.s.a(string) + 30;
            }
            this.j = er.ai;
            if (bl2) {
                this.j += this.g;
            }
            int n4 = 120;
            int n5 = 30;
            if (bl2) {
                n5 = 50;
            }
            for (int i3 = 0; i3 < t2.a(); ++i3) {
                eo eo3 = (eo)t2.a(i3);
                int n6 = m.s.a(eo3.a) + n5;
                if (n6 <= n4) continue;
                n4 = n6;
            }
            if (this.V < n4) {
                this.V = n4;
            }
            if (this.V > er.ae) {
                this.V = er.ae;
            }
            k = 0;
            l = 0;
            eo eo4 = null;
            eo4 = er.I ? new eo(fr.ac, 1, this) : new eo(fr.al, 1, this);
            if (t2.a() > this.r) {
                this.h = this.r * this.g + 8;
                o = (t2.a() - this.r) * this.g;
            } else {
                this.h = t2.a() * this.g + 8;
                o = 0;
            }
            this.f();
            this.i = this.f;
            if (eo4 != null) {
                if (er.I) {
                    eo4.a(this.e + this.V - 11, this.f - this.j + er.ai / 2 - 2, dh.N, "");
                }
                this.gT = eo4;
            }
        }
        if (er.I) {
            this.c = -1;
        }
        y = true;
        this.b();
    }

    public void c(t t2, int n2, String string, boolean bl2, t t3) {
        y = false;
        this.N = false;
        this.af = 0;
        this.u = null;
        this.gT = null;
        z = 0;
        w = bl2;
        this.D = t3;
        this.d = 0;
        if (w && (this.D == null || this.D.a() == 0)) {
            return;
        }
        this.s = string;
        v = false;
        this.M = false;
        this.c = 0;
        this.q = n2;
        if (t2 == null || t2.a() == 0) {
            return;
        }
        this.b = t2;
        this.a = true;
        if (n2 == -1) {
            this.b.a(new eo(fr.ac, 1, this));
            this.j = 0;
            this.g = 60;
            this.h = 60;
            for (int i2 = 0; i2 < t2.a(); ++i2) {
                eo eo2 = (eo)t2.a(i2);
                int n3 = m.y.a(eo2.a);
                if (n3 <= this.g - 8) continue;
                eo2.c = m.q.b(eo2.a, this.g - 8);
            }
            this.V = t2.a() * this.g - 1;
            if (this.V > er.ae - 2) {
                this.V = er.ae - 2;
            }
            this.e = er.ag - this.V / 2;
            if (this.e < 1) {
                this.e = 1;
            }
            this.f = er.af - this.h - (er.ai + 1);
            if (er.I) {
                this.f -= 3;
            }
            this.f += 27;
            this.i = this.f;
            o = this.b.a() * this.g - er.ae;
            if (o < 0) {
                o = 0;
            }
            k = 0;
            l = 0;
            p = 50;
        } else {
            if (w) {
                E = (bj)this.D.a(0);
            }
            this.g = er.ai;
            if (er.I) {
                this.g = 32;
            }
            this.r = er.af / 4 * 3 / this.g - (bl2 ? 2 : 1);
            if (er.I) {
                ++this.r;
            }
            this.V = er.ae / 3;
            if (this.V < m.s.a(string) + 30) {
                this.V = m.s.a(string) + 30;
            }
            this.j = er.ai;
            if (bl2) {
                this.j += this.g;
            }
            int n4 = 120;
            int n5 = 30;
            if (bl2) {
                n5 = 50;
            }
            for (int i3 = 0; i3 < t2.a(); ++i3) {
                eo eo3 = (eo)t2.a(i3);
                int n6 = m.s.a(eo3.a) + n5;
                if (n6 <= n4) continue;
                n4 = n6;
            }
            if (this.V < n4) {
                this.V = n4;
            }
            if (this.V > er.ae) {
                this.V = er.ae;
            }
            k = 0;
            l = 0;
            eo eo4 = null;
            eo4 = er.I ? new eo(fr.ac, 1, this) : new eo(fr.al, 1, this);
            if (t2.a() > this.r) {
                this.h = this.r * this.g + 8;
                o = (t2.a() - this.r) * this.g;
            } else {
                this.h = t2.a() * this.g + 8;
                o = 0;
            }
            this.f();
            this.i = this.f;
            if (eo4 != null) {
                if (er.I) {
                    eo4.a(this.e + this.V - 11, this.f - this.j + er.ai / 2 - 2, dh.N, "");
                }
                this.gT = eo4;
            }
        }
        if (er.I) {
            this.c = -1;
        }
        y = true;
        this.b();
    }

    public void a(t t2, int n2, int n3, int n4, String string) {
        y = false;
        this.N = false;
        this.af = 0;
        this.gT = null;
        this.u = null;
        w = false;
        this.D = null;
        if (t2 == null) {
            return;
        }
        this.s = string;
        v = false;
        z = 0;
        this.c = 0;
        this.F = n3;
        this.G = n4;
        this.q = n2;
        this.M = false;
        this.a = true;
        this.b = new t("Menu2 menuItem2");
        this.g = er.ai;
        if (er.I) {
            this.g = 32;
        }
        this.r = er.af / 4 * 3 / this.g - 1;
        if (er.I) {
            ++this.r;
        }
        this.V = er.ae / 3;
        this.j = this.g;
        int n5 = 120;
        if (n5 < m.s.a(string) + 30) {
            n5 = m.s.a(string) + 30;
        }
        for (int i2 = 0; i2 < t2.a(); ++i2) {
            eo eo2 = (eo)t2.a(i2);
            eo eo3 = new eo(eo2.a, 2, this);
            int n6 = m.s.a(eo2.a) + 20;
            if (n6 > n5) {
                n5 = n6;
            }
            this.b.a(eo3);
        }
        eo eo4 = null;
        eo4 = er.I ? new eo(fr.ac, 1, this) : new eo(fr.al, 1, this);
        this.V = n5;
        if (this.V > er.ae) {
            this.V = er.ae;
        }
        if (this.b.a() > this.r) {
            this.h = this.r * this.g + 8;
            o = (this.b.a() - this.r) * this.g;
        } else {
            this.h = this.b.a() * this.g + 8;
            o = 0;
        }
        k = 0;
        l = 0;
        this.f();
        this.i = this.f;
        if (eo4 != null) {
            if (er.I) {
                eo4.a(this.e + this.V - 11, this.f - this.j + er.ai / 2 - 2, dh.N, "");
            }
            this.gT = eo4;
        }
        if (er.I) {
            this.c = -1;
        }
        y = true;
        this.b();
    }

    public void a(t t2, String string, int n2, byte by2, boolean bl2, int n3) {
        y = false;
        this.N = false;
        this.af = 0;
        this.gT = null;
        z = 1;
        this.d = 0;
        this.s = string;
        v = false;
        this.M = false;
        w = false;
        this.G = n2;
        H = n2;
        this.I = by2;
        this.O = n3;
        this.c = 0;
        this.b = t2 == null || t2.a() == 0 ? new t("Menu2 menuItem3") : t2;
        this.a = true;
        this.g = er.ai;
        if (er.I) {
            this.g = 32;
        }
        this.r = 0;
        this.V = er.ae - 10;
        if (this.V > 300) {
            this.V = 300;
        }
        this.t = m.w.b(string, this.V - 20);
        this.j = er.ai;
        k = 0;
        l = 0;
        int n4 = this.t.length;
        if (!bl2) {
            this.b.a(new eo(fr.ac, 1, this));
        } else if (n4 == 1) {
            n4 = 2;
        }
        this.h = (n4 + 2) * er.aj + ((this.b.a() - 1) / 2 + 1) * (eo.x + 5) + 5;
        o = 0;
        this.e = er.ag - this.V / 2;
        this.i = this.f = er.af - this.h - 10;
        this.u = new eb();
        this.u.a(string, 0, this.e + 10, this.f + 10 + er.aj, this.V - 20, m.x);
        this.c();
        if (er.I) {
            this.c = -1;
        }
        y = true;
        this.b();
    }

    public void a() {
        eo eo2;
        this.P = dh.ax;
        this.J = 1;
        y = false;
        this.N = false;
        this.af = 0;
        this.gT = null;
        z = (byte)2;
        this.d = 0;
        this.s = "";
        v = false;
        this.M = false;
        w = false;
        this.c = 0;
        this.V = er.ae - 40;
        this.a = true;
        this.g = 40;
        k = 0;
        l = 0;
        this.K = 0;
        this.h = 40;
        this.L = (byte)(this.V / this.h);
        this.b = new t("Menu2 menuItems");
        eo eo3 = new eo(fr.dq, 3, 2, (ez)this);
        eo eo4 = new eo(fr.da, 4, 4, (ez)this);
        eo eo5 = new eo(fr.cZ, 5, 3, (ez)this);
        eo eo6 = new eo(fr.fk, 6, 0, (ez)this);
        eo eo7 = new eo(fr.bw, 7, 1, (ez)this);
        this.S = new eo(fr.hr, 14, 10, (ez)this);
        if (c.a) {
            this.Q = new eo(fr.hS, 8, 5, (ez)this);
            this.Q.a = c.b == 1 ? fr.hT : (n.b == 1 ? fr.hT : fr.hS);
        } else {
            this.R = new eo(fr.dD + "/" + fr.dC, 8, 5, (ez)this);
        }
        eo eo8 = new eo(fr.ev, 11, 9, (ez)this);
        eo eo9 = new eo(fr.do, 12, 8, (ez)this);
        this.b.a(this.S);
        this.b.a(eo6);
        this.b.a(eo7);
        if (cy.g.dm != null) {
            eo2 = new eo(fr.fA, 9, 6, (ez)this);
            this.b.a(eo2);
        }
        if (cm.S != null) {
            eo2 = new eo(fr.bd, 10, 7, (ez)this);
            this.b.a(eo2);
        }
        this.b.a(eo3);
        this.b.a(eo5);
        if (!s.i()) {
            this.b.a(eo8);
        }
        this.b.a(eo4);
        if (c.a) {
            this.b.a(this.Q);
        } else {
            this.b.a(this.R);
        }
        this.b.a(eo9);
        if (this.L > this.b.a()) {
            this.L = this.b.a();
        }
        this.V = this.L * this.h;
        o = 0;
        this.e = !this.P ? er.ag - this.V / 2 : 20;
        this.i = this.f = er.af - 40;
        if (er.I) {
            this.c = -1;
        }
        y = true;
        for (int i2 = 0; i2 < this.b.a(); ++i2) {
            eo eo10 = (eo)this.b.a(i2);
            eo10.b(this.e + this.h / 2 + i2 * this.h, this.f + this.h / 2, dh.S[eo10.g], eo10.a, 0, -32);
        }
        o = (this.b.a() - this.L) * this.h;
        this.c = -1;
        this.b();
    }

    public void b() {
        for (int i2 = 0; i2 < this.ac.length; ++i2) {
            this.ac[i2] = 0;
        }
        this.aa = 0;
        this.ab = 0;
        this.ad = false;
        this.ae = false;
        this.af = 0;
        this.ag = 0;
    }

    public void c() {
        int n2 = this.b.a();
        if (n2 == 1) {
            this.T = this.e + this.V / 2;
            this.U = 0;
        } else if (n2 == 2) {
            this.U = 20;
            this.T = this.e + this.V / 2 - this.U / 2 - eo.w / 2;
        } else {
            this.U = 20;
            this.T = this.e + this.V / 2 - this.U / 2 - eo.w / 2;
        }
        for (int i2 = 0; i2 < n2; ++i2) {
            eo eo2 = (eo)this.b.a(i2);
            if (n2 == 3 && i2 == 2) {
                eo2.a(this.e + this.V / 2, this.f + this.h - eo.x - (n2 - 1) / 2 * (eo.x + 5) + 7 + i2 / 2 * (eo.x + 5), null, eo2.a);
            } else {
                eo2.a(this.T + i2 % 2 * (eo.w + this.U), this.f + this.h - eo.x - (n2 - 1) / 2 * (eo.x + 5) + 7 + i2 / 2 * (eo.x + 5), null, eo2.a);
            }
            if (i2 != 0) continue;
            eo2.h = true;
        }
    }

    public void f() {
        switch (this.q) {
            case 0: {
                this.e = 2;
                this.f = er.af - er.ai - this.h - 2;
                if (!er.I) break;
                this.f += er.ai;
                break;
            }
            case 1: {
                this.e = er.ae - this.V - 2;
                this.f = er.af - er.ai - this.h - 2;
                if (!er.I) break;
                this.f += er.ai;
                break;
            }
            case 2: 
            case 4: {
                this.e = er.ag - this.V / 2;
                this.f = er.af / 2 - this.h / 2 - 2 + this.g / 2 + 6;
                break;
            }
            case 3: {
                this.e = 2;
                this.f = 2;
            }
        }
    }

    public void a(int n2, int n3) {
        t t2 = ax.ai;
        switch (n2) {
            case 0: {
                this.a = false;
                eo eo2 = (eo)this.b.a(this.c);
                this.a(eo2);
                break;
            }
            case 2: {
                gr.a().b((short)this.G, (byte)this.F, (byte)this.c);
                this.a = false;
                er.aa = false;
                break;
            }
            case 3: {
                this.a = false;
                cy.b().q();
                break;
            }
            case 4: {
                this.a = false;
                cy.b().L.a();
                break;
            }
            case 5: {
                this.a = false;
                cy.b().K.a();
                break;
            }
            case 6: {
                this.a = false;
                ee.bj.a();
                break;
            }
            case 7: {
                cy.b().I.a();
                break;
            }
            case 8: {
                if (c.a) {
                    er.c(fr.hU, new eo(fr.ab, 13, this));
                    break;
                }
                ee.bk.a();
                break;
            }
            case 9: {
                ee.bl.a();
                break;
            }
            case 10: {
                cy.b().D.a();
                break;
            }
            case 11: {
                if (s.h()) {
                    t t3 = new t("Menu2 vec2");
                    for (int i2 = 0; i2 < TemMidlet.google_listGems.length; ++i2) {
                        eo eo3 = new eo(TemMidlet.google_listGems[i2], 20, i2, (ez)this);
                        eo3.a(ez.hD, 1, 1);
                        t3.a(eo3);
                    }
                    er.t.a(t3, 2, fr.ev, false, null);
                    break;
                }
                if (TemMidlet.currentIAPStore == 1) {
                    t t4 = new t("Menu2 vec");
                    for (int i3 = 0; i3 < TemMidlet.listGems.length; ++i3) {
                        eo eo4 = new eo(TemMidlet.listGems[i3], 20, i3, (ez)this);
                        eo4.a(ez.hD, 1, 1);
                        t4.a(eo4);
                    }
                    er.t.a(t4, 2, fr.ev, false, null);
                    break;
                }
                if (TemMidlet.currentIAPStore == 2) {
                    if (b.a) {
                        if (er.S > 0) {
                            t t5 = new t("Menu2 vec2");
                            for (int i4 = 0; i4 < TemMidlet.google_listGems.length; ++i4) {
                                eo eo5 = new eo(TemMidlet.google_listGems[i4], 20, i4, (ez)this);
                                eo5.a(ez.hD, 1, 1);
                                t5.a(eo5);
                            }
                            er.t.a(t5, 2, fr.ev, false, null);
                            return;
                        }
                        if (er.S <= 0) {
                            er.a(fr.l);
                            return;
                        }
                    }
                    t t6 = new t("Menu2 vec2");
                    for (int i5 = 0; i5 < TemMidlet.google_listGems.length; ++i5) {
                        eo eo6 = new eo(TemMidlet.google_listGems[i5], 20, i5, (ez)this);
                        eo6.a(ez.hD, 1, 1);
                        t6.a(eo6);
                    }
                    er.t.a(t6, 2, fr.ev, false, null);
                    break;
                }
                gr.a().i((byte)-56);
                er.a(fr.aQ);
                break;
            }
            case 12: {
                cy.g.ad();
                e.a().c();
                er.d.a();
                cy.g = new cm(0, 0, "unname", 0, 0);
                break;
            }
            case 20: {
                if (s.h()) {
                    TemMidlet.makePurchase(TemMidlet.google_productIds[n3]);
                    break;
                }
                if (TemMidlet.currentIAPStore == 1) {
                    if (TemMidlet.isBlockNOKIAStore) {
                        er.a("Comming soon !");
                        break;
                    }
                    if (TemMidlet.isBlockNOKIAStore) break;
                    er.a(fr.aQ, new eo(fr.ac, -1));
                    TemMidlet.makePurchase(TemMidlet.productIds[0]);
                    break;
                }
                if (TemMidlet.currentIAPStore != 2) break;
                TemMidlet.makePurchase(TemMidlet.google_productIds[n3]);
                break;
            }
            case 1: {
                this.k();
                break;
            }
            case 13: {
                if (n.b > 1) {
                    // empty if block
                }
                c.a();
                break;
            }
            case 14: {
                t t7 = new t("Menu2 vecngua");
                this.a = false;
                if (cy.g.fn != -1) {
                    ee.bm.a();
                    break;
                }
                for (int i6 = 0; i6 < t2.a(); ++i6) {
                    bh bh2 = (bh)t2.a(i6);
                    if (bh2 == null || bh2.u != 4 || !this.a((short)bh2.V)) continue;
                    t7.a(bh2);
                }
                if (t7.a() > 0) {
                    cy.b().a(t7);
                    break;
                }
                er.a(fr.T);
            }
        }
        super.a(n2, n3);
    }

    public boolean a(short s2) {
        return s2 == 62 || s2 == 63 || s2 == 64 || s2 == 65 || s2 == 66;
    }

    public void g() {
        if (!x) {
            return;
        }
        if (!this.a) {
            return;
        }
        boolean bl2 = false;
        if (w) {
            if (er.av[2]) {
                bl2 = true;
                --this.c;
                if (this.c < 0) {
                    this.c = this.b.a() - 1;
                }
                er.f(2);
            } else if (er.av[8]) {
                bl2 = true;
                ++this.c;
                if (this.c > this.b.a() - 1) {
                    this.c = 0;
                }
                er.f(8);
            }
            int n2 = this.d--;
            if (er.av[4]) {
                er.f(4);
            }
            if (er.av[6]) {
                ++this.d;
                er.f(6);
            }
            this.d = this.a(this.d, this.D.a() - 1, true);
            if (this.d != n2) {
                E = (bj)this.D.a(this.d);
            }
        } else if (z == 1) {
            int n3 = this.c;
            if (er.ax[4] || er.ax[2]) {
                --this.c;
                er.g(4);
                er.g(2);
            } else if (er.ax[6] || er.ax[8]) {
                ++this.c;
                er.g(6);
                er.g(8);
            }
            this.c = this.a(this.c, this.b.a() - 1, false);
            if (n3 != this.c) {
                for (int i2 = 0; i2 < this.b.a(); ++i2) {
                    eo eo2 = (eo)this.b.a(i2);
                    eo2.h = i2 == this.c;
                }
            }
            if (er.ax[5]) {
                er.g(5);
                if (this.c < this.b.a() && this.c >= 0) {
                    ((eo)this.b.a(this.c)).a();
                }
            }
        } else if (z == 0) {
            if (er.av[2] || er.av[4]) {
                bl2 = true;
                --this.c;
                if (this.c < 0) {
                    this.c = this.b.a() - 1;
                }
                er.f(2);
                er.f(4);
            } else if (er.av[8] || er.av[6]) {
                bl2 = true;
                ++this.c;
                if (this.c > this.b.a() - 1) {
                    this.c = 0;
                }
                er.f(6);
                er.f(8);
            }
        }
        if (bl2) {
            k = this.q == -1 ? this.c * this.g + this.g - er.ae / 2 : (this.c + 1) * this.g - this.h / 2;
            if (k > o) {
                k = o;
            }
            if (k < 0) {
                k = 0;
            }
            if (this.c == this.b.a() - 1 || this.c == 0) {
                l = k;
            }
        }
        if (z == 0) {
            if (this.q == -1) {
                this.i();
            } else {
                this.m();
            }
            if (er.aa && !er.c(this.e - 5, this.i - 5 - this.j, this.V + 10, this.h + 10 + this.j) && !this.N) {
                this.k();
            }
        } else if (z == 2) {
            this.i();
            if (er.aa && !er.c(this.e - 5, this.f - 5, this.V + 10, this.h + 10)) {
                this.J = (byte)-1;
            }
        }
        super.a_();
    }

    public void i() {
        int n2;
        int n3;
        if (er.Y) {
            if (!this.ad && er.a(this.e, this.f, this.V, this.h)) {
                for (n3 = 0; n3 < this.ac.length; ++n3) {
                    this.ac[0] = er.ap;
                }
                this.ab = er.ap;
                this.ad = true;
                this.ae = this.ag != 0;
                this.ag = 0;
            } else if (this.ad) {
                ++this.aa;
                if (this.aa > 5 && this.ab == er.ap && !this.ae) {
                    this.ab = -1000;
                    this.c = (k + er.ap - this.e) / this.g;
                }
                if ((n3 = er.ap - this.ac[0]) != 0 && this.c != -1) {
                    this.c = -1;
                }
                for (n2 = this.ac.length - 1; n2 > 0; --n2) {
                    this.ac[n2] = this.ac[n2 - 1];
                }
                this.ac[0] = er.ap;
                if ((k -= n3) < 0) {
                    k = 0;
                }
                if (k > o) {
                    k = o;
                }
                if (l < 0 || l > o) {
                    n3 /= 2;
                }
                l -= n3;
            }
        }
        if (er.ac && this.ad) {
            n3 = er.ap - this.ac[0];
            er.ac = false;
            if (fa.f(n3) < 20 && fa.f(er.ap - this.ab) < 20 && !this.ae) {
                this.ag = 0;
                k = l;
                this.ab = -1000;
                this.c = (k + er.ap - this.e) / this.g;
                this.aa = 0;
                this.af = 1;
            } else if (this.c != -1 && this.aa > 5) {
                this.aa = 0;
                this.af = 1;
            } else if (this.c == -1 && !this.ae) {
                if (l < 0) {
                    k = 0;
                } else if (l > o) {
                    k = o;
                } else {
                    n2 = er.ap - this.ac[0] + (this.ac[0] - this.ac[1]) + (this.ac[1] - this.ac[2]);
                    n2 = n2 > 10 ? 10 : (n2 < -10 ? -10 : 0);
                    this.ag = -n2 * 100;
                }
            }
            this.ad = false;
            this.aa = 0;
            er.ac = false;
        }
        if (er.Z && this.ad) {
            this.ad = false;
        }
    }

    private void m() {
        int n2;
        eo eo2;
        if (er.av[5]) {
            er.o();
            er.n();
            this.k();
            eo2 = (eo)this.b.a(this.c);
            this.a(eo2);
        } else if (er.av[12]) {
            er.o();
            er.n();
            this.k();
            eo2 = (eo)this.b.a(this.c);
            this.a(eo2);
        }
        if (er.aa && w) {
            int n3 = this.d--;
            if (er.c(this.e + 13 - 14, this.i - this.j + er.ai + this.g / 2 - 14, 28, 28)) {
                er.aa = false;
            }
            if (er.c(this.e + this.V - 13 - 14, this.i - this.j + er.ai + this.g / 2 - 14, 28, 28)) {
                ++this.d;
                er.aa = false;
            }
            this.d = this.a(this.d, this.D.a() - 1, true);
            if (this.d != n3) {
                E = (bj)this.D.a(this.d);
            }
        }
        if (er.Y) {
            if (!this.ad && er.a(this.e, this.f, this.V, this.h)) {
                for (int i2 = 0; i2 < this.ac.length; ++i2) {
                    this.ac[0] = er.aq;
                }
                this.ab = er.aq;
                this.ad = true;
                this.ae = this.ag != 0;
                this.ag = 0;
            } else if (this.ad) {
                int n4;
                ++this.aa;
                if (this.aa > 5 && this.ab == er.aq && !this.ae) {
                    this.ab = -1000;
                    this.c = (k + er.aq - this.f) / this.g;
                }
                if ((n4 = er.aq - this.ac[0]) != 0 && this.c != -1) {
                    this.c = -1;
                }
                for (n2 = this.ac.length - 1; n2 > 0; --n2) {
                    this.ac[n2] = this.ac[n2 - 1];
                }
                this.ac[0] = er.aq;
                if ((k -= n4) < 0) {
                    k = 0;
                }
                if (k > o) {
                    k = o;
                }
                if (l < 0 || l > o) {
                    n4 /= 2;
                }
                l -= n4;
            }
        }
        if (er.ac && this.ad) {
            int n5 = er.aq - this.ac[0];
            er.ac = false;
            if (fa.f(n5) < 20 && fa.f(er.aq - this.ab) < 20 && !this.ae && er.aa) {
                this.ag = 0;
                k = l;
                this.ab = -1000;
                this.c = (k + er.aq - this.f) / this.g;
                this.aa = 0;
                this.af = 1;
            } else if (this.c != -1 && this.aa > 5) {
                this.aa = 0;
                this.af = 1;
            } else if (this.c == -1 && !this.ae) {
                if (l < 0) {
                    k = 0;
                } else if (l > o) {
                    k = o;
                } else {
                    n2 = er.aq - this.ac[0] + (this.ac[0] - this.ac[1]) + (this.ac[1] - this.ac[2]);
                    n2 = n2 > 10 ? 10 : (n2 < -10 ? -10 : 0);
                    this.ag = -n2 * 100;
                }
            }
            this.ad = false;
            this.aa = 0;
            er.ac = false;
        }
        if (er.Z && this.ad) {
            this.ad = false;
        }
    }

    public void j() {
        if (this.ag != 0 && !this.ad) {
            if ((k += this.ag / 100) < 0) {
                k = 0;
            } else if (k > o) {
                k = o;
            } else {
                l = k;
            }
            this.ag = this.ag * 9 / 10;
            if (this.ag < 100 && this.ag > -100) {
                this.ag = 0;
            }
        }
        if (l != k && !this.ad) {
            this.Y = k - l << 2;
            this.Z += this.Y;
            l += this.Z >> 4;
            this.Z &= 0xF;
        }
    }

    public void a(n n2) {
        er.a(n2);
        if (!y) {
            return;
        }
        if (z == 1) {
            this.c(n2);
        } else if (z == 0) {
            int n3;
            ez.b(n2, this.e - 6, this.i - this.j - 6, this.V + 12, this.h + this.j + 12, 0);
            ez.a(n2, this.e, this.i, this.V, this.h, (byte)2);
            m.p.a(n2, this.s, this.e + this.V / 2, this.i - this.j + er.ai / 4, 2, true);
            if (w) {
                if (er.J) {
                    dx.a(n2, this.e, this.f - this.j + er.ai + 2, this.V, this.g - 4, 1);
                } else {
                    for (n3 = 0; n3 <= this.V / 32; ++n3) {
                        if (n3 < this.V / 32) {
                            n2.a(dx.af[1], 0, 0, 32, this.g - 4, 0, this.e + n3 * 32, this.i - this.j + er.ai + 2, 0, true);
                            continue;
                        }
                        n2.a(dx.af[1], 0, 0, 32, this.g - 4, 0, this.e + this.V - 32, this.i - this.j + er.ai + 2, 0, true);
                    }
                }
                if (this.D.a() > 1) {
                    n2.a(dx.af[7], 0, 16, 13, 8, 6, this.e + 8 - er.at % 3, this.i - this.j + er.ai + this.g / 2, 3, true);
                    n2.a(dx.af[7], 0, 24, 13, 8, 6, this.e + this.V - 8 + er.at % 3, this.i - this.j + er.ai + this.g / 2, 3, true);
                }
                ez.a(n2, fn.E.cX, this.e + this.V / 2 + 13, this.i - this.j + er.ai + this.g / 4 + 3, 2, 2);
                n3 = m.p.a(fn.E.cX) / 2 + 1;
                E.a_(n2, this.e + this.V / 2 - n3 - 2, this.i - this.j + er.ai + this.g / 4 + 8);
            }
            if (!x) {
                return;
            }
            if (this.q == -1) {
                n2.a(this.e + 2, this.i + 2, this.V - 4, this.h - 4);
                n2.e();
                n2.b(this.e + 2, this.i + 2, this.V - 4, this.h - 4);
                n2.a(-l, 0);
                for (n3 = 0; n3 < this.b.a(); ++n3) {
                    String[] stringArray;
                    if (n3 == this.c) {
                        n2.a(ez.hK[3]);
                        n2.b(this.e + n3 * this.g + 3, this.i + 3, this.g - 8, this.h - 6, 6, 6, true);
                    }
                    if ((stringArray = ((eo)this.b.a((int)n3)).c) == null) {
                        stringArray = new String[]{((eo)this.b.a((int)n3)).a};
                    }
                    int n4 = this.i + (this.h - stringArray.length * 14) / 2 + 1;
                    for (int i2 = 0; i2 < stringArray.length; ++i2) {
                        if (n3 == this.c) {
                            m.s.a(n2, stringArray[i2], this.e + n3 * this.g + this.g / 2 - 1, n4 + i2 * 14, 2, true);
                            continue;
                        }
                        m.p.a(n2, stringArray[i2], this.e + n3 * this.g + this.g / 2 - 1, n4 + i2 * 14, 2, true);
                    }
                }
                n.a(n2);
                n2.d();
                n2.c();
            } else {
                int n5;
                int n6;
                n2.a(this.e + 3, this.f + 3, this.V - 6, this.h - 6);
                n2.e();
                n2.b(this.e + 3, this.f + 3, this.V - 6, this.h - 6);
                n2.a(0, -l);
                n2.a(ez.hK[4]);
                if (this.q == 2 || this.q == 4) {
                    for (n3 = 0; n3 < this.b.a() - 1; ++n3) {
                        n2.a(ez.hK[4]);
                        n2.c(this.e + 8, this.f + 3 + this.g + n3 * this.g, this.V - 16, 1, true);
                    }
                }
                if ((n3 = l / this.g - 1) < 0) {
                    n3 = 0;
                }
                if ((n6 = n3 + this.r + 2) > this.b.a() && (n3 = (n6 = this.b.a()) - this.r - 2) < 0) {
                    n3 = 0;
                }
                if (this.c > -1) {
                    this.c(n2, this.e + 3, this.f + 3 + this.c * this.g, this.V - 6, this.g + 1);
                }
                for (n5 = n3; n5 < n6; ++n5) {
                    eo eo2 = (eo)this.b.a(n5);
                    if (this.q == 2) {
                        eo2.c(n2, this.e + this.V / 2, this.f + 6 + this.g / 4 + n5 * this.g, 2);
                        continue;
                    }
                    if (this.q == 0 || this.q == 3) {
                        eo2.c(n2, this.e + 6, this.f + 6 + this.g / 4 + n5 * this.g, 0);
                        continue;
                    }
                    if (this.q == 1) {
                        eo2.c(n2, this.e + this.V - 6, this.f + 6 + this.g / 4 + n5 * this.g, 1);
                        continue;
                    }
                    if (this.q != 4) continue;
                    eo2.c(n2, this.e + 10, this.f + 6 + this.g / 4 + n5 * this.g, 0);
                }
                n.a(n2);
                n2.d();
                n2.c();
                er.a(n2);
                if (cy.s.a >= 0 && v && (n5 = cy.s.i()) >= 0) {
                    bf.a(n2, this.e - 6 - 70, this.f + 16 + n5 * this.g - er.aj, 70, er.aj, -1, fr.hA);
                    n2.a(ez.hf, 0, 0, 12, 16, 4, this.e + 4 + er.at / 2 % 4, this.f + 14 + n5 * this.g, 10, true);
                }
                if (!this.N) {
                    this.k(n2);
                }
            }
        } else if (z == 2) {
            eo eo3;
            int n7;
            if (this.P) {
                n2.a(dh.B[4], 0, 0, 20, 16, 0, this.e - 20, this.f + this.h - 16, 0, true);
                n2.a(dh.B[4], 20, 0, 20, 16, 0, this.e + this.K, this.f + this.h - 16, 0, true);
                if (this.K == this.h) {
                    n2.a(dh.G, 20, 0, 20, 40, 2, this.e, this.f, 0, true);
                    n2.a(dh.G, 20, 0, 20, 40, 0, this.e + 20, this.f, 0, true);
                } else {
                    for (n7 = 0; n7 < this.K; n7 += this.h) {
                        if (n7 == 0) {
                            n2.a(dh.G, 0, 0, 40, 40, 2, this.e, this.f, 0, true);
                            continue;
                        }
                        if (n7 + this.h >= this.K) {
                            n2.a(dh.G, 0, 0, 40, 40, 0, this.e + n7, this.f, 0, true);
                            continue;
                        }
                        n2.a(dh.G, 0, 20, 40, 40, 0, this.e + n7, this.f, 0, true);
                    }
                }
                n2.a(this.e + 5, this.f - 20, this.K - 10, this.h + 20);
                n2.e();
                n2.b(this.e + 5, this.f - 20, this.K - 10, this.h + 20);
            } else {
                n2.a(dh.B[4], 0, 0, 20, 16, 0, this.e + this.V / 2 - this.K / 2 - 20, this.f + this.h - 16, 0, true);
                n2.a(dh.B[4], 20, 0, 20, 16, 0, this.e + this.V / 2 + this.K / 2, this.f + this.h - 16, 0, true);
                if (this.K == this.h) {
                    n2.a(dh.G, 20, 0, 20, 40, 2, this.e + this.V / 2 - 20, this.f, 0, true);
                    n2.a(dh.G, 20, 0, 20, 40, 0, this.e + this.V / 2, this.f, 0, true);
                } else {
                    for (n7 = 0; n7 < this.K; n7 += this.h) {
                        if (n7 == 0) {
                            n2.a(dh.G, 0, 0, 40, 40, 2, this.e + this.V / 2 - this.K / 2 + n7, this.f, 0, true);
                            continue;
                        }
                        if (n7 + this.h >= this.K) {
                            n2.a(dh.G, 0, 0, 40, 40, 0, this.e + this.V / 2 - this.K / 2 + n7, this.f, 0, true);
                            continue;
                        }
                        n2.a(dh.G, 0, 20, 40, 40, 0, this.e + this.V / 2 - this.K / 2 + n7, this.f, 0, true);
                    }
                }
                n2.e();
                n2.a(this.e + this.V / 2 - this.K / 2 + 5, this.f - 20, this.K - 10, this.h + 20);
                n2.b(this.e + this.V / 2 - this.K / 2 + 5, this.f - 20, this.K - 10, this.h + 20);
            }
            n2.a(-l, 0);
            for (n7 = 0; n7 < this.b.a(); ++n7) {
                eo3 = (eo)this.b.a(n7);
                eo3.a(n2, eo3.r, eo3.s);
            }
            er.a(n2);
            n2.a(-l, 0);
            for (n7 = 0; n7 < this.b.a(); ++n7) {
                eo3 = (eo)this.b.a(n7);
                eo3.b(n2, eo3.r, eo3.s, 2);
            }
            n.a(n2);
            n2.d();
            n2.c();
        }
    }

    private void c(n n2) {
        int n3 = this.e + 6;
        int n4 = this.f + 8;
        ez.b(n2, this.e, this.i, this.V, this.h, 12);
        bj bj2 = bj.a(this.G, this.I);
        if (bj2 == null) {
            return;
        }
        bj2.h(n2, this.e + this.V - 10, this.f);
        ez.a(n2, bj2.cX, n3 + 10, n4, 0);
        if (this.u != null) {
            this.u.a(n2, this.O);
        }
        er.a(n2);
        for (int i2 = 0; i2 < this.b.a(); ++i2) {
            eo eo2 = (eo)this.b.a(i2);
            eo2.a(n2, eo2.r, eo2.s);
        }
    }

    public void k() {
        this.a = false;
        this.N = false;
        er.aa = false;
        er.ac = false;
        er.ad = true;
    }

    public void l() {
        int n2;
        if (this.J > 0) {
            this.J = (byte)(this.J + 1);
            if (this.K < this.V) {
                this.K += this.h;
                if (this.K >= this.V) {
                    this.K = this.V;
                    this.J = 0;
                }
            }
        } else if (this.J < 0) {
            this.J = (byte)(this.J - 1);
            if (this.K > 0) {
                this.K -= this.h;
                if (this.K <= 0) {
                    this.K = 0;
                    this.J = 0;
                    this.k();
                }
            }
        }
        if (!y) {
            return;
        }
        this.j();
        if (z == 1) {
            if (this.u != null) {
                this.u.c();
            }
            for (n2 = 0; n2 < this.b.a(); ++n2) {
                eo eo2 = (eo)this.b.a(n2);
                eo2.c();
            }
        } else if (z == 2 && !er.ab && this.J == 0) {
            for (n2 = 0; n2 < this.b.a(); ++n2) {
                eo eo3 = (eo)this.b.a(n2);
                eo3.c(l, 0);
            }
        }
        if (this.i > this.f) {
            n2 = this.i - this.f >> 1;
            if (n2 < 1) {
                n2 = 1;
            }
            this.i -= n2;
        }
        if (p != 0 && (p >>= 1) < 0) {
            p = 0;
        }
        if (this.af > 0) {
            --this.af;
            if (this.af == 0) {
                this.a = false;
                if (this.c >= 0) {
                    eo eo4 = (eo)this.b.a(this.c);
                    this.a(eo4);
                    er.o();
                    er.n();
                    er.ad = true;
                    er.aa = false;
                }
            }
        }
        super.b_();
    }

    public void a(eo eo2) {
        if (eo2 != null) {
            if (eo2.d != null) {
                eo2.d.a();
            } else if (eo2.e != null) {
                eo2.e.a((int)eo2.f, eo2.g);
            } else {
                er.b.c(eo2.f, eo2.g);
            }
            er.aa = false;
            r.b(42, r.b);
        }
    }

    static {
        v = false;
        w = false;
        x = true;
        y = true;
        E = null;
    }
}

