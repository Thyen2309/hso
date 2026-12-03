/*
 * Decompiled with CFR 0.152.
 */
public class fw {
    public static fw a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public long h;
    int i;
    int j;
    int k;
    int l;

    public void a(int n2, int n3, int n4, int n5) {
        this.f = n2;
        this.g = n3;
        if (this.g < 0) {
            this.g = 0;
        }
        if (this.f < 0) {
            this.f = 0;
        }
        if (n4 > n2) {
            n4 = n2;
        }
        if (n4 < 0) {
            n4 = 0;
        }
        if (n5 > n3) {
            n5 = n3;
        }
        if (n5 < 0) {
            n5 = 0;
        }
        this.b = n4;
        this.c = n5;
        this.d = n4;
        this.e = n5;
    }

    public void b(int n2, int n3, int n4, int n5) {
        this.f = n2;
        this.g = n3;
        if (this.g < 0) {
            this.g = 0;
        }
        if (this.f < 0) {
            this.f = 0;
        }
        this.d = n4;
        this.e = n5;
    }

    public void a(int n2, int n3) {
        this.b = n2;
        this.c = n3;
        this.d = n2;
        this.e = n3;
    }

    public void b(int n2, int n3) {
        if (n2 < 0) {
            n2 = 0;
        }
        if (n2 > this.f) {
            n2 = this.f;
        }
        if (n3 < 0) {
            n3 = 0;
        }
        if (n3 > this.g) {
            n3 = this.g;
        }
        this.b = n2;
        this.c = n3;
        this.d = n2;
        this.e = n3;
    }

    public void c(int n2, int n3) {
        this.d = n2;
        this.e = n3;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void a() {
        if (cy.g.ev) {
            if (er.u.m != 19) return;
            if (this.c == 0) return;
            this.e = 0;
        }
        if (this.b != this.d) {
            this.i = this.d - this.b << 1;
            this.j += this.i;
            this.b += this.j >> 4;
            this.j &= 0xF;
            if (this.b < 0) {
                this.b = 0;
            }
            if (this.b > this.f) {
                this.b = this.f;
            }
        }
        if (this.c == this.e) return;
        this.k = this.e - this.c << 1;
        this.l += this.k;
        this.c += this.l >> 4;
        this.l &= 0xF;
        if (this.c < 0) {
            this.c = 0;
        }
        if (this.c <= this.g) return;
        this.c = this.g;
    }

    public void b() {
        if (this.b != this.d) {
            this.i = this.d - this.b << 1;
            this.j += this.i;
            this.b += this.j >> 4;
            this.j &= 0xF;
        }
        if (this.c != this.e) {
            this.k = this.e - this.c << 1;
            this.l += this.k;
            this.c += this.l >> 4;
            this.l &= 0xF;
            if (this.c < 0) {
                this.c = 0;
            }
            if (this.c > this.g) {
                this.c = this.g;
            }
        }
    }
}

