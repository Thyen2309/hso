/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.util.Enumeration;

public class x
extends ex {
    af a;
    int b = 0;
    boolean c = true;
    boolean d = false;
    int e;
    int f;
    int g;
    long h;
    public boolean i;
    int j = -1;
    int k = -1;
    public static long l = 0L;
    public static long m = 0L;
    public static long n = 0L;
    public static long o = 0L;
    public static long p;
    public long q;
    public short r;
    byte s = 0;
    public static o t;
    public int u;
    public int v;
    public byte w;

    public x(String string, String string2) {
        this.x = 1;
        String[] stringArray = m.a(string2, ";");
        this.D = Short.parseShort(stringArray[0]);
        this.E = Short.parseShort(stringArray[1]);
        this.H = Integer.parseInt(stringArray[2]) * ge.C;
        this.I = Integer.parseInt(stringArray[3]) * ge.C;
        this.F = Integer.parseInt(stringArray[4]);
        this.G = Integer.parseInt(stringArray[5]);
        this.e = Integer.parseInt(stringArray[6]);
        this.f = Integer.parseInt(stringArray[7]);
        this.J = 70;
        this.K = 70;
        this.b((byte[])null);
    }

    public x(int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        this.x = 1;
        this.D = (short)n2;
        this.E = (short)n2;
        this.H = n3;
        this.I = n4;
        this.F = n5;
        this.G = n6;
        this.e = n7;
        this.f = n8;
        this.J = 70;
        this.K = 70;
        this.u = 0;
        this.v = 0;
        this.b((byte[])null);
    }

    public x(int n2, int n3, int n4, int n5, int n6, int n7, int n8, byte[] byArray, long l2, byte by2, int n9, int n10) {
        this.s = 1;
        this.x = (byte)2;
        this.D = (short)n2;
        this.E = (short)n2;
        this.H = n3;
        this.I = n4;
        this.F = n5;
        this.G = n6;
        this.e = n7;
        this.f = n8;
        this.J = 70;
        this.K = 70;
        this.q = l2;
        this.w = by2;
        this.u = n9;
        this.v = n10;
        this.a(byArray);
    }

    public x(int n2, int n3, int n4, int n5, int n6, int n7, int n8, byte[] byArray) {
        this.s = 1;
        this.x = 1;
        this.D = (short)n2;
        this.E = (short)n2;
        this.H = n3;
        this.I = n4;
        this.F = n5;
        this.G = n6;
        this.e = n7;
        this.f = n8;
        this.J = 70;
        this.K = 70;
        this.u = 0;
        this.v = 0;
        this.a(byArray);
    }

    public x(int n2, int n3, int n4, byte[] byArray) {
        this.s = 1;
        this.x = (byte)3;
        this.D = (short)n2;
        this.E = (short)n2;
        this.H = n3;
        this.I = n4;
        this.J = 70;
        this.K = 70;
        this.u = 0;
        this.v = 0;
        this.a(byArray);
    }

    public byte[] a() {
        byte[] byArray = null;
        try {
            byte[] byArray2 = fa.a("data_eff" + this.E);
            if (byArray2 != null) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray2);
                DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
                byArray = new byte[dataInputStream.readShort()];
                dataInputStream.read(byArray);
                dataInputStream.close();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return byArray;
    }

    public x(int n2, int n3, int n4, int n5, int n6, int n7, int n8, byte[] byArray, short s2) {
        this.s = 1;
        this.x = 1;
        this.D = (short)n2;
        this.E = (short)n2;
        this.H = n3;
        this.I = n4;
        this.F = n5;
        this.G = n6;
        this.e = n7;
        this.f = n8;
        this.J = 70;
        this.K = 70;
        this.u = 0;
        this.v = 0;
        this.r = s2;
        this.a(byArray);
    }

    public void a(byte[] byArray) {
        if (byArray != null && byArray.length > 0) {
            this.a = this.a(this.E, byArray);
            this.h = er.au;
            this.c = true;
            this.d = true;
            this.e();
        } else {
            w w2 = (w)t.a("" + this.E);
            if (w2 == null) {
                byte[] byArray2 = this.a();
                if (byArray2 != null && byArray2.length > 0) {
                    w2 = new w(this.E);
                    w2.a(byArray2);
                    t.a(this.E + "", w2);
                    this.a = this.a(this.E, w2.a);
                    this.h = er.au;
                    this.c = true;
                    this.d = true;
                    w2.c = (int)(s.a() / 1000L);
                    this.e();
                } else {
                    w2 = new w(this.E);
                    t.a(this.E + "", w2);
                    eu.a(this.E);
                    w2.c = (int)(s.a() / 1000L);
                }
            }
            if (w2 != null && w2.a != null && w2.a.length > 0) {
                this.a = this.a(this.E, w2.a);
                this.h = er.au;
                this.c = true;
                this.d = true;
                this.e();
            }
        }
    }

    public void b(byte[] byArray) {
        this.a = this.a(this.E, byArray);
        this.h = er.au;
        this.c = true;
        this.d = true;
        this.e();
    }

    public void a(n n2) {
        if (this.s == 1 && !this.d) {
            this.a((byte[])null);
            return;
        }
        try {
            if (this.a != null && this.c) {
                short s2 = this.a.d[this.g];
                int n3 = this.a.c[s2].a.length;
                for (int i2 = 0; i2 < n3; ++i2) {
                    fl fl2 = (fl)this.a.b.a("" + this.a.c[s2].a[i2].c);
                    p p2 = eu.a(this.E);
                    if (fl2 == null || p2 == null || p2.a == null) continue;
                    n2.a(p2, fl2.a, fl2.b, fl2.c, fl2.d, 0, this.H + this.F + this.a.c[s2].a[i2].a, this.I + this.G + this.a.c[s2].a[i2].b, 0, false);
                }
            }
        }
        catch (Exception exception) {
            s.b("paint effauto null img1: " + exception.toString());
            this.c = false;
            this.d = false;
        }
    }

    public void b(n n2) {
        if (this.s == 1 && !this.d) {
            this.a((byte[])null);
            return;
        }
        if (this.x == 3) {
            try {
                if (this.a != null && this.c) {
                    short s2 = this.a.d[this.g];
                    int n3 = this.a.c[s2].a.length;
                    for (int i2 = 0; i2 < n3; ++i2) {
                        fl fl2 = (fl)this.a.b.a("" + this.a.c[s2].a[i2].c);
                        p p2 = eu.a(this.E);
                        if (fl2 == null || p2 == null || p2.a == null) continue;
                        n2.a(p2, fl2.a, fl2.b, fl2.c, fl2.d, 0, this.H + this.F + this.a.c[s2].a[i2].a, this.I + this.G + this.a.c[s2].a[i2].b, 0, false);
                    }
                }
            }
            catch (Exception exception) {
                s.b("paint effauto null img1: " + exception.toString());
                this.c = false;
                this.d = false;
            }
            return;
        }
        if (this.x == 4) {
            this.a(n2);
            return;
        }
        if (!(!er.J && this.d && ge.x != ge.z || cy.t.p())) {
            return;
        }
        try {
            if (this.a != null && this.c) {
                short s3 = this.a.d[this.g];
                int n4 = this.a.c[s3].a.length;
                for (int i3 = 0; i3 < n4; ++i3) {
                    fl fl3 = (fl)this.a.b.a("" + this.a.c[s3].a[i3].c);
                    p p3 = eu.a(this.E);
                    if (fl3 == null || p3 == null || p3.a == null) continue;
                    n2.a(p3, fl3.a, fl3.b, fl3.c, fl3.d, 0, this.H + this.F + this.a.c[s3].a[i3].a, this.I + this.G + this.a.c[s3].a[i3].b, 0, false);
                }
            }
        }
        catch (Exception exception) {
            s.b("paint effauto null img1: " + this.E + " " + exception.toString() + " " + this.a.d.length);
            this.c = false;
            this.d = false;
        }
    }

    public void a(n n2, int n3, int n4) {
        if (this.s == 1 && !this.d) {
            this.a((byte[])null);
            return;
        }
        if (er.J || !this.d || ge.x == ge.z) {
            return;
        }
        try {
            if (this.a != null && this.c) {
                short s2 = this.a.d[this.g];
                int n5 = this.a.c[s2].a.length;
                for (int i2 = 0; i2 < n5; ++i2) {
                    fl fl2 = (fl)this.a.b.a("" + this.a.c[s2].a[i2].c);
                    p p2 = eu.a(this.E);
                    if (fl2 == null || p2 == null || p2.a == null) continue;
                    n2.a(p2, fl2.a, fl2.b, fl2.c, fl2.d, 0, n3 + this.F + this.a.c[s2].a[i2].a + this.u, n4 + this.G + this.a.c[s2].a[i2].b + this.v, 0, false);
                }
            }
        }
        catch (Exception exception) {
            s.b("paint effauto null img " + this.E + " " + exception.toString());
            this.c = false;
            this.d = false;
        }
    }

    public boolean b() {
        return this.q - s.a() > 0L && this.w == 1;
    }

    public boolean c() {
        return this.q - s.a() > 0L && this.w == 2;
    }

    public void d() {
        if (this.s == 1 && !this.d) {
            return;
        }
        try {
            if (this.x == 3) {
                ++this.g;
                if (this.g >= this.a.d.length - 1) {
                    this.g = 0;
                    this.i = true;
                }
                return;
            }
            if (!(!er.J && this.d && ge.x != ge.z || cy.t.p())) {
                return;
            }
            if (this.x == 2 && this.q - s.a() < 0L) {
                this.i = true;
            }
            if (this.E == 51) {
                ++this.g;
                if (this.g >= this.a.d.length - 1) {
                    this.g = this.a.d.length - 1;
                }
            } else if (this.g >= this.a.d.length - 1) {
                switch (this.e) {
                    case 0: {
                        ++this.b;
                        this.c = false;
                        if (this.b < this.f) break;
                        this.b = 0;
                        this.c = true;
                        this.g = 0;
                        break;
                    }
                    case 1: {
                        this.g = 0;
                        break;
                    }
                    case 2: {
                        this.c = false;
                        if (er.at % 5 != 0 || (er.au - this.h) / 1000L <= (long)this.f) break;
                        this.h = er.au;
                        this.g = 0;
                        this.c = true;
                        break;
                    }
                    case 3: {
                        if (this.r > 0 && fa.g(this.f) == 0) {
                            this.r = (short)(this.r - 1);
                            this.g = 0;
                            break;
                        }
                        if (this.r > 0) break;
                        this.i = true;
                        this.c = false;
                        this.d = false;
                        break;
                    }
                    case 4: {
                        if (fa.g(this.f) != 0) break;
                        this.g = 0;
                        if (this.j < 0 || fa.g(this.k) != 0 || !this.g()) break;
                        r.b(this.j, r.b);
                    }
                }
            } else {
                ++this.g;
            }
        }
        catch (Exception exception) {
            s.b("eff=" + this.E + exception.toString());
            this.c = false;
            this.d = false;
        }
        this.h();
    }

    private void h() {
        if (this.j == 48) {
            if (fa.g(this.k) == 0 && this.g()) {
                r.b(this.j, r.b);
            }
        } else if (this.j == 49) {
            if (this.g == 35 || this.g == 43) {
                if (this.g()) {
                    r.b(49, r.b);
                }
            } else if (this.g == 125 && this.g()) {
                r.b(50, r.b);
            }
        } else if (this.j == 52) {
            if (this.g == 50 && this.g()) {
                r.b(52, r.b);
            }
        } else if (this.j == 54) {
            if (this.g % 5 == 0 && this.g() && (er.au - n) / 100L > 48L) {
                r.b(this.j, r.b);
                n = er.au;
            }
        } else if (this.j == 53) {
            if (this.g % 5 == 0 && this.g() && (er.au - l) / 100L > 68L && er.b == er.e) {
                r.b(this.j, r.b);
                l = er.au;
            }
        } else if (this.j == 55) {
            if (this.g % 5 == 0 && this.g() && (er.au - m) / 100L > 28L) {
                r.b(this.j, r.b);
                m = er.au;
            }
        } else if (this.j == 50) {
            if (this.g == 30 && this.g()) {
                r.b(50, r.b);
            }
        } else if (this.j == 56 && this.g % 5 == 0 && this.g() && (er.au - o) / 100L > 48L) {
            r.b(this.j, r.b);
            o = er.au;
        }
    }

    public af a(int n2, byte[] byArray) {
        af af2 = (af)af.a.a("" + n2);
        if (af2 == null) {
            af2 = new af(n2, byArray);
            af.a.a(n2 + "", af2);
        }
        return af2;
    }

    public static p a(int n2) {
        p p2 = new p();
        p = er.au;
        gr.a().a((byte)111, (short)n2);
        return p2;
    }

    public void e() {
        switch (this.E) {
            case 7: {
                this.j = 48;
                this.k = 200;
                break;
            }
            case 29: {
                this.j = 47;
                this.k = 3;
                break;
            }
            case 11: {
                this.j = 49;
                this.k = 2;
                break;
            }
            case 9: 
            case 12: {
                this.j = 52;
                this.k = 2;
                break;
            }
            case 28: {
                this.j = 54;
                this.k = 2;
                break;
            }
            case 0: 
            case 15: 
            case 17: 
            case 18: 
            case 30: 
            case 32: {
                this.j = 53;
                this.k = 2;
                break;
            }
            case 19: 
            case 20: 
            case 31: {
                this.j = 55;
                this.k = 2;
                break;
            }
            case 6: {
                this.j = 50;
                this.k = 2;
                break;
            }
            case 22: {
                this.j = 56;
                this.k = 2;
                break;
            }
        }
    }

    public void b(int n2) {
        this.L = (short)n2;
    }

    public static void f() {
        Enumeration enumeration = t.c();
        while (enumeration.hasMoreElements()) {
            String string = (String)enumeration.nextElement();
            w w2 = (w)t.a(string);
            if ((er.au - w2.c) / 1000L <= 60L) continue;
            t.c(string);
        }
    }

    static {
        t = new o();
    }
}

