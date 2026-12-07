/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.MainInfoItem;
import a.MainItem;
import a.MainTemplateItem;
import a.ak;
import a.aq;
import a.bk;
import a.bx;
import a.cE;
import a.cR;
import a.cT;
import a.ce;
import a.cf;
import a.cg;
import a.ci;
import a.df;
import a.dg;
import a.dl;
import a.dw;
import a.ek;
import a.fd;
import a.fl;
import a.mVector;
import a.o;

public class Item {
    public static byte a = (byte)49;
    public static byte b = (byte)50;
    public static int c = 51;
    public static String[] d;
    public static byte[] e;
    public static byte[] f;
    public String itemName;
    public String h;
    public String i;
    public MainInfoItem[] mInfo;
    public String[] k;
    public String[] l;
    public int[] m;
    public int[] n;
    public int o;
    public int p;
    public long q;
    public static dg r;
    public int s = 60;
    public int t;
    public int u;
    public short v;
    public static ce w;
    public byte x = 0;
    public byte y = 0;
    public byte z = 0;
    public byte A;
    public byte B = 0;
    public byte C = 0;
    public long D = 0L;
    public byte E = 0;
    public int F = -1;
    public long G = -1L;
    public boolean H = false;
    public String[] I = new String[]{"", ""};
    public mVector J = new mVector("EffectSkill moreContenGem");
    public int K;
    public byte L;
    public int M;
    public int color = 0;
    public int O;
    public int P;
    public byte Q;
    public int type_Only_Item;
    public int S;
    public String T = "";
    public static ek U;
    public static mVector V;
    public static mVector W;
    public static mVector X;
    public static mVector Y;
    public static mVector Z;
    public static mVector aa;
    public static mVector ab;
    public static ek ac;
    public static ek ad;
    public static ek ae;
    public static ek af;
    public static ek ag;
    public static ek ah;
    public static ek ai;
    public static ek aj;
    private static byte[] am;
    private byte an = 0;
    public Item ak;
    public static byte[] al;

    static {
        r = new dg();
        U = new ek();
        V = new mVector("Item VecInvetoryPlayer");
        W = new mVector("Item VecChestPlayer");
        X = new mVector("Item VecPetContainer");
        Y = new mVector("Item VecClanInvetory");
        Z = new mVector("Item VecLotteryReward");
        aa = new mVector("Item Sell");
        ab = new mVector("Item Sell in store");
        ac = new ek();
        ad = new ek();
        ae = new ek();
        af = new ek();
        ag = new ek();
        ah = new ek();
        ai = new ek();
        aj = new ek();
        byte[] byArray = new byte[4];
        byArray[1] = 1;
        byArray[2] = 2;
        byArray[3] = 1;
        am = byArray;
    }

    private boolean f() {
        return this.F != -1;
    }

    public final long a() {
        return dw.a() - this.G;
    }

    public void a(bx bx2, int n, int n2, int n3, int n4, int n5) {
        fd fd2 = null;
        if (this.itemName == null) {
            if (this.b()) {
                return;
            }
        } else {
            int n6;
            if (this.color > 0) {
                n6 = this.color;
                if (this.color >= 20 && this.color < 30) {
                    n6 = 6;
                } else if (this.color >= 30 && this.color < 40) {
                    n6 = 7;
                } else if (this.color >= 40 && this.color < 50) {
                    n6 = 8;
                }
                bx2.a(cg.as, 0, n6 - 1 << 5, n3 - 1, n3 - 1, 2, n - (n3 - 1) / 2, n2 - (n3 - 1) / 2, 0);
            }
            if (this.u == 6) {
                if (this.q <= 0L) {
                    bx2.a(cg.as, 0, 0, n3 - 1, n3 - 1, 2, n - (n3 - 1) / 2, n2 - (n3 - 1) / 2, 0);
                }
                a.ak.d(5, this.t).b(bx2, n, n2, 0, 0);
                return;
            }
            if (this.u == 5) {
                fd2 = bk.f((short)this.t);
            } else if (this.u == 4) {
                fd2 = bk.e((short)this.t);
            } else if (this.u == 3) {
                fd2 = bk.d((short)this.t);
            } else if (this.u == 7) {
                fd2 = bk.g((short)this.t);
            } else if (this.u == 8) {
                fd2 = bk.i((short)this.O);
            } else if (this.u == 9) {
                fd2 = bk.k((short)this.t);
            }
            if (this.u != 6) {
                if (fd2 != null && fd2.a != null) {
                    if (aq.b(fd2.a.a) / 18 == 3) {
                        if (cT.ai % 6 == 0) {
                            n6 = am.length;
                            if (n6 == 0) {
                                n6 = 1;
                            }
                            this.an = (byte)((this.an + 1) % n6);
                        }
                        bx2.a(fd2.a, 0, am[this.an] * 18, 18, 18, 0, n, n2, 3);
                    } else {
                        bx2.a(fd2.a, n, n2, 3);
                    }
                } else {
                    bx2.a(cg.an, 0, cT.ai % 12 << 4, 16, 16, 0, n, n2, 3);
                }
            }
            if (this.u == 3 && this.z > 0) {
                n6 = this.z;
                if (this.type_Only_Item == 7) {
                    n6 = this.z / 2;
                }
                r.a(n, n2, n6, n3 - 4, bx2, n4);
            }
        }
        if (this.K > 1) {
            a.o.q.a(bx2, String.valueOf(this.K), n + n3 / 2 - 1 - n5, n2 + n3 / 2 - 9 - n5, 1, true);
        }
        if (this.B > 0) {
            bx2.a(cg.av, n + 4, n2 + 3, 0);
        }
        if (this.u == 3) {
            if (this.p > 0) {
                this.g();
            }
            if (this.f()) {
                this.h();
            }
        }
    }

    public final void a(bx bx2, int n, int n2, int n3, int n4) {
        fd fd2 = null;
        if (this.itemName == null) {
            if (this.b()) {
                return;
            }
        } else {
            int n5;
            if (this.color > 0) {
                n5 = this.color;
                if (this.color >= 20 && this.color < 30) {
                    n5 = 6;
                } else if (this.color >= 30 && this.color < 40) {
                    n5 = 7;
                } else if (this.color >= 40 && this.color < 50) {
                    n5 = 8;
                }
                bx2.a(cg.as, 0, n5 - 1 << 5, n3 - 1, n3 - 1, 2, n - (n3 - 1) / 2, n2 - (n3 - 1) / 2, 0);
            }
            if (this.u == 6) {
                if (this.q <= 0L) {
                    bx2.a(cg.as, 0, 0, n3 - 1, n3 - 1, 2, n - (n3 - 1) / 2, n2 - (n3 - 1) / 2, 0);
                }
                a.ak.d(5, this.t).b(bx2, n, n2, 0, 0);
                return;
            }
            if (this.u == 5) {
                fd2 = bk.f((short)this.t);
            } else if (this.u == 4) {
                fd2 = bk.e((short)this.t);
            } else if (this.u == 3) {
                fd2 = bk.d((short)this.t);
            } else if (this.u == 7) {
                fd2 = bk.g((short)this.t);
            } else if (this.u == 8) {
                fd2 = bk.i((short)this.O);
            } else if (this.u == 9) {
                fd2 = bk.k((short)this.t);
            }
            if (this.u != 6) {
                if (fd2 != null && fd2.a != null) {
                    if (aq.b(fd2.a.a) / 18 == 3) {
                        if (cT.ai % 6 == 0) {
                            n5 = am.length;
                            if (n5 == 0) {
                                n5 = 1;
                            }
                            this.an = (byte)((this.an + 1) % n5);
                        }
                        bx2.a(fd2.a, 0, am[this.an] * 18, 18, 18, 0, n, n2, 3);
                    } else {
                        bx2.a(fd2.a, n, n2, 3);
                    }
                } else {
                    bx2.a(cg.an, 0, cT.ai % 12 << 4, 16, 16, 0, n, n2, 3);
                }
            }
            if (this.u == 3 && this.z > 0) {
                n5 = this.z;
                if (this.type_Only_Item == 7) {
                    n5 = this.z / 2;
                }
                r.a(n, n2, n5, n3 - 4, bx2, n4);
            }
        }
        if (this.B > 0) {
            bx2.a(cg.av, n + 4, n2 + 3, 0);
        }
        if (this.u == 3) {
            if (this.p > 0) {
                this.g();
            }
            if (this.f()) {
                this.h();
            }
        }
    }

    public void c(bx bx2, int n, int n2, int n3, int n4, int n5) {
        fd fd2 = null;
        if (this.itemName == null) {
            if (this.b()) {
                return;
            }
        } else {
            int n6;
            if (this.color > 0) {
                n6 = this.color;
                if (this.color >= 20 && this.color < 30) {
                    n6 = 6;
                } else if (this.color >= 30 && this.color < 40) {
                    n6 = 7;
                } else if (this.color >= 40 && this.color < 50) {
                    n6 = 8;
                }
                bx2.a(cg.as, 0, n6 - 1 << 5, n3 - 1, n3 - 1, 2, n - (n3 - 1) / 2, n2 - (n3 - 1) / 2, 0);
            }
            if (this.u == 6) {
                if (this.q <= 0L) {
                    bx2.a(cg.as, 0, 0, n3 - 1, n3 - 1, 2, n - (n3 - 1) / 2, n2 - (n3 - 1) / 2, 0);
                }
                a.ak.d(5, this.t).b(bx2, n, n2, 0, 0);
                return;
            }
            if (this.u == 5) {
                fd2 = bk.f((short)this.t);
            } else if (this.u == 4) {
                fd2 = bk.e((short)this.t);
            } else if (this.u == 3) {
                fd2 = bk.d((short)this.t);
            } else if (this.u == 7) {
                fd2 = bk.g((short)this.t);
            } else if (this.u == 8) {
                fd2 = bk.i((short)this.O);
            } else if (this.u == 9) {
                fd2 = bk.k((short)this.t);
            }
            if (this.u != 6) {
                if (fd2 != null && fd2.a != null) {
                    if (aq.b(fd2.a.a) / 18 == 3) {
                        if (cT.ai % 10 == 0) {
                            n6 = am.length;
                            if (n6 == 0) {
                                n6 = 1;
                            }
                            this.an = (byte)((this.an + 1) % n6);
                        }
                        bx2.a(fd2.a, 0, am[this.an] * 18, 18, 18, 0, n, n2, 3);
                    } else {
                        bx2.a(fd2.a, n, n2, 3);
                    }
                } else {
                    bx2.a(cg.an, 0, cT.ai % 12 << 4, 16, 16, 0, n, n2, 3);
                }
            }
            if (this.u == 3 && this.z > 0) {
                n6 = this.z;
                if (this.type_Only_Item == 7) {
                    n6 = this.z / 2;
                }
                r.a(n, n2, n6, n3 - 4, bx2, n4);
            }
        }
        if (this.B > 0) {
            bx2.a(cg.av, n + 4, n2 + 3, 0);
        }
        if (this.u == 3) {
            if (this.p > 0) {
                this.g();
            }
            if (this.f()) {
                this.h();
            }
        }
    }

    private void g() {
        if ((cT.aj - this.D) / 1000L >= 60L && !this.f()) {
            this.D += 60000L;
            --this.p;
            if (this.l != null) {
                if (this.p > 0) {
                    if (this.type_Only_Item == 14) {
                        this.l[0] = String.valueOf(df.fQ) + cf.a(this.p);
                        return;
                    }
                    this.l[0] = String.valueOf(df.j) + cf.a(this.p);
                    return;
                }
                this.l[0] = "";
            }
        }
    }

    private void h() {
        if ((cT.aj - this.D) / 1000L >= 60L) {
            this.D += 60000L;
            int n = (int)((long)this.F - this.a() / 60000L);
            if (this.l != null) {
                if (n > 0) {
                    if (this.type_Only_Item == 14) {
                        this.l[0] = String.valueOf(df.fQ) + cf.a(n);
                        return;
                    }
                    this.l[0] = String.valueOf(df.j) + cf.a(n);
                    return;
                }
                this.l[0] = "";
            }
        }
    }

    public final boolean b() {
        if (this.itemName == null) {
            MainTemplateItem mainTemplateItem = MainTemplateItem.a(this.v);
            if (mainTemplateItem != null && mainTemplateItem.c != null) {
                v0.itemName = mainTemplateItem.c;
                this.t = mainTemplateItem.b;
                this.type_Only_Item = mainTemplateItem.e;
                if (this.mInfo == null) {
                    MainInfoItem[] mainInfoItemArray = new MainInfoItem[mainTemplateItem.f.length];
                    int n = 0;
                    while (n < mainTemplateItem.f.length) {
                        mainInfoItemArray[n] = new MainInfoItem(n, mainTemplateItem.f[n]);
                        ++n;
                    }
                    this.mInfo = mainInfoItemArray;
                    this.c();
                }
                return false;
            }
            MainTemplateItem.a(this.v);
            cT.a(df.aD);
            return true;
        }
        return false;
    }

    public final void c() {
        int n = 0;
        int n2 = 0;
        while (n2 < this.mInfo.length) {
            MainInfoItem mainInfoItem = this.mInfo[n2];
            if (mainInfoItem.b > 0) {
                ++n;
            }
            ++n2;
        }
        this.k = new String[n];
        this.m = new int[n];
        n = 0;
        n2 = a.o.f.a(this.itemName);
        if (n2 > this.s - 10) {
            this.s = n2 + 10;
        }
        int n3 = 0;
        while (n3 < this.mInfo.length) {
            MainInfoItem mainInfoItem = this.mInfo[n3];
            if (mainInfoItem.b > 0) {
                this.k[n] = String.valueOf(d[n3]) + ": " + mainInfoItem.b;
                if (f[n3] == 1) {
                    int n4 = n;
                    this.k[n4] = String.valueOf(this.k[n4]) + "%";
                }
                this.m[n] = e[n3];
                int n5 = a.o.i.a(this.k[n]);
                if (n5 > this.s - 10) {
                    this.s = n5 + 10;
                }
                ++n;
            }
            ++n3;
        }
        if (this.s > 200 && cT.A) {
            this.s = 130;
        }
        this.i();
    }

    /*
     * Unable to fully structure code
     */
    public final void d() {
        if (this.itemName == null) {
            this.itemName = null;
            return;
        }
        var1_1 = 0;
        var2_2 = new mVector("EffectSkill tem");
        var3_3 = 0;
        while (var3_3 < this.mInfo.length) {
            var4_4 = this.mInfo[var3_3];
            if (Item.f[var4_4.a] == 4) {
                var5_6 = new dl(var4_4.b, var3_3);
                this.J.add(var5_6);
            } else {
                block28: {
                    var1_1 = Item.f[var4_4.a];
                    var5_7 = 0;
                    while (var5_7 < Item.al.length) {
                        if (var1_1 == Item.al[var5_7]) {
                            v0 = false;
                            break block28;
                        }
                        ++var5_7;
                    }
                    v0 = true;
                }
                if (v0) {
                    var2_2.add(var4_4);
                }
            }
            ++var3_3;
        }
        var1_1 = var2_2.c();
        this.k = new String[var1_1];
        this.m = new int[var1_1];
        var3_3 = a.o.f.a(this.itemName);
        if (var3_3 > this.s - 10) {
            this.s = var3_3 + 10;
        }
        var4_5 = 0;
        while (var4_5 < var1_1) {
            block30: {
                block31: {
                    block32: {
                        block29: {
                            var5_6 = (MainInfoItem)var2_2.a(var4_5);
                            if (var5_6.b != 0) break block29;
                            this.k[var4_5] = Item.d[var5_6.a];
                            break block30;
                        }
                        if (this.type_Only_Item != 14) break block31;
                        if (var5_6.c <= 0) break block32;
                        this.k[var4_5] = String.valueOf(Item.d[var5_6.a]) + ": " + Item.a((int)Item.f[var5_6.a], var5_6.b) + "-" + var5_6.c;
                        break block30;
                    }
                    v1 = this.k;
                    v2 = var4_5;
                    v3 = new StringBuffer(String.valueOf(Item.d[var5_6.a])).append(": ");
                    ** GOTO lbl-1000
                }
                v1 = this.k;
                v2 = var4_5;
                v3 = new StringBuffer(String.valueOf(Item.d[var5_6.a])).append(": ");
                if (var5_6.a == 70) {
                    v4 = MainItem.a((long)var5_6.b);
                } else lbl-1000:
                // 2 sources

                {
                    v4 = Item.a((int)Item.f[var5_6.a], var5_6.b);
                }
                v1[v2] = v3.append(v4).toString();
            }
            this.m[var4_5] = Item.e[var5_6.a];
            var3_3 = a.o.i.a(this.k[var4_5]);
            if (var3_3 > this.s - 10) {
                this.s = var3_3 + 10;
            }
            ++var4_5;
        }
        var4_5 = 0;
        if (this.p > 0) {
            ++var4_5;
        }
        var5_8 = this.f();
        var1_1 = (int)((long)this.F - this.a() / 60000L);
        if (var1_1 <= 0) {
            var5_8 = false;
        }
        if (var5_8) {
            ++var4_5;
        }
        if (this.q > 0L) {
            ++var4_5;
        }
        if (this.u == 3 && this.M < 4 && this.M > -1) {
            ++var4_5;
        }
        if (this.type_Only_Item != 14 && this.S > 0) {
            ++var4_5;
        }
        if (var4_5 > 0) {
            this.l = new String[var4_5];
            this.n = new int[var4_5];
            var4_5 = 0;
            if (this.p > 0) {
                this.n[0] = 6;
                this.l[0] = this.type_Only_Item == 14 ? String.valueOf(df.fQ) + cf.a(this.p) : String.valueOf(df.j) + cf.a(this.p);
                var3_3 = a.o.i.a(this.l[0]);
                if (var3_3 > this.s - 10) {
                    this.s = var3_3 + 10;
                }
                ++var4_5;
            }
            if (var5_8) {
                this.n[var4_5] = 6;
                this.l[var4_5] = String.valueOf(df.j) + cf.a(var1_1);
                ++var4_5;
            }
            if (this.u == 3 && this.M < 4 && this.M > -1) {
                this.l[var4_5] = "[" + df.gn[this.M] + "]";
                this.n[var4_5] = this.M == cR.f.bx ? 0 : 6;
                ++var4_5;
            }
            if (this.q > 0L) {
                this.l[var4_5] = String.valueOf(df.ba) + ": " + this.q + this.e();
                this.n[var4_5] = 2;
                ++var4_5;
            }
            if (this.type_Only_Item != 14 && this.S > 0) {
                this.l[var4_5] = String.valueOf(df.bG) + this.S;
                this.n[var4_5] = 0;
                var3_3 = a.o.i.a(this.l[var4_5]);
                if (var3_3 > this.s - 10) {
                    this.s = var3_3 + 10;
                }
            }
        } else {
            this.l = null;
            this.n = null;
        }
        if (this.s > 200 && cT.A) {
            this.s = 130;
        }
        this.i();
    }

    private void i() {
        Object object;
        if (this.k == null || this.k != null && this.k.length == 1 || this.k.length == 0) {
            return;
        }
        if (this.u != 3) {
            return;
        }
        int n = this.s;
        mVector mVector2 = new mVector();
        String string = this.k[0];
        int n2 = this.m[0];
        int n3 = 1;
        while (n3 < this.k.length) {
            object = a.o.i.a(this.k[n3], n);
            int n4 = 0;
            while (n4 < ((String[])object).length) {
                ci ci2 = new ci(object[n4], (byte)this.m[n3]);
                mVector2.add(ci2);
                ++n4;
            }
            ++n3;
        }
        this.k = new String[mVector2.c() + 1];
        this.m = new int[mVector2.c() + 1];
        this.k[0] = string;
        this.m[0] = n2;
        n3 = 0;
        while (n3 < mVector2.c()) {
            object = (ci)mVector2.a(n3);
            this.k[n3 + 1] = object.a;
            this.m[n3 + 1] = object.b;
            ++n3;
        }
    }

    public static String a(int n, int n2) {
        if (n == 1) {
            if (n2 % 100 == 0) {
                return String.valueOf(n2 / 100) + "%";
            }
            if (n2 % 10 == 0) {
                return String.valueOf(n2 / 100) + "." + n2 % 100 / 10 + "%";
            }
            return String.valueOf(n2 / 100) + "." + n2 % 100 / 10 + n2 % 10 + "%";
        }
        if (n == 2) {
            return String.valueOf(n2 / 1000) + "," + n2 % 1000 / 100 + "s";
        }
        if (n == 3) {
            return String.valueOf(n2) + "$";
        }
        if (n == 4) {
            return " ";
        }
        if (n == 6) {
            return String.valueOf(n2) + " " + df.bO;
        }
        if (n == 7) {
            return "";
        }
        return "" + n2;
    }

    public final String e() {
        String string = " " + df.bO;
        if (this.Q == 1) {
            string = " " + df.bP;
        }
        return string;
    }

    public static Item a(int n, short s, mVector mVector2) {
        int n2 = 0;
        while (n2 < mVector2.c()) {
            Item item = (Item)mVector2.a(n2);
            if (item.O == s && item.u == n) {
                return item;
            }
            ++n2;
        }
        return null;
    }

    public static Item a(int n, short s) {
        int n2 = 0;
        while (n2 < V.c()) {
            Item item = (Item)V.a(n2);
            if (item.O == s && item.u == n) {
                return item;
            }
            ++n2;
        }
        return null;
    }

    public static MainItem b(int n) {
        MainItem mainItem = null;
        mainItem = (MainItem)MainTemplateItem.n.a(String.valueOf(n));
        if (mainItem != null) {
            return mainItem;
        }
        return null;
    }

    public static void c(int n) {
        MainItem mainItem = new MainItem();
        MainTemplateItem.n.a("" + n, mainItem);
        cE.gI().g((short)n);
    }

    public final void a(int n, String string, int n2, int n3, long l, byte by2, String string2, int n4, byte by3, byte by4, byte by5) {
        this.itemName = string;
        this.t = n2;
        this.O = n;
        this.u = 7;
        this.q = l;
        this.Q = by2;
        this.P = n4;
        this.x = by4;
        this.y = by5;
        this.h = string2;
        this.A = by3;
        if (string2 != null) {
            this.a(string2);
        }
        this.C = (byte)2;
    }

    public final void a(String string, int n, int n2, long l, byte by2, String string2, int n3, byte by3, byte by4, byte by5) {
        this.itemName = string;
        this.t = n;
        this.u = 7;
        this.q = l;
        this.Q = by2;
        this.P = n3;
        this.x = by4;
        this.y = by5;
        this.h = string2;
        this.A = by3;
        if (string2 != null) {
            this.a(string2);
        }
        this.C = (byte)2;
    }

    public void a(String string) {
        this.s = 86;
        if (fl.aU > 0) {
            this.s = fl.aU - 5;
        }
        this.k = a.o.i.a(string, this.s - 5);
        if (fl.aU == 0 && ((this.k.length + 1) * cT.ab > cT.X / 4 * 3 || a.o.c.a(this.itemName) > 70)) {
            this.s = 120;
            this.k = a.o.i.a(string, this.s - 5);
        }
        this.m = new int[this.k.length];
        int n = 0;
        while (n < this.m.length) {
            this.m[n] = 0;
            ++n;
        }
        n = 0;
        if (this.q > 0L) {
            ++n;
        }
        if (n > 0) {
            this.l = new String[1];
            this.n = new int[1];
            if (this.q > 0L) {
                this.l[0] = String.valueOf(df.ba) + ": " + MainItem.a(this.q) + this.e();
                this.n[0] = 2;
            }
        } else {
            this.l = null;
            this.n = null;
        }
        if (this.s > 200 && cT.A) {
            this.s = 120;
        }
        this.i();
    }

    public final void d(int n) {
        this.color = n;
    }
}
