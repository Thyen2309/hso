/*
 * Decompiled with CFR 0.152.
 */
public class du {
    public int a;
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
    private int t;
    private int u;
    private int[] v = new int[3];
    private boolean w;
    private boolean x;
    private int y;
    t m;
    eo n = null;
    public int o;
    int p = 0;
    boolean q = false;
    int r;
    int s;

    public du(int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        this.e = n2;
        this.f = n3;
        this.a = n4;
        this.c = n5;
        this.b = n6;
        this.d = n7;
        this.l = n8;
    }

    public void a() {
        boolean bl2 = false;
        if (er.av[2]) {
            bl2 = true;
            --this.g;
            if (this.g < 0) {
                this.g = this.d - 1;
            }
            er.f(2);
            er.f(4);
        } else if (er.av[8]) {
            bl2 = true;
            ++this.g;
            if (this.g > this.d - 1) {
                this.g = this.d - 1;
            }
            er.f(6);
            er.f(8);
        }
        if (bl2) {
            this.h = (this.g + 1) * this.b - this.c / 2;
            if (this.h > this.l) {
                this.h = this.l;
            }
            if (this.h < 0) {
                this.h = 0;
            }
            if (this.g == this.d - 1 || this.g == 0) {
                this.i = this.h;
            }
        }
        this.b();
    }

    public void b() {
        int n2;
        int n3;
        if (er.Y) {
            if (!this.w && er.a(this.e, this.f, this.a, this.c)) {
                for (n3 = 0; n3 < this.v.length; ++n3) {
                    this.v[0] = er.aq;
                }
                this.u = er.aq;
                this.w = true;
                this.x = this.y != 0;
                this.y = 0;
            } else if (this.w) {
                ++this.t;
                if (this.t > 5 && this.u == er.aq && !this.x) {
                    this.u = -1000;
                }
                if ((n3 = er.aq - this.v[0]) != 0 && this.g != -1) {
                    this.g = -1;
                }
                for (n2 = this.v.length - 1; n2 > 0; --n2) {
                    this.v[n2] = this.v[n2 - 1];
                }
                this.v[0] = er.aq;
                this.h -= n3;
                if (this.h < 0) {
                    this.h = 0;
                }
                if (this.h > this.l) {
                    this.h = this.l;
                }
                if (this.i < 0 || this.i > this.l) {
                    n3 /= 2;
                }
                this.i -= n3;
            }
        }
        if (er.ac && this.w) {
            n3 = er.aq - this.v[0];
            er.ac = false;
            if (fa.f(n3) < 20 && fa.f(er.aq - this.u) < 20 && !this.x && er.aa) {
                this.y = 0;
                this.h = this.i;
                this.u = -1000;
                this.t = 0;
            } else if (this.g != -1 && this.t > 5) {
                this.t = 0;
            } else if (this.g == -1 && !this.x) {
                if (this.i < 0) {
                    this.h = 0;
                } else if (this.i > this.l) {
                    this.h = this.l;
                } else {
                    n2 = er.aq - this.v[0] + (this.v[0] - this.v[1]) + (this.v[1] - this.v[2]);
                    n2 = n2 > 10 ? 10 : (n2 < -10 ? -10 : 0);
                    this.y = -n2 * 100;
                }
            }
            this.w = false;
            this.t = 0;
            er.ac = false;
        }
    }

    public void c() {
        int n2;
        int n3;
        if (er.Y) {
            if (!this.w && er.a(this.e, this.f, this.a, this.c)) {
                for (n3 = 0; n3 < this.v.length; ++n3) {
                    this.v[0] = er.ap;
                }
                this.u = er.ap;
                this.w = true;
                this.x = this.y != 0;
                this.y = 0;
            } else if (this.w) {
                ++this.t;
                if (this.t > 5 && this.u == er.ap && !this.x) {
                    this.u = -1000;
                }
                if ((n3 = er.ap - this.v[0]) != 0 && this.g != -1) {
                    this.g = -1;
                }
                for (n2 = this.v.length - 1; n2 > 0; --n2) {
                    this.v[n2] = this.v[n2 - 1];
                }
                this.v[0] = er.ap;
                this.h -= n3;
                if (this.h < 0) {
                    this.h = 0;
                }
                if (this.h > this.l) {
                    this.h = this.l;
                }
                if (this.i < 0 || this.i > this.l) {
                    n3 /= 2;
                }
                this.i -= n3;
            }
        }
        if (er.ac && this.w) {
            n3 = er.ap - this.v[0];
            er.ac = false;
            if (fa.f(n3) < 20 && fa.f(er.ap - this.u) < 20 && !this.x && er.aa) {
                this.y = 0;
                this.h = this.i;
                this.u = -1000;
                this.t = 0;
            } else if (this.g != -1 && this.t > 5) {
                this.t = 0;
            } else if (this.g == -1 && !this.x) {
                if (this.i < 0) {
                    this.h = 0;
                } else if (this.i > this.l) {
                    this.h = this.l;
                } else {
                    n2 = er.ap - this.v[0] + (this.v[0] - this.v[1]) + (this.v[1] - this.v[2]);
                    n2 = n2 > 10 ? 10 : (n2 < -10 ? -10 : 0);
                    this.y = -n2 * 100;
                }
            }
            this.w = false;
            this.t = 0;
            er.ac = false;
        }
    }

    public void d() {
        if (this.y != 0 && !this.w) {
            this.h += this.y / 100;
            if (this.h < 0) {
                this.h = 0;
            } else if (this.h > this.l) {
                this.h = this.l;
            } else {
                this.i = this.h;
            }
            this.y = this.y * 9 / 10;
            if (this.y < 100 && this.y > -100) {
                this.y = 0;
            }
        }
        if (this.i != this.h && !this.w) {
            this.r = this.h - this.i << 2;
            this.s += this.r;
            this.i += this.s >> 4;
            this.s &= 0xF;
        }
    }

    public void e() {
        this.d();
        this.a();
    }
}

