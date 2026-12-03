/*
 * Decompiled with CFR 0.152.
 */
import com.silverknight.TemMidlet;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class dd
extends df {
    public static final byte a = 0;
    public static final byte b = 1;
    public static final byte c = 2;
    public int d = 0;
    public int e = 0;
    public int f = 10;
    int g;
    int h;
    int i;
    public static boolean j = true;
    public static boolean k = true;
    public static byte l = 0;
    public static j m;
    public static j n;
    public static String o;
    public static String p;
    public static int q;
    public static byte r;
    static String[] s;
    public static p t;
    public static String u;
    String[] v;
    public static String w;
    dt x;
    public static int y;
    public static int z;
    private eo B;
    private eo C;
    private eo D;
    private eo E;
    private eo F;
    private eo G;
    private eo H;
    private eo I;
    private eo J;
    private eo K;
    private eo L;
    private eo M;
    private eo N;
    private eo O;
    private eo P;
    int A = 0;
    private int Q;
    private int R;
    private int S;
    private boolean T = true;

    public dd() {
        this.g();
    }

    public void a() {
        try {
            ev.a();
            r.f();
            y = fa.g(2);
            if (y == 0) {
                r.a(0, r.c, true);
            } else {
                r.a(1, r.c, true);
            }
            super.a();
            if (j) {
                Object object;
                byte[] byArray = fa.a("local_server");
                if (byArray != null) {
                    object = new ByteArrayInputStream(byArray);
                    DataInputStream dataInputStream = new DataInputStream((InputStream)object);
                    try {
                        l = dataInputStream.readByte();
                    }
                    catch (IOException iOException) {
                        iOException.printStackTrace();
                    }
                }
                if ((object = fa.a("user_pass")) != null) {
                    try {
                        dd.m();
                    }
                    catch (IOException iOException) {
                        iOException.printStackTrace();
                    }
                    er.r();
                    if (o.length() > 0) {
                        this.a(o, p);
                    } else if (m.l().length() > 0) {
                        this.a(m.l(), n.l());
                    }
                }
            } else {
                byte[] byArray = fa.a("user_pass");
                if (byArray != null) {
                    try {
                        dd.m();
                    }
                    catch (IOException iOException) {
                        iOException.printStackTrace();
                    }
                }
            }
            j = false;
            this.e = 0;
            this.o();
            if (s.q) {
                this.P = new eo(fr.f, 25, this);
                this.P.a(40, er.af - 15, dh.L, this.P.a);
                if (s.g == -1) {
                    this.f();
                }
            }
            if (s.a) {
                this.P = new eo(fr.f, 26, this);
                this.P.a(40, er.af - 15, dh.L, this.P.a);
                if (s.g == -1) {
                    this.b();
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void b() {
        t t2 = new t();
        for (int i2 = 0; i2 < fr.hM.length; ++i2) {
            eo eo2 = new eo(fr.hM[i2], 27, i2, (ez)this);
            t2.a(eo2);
        }
        er.t.b(t2, 2, fr.f, false, null);
    }

    public void f() {
        t t2 = new t();
        for (int i2 = 0; i2 < fr.hL.length; ++i2) {
            eo eo2 = new eo(fr.hL[i2], 24, i2, (ez)this);
            t2.a(eo2);
        }
        er.t.b(t2, 2, fr.f, false, null);
    }

    private void a(String string, String string2) {
        if (m.l().intern() == "doiip" && n.l().equals("master")) {
            er.W = "http://hiepsionline.com/srvip2/";
            er.a("Da doi ip thanh cong");
            return;
        }
        gr.a().a(string, string2, es.a, "0", "0", "0", -1, (byte)-1);
        if (dn.l == null || ek.bg == null) {
            gr.a().i((byte)61);
        }
    }

    public void g() {
        if (er.af < 240) {
            this.d = 10;
        }
        this.i = er.ah - 30 + this.d;
        if (er.af - this.i < 160) {
            this.i = er.af - 160 + this.d + 20;
        }
        if (er.I) {
            this.h = er.ag + 40;
            this.f = 10;
            this.Q = er.ah - 50;
        } else {
            this.h = er.ae / 2;
        }
        z = m.y.a(fr.H);
        if (a.a || b.a) {
            k = false;
        }
        if (er.U[er.P] != 0) {
            k = false;
        }
        if (this.h < 130) {
            this.h = 130 + er.ag / 2;
        }
        if (er.I) {
            m = new j(er.ag - this.h / 2 + 15, this.Q + this.f + this.f / 2, this.h - 30);
            n = new j(er.ag - this.h / 2 + 15, this.Q + this.f * 2 + this.f / 2 + dd.m.h, this.h - 30, 40);
        } else {
            m = new j(er.ag - this.h / 2 + 15, this.i + this.f + this.f / 2, this.h - 30);
            n = new j(er.ag - this.h / 2 + 15, this.i + this.f * 2 + this.f / 2 + dd.m.h, this.h - 30);
        }
        m.a(fr.X);
        n.a(fr.Y);
        n.f(2);
        if (!er.I) {
            m.a(true);
        }
        this.B = new eo(fr.hb, 0);
        this.E = new eo(fr.gV, 1);
        this.F = new eo(fr.gV, 1);
        this.I = new eo("OK", 2);
        this.J = new eo(fr.aa, 3);
        this.G = new eo(fr.hb, 4);
        this.H = new eo(fr.hc, 5, this);
        this.D = new eo(fr.gH + ": " + s.c[er.P][0], 6, this);
        this.K = new eo(fr.cz, 7, this);
        this.L = new eo(fr.eu, 8, this);
        this.M = new eo(fr.gG, 9, this);
        this.O = new eo(fr.H, 23, this);
        if (TemMidlet.currentIAPStore == 1) {
            this.N = new eo(fr.gO, 21, this);
        }
        this.C = new eo(fr.co + " Game", -1, this);
        if (er.af < 240) {
            this.d = -15;
        }
        this.v = m.w.b(fr.cB, this.h - 20);
        this.a(false);
    }

    public void i() {
        m.a(fr.X);
        n.a(fr.Y);
        dd.m.T.a = fr.W;
        dd.n.T.a = fr.W;
        this.B.a = fr.hb;
        this.E.a = fr.gV;
        this.F.a = fr.gV;
        this.G.a = fr.hb;
        this.I.a = "OK";
        if (!er.I) {
            this.J.a = fr.aa;
        }
        this.C.a = fr.co;
        this.K.a = fr.cz;
        this.L.a = fr.eu;
        this.M.a = fr.gG;
        this.q();
        if (TemMidlet.currentIAPStore == 1) {
            this.N.a = fr.gO;
        }
        this.v = m.w.b(fr.cB, this.h - 20);
    }

    public void j() {
        int n2;
        int n3 = this.i + this.g - eo.x / 2 - this.f;
        if (n3 + eo.x / 2 > er.af) {
            n3 = er.af - eo.x / 2;
        }
        if ((n2 = this.Q + this.g - eo.x / 2 - this.f) + eo.x / 2 > er.af) {
            n2 = er.af - eo.x / 2;
        }
        this.R = 160;
        this.S = 25;
        if (er.I) {
            this.I.a(er.ag - eo.w / 2 - 5, n2, null, this.I.a);
            int n4 = dd.n.d + dd.n.f - ez.hH.a / 2 - 10;
            this.K.a(n4, n2 - 37, ez.hH, this.K.a);
            this.K.a(ez.hH, 2, 0);
            this.F.a(er.ag + eo.w / 2 + 5, n2, null, this.F.a);
            this.G.a(er.ag - this.R / 2, n3 - 80, null, this.G.a, this.R, this.S);
            this.B.a(er.ag - this.R / 2, n3 - 80, null, this.B.a, this.R, this.S);
            this.E.a(er.ag - this.R / 2, n3 - 80, null, this.E.a, this.R, this.S);
            this.H.a(er.ag - this.R / 2, n3 - 45, null, this.H.a, this.R, this.S);
            this.D.a(er.ag - this.R / 2, n3 - 10, null, this.D.a, this.R, this.S);
        } else {
            this.R = 140;
            this.H.a(er.ag - this.R / 2, n3 - 60, null, this.H.a, this.R, this.S);
            this.D.a(er.ag - this.R / 2, n3 - 20, null, this.D.a, this.R, this.S);
        }
    }

    public void b(n n2) {
        ev.a(n2);
        ev.g(n2);
        if (this.T) {
            if (this.e != 1 && t != null) {
                if (er.I) {
                    n2.a(t, er.ag, er.ah - er.ah / 2, 3, false);
                } else {
                    n2.a(t, er.ag, er.ah - 60 - er.ah / 8, 3, false);
                }
            }
            ev.h(n2);
            ev.b(n2);
            switch (this.e) {
                case 0: {
                    this.H.b(n2, this.H.r, this.H.s);
                    this.D.b(n2, this.D.r, this.D.s);
                    this.H.a(n2, this.H.r, this.H.s - 6, 2);
                    this.D.a(n2, this.D.r, this.D.s - 6, 2);
                    break;
                }
                case 1: {
                    if (er.I) {
                        ez.a(n2, er.ag - this.h / 2, this.Q - 5, this.h, this.g + 5, true, (byte)14);
                    } else {
                        ez.a(n2, er.ag - this.h / 2, this.i - 5, this.h, this.g + 5, true, (byte)14);
                    }
                    m.b(n2);
                    n.b(n2);
                    this.K.a(n2, this.K.r, this.K.s - 6, 3, 1);
                    break;
                }
            }
        }
        er.a(n2);
        if (!s.k) {
            m.y.a(n2, "version: " + es.a, er.ae - 2, 2, 1, false);
        } else {
            m.y.a(n2, "in-house test version: " + es.a, er.ae - 2, 2, 1, false);
        }
        if (dh.bm == 0) {
            if (!s.q) {
                n2.a(ez.hw, 0, 0, 0, false);
            }
        } else if (dh.bm == 1) {
            dh.m(n2);
        }
        if (k) {
            m.y.a(n2, fr.H, er.ae, 15, 1, false);
            n2.a(16514362);
            n2.c(er.ae - z + (s.q ? 14 : 0), 25, z, 1, false);
        }
        if (s.q || s.a && this.P != null) {
            this.P.a(n2, 40, er.af - 15);
        }
        super.b(n2);
    }

    public void h() {
        if (q < 20 && (q += 4) > 20) {
            q = 20;
        }
        if (this.e != 0) {
            m.h();
            n.h();
        } else {
            this.q();
        }
        this.T = !er.t.a;
        ev.c();
    }

    public void a_() {
        if (er.ax[8]) {
            if (m.f()) {
                m.a(false);
                if (!er.I) {
                    n.a(true);
                }
            } else if (n.f()) {
                if (!er.I) {
                    m.a(true);
                }
                n.a(false);
            }
            er.g(8);
        } else if (er.ax[2]) {
            if (m.f()) {
                m.a(false);
                if (!er.I) {
                    n.a(true);
                }
            } else if (n.f()) {
                if (!er.I) {
                    m.a(true);
                }
                n.a(false);
            }
            er.g(2);
        }
        if (!er.I) {
            this.gT = m.f() ? m.a() : (n.f() ? n.a() : null);
        }
        super.a_();
    }

    public void b_() {
        if (s.q || s.a && this.P != null) {
            this.P.c();
        }
        if (this.e != 0) {
            m.g();
            n.g();
        }
        if (this.e == 1) {
            this.K.c();
        } else if (this.e == 0) {
            this.D.c();
            this.H.c();
        } else if (this.e == 2) {
            // empty if block
        }
        super.b_();
    }

    public void b(int n2) {
        if (m.f()) {
            m.d(n2);
        } else if (n.f()) {
            n.d(n2);
        }
        super.b(n2);
    }

    public static void k() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeUTF(m.l());
            dataOutputStream.writeUTF(n.l());
            fa.a("user_pass", byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public static void l() {
        try {
            byte[] byArray = new byte[]{er.P};
            fa.a("isIndexServer", byArray);
            de.g();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public static void m() {
        byte[] byArray = fa.a("user_pass");
        if (byArray == null) {
            return;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
        m.b(dataInputStream.readUTF());
        n.b(dataInputStream.readUTF());
        String string = m.l();
        if (string.length() >= 10) {
            string = string.substring(0, 10);
        }
        if (string.compareTo("knightauto") == 0) {
            o = m.l();
            p = n.l();
            m.b("");
            n.b("");
        }
    }

    public void n() {
        t t2 = new t();
        if (this.e == 0) {
            if (!er.I) {
                t2.a(this.H);
                t2.a(this.D);
                t2.a(this.K);
                t2.a(this.O);
            }
            this.L.a = er.J ? fr.dc + fr.eu : fr.db + fr.eu;
            t2.a(this.L);
            if (TemMidlet.currentIAPStore == 1) {
                t2.a(this.N);
            }
        } else if (this.e == 1 || this.e == 2) {
            // empty if block
        }
        t2.a(this.C);
        er.t.a(t2, 2, fr.dF, false, null);
    }

    public void o() {
        switch (this.e) {
            case 0: {
                if (er.af < 240) {
                    this.d = 10;
                }
                m.a(c.a);
                n.a(false);
                this.gS = !er.I ? this.J : null;
                if (m.l().length() > 0) {
                    this.gU = this.B;
                    break;
                }
                if (o.length() > 0) {
                    this.gU = this.G;
                    break;
                }
                this.gU = this.E;
                break;
            }
            case 1: {
                if (!er.I) {
                    m.a(true);
                    n.a(false);
                }
                this.gS = this.F;
                this.gU = this.I;
                this.a(false);
                if (er.af < 240) {
                    this.d = 10;
                }
                q = 0;
                break;
            }
            case 2: {
                this.gS = null;
                this.gU = null;
            }
        }
    }

    public void a(boolean bl2) {
        this.g = dd.m.h * 2 + this.f * 4;
        this.g = er.I ? (this.g += eo.x + 3) : (this.g += er.ah / 8);
        if (bl2) {
            this.g += this.v.length * er.aj;
        }
        this.j();
    }

    protected void p() {
        if (m.l().equals("")) {
            er.a(fr.eA);
            return;
        }
        if (n.l().equals("")) {
            er.a(fr.eB);
            return;
        }
        if (m.l().length() < 5) {
            er.a(fr.ak);
            return;
        }
        boolean bl2 = false;
        String string = null;
        try {
            long l2 = Long.parseLong(m.l());
            if (m.l().length() < 8 || m.l().length() > 12 || !m.l().startsWith("0") && m.l().startsWith("84")) {
                string = fr.eC;
            }
            bl2 = true;
        }
        catch (Exception exception) {
            if (m.l().indexOf("@") == -1 || m.l().indexOf(".") == -1) {
                string = fr.eD;
            }
            bl2 = false;
        }
        if (string != null) {
            er.a(string);
        }
    }

    public void d_() {
        this.C.a();
    }

    public void b(int n2, int n3) {
        switch (n2) {
            case 0: {
                er.r();
                this.a(m.l(), n.l());
                gp.c = 0L;
                gp.d = false;
                gp.b = false;
                dz.aT = false;
                break;
            }
            case 1: {
                er.r();
                this.a("1", "1");
                break;
            }
            case 2: {
                this.e = 0;
                this.o();
                break;
            }
            case 3: {
                this.n();
                break;
            }
            case 4: {
                er.r();
                this.a(o, p);
            }
        }
    }

    public void c(int n2, int n3) {
        super.c(n2, n3);
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                er.c(fr.cn, new eo(fr.co, 10, this));
                break;
            }
            case 5: {
                this.e = 1;
                this.o();
                gp.c = 0L;
                gp.d = false;
                gp.b = false;
                dz.aT = false;
                break;
            }
            case 6: {
                er.m = new da();
                er.m.a();
                gp.c = 0L;
                gp.d = false;
                gp.b = false;
                dz.aT = false;
                break;
            }
            case 7: {
                String string = "";
                string = a.a ? "http://ksatriaonline.indonaga.com/forum/app/index.php?for=event&do=changepass" : (er.P == 2 ? "http://forum.knightageonline.com/app/index.php?for=event&do=resetpass&lang=en" : (b.a ? "http://knightandmagic.com/forum/app/index.php?for=event&do=resetpass" : "http://forum.knightageonline.com/app/index.php?for=event&do=resetpass&lang=store"));
                er.a(fr.cw, string);
                break;
            }
            case 8: {
                er.J = !er.J;
                byte by2 = (byte)(er.J ? 1 : 0);
                byte[] byArray = new byte[]{by2};
                try {
                    fa.a("isLowDevice", byArray);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
                break;
            }
            case 9: {
                er.h();
                break;
            }
            case 10: {
                es.a();
                break;
            }
            case 21: {
                er.c(fr.gP + es.a + "\n" + fr.gQ, new eo(fr.gR, 22, this));
                break;
            }
            case 22: {
                TemMidlet.openUrl("http://teamobi.com/terms.htm");
                break;
            }
            case 23: {
                TemMidlet.instance.call(fr.G);
                break;
            }
            case 24: {
                if (n3 == 0) {
                    s.c = s.d;
                    er.r = new fr();
                    a.a = false;
                    b.a = false;
                    er.P = (byte)5;
                    s.g = 0;
                }
                if (n3 == 1) {
                    a.a = true;
                    b.a = false;
                    a.a();
                    s.g = 1;
                    er.P = 1;
                }
                if (n3 == 2) {
                    b.a = true;
                    a.a = false;
                    b.a();
                    s.g = 2;
                    er.P = 0;
                }
                fa.d();
                de.i();
                this.q();
                this.P.a = fr.f;
                break;
            }
            case 25: {
                this.f();
                break;
            }
            case 26: {
                this.b();
                break;
            }
            case 27: {
                if (n3 == 0) {
                    s.c = s.d;
                    er.r = new fr();
                    a.a = false;
                    b.a = false;
                    er.P = (byte)4;
                    s.g = 0;
                }
                if (n3 == 1) {
                    b.a = true;
                    a.a = false;
                    b.a();
                    s.g = 1;
                    er.P = 0;
                }
                fa.d();
                de.i();
                this.q();
                this.P.a = fr.f;
            }
        }
        super.a(n2, n3);
    }

    private void q() {
        if (s.q && s.c.length - 1 < er.P) {
            return;
        }
        if (this.D.a != fr.gH + ": " + s.c[er.P][0]) {
            this.D.a = fr.gH + ": " + s.c[er.P][0];
        }
        if (er.I) {
            if (m.l().length() > 0) {
                if (this.H.a != fr.hd) {
                    this.H.a = fr.hd;
                }
                if (m.l().length() > 13) {
                    String string = "";
                    string = !m.l().equals(u) ? fr.hb + ": " + m.l().substring(0, 12) + "..." : fr.gV;
                    if (this.B.a != string) {
                        this.B.a = string;
                    }
                    if (this.G.a != string) {
                        this.G.a = string;
                    }
                } else if (this.B.a != fr.hb + ": " + m.l()) {
                    this.B.a = fr.hb + ": " + m.l();
                    this.G.a = fr.hb + ": " + m.l();
                }
            } else if (o.length() > 0) {
                if (this.H.a != fr.hd) {
                    this.H.a = fr.hd;
                }
            } else if (this.H.a != fr.hc) {
                this.H.a = fr.hc;
            }
        } else if (m.l().length() > 0) {
            if (m.l().length() > 8) {
                String string = fr.X + ": " + m.l().substring(0, 8) + "...";
                if (this.H.a != string) {
                    this.H.a = string;
                }
            } else if (this.H.a != fr.X + ": " + m.l()) {
                this.H.a = fr.X + ": " + m.l();
            }
        } else if (o.length() > 0) {
            if (this.H.a != fr.hd) {
                this.H.a = fr.hd;
            }
        } else if (this.H.a != fr.hc) {
            this.H.a = fr.hc;
        }
    }

    public void a(byte by2) {
        block8: {
            try {
                byte[] byArray;
                o = m.l();
                p = n.l();
                this.gU = o.length() > 0 ? this.G : this.E;
                byte[] byArray2 = fa.a("isIndexServer");
                byte by3 = by2;
                if (byArray2 != null) {
                    by3 = byArray2[0];
                }
                if (by3 != by2 || (byArray = fa.a("user_pass")) == null) break block8;
                try {
                    dd.m();
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                }
                er.r();
                if (o.length() > 0) {
                    this.a(o, p);
                } else if (m.l().length() > 0) {
                    this.a(m.l(), n.l());
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    static {
        o = "";
        p = "";
        q = 0;
        r = 1;
        s = new String[]{"anh Trí", "ku Ngân", "Server"};
        w = null;
        y = 0;
    }
}

