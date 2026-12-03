/*
 * Decompiled with CFR 0.152.
 */
import java.util.Enumeration;

public class au {
    public static int a = 0;
    private static au f;
    public static fe b;
    public static t c;
    public static o d;
    private boolean g = false;
    static byte e;

    public static au a() {
        return f == null ? (f = new au()) : f;
    }

    public void b() {
        if (!this.g) {
            au.c();
            au.d();
            this.g = true;
        }
    }

    public static void c() {
    }

    private static void a(byte[] byArray, byte[][] byArray2) {
    }

    public static void a(int n2, byte[] byArray) {
    }

    public static void a(byte by2, byte[] byArray) {
    }

    public static void d() {
    }

    public static void e() {
    }

    public static aw a(short s2, int n2) {
        aw aw2 = (aw)d.a(s2 + "");
        int n3 = s2 - a;
        if (aw2 == null) {
            aw2 = new aw();
            aw2.b = s2;
            aw2.d = true;
            d.a(s2 + "", aw2);
            if (aw2.a == null && s2 >= a) {
                try {
                    aw2.a = p.c("/imgDataEff/" + n3 + ".png");
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
            if (aw2.a == null && s.a() / 1000L - aw2.e > 30L) {
                gr.a().a((byte)n2, (short)n3);
            }
        } else {
            aw2.c = er.au;
        }
        return aw2;
    }

    public static void b(short s2, int n2) {
        aw aw2 = (aw)d.a(s2 + "");
        int n3 = s2 - a;
        if (aw2 == null) {
            aw2 = new aw();
            aw2.b = s2;
            aw2.d = true;
            d.a(s2 + "", aw2);
            if (aw2.a == null && s2 >= a) {
                try {
                    aw2.a = p.c("/imgDataEff/" + n3 + ".png");
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
            if (aw2.a == null && s.a() / 1000L - aw2.e > 30L) {
                gr.a().a((byte)n2, (short)n3);
            }
            aw2.c = (int)(s.a() / 1000L);
        }
    }

    public static void f() {
        Enumeration enumeration = d.c();
        while (enumeration.hasMoreElements()) {
            String string = (String)enumeration.nextElement();
            aw aw2 = (aw)d.a(string);
            if ((er.au - aw2.c) / 1000L <= 60L) continue;
            if (aw2.a != null) {
                aw2.a.a();
            }
            d.c(string);
        }
    }

    static {
        c = new t();
        d = new o();
        e = 0;
    }
}

