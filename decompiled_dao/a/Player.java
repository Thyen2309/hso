/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.AUTO;
import a.Cu;
import a.Item;
import a.LoadMap;
import a.LvSkill;
import a.MainInfoItem;
import a.MainListSkill;
import a.MainScreen;
import a.Object_Effect_Skill;
import a.Skill;
import a.TabShopNew;
import a.aa;
import a.af;
import a.ah;
import a.ak;
import a.ao;
import a.be;
import a.bg;
import a.bx;
import a.cE;
import a.cR;
import a.cT;
import a.cf;
import a.cg;
import a.cj;
import a.d;
import a.df;
import a.dh;
import a.dr;
import a.ds;
import a.dw;
import a.ew;
import a.fl;
import a.iCommand;
import a.m;
import a.mVector;
import a.qA;
import a.w;
import a.y;

public final class Player
extends qA {
    public static iCommand a;
    public static iCommand b;
    public static iCommand c;
    public static int d;
    public static int e;
    public static int f;
    public static int g;
    public static int h;
    public static int i;
    public static long j;
    public static boolean k;
    public static boolean l;
    public static boolean m;
    public static boolean n;
    public static byte o;
    public static byte p;
    public static be q;
    private static boolean ej;
    public static Cu[] timeDelaySkill;
    public static Cu[] timeDelayPotion;
    public static int t;
    public static int u;
    public static int[][] v;
    public static ao[][] w;
    public static short xXX;
    public static short yYY;
    public static short z;
    public static byte A;
    private byte ek;
    private long el;
    public boolean B;
    public boolean C;
    public int D;
    public static byte[] E;
    private cj em;
    public int F = 1000000;
    public int G = 1000000;
    public static int[] H;
    public static int[] mCurentLvSkill;
    public static int[] mPlusLvSkill;
    public String[] K = new String[5];
    public MainInfoItem[] L;
    public ew M;
    public static w N;
    public static int O;
    public static int P;
    public static int Q;
    public static int R;
    public static int S;
    public static short[] T;
    public y U;
    private int en;
    private static byte eo;
    private long ep;
    private static short eq;
    private static int er;
    private static int es;
    private static byte et;
    private static byte eu;
    private int ev = 0;
    public static boolean V;
    public static int W;
    public static boolean X;

    static {
        d = 0;
        e = 0;
        f = 21;
        g = 0;
        h = 0;
        i = 0;
        k = false;
        l = false;
        m = false;
        n = true;
        o = 1;
        p = 0;
        ej = false;
        timeDelaySkill = new Cu[f];
        timeDelayPotion = new Cu[3];
        t = 0;
        u = 0;
        v = a.dw.a(2, 4);
        w = new ao[3][];
        xXX = (short)42;
        yYY = (short)20;
        z = (short)24;
        A = 0;
        int n = 0;
        while (n < w.length) {
            Player.w[n] = new ao[10];
            ++n;
        }
        H = new int[f];
        mCurentLvSkill = new int[f];
        mPlusLvSkill = new int[f];
        O = -1;
        P = -1;
        Q = 0;
        R = -1;
        S = -1;
        T = new short[0];
        eo = 0;
        eq = 0;
        er = 0;
        et = (byte)-1;
        eu = 0;
        V = false;
        W = 0;
        X = false;
    }

    public final boolean c_() {
        return true;
    }

    public Player(int n, byte by2, String string, int n2, int n3) {
        super(n, (byte)0, string, n2, n3);
        N = null;
        this.cu = 0;
        this.be = 40;
        this.bd = 30;
        this.bi = 6;
        this.cB = string;
        this.bh = 140;
        a = new iCommand(a.df.aa, 0, this);
        b = new iCommand(a.df.cc, 1, this);
        b.a(iCommand.j / 2, a.cT.X - iCommand.k / 2 - 2, null, Player.b.a);
        c = new iCommand(a.df.bC, 2, this);
        c.a(a.cT.W - iCommand.j / 2, a.cT.X - iCommand.k / 2 - 2, null, Player.c.a);
        this.dg = new ds();
        this.dh = new dh();
        k = false;
        this.bn = 1;
        this.bo = 2;
        n = 0;
        while (n < timeDelaySkill.length) {
            Player.timeDelaySkill[n] = new Cu();
            Player.timeDelaySkill[n].value = 0;
            Player.timeDelaySkill[n].timebegin = a.dw.a();
            ++n;
        }
        n = 0;
        while (n < timeDelayPotion.length) {
            Player.timeDelayPotion[n] = new Cu();
            Player.timeDelayPotion[n].value = 0;
            Player.timeDelayPotion[n].timebegin = a.dw.a();
            ++n;
        }
        this.el = a.dw.a();
        this.D = -1;
    }

    public final void p() {
        fl fl2 = new TabShopNew(Item.V, 0, a.df.dx, -1, 0);
        mVector mVector2 = new mVector("Player (init) v");
        mVector2.add(fl2);
        fl2 = new af(a.df.dp);
        mVector2.add(fl2);
        fl2 = new m(a.df.dq);
        mVector2.add(fl2);
        ((Player)object).U = new y(a.df.dr);
        mVector2.add(((Player)object).U);
        Object object = new dr();
        mVector2.add(object);
        object = new mVector("Player mcmdTest");
        if (a.cT.A) {
            fl2 = new bg(a.df.du, (mVector)object, 11);
            mVector2.add(fl2);
        } else {
            fl2 = new bg(a.df.dt, (mVector)object, 7);
            mVector2.add(fl2);
            object = new bg(a.df.du, (mVector)object, 11);
            mVector2.add(object);
        }
        a.cT.u.a(mVector2);
    }

    /*
     * Handled duff style switch with additional control
     * Enabled aggressive block sorting
     */
    public final void a(int n, int n2) {
        int n3 = Integer.MIN_VALUE;
        block8: do {
            switch (n3 == Integer.MIN_VALUE ? n : n3) {
                case 0: {
                    this.W();
                    return;
                }
                case 1: {
                    a.cE.gI().b((byte)1);
                    a.cT.a(a.df.aG);
                    return;
                }
                case 2: {
                    a.cT.c(a.df.bD, new iCommand(Player.c.a, 3, this));
                    return;
                }
                case 3: {
                    a.cE.gI().b((byte)0);
                    n3 = 5;
                    continue block8;
                }
                case 4: {
                    a.cE.gI().a(4, null, "", (short)0, 0, (byte)0);
                    return;
                }
                case 5: {
                    a.cT.j();
                    return;
                }
            }
            return;
        } while (true);
    }

    public final void a(byte by2, boolean bl2) {
        this.ek = (byte)4;
        this.C = bl2;
    }

    public final void a(bx bx2) {
        AUTO.Graphics(bx2);
        this.c(bx2, 100);
        this.j(bx2);
        if (this.em != null && !this.em.d.equals("")) {
            this.em.a(bx2);
        }
    }

    public final void b(bx bx2, int n, int n2) {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a() {
        try {
            block124: {
                block139: {
                    int n;
                    Exception exception;
                    block133: {
                        block135: {
                            Exception exception2;
                            block136: {
                                int n2;
                                block137: {
                                    block134: {
                                        block132: {
                                            block127: {
                                                block130: {
                                                    block131: {
                                                        block128: {
                                                            block129: {
                                                                block125: {
                                                                    block126: {
                                                                        ((qA)((Object)exception4)).J();
                                                                        if (((Player)((Object)exception4)).M != null) break block125;
                                                                        exception = exception4;
                                                                        if (o == 1 || a.cR.h != null && (a.cR.h.cx == 2 || a.cR.h.x())) break block125;
                                                                        if (a.cR.h != null) {
                                                                            if (a.cR.h.cF == 4 && a.cR.h.cu != 0 || qA.c(a.cR.h.x, a.cR.h.y, ((qA)((Object)exception)).x, ((qA)((Object)exception)).y) > ((qA)((Object)exception)).bh + 20 || a.cR.h.dj && a.cR.h.cu == 1) {
                                                                                if (!a.cf.i()) {
                                                                                    a.cR.h = null;
                                                                                    a.cf.K = false;
                                                                                }
                                                                            } else if (!(a.cT.A || a.cR.h.cu != 2 && (a.cR.h.cu != 0 || ((Player)((Object)exception)).b(a.cR.h) || ((cg)((Object)a.cR.b())).aa == a.cR.b().s || ((qA)((Object)exception)).cv != -1 && ((qA)((Object)exception)).cv != 10 && !LoadMap.a()))) {
                                                                                ((cg)((Object)a.cR.b())).aa = a.cR.b().s;
                                                                            }
                                                                        }
                                                                        if (a.cR.h != null) break block125;
                                                                        if (((cg)((Object)a.cR.b())).aa != null) {
                                                                            ((cg)((Object)a.cR.b())).aa = null;
                                                                        }
                                                                        if (((Player)((Object)exception)).ev > (n = a.cR.i.c()) - 1) {
                                                                            ((Player)((Object)exception)).ev = n - 1;
                                                                        }
                                                                        int n3 = 1000;
                                                                        int n4 = -1;
                                                                        qA qA2 = null;
                                                                        int n5 = 0;
                                                                        while (n5 < n) {
                                                                            int n6 = 0;
                                                                            qA qA3 = (qA)a.cR.i.a((n5 + ((Player)((Object)exception)).ev) % n);
                                                                            if (qA3 != null) {
                                                                                n6 = qA.c(qA3.x, qA3.y, ((qA)((Object)exception)).x, ((qA)((Object)exception)).y);
                                                                            }
                                                                            if (n6 <= ((qA)((Object)exception)).bh) {
                                                                                int n7 = qA3.cu;
                                                                                int n8 = -1;
                                                                                switch (n7) {
                                                                                    case 0: 
                                                                                    case 2: {
                                                                                        n8 = 0;
                                                                                        break;
                                                                                    }
                                                                                    case 1: {
                                                                                        n8 = 1;
                                                                                        break;
                                                                                    }
                                                                                    case 3: 
                                                                                    case 4: 
                                                                                    case 5: 
                                                                                    case 7: {
                                                                                        n8 = 2;
                                                                                        break;
                                                                                    }
                                                                                }
                                                                                n7 = n8;
                                                                                if (!(qA3.ct == a.cR.f.ct || qA3.cF == 4 && qA3.cu != 0 || qA3.cK || n7 < n4 || qA3.dj && qA3.cu == 1 || qA3.cu == 9 || qA3.x() || qA3.bI || n6 >= ((qA)((Object)exception)).bh && (qA2 == null || qA2.cu != 0 && qA2.cu != 2 || qA3.cu != 3 && qA3.cu != 1 && qA3.cu != 4 && qA3.cu != 5 && qA3.cu != 7) || n6 >= n3 && n7 <= n4 || (qA3.cu == 0 || qA3.cu == 2) && eu < 20 && et != 0 && et != 2)) {
                                                                                    qA2 = qA3;
                                                                                    n3 = n6;
                                                                                    ((Player)((Object)exception)).ev = n5;
                                                                                    n4 = n7;
                                                                                }
                                                                            }
                                                                            ++n5;
                                                                        }
                                                                        if (qA2 == null) break block126;
                                                                        if (qA2.b()) {
                                                                            a.cR.h = qA2;
                                                                            if (!a.cT.A) {
                                                                                if (a.cR.h != null && a.cR.h.cu == 2 || a.cR.h.cu == 0 && !((Player)((Object)exception)).b(a.cR.h) && (((qA)((Object)exception)).cv == -1 || ((qA)((Object)exception)).cv == 10 || LoadMap.a())) {
                                                                                    ((cg)((Object)a.cR.b())).aa = a.cR.b().s;
                                                                                } else if (((cg)((Object)a.cR.b())).aa == a.cR.b().s) {
                                                                                    ((cg)((Object)a.cR.b())).aa = null;
                                                                                }
                                                                                ((cg)((Object)a.cR.b())).Z = a;
                                                                            }
                                                                        }
                                                                        break block125;
                                                                    }
                                                                    if (((cg)((Object)a.cR.b())).Z == a) {
                                                                        ((cg)((Object)a.cR.b())).Z = null;
                                                                    }
                                                                }
                                                                ((qA)((Object)exception4)).a(true);
                                                                exception = exception4;
                                                                if (l && ((qA)((Object)exception)).cF != 4 && a.cT.ai % 5 == 0) {
                                                                    Item item;
                                                                    ao ao2;
                                                                    if (((qA)((Object)exception)).hp * 100 / ((qA)((Object)exception)).maxHp < a.ah.e[0]) {
                                                                        Item item2;
                                                                        ao ao3 = w[d][4];
                                                                        if (ao3.b == a.ao.f && ao3.c == 0 && (item2 = Item.a(4, ao3.a)) != null && item2.L < 2 && Player.timeDelayPotion[item2.L].value <= 0) {
                                                                            a.cE.gI().e((short)item2.O);
                                                                            Player.timeDelayPotion[item2.L].value = 2000;
                                                                            Player.timeDelayPotion[item2.L].limit = 2000;
                                                                            Player.timeDelayPotion[item2.L].timebegin = a.dw.a();
                                                                        }
                                                                    }
                                                                    if (((qA)((Object)exception)).mp * 100 / ((qA)((Object)exception)).maxMp < a.ah.e[1] && (ao2 = w[d][3]) != null && ao2.b == a.ao.f && ao2.c == 1 && (item = Item.a(4, ao2.a)) != null && Player.timeDelayPotion[item.L].value <= 0) {
                                                                        a.cE.gI().e((short)item.O);
                                                                        Player.timeDelayPotion[item.L].value = 2000;
                                                                        Player.timeDelayPotion[item.L].limit = 2000;
                                                                        Player.timeDelayPotion[item.L].timebegin = a.dw.a();
                                                                    }
                                                                }
                                                                if (((qA)((Object)exception)).cz != -1) {
                                                                    if (a.ak.e(((qA)((Object)exception)).x - ((qA)((Object)exception)).bl) <= 4 && a.ak.e(((qA)((Object)exception)).y - ((qA)((Object)exception)).bm) <= 4) {
                                                                        ++((qA)((Object)exception)).bE;
                                                                        ((qA)((Object)exception)).cN = null;
                                                                        ((qA)((Object)exception)).dh.a((qA)((Object)exception), ((qA)((Object)exception)).cR, ((qA)((Object)exception)).cz, (byte)-1);
                                                                        if (((qA)((Object)exception)).bE > 5) {
                                                                            ((qA)((Object)exception)).dh.b();
                                                                            ((qA)((Object)exception)).bE = 0;
                                                                            ((qA)((Object)exception)).cz = -1;
                                                                        }
                                                                    }
                                                                    if (((qA)((Object)exception)).cN == null && (a.ak.e(((qA)((Object)exception)).x - ((qA)((Object)exception)).bl) > 4 || a.ak.e(((qA)((Object)exception)).y - ((qA)((Object)exception)).bm) > 4)) {
                                                                        ((qA)((Object)exception)).L();
                                                                    }
                                                                } else {
                                                                    ((qA)((Object)exception)).bE = 0;
                                                                }
                                                                if (((qA)((Object)exception)).hp <= 0 && ((qA)((Object)exception)).cF != 4) {
                                                                    ((qA)((Object)exception)).N();
                                                                    ((qA)((Object)exception)).cF = 4;
                                                                    if (LoadMap.w == 1) {
                                                                        ((cg)((Object)a.cR.b())).aa = c;
                                                                        c.a(a.cT.Y, a.cT.X - iCommand.k / 2 - 2, null, Player.c.a);
                                                                    } else if (LoadMap.w == 2) {
                                                                        ((cg)((Object)a.cR.b())).aa = b;
                                                                        b.a(a.cT.Y, a.cT.X - iCommand.k / 2 - 2, null, Player.b.a);
                                                                    } else if (!a.cf.i()) {
                                                                        ((cg)((Object)a.cR.b())).Y = b;
                                                                        ((cg)((Object)a.cR.b())).Z = c;
                                                                        b.a(iCommand.j / 2, a.cT.X - iCommand.k / 2 - 2, null, Player.b.a);
                                                                        c.a(a.cT.W - iCommand.j / 2, a.cT.X - iCommand.k / 2 - 2, null, Player.c.a);
                                                                    }
                                                                    a.cR.a((int)11, (int)((qA)((Object)exception)).x, (int)((qA)((Object)exception)).y);
                                                                }
                                                                if (((Player)((Object)exception)).M != null) break block127;
                                                                if (((qA)((Object)exception)).cF != 4 || a.cf.i()) break block128;
                                                                if (LoadMap.w != 1) break block129;
                                                                if (((cg)((Object)a.cR.b())).aa != c) {
                                                                    ((cg)((Object)a.cR.b())).aa = c;
                                                                    c.a(a.cT.Y, a.cT.X - iCommand.k / 2 - 2, null, Player.c.a);
                                                                }
                                                                break block127;
                                                            }
                                                            if (LoadMap.w == 2) {
                                                                if (((cg)((Object)a.cR.b())).aa != b) {
                                                                    ((cg)((Object)a.cR.b())).aa = b;
                                                                    b.a(a.cT.Y, a.cT.X - iCommand.k / 2 - 2, null, Player.b.a);
                                                                }
                                                                break block127;
                                                            } else {
                                                                if (((cg)((Object)a.cR.b())).Y != b) {
                                                                    ((cg)((Object)a.cR.b())).Y = b;
                                                                    b.a(iCommand.j / 2, a.cT.X - iCommand.k / 2 - 2, null, Player.b.a);
                                                                }
                                                                if (((cg)((Object)a.cR.b())).Z != c) {
                                                                    ((cg)((Object)a.cR.b())).Z = c;
                                                                    c.a(a.cT.W - iCommand.j / 2, a.cT.X - iCommand.k / 2 - 2, null, Player.c.a);
                                                                }
                                                            }
                                                            break block127;
                                                        }
                                                        if (!a.cT.A) break block130;
                                                        if (LoadMap.w != 1) break block131;
                                                        if (((cg)((Object)a.cR.b())).aa == c) {
                                                            ((cg)((Object)a.cR.b())).aa = null;
                                                        }
                                                        break block127;
                                                    }
                                                    if (LoadMap.w == 2) {
                                                        if (((cg)((Object)a.cR.b())).aa == b) {
                                                            ((cg)((Object)a.cR.b())).aa = null;
                                                        }
                                                        break block127;
                                                    } else {
                                                        if (((cg)((Object)a.cR.b())).Y == b) {
                                                            ((cg)((Object)a.cR.b())).Y = null;
                                                        }
                                                        if (((cg)((Object)a.cR.b())).Z == c) {
                                                            ((cg)((Object)a.cR.b())).Z = null;
                                                        }
                                                    }
                                                    break block127;
                                                }
                                                if (((cg)((Object)exception)).aa == b) {
                                                    ((cg)((Object)exception)).aa = null;
                                                }
                                                if (((cg)((Object)a.cR.b())).Z == null || ((cg)((Object)a.cR.b())).Z != a) {
                                                    ((cg)((Object)a.cR.b())).Z = a;
                                                }
                                                if (((cg)((Object)a.cR.b())).Y != a.cR.b().r) {
                                                    ((cg)((Object)a.cR.b())).Y = a.cR.b().r;
                                                }
                                            }
                                            if (((qA)((Object)exception)).cN == null) break block132;
                                            if (((qA)((Object)exception)).bH) break block133;
                                            if (a.ak.e(((qA)((Object)exception)).x - ((qA)((Object)exception)).bf) <= 6 && a.ak.e(((qA)((Object)exception)).y - ((qA)((Object)exception)).bg) <= 6) {
                                                if (((qA)((Object)exception)).cI > ((qA)((Object)exception)).cN.length - 1) {
                                                    ((qA)((Object)exception)).cI = 0;
                                                    ((qA)((Object)exception)).cN = null;
                                                    er = 0;
                                                    ((qA)((Object)exception)).cl = 0;
                                                    ((qA)((Object)exception)).cm = 0;
                                                } else {
                                                    if (((qA)((Object)exception)).cI == ((qA)((Object)exception)).cN.length - 1 && ((qA)((Object)exception)).cl > 0 && ((qA)((Object)exception)).cm > 0) {
                                                        ((qA)((Object)exception)).bf = ((qA)((Object)exception)).cl;
                                                        ((qA)((Object)exception)).bg = ((qA)((Object)exception)).cm;
                                                    } else {
                                                        n = (byte)(((qA)((Object)exception)).cN[((qA)((Object)exception)).cI] >> 8);
                                                        byte by2 = (byte)((qA)((Object)exception)).cN[((qA)((Object)exception)).cI];
                                                        ((qA)((Object)exception)).bf = n * LoadMap.l + LoadMap.l / 2;
                                                        ((qA)((Object)exception)).bg = by2 * LoadMap.l + LoadMap.l / 2;
                                                    }
                                                    ++((qA)((Object)exception)).cI;
                                                }
                                            }
                                            ((Player)((Object)exception)).h();
                                            break block134;
                                        }
                                        if (!Player.n) {
                                            Player.n = true;
                                            ((qA)((Object)exception)).cj = ((qA)((Object)exception)).x;
                                            ((qA)((Object)exception)).ck = ((qA)((Object)exception)).y;
                                        }
                                        if (m && !a.cR.p.d(0, -4) && !a.cR.p.d(0, -2)) {
                                            m = false;
                                        }
                                    }
                                    n = qA.c(((qA)((Object)exception)).cj, ((qA)((Object)exception)).ck, ((qA)((Object)exception)).x, ((qA)((Object)exception)).y);
                                    boolean bl2 = false;
                                    if (a.dw.a() - ((Player)((Object)exception)).el > 250L && er <= 0) {
                                        bl2 = true;
                                    }
                                    if (((qA)((Object)exception)).cN != null && a.dw.a() - ((Player)((Object)exception)).el > 250L) {
                                        bl2 = true;
                                    }
                                    if (bl2 || er > 20 && n >= 5 && ((qA)((Object)exception)).cN == null) {
                                        if (Player.n && !((qA)((Object)exception)).dZ) {
                                            a.cE.gI().a((short)((qA)((Object)exception)).x, (short)((qA)((Object)exception)).y);
                                            ((Player)((Object)exception)).el = a.dw.a();
                                        }
                                        ((qA)((Object)exception)).cj = ((qA)((Object)exception)).x;
                                        ((qA)((Object)exception)).ck = ((qA)((Object)exception)).y;
                                    }
                                    if (q == null || a.cT.ai % 5 != 0) break block135;
                                    exception2 = exception;
                                    if (a.cT.ai % 200 != 0) break block136;
                                    n2 = Item.V.c();
                                    if (!ej) break block137;
                                    if (n2 < xXX) {
                                        ej = false;
                                        break block136;
                                    } else {
                                        a.cT.c(a.df.dF);
                                        if (a.cR.h != null && (a.cR.h.cu == 4 || a.cR.h.cu == 3 || a.cR.h.cu == 5 || a.cR.h.cu == 7 || a.cR.h.cu == 3)) {
                                            super.W();
                                        }
                                    }
                                    break block136;
                                }
                                if (n2 >= xXX) {
                                    ej = true;
                                }
                            }
                            int n9 = 0;
                            while (n9 < a.cR.i.c()) {
                                block138: {
                                    boolean bl3;
                                    qA qA4;
                                    block122: {
                                        qA4 = (qA)a.cR.i.a(n9);
                                        if (qA4 == null || qA4.dy || qA4.cu != 4 && qA4.cu != 3 && qA4.cu != 5 && qA4.cu != 7) break block138;
                                        qA qA5 = qA4;
                                        switch (qA5.cu) {
                                            case 3: {
                                                if (ej || Player.q.a == -1 || qA5.cs < Player.q.a) break;
                                                bl3 = true;
                                                break block122;
                                            }
                                            case 4: {
                                                if (qA5.cs == 0) {
                                                    if (Player.q.c != a.be.e && Player.q.c != 0) break;
                                                    bl3 = true;
                                                    break block122;
                                                } else if (qA5.cs == 1) {
                                                    if (Player.q.c != a.be.f && Player.q.c != 0) break;
                                                    bl3 = true;
                                                    break block122;
                                                } else {
                                                    bl3 = qA5.cs == 2 ? true : (qA5.cs == 6 ? true : true);
                                                }
                                                break block122;
                                            }
                                            case 5: 
                                            case 7: {
                                                bl3 = true;
                                                break block122;
                                            }
                                        }
                                        bl3 = false;
                                    }
                                    if (bl3 && qA.c(((qA)((Object)exception2)).x, ((qA)((Object)exception2)).y, qA4.x, qA4.y) < ((qA)((Object)exception2)).bh) {
                                        a.cE.gI().a((short)qA4.ct, qA4.cu);
                                    }
                                    qA4.dy = true;
                                }
                                ++n9;
                            }
                        }
                        if (o == 1 && ((qA)((Object)exception)).cN == null) {
                            block123: {
                                if (e <= 0) {
                                    o = 0;
                                }
                                if (o == 1) {
                                    ((Player)((Object)exception)).en = ((qA)((Object)exception)).cF == 0 ? ++((Player)((Object)exception)).en : 0;
                                    if (((Player)((Object)exception)).en > 500) {
                                        a.cT.c(a.df.aR);
                                        ((qA)((Object)exception)).cz = -1;
                                        ((qA)((Object)exception)).cQ = -1;
                                        ((qA)((Object)exception)).cR = null;
                                        ((Player)((Object)exception)).en = 0;
                                        super.X();
                                    }
                                }
                                if (((qA)((Object)exception)).cF != 2 && ((qA)((Object)exception)).cF != 4 && (qA.c(((qA)((Object)exception)).x, ((qA)((Object)exception)).y, R, S) > ((qA)((Object)exception)).bh * 3 / 2 || eq > 100)) {
                                    ((qA)((Object)exception)).bf = ((qA)((Object)exception)).x;
                                    ((qA)((Object)exception)).bg = ((qA)((Object)exception)).y;
                                    ((qA)((Object)exception)).cl = R;
                                    ((qA)((Object)exception)).cm = S;
                                    ((qA)((Object)exception)).cN = a.cT.c.a(((qA)((Object)exception)).cl / LoadMap.l, ((qA)((Object)exception)).cm / LoadMap.l, ((qA)((Object)exception)).x / LoadMap.l, ((qA)((Object)exception)).y / LoadMap.l, 20);
                                    O = -1;
                                    P = -1;
                                    if (((qA)((Object)exception)).cN != null && ((qA)((Object)exception)).cN.length > 20) {
                                        ((qA)((Object)exception)).cN = null;
                                    }
                                }
                                if (((qA)((Object)exception)).cN == null && ((qA)((Object)exception)).cF != 2 && ((qA)((Object)exception)).cF != 4) {
                                    Exception exception3 = exception;
                                    if (a.dh.e()) {
                                        long l = System.currentTimeMillis();
                                        qA qA6 = a.cR.h;
                                        if (qA6 == null || qA6.cF == 4 || qA6.cu != 1 || qA6.dy || qA6.dj) {
                                            if (qA6 != null && qA6.dj) {
                                                a.cR.h = null;
                                            }
                                            ((Player)((Object)exception3)).q();
                                        }
                                        if (a.cR.h != null && a.cR.h.cu == 1 && a.cR.h.cx != 2) {
                                            if (p == 1 && (l - ((Player)((Object)exception3)).ep) / (long)a.dh.h > 2L) {
                                                ((Player)((Object)exception3)).ep = l;
                                                int n10 = 0;
                                                while (n10 < a.ah.b) {
                                                    if (a.ah.f[n10][1] != 0 && super.j(a.ah.f[n10][0], -1)) {
                                                        Skill skill = MainListSkill.getSkillFormId(a.ah.f[n10][0]);
                                                        if (skill.e == 1) {
                                                            super.a((int)skill.g, a.ah.f[n10][0], a.cR.h);
                                                        }
                                                    }
                                                    ++n10;
                                                }
                                            }
                                            if (eo < w[0].length - 1) {
                                                int n11 = eo + 1;
                                                while (n11 < w[0].length) {
                                                    ao ao4 = w[d][n11];
                                                    if (ao4.b == 0 && super.j(ao4.a, -1)) {
                                                        ((Player)((Object)exception3)).m(n11, false);
                                                        eo = (byte)n11;
                                                        break block123;
                                                    }
                                                    ++n11;
                                                }
                                            }
                                            if (eo > 0) {
                                                int n12 = 0;
                                                while (n12 <= eo) {
                                                    ao ao5 = w[d][n12];
                                                    if (ao5.b == 0 && super.j(ao5.a, -1)) {
                                                        ((Player)((Object)exception3)).m(n12, false);
                                                        eo = (byte)n12;
                                                        break block123;
                                                    }
                                                    ++n12;
                                                }
                                            }
                                            if (super.j(0, -1)) {
                                                ((Player)((Object)exception3)).m(-1, false);
                                            }
                                        }
                                    }
                                }
                            }
                            if (((qA)((Object)exception)).cF == 4) {
                                Player.o_();
                            }
                        }
                        if (a.cR.h != null) {
                            et = a.cR.h.cu;
                            eu = 0;
                        } else if (eu < 20) {
                            eu = (byte)(eu + 1);
                        }
                        if ((((qA)((Object)exception)).bb != 0 || ((qA)((Object)exception)).bc != 0) && W < 5) {
                            W = 10;
                        }
                        if (!V && W > 5 && ++W > 60) {
                            V = true;
                            W = 0;
                        }
                        if (o == 1 && a.cR.h != null && qA.c(R, S, a.cR.h.x, a.cR.h.y) > 240) {
                            ((Player)((Object)exception)).q();
                        }
                    }
                    ((qA)((Object)exception4)).K();
                    if (N != null) {
                        exception = N;
                        n = 0;
                        while (n < ((w)((Object)exception)).b.c()) {
                            ((w)((Object)exception)).b.a(n);
                            ++n;
                        }
                    }
                    int n13 = 0;
                    while (n13 < timeDelaySkill.length) {
                        if (timeDelaySkill[n13] != null && Player.timeDelaySkill[n13].value > -150) {
                            Player.timeDelaySkill[n13].value -= (int)(a.dw.a() - Player.timeDelaySkill[n13].timebegin);
                            Player.timeDelaySkill[n13].timebegin = a.dw.a();
                        }
                        ++n13;
                    }
                    n13 = 0;
                    while (n13 < timeDelayPotion.length) {
                        if (Player.timeDelayPotion[n13].value > -150) {
                            Player.timeDelayPotion[n13].value -= (int)(a.dw.a() - Player.timeDelayPotion[n13].timebegin);
                            Player.timeDelayPotion[n13].timebegin = a.dw.a();
                        }
                        ++n13;
                    }
                    ((qA)((Object)exception4)).I();
                    if (h > 0) {
                        --h;
                    }
                    if (((qA)((Object)exception4)).bb == 0 && ((qA)((Object)exception4)).bc == 0 || ((qA)((Object)exception4)).bF || a.cT.ai % 3 != 0) break block124;
                    if (((qA)((Object)exception4)).cV || ((qA)((Object)exception4)).bK) break block139;
                    if (((qA)((Object)exception4)).cG == 2) {
                        a.cR.b((int)(((qA)((Object)exception4)).x + a.ak.b(0, 3)), (int)(((qA)((Object)exception4)).y + a.ak.b(0, 3)), (int)0, (int)((qA)((Object)exception4)).cG);
                        break block124;
                    } else if (((qA)((Object)exception4)).cG == 3) {
                        a.cR.b((int)(((qA)((Object)exception4)).x + a.ak.b(0, 3)), (int)(((qA)((Object)exception4)).y + a.ak.b(0, 3)), (int)0, (int)((qA)((Object)exception4)).cG);
                        break block124;
                    } else {
                        a.cR.b((int)(((qA)((Object)exception4)).x + a.ak.b(0, 3)), (int)(((qA)((Object)exception4)).y + a.ak.b(0, 3)), (int)0, (int)((qA)((Object)exception4)).cG);
                    }
                    break block124;
                }
                a.cR.b((int)((qA)((Object)exception4)).x, (int)((qA)((Object)exception4)).y, (int)1, (int)((qA)((Object)exception4)).cG);
            }
            ((qA)((Object)exception4)).R();
            ((qA)((Object)exception4)).S();
            if (((Player)((Object)exception4)).em != null) {
                ((Player)((Object)exception4)).em.d(((qA)((Object)exception4)).x, ((qA)((Object)exception4)).y - ((qA)((Object)exception4)).be - 30);
            }
            super.a();
            if (((Player)((Object)exception4)).ek > 0) {
                ((Player)((Object)exception4)).B = true;
                ((Player)((Object)exception4)).ek = (byte)(((Player)((Object)exception4)).ek - 1);
                return;
            }
            ((Player)((Object)exception4)).B = false;
            return;
        }
        catch (Exception exception) {
            Exception exception4 = exception;
            exception.printStackTrace();
            return;
        }
    }

    public final void q() {
        if (!X) {
            o = (byte)-1;
            return;
        }
        int n = this.bh * 3 / 2;
        qA qA2 = null;
        int n2 = 0;
        while (n2 < a.cR.i.c()) {
            int n3;
            qA qA3 = (qA)a.cR.i.a(n2);
            if (!(qA3 == null || qA3.cF == 4 || qA3.dy || qA3.cu != 1 || qA3.x() || (n3 = qA.c(this.x, this.y, qA3.x, qA3.y)) >= n && qA3.cx != 2)) {
                n = n3;
                qA2 = qA3;
                if (qA3.cx == 2) break;
            }
            ++n2;
        }
        if (qA2 != null) {
            a.cf.K = true;
            a.cR.h = qA2;
            eq = 0;
            return;
        }
        a.cf.K = false;
        eq = (short)(eq + 1);
    }

    public final void r() {
        if (!this.H()) {
            return;
        }
        if (LoadMap.i == LoadMap.j) {
            return;
        }
        if (m) {
            return;
        }
        if (this.M != null) {
            if (!a.cT.o.a) {
                if (++es > 100) {
                    this.M = null;
                    ((cg)((Object)a.cR.b())).aa = null;
                    a.cT.m();
                    a.cT.S = false;
                }
            } else {
                es = 0;
            }
        } else {
            if (this.cF != 4 && !this.bF) {
                if (!(this.bH || this.dK || this.dJ || this.dZ || this.bI || this.cF == 2 || this.cF == 3)) {
                    this.bb = 0;
                    this.bc = 0;
                    if (a.cT.e(2)) {
                        if (!this.e_()) {
                            this.cF = 1;
                            this.cG = 2;
                            this.bb = -(this.bi + this.Q());
                            this.bc = 0;
                            this.u();
                            Player.a(0);
                        } else {
                            mVector mVector2 = new mVector();
                            mVector2.add(new iCommand(a.df.ga, 4, this));
                            mVector2.add(new iCommand(a.df.as, 5, this));
                            a.cT.a(a.df.v, mVector2);
                        }
                    } else if (a.cT.e(3)) {
                        if (!this.e_()) {
                            this.cF = 1;
                            this.cG = 3;
                            this.bb = this.bi + this.Q();
                            this.bc = 0;
                            this.u();
                            Player.a(0);
                        } else {
                            mVector mVector3 = new mVector();
                            mVector3.add(new iCommand(a.df.ga, 4, this));
                            mVector3.add(new iCommand(a.df.as, 5, this));
                            a.cT.a(a.df.v, mVector3);
                        }
                    } else if (a.cT.e(1)) {
                        if (!this.e_()) {
                            this.cF = 1;
                            this.cG = 1;
                            this.bc = -(this.bi + this.Q());
                            this.bb = 0;
                            this.u();
                            Player.a(0);
                        } else {
                            mVector mVector4 = new mVector();
                            mVector4.add(new iCommand(a.df.ga, 4, this));
                            mVector4.add(new iCommand(a.df.as, 5, this));
                            a.cT.a(a.df.v, mVector4);
                        }
                    } else if (a.cT.e(0)) {
                        if (!this.e_()) {
                            this.cF = 1;
                            this.cG = 0;
                            this.bc = this.bi + this.Q();
                            this.bb = 0;
                            this.u();
                            Player.a(0);
                        } else {
                            mVector mVector5 = new mVector();
                            mVector5.add(new iCommand(a.df.ga, 4, this));
                            mVector5.add(new iCommand(a.df.as, 5, this));
                            a.cT.a(a.df.v, mVector5);
                        }
                    }
                    er = this.bb == 0 && this.bc == 0 ? ++er : 0;
                }
                if (a.cT.al[10] && !a.cT.A) {
                    a.cT.d(10);
                    boolean bl2 = a.d.b = !a.d.b;
                }
                if (a.cT.al[11] && !a.cT.A) {
                    a.cT.d(11);
                    a.cT.h.g();
                    a.cT.h.a(a.cT.a);
                }
            }
            if (a.cT.ak[21]) {
                this.m(0, true);
            } else if (a.cT.ak[23]) {
                this.m(1, true);
            } else if (a.cT.al[5] || a.cT.ak[25]) {
                this.m(2, true);
            } else if (a.cT.ak[27]) {
                this.m(3, true);
            } else if (a.cT.ak[29]) {
                this.m(4, true);
            } else if (a.cT.ak[30]) {
                this.m(5, true);
            } else if (a.cT.ak[31]) {
                this.m(6, true);
            } else if (a.cT.ak[32]) {
                this.m(7, true);
            } else if (a.cT.ak[33]) {
                this.m(8, true);
            } else if (a.cT.ak[34]) {
                this.m(9, true);
            }
        }
        if (a.cT.al[20]) {
            if ((a.cR.h == null || a.cR.h.cx != 2) && a.cf.C == 0) {
                a.cf.C = 1;
            }
            a.cT.d(20);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void W() {
        if (a.cR.h != null && a.cR.h.cx == 2) {
            return;
        }
        Player.a(0);
        var1_1 = null;
        var2_2 = 0;
        var3_3 = 0;
        if (Player.V) {
            var4_4 = 0;
            while (var4_4 < a.cR.i.c()) {
                var5_5 = (qA)a.cR.i.a(var4_4);
                if (!(a.cR.q.c(a.cT.p.d) && var5_5.cv == this.cv && var5_5.cu == 0 || !var5_5.i_() || a.cR.h != null && var5_5 == a.cR.h || qA.c(var5_5.x, var5_5.y, this.x, this.y) >= this.bh)) {
                    var1_1 = var5_5;
                    this.ev = var4_4;
                    a.cR.h = var1_1;
                    if (!a.cT.A) {
                        if (var1_1.cu == 2 || a.cR.h != null && a.cR.h.cu == 0 && !this.b(a.cR.h) && (this.cv == -1 || this.cv == 10 || LoadMap.a())) {
                            a.cR.b().aa = a.cR.b().s;
                        } else if (a.cR.b().aa == a.cR.b().s) {
                            a.cR.b().aa = null;
                        }
                    }
                    Player.V = false;
                    return;
                }
                ++var4_4;
            }
        }
        var1_1 = null;
        var2_2 = -1;
        var3_3 = -1;
        var4_4 = 0;
        while (var4_4 < a.cR.i.c()) {
            block28: {
                block30: {
                    block34: {
                        block33: {
                            block32: {
                                block31: {
                                    block29: {
                                        var5_5 = (qA)a.cR.i.a(var4_4);
                                        if (var5_5 == a.cR.f || var5_5.cF == 4 && var5_5.cu != 0) break block28;
                                        var7_7 = var5_5;
                                        var6_6 /* !! */  = this;
                                        if (!LoadMap.a()) break block29;
                                        v0 = true;
                                        break block30;
                                    }
                                    if (var7_7.cu != 2) break block31;
                                    v0 = true;
                                    break block30;
                                }
                                if (var6_6 /* !! */ .cv != -1 && var6_6 /* !! */ .cv != 10) break block32;
                                v0 = true;
                                break block30;
                            }
                            if (var7_7.cu != 1 || var7_7.di != 7) break block33;
                            v0 = true;
                            break block30;
                        }
                        if (!var7_7.D()) break block34;
                        v0 = true;
                        break block30;
                    }
                    if (var7_7.cu != 0) ** GOTO lbl-1000
                    if (var7_7.cv == 0 || var7_7.cv == 10) {
                        v0 = true;
                    } else if (var7_7.cv != var6_6 /* !! */ .cv && var7_7.cv != -1) {
                        v0 = true;
                    } else if (var6_6 /* !! */ .cv == 0) {
                        v0 = true;
                    } else lbl-1000:
                    // 2 sources

                    {
                        v0 = false;
                    }
                }
                if (v0 && var5_5.cu != 9 && var5_5.cu != 10 && !var5_5.x() && !var5_5.bI && var5_5.b() && (!a.cf.e(a.cT.p.d) || var5_5.cu != 0 || var5_5.e_())) {
                    var6_6 /* !! */  = var5_5;
                    if (!(var6_6 /* !! */ .cu == 4 || var6_6 /* !! */ .cu == 3 || var6_6 /* !! */ .cu == 5 || var6_6 /* !! */ .cu == 7) || Player.q == null) {
                        if (a.cR.h != null && var5_5 == a.cR.h) {
                            var3_3 = var4_4;
                        } else if ((var1_1 == null || var3_3 >= 0) && qA.c(var5_5.x, var5_5.y, this.x, this.y) < this.bh) {
                            var1_1 = var5_5;
                            var2_2 = var4_4;
                        }
                        if (var3_3 >= 0 && var2_2 > var3_3) {
                            this.ev = var4_4;
                            a.cR.h = var1_1;
                            if (!a.cT.A) {
                                if (var1_1.cu == 2 || a.cR.h.cu == 0 && !this.b(a.cR.h) && (this.cv == -1 || this.cv == 10 || LoadMap.a())) {
                                    a.cR.b().aa = a.cR.b().s;
                                    return;
                                }
                                if (a.cR.b().aa == a.cR.b().s) {
                                    a.cR.b().aa = null;
                                }
                            }
                            return;
                        }
                    }
                }
            }
            ++var4_4;
        }
        if (var1_1 != null) {
            a.cR.h = var1_1;
            if (!a.cT.A) {
                if (var1_1.cu == 2 || a.cR.h.cu == 0 && !this.b(a.cR.h) && (this.cv == -1 || this.cv == 10 || LoadMap.a())) {
                    a.cR.b().aa = a.cR.b().s;
                    return;
                }
                if (a.cR.b().aa == a.cR.b().s) {
                    a.cR.b().aa = null;
                }
            }
        }
    }

    public final void m(int n, boolean bl2) {
        Object object;
        a.cT.n();
        if (this.cF != 4 && a.cR.h != null && a.cR.h.cu == 1 && a.cR.h.cx == 2) {
            if (n >= 0 && n <= 5) {
                a.cE.gI().f((byte)n);
            }
            return;
        }
        if (a.cR.h != null && a.cR.h.cu == 1) {
            if (a.cR.h.D()) {
                if (a.cR.h.f().equals(this.cB)) {
                    a.cR.b().H.a();
                    return;
                }
                if (!a.cR.h.f().equals(this.cB)) {
                    if (this.cv != 0 && !this.E()) {
                        return;
                    }
                    if (this.cv == 11 ? !a.cR.h.C() : (this.cv == 12 ? !a.cR.h.B() : this.cv == 13 && !a.cR.h.C())) {
                        return;
                    }
                }
            }
            if (a.cR.h.l_()) {
                a.cR.b().J.a();
                return;
            }
        }
        if (n == -1) {
            object = new ao();
            ((ao)object).a(0, 0, (byte)0);
        } else {
            object = w[d][n];
        }
        if (((ao)object).b == a.ao.f) {
            Item item = Item.a(4, ((ao)object).a);
            if (item != null && item.L < 2) {
                if (!(Player.timeDelayPotion[item.L].value > 0 || item.L == 0 && this.hp == this.maxHp || item.L == 1 && this.mp == this.maxMp)) {
                    a.cE.gI().e((short)item.O);
                    Player.timeDelayPotion[item.L].value = 2000;
                    Player.timeDelayPotion[item.L].limit = 2000;
                    Player.timeDelayPotion[item.L].timebegin = a.dw.a();
                    return;
                }
            } else if (a.cR.h != null && a.cR.h.cu == 2 && n == 2) {
                a.cR.b().s.a();
                return;
            }
            return;
        }
        if (a.cR.h == null) {
            if (((ao)object).b == 0 && this.j(((ao)object).a, n)) {
                Object object2 = MainListSkill.getSkillFormId(((ao)object).a);
                if (((Skill)object2).e == 1 && (((Skill)object2).g == 1 || ((Skill)object2).g == 2)) {
                    this.cN = null;
                    this.cQ = this.ct;
                    mVector mVector2 = new mVector("Player vec");
                    object2 = new Object_Effect_Skill((short)this.ct, this.cu);
                    mVector2.add(object2);
                    this.dh.a(this, mVector2, ((ao)object).a, (byte)-1);
                    return;
                }
            }
        } else {
            if (a.cR.h.cu == 3 || a.cR.h.cu == 4 || a.cR.h.cu == 5 || a.cR.h.cu == 7) {
                if (!a.cR.h.dy) {
                    a.cE.gI().a((short)a.cR.h.ct, a.cR.h.cu);
                    a.cR.h.dy = true;
                }
                return;
            }
            if (a.cR.h.cu == 2 && n == 2) {
                a.cR.b().s.a();
                return;
            }
            if (this.cF == 2 || this.cF == 4 || this.M != null || this.bF) {
                if (this.cF == 4 && a.cR.h.cu == 0 && n == 2 && (this.cv == -1 || this.cv == 10 || LoadMap.a())) {
                    a.cR.b().s.a();
                }
                return;
            }
            if (((ao)object).b == 0 && this.j(((ao)object).a, n)) {
                Object object3 = MainListSkill.getSkillFormId(((ao)object).a);
                if (((Skill)object3).e == 1) {
                    if (this.a((int)((Skill)object3).g, (int)((ao)object).a, a.cR.h)) {
                        return;
                    }
                } else if (((Skill)object3).e == 0 && a.cR.h.cF != 4 && a.cR.h.cu != 2) {
                    if (this.b(a.cR.h)) {
                        n = ((ao)object).a;
                        v0.cN = null;
                        if (a.cR.h != null) {
                            this.cQ = a.cR.h.ct;
                            object = new mVector("Player vec8");
                            object3 = new Object_Effect_Skill((short)a.cR.h.ct, a.cR.h.cu);
                            ((mVector)object).add(object3);
                            this.dh.a(this, (mVector)object, n, (byte)-1);
                            System.currentTimeMillis();
                            if (a.cR.h.cu == 1 && o == 0) {
                                o = 1;
                                X = true;
                                R = this.x;
                                S = this.y;
                            }
                        }
                        return;
                    }
                    if (a.cR.h.cu == 1 && a.cR.h.di == 7 && this.cO != null && a.cR.h.cO != null && this.cO.b == a.cR.h.cO.b) {
                        mVector mVector3 = new mVector("Player vec2");
                        object3 = new Object_Effect_Skill((short)a.cR.h.ct, a.cR.h.cu);
                        mVector3.add(object3);
                        a.dw.a("Att 1");
                        a.cE.gI().fire_monster(mVector3, (byte)0);
                        if (o == 1) {
                            Player.o_();
                        }
                        return;
                    }
                }
            }
            if (a.cR.h != null && a.cR.h.cu == 0 && n == 2 && !this.b(a.cR.h)) {
                if (a.cR.h.e_()) {
                    a.cR.b().I.a();
                    return;
                }
                if (this.cv == -1 || this.cv == 10 || LoadMap.a()) {
                    a.cR.b().s.a();
                    return;
                }
            }
        }
    }

    private boolean j(int n, int n2) {
        if (mCurentLvSkill[n] - 1 < 0) {
            if (n2 >= 0) {
                if (n2 == 2) {
                    w[d][n2].a(0, 0, (byte)0);
                } else {
                    Player.w[Player.d][n2].b = a.ao.d;
                }
            }
            return false;
        }
        if (Player.timeDelaySkill[n].value > 0) {
            return false;
        }
        n2 = MainListSkill.getSkillFormId((int)n).mLvSkill[Player.mCurentLvSkill[n] + Player.mPlusLvSkill[n] - 1].mpLost;
        if (this.mp < n2) {
            return false;
        }
        if (this.ee == 0) {
            a.cT.c(a.df.T);
            return false;
        }
        return this.cz != n;
    }

    public final mVector a(int n, qA qA2) {
        mVector mVector2;
        block11: {
            Skill skill;
            byte by2;
            Object object;
            block10: {
                mVector2 = new mVector("Player vec7");
                object = new Object_Effect_Skill((short)qA2.ct, qA2.cu);
                mVector2.add(object);
                by2 = qA2.cu;
                skill = MainListSkill.getSkillFormId(n);
                if (mCurentLvSkill[skill.b] == 0) {
                    return mVector2;
                }
                if (skill.e != 1) break block10;
                this.dh.g = this.bx;
                if (skill.mLvSkill[Player.mCurentLvSkill[skill.b] + Player.mPlusLvSkill[skill.b] - 1].nTarget <= 0 || by2 != 0 && skill.g != 3) break block11;
                byte by3 = 1;
                int n2 = 0;
                while (n2 < a.cR.i.c()) {
                    object = (qA)a.cR.i.a(n2);
                    if (!(((qA)object).ct == qA2.ct || object == a.cR.f || by2 != ((qA)object).cu || ((qA)object).cF == 4 || by2 == 0 && (skill.g == 3 && !this.b((qA)object) || skill.g == 2 && this.b((qA)object)))) {
                        if (qA.c(qA2.x, qA2.y, ((qA)object).x, ((qA)object).y) <= skill.mLvSkill[Player.mCurentLvSkill[skill.b] + Player.mPlusLvSkill[skill.b] - 1].range_lan) {
                            object = new Object_Effect_Skill((short)((qA)object).ct, ((qA)object).cu);
                            mVector2.add(object);
                            ++by3;
                        }
                        if (by3 >= skill.mLvSkill[Player.mCurentLvSkill[skill.b] + Player.mPlusLvSkill[skill.b] - 1].nTarget) {
                            return mVector2;
                        }
                    }
                    ++n2;
                }
                break block11;
            }
            if (skill.mLvSkill[Player.mCurentLvSkill[skill.b] + Player.mPlusLvSkill[skill.b] - 1].nTarget > 1) {
                byte by4 = 1;
                int n3 = 0;
                while (n3 < a.cR.i.c()) {
                    object = (qA)a.cR.i.a(n3);
                    if (((qA)object).ct != qA2.ct && object != a.cR.f && by2 == ((qA)object).cu && ((qA)object).cF != 4 && (by2 != 0 || this.b((qA)object))) {
                        if (qA.c(qA2.x, qA2.y, ((qA)object).x, ((qA)object).y) <= skill.mLvSkill[Player.mCurentLvSkill[skill.b] + Player.mPlusLvSkill[skill.b] - 1].range_lan) {
                            object = new Object_Effect_Skill((short)((qA)object).ct, ((qA)object).cu);
                            mVector2.add(object);
                            ++by4;
                        }
                        if (by4 >= skill.mLvSkill[Player.mCurentLvSkill[skill.b] + Player.mPlusLvSkill[skill.b] - 1].nTarget) {
                            return mVector2;
                        }
                    }
                    ++n3;
                }
            }
        }
        return mVector2;
    }

    public final void d(int n, int n2) {
        if (n == 35) {
            n = 0;
            while (n < H.length) {
                Player.timeDelaySkill[n].value = 2000;
                Player.timeDelaySkill[n].limit = 2000;
                Player.timeDelaySkill[n].timebegin = a.dw.a();
                ++n;
            }
            return;
        }
        if (H[n2] == n) {
            LvSkill lvSkill = MainListSkill.getSkillFormId((int)n2).mLvSkill[mCurentLvSkill[n2] + mPlusLvSkill[n2] - 1];
            Player.timeDelaySkill[n2].value = lvSkill.getdelay();
            Player.timeDelaySkill[n2].limit = lvSkill.getdelay();
            Player.timeDelaySkill[n2].timebegin = a.dw.a();
            if (lvSkill.mpLost > 0) {
                ((qA)this).mp -= lvSkill.mpLost;
            }
            if ((this = MainListSkill.getSkillFormId(n2)) != null && ((Skill)this).e == 0) {
                Player.timeDelaySkill[n2].isSkillAttack = true;
            }
        }
    }

    public static void s() {
        int n = 0;
        while (n < timeDelaySkill.length) {
            if (Player.timeDelaySkill[n].isSkillAttack) {
                Player.timeDelaySkill[n].value = 0;
            }
            ++n;
        }
    }

    public final void u() {
        if (this.cz != -1) {
            this.cz = -1;
            this.cN = null;
            this.bf = this.x;
            this.bg = this.y;
            this.cl = 0;
            this.cm = 0;
        }
    }

    public final boolean b(qA qA2) {
        if (qA2.n()) {
            return true;
        }
        if (qA2.x()) {
            return false;
        }
        if (LoadMap.a()) {
            return false;
        }
        if (qA2 == null) {
            return false;
        }
        if (this.dJ || this.bI) {
            return false;
        }
        if (qA2.dK) {
            return true;
        }
        if (qA2.dZ) {
            return true;
        }
        if (qA2.cu == 0 && qA2.cy == 1) {
            if (qA2.cv >= 1 && qA2.cv <= 9 && this.cv >= 1 && this.cv <= 9 && qA2.cv == this.cv) {
                return false;
            }
            return qA2.cO == null || a.cR.f.cO == null || qA2.cO.b != a.cR.f.cO.b;
        }
        if (this.cF == 4 || qA2.cF == 4) {
            return false;
        }
        if (qA2.cu == 0) {
            if (qA2.cv >= 1 && qA2.cv <= 9 && this.cv >= 1 && this.cv <= 9 && qA2.cv == this.cv) {
                return false;
            }
            if (this.cA >= 2000) {
                return false;
            }
            if (this.cv == 12 && (qA2.cv == 13 || qA2.cv == 11)) {
                return true;
            }
            if (this.cv == 12 && qA2.cv == 12) {
                return false;
            }
            if (this.cv == 13 && qA2.cv == 12) {
                return true;
            }
            if (this.cv == 13 && (qA2.cv == 13 || qA2.cv == 11)) {
                return false;
            }
            if (this.cv == 11 && qA2.cv == 12) {
                return true;
            }
            if (this.cv == 11 && (qA2.cv == 11 || qA2.cv == 13)) {
                return false;
            }
            if (this.cv == 10) {
                boolean bl2;
                block26: {
                    short s = (short)qA2.ct;
                    int n = 0;
                    while (n < T.length) {
                        if (s == T[n]) {
                            bl2 = true;
                            break block26;
                        }
                        ++n;
                    }
                    bl2 = false;
                }
                if (bl2) {
                    return true;
                }
            }
            if (qA2.cv == 0 || qA2.cv == 10) {
                return true;
            }
            if (qA2.cv != -1 && this.cv != -1 && this.cv != qA2.cv && this.cv != 10) {
                return true;
            }
            return qA2.by > 10 && this.cv == 0;
        }
        if (e <= 0) {
            a.cT.c(a.df.dn);
            return false;
        }
        return qA2.cu != 1 || qA2.di != 7 || this.cO == null || qA2.cO == null || this.cO.b != qA2.cO.b;
    }

    public void X() {
        if (o == 0) {
            o = 1;
            R = this.x;
            S = this.y;
            h = 60;
            X = true;
            return;
        }
        if (o == -1) {
            a.cT.ak[25] = true;
            a.cT.ak[5] = true;
            o = 1;
            R = this.x;
            S = this.y;
            h = 60;
            X = false;
        }
    }

    public final void v() {
        o = 1;
        R = this.x;
        S = this.y;
        h = 60;
        X = true;
    }

    public final void m_() {
        if (a.cR.h == null) {
            return;
        }
        if (a.cR.h.cx == 2) {
            return;
        }
        if (a.cR.h.i_()) {
            a.cR.b().s.a();
            if (o == 1) {
                Player.o_();
            }
            a.cT.S = false;
            return;
        }
        if (a.cR.h.cu == 0) {
            if (this.b(a.cR.h)) {
                ao ao2 = w[d][eo];
                if (ao2.b != 0) {
                    int n = 0;
                    while (n < w[d].length) {
                        ao2 = w[d][n];
                        if (ao2.b == 0) {
                            eo = (byte)n;
                            if (o != 1) break;
                            Player.o_();
                            break;
                        }
                        ++n;
                    }
                }
                this.m(eo, false);
                return;
            }
            if (a.cR.h.e_()) {
                a.cR.b().I.a();
                return;
            }
            if (this.cv == -1 || this.cv == 10 || LoadMap.a()) {
                a.cR.b().s.a(a.cR.h.x - MainScreen.d.a, a.cR.h.y - MainScreen.d.b - a.cR.h.be - 30, a.cf.w, "");
                a.cR.b().s.l = a.cR.h.ct;
                a.cR.K = (byte)60;
            }
            return;
        }
        if (a.cR.h.cu == 4 || a.cR.h.cu == 3 || a.cR.h.cu == 5 || a.cR.h.cu == 7) {
            if (!a.cR.h.dy) {
                a.cE.gI().a((short)a.cR.h.ct, a.cR.h.cu);
                a.cR.h.dy = true;
            }
            return;
        }
        if (a.cR.h.cu == 1) {
            if (a.cR.h.cF == 4) {
                return;
            }
            if (a.cR.h.l_()) {
                a.cR.b().J.a();
                return;
            }
            if (!a.cR.h.D()) {
                this.X();
                return;
            }
            if (a.cR.h.D()) {
                if (a.cR.h.f().equals(this.cB)) {
                    a.cR.b().H.a();
                    return;
                }
                if (!a.cR.h.f().equals(this.cB)) {
                    if (this.cv == 0) {
                        this.X();
                        return;
                    }
                    if (this.cv == 11 || this.cv == 13) {
                        if (a.cR.h.C()) {
                            this.X();
                            return;
                        }
                    } else if (this.cv == 12 && a.cR.h.B()) {
                        this.X();
                    }
                }
            }
        }
    }

    public final void n_() {
        N = null;
        this.M = null;
        this.dk = null;
    }

    private static void a(int n) {
        if (o != -1 && (o = X ? (byte)0 : (byte)-1) == 0) {
            R = -1;
            S = -1;
        }
    }

    private boolean a(int n, int n2, qA qA2) {
        if (qA2 == null) {
            this.cN = null;
            this.cQ = this.ct;
            mVector mVector2 = new mVector("Player vec3");
            Object_Effect_Skill object_Effect_Skill = new Object_Effect_Skill((short)this.ct, this.cu);
            mVector2.add(object_Effect_Skill);
            this.dh.a(this, mVector2, n2, (byte)-1);
            return true;
        }
        if (n == 2) {
            this.cN = null;
            this.cQ = this.ct;
            mVector mVector3 = new mVector("Player vec4");
            Object_Effect_Skill object_Effect_Skill = null;
            object_Effect_Skill = qA2.cF == 4 || qA2.cu == 2 || this.cv == 0 || qA2.cv == 0 || qA2.cv == 10 || qA2.cv != -1 && this.cv != -1 && this.cv != qA2.cv ? new Object_Effect_Skill((short)this.ct, this.cu) : new Object_Effect_Skill((short)qA2.ct, qA2.cu);
            mVector3.add(object_Effect_Skill);
            this.dh.a(this, mVector3, n2, (byte)-1);
            return true;
        }
        if (n == 1) {
            this.cN = null;
            this.cQ = this.ct;
            mVector mVector4 = new mVector("Player vec5");
            Object_Effect_Skill object_Effect_Skill = new Object_Effect_Skill((short)this.ct, this.cu);
            mVector4.add(object_Effect_Skill);
            this.dh.a(this, mVector4, n2, (byte)-1);
            return true;
        }
        if (n == 3 && qA2.cF != 4 && qA2.cu != 2 && this.b(qA2)) {
            this.cN = null;
            this.cQ = qA2.ct;
            mVector mVector5 = new mVector("Player vec6");
            Object_Effect_Skill object_Effect_Skill = new Object_Effect_Skill((short)qA2.ct, qA2.cu);
            mVector5.add(object_Effect_Skill);
            this.dh.a(this, mVector5, n2, (byte)-1);
            return true;
        }
        return false;
    }

    public final boolean y() {
        if (a.cR.h == null) {
            return false;
        }
        if (a.cR.h.cu == 2) {
            return true;
        }
        if (a.cR.h.cu == 1 && (a.cR.h.cO == null || a.cR.f.cO == null || a.cR.h.cO.b != a.cR.f.cO.b)) {
            return false;
        }
        return !this.b(a.cR.h);
    }

    public final void h() {
        if (this.e_()) {
            this.bf = this.x;
            this.bg = this.y;
            this.cN = null;
            mVector mVector2 = new mVector();
            mVector2.add(new iCommand(a.df.ga, 4, this));
            mVector2.add(new iCommand(a.df.as, 5, this));
            a.cT.a(a.df.v, mVector2);
            return;
        }
        if (!this.H() || this.bH) {
            this.bf = this.x;
            this.bg = this.y;
            return;
        }
        if (this.dZ) {
            return;
        }
        if (this.x != this.bf) {
            this.bc = 0;
            this.cF = 1;
            if (a.ak.e(this.x - this.bf) > this.bi + this.Q()) {
                if (this.x > this.bf) {
                    this.bb = -(this.bi + this.Q());
                    this.cH = this.cG;
                    this.cG = 2;
                    return;
                }
                this.bb = this.bi + this.Q();
                this.cH = this.cG;
                this.cG = 3;
                return;
            }
            if (a.ak.e(this.x - this.bf) < this.bi + this.Q()) {
                if (this.x > this.bf) {
                    this.bb = -a.ak.e(this.x - this.bf);
                    this.cH = this.cG;
                    this.cG = 2;
                    return;
                }
                this.bb = a.ak.e(this.x - this.bf);
                this.cH = this.cG;
                this.cG = 3;
                return;
            }
            if (this.x > this.bf) {
                this.bb = -(this.bi + this.Q());
                this.cH = this.cG;
                this.cG = 2;
                return;
            }
            this.bb = this.bi + this.Q();
            this.cH = this.cG;
            this.cG = 3;
            return;
        }
        if (this.y != this.bg) {
            this.bb = 0;
            this.cF = 1;
            if (a.ak.e(this.y - this.bg) > this.bi + this.Q()) {
                if (this.y > this.bg) {
                    this.bc = -(this.bi + this.Q());
                    this.cH = this.cG;
                    this.cG = 1;
                    return;
                }
                this.bc = this.bi + this.Q();
                this.cH = this.cG;
                this.cG = 0;
                return;
            }
            if (a.ak.e(this.y - this.bg) < this.bi + this.Q()) {
                if (this.y > this.bg) {
                    this.bc = -a.ak.e(this.y - this.bg);
                    this.cH = this.cG;
                    this.cG = 1;
                    return;
                }
                this.bc = a.ak.e(this.y - this.bg);
                this.cH = this.cG;
                this.cG = 0;
                return;
            }
            if (this.y > this.bg) {
                this.bc = -(this.bi + this.Q());
                this.cH = this.cG;
                this.cG = 1;
                return;
            }
            this.bc = this.bi + this.Q();
            this.cH = this.cG;
            this.cG = 0;
            return;
        }
        this.bb = 0;
        this.bc = 0;
        this.cF = 0;
    }

    public final void c(int n, int n2) {
        aa aa2 = new aa((byte)n, n2);
        this.dw.add(aa2);
    }

    public static void o_() {
        if (X) {
            o = 0;
            return;
        }
        o = (byte)-1;
    }

    public final void k_() {
        this.em = null;
    }

    public final void b(String string) {
        if (this.em == null) {
            this.em = new cj();
        }
        this.em.a(string, this.cL);
        this.em.d(this.x, this.y - this.be - 30);
    }

    public final boolean e_() {
        return this.em != null;
    }
}
