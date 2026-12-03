/*
 * Decompiled with CFR 0.152.
 */
public class aa {
    public static t a = new t("EffectMonster listEffectMonster");
    fe b;
    fe c;
    fe d;
    boolean e = true;
    boolean f = false;
    boolean g = true;
    int h;
    int i;
    int j;
    int k;
    int l;
    int m;
    int n;
    int o;
    int p;
    int q;
    int r;
    int s;
    int t;
    bj u;
    public byte[] v = new byte[]{0, 0, 1, 1, 2, 2, 3, 3};
    public byte[] w = new byte[]{0, 0, 0, 0, 0, 0, 0, 0};
    public static boolean x = false;
    public static final byte y = 89;
    public static final byte z = 90;
    public static final byte A = 91;
    public static final byte B = 92;

    public static void a(bi bi2) {
        aa aa2 = new aa();
        aa2.o = bi2.y;
        aa2.u = bi2;
        if (aa2.u.ai()) {
            if (aa2.o == 89) {
                aa2.b = new fe(p.c("/eff/g128.png"), 53, 49);
                aa2.c = ew.b[0];
                aa2.l = -3;
                aa2.m = 70;
                aa2.s = 0;
                aa2.t = -aa2.c.b - 2;
            } else if (aa2.o == 90) {
                aa2.b = new fe(p.c("/eff/g129.png"), 44, 44);
                aa2.c = ew.b[1];
                aa2.l = 0;
                aa2.m = 30;
                aa2.s = 0;
                aa2.t = -aa2.c.b;
            } else if (aa2.o == 91) {
                aa2.b = new fe(p.c("/eff/g130.png"), 50, 51);
                aa2.c = ew.b[2];
                aa2.l = 0;
                aa2.m = 20;
                aa2.s = 5;
                aa2.t = -aa2.c.b;
            } else if (aa2.o == 92) {
                aa2.b = new fe(p.c("/eff/g131.png"), 40, 40);
                aa2.c = ew.b[3];
                aa2.l = 22;
                aa2.m = 22;
                aa2.s = 5;
                aa2.t = -aa2.c.b;
            }
            aa2.h = bi2.bg;
            aa2.i = bi2.bh;
            aa2.k = -1;
            aa2.j = -1;
            aa2.k = bi2.bm;
            aa2.p = aa2.b.a;
            aa2.q = aa2.b.b;
            aa2.e = true;
            aa2.f = true;
            aa2.g = false;
            aa2.n = 0;
            aa2.r = 0;
            aa2.d = new fe(68);
            a.a(aa2);
        }
    }

    public void a() {
        if (this.g) {
            this.e = false;
        }
        if (!this.g) {
            this.g = true;
        }
    }

    public void b() {
        if (this.f) {
            if (x) {
                if (this.v != new byte[]{0, 0, 1, 1, 2, 2, 3, 3}) {
                    this.v = new byte[]{0, 0, 1, 1, 2, 2, 3, 3};
                }
            } else if (this.v != new byte[]{0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3}) {
                this.v = new byte[]{0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3};
            }
            if (this.u.bD > 0) {
                ++this.n;
                if (this.n > this.v.length - 1) {
                    this.n = 0;
                }
                this.h = this.u.bg;
                this.i = this.u.bh;
            } else {
                this.a();
            }
            if (cy.aj != 0L && s.a() - cy.aj > 2700000L) {
                this.a();
            }
        }
    }

    public void a(n n2) {
        try {
            if (this.e && this.b != null) {
                if (this.j < 0) {
                    this.j = this.u.bl;
                    this.k = this.u.bm;
                }
                this.b.b(this.v[this.n], this.h - this.p / 2 + this.l, this.i - this.k - this.q + this.m, 0, n2);
            }
        }
        catch (Exception exception) {
            this.e = false;
            this.f = false;
            this.g = false;
        }
    }

    public void b(n n2) {
        try {
            if (this.g && this.c != null) {
                if (this.j < 0) {
                    this.j = this.u.bl;
                    this.k = this.u.bm;
                }
                this.c.b(this.w[this.r], this.h - this.j / 2 + this.s, this.i + this.t, 0, n2);
            }
        }
        catch (Exception exception) {
            this.e = false;
            this.f = false;
            this.g = false;
        }
    }
}

