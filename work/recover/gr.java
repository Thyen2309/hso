/*
 * Decompiled with CFR 0.152.
 */
public class gr
extends gn {
    protected static gr bk;
    long bl;

    public static gr a() {
        if (bk == null) {
            bk = new gr();
        }
        return bk;
    }

    public void a(String string, String string2, String string3, String string4, String string5, String string6, int n2, byte by2) {
        this.a((byte)1);
        try {
            this.b.c().writeUTF(string);
            this.b.c().writeUTF(string2);
            this.b.c().writeUTF(string3);
            this.b.c().writeUTF(string4);
            this.b.c().writeUTF(string5);
            this.b.c().writeUTF(string6);
            this.b.c().writeByte(n.b);
            this.b.c().writeByte(er.M);
            this.b.c().writeInt(n2);
            this.b.c().writeByte(by2);
            this.b.c().writeByte((byte)(j.E ? 1 : 0));
            this.b.c().writeByte(er.O);
            this.b.c().writeByte(dd.r);
            this.b.c().writeByte(er.J ? 1 : 0);
            this.b.c().writeShort(er.Q);
            this.b.c().writeUTF(er.N);
            gp.b = false;
            gp.c = 0L;
            gp.d = false;
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
        if (n2 == -1) {
            er.a(fr.cp, new eo(fr.ac, 7));
            er.V = s.a();
        } else {
            er.a(fr.dT, new eo(fr.ac, 7));
        }
    }

    public void b() {
    }

    public void a(short s2, short s3) {
        this.a((byte)4);
        try {
            this.b.c().writeShort(s2);
            this.b.c().writeShort(s3);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void a(short s2) {
        this.a((byte)5);
        try {
            this.b.c().writeShort(s2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void a(byte by2, String string, byte by3) {
        this.a((byte)-93);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeUTF(string);
            this.b.c().writeByte(by3);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void b(short s2) {
        this.a((byte)-44);
        try {
            this.b.c().writeShort(s2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void c(short s2) {
        this.a((byte)7);
        try {
            this.b.c().writeShort(s2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void c() {
        this.a((byte)12);
        this.d();
    }

    public void a(t t2, byte by2) {
        this.a((byte)9);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeByte(t2.a());
            for (int i2 = 0; i2 < t2.a(); ++i2) {
                cd cd2 = (cd)t2.a(i2);
                this.b.c().writeShort(cd2.a);
            }
            fy.f();
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void a(short s2, String[] stringArray) {
        this.a((byte)-53);
        try {
            this.b.c().writeShort(s2);
            this.b.c().writeByte(stringArray.length);
            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                this.b.c().writeUTF(stringArray[i2]);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void a(byte by2, short s2) {
        if (er.b == er.k) {
            // empty if block
        }
        this.a((byte)-52);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeShort(s2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void d(short s2) {
        this.a((byte)-49);
        try {
            this.b.c().writeShort(s2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void e(short s2) {
        this.a((byte)-51);
        try {
            this.b.c().writeShort(s2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void a(byte by2, String string, byte by3, byte by4, byte by5, byte by6) {
        this.a((byte)14);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeUTF(string);
            this.b.c().writeByte(by3);
            this.b.c().writeByte(by4);
            this.b.c().writeByte(by5);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void a(byte by2, int n2) {
        this.a((byte)13);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeInt(n2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
        er.a(fr.aQ, null);
    }

    public void b(byte by2) {
        this.a((byte)23);
        try {
            this.b.c().writeByte(by2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void a(byte by2, short s2, short s3) {
        this.a((byte)24);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeShort(s2);
            this.b.c().writeShort(s3);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void a(short s2, byte by2, byte by3) {
        this.a((byte)52);
        try {
            this.b.c().writeShort(s2);
            this.b.c().writeByte(by3);
            this.b.c().writeByte(by2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
        if (cy.s.c_(0, -5)) {
            ++cy.s.b;
            cy.s.a((byte)0, (byte)0);
            cy.s.e();
        } else if (cy.s.c_(8, 10)) {
            er.l();
            cy.s.v = null;
            cy.s.d();
            cy.s.e();
            cy.s.b();
        }
    }

    public void b(short s2, byte by2, byte by3) {
        s.a("Gui command -30 idNPC = " + s2 + " , idMenu = " + by2 + " , index = " + by3);
        this.a((byte)-30);
        try {
            this.b.c().writeShort(s2);
            this.b.c().writeByte(by2);
            this.b.c().writeByte(by3);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void a(byte by2, byte by3) {
        this.a((byte)21);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeByte(by3);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void b(byte by2, byte by3) {
        this.a((byte)11);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeByte(by3);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void f(short s2) {
        this.a((byte)32);
        try {
            this.b.c().writeShort(s2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void a(byte by2, short s2, byte by3) {
        this.a((byte)18);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeShort(s2);
            this.b.c().writeByte(by3);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void a(short s2, byte by2) {
        this.a((byte)20);
        try {
            this.b.c().writeShort(s2);
            this.b.c().writeByte(by2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void a(byte by2, byte by3, short s2) {
        this.a((byte)22);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeByte(by3);
            this.b.c().writeShort(s2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void c(byte by2, byte by3) {
        this.a((byte)22);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeByte(by3);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void g(short s2) {
        this.a((byte)28);
        try {
            this.b.c().writeShort(s2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void c(byte by2) {
        this.a((byte)31);
        try {
            this.b.c().writeByte(by2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void b(String string) {
        if (string == null || string.trim().length() == 0) {
            return;
        }
        this.a((byte)27);
        try {
            this.b.c().writeUTF(string);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
        er.i.a(fr.dg, cy.g.cX + ": ", string, (byte)1, false);
    }

    public void a(String string, String string2) {
        if (string == null || string2 == null) {
            return;
        }
        this.a((byte)34);
        try {
            this.b.c().writeUTF(string);
            this.b.c().writeUTF(string2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void a(byte by2, String string) {
        this.a((byte)35);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeUTF(string);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void b(String string, String string2) {
        this.a((byte)39);
        try {
            this.b.c().writeUTF(string);
            this.b.c().writeUTF(string2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void b(byte by2, String string) {
        this.a((byte)48);
        try {
            this.b.c().writeByte(by2);
            if (by2 != 0 && by2 != 5 && by2 != 4) {
                this.b.c().writeUTF(string);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void a(byte by2, String string, byte by3, short s2, int n2) {
        this.a((byte)36);
        try {
            this.b.c().writeByte(by2);
            switch (by2) {
                case 0: 
                case 1: {
                    this.b.c().writeUTF(string);
                    break;
                }
                case 2: 
                case 3: {
                    this.b.c().writeByte(by3);
                    this.b.c().writeShort(s2);
                    break;
                }
                case 7: {
                    this.b.c().writeInt(n2);
                    break;
                }
                case 9: {
                    this.b.c().writeUTF(string);
                    break;
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void a(byte by2, byte by3, t t2) {
        this.a((byte)40);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeByte(by3);
            this.b.c().writeByte(t2.a());
            for (int i2 = 0; i2 < t2.a(); ++i2) {
                cd cd2 = (cd)t2.a(i2);
                this.b.c().writeShort(cd2.a);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void b(t t2, byte by2) {
        this.a((byte)6);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeByte(t2.a());
            for (int i2 = 0; i2 < t2.a(); ++i2) {
                cd cd2 = (cd)t2.a(i2);
                this.b.c().writeShort(cd2.a);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void d(byte by2) {
        this.a((byte)42);
        try {
            this.b.c().writeByte(by2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void a(String string, byte by2) {
        this.a((byte)49);
        try {
            this.b.c().writeUTF(string);
            this.b.c().writeByte(by2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void e(byte by2) {
        this.a((byte)51);
        try {
            this.b.c().writeByte(by2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void e() {
        this.a((byte)54);
        this.d();
    }

    public void a(byte by2, byte by3, byte[] byArray) {
        this.a((byte)55);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeByte(by3);
            int n2 = 0;
            if (byArray != null) {
                n2 = byArray.length;
            }
            this.b.c().writeShort(n2);
            for (int i2 = 0; i2 < n2; ++i2) {
                this.b.c().writeByte(byArray[i2]);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void f(byte by2) {
        this.a((byte)56);
        try {
            this.b.c().writeByte(by2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void g(byte by2) {
        this.a((byte)60);
        try {
            this.b.c().writeByte(by2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void h(byte by2) {
        this.a((byte)-28);
        try {
            this.b.c().writeByte(dh.W[by2]);
            s.c("so goi len" + by2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
        int n2 = bj.dO.a();
        if (n2 == 5) {
            bj.dO.b(0);
        }
        if (!er.I && j.E) {
            bj.dO.a("" + dh.X[by2]);
        } else {
            bj.dO.a("" + dh.W[by2]);
        }
        bj.dP = "";
        for (int i2 = 0; i2 < bj.dO.a(); ++i2) {
            bj.dP = bj.dP + bj.dO.a(i2);
        }
    }

    public void a(byte by2, short s2, byte by3, short s3) {
        this.a((byte)65);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeShort(s2);
            this.b.c().writeByte(by3);
            this.b.c().writeShort(s3);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void b(byte by2, short s2, byte by3, short s3) {
        s.a("Send desposit/withdraw pet message");
        this.a((byte)44);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeShort(s2);
            this.b.c().writeByte(by3);
            this.b.c().writeShort(s3);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void c(short s2, byte by2, byte by3) {
        this.a((byte)-32);
        try {
            this.b.c().writeShort(s2);
            this.b.c().writeByte(by2);
            this.b.c().writeByte(by3);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void i(byte by2) {
        this.a(by2);
        this.d();
    }

    public void b(byte by2, short s2, byte by3) {
        this.a((byte)67);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeShort(s2);
            this.b.c().writeByte(by3);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void a(byte by2, int n2, int n3, int n4, int n5) {
        this.a((byte)-100);
        try {
            switch (by2) {
                case 0: {
                    this.b.c().writeByte(by2);
                    this.b.c().writeShort(n2);
                    this.b.c().writeShort(n3);
                    this.b.c().writeShort(n4);
                    this.b.c().writeShort(n5);
                    break;
                }
                case 1: {
                    this.b.c().writeByte(by2);
                    this.b.c().writeShort(n2);
                    break;
                }
                case 2: {
                    this.b.c().writeByte(by2);
                    this.b.c().writeShort(n2);
                    this.b.c().writeShort(n3);
                    break;
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void b(byte by2, short s2) {
        this.a((byte)73);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeShort(s2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void j(byte by2) {
        this.a((byte)-97);
        try {
            this.b.c().writeByte(by2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void c(byte by2, String string) {
        this.a((byte)68);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeUTF(string);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void k(byte by2) {
        this.a((byte)69);
        try {
            this.b.c().writeByte(by2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void l(byte by2) {
        this.a((byte)69);
        try {
            this.b.c().writeByte(by2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void d(byte by2, String string) {
        this.a((byte)69);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeUTF(string);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void b(byte by2, int n2) {
        this.a((byte)69);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeInt(n2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void c(byte by2, int n2) {
        this.a((byte)69);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeInt(n2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void e(byte by2, String string) {
        this.a((byte)69);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeUTF(string);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void a(byte by2, byte by3, String string) {
        this.a((byte)69);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeByte(by3);
            this.b.c().writeUTF(string);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void f(byte by2, String string) {
        this.a((byte)69);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeUTF(string);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void g(byte by2, String string) {
        this.a((byte)69);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeUTF(string);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void c(String string) {
        this.a((byte)71);
        try {
            this.b.c().writeUTF(string);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void a(byte by2, int n2, short s2) {
        this.a((byte)77);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeInt(n2);
            this.b.c().writeShort(s2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void f() {
        this.a((byte)-57);
        try {
            this.b.c().writeByte(er.Q);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void a(short s2, short s3, byte by2, byte by3) {
        this.a((byte)45);
        try {
            this.b.c().writeShort(s2);
            this.b.c().writeShort(s3);
            this.b.c().writeByte(by2);
            this.b.c().writeByte(by3);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void c(byte by2, short s2) {
        this.a((byte)44);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeShort(s2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
        s.a("cho an pet");
    }

    public void d(String string) {
        this.a((byte)-76);
        try {
            this.b.c().writeUTF(string);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void d(byte by2, byte by3) {
        this.a((byte)-91);
        try {
            this.b.c().writeByte(by2);
            if (by2 == 1) {
                this.b.c().writeByte(by3);
            } else if (by2 == 2) {
                this.b.c().writeByte(by3);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void b(byte by2, byte by3, short s2) {
        this.a((byte)-91);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeByte(by3);
            this.b.c().writeShort(s2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void a(short s2, short s3, String[] stringArray) {
        this.a((byte)-31);
        try {
            this.b.c().writeShort(s2);
            this.b.c().writeShort(s3);
            int n2 = stringArray.length;
            this.b.c().writeByte(n2);
            for (int i2 = 0; i2 < n2; ++i2) {
                this.b.c().writeUTF(stringArray[i2]);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        this.d();
    }

    public void a(short s2, short s3, t t2) {
        this.a((byte)-31);
        try {
            this.b.c().writeShort(s2);
            this.b.c().writeShort(s3);
            int n2 = t2.a();
            this.b.c().writeByte(n2);
            for (int i2 = 0; i2 < n2; ++i2) {
                String string = (String)t2.a(i2);
                this.b.c().writeUTF(string);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        this.d();
    }

    public void m(byte by2) {
        this.a((byte)37);
        try {
            this.b.c().writeByte(by2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void n(byte by2) {
        this.a((byte)-98);
        try {
            this.b.c().writeByte(by2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void h(byte by2, String string) {
        this.a((byte)-101);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeUTF(string);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void a(int n2, t t2, String string, short s2, int n3, byte by2) {
        this.a((byte)-102);
        try {
            this.b.c().writeByte(n2);
            switch (n2) {
                case 0: {
                    this.b.c().writeByte(t2.a());
                    for (int i2 = 0; i2 < t2.a(); ++i2) {
                        ct ct2 = (ct)t2.a(i2);
                        if (ct2 == null) continue;
                        this.b.c().writeShort(ct2.b);
                        this.b.c().writeInt(ct2.a);
                        this.b.c().writeShort(ct2.c);
                        this.b.c().writeByte(ct2.d);
                    }
                    this.b.c().writeUTF(string);
                    break;
                }
                case 1: {
                    this.b.c().writeShort(s2);
                    break;
                }
                case 2: {
                    this.b.c().writeShort(n3);
                    this.b.c().writeShort(s2);
                    this.b.c().writeByte(by2);
                    break;
                }
                case 5: {
                    this.b.c().writeShort(s2);
                    this.b.c().writeShort(n3);
                }
            }
            this.d();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void d(byte by2, short s2) {
        this.a((byte)-103);
        try {
            this.b.c().writeByte(by2);
            switch (by2) {
                case 0: {
                    this.b.c().writeShort(s2);
                    break;
                }
                case 1: {
                    break;
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void h(short s2) {
        this.a((byte)-106);
        try {
            this.b.c().writeShort(s2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void c(byte by2, short s2, byte by3) {
        this.a((byte)-105);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeShort(s2);
            this.b.c().writeByte(by3);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void o(byte by2) {
        this.a((byte)-105);
        try {
            this.b.c().writeByte(by2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void i(short s2) {
        this.a((byte)-107);
        try {
            this.b.c().writeShort(s2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void a(byte by2, String string, String string2) {
        this.a((byte)-109);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeUTF(string);
            this.b.c().writeUTF(string2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void p(byte by2) {
        this.a((byte)-110);
        try {
            this.b.c().writeByte(by2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }

    public void a(String string, String string2, String string3) {
        this.a((byte)-75);
        try {
            this.b.c().writeUTF(string);
            this.b.c().writeUTF(string2);
            this.b.c().writeUTF(string3);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.d();
    }
}

