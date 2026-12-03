/*
 * Decompiled with CFR 0.152.
 */
public class ds
extends dv {
    private long b;
    private long c;
    private int d = 0;
    private int e = 22;
    private int f = 15;
    private int g = 0;
    private byte h;
    private byte i;
    private int j = 0;
    private String[] k;
    private String l = "";
    eo a = new eo(fr.ac, -1, this);
    private int[] m = new int[]{-15665338, -329963, -357611, -261612, -211511};

    public void a(String[] stringArray, int n2, int n3, String string) {
        this.g = n2;
        this.j = n3;
        this.l = string;
        this.k = stringArray;
        this.b = this.c = s.a() / 1000L + (long)this.g;
        this.u = this.k.length * this.e;
        this.t = er.ae - 20;
        if (this.t > 200) {
            this.t = 200;
        }
        this.v = er.ag - this.t / 2;
        this.w = er.af - er.ai * 2 - this.u - 5;
        this.a.a(er.ag, this.w + this.u - eo.x / 2 - 2, dh.L, this.a.a);
        this.i = n3 >= 75 ? (byte)3 : (n3 >= 50 ? (byte)2 : (n3 >= 25 ? (byte)1 : 0));
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                er.l();
            }
        }
        super.a(n2, n3);
    }

    public void b(n n2) {
        ez.b(n2, this.v, this.w, this.t, this.u, 2);
        for (int i2 = 0; i2 < this.k.length; ++i2) {
            int n3;
            int n4 = m.s.a(this.k[0]);
            m.s.a(n2, this.k[i2], this.v + 10, this.w + 10 + i2 * this.f, 0, false);
            if (i2 == 0) {
                n3 = 0;
                n3 = (int)(this.b * (long)(this.t - n4) / (long)this.g);
                if (n3 <= 7) {
                    n3 = 7;
                }
                if (this.b <= 0L) {
                    n3 = 0;
                }
                n2.a(-8967919);
                n2.c(this.v + n4 - n4 / 4 + 5, this.w + 7 + i2 * this.f, this.t - n4, 14, false);
                n2.a(-526425);
                n2.c(this.v + n4 - n4 / 4 + 5 + 1, this.w + 7 + i2 * this.f + 1, this.t - n4 - 2, 12, false);
                n2.a(-8952235);
                n2.c(this.v + n4 - n4 / 4 + 5 + 2, this.w + 7 + i2 * this.f + 2, this.t - n4 - 4, 10, false);
                if (this.d <= 15) {
                    this.h = er.at % 2 == 0 ? (byte)3 : (byte)4;
                }
                n2.a(this.m[this.h]);
                if (this.d > 0) {
                    n2.c(this.v + n4 - n4 / 4 + 5 + 3, this.w + 7 + i2 * this.f + 3, n3 - 6, 8, false);
                }
                m.p.a(n2, cy.c((int)this.b), this.v + n4 - n4 / 4 + 5 + 2 + (this.t - n4 - 4) / 2, this.w + 7 + i2 * this.f + 1, 2, false);
            }
            if (i2 != 2) continue;
            n3 = 0;
            n3 = this.j * (this.t - n4) / 100;
            if (n3 <= 0) {
                n3 = 7;
            }
            if (this.j <= 0) {
                n3 = 0;
            }
            n2.a(-8967919);
            n2.c(this.v + n4 - n4 / 4 + 5, this.w + 7 + i2 * this.f, this.t - n4, 14, false);
            n2.a(-526425);
            n2.c(this.v + n4 - n4 / 4 + 5 + 1, this.w + 7 + i2 * this.f + 1, this.t - n4 - 2, 12, false);
            n2.a(-8952235);
            n2.c(this.v + n4 - n4 / 4 + 5 + 2, this.w + 7 + i2 * this.f + 2, this.t - n4 - 4, 10, false);
            n2.a(this.m[this.i]);
            n2.c(this.v + n4 - n4 / 4 + 5 + 3, this.w + 7 + i2 * this.f + 3, n3 - 6, 8, false);
            m.p.a(n2, this.l, this.v + n4 - n4 / 4 + 5 + 2 + (this.t - n4 - 4) / 2, this.w + 7 + i2 * this.f + 1, 2, false);
        }
        this.a.a(n2, er.ag, this.w + this.u - eo.x);
    }

    public void h() {
        if (this.b > 0L) {
            this.b = this.c - s.a() / 1000L;
        }
        this.d = (int)(this.b * 100L / (long)this.g);
        this.h = this.d >= 75 ? (byte)0 : (this.d >= 50 ? (byte)1 : (this.d >= 25 ? (byte)2 : (byte)3));
        if (er.I) {
            this.a.c();
        } else if (er.av[5]) {
            this.a.a();
            er.av[5] = false;
        }
        super.h();
    }
}

