/*
 * Decompiled with CFR 0.152.
 */
public class fe {
    public int a;
    public int b;
    public int c;
    public p d;
    public int e = -1;
    public int f;
    public int g;
    public static o h = new o();
    boolean i = false;

    public fe(p p2, int n2, int n3) {
        if (p2 != null) {
            this.d = p2;
            this.a = n2;
            this.b = n3;
            this.c = p.b(p2.a) / n3;
        }
    }

    public void a() {
        if (this.d != null) {
            this.d.a();
        }
    }

    public int b() {
        return this.c;
    }

    public fe(int n2) {
        this.e = n2;
        this.a = ac.bm[n2][0];
        this.b = ac.bm[n2][1];
        this.c = ac.bm[n2][2];
    }

    public static fe a(String string, int n2, int n3) {
        return new fe(fd.a(string), n2, n3);
    }

    public fe(p p2, int n2, int n3, int n4) {
        p p3 = p2;
        this.f = n2;
        this.g = n3;
        this.a = p.a(p3.a) / n2;
        this.b = p.b(p3.a) / n3;
        this.c = n2 * n3 - n4;
    }

    public static fe a(short s2, int n2, int n3, int n4) {
        fe fe2 = (fe)h.a("" + s2);
        if (fe2 == null) {
            fe2 = new fe(s2, n2, n3, n4);
            h.a("" + s2, fe2);
        } else if (fe2.d == null) {
            fj fj2 = cb.o(s2);
            if (fj2 != null && fj2.a != null) {
                fe2.d = fj2.a;
                fe2.f = n2;
                fe2.g = n3;
                fe2.a = p.a(fe2.d.a) / n2;
                fe2.b = p.b(fe2.d.a) / n3;
                if (fe2.d != null || fe2.d.a != null) {
                    fe2.c = n2 * n3 - n4;
                }
            }
        } else {
            fe2.f = n2;
            fe2.g = n3;
            fe2.a = p.a(fe2.d.a) / n2;
            fe2.b = p.b(fe2.d.a) / n3;
            if (fe2.d != null || fe2.d.a != null) {
                fe2.c = n2 * n3 - n4;
            }
        }
        return fe2;
    }

    public fe(int n2, int n3, int n4, int n5, int n6) {
        this.e = n2;
        this.i = true;
        this.f = n3;
        this.g = n4;
        p p2 = p.c("/vantieu/bo.png");
        fj fj2 = new fj(p2);
        if (fj2 != null && fj2.a != null) {
            this.d = fj2.a;
            this.a = p.a(this.d.a) / n3;
            this.b = p.b(this.d.a) / n4;
            if (this.d != null || this.d.a != null) {
                this.c = n3 * n4 - n5;
            }
        }
    }

    public fe(int n2, int n3, int n4, int n5) {
        this.e = n2;
        this.i = true;
        this.f = n3;
        this.g = n4;
        fj fj2 = cb.o((short)n2);
        if (fj2 != null && fj2.a != null) {
            this.d = fj2.a;
            this.a = p.a(this.d.a) / n3;
            this.b = p.b(this.d.a) / n4;
            if (this.d != null || this.d.a != null) {
                this.c = n3 * n4 - n5;
            }
        }
    }

    public void a(int n2, int n3, int n4, int n5, int n6, n n7) {
        if (n2 >= 0 && n2 < this.c) {
            try {
                int n8 = 0;
                int n9 = n2 * this.b;
                n8 = n2 / this.g * this.a;
                n9 = n2 % this.g * this.b;
                n7.a(this.d, n8, n9, this.a, this.b, n5, n3, n4, n6, true);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    public void b(int n2, int n3, int n4, int n5, int n6, n n7) {
        if (this.d == null) {
            p p2 = et.a(this.e);
            if (p2 != null) {
                this.d = p2;
            }
            if (p2.a != null) {
                this.c = p.b(this.d.a) / this.b;
            }
        } else if (n2 >= 0 && n2 < this.c && this.d != null && this.d.a != null) {
            n7.a(this.d, 0, n2 * this.b, this.a, this.b, n5, n3, n4, n6, true);
        }
    }

    public void c(int n2, int n3, int n4, int n5, int n6, n n7) {
        p p2 = et.a(this.e);
        if (p2 != null && p2.a != null) {
            int n8;
            if (n2 > this.c) {
                n2 = this.c;
            }
            if ((n8 = n2 * this.b) > this.b * (this.c - 1) || n8 < 0) {
                n8 = this.b * (this.c - 1);
            }
            n7.a(p2, 0, n8, this.a, this.b, n5, n3, n4, n6, true);
        }
    }

    public void a(int n2, int n3, int n4, int n5, n n6) {
        p p2 = et.a(this.e);
        if (p2 != null && p2.a != null) {
            int n7;
            if (n2 > this.c) {
                n2 = this.c;
            }
            if ((n7 = n2 * this.b) > this.b * (this.c - 1) || n7 < 0) {
                n7 = this.b * (this.c - 1);
            }
            n6.a(p2, 0, n7, this.a, this.b, n5, n3, n4, 0, true);
        }
    }

    public void b(int n2, int n3, int n4, int n5, n n6) {
        if (this.d == null) {
            p p2 = et.a(this.e);
            if (p2 != null) {
                this.d = p2;
            }
            if (this.d.a != null) {
                this.c = p.b(this.d.a) / this.b;
            }
        } else if (n2 >= 0 && n2 < this.c && this.d.a != null) {
            n6.a(this.d, 0, n2 * this.b, this.a, this.b, n5, n3, n4, 0, true);
        }
    }

    public void c(int n2, int n3, int n4, int n5, n n6) {
        if (this.d == null) {
            p p2 = et.a(this.e);
            if (p2 != null) {
                this.d = p2;
            }
            if (this.d.a != null) {
                this.c = p.b(this.d.a) / this.b;
            }
        } else if (n2 >= 0 && n2 < this.c && this.d.a != null) {
            n6.a(this.d, n2 * this.a, n3 * this.b, this.a, this.b, 0, n4, n5, 0, true);
        }
    }
}

