/*
 * Decompiled with CFR 0.152.
 */
public class gc {
    public static o a = new o();
    public int b;
    public String c;
    public String d;
    public byte e;
    public byte f;
    public byte g;
    public byte h;
    public short i;
    public short j;
    public short k;
    public fz[] l;
    public static final byte m = 0;
    public static final byte n = 1;
    public static final byte o = 2;
    public static final byte p = 0;
    public static final byte q = 1;
    public static final byte r = 2;
    public static final byte s = 3;
    public byte t;
    public String[] u;

    public void a() {
    }

    public void a(n n2, int n3, int n4, int n5) {
        fj fj2 = cb.h(this.f);
        if (fj2.a != null) {
            n2.a(fj2.a, n3, n4, n5, true);
        } else {
            n2.a(ez.hi, 0, er.at % 12 * 16, 16, 16, 0, n3, n4, n5, true);
        }
    }

    public void b(n n2, int n3, int n4, int n5) {
        fj fj2 = cb.h(this.f);
        if (fj2.a != null) {
            n2.a(fj2.a, 1, 1, 18, 18, 0, n3, n4, n5, false);
        } else {
            n2.a(ez.hi, 0, er.at % 12 * 16, 16, 16, 0, n3, n4, n5, false);
        }
    }

    public String[] b() {
        block10: {
            if (this.u != null) break block10;
            if (cy.g.bM < this.j) {
                String[] stringArray = m.x.b(this.d, dx.al > 0 ? dx.al - 10 : 126);
                this.u = new String[stringArray.length + 1];
                if (cy.g.bM < this.j) {
                    this.u[0] = fr.bF + fr.ai + this.j;
                }
                for (int i2 = 1; i2 < this.u.length; ++i2) {
                    this.u[i2] = stringArray[i2 - 1];
                }
            } else {
                int n2;
                int n3;
                int n4 = cm.N[this.b];
                if (n4 > 0) {
                    n4 += cm.O[this.b];
                }
                if ((n3 = n4 - 1) < 0) {
                    n3 = 0;
                }
                if (this.b == 0 || n3 >= 15) {
                    n3 = 0;
                }
                fz fz2 = this.l[n3];
                String[] stringArray = fz2.b();
                String[] stringArray2 = this.a(n3, cm.N[this.b] == 0);
                int n5 = stringArray.length + stringArray2.length + fz2.k.length;
                this.u = new String[n5];
                n5 = 0;
                for (n2 = 0; n2 < stringArray2.length; ++n2) {
                    this.u[n5] = stringArray2[n2];
                    ++n5;
                }
                for (n2 = 0; n2 < stringArray.length; ++n2) {
                    this.u[n5] = stringArray[n2];
                    ++n5;
                }
                for (n2 = 0; n2 < fz2.k.length; ++n2) {
                    this.u[n5] = ax.d[fz2.k[n2].a] + ": " + ax.a((int)ax.f[fz2.k[n2].a], fz2.k[n2].b);
                    ++n5;
                }
            }
        }
        return this.u;
    }

    public String[] a(int n2, boolean bl2) {
        String[] stringArray = null;
        int n3 = 0;
        String[] stringArray2 = m.x.b(this.d, dx.al > 0 ? dx.al - 10 : 126);
        n3 += stringArray2.length + 1;
        if (bl2) {
            ++n3;
        } else if (cm.N[this.b] < 10 && this.b != 0) {
            ++n3;
        }
        if (this.e == 1) {
            ++n3;
        }
        if (this.l[n2].f > 0) {
            ++n3;
        }
        stringArray = new String[n3];
        n3 = 0;
        if (bl2) {
            stringArray[n3] = fr.bE;
            ++n3;
        } else if (cm.N[this.b] < 10 && this.b != 0) {
            stringArray[n3] = fr.eH + this.l[n2].e;
            ++n3;
        }
        String string = "[" + fr.bX + fr.bV + "]";
        if (this.e == 1) {
            string = "[" + fr.bX + fr.bU + "]";
        } else if (this.e == 2) {
            string = "[" + fr.bX + fr.bW + "]";
        }
        stringArray[n3] = string;
        ++n3;
        for (int i2 = 0; i2 < stringArray2.length; ++i2) {
            stringArray[n3] = stringArray2[i2];
            ++n3;
        }
        if (this.e == 1) {
            String string2 = fr.dw + " : ";
            switch (this.g) {
                case 0: {
                    string2 = string2 + fr.bR;
                    break;
                }
                case 1: {
                    string2 = string2 + fr.bQ;
                    break;
                }
                case 2: {
                    string2 = string2 + fr.bS;
                    break;
                }
                case 3: {
                    string2 = string2 + fr.bT;
                }
            }
            stringArray[n3++] = string2;
        }
        if (this.l[n2].f > 0) {
            stringArray[n3++] = fr.bO + this.l[n2].f;
        }
        return stringArray;
    }

    public static void c() {
        for (int i2 = 0; i2 < en.bd.a(); ++i2) {
            gc gc2 = (gc)en.bd.a(i2);
            gc2.u = null;
        }
    }
}

