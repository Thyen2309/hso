/*
 * Decompiled with CFR 0.152.
 */
public class bk {
    public String a;
    public t b = new t("MainParty vecPartys");
    public boolean c = false;

    public bk(String string, short s2, int n2, byte by2) {
        this.a = string;
        this.b.b();
        this.c = false;
        this.a(string, s2, n2, by2);
    }

    public void a(String string, short s2, int n2, byte by2) {
        cc cc2 = new cc(string, s2, n2, by2);
        cc2.h = 10;
        cc2.g = 10;
        this.b.a(cc2);
    }

    public void a(String string) {
        for (int i2 = 0; i2 < this.b.a(); ++i2) {
            cc cc2 = (cc)this.b.a(i2);
            if (cc2.b.compareTo(string) != 0) continue;
            cc2.i = true;
            break;
        }
    }

    public void a(String string, int n2, int n3, int n4, int n5) {
        for (int i2 = 0; i2 < this.b.a(); ++i2) {
            cc cc2 = (cc)this.b.a(i2);
            if (cc2.b.compareTo(string) != 0) continue;
            cc2.e = n2;
            cc2.f = n3;
            if (n4 > n5) {
                n4 = n5;
            }
            cc2.g = n4;
            cc2.h = n5;
            break;
        }
    }

    public boolean a() {
        if (this.c) {
            this.b.b();
            return true;
        }
        for (int i2 = 0; i2 < this.b.a(); ++i2) {
            cc cc2 = (cc)this.b.a(i2);
            if (!cc2.i) continue;
            this.b.d(cc2);
            --i2;
        }
        return false;
    }

    public void b() {
        Object object;
        int n2;
        for (n2 = 0; n2 < this.b.a(); ++n2) {
            object = (cc)this.b.a(n2);
            ((cc)object).j = false;
        }
        block1: for (n2 = 0; n2 < cy.k.a(); ++n2) {
            object = (bj)cy.k.a(n2);
            if (((bj)object).cQ != 0 || object == cy.g) continue;
            ((bj)object).dv = false;
            for (int i2 = 0; i2 < this.b.a(); ++i2) {
                cc cc2 = (cc)this.b.a(i2);
                if (cc2.j || cc2.b.compareTo(((bj)object).cX) != 0) continue;
                ((bj)object).dv = true;
                cc2.j = true;
                continue block1;
            }
        }
    }

    public void a(bj bj2) {
        for (int i2 = 0; i2 < this.b.a(); ++i2) {
            cc cc2 = (cc)this.b.a(i2);
            if (cc2.b.compareTo(bj2.cX) != 0) continue;
            bj2.dv = true;
            break;
        }
    }
}

