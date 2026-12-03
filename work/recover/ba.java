/*
 * Decompiled with CFR 0.152.
 */
public class ba {
    public int a;
    public int b;
    public int c;
    public short d;
    public int e;
    public int f;
    public int g;
    public int h = 0;
    public bj i;
    int j;
    public boolean k = false;
    public int l;
    public int m;
    public boolean n = false;

    public void a(int n2) {
        this.a = n2;
        this.b = this.d * fa.b(n2) >> 10;
        this.c = this.d * fa.a(n2) >> 10;
    }

    public void a(int n2, int n3, int n4, int n5, bj bj2) {
        this.e = n3;
        this.f = n4;
        this.i = bj2;
        this.n = false;
        switch (n5) {
            case 0: {
                this.a = 90;
                break;
            }
            case 1: {
                this.a = 270;
                break;
            }
            case 2: {
                this.a = 180;
                break;
            }
            case 3: {
                this.a = 0;
            }
        }
        if (n2 == 20) {
            n2 = 2;
        }
        this.d = (short)15360;
        this.g = 0;
        this.j = 0;
        this.b = this.d * fa.b(this.a) >> 10;
        this.c = this.d * fa.a(this.a) >> 10;
    }

    public void a() {
        if (this.i == null) {
            this.n = true;
            return;
        }
        int n2 = this.i.bg - this.e;
        int n3 = this.i.bh - (this.i.aC() >> 1) - this.f;
        ++this.j;
        if (fa.f(n2) < 16 && fa.f(n3) < 16) {
            this.n = true;
            return;
        }
        int n4 = fa.a(n2, n3);
        if (Math.abs(n4 - this.a) < 90 || n2 * n2 + n3 * n3 > 4096) {
            this.a = Math.abs(n4 - this.a) < 15 ? n4 : (n4 - this.a >= 0 && n4 - this.a < 180 || n4 - this.a < -180 ? fa.e(this.a + 15) : fa.e(this.a - 15));
        }
        if (!this.k && this.d < 8192) {
            this.d = (short)(this.d + 1024);
        }
        this.b = this.d * fa.b(this.a) >> 10;
        this.c = this.d * fa.a(this.a) >> 10;
        int n5 = (n2 += this.b) >> 10;
        this.e += n5;
        n2 &= 0x3FF;
        int n6 = (n3 += this.c) >> 10;
        this.f += n6;
        n3 &= 0x3FF;
        this.h = aj.b(fa.a(n5, -n6));
        this.l = aj.j[this.h];
        this.m = aj.i[this.h];
    }
}

