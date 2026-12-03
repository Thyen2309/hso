/*
 * Decompiled with CFR 0.152.
 */
public class ea
extends ez {
    int a = er.ag;
    int b = er.ah;
    int c;
    public int d;
    public int e;
    public int f;
    public int g = 0;
    public String[] h;
    public String i;
    public static p[] j = new p[2];
    boolean k = true;
    int[] l = new int[]{-13427660, -16788};

    public void a(String string, boolean bl2) {
        this.k = bl2;
        string = string.trim();
        this.e = m.w.a(string);
        if (this.e > 100) {
            this.e = 100;
        } else if (this.e < 20) {
            this.e = 20;
        }
        this.c = 8;
        this.i = string;
        this.h = m.w.b(string, this.e);
        this.d = this.h.length * er.aj;
        this.f = this.h.length <= 2 ? 80 : 140;
    }

    public void b(n n2) {
        if (this.c > 0) {
            this.c -= 2;
        }
        this.a(n2);
    }

    public void d(int n2, int n3) {
        this.a = n2;
        this.b = n3;
    }

    public boolean a() {
        --this.f;
        return this.f <= 0 && this.k;
    }

    public void a(n n2) {
        try {
            int n3 = this.b - this.d + this.c;
            int n4 = this.a - this.e / 2;
            n2.a(this.l[0]);
            n2.c(n4 - 3, n3, this.e + 6, this.d, false);
            n2.c(n4, n3 - 3, this.e, this.d + 6, false);
            n2.a(this.l[1]);
            n2.c(n4, n3 - 2, this.e, this.d + 4, false);
            n2.c(n4 - 2, n3, this.e + 4, this.d, false);
            n2.a(j[0], 0, 0, 3, 3, 0, n4 - 3, n3 - 3, 0, false);
            n2.a(j[0], 0, 3, 3, 3, 0, n4 + this.e, n3 - 3, 0, false);
            n2.a(j[0], 0, 9, 3, 3, 0, n4 - 3, n3 + this.d, 0, false);
            n2.a(j[0], 0, 6, 3, 3, 0, n4 + this.e, n3 + this.d, 0, false);
            if (this.g == 1) {
                n2.a(j[1], 0, 0, 7, 7, 3, n4 + this.e / 2 - 3, n3 - 9, 0, false);
            } else {
                n2.a(j[1], n4 + this.e / 2 - 3, n3 + this.d + 2, 0, false);
            }
            if (this.h != null) {
                for (int i2 = 0; i2 < this.h.length; ++i2) {
                    m.w.a(n2, this.h[i2], n4 + this.e / 2, n3 + 1 + i2 * er.aj, 2, false);
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}

