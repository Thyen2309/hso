/*
 * Decompiled with CFR 0.152.
 */
public class ef
extends dx {
    public static int[][] aQ;
    int aR = 22;
    int aS;
    int aT;
    eo aU;
    du aV;
    t aW;
    public static t aX;
    boolean aY = false;
    public int aZ = 21;
    int[] ba = new int[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1};
    int bb = 4;
    int bc;

    public ef(String string) {
        int n2;
        this.aZ = ax.ai.a();
        this.a = (byte)-1;
        this.Z = string;
        this.X = this.D + dx.aa + dx.ab * 3 + dx.U % 8 / 2;
        this.Y = this.E + er.af / 5 + dx.aa;
        aQ = s.a(this.aZ, 2);
        int n3 = this.Y + dx.aa / 2 + er.aj;
        for (n2 = 0; n2 < this.aZ; ++n2) {
            if (n2 == 0) {
                ef.aQ[n2][0] = this.X + dx.U / 2;
                ef.aQ[n2][1] = n3;
                n3 += this.aR * 2;
                continue;
            }
            ef.aQ[n2][1] = n3;
            if (n2 % 2 == 1) {
                ef.aQ[n2][0] = this.X + dx.U / 4;
                continue;
            }
            ef.aQ[n2][0] = this.X + dx.U / 4 * 3;
            n3 += this.aR * 2;
        }
        this.ak = new eo(fr.ac, -1, this);
        this.aU = new eo(fr.aA, 6, this);
        this.bc = dx.U / 8;
        aX = ax.ai;
        this.b();
        if (!er.I) {
            this.gU = this.aU;
        }
        this.ba = new int[this.aZ];
        for (n2 = 0; n2 < this.aZ; ++n2) {
            this.ba[n2] = 0;
        }
        this.ba[0] = 1;
        this.ba[this.aZ - 1] = -1;
        this.ba[this.aZ - 2] = -1;
    }

    public void b() {
        dx.aC = 0;
        int n2 = aQ[this.aZ - 1][1] - this.Y + this.aR - dx.V + 5;
        df.aX.a(0, n2, 0, 0);
        this.aV = new du(this.X, this.Y + er.aj + 2, dx.U, dx.V - er.aj - 2, 0, 0, df.aX.g);
        if (!er.I) {
            this.gT = this.ak;
        }
        this.aS = er.I ? -1 : 0;
        this.ap = null;
    }

    public void c() {
        dx.aC = 0;
        this.aS = er.I ? -1 : 0;
        super.c();
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                this.c();
                break;
            }
            case 6: {
                s.b("nh?n " + this.aS);
            }
        }
        super.a(n2, n3);
    }

    public void b(n n2) {
        int n3;
        m.x.a(n2, fr.av + cm.x, this.X + 2, this.Y + 3, 0, true);
        if ((!er.t.a && er.x == null || dx.al > 0) && dx.aC > dx.ao && this.aW != null) {
            for (n3 = 0; n3 < this.aW.a(); ++n3) {
                eo eo2 = (eo)this.aW.a(n3);
                eo2.a(n2, eo2.r, eo2.s);
            }
        }
        n2.a(this.X, this.Y + er.aj + 2, dx.U, dx.V - 2 - er.aj);
        n2.e();
        n2.b(this.X, this.Y + er.aj + 2, dx.U, dx.V - 2 - er.aj);
        n2.a(0, -df.aX.c);
        n3 = this.aZ;
        for (int i2 = 0; i2 < n3; ++i2) {
            this.b(n2, i2);
            n2.a(-8688548);
            n2.c(aQ[i2][0] - this.aR / 2 - 2 + 2, aQ[i2][1] - 2 + 2, 22, 22, true);
            ax ax2 = (ax)aX.a(i2);
            if (ax2 != null) {
                ax2.a(n2, aQ[i2][0] - this.aR / 2 - 2 + 13, aQ[i2][1] - 2 + 13, 22, 0, 0);
            }
            n2.a(ez.hk, aQ[i2][0] - this.aR / 2 - 2 + 2, aQ[i2][1] - 2 + 2, 0, true);
            if (i2 != this.aS || dx.ac != 1) continue;
            n2.a(ez.hs, aQ[i2][0] - this.aR / 2 - 2, aQ[i2][1] - 2, 0, true);
        }
        n.a(n2);
        n2.d();
        n2.c();
        if ((!er.t.a && er.x == null || dx.al > 0) && dx.aC > dx.ao) {
            this.a(n2, false);
        }
    }

    public void b(n n2, int n3) {
        n2.a(dx.ax[6]);
        if (this.ba[n3] == 0) {
            n2.c(aQ[n3][0], aQ[n3][1] + this.aR, 1, this.bb * 2 + this.aR, true);
        } else if (this.ba[n3] == 1) {
            n2.c(aQ[n3][0], aQ[n3][1] + this.aR, 1, this.aR / 2, true);
            n2.c(aQ[n3][0] - 2 * this.bc, aQ[n3][1] + this.aR + this.aR / 2, this.bc * 4 + 1, 1, true);
            n2.c(aQ[n3][0] - 2 * this.bc, aQ[n3][1] + this.aR + this.aR / 2 + 1, 1, this.aR / 2, true);
            n2.c(aQ[n3][0] + 2 * this.bc, aQ[n3][1] + this.aR + this.aR / 2 + 1, 1, this.aR / 2, true);
        } else if (this.ba[n3] == 2) {
            n2.c(aQ[n3][0], aQ[n3][1] + this.aR, 1, this.bb / 2, true);
            n2.c(aQ[n3][0] - this.bc, aQ[n3][1] + this.aR + this.bb / 2, this.bc * 2 + 1, 1, true);
            n2.c(aQ[n3][0] - this.bc, aQ[n3][1] + this.aR + this.bb / 2 + 1, 1, this.bb / 2 + 4, true);
            n2.c(aQ[n3][0] + this.bc, aQ[n3][1] + this.aR + this.bb / 2 + 1, 1, this.bb / 2 + 4, true);
        }
    }

    public void h() {
        try {
            if (dx.ac == 1) {
                if (this.ap != null) {
                    this.ap.d();
                }
                if (dx.aC < dx.ao + 2 && ++dx.aC == dx.ao) {
                    this.g();
                }
                if (er.I) {
                    this.aV.d();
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
        int n2 = this.aS;
        if (er.ax[5]) {
            System.out.println("nhan thuong " + this.aS);
            er.o();
        }
        if (er.ax[13]) {
            this.c();
            er.e.a();
            er.o();
        }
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
                er.g(2);
            } else if (er.ax[8]) {
                this.ap.h = this.ap.h < this.ap.l ? (this.ap.h += er.aj) : this.ap.l;
                er.g(8);
            }
        } else if (er.ax[2]) {
            this.aS -= 2;
            if (this.aS < 0) {
                this.aS = 0;
            }
            dm.g = 10;
            er.g(2);
        } else if (er.ax[8]) {
            dm.g = 10;
            this.aS += 2;
            if (this.aS > aX.a() - 1) {
                this.aS = aX.a() - 1;
            }
            er.g(8);
        }
        if (er.ax[4]) {
            dm.g = 10;
            --this.aS;
            if (this.aS <= 0) {
                this.aS = 0;
            }
            er.g(4);
        } else if (er.ax[6]) {
            dm.g = 10;
            if (this.aS < aX.a() - 1) {
                ++this.aS;
            }
            er.g(6);
        }
        if (this.aS < 0) {
            this.aS = -1;
            return;
        }
        this.aS = this.a(this.aS, this.aZ - 1, false);
        ax ax2 = null;
        if (this.aS != n2 && this.aS >= 0 && this.aS <= aX.a() - 1) {
            this.ap = null;
            this.j();
            dx.aC = 0;
            df.aX.c(0, aQ[this.aS][1] - this.Y - dx.V / 2);
            ax2 = (ax)aX.a(this.aS);
        }
        super.a_();
    }

    public void g() {
        try {
            int n2;
            if (this.aS >= aX.a() || this.aS == -1) {
                dx.aC = 0;
                return;
            }
            this.aD = null;
            this.aE = null;
            this.aF = null;
            if (this.aS >= this.aZ || this.aS == -1) {
                dx.aC = 0;
                return;
            }
            ax ax2 = (ax)aX.a(this.aS);
            if (ax2 == null) {
                this.aD = null;
                this.aF = null;
                this.ap = null;
                return;
            }
            this.aJ = ax2.g;
            this.aD = ax2.k;
            this.aG = ax2.m;
            this.aF = null;
            this.ap = null;
            if (dx.al > 0) {
                int n3 = this.aD.length;
                if (n3 * er.aj > dx.W - this.aT) {
                    this.ap = new du(dx.am, dx.an, dx.al, dx.W, 0, 0, n3 * er.aj - (dx.W - this.aT));
                } else if (er.I) {
                    this.ap = new du(dx.am, dx.an, dx.al, dx.W - this.aT, 0, 0, 0);
                }
                this.j();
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
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public void b_() {
        Object object;
        int n2;
        boolean bl2 = false;
        if (this.ap != null && er.c(this.ap.e, this.ap.f, this.ap.a, this.ap.c)) {
            this.ap.b();
            bl2 = true;
        }
        if (er.I && !bl2) {
            this.aV.b();
            df.aX.c = this.aV.i;
        }
        if (er.b(this.X, this.Y, dx.U, dx.V) && !bl2) {
            for (n2 = 0; n2 < aQ.length; ++n2) {
                if (!er.c(aQ[n2][0] - this.aR / 2 - 2, aQ[n2][1] - 2 - df.aX.c, this.aR + 4, this.aR + 4)) continue;
                if (n2 != this.aS) {
                    this.ap = null;
                    this.aS = n2;
                    dx.aC = 0;
                } else if (dx.al == 0) {
                    if (this.aS == -1) {
                        return;
                    }
                    object = new t("TabSkillsNew vecmenu2");
                    object = this.i();
                    if (object != null && ((t)object).a() > 0) {
                        er.t.a((t)object, 2, fr.bX, false, null);
                    }
                }
                er.aa = false;
                this.j();
                break;
            }
            if (dx.al == 0) {
                dx.aC = 0;
            }
            er.aa = false;
        }
        if (this.aW != null && dx.aC > dx.ao) {
            for (n2 = 0; n2 < this.aW.a(); ++n2) {
                object = (eo)this.aW.a(n2);
                ((eo)object).c();
            }
        }
        super.b_();
    }

    public t i() {
        t t2 = new t("TabSkillsNew menu2");
        t2.a(this.aU);
        this.aT = (t2.a() + 1) / 2 * eo.x;
        return t2;
    }

    public void j() {
        if (dx.al > 0 && er.I && this.aS >= 0) {
            this.aW = this.i();
            this.a(this.aW);
        }
    }

    static {
        aX = new t();
    }
}

