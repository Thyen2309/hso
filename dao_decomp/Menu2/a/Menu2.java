/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.Item;
import a.MainItem;
import a.ManageriCommand;
import a.Player;
import a.ak;
import a.bg;
import a.bx;
import a.cE;
import a.cR;
import a.cT;
import a.cf;
import a.cg;
import a.df;
import a.eh;
import a.fb;
import a.fl;
import a.iCommand;
import a.l;
import a.mVector;
import a.o;
import a.qA;

public final class Menu2
extends cg {
    public boolean a;
    private mVector g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private static int p;
    private static int q;
    private static int r;
    private static int s;
    private int t;
    private int u;
    private String v = "";
    private String[] w;
    public eh b;
    public static boolean c;
    private static boolean x;
    private static boolean y;
    private static boolean z;
    public static byte d;
    private mVector A;
    public static qA e;
    private int B;
    private int C;
    public static int f;
    private byte D;
    private byte E = 0;
    private int F;
    private int G;
    private boolean H = false;
    private int I;
    private boolean J = false;
    private iCommand K;
    private iCommand L;
    private int M;
    private int N;
    private int O;
    private int P;
    private int Q;
    private int[] R = new int[3];
    private boolean S;
    private boolean T;
    private int U;
    private int V;
    private int W;
    private int X;

    static {
        c = false;
        x = false;
        y = true;
        z = true;
        e = null;
    }

    public final void a(mVector mVector2, int n, String object, boolean n2, mVector object2) {
        z = false;
        this.H = false;
        this.U = 0;
        this.b = null;
        this.Z = null;
        d = 0;
        x = n2;
        this.A = object2;
        this.i = 0;
        if (x && (this.A == null || this.A.c() == 0)) {
            return;
        }
        this.v = object;
        c = false;
        this.h = 0;
        this.t = n;
        if (mVector2 == null || mVector2.c() == 0) {
            return;
        }
        this.g = mVector2;
        this.a = true;
        if (n == -1) {
            this.g.add(new iCommand(df.Z, 1, this));
            this.o = 0;
            this.l = 60;
            this.m = 60;
            n = 0;
            while (n < mVector2.c()) {
                object = (iCommand)mVector2.a(n);
                n2 = a.o.k.a(((iCommand)object).a);
                if (n2 > this.l - 8) {
                    ((iCommand)object).b = a.o.d.a(((iCommand)object).a, this.l - 8);
                }
                ++n;
            }
            this.O = mVector2.c() * this.l - 1;
            if (this.O > cT.W - 2) {
                this.O = cT.W - 2;
            }
            this.j = cT.Y - this.O / 2;
            if (this.j < 1) {
                this.j = 1;
            }
            this.k = cT.X - this.m - (cT.aa + 1);
            if (cT.A) {
                this.k -= 3;
            }
            this.k += 27;
            this.n = this.k;
            r = this.g.c() * this.l - cT.W;
            if (r < 0) {
                r = 0;
            }
            p = 0;
            q = 0;
            s = 50;
        } else {
            if (x) {
                e = (qA)this.A.a(0);
            }
            this.l = cT.aa;
            if (cT.A) {
                this.l = 32;
            }
            this.u = cT.X / 4 * 3 / this.l - (n2 != 0 ? 2 : 1);
            if (cT.A) {
                ++this.u;
            }
            this.O = cT.W / 3;
            if (this.O < a.o.f.a((String)object) + 30) {
                this.O = a.o.f.a((String)object) + 30;
            }
            this.o = cT.aa;
            if (n2 != 0) {
                this.o += this.l;
            }
            n = 120;
            int n3 = 30;
            if (n2 != 0) {
                n3 = 50;
            }
            n2 = 0;
            while (n2 < mVector2.c()) {
                object2 = (iCommand)mVector2.a(n2);
                int n4 = a.o.f.a(((iCommand)object2).a) + n3;
                if (n4 > n) {
                    n = n4;
                }
                ++n2;
            }
            if (this.O < n) {
                this.O = n;
            }
            if (this.O > cT.W) {
                this.O = cT.W;
            }
            p = 0;
            q = 0;
            iCommand iCommand2 = null;
            iCommand2 = cT.A ? new iCommand(df.Z, 1, this) : new iCommand(df.af, 1, this);
            if (mVector2.c() > this.u) {
                this.m = this.u * this.l + 8;
                r = (mVector2.c() - this.u) * this.l;
            } else {
                this.m = mVector2.c() * this.l + 8;
                r = 0;
            }
            this.i();
            this.n = this.k;
            if (cT.A) {
                iCommand2.a(this.j + this.O - 11, this.k - this.o + cT.aa / 2 - 2, cf.t, "");
            }
            this.Z = iCommand2;
        }
        if (cT.A) {
            this.h = -1;
        }
        z = true;
        this.h();
    }

    public final void b(mVector mVector2, int n, String string, boolean n2, mVector mVector3) {
        this.H = true;
        z = false;
        this.U = 0;
        this.b = null;
        this.Z = null;
        d = 0;
        x = false;
        this.A = null;
        this.i = 0;
        if (x && (this.A == null || this.A.c() == 0)) {
            return;
        }
        this.v = string;
        c = false;
        this.h = 0;
        this.t = 2;
        if (mVector2.c() == 0) {
            return;
        }
        this.g = mVector2;
        this.a = true;
        if (x) {
            e = (qA)this.A.a(0);
        }
        this.l = cT.aa;
        if (cT.A) {
            this.l = 32;
        }
        this.u = cT.X / 4 * 3 / this.l - 1;
        if (cT.A) {
            ++this.u;
        }
        this.O = cT.W / 3;
        if (this.O < a.o.f.a(string) + 30) {
            this.O = a.o.f.a(string) + 30;
        }
        this.o = cT.aa;
        n = 120;
        int n3 = 0;
        while (n3 < mVector2.c()) {
            iCommand iCommand2 = (iCommand)mVector2.a(n3);
            n2 = a.o.f.a(iCommand2.a) + 30;
            if (n2 > n) {
                n = n2;
            }
            ++n3;
        }
        if (this.O < n) {
            this.O = n;
        }
        if (this.O > cT.W) {
            this.O = cT.W;
        }
        p = 0;
        q = 0;
        iCommand iCommand3 = null;
        iCommand3 = cT.A ? new iCommand(df.Z, 1, this) : new iCommand(df.af, 1, this);
        if (mVector2.c() > this.u) {
            this.m = this.u * this.l + 8;
            r = (mVector2.c() - this.u) * this.l;
        } else {
            this.m = mVector2.c() * this.l + 8;
            r = 0;
        }
        this.i();
        this.n = this.k;
        if (cT.A) {
            iCommand3.a(this.j + this.O - 11, this.k - this.o + cT.aa / 2 - 2, cf.t, "");
        }
        this.Z = iCommand3;
        if (cT.A) {
            this.h = -1;
        }
        z = true;
        this.h();
    }

    public final void a(mVector mVector2, int n, int n2, int n3, String object) {
        z = false;
        this.H = false;
        this.U = 0;
        this.Z = null;
        this.b = null;
        x = false;
        this.A = null;
        this.v = object;
        c = false;
        d = 0;
        this.h = 0;
        this.B = n2;
        this.C = n3;
        this.t = 2;
        this.a = true;
        this.g = new mVector("Menu2 menuItem2");
        this.l = cT.aa;
        if (cT.A) {
            this.l = 32;
        }
        this.u = cT.X / 4 * 3 / this.l - 1;
        if (cT.A) {
            ++this.u;
        }
        this.O = cT.W / 3;
        this.o = this.l;
        n = 120;
        if (120 < a.o.f.a((String)object) + 30) {
            n = a.o.f.a((String)object) + 30;
        }
        n2 = 0;
        while (n2 < mVector2.c()) {
            iCommand iCommand2 = (iCommand)mVector2.a(n2);
            object = new iCommand(iCommand2.a, 2, this);
            n3 = a.o.f.a(iCommand2.a) + 20;
            if (n3 > n) {
                n = n3;
            }
            this.g.add(object);
            ++n2;
        }
        iCommand iCommand3 = null;
        iCommand3 = cT.A ? new iCommand(df.Z, 1, this) : new iCommand(df.af, 1, this);
        this.O = n;
        if (this.O > cT.W) {
            this.O = cT.W;
        }
        if (this.g.c() > this.u) {
            this.m = this.u * this.l + 8;
            r = (this.g.c() - this.u) * this.l;
        } else {
            this.m = this.g.c() * this.l + 8;
            r = 0;
        }
        p = 0;
        q = 0;
        this.i();
        this.n = this.k;
        if (cT.A) {
            iCommand3.a(this.j + this.O - 11, this.k - this.o + cT.aa / 2 - 2, cf.t, "");
        }
        this.Z = iCommand3;
        if (cT.A) {
            this.h = -1;
        }
        z = true;
        this.h();
    }

    public final void a(mVector mVector2, String string, int n, byte by2, boolean bl2, int n2) {
        z = false;
        this.H = false;
        this.U = 0;
        this.Z = null;
        d = 1;
        this.i = 0;
        this.v = string;
        c = false;
        x = false;
        this.C = n;
        f = n;
        this.D = by2;
        this.I = n2;
        this.h = 0;
        this.g = mVector2 == null || mVector2.c() == 0 ? new mVector("Menu2 menuItem3") : mVector2;
        this.a = true;
        this.l = cT.aa;
        if (cT.A) {
            this.l = 32;
        }
        this.u = 0;
        this.O = cT.W - 10;
        if (this.O > 300) {
            this.O = 300;
        }
        this.w = a.o.i.a(string, this.O - 20);
        this.o = cT.aa;
        p = 0;
        q = 0;
        int n3 = this.w.length;
        if (!bl2) {
            this.g.add(new iCommand(df.Z, 1, this));
        } else if (n3 == 1) {
            n3 = 2;
        }
        this.m = (n3 + 2) * cT.ab + ((this.g.c() - 1) / 2 + 1) * (iCommand.k + 5) + 5;
        r = 0;
        this.j = cT.Y - this.O / 2;
        this.n = this.k = cT.X - this.m - 10;
        this.b = new eh();
        this.b.a(string, 0, this.j + 10, this.k + 10 + cT.ab, this.O - 20, a.o.j);
        Menu2 menu2 = this;
        int n4 = menu2.g.c();
        if (n4 == 1) {
            menu2.M = menu2.j + menu2.O / 2;
            menu2.N = 0;
        } else {
            menu2.N = 20;
            menu2.M = menu2.j + menu2.O / 2 - menu2.N / 2 - iCommand.j / 2;
        }
        n = 0;
        while (n < n4) {
            iCommand iCommand2 = (iCommand)menu2.g.a(n);
            if (n4 == 3 && n == 2) {
                iCommand2.a(menu2.j + menu2.O / 2, menu2.k + menu2.m - iCommand.k - (n4 - 1) / 2 * (iCommand.k + 5) + 7 + n / 2 * (iCommand.k + 5), null, iCommand2.a);
            } else {
                iCommand2.a(menu2.M + n % 2 * (iCommand.j + menu2.N), menu2.k + menu2.m - iCommand.k - (n4 - 1) / 2 * (iCommand.k + 5) + 7 + n / 2 * (iCommand.k + 5), null, iCommand2.a);
            }
            if (n == 0) {
                iCommand2.g = true;
            }
            ++n;
        }
        if (cT.A) {
            this.h = -1;
        }
        z = true;
        this.h();
    }

    public final void b() {
        this.J = cf.I;
        this.E = 1;
        z = false;
        this.H = false;
        this.U = 0;
        this.Z = null;
        d = (byte)2;
        this.i = 0;
        this.v = "";
        c = false;
        x = false;
        this.h = 0;
        this.O = cT.W - 40;
        this.a = true;
        this.l = 40;
        p = 0;
        q = 0;
        this.F = 0;
        this.m = 40;
        this.G = (byte)(this.O / this.m);
        this.g = new mVector("Menu2 menuItems");
        iCommand iCommand2 = new iCommand(df.cI, 3, 2, (cg)this);
        iCommand iCommand3 = new iCommand(df.cu, 4, 4, (cg)this);
        iCommand iCommand4 = new iCommand(df.ct, 5, 3, (cg)this);
        iCommand iCommand5 = new iCommand(df.eo, 6, 0, (cg)this);
        iCommand iCommand6 = new iCommand(df.bd, 7, 1, (cg)this);
        this.L = new iCommand(df.gl, 14, 10, (cg)this);
        this.K = new iCommand(String.valueOf(df.cT) + "/" + df.cS, 8, 5, (cg)this);
        iCommand iCommand7 = new iCommand(df.dI, 11, 9, (cg)this);
        iCommand iCommand8 = new iCommand(df.cG, 12, 8, (cg)this);
        this.g.add(this.L);
        this.g.add(iCommand5);
        this.g.add(iCommand6);
        if (cR.f.cO != null) {
            iCommand5 = new iCommand(df.eE, 9, 6, (cg)this);
            this.g.add(iCommand5);
        }
        if (Player.N != null) {
            iCommand5 = new iCommand(df.aS, 10, 7, (cg)this);
            this.g.add(iCommand5);
        }
        this.g.add(iCommand2);
        this.g.add(iCommand4);
        this.g.add(iCommand7);
        this.g.add(iCommand3);
        this.g.add(this.K);
        this.g.add(iCommand8);
        if (this.G > this.g.c()) {
            this.G = this.g.c();
        }
        this.O = this.G * this.m;
        r = 0;
        this.j = !this.J ? cT.Y - this.O / 2 : 20;
        this.n = this.k = cT.X - 40;
        if (cT.A) {
            this.h = -1;
        }
        z = true;
        int n = 0;
        while (n < this.g.c()) {
            iCommand2 = (iCommand)this.g.a(n);
            iCommand2.b(this.j + this.m / 2 + n * this.m, this.k + this.m / 2, cf.y[iCommand2.subIndex], iCommand2.a, 0, -32);
            ++n;
        }
        r = (this.g.c() - this.G) * this.m;
        this.h = -1;
        this.h();
    }

    private void h() {
        int n = 0;
        while (n < this.R.length) {
            this.R[n] = 0;
            ++n;
        }
        this.P = 0;
        this.Q = 0;
        this.S = false;
        this.T = false;
        this.U = 0;
        this.V = 0;
    }

    private void i() {
        switch (this.t) {
            case 0: {
                this.j = 2;
                this.k = cT.X - cT.aa - this.m - 2;
                if (!cT.A) break;
                this.k += cT.aa;
                return;
            }
            case 1: {
                this.j = cT.W - this.O - 2;
                this.k = cT.X - cT.aa - this.m - 2;
                if (!cT.A) break;
                this.k += cT.aa;
                return;
            }
            case 2: 
            case 4: {
                this.j = cT.Y - this.O / 2;
                this.k = cT.X / 2 - this.m / 2 - 2 + this.l / 2 + 6;
                return;
            }
            case 3: {
                this.j = 2;
                this.k = 2;
            }
        }
    }

    public final void a(int n, int n2) {
        Object object = Item.V;
        switch (n) {
            case 0: {
                this.a = false;
                object = (iCommand)this.g.a(this.h);
                Menu2.a((iCommand)object);
                break;
            }
            case 2: {
                cE.gI().b((short)this.C, (byte)this.B, (byte)this.h);
                this.a = false;
                cT.S = false;
                break;
            }
            case 3: {
                this.a = false;
                cR.b().j();
                break;
            }
            case 4: {
                this.a = false;
                cR.b().C.a();
                break;
            }
            case 5: {
                this.a = false;
                cR.b().B.a();
                break;
            }
            case 6: {
                this.a = false;
                bg.a.a();
                break;
            }
            case 7: {
                cR.b().A.a();
                break;
            }
            case 8: {
                bg.b.a();
                break;
            }
            case 9: {
                bg.c.a();
                break;
            }
            case 10: {
                cR.b().x.a();
                break;
            }
            case 11: {
                cE.gI().g((byte)-56);
                cT.a(df.aG);
                break;
            }
            case 12: {
                cR.f.N();
                a.l.a().c();
                cT.b.c();
                cR.f = new Player(0, 0, "unname", 0, 0);
                break;
            }
            case 20: {
                break;
            }
            case 1: {
                this.f();
                break;
            }
            case 13: {
                break;
            }
            case 14: {
                mVector mVector2 = new mVector("Menu2 vecngua");
                this.a = false;
                if (cR.f.ee != -1) {
                    bg.d.a();
                    break;
                }
                int n3 = 0;
                while (n3 < ((mVector)object).c()) {
                    short s2;
                    MainItem mainItem = (MainItem)((mVector)object).a(n3);
                    if (mainItem != null && mainItem.u == 4 && ((s2 = (short)mainItem.O) == 62 || s2 == 63 || s2 == 64 || s2 == 65 || s2 == 66)) {
                        mVector2.add(mainItem);
                    }
                    ++n3;
                }
                if (mVector2.c() > 0) {
                    cR.b().a(mVector2);
                    break;
                }
                cT.a(df.R);
            }
        }
        super.a(n, n2);
    }

    public final void c() {
        int n;
        if (!y) {
            return;
        }
        if (!this.a) {
            return;
        }
        boolean bl2 = false;
        if (x) {
            if (cT.ak[2]) {
                bl2 = true;
                --this.h;
                if (this.h < 0) {
                    this.h = this.g.c() - 1;
                }
                cT.c(2);
            } else if (cT.ak[8]) {
                bl2 = true;
                ++this.h;
                if (this.h > this.g.c() - 1) {
                    this.h = 0;
                }
                cT.c(8);
            }
            n = this.i--;
            if (cT.ak[4]) {
                cT.c(4);
            }
            if (cT.ak[6]) {
                ++this.i;
                cT.c(6);
            }
            this.i = cg.a(this.i, this.A.c() - 1, true);
            if (this.i != n) {
                e = (qA)this.A.a(this.i);
            }
        } else if (d == 1) {
            n = this.h;
            if (cT.al[4] || cT.al[2]) {
                --this.h;
                cT.d(4);
                cT.d(2);
            } else if (cT.al[6] || cT.al[8]) {
                ++this.h;
                cT.d(6);
                cT.d(8);
            }
            this.h = cg.a(this.h, this.g.c() - 1, false);
            if (n != this.h) {
                n = 0;
                while (n < this.g.c()) {
                    iCommand iCommand2 = (iCommand)this.g.a(n);
                    iCommand2.g = n == this.h;
                    ++n;
                }
            }
            if (cT.al[5]) {
                cT.d(5);
                if (this.h < this.g.c() && this.h >= 0) {
                    ((iCommand)this.g.a(this.h)).a();
                }
            }
        } else if (d == 0) {
            if (cT.ak[2] || cT.ak[4]) {
                bl2 = true;
                --this.h;
                if (this.h < 0) {
                    this.h = this.g.c() - 1;
                }
                cT.c(2);
                cT.c(4);
            } else if (cT.ak[8] || cT.ak[6]) {
                bl2 = true;
                ++this.h;
                if (this.h > this.g.c() - 1) {
                    this.h = 0;
                }
                cT.c(6);
                cT.c(8);
            }
        }
        if (bl2) {
            p = this.t == -1 ? this.h * this.l + this.l - cT.W / 2 : (this.h + 1) * this.l - this.m / 2;
            if (p > r) {
                p = r;
            }
            if (p < 0) {
                p = 0;
            }
            if (this.h == this.g.c() - 1 || this.h == 0) {
                q = p;
            }
        }
        if (d == 0) {
            if (this.t == -1) {
                this.j();
            } else {
                Menu2 menu2 = this;
                if (cT.ak[5]) {
                    cT.m();
                    cT.l();
                    menu2.f();
                    iCommand iCommand3 = (iCommand)menu2.g.a(menu2.h);
                    Menu2.a(iCommand3);
                } else if (cT.ak[12]) {
                    cT.m();
                    cT.l();
                    menu2.f();
                    iCommand iCommand4 = (iCommand)menu2.g.a(menu2.h);
                    Menu2.a(iCommand4);
                }
                if (cT.S && x) {
                    int n2 = menu2.i--;
                    if (cT.c(menu2.j + 13 - 14, menu2.n - menu2.o + cT.aa + menu2.l / 2 - 14, 28, 28)) {
                        cT.S = false;
                    }
                    if (cT.c(menu2.j + menu2.O - 13 - 14, menu2.n - menu2.o + cT.aa + menu2.l / 2 - 14, 28, 28)) {
                        ++menu2.i;
                        cT.S = false;
                    }
                    menu2.i = cg.a(menu2.i, menu2.A.c() - 1, true);
                    if (menu2.i != n2) {
                        e = (qA)menu2.A.a(menu2.i);
                    }
                }
                if (cT.Q) {
                    if (!menu2.S && cT.a(menu2.j, menu2.k, menu2.O, menu2.m)) {
                        int n3 = 0;
                        while (n3 < menu2.R.length) {
                            menu2.R[0] = cT.af;
                            ++n3;
                        }
                        menu2.Q = cT.af;
                        menu2.S = true;
                        menu2.T = menu2.V != 0;
                        menu2.V = 0;
                    } else if (menu2.S) {
                        int n4;
                        ++menu2.P;
                        if (menu2.P > 5 && menu2.Q == cT.af && !menu2.T) {
                            menu2.Q = -1000;
                            menu2.h = (p + cT.af - menu2.k) / menu2.l;
                        }
                        if ((n4 = cT.af - menu2.R[0]) != 0 && menu2.h != -1) {
                            menu2.h = -1;
                        }
                        int n5 = menu2.R.length - 1;
                        while (n5 > 0) {
                            menu2.R[n5] = menu2.R[n5 - 1];
                            --n5;
                        }
                        menu2.R[0] = cT.af;
                        if ((p -= n4) < 0) {
                            p = 0;
                        }
                        if (p > r) {
                            p = r;
                        }
                        if (q < 0 || q > r) {
                            n4 /= 2;
                        }
                        q -= n4;
                    }
                }
                if (cT.U && menu2.S) {
                    int n6 = cT.af - menu2.R[0];
                    cT.U = false;
                    if (a.ak.e(n6) < 20 && a.ak.e(cT.af - menu2.Q) < 20 && !menu2.T && cT.S) {
                        menu2.V = 0;
                        p = q;
                        menu2.Q = -1000;
                        menu2.h = (p + cT.af - menu2.k) / menu2.l;
                        menu2.P = 0;
                        menu2.U = 1;
                    } else if (menu2.h != -1 && menu2.P > 5) {
                        menu2.P = 0;
                        menu2.U = 1;
                    } else if (menu2.h == -1 && !menu2.T) {
                        if (q < 0) {
                            p = 0;
                        } else if (q > r) {
                            p = r;
                        } else {
                            int n7 = cT.af - menu2.R[0] + (menu2.R[0] - menu2.R[1]) + (menu2.R[1] - menu2.R[2]);
                            n7 = n7 > 10 ? 10 : (n7 < -10 ? -10 : 0);
                            menu2.V = -n7 * 100;
                        }
                    }
                    menu2.S = false;
                    menu2.P = 0;
                    cT.U = false;
                }
                if (cT.R && menu2.S) {
                    menu2.S = false;
                }
            }
            if (cT.S && !cT.c(this.j - 5, this.n - 5 - this.o, this.O + 10, this.m + 10 + this.o) && !this.H) {
                this.f();
            }
        } else if (d == 2) {
            this.j();
            if (cT.S && !cT.c(this.j - 5, this.k - 5, this.O + 10, this.m + 10)) {
                this.E = (byte)-1;
            }
        }
        super.d();
    }

    private void j() {
        int n;
        int n2;
        if (cT.Q) {
            if (!this.S && cT.a(this.j, this.k, this.O, this.m)) {
                n2 = 0;
                while (n2 < this.R.length) {
                    this.R[0] = cT.ae;
                    ++n2;
                }
                this.Q = cT.ae;
                this.S = true;
                this.T = this.V != 0;
                this.V = 0;
            } else if (this.S) {
                ++this.P;
                if (this.P > 5 && this.Q == cT.ae && !this.T) {
                    this.Q = -1000;
                    this.h = (p + cT.ae - this.j) / this.l;
                }
                if ((n2 = cT.ae - this.R[0]) != 0 && this.h != -1) {
                    this.h = -1;
                }
                n = this.R.length - 1;
                while (n > 0) {
                    this.R[n] = this.R[n - 1];
                    --n;
                }
                this.R[0] = cT.ae;
                if ((p -= n2) < 0) {
                    p = 0;
                }
                if (p > r) {
                    p = r;
                }
                if (q < 0 || q > r) {
                    n2 /= 2;
                }
                q -= n2;
            }
        }
        if (cT.U && this.S) {
            n2 = cT.ae - this.R[0];
            cT.U = false;
            if (a.ak.e(n2) < 20 && a.ak.e(cT.ae - this.Q) < 20 && !this.T) {
                this.V = 0;
                p = q;
                this.Q = -1000;
                this.h = (p + cT.ae - this.j) / this.l;
                this.P = 0;
                this.U = 1;
            } else if (this.h != -1 && this.P > 5) {
                this.P = 0;
                this.U = 1;
            } else if (this.h == -1 && !this.T) {
                if (q < 0) {
                    p = 0;
                } else if (q > r) {
                    p = r;
                } else {
                    n = cT.ae - this.R[0] + (this.R[0] - this.R[1]) + (this.R[1] - this.R[2]);
                    n = n > 10 ? 10 : (n < -10 ? -10 : 0);
                    this.V = -n * 100;
                }
            }
            this.S = false;
            this.P = 0;
            cT.U = false;
        }
        if (cT.R && this.S) {
            this.S = false;
        }
    }

    public final void b(bx bx2) {
        cT.a(bx2);
        if (!z) {
            return;
        }
        if (d == 1) {
            int n = this.j + 6;
            int n2 = this.k + 8;
            cg.a(bx2, this.j, this.n, this.O, this.m, 12);
            qA qA2 = qA.a(this.C, this.D);
            if (qA2 != null) {
                qA2.b(bx2, this.j + this.O - 10, this.k);
                cg.a(bx2, qA2.cB, n + 10, n2, 0);
                if (this.b != null) {
                    this.b.a(bx2, this.I);
                }
                cT.a(bx2);
                n = 0;
                while (n < this.g.c()) {
                    iCommand iCommand2 = (iCommand)this.g.a(n);
                    iCommand2.a(bx2, iCommand2.h, iCommand2.i);
                    ++n;
                }
            }
            return;
        }
        if (d == 0) {
            int n;
            int n3;
            cg.a(bx2, this.j - 6, this.n - this.o - 6, this.O + 12, this.m + this.o + 12, 0);
            cg.a(bx2, this.j, this.n, this.O, this.m, (byte)2);
            a.o.c.a(bx2, this.v, this.j + this.O / 2, this.n - this.o + cT.aa / 4, 2, true);
            if (x) {
                if (cT.B) {
                    fl.c(bx2, this.j, this.k - this.o + cT.aa + 2, this.O, this.l - 4, 1);
                } else {
                    n3 = 0;
                    while (n3 <= this.O / 32) {
                        if (n3 < this.O / 32) {
                            bx2.a(fl.aP[1], 0, 0, 32, this.l - 4, 0, this.j + (n3 << 5), this.n - this.o + cT.aa + 2, 0);
                        } else {
                            bx2.a(fl.aP[1], 0, 0, 32, this.l - 4, 0, this.j + this.O - 32, this.n - this.o + cT.aa + 2, 0);
                        }
                        ++n3;
                    }
                }
                if (this.A.c() > 1) {
                    bx2.a(fl.aP[7], 0, 16, 13, 8, 6, this.j + 8 - cT.ai % 3, this.n - this.o + cT.aa + this.l / 2, 3);
                    bx2.a(fl.aP[7], 0, 24, 13, 8, 6, this.j + this.O - 8 + cT.ai % 3, this.n - this.o + cT.aa + this.l / 2, 3);
                }
                cg.a(bx2, Menu2.e.cB, this.j + this.O / 2 + 13, this.n - this.o + cT.aa + this.l / 4 + 3, 2, 2);
                n3 = a.o.c.a(Menu2.e.cB) / 2 + 1;
                e.a(bx2, this.j + this.O / 2 - n3 - 2, this.n - this.o + cT.aa + this.l / 4 + 8);
            }
            if (!y) {
                return;
            }
            if (this.t == -1) {
                bx2.d(this.j + 2, this.n + 2, this.O - 4, this.m - 4);
                bx2.a(-q, 0);
                n3 = 0;
                while (n3 < this.g.c()) {
                    if (n3 == this.h) {
                        bx2.a(cg.aL[3]);
                        bx2.a(this.j + n3 * this.l + 3, this.n + 3, this.l - 8, this.m - 6, 6, 6);
                    }
                    String[] stringArray = ((iCommand)this.g.a((int)n3)).b;
                    if (((iCommand)this.g.a((int)n3)).b == null) {
                        stringArray = new String[]{((iCommand)this.g.a((int)n3)).a};
                    }
                    int n4 = this.n + (this.m - stringArray.length * 14) / 2 + 1;
                    int n5 = 0;
                    while (n5 < stringArray.length) {
                        if (n3 == this.h) {
                            a.o.f.a(bx2, stringArray[n5], this.j + n3 * this.l + this.l / 2 - 1, n4 + n5 * 14, 2, true);
                        } else {
                            a.o.c.a(bx2, stringArray[n5], this.j + n3 * this.l + this.l / 2 - 1, n4 + n5 * 14, 2, true);
                        }
                        ++n5;
                    }
                    ++n3;
                }
                return;
            }
            bx2.d(this.j + 3, this.k + 3, this.O - 6, this.m - 6);
            bx2.a(0, -q);
            bx2.a(cg.aL[4]);
            if (this.t == 2 || this.t == 4) {
                n3 = 0;
                while (n3 < this.g.c() - 1) {
                    bx2.a(cg.aL[4]);
                    bx2.c(this.j + 8, this.k + 3 + this.l + n3 * this.l, this.O - 16, 1);
                    ++n3;
                }
            }
            if ((n3 = q / this.l - 1) < 0) {
                n3 = 0;
            }
            if ((n = n3 + this.u + 2) > this.g.c() && (n3 = (n = this.g.c()) - this.u - 2) < 0) {
                n3 = 0;
            }
            if (this.h > -1) {
                cg.a(bx2, this.j + 3, this.k + 3 + this.h * this.l, this.O - 6, this.l + 1);
            }
            int n6 = n3;
            while (n6 < n) {
                iCommand iCommand3 = (iCommand)this.g.a(n6);
                if (this.t == 2) {
                    iCommand3.c(bx2, this.j + this.O / 2, this.k + 6 + this.l / 4 + n6 * this.l, 2);
                } else if (this.t == 0 || this.t == 3) {
                    iCommand3.c(bx2, this.j + 6, this.k + 6 + this.l / 4 + n6 * this.l, 0);
                } else if (this.t == 1) {
                    iCommand3.c(bx2, this.j + this.O - 6, this.k + 6 + this.l / 4 + n6 * this.l, 1);
                } else if (this.t == 4) {
                    iCommand3.c(bx2, this.j + 10, this.k + 6 + this.l / 4 + n6 * this.l, 0);
                }
                ++n6;
            }
            cT.a(bx2);
            if (cR.p.a >= 0 && c && (n6 = cR.p.i()) >= 0) {
                fb.a(bx2, this.j - 6 - 70, this.k + 16 + n6 * this.l - cT.ab, 70, cT.ab, -1, df.gt);
                bx2.a(cg.ak, 0, 0, 12, 16, 4, this.j + 4 + cT.ai / 2 % 4, this.k + 14 + n6 * this.l, 10);
            }
            if (!this.H) {
                this.c(bx2);
                return;
            }
        } else if (d == 2) {
            iCommand iCommand4;
            int n;
            if (this.J) {
                bx2.a(cf.k[4], 0, 0, 20, 16, 0, this.j - 20, this.k + this.m - 16, 0);
                bx2.a(cf.k[4], 20, 0, 20, 16, 0, this.j + this.F, this.k + this.m - 16, 0);
                if (this.F == this.m) {
                    bx2.a(cf.n, 20, 0, 20, 40, 2, this.j, this.k, 0);
                    bx2.a(cf.n, 20, 0, 20, 40, 0, this.j + 20, this.k, 0);
                } else {
                    n = 0;
                    while (n < this.F) {
                        if (n == 0) {
                            bx2.a(cf.n, 0, 0, 40, 40, 2, this.j, this.k, 0);
                        } else if (n + this.m >= this.F) {
                            bx2.a(cf.n, 0, 0, 40, 40, 0, this.j + n, this.k, 0);
                        } else {
                            bx2.a(cf.n, 0, 20, 40, 40, 0, this.j + n, this.k, 0);
                        }
                        n += this.m;
                    }
                }
                bx2.d(this.j + 5, this.k - 20, this.F - 10, this.m + 20);
            } else {
                bx2.a(cf.k[4], 0, 0, 20, 16, 0, this.j + this.O / 2 - this.F / 2 - 20, this.k + this.m - 16, 0);
                bx2.a(cf.k[4], 20, 0, 20, 16, 0, this.j + this.O / 2 + this.F / 2, this.k + this.m - 16, 0);
                if (this.F == this.m) {
                    bx2.a(cf.n, 20, 0, 20, 40, 2, this.j + this.O / 2 - 20, this.k, 0);
                    bx2.a(cf.n, 20, 0, 20, 40, 0, this.j + this.O / 2, this.k, 0);
                } else {
                    n = 0;
                    while (n < this.F) {
                        if (n == 0) {
                            bx2.a(cf.n, 0, 0, 40, 40, 2, this.j + this.O / 2 - this.F / 2 + n, this.k, 0);
                        } else if (n + this.m >= this.F) {
                            bx2.a(cf.n, 0, 0, 40, 40, 0, this.j + this.O / 2 - this.F / 2 + n, this.k, 0);
                        } else {
                            bx2.a(cf.n, 0, 20, 40, 40, 0, this.j + this.O / 2 - this.F / 2 + n, this.k, 0);
                        }
                        n += this.m;
                    }
                }
                bx2.d(this.j + this.O / 2 - this.F / 2 + 5, this.k - 20, this.F - 10, this.m + 20);
            }
            bx2.a(-q, 0);
            n = 0;
            while (n < this.g.c()) {
                iCommand4 = (iCommand)this.g.a(n);
                iCommand4.a(bx2, iCommand4.h, iCommand4.i);
                ++n;
            }
            cT.a(bx2);
            bx2.a(-q, 0);
            n = 0;
            while (n < this.g.c()) {
                iCommand4 = (iCommand)this.g.a(n);
                iCommand4.b(bx2, iCommand4.h, iCommand4.i, 2);
                ++n;
            }
        }
    }

    public final void f() {
        this.a = false;
        this.H = false;
        cT.S = false;
        cT.U = false;
        cT.V = true;
    }

    public final void g() {
        if (this.E > 0) {
            this.E = (byte)(this.E + 1);
            if (this.F < this.O) {
                this.F += this.m;
                if (this.F >= this.O) {
                    this.F = this.O;
                    this.E = 0;
                }
            }
        } else if (this.E < 0) {
            this.E = (byte)(this.E - 1);
            if (this.F > 0) {
                this.F -= this.m;
                if (this.F <= 0) {
                    this.F = 0;
                    this.E = 0;
                    this.f();
                }
            }
        }
        if (!z) {
            return;
        }
        Menu2 menu2 = this;
        if (menu2.V != 0 && !menu2.S) {
            if ((p += menu2.V / 100) < 0) {
                p = 0;
            } else if (p > r) {
                p = r;
            } else {
                q = p;
            }
            menu2.V = menu2.V * 9 / 10;
            if (menu2.V < 100 && menu2.V > -100) {
                menu2.V = 0;
            }
        }
        if (q != p && !menu2.S) {
            menu2.W = p - q << 2;
            menu2.X += menu2.W;
            q += menu2.X >> 4;
            menu2.X &= 0xF;
        }
        if (d == 1) {
            if (this.b != null) {
                this.b.b();
            }
            int n = 0;
            while (n < this.g.c()) {
                iCommand iCommand2 = (iCommand)this.g.a(n);
                iCommand2.b();
                ++n;
            }
        } else if (d == 2 && !cT.T && this.E == 0) {
            int n = 0;
            while (n < this.g.c()) {
                iCommand iCommand3 = (iCommand)this.g.a(n);
                iCommand3.b(q, 0);
                ++n;
            }
        }
        if (this.n > this.k) {
            int n = this.n - this.k >> 1;
            if (n < 1) {
                n = 1;
            }
            this.n -= n;
        }
        if (s != 0 && (s >>= 1) < 0) {
            s = 0;
        }
        if (this.U > 0) {
            --this.U;
            if (this.U == 0) {
                this.a = false;
                if (this.h >= 0) {
                    iCommand iCommand4 = (iCommand)this.g.a(this.h);
                    Menu2.a(iCommand4);
                    cT.m();
                    cT.l();
                    cT.V = true;
                    cT.S = false;
                }
            }
        }
        super.e();
    }

    private static void a(iCommand iCommand2) {
        if (iCommand2 != null) {
            if (iCommand2.c == null) {
                if (iCommand2.d != null) {
                    ManageriCommand.gI().checkicommand(iCommand2.index, iCommand2.subIndex);
                    iCommand2.d.a((int)iCommand2.index, iCommand2.subIndex);
                } else {
                    cT.a.a_(iCommand2.index, iCommand2.subIndex);
                }
            }
            cT.S = false;
        }
    }
}
