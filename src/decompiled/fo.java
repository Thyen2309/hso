/*
 * Decompiled with CFR 0.152.
 */
public class fo {
    public static final byte a = 0;
    public static final byte b = 1;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i = 0;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public t u;
    public String v;
    public boolean w = false;
    public boolean x = false;
    public static fe[] y;

    public fo() {
    }

    public fo(int n2, int n3) {
        this.c = n2;
        this.d = n3;
    }

    public void a() {
        ++this.p;
        this.c += this.k;
        this.d += this.l;
    }

    public void a(n n2) {
        if (!this.w) {
            int n3 = 0;
            if (this.x && this.p >= this.t) {
                n3 = 1;
            }
            y[this.i].b(this.r / 2 + n3, this.c, this.d, this.o, 3, n2);
        }
    }

    public void b() {
        boolean bl2 = true;
        if (this.i == 0 && cy.o.a() < 10) {
            bl2 = false;
        }
        if (!bl2) {
            return;
        }
        ++this.p;
        if (this.s > 1) {
            ++this.r;
            if (this.r / 2 >= this.s) {
                this.r = 0;
            }
        }
        if (this.p >= this.q) {
            this.w = true;
        }
    }
}

