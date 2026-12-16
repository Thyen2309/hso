/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  ac
 *  ae
 *  bh
 *  cm
 *  cy
 *  df
 *  dh
 *  dm
 *  dt
 *  du
 *  dx
 *  eo
 *  er
 *  ez
 *  fa
 *  fr
 *  fx
 *  gc
 *  gr
 *  j
 *  m
 *  n
 *  r
 *  s
 *  t
 *  z
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;

public class en
extends dx {
    public static int[][] aQ;
    int aR = 22;
    int aS;
    int aT;
    eo aU;
    eo aV;
    eo aW;
    eo aX;
    eo aY;
    eo aZ;
    dt ba;
    du bb;
    t bc;
    public static t bd;
    boolean be = false;
    public t bf = new t();
    int[] bg = new int[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1};
    int bh = 4;
    int bi;

    public en(String string) {
        this.a = (byte)3;
        this.Z = string;
        this.X = this.D + dx.aa + dx.ab * 3 + dx.U % 8 / 2;
        this.Y = this.E + er.af / 5 + dx.aa;
        aQ = s.a((int)cm.f, (int)2);
        int n2 = this.Y + dx.aa / 2 + er.aj;
        for (int i = 0; i < cm.f; ++i) {
            if (i == 0) {
                en.aQ[i][0] = this.X + dx.U / 2;
                en.aQ[i][1] = n2;
                n2 += this.aR * 2;
                continue;
            }
            en.aQ[i][1] = n2;
            if (i % 2 == 1) {
                en.aQ[i][0] = this.X + dx.U / 4;
                continue;
            }
            en.aQ[i][0] = this.X + dx.U / 4 * 3;
            n2 += this.aR * 2;
        }
        this.b();
        this.ak = new eo(fr.al, -1, (ez)this);
        if (er.I) {
            this.ak.a = fr.ac;
        }
        this.aU = new eo(fr.aL, 0, (ez)this);
        this.aV = new eo(fr.aM, 1, (ez)this);
        this.aW = new eo(fr.aM, 2, (ez)this);
        this.aX = new eo(fr.ba, 3, (ez)this);
        this.aY = new eo(fr.ab, 7, (ez)this);
        this.aZ = new eo(fr.gy, 6, (ez)this);
        this.bi = dx.U / 8;
        this.bf.b();
    }

    public void b() {
        dx.aC = 0;
        int n2 = aQ[cm.f - 1][1] - this.Y + this.aR - dx.V + 5;
        df.aX.a(0, n2, 0, 0);
        this.bb = new du(this.X, this.Y + er.aj + 2, dx.U, dx.V - er.aj - 2, 0, 0, df.aX.g);
        if (!er.I) {
            ((ez)this).gT = this.ak;
            ((ez)this).gU = this.aY;
        }
        this.aS = er.I ? -1 : 0;
        this.ap = null;
    }

    public void c() {
        if (this.be) {
            en.j();
            this.be = false;
        }
        dx.aC = 0;
        dx.ac = 0;
        this.aS = er.I ? -1 : 0;
        super.c();
    }

    public void a(int n2, int n3) {
        if ((this.aS == -1 || this.aS > bd.a() - 1) && n2 != -1) {
            return;
        }
        switch (n2) {
            case -1: {
                this.c();
                break;
            }
            case 0: {
                gc gc2 = (gc)bd.a(this.aS);
                if (gc2.j > cy.g.bM) {
                    er.a((String)fr.cD);
                    return;
                }
                if (cm.x == 1) {
                    er.c((String)(fr.aZ + gc2.c), (eo)this.aW);
                    break;
                }
                if (cm.x <= 0) break;
                int n4 = cm.x;
                if (n4 > 10 - cm.N[gc2.b]) {
                    n4 = 10 - cm.N[gc2.b];
                }
                this.ba = new dt();
                this.ba.a(fr.aX + gc2.c + " (" + fr.aY + n4 + ")", this.aV, true, fr.ec);
                er.x = this.ba;
                break;
            }
            case 1: {
                short s2 = 0;
                try {
                    s2 = Short.parseShort(this.ba.a.l());
                }
                catch (Exception exception) {
                    s2 = 0;
                }
                if (s2 < 1) {
                    return;
                }
                gr.a().a((byte)1, (byte)((gc)en.bd.a((int)this.aS)).b, s2);
                if (cy.s.c_(8, 7)) {
                    ++cy.s.b;
                    cy.s.e();
                    break;
                }
                er.l();
                break;
            }
            case 2: {
                er.l();
                gr.a().a((byte)1, (byte)((gc)en.bd.a((int)this.aS)).b, (short)1);
                if (cy.s.c_(8, 7)) {
                    ++cy.s.b;
                    cy.s.e();
                }
                dx.aC = 0;
                break;
            }
            case 3: {
                t t2 = new t("TabSkillsNew menu");
                for (int i = 0; i < 7; ++i) {
                    eo eo2 = null;
                    eo2 = !er.I ? (j.E ? new eo(fr.ap + dh.X[i], 4, i, (ez)this) : new eo(fr.ap + dh.W[i], 4, i, (ez)this)) : new eo(fr.cI + (i + 1), 4, i, (ez)this);
                    t2.a((Object)eo2);
                }
                er.t.a(t2, 2, fr.ba, false, null);
                break;
            }
            case 4: {
                gc gc3 = (gc)bd.a(this.aS);
                cm.z[cm.d][n3].a(gc3.b, (int)fx.f, (byte)0);
                if (er.I) {
                    en.j();
                    break;
                }
                this.be = true;
                break;
            }
            case 5: {
                if (this.aS == -1) {
                    return;
                }
                t t3 = new t("TabSkillsNew vecmenu");
                t3 = this.i();
                if (t3 == null || t3.a() <= 0) break;
                er.t.a(t3, 2, fr.bX, false, null);
                break;
            }
            case 6: {
                gr.a().c((byte)2, (byte)((gc)en.bd.a((int)this.aS)).b);
                this.bf.b();
            }
        }
        super.a(n2, n3);
    }

    public void d(int n2) {
        if (n2 == 0) {
            r.b((int)27, (int)r.b);
            this.bf.b();
            this.a(11, aQ[this.aS][0], aQ[this.aS][1] + this.aR / 2);
            this.a(69, aQ[this.aS][0], aQ[this.aS][1] + this.aR / 2, 300);
            this.a(69, aQ[this.aS][0], aQ[this.aS][1] + this.aR / 2, 300);
            er.c((String)fr.h);
        } else {
            r.b((int)26, (int)r.b);
            this.bf.b();
            this.a(32, aQ[this.aS][0], aQ[this.aS][1] + this.aR / 2);
            this.a(33, aQ[this.aS][0], aQ[this.aS][1] + this.aR / 2);
            this.a(34, aQ[this.aS][0], aQ[this.aS][1] + this.aR / 2);
            er.c((String)fr.g);
        }
    }

    public void a(int n2, int n3, int n4) {
        z z2 = new z(n2, n3, n4);
        this.bf.a((Object)z2);
    }

    public void a(int n2, int n3, int n4, int n5) {
        ac ac2 = new ac(n2, n3, n4, n5, 0, 0);
        this.bf.a((Object)ac2);
    }

    public void b(t t2) {
        aQ = null;
        this.X = this.D + dx.aa + dx.ab * 3 + dx.U % 8 / 2;
        this.Y = this.E + er.af / 5 + dx.aa;
        aQ = s.a((int)cm.f, (int)2);
        int n2 = this.Y + dx.aa / 2 + er.aj;
        for (int i = 0; i < t2.a(); ++i) {
            gc gc2 = (gc)t2.a(i);
            if (gc2 == null) continue;
            if (i == 0) {
                en.aQ[i][0] = this.X + dx.U / 2;
                en.aQ[i][1] = n2;
                n2 += this.aR * 2;
                continue;
            }
            en.aQ[i][1] = n2;
            if (gc2.t == 0) {
                en.aQ[i][0] = this.X + dx.U / 4;
                continue;
            }
            if (gc2.t != 1) continue;
            en.aQ[i][0] = this.X + dx.U / 4 * 3;
            if (i >= t2.a() - 2) continue;
            n2 += this.aR * 2;
        }
    }

    public void b(n n2) {
        gc gc2;
        int n3;
        m.x.a(n2, fr.av + cm.x, this.X + 2, this.Y + 3, 0, true);
        n2.a(this.X, this.Y + er.aj + 2, dx.U, dx.V - 2 - er.aj);
        n2.e();
        n2.b(this.X, this.Y + er.aj + 2, dx.U, dx.V - 2 - er.aj);
        n2.a(0, -df.aX.c);
        for (n3 = 0; n3 < bd.a(); ++n3) {
            this.b(n2, n3);
            gc2 = (gc)bd.a(n3);
            if (gc2 == null) continue;
            gc2.a(n2, aQ[n3][0], aQ[n3][1] + this.aR / 2, 3);
            if (n3 == this.aS && dx.ac == 1) {
                n2.a(ez.hs, aQ[n3][0] - this.aR / 2 - 2, aQ[n3][1] - 2, 0, true);
            }
            if (gc2.j > cy.g.bM) {
                n2.a(ez.hh, 0, 0, 20, 20, 0, aQ[n3][0], aQ[n3][1] + this.aR / 2, 3, true);
            }
            if (n3 == 0) continue;
            ez.a((n)n2, (String)(cm.N[gc2.b] + ""), (int)(aQ[n3][0] + this.aR / 2 + 4), (int)(aQ[n3][1] + this.aR / 2 - 12), (int)0);
            if (cm.O[gc2.b] <= 0) continue;
            ez.a((n)n2, (String)("+" + cm.O[gc2.b]), (int)(aQ[n3][0] + this.aR / 2 + 4), (int)(aQ[n3][1] + this.aR - 12), (int)0, (byte)1);
        }
        for (n3 = 0; n3 < this.bf.a(); ++n3) {
            gc2 = (ae)this.bf.a(n3);
            gc2.a(n2);
        }
        n.a((n)n2);
        n2.d();
        n2.c();
        if ((!er.t.a && er.x == null || dx.al > 0) && dx.ac == 1 && dx.aC > dx.ao) {
            this.a(n2, false);
            if (this.bc != null) {
                for (n3 = 0; n3 < this.bc.a(); ++n3) {
                    gc2 = (eo)this.bc.a(n3);
                    gc2.a(n2, gc2.r, gc2.s);
                }
            }
        }
    }

    public void b(n n2, int n3) {
        n2.a(dx.ax[6]);
        if (this.bg[n3] == 0) {
            n2.c(aQ[n3][0], aQ[n3][1] + this.aR, 1, this.bh * 2 + this.aR, true);
        } else if (this.bg[n3] == 1) {
            n2.c(aQ[n3][0], aQ[n3][1] + this.aR, 1, this.aR / 2, true);
            n2.c(aQ[n3][0] - 2 * this.bi, aQ[n3][1] + this.aR + this.aR / 2, this.bi * 4 + 1, 1, true);
            n2.c(aQ[n3][0] - 2 * this.bi, aQ[n3][1] + this.aR + this.aR / 2 + 1, 1, this.aR / 2, true);
            n2.c(aQ[n3][0] + 2 * this.bi, aQ[n3][1] + this.aR + this.aR / 2 + 1, 1, this.aR / 2, true);
        } else if (this.bg[n3] == 2) {
            n2.c(aQ[n3][0], aQ[n3][1] + this.aR, 1, this.bh / 2, true);
            n2.c(aQ[n3][0] - this.bi, aQ[n3][1] + this.aR + this.bh / 2, this.bi * 2 + 1, 1, true);
            n2.c(aQ[n3][0] - this.bi, aQ[n3][1] + this.aR + this.bh / 2 + 1, 1, this.bh / 2 + 4, true);
            n2.c(aQ[n3][0] + this.bi, aQ[n3][1] + this.aR + this.bh / 2 + 1, 1, this.bh / 2 + 4, true);
        }
    }

    public void h() {
        try {
            for (int i = 0; i < this.bf.a(); ++i) {
                ae ae2 = (ae)this.bf.a(i);
                ae2.d();
                if (!ae2.dt) continue;
                this.bf.d((Object)ae2);
            }
            if (dx.ac == 1) {
                if (this.ap != null) {
                    this.ap.d();
                }
                if (dx.aC < dx.ao + 2 && ++dx.aC == dx.ao) {
                    this.g();
                }
                if (er.I) {
                    this.bb.d();
                } else {
                    df.aX.a();
                    if (this.aN < df.aX.c + 4) {
                        this.aN = df.aX.c + 4;
                    }
                }
            } else {
                dx.aC = 0;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void a_() {
        super.a_();
        if (dx.ac == 1) {
            int n2 = this.aS;
            if (er.ax[2] || er.ax[8] || er.ax[4] || er.ax[6]) {
                dm.g = 10;
                if (this.aS == -1) {
                    er.o();
                    this.aS = 0;
                    return;
                }
            }
            if (this.ap != null) {
                if (er.ax[2]) {
                    this.ap.h = this.ap.h > 0 ? (this.ap.h -= er.aj) : 0;
                    er.g((int)2);
                } else if (er.ax[8]) {
                    this.ap.h = this.ap.h < this.ap.l ? (this.ap.h += er.aj) : this.ap.l;
                    er.g((int)8);
                }
            } else if (er.ax[2]) {
                this.aS -= 2;
                if (this.aS < 0) {
                    this.aS = 0;
                }
                dm.g = 10;
                er.g((int)2);
            } else if (er.ax[8]) {
                dm.g = 10;
                this.aS += 2;
                if (this.aS > bd.a() - 1) {
                    this.aS = bd.a() - 1;
                }
                er.g((int)8);
            }
            if (er.ax[4]) {
                dm.g = 10;
                if (this.aS % 2 == 1 || this.aS == 0) {
                    dx.ac = 0;
                    this.aS = 0;
                } else {
                    --this.aS;
                }
                er.g((int)4);
            } else if (er.ax[6]) {
                dm.g = 10;
                if (this.aS < bd.a() - 1) {
                    ++this.aS;
                }
                er.g((int)6);
            }
            if (this.aS < 0) {
                this.aS = -1;
                return;
            }
            this.aS = this.a(this.aS, bd.a() - 1, false);
            gc gc2 = null;
            if (this.aS != n2 && this.aS >= 0 && this.aS <= bd.a() - 1) {
                this.ap = null;
                this.k();
                dx.aC = 0;
                df.aX.c(0, aQ[this.aS][1] - this.Y - dx.V / 2);
                gc2 = (gc)bd.a(this.aS);
            }
            if (!er.I && gc2 != null) {
                if (((ez)this).gU == null) {
                    if (gc2.j <= cy.g.bM && (cm.N[gc2.b] != 0 || cm.x > 0)) {
                        ((ez)this).gU = this.aY;
                    }
                } else if (gc2.j > cy.g.bM || cm.N[gc2.b] == 0 && cm.x == 0) {
                    ((ez)this).gU = null;
                }
            }
        }
    }

    public void g() {
        int n2;
        if (this.aS >= cm.M.length || this.aS == -1) {
            dx.aC = 0;
            return;
        }
        gc gc2 = (gc)bd.a(this.aS);
        if (gc2 == null) {
            this.aD = null;
            this.aF = null;
            this.ap = null;
            return;
        }
        this.aJ = gc2.c;
        if (cm.N[gc2.b] > 0) {
            this.aJ = this.aJ + " Lv" + (cm.N[gc2.b] + cm.O[gc2.b]);
        }
        this.aD = gc2.b();
        this.aF = null;
        this.ap = null;
        if (dx.al > 0) {
            int n3 = this.aD.length;
            if (n3 * er.aj > dx.W - this.aT) {
                this.ap = new du(dx.am, dx.an, dx.al, dx.W, 0, 0, n3 * er.aj - (dx.W - this.aT));
            } else if (er.I) {
                this.ap = new du(dx.am, dx.an, dx.al, dx.W - this.aT, 0, 0, 0);
            }
            this.k();
            return;
        }
        int n4 = aQ[this.aS][0];
        this.aM = n4 - 45;
        if (this.aM < 2) {
            this.aM = 2;
        } else if (this.aM + 92 > er.ae) {
            this.aM = er.ae - 92;
        }
        this.aK = 130;
        int n5 = aQ[this.aS][1] - df.aX.c;
        this.aN = n5 < this.Y + dx.V / 2 ? n5 + this.aR + 2 + df.aX.c : n5 + 1 - er.aj * (this.aD.length + 1) - this.aR / 2 + df.aX.c;
        if (this.aN - df.aX.c + (this.aD.length + 1) * er.aj + 8 > er.af - er.ai) {
            this.aN = er.af - er.ai - ((this.aD.length + 1) * er.aj + 8 - df.aX.c);
        }
        if (this.aN < df.aX.c) {
            this.aN = df.aX.c;
        }
        if ((n2 = this.aD.length) * er.aj > dx.W) {
            this.ap = new du(this.aM, this.aN, this.aK, dx.W, 0, 0, n2 * er.aj - dx.W);
        }
    }

    public void b_() {
        eo eo2;
        int n2;
        boolean bl = false;
        if (this.ap != null && er.c((int)this.ap.e, (int)this.ap.f, (int)this.ap.a, (int)this.ap.c)) {
            this.ap.b();
            bl = true;
        }
        if (er.I && !bl) {
            this.bb.b();
            df.aX.c = this.bb.i;
        }
        if (er.b((int)this.X, (int)this.Y, (int)dx.U, (int)dx.V) && !bl) {
            for (n2 = 0; n2 < aQ.length; ++n2) {
                if (!er.c((int)(aQ[n2][0] - this.aR / 2 - 2), (int)(aQ[n2][1] - 2 - df.aX.c), (int)(this.aR + 4), (int)(this.aR + 4))) continue;
                if (n2 != this.aS) {
                    this.ap = null;
                    this.aS = n2;
                    dx.aC = 0;
                } else if (dx.al == 0) {
                    if (this.aS == -1) {
                        return;
                    }
                    eo2 = new t("TabSkillsNew vecmenu2");
                    eo2 = this.i();
                    if (eo2 != null && eo2.a() > 0) {
                        er.t.a((t)eo2, 2, fr.bX, false, null);
                    }
                }
                er.aa = false;
                this.k();
                break;
            }
            if (dx.al == 0) {
                dx.aC = 0;
            }
            er.aa = false;
        }
        if (this.bc != null && dx.ac == 1 && dx.aC > dx.ao) {
            for (n2 = 0; n2 < this.bc.a(); ++n2) {
                eo2 = (eo)this.bc.a(n2);
                eo2.c();
            }
        }
        super.b_();
    }

    public t i() {
        t t2 = new t("TabSkillsNew menu2");
        gc gc2 = null;
        gc2 = (gc)bd.a(this.aS);
        if (this.aS < 0 && this.aS >= bd.a()) {
            return t2;
        }
        if (cm.x > 0 && this.aS > 0 && cm.N[gc2.b] < 10 && cy.g.bM >= gc2.j) {
            t2.a((Object)this.aU);
        }
        if (gc2.e != 2 && cm.N[gc2.b] > 0) {
            if (t2.a() == 0 && dx.al == 0) {
                this.aX.a();
                return null;
            }
            t2.a((Object)this.aX);
        }
        t2.a((Object)this.aZ);
        this.aT = (t2.a() + 1) / 2 * eo.x;
        return t2;
    }

    public static void j() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            for (int i = 0; i < cm.z.length; ++i) {
                for (int k = 0; k < cm.z[0].length; ++k) {
                    fx fx2 = cm.z[i][k];
                    dataOutputStream.writeShort(fx2.a);
                    dataOutputStream.writeByte(fx2.c);
                    dataOutputStream.writeByte(fx2.d);
                }
            }
            fa.a((byte)0, (byte[])byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void k() {
        if (dx.al > 0 && er.I && this.aS >= 0) {
            this.bc = this.i();
            this.a(this.bc);
        }
    }

    public static void a(byte[] byArray) {
        block10: {
            if (byArray == null) {
                for (int i = 0; i < cm.z[0].length; ++i) {
                    cm.z[0][i] = new fx();
                    cm.z[1][i] = new fx();
                    cm.z[2][i] = new fx();
                    if (i == 2) {
                        cm.z[0][i].a(0, (int)fx.f, (byte)0);
                        cm.z[1][i].a(0, (int)fx.f, (byte)0);
                        cm.z[2][i].a(0, (int)fx.f, (byte)0);
                        continue;
                    }
                    cm.z[0][i].a(0, (int)fx.e, (byte)0);
                    cm.z[1][i].a(0, (int)fx.e, (byte)0);
                    cm.z[2][i].a(0, (int)fx.e, (byte)0);
                }
                if (cy.g.bM > 1) {
                    bh.a((byte)1, (boolean)false);
                    bh.a((byte)0, (boolean)false);
                }
                return;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
            DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
            try {
                for (int i = 0; i < cm.z.length; ++i) {
                    for (int k = 0; k < cm.z[0].length; ++k) {
                        cm.z[i][k] = new fx();
                        cm.z[i][k].a((int)dataInputStream.readShort(), (int)dataInputStream.readByte(), dataInputStream.readByte());
                    }
                }
            }
            catch (Exception exception) {
                for (int i = 0; i < cm.z[0].length; ++i) {
                    cm.z[0][i] = new fx();
                    cm.z[1][i] = new fx();
                    cm.z[2][i] = new fx();
                    if (i == 2) {
                        cm.z[0][i].a(0, (int)fx.f, (byte)0);
                        cm.z[1][i].a(0, (int)fx.f, (byte)0);
                        cm.z[2][i].a(0, (int)fx.f, (byte)0);
                        continue;
                    }
                    cm.z[0][i].a(0, (int)fx.e, (byte)0);
                    cm.z[1][i].a(0, (int)fx.e, (byte)0);
                    cm.z[2][i].a(0, (int)fx.e, (byte)0);
                }
                if (cy.g.bM <= 1) break block10;
                bh.a((byte)1, (boolean)false);
                bh.a((byte)0, (boolean)false);
            }
        }
    }

    static {
        bd = new t("TabSkillsNew vecPaintSkill");
    }
}
