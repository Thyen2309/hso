/*
 * Decompiled with CFR 0.152.
 */
public class fp {
    public boolean a = false;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    int m;

    public fp(int n2, int n3, int n4, int n5, int n6) {
        this.b = n2;
        this.c = n3;
        this.j = n4;
        this.k = n5;
        this.l = n6;
    }

    public fp() {
    }

    public void a() {
        this.h = fa.c(0, 5);
        this.i = fa.c(0, 5);
    }

    public boolean b() {
        if (this.b < this.j) {
            if (this.h < 4) {
                ++this.h;
            }
        } else if (this.h > -4) {
            --this.h;
        }
        if (this.c < this.k) {
            if (this.i < 4) {
                ++this.i;
            }
        } else if (this.i > -4) {
            --this.i;
        }
        int n2 = this.j - this.b;
        int n3 = this.k - this.c;
        if (fa.f(n2) < this.l && fa.f(n3) < this.l) {
            this.h = 0;
            this.i = 0;
            return true;
        }
        this.b += this.h;
        this.c += this.i;
        return false;
    }

    public void c() {
        ++this.f;
        this.b += this.h;
        this.c += this.i;
    }
}

