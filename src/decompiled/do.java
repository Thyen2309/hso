/*
 * Decompiled with CFR 0.152.
 */
public class do {
    public t a = new t("ChatDetail vecDetail");
    String b;
    String c;
    byte d = (byte)-1;
    boolean e = false;
    public j f;
    public byte g = 0;
    public static final byte h = 0;
    public static final byte i = 1;
    public static final byte j = 2;
    int k = 0;
    int l = 0;
    byte m = 0;
    public static final byte n = 0;
    public static final byte o = 1;

    public do(String string, byte by2) {
        this.b = string;
        this.g = by2;
        if (this.g == 0) {
            this.f = new j(er.i.v + 5, er.i.w + er.i.u - (j.b() + 5), er.i.t - 10);
            this.f.aa = false;
        } else if (this.g == 2) {
            this.c = string;
            this.b = fr.bk;
        }
        this.m = string.compareTo(fr.fT) == 0 || string.compareTo(fr.dg) == 0 || string.compareTo(fr.fS) == 0 ? (byte)1 : 0;
    }

    public void a(String string, String string2) {
        if (string.length() > 0) {
            String[] stringArray = m.x.b(string, er.i.t - er.i.F * 2 - 8);
            bn[] bnArray = this.a(stringArray, this.b(string2));
            if (bnArray != null) {
                for (int i2 = 0; i2 < bnArray.length; ++i2) {
                    this.a.a(bnArray[i2]);
                }
            }
            this.a();
            if (this.k > 0 && er.y != null && er.y == er.i && dy.k != null && dy.k == this) {
                er.i.b(stringArray.length);
            }
            if (dy.k != null && dy.k != this && this.b.compareTo(fr.dg) != 0) {
                this.e = true;
                this.d = (byte)fa.d(1, 11);
            }
        }
    }

    public void a(String string) {
        String string2 = "";
        if (this.f != null) {
            string2 = this.f.l();
        }
        if (string2.length() > 0) {
            String[] stringArray = m.x.b(cy.g.cX + ": " + string2, er.i.t - er.i.F * 2 - 8);
            bn[] bnArray = this.a(stringArray, this.b(string));
            if (bnArray != null) {
                for (int i2 = 0; i2 < bnArray.length; ++i2) {
                    this.a.a(bnArray[i2]);
                }
            }
            this.a();
            if (dy.k != null && dy.k == this) {
                er.i.b(stringArray.length);
            }
            gr.a().a(this.b, string2);
        }
        if (this.f != null) {
            this.f.b("");
        }
    }

    public void a() {
        this.k = this.a.a() * er.aj - (er.i.u - dx.aa - 10 - (this.g == 0 ? j.b() + 2 : 0));
        if (this.k < 0) {
            this.k = 0;
        }
    }

    public bn[] a(String[] stringArray, byte by2) {
        if (stringArray == null || stringArray.length == 0) {
            return null;
        }
        bn[] bnArray = new bn[stringArray.length];
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            bnArray[i2] = new bn(stringArray[i2], by2);
        }
        return bnArray;
    }

    private byte b(String string) {
        byte by2 = 0;
        if (this.m == 1) {
            by2 = this.l % 2 == 0 ? (byte)0 : 5;
            ++this.l;
        } else {
            by2 = string.compareTo(cy.g.cX) == 0 ? (byte)5 : 0;
        }
        return by2;
    }
}

