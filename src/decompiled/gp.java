/*
 * Decompiled with CFR 0.152.
 */
public class gp {
    public static gp a;
    public static boolean b;
    public static long c;
    public static boolean d;

    public static gp a() {
        if (a == null) {
            a = new gp();
        }
        return a;
    }

    public void b() {
    }

    public void c() {
    }

    public static void d() {
        s.c("mat ket noi");
        t t2 = new t("GlobalLogicHandler vec");
        if (di.k && er.b != er.d && er.b != er.f) {
            t2.a(new eo(fr.dt, 0));
        }
        t2.a(new eo(fr.co, 6));
        er.a(fr.cO, t2);
        e.a().c();
        if (!d) {
            b = true;
            c = s.a() + 30000L;
        } else {
            b = false;
            c = 0L;
        }
        if (cy.ar) {
            b = false;
            c = 0L;
        }
        if (cy.g != null) {
            cy.g.ad();
            if (cm.p == 1) {
                cm.aK();
            }
        }
    }

    static {
        b = false;
        c = s.a();
        d = false;
    }
}

