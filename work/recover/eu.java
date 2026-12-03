/*
 * Decompiled with CFR 0.152.
 */
import java.util.Enumeration;

public class eu {
    public static o a = new o();
    public long b;
    int c;
    public p d;

    public eu(int n2) {
        this.c = n2;
        this.d = p.c("/effauto/eff_" + n2 + ".png");
        if (this.d == null || this.d.a == null) {
            this.d = x.a(n2);
        }
        this.b = er.au;
    }

    public static void a() {
        Enumeration enumeration = a.c();
        while (enumeration.hasMoreElements()) {
            String string = (String)enumeration.nextElement();
            eu eu2 = (eu)a.a(string);
            if ((er.au - eu2.b) / 1000L <= 60L) continue;
            if (eu2.d != null) {
                eu2.d.a();
            }
            a.c(string);
        }
    }

    public static p a(int n2) {
        eu eu2 = (eu)a.a("" + n2);
        if (eu2 == null) {
            eu2 = new eu(n2);
            a.a("" + n2, eu2);
            if (eu2 == null || eu2.d == null) {
                gr.a().a((byte)111, (short)n2);
            }
        } else {
            eu2.b = er.au;
        }
        return eu2.d;
    }

    public static p b(int n2) {
        eu eu2 = (eu)a.a("" + n2);
        if (eu2 == null) {
            eu2 = new eu(n2);
            a.a("" + n2, eu2);
            if (eu2 == null || eu2.d == null) {
                gr.a().a((byte)7, (short)n2);
            }
        } else {
            eu2.b = er.au;
        }
        return eu2.d;
    }

    public static void b() {
        Enumeration enumeration = a.c();
        while (enumeration.hasMoreElements()) {
            String string = (String)enumeration.nextElement();
            Object object = a.a(string);
            eu eu2 = null;
            if (object != null) {
                eu2 = (eu)object;
            }
            if (eu2 == null || eu2.d == null) continue;
            eu2.d.a();
        }
        a.a();
    }
}

