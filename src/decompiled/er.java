/*
 * Decompiled with CFR 0.152.
 */
import com.silverknight.TemMidlet;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;

public class er {
    com.silverknight.a a;
    public static df b;
    public static de c;
    public static dd d;
    public static cy e;
    public static dc f;
    public static dn g;
    public static dk h;
    public static dy i;
    public static cx j;
    public static di k;
    public static cw l;
    public static da m;
    public static cz n;
    public static ep o;
    public static cv p;
    public static gi q;
    public static fr r;
    n s = new n();
    public static fn t;
    public static ge u;
    public static gh v;
    public static er w;
    public static dv x;
    public static dv y;
    public static gs z;
    public static dx A;
    public static dm B;
    public static dm C;
    public static dm D;
    public static dm E;
    public static cu F;
    public static ey G;
    public static gj H;
    public static boolean I;
    public static boolean J;
    public static boolean K;
    public static boolean L;
    public static byte M;
    public static String N;
    public static byte O;
    public static byte P;
    public static short Q;
    public static long R;
    public static int S;
    public static int[] T;
    public static int[] U;
    public static long V;
    public static String W;
    public static boolean X;
    public static boolean Y;
    public static boolean Z;
    public static boolean aa;
    public static boolean ab;
    public static boolean ac;
    public static boolean ad;
    public static int ae;
    public static int af;
    public static int ag;
    public static int ah;
    public static int ai;
    public static int aj;
    public static int ak;
    public static int al;
    public static int am;
    public static int an;
    public static int ao;
    public static int ap;
    public static int aq;
    public static int ar;
    public static int as;
    public static int at;
    public static long au;
    public static boolean[] av;
    public static boolean[] aw;
    public static boolean[] ax;
    public static int ay;
    public static t az;
    public static boolean aA;
    public static long aB;
    public static int aC;

    public er() {
        DataInputStream dataInputStream;
        ByteArrayInputStream byteArrayInputStream;
        byte[] byArray;
        w = this;
        this.a = TemMidlet.temCanvas;
        M = 0;
        N = s.d();
        j.a_(0);
        this.s();
        fa.b();
        m.a();
        b.a();
        a.a();
        if (ae < 200 || af < 200) {
            K = true;
            if (dd.r == 1) {
                dd.r = (byte)2;
            }
            eo.w = 56;
        }
        an = 36;
        if (I) {
            an = 40;
            az = new t("GameCanvas listPoint");
            eo.x = 30;
            eo.w = 80;
            dz.ac = 58;
        } else if (K) {
            an = 30;
        }
        H = new gj();
        if (fa.a("isQty") != null) {
            j.E = true;
        }
        try {
            byArray = fa.a("isLowDevice");
            if (byArray != null) {
                byteArrayInputStream = new ByteArrayInputStream(byArray);
                dataInputStream = new DataInputStream(byteArrayInputStream);
                byte by2 = dataInputStream.readByte();
                J = by2 == 1;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            byArray = fa.a("isIndexRes");
            if (byArray != null) {
                byteArrayInputStream = new ByteArrayInputStream(byArray);
                dataInputStream = new DataInputStream(byteArrayInputStream);
                O = dataInputStream.readByte();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            Q = 0;
        }
        catch (Exception exception) {
            // empty catch block
        }
        P = 0;
        try {
            byArray = fa.a("isIndexServer");
            if (byArray != null) {
                P = byArray[0];
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        if (a.a) {
            P = 1;
            try {
                byArray = fa.a("isIndexServer");
                if (byArray != null) {
                    P = byArray[0];
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        if (b.a) {
            P = 0;
        }
        eq.a();
        df.aW = new fw();
        df.aX = new fw();
        u = new ge();
        v = new gh();
        d = new dd();
        e = new cy();
        f = new dc();
        g = new dn();
        z = new gs();
        A = new dx();
        B = new dm();
        E = new dm();
        i = new dy();
        k = new di();
        j = new cx();
        ga.j();
        c = new de();
        c.a();
        dk.b();
    }

    public static void a() {
        d.i();
        e.g();
        B.b();
        i.a();
        k.f();
        j.b();
        cy.s.a();
    }

    public void a(l l2) {
        this.s.a = l2.a;
        b.b(this.s);
        if (this.b()) {
            cy.t.f(this.s);
            cy.t.c(this.s);
        }
        if (y != null) {
            y.b(this.s);
        }
        if (x != null) {
            x.b(this.s);
        } else if (er.t.a) {
            t.a(this.s);
        } else if (dp.c) {
            dp.a().b(this.s);
        }
        er.a(this.s);
        if (ao > 0) {
            this.s.a(0);
            this.s.c(0, 0, ae, af, false);
        }
        if (aA) {
            m.w.a(this.s, "sv test", 10, af - 10, 0, false);
        }
    }

    public boolean b() {
        return b == E || b == e || b == B || b == C || b == D || b == g || b == F || b == n || b == j || b == p || b == gi.b() || b == db.b();
    }

    public void c() {
        if (++at > 10000) {
            at = 0;
        }
        if (at % 5 == 0) {
            au = s.a();
        }
        if (ao > 0) {
            ao -= af / 10;
        }
        if (this.b()) {
            cy.t.i();
            cy.t.f();
            cy.t.h();
            cy.t.g();
        }
        if (x != null) {
            x.h();
        } else if (er.t.a) {
            t.l();
            t.g();
        } else if (y != null) {
            y.h();
        } else if (dp.c) {
            dp.a().a_();
            dp.a().b_();
        } else {
            b.a_();
            b.b_();
        }
        b.h();
        ac = false;
        if (cy.af > 0 && --cy.af == 0) {
            cy.Z = false;
        }
        this.v();
    }

    public static void a(n n2) {
        n2.a(-n2.a(), -n2.b());
        n2.a(0, 0);
        n2.a(0, 0, ae, af);
    }

    public static void a(String string) {
        dz dz2 = new dz();
        dz2.a(string, new eo("Ok", -1), true);
        x = dz2;
    }

    public static void d() {
        ds ds2 = new ds();
        ds2.a(fr.hJ, 60, 1, "1.01%");
        x = ds2;
    }

    public static void a(String string, byte by2) {
        dz dz2 = new dz();
        dz2.a(string, new eo("Ok", by2), true);
        x = dz2;
    }

    public static void a(String string, String string2) {
        dz dz2 = new dz();
        dz2.a(string, string2, false);
        x = dz2;
    }

    public static void b(String string, String string2) {
        dz dz2 = new dz();
        dz2.a(string, new eo(fr.ac, -1), true, string2);
        x = dz2;
    }

    public static void a(String string, eo eo2) {
        dz dz2 = new dz();
        dz2.a(string, eo2);
        x = dz2;
    }

    public static void a(String string, t t2) {
        dz dz2 = new dz();
        dz2.a(string, t2);
        x = dz2;
    }

    public static void b(String string, eo eo2) {
        dz dz2 = new dz();
        dz2.a(string, eo2, true);
        x = dz2;
    }

    public static void c(String string, eo eo2) {
        dz dz2 = new dz();
        dz2.a(string, eo2, false);
        x = dz2;
    }

    public static void a(String string, String string2, int n2, int n3, byte by2) {
        dz dz2 = new dz();
        dz2.a(string, string2, n2, n3, by2);
        y = dz2;
    }

    public static void a(bl bl2) {
        dz dz2 = new dz();
        dz2.a(bl2);
        y = dz2;
    }

    public static void e() {
        dz dz2 = new dz();
        dz2.b();
        y = dz2;
    }

    public static void f() {
        dz dz2 = new dz();
        dz2.c();
        x = dz2;
    }

    public static void g() {
        dz dz2 = new dz();
        dz2.f();
        x = dz2;
    }

    public static void h() {
        dz dz2 = new dz();
        dz2.g();
        x = dz2;
    }

    public static void i() {
        dz dz2 = new dz();
        dz2.i();
        y = dz2;
    }

    public static void j() {
        i.j();
        i.b();
        y = i;
    }

    public static void a(String[] stringArray, eo eo2, short s2, short s3, String string) {
        dt dt2 = new dt();
        dt2.a(stringArray, eo2, s2, s3, string);
        y = dt2;
    }

    public static void a(String[] stringArray, eo eo2, short s2, short s3, String string, String[] stringArray2, byte by2) {
        er.l();
        dt dt2 = new dt();
        dt2.a(stringArray, eo2, s2, s3, string, stringArray2, by2);
        y = dt2;
    }

    public static void a(String string, short s2) {
        dz dz2 = new dz();
        dz2.a(string, s2);
        y = dz2;
    }

    public static void a(String string, String string2, bh[] bhArray, bh bh2) {
        dz dz2 = new dz();
        dz2.a(string, string2, bhArray, bh2);
        x = dz2;
    }

    public static void a(String string, String string2, bh[] bhArray, byte by2, byte by3) {
        if (string2 != null && string2.trim().length() == 0) {
            string2 = null;
        }
        dz dz2 = new dz();
        dz2.a(string, bhArray, string2, by2, by3);
        x = dz2;
    }

    public static void k() {
        dz dz2 = new dz();
        dz2.j();
        x = dz2;
    }

    public static void a(cj cj2, byte by2) {
        dz dz2 = new dz();
        dz2.a(cj2, by2);
        y = dz2;
        if (cj2 != null) {
            gr.a().c(em.bo, (short)cj2.V);
        }
    }

    public static void l() {
        x = null;
        y = null;
        er.o();
        er.n();
        if (cy.s.a >= 0) {
            cy.s.e = 20;
        }
    }

    public static void m() {
        x = null;
    }

    public static void b(String string) {
        er.w();
        if (string != null && string.length() > 0) {
            cy.l.a(string);
        }
    }

    public static void c(String string) {
        if (string != null && string.length() > 0) {
            if (m.w.a(string) > 140) {
                er.d(string);
            } else {
                cy.t.au = string;
                cy.t.m = 10;
                cy.t.k = 0;
            }
        }
    }

    public static void d(String string) {
        if (string != null && string.length() > 0) {
            cy.m.a(string);
        }
    }

    public void a(int n2) {
        dh.aD = au;
        dh.aC = true;
        if (x != null) {
            x.b_(n2);
        } else if (y != null) {
            y.b_(n2);
        } else if (dp.c) {
            dp.a().a(n2);
        } else {
            b.b(n2);
        }
        if (j.E) {
            if (ay == 114 || ay == 82) {
                er.ax[21] = true;
                er.av[21] = true;
            } else if (ay == 116 || ay == 84) {
                er.ax[23] = true;
                er.av[23] = true;
            } else if (ay == 121 || ay == 89) {
                er.ax[25] = true;
                er.av[25] = true;
            } else if (ay == 117 || ay == 85) {
                er.ax[27] = true;
                er.av[27] = true;
            } else if (ay == 105 || ay == 73) {
                er.ax[29] = true;
                er.av[29] = true;
            }
        }
        switch (n2) {
            case -1: {
                er.ax[2] = true;
                er.av[2] = true;
                return;
            }
            case -2: {
                er.ax[8] = true;
                er.av[8] = true;
                return;
            }
            case -3: {
                er.ax[4] = true;
                er.av[4] = true;
                return;
            }
            case -4: {
                er.ax[6] = true;
                er.av[6] = true;
                return;
            }
            case -5: 
            case 10: {
                er.ax[5] = true;
                er.av[5] = true;
                return;
            }
            case 48: 
            case 49: 
            case 50: 
            case 51: 
            case 52: 
            case 53: 
            case 54: 
            case 55: 
            case 56: 
            case 57: {
                er.ax[n2 - 28] = true;
                er.av[n2 - 28] = true;
                return;
            }
            case 42: {
                er.ax[10] = true;
                er.av[10] = true;
                return;
            }
            case 35: {
                er.ax[11] = true;
                er.av[11] = true;
                return;
            }
            case -6: {
                er.ax[12] = true;
                er.av[12] = true;
                return;
            }
            case -7: {
                er.ax[13] = true;
                er.av[13] = true;
                return;
            }
        }
    }

    public void b(int n2) {
        switch (n2) {
            case -1: {
                er.ax[2] = false;
                er.av[2] = false;
                return;
            }
            case -2: {
                er.ax[8] = false;
                er.av[8] = false;
                return;
            }
            case -3: {
                er.ax[4] = false;
                er.av[4] = false;
                return;
            }
            case -4: {
                er.ax[6] = false;
                er.av[6] = false;
                return;
            }
            case -5: 
            case 10: {
                er.ax[5] = false;
                er.av[5] = false;
                return;
            }
            case 48: 
            case 49: 
            case 50: 
            case 51: 
            case 52: 
            case 53: 
            case 54: 
            case 55: 
            case 56: 
            case 57: {
                er.ax[n2 - 28] = false;
                return;
            }
            case 42: {
                er.ax[10] = false;
                return;
            }
            case 35: {
                er.ax[11] = false;
                return;
            }
            case -6: {
                er.ax[12] = false;
                return;
            }
            case -7: {
                er.ax[13] = false;
                return;
            }
        }
    }

    public void c(int n2) {
        if (j.E && (n2 >= 48 && n2 <= 57 || n2 >= 65 && n2 <= 122 || n2 == 10 || n2 == 8 || n2 == 13 || n2 == 32)) {
            ay = n2;
        }
        this.a(n2);
    }

    public void d(int n2) {
        if (j.E) {
            ay = 0;
        }
        this.b(n2);
    }

    public static boolean e(int n2) {
        return av[n2];
    }

    public void a(int n2, int n3) {
        ap = n2 / n.b;
        aq = n3 / n.b;
        if (ab) {
            az.a(new fq(n2, n3));
        } else if (fa.f(ap - ar) >= 15 || fa.f(aq - as) >= 15) {
            ab = true;
        }
    }

    public void b(int n2, int n3) {
        dh.aD = au;
        dh.aC = true;
        Y = true;
        ab = false;
        aa = false;
        Z = false;
        ad = false;
        if (b == dg.f()) {
            ac = true;
        }
        ar = n2 / n.b;
        as = n3 / n.b;
        ap = n2 / n.b;
        aq = n3 / n.b;
    }

    public void c(int n2, int n3) {
        if (!ab && !ad) {
            aa = true;
        }
        er.o();
        er.n();
        Y = false;
        Z = true;
        ab = false;
        ac = true;
        ad = false;
        ap = n2 / n.b;
        aq = n3 / n.b;
    }

    public static void n() {
        Z = false;
        Y = false;
        for (int i2 = 0; i2 < 30; ++i2) {
            er.av[i2] = false;
        }
    }

    public static void f(int n2) {
        Z = false;
        Y = false;
        er.av[n2] = false;
    }

    public static void o() {
        Z = false;
        Y = false;
        for (int i2 = 0; i2 < 30; ++i2) {
            er.ax[i2] = false;
        }
    }

    public static void g(int n2) {
        Z = false;
        Y = false;
        er.ax[n2] = false;
    }

    public static void p() {
        Y = false;
        Z = false;
        for (int i2 = 0; i2 < 30; ++i2) {
            er.aw[i2] = false;
        }
    }

    public static void q() {
        er.o();
        er.n();
        er.p();
        aa = false;
        ab = false;
        ac = false;
        Y = false;
    }

    public static void r() {
        if (!e.a().b()) {
            if (dd.w != null) {
                e.a().a(dd.w, 19129);
            } else {
                if (P < 0 || P >= s.c.length || P >= T.length) {
                    return;
                }
                String string = s.c[P][1];
                int n2 = T[P];
                if (aA) {
                    string = "192.168.1.188";
                }
                e.a().a(string, n2);
            }
        }
    }

    public void s() {
        ae = com.silverknight.a.d;
        af = com.silverknight.a.e;
        ag = ae / 2;
        ah = af / 2;
    }

    public void t() {
        this.s();
        try {
            dh.b();
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            if (u != null) {
                u.a();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            if (G != null) {
                G.a();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            ev.b();
        }
        catch (Exception exception) {
            // empty catch block
        }
        if (t != null) {
            er.t.a = false;
        }
    }

    public static int u() {
        return (int)(s.a() / 1000L);
    }

    public static boolean a(int n2, int n3, int n4, int n5) {
        if (!Y && !Z) {
            return false;
        }
        return er.c(n2, n3, n4, n5);
    }

    public static boolean b(int n2, int n3, int n4, int n5) {
        if (!aa) {
            return false;
        }
        return er.c(n2, n3, n4, n5);
    }

    public static boolean c(int n2, int n3, int n4, int n5) {
        return ap >= n2 && ap <= n2 + n4 && aq >= n3 && aq <= n3 + n5;
    }

    public static boolean d(int n2, int n3, int n4, int n5) {
        return ar >= n2 && ar <= n2 + n4 && as >= n3 && as <= n3 + n5;
    }

    public static boolean h(int n2) {
        switch (n2) {
            case 1: {
                if (!ax[2] && !ax[22]) break;
                return true;
            }
            case 0: {
                if (!ax[8] && !ax[28]) break;
                return true;
            }
            case 2: {
                if (!ax[4] && !ax[24]) break;
                return true;
            }
            case 3: {
                if (!ax[6] && !ax[26]) break;
                return true;
            }
        }
        return false;
    }

    public void i(int n2) {
        switch (n2) {
            case 1: {
                er.ax[2] = false;
                er.ax[22] = false;
                break;
            }
            case 0: {
                er.ax[8] = false;
                er.ax[28] = false;
                break;
            }
            case 2: {
                er.ax[4] = false;
                er.ax[24] = false;
                break;
            }
            case 3: {
                er.ax[6] = false;
                er.ax[26] = false;
            }
        }
    }

    public void v() {
        if (aB != 0L && s.a() - aB >= 600000L) {
            aC = fa.g(fr.hI.length);
            er.b(fr.hp + fr.hI[aC]);
        }
    }

    public static void w() {
        aB = s.a();
        aC = 0;
    }

    static {
        r = new fr();
        t = new fn();
        J = false;
        K = false;
        L = true;
        M = 0;
        N = "";
        O = (byte)-1;
        P = 0;
        Q = (short)-1;
        T = new int[]{19129, 19129, 19129, 19129, 19129, 19129, 19129, 19129};
        U = new int[]{0, 0, 1, 0, 0, 0, 0, 0};
        V = 0L;
        W = "http://knightageonline.com/srvip/";
        X = false;
        Y = false;
        Z = false;
        aa = false;
        ab = false;
        ac = false;
        ad = false;
        ai = 25;
        aj = 14;
        ao = 0;
        au = 0L;
        av = new boolean[30];
        aw = new boolean[30];
        ax = new boolean[30];
        aA = false;
        aB = 0L;
        aC = 0;
    }
}

