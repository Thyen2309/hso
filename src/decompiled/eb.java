/*
 * Decompiled with CFR 0.152.
 */
public class eb {
    public boolean a = false;
    public int b;
    public int c;
    public int d;
    public String[] e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    m l;

    public void a(String string, int n2, int n3, int n4, int n5, m m2) {
        this.l = m2;
        this.d = n2;
        this.f = n3;
        this.g = n4;
        this.c = 0;
        this.j = n5;
        if (this.j > er.ae - 10) {
            this.j = er.ae - 10;
        }
        this.e = m2.b(string, this.j);
        this.k = this.f;
        this.a = true;
        this.h = 0;
        this.i = 0;
    }

    public boolean a() {
        return this.i >= this.e.length;
    }

    public boolean b() {
        if (this.i < this.e.length) {
            this.i = this.e.length;
            this.h = 0;
            return false;
        }
        this.i = 0;
        this.h = 0;
        return true;
    }

    public void c() {
        if (this.a && this.i < this.e.length) {
            this.h += 2;
            if (this.h >= this.e[this.i].length()) {
                this.h = 0;
                ++this.i;
            }
        }
    }

    public void a(n n2) {
        int n3 = -1;
        n3 = this.g;
        for (int i2 = 0; i2 < this.i; ++i2) {
            this.l.a(n2, this.e[i2], this.k, n3 + i2 * er.aj, 0, false);
        }
        if (this.i < this.e.length) {
            this.l.a(n2, this.e[this.i].substring(0, this.h), this.k, n3 + this.i * er.aj, 0, false);
        }
    }

    public void a(n n2, int n3) {
        int n4 = -1;
        n4 = this.g;
        if (n3 == 2) {
            for (int i2 = 0; i2 < this.i; ++i2) {
                this.l.a(n2, this.e[i2], this.k + this.j / 2, n4 + i2 * er.aj, 2, false);
            }
            if (this.i < this.e.length) {
                this.l.a(n2, this.e[this.i].substring(0, this.h), this.k + this.j / 2, n4 + this.i * er.aj, 2, false);
            }
        } else {
            for (int i3 = 0; i3 < this.i; ++i3) {
                this.l.a(n2, this.e[i3], this.k, n4 + i3 * er.aj, 0, false);
            }
            if (this.i < this.e.length) {
                this.l.a(n2, this.e[this.i].substring(0, this.h), this.k, n4 + this.i * er.aj, 0, false);
            }
        }
    }
}

