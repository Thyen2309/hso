/*
 * Decompiled with CFR 0.152.
 */
import java.util.Enumeration;

public class et {
    public static o a = new o();
    public static long b = 0L;
    public long c;
    public int d;
    public p e;

    public et(int n2) {
        this.d = n2;
        this.e = p.c("/eff/g" + n2 + ".png");
        if (this.e == null || this.e.a == null) {
            this.e = et.b(n2);
        }
        this.c = er.au;
    }

    public et() {
    }

    public et(int n2, p p2) {
        this.d = n2;
        this.e = p2;
        this.c = er.au;
    }

    public static p a(int n2) {
        et et2 = (et)a.a("" + n2);
        if (et2 == null) {
            et2 = new et(n2);
            a.a("" + n2, et2);
        } else {
            et2.c = er.au;
        }
        return et2.e;
    }

    public static void a() {
        Enumeration enumeration = a.c();
        while (enumeration.hasMoreElements()) {
            String string = (String)enumeration.nextElement();
            et et2 = (et)a.a(string);
            if ((er.au - et2.c) / 1000L <= 60L) continue;
            if (et2.e != null) {
                et2.e.a();
            }
            a.c(string);
        }
    }

    public static void b() {
        Enumeration enumeration = a.c();
        while (enumeration.hasMoreElements()) {
            String string = (String)enumeration.nextElement();
            Object object = a.a(string);
            et et2 = null;
            if (object != null) {
                et2 = (et)object;
            }
            if (et2 == null || et2.e == null) continue;
            et2.e.a();
        }
        a.a();
    }

    public static p b(int n2) {
        p p2 = new p();
        b = er.au;
        gr.a().a((byte)110, (short)n2);
        return p2;
    }
}

