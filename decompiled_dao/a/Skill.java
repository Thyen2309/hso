/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.Item;
import a.LvSkill;
import a.Player;
import a.bk;
import a.bx;
import a.cR;
import a.cT;
import a.cg;
import a.df;
import a.ek;
import a.fd;
import a.fl;
import a.o;
import a.y;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class Skill {
    public static ek a = new ek();
    public int b;
    public String c;
    public String d;
    public byte e;
    public byte f;
    public byte g;
    public short h;
    public short i;
    public short j;
    public LvSkill[] mLvSkill;
    public byte l;
    private String[] m;

    public final void paint(bx bx2, int n, int n2, int n3) {
        fd fd2 = bk.h(((Skill)((Object)fd2)).f);
        if (fd2.a != null) {
            bx2.a(fd2.a, n, n2, 3);
            return;
        }
        bx2.a(cg.an, 0, cT.ai % 12 << 4, 16, 16, 0, n, n2, 3);
    }

    public final String[] getContent() {
        block24: {
            if (this.m != null) break block24;
            if (cR.f.by < this.i) {
                String[] stringArray = o.j.a(this.d, fl.aU > 0 ? fl.aU - 10 : 126);
                this.m = new String[stringArray.length + 1];
                if (cR.f.by < this.i) {
                    this.m[0] = String.valueOf(df.bl) + df.ac + this.i;
                }
                int n = 1;
                while (n < this.m.length) {
                    this.m[n] = stringArray[n - 1];
                    ++n;
                }
            } else {
                String[] stringArray;
                int n;
                int n2 = Player.mCurentLvSkill[this.b];
                if (n2 > 0) {
                    n2 += Player.mPlusLvSkill[this.b];
                }
                if ((n = n2 - 1) < 0) {
                    n = 0;
                }
                if (this.b == 0 || n >= 15) {
                    n = 0;
                }
                String[] stringArray2 = stringArray = this.mLvSkill[n];
                String[] stringArray3 = null;
                int n3 = 0;
                if (stringArray2.mpLost > 0) {
                    ++n3;
                }
                if (stringArray2.timeBuff > 0) {
                    ++n3;
                }
                if (stringArray2.i > 0) {
                    ++n3;
                }
                if (stringArray2.time_Sub_Eff > 0) {
                    ++n3;
                }
                if (stringArray2.c > 0) {
                    ++n3;
                }
                if (stringArray2.d > 0) {
                    ++n3;
                }
                if (stringArray2.delay > 0) {
                    ++n3;
                }
                stringArray3 = new String[n3];
                n3 = 0;
                if (stringArray2.mpLost > 0) {
                    ++n3;
                    stringArray3[0] = String.valueOf(df.bm) + stringArray2.mpLost;
                }
                if (stringArray2.delay > 0) {
                    stringArray3[n3++] = String.valueOf(df.bn) + stringArray2.delay / 1000 + "s";
                }
                if (stringArray2.timeBuff > 0) {
                    stringArray3[n3++] = String.valueOf(df.bo) + stringArray2.timeBuff / 1000 + "s";
                }
                if (stringArray2.i > 0) {
                    stringArray3[n3++] = String.valueOf(df.bp) + stringArray2.i;
                }
                if (stringArray2.time_Sub_Eff > 0) {
                    stringArray3[n3++] = String.valueOf(df.bq) + stringArray2.time_Sub_Eff / 1000 + "s";
                }
                if (stringArray2.c > 0) {
                    stringArray3[n3++] = String.valueOf(df.br) + stringArray2.c / 10 + "%";
                }
                if (stringArray2.d > 0) {
                    stringArray3[n3] = String.valueOf(df.bs) + stringArray2.d / 10 + "%";
                }
                stringArray2 = stringArray3;
                String[] stringArray4 = this.mInfoSkill(n, Player.mCurentLvSkill[this.b] == 0);
                int n4 = stringArray2.length + stringArray4.length + stringArray.k.length;
                this.m = new String[n4];
                n4 = 0;
                n3 = 0;
                while (n3 < stringArray4.length) {
                    this.m[n4] = stringArray4[n3];
                    ++n4;
                    ++n3;
                }
                n3 = 0;
                while (n3 < stringArray2.length) {
                    this.m[n4] = stringArray2[n3];
                    ++n4;
                    ++n3;
                }
                n3 = 0;
                while (n3 < stringArray.k.length) {
                    this.m[n4] = String.valueOf(Item.d[stringArray.k[n3].a]) + ": " + Item.a((int)Item.f[stringArray.k[n3].a], stringArray.k[n3].b);
                    ++n4;
                    ++n3;
                }
            }
        }
        return this.m;
    }

    private String[] mInfoSkill(int n, boolean bl2) {
        String[] stringArray = null;
        int n2 = 0;
        String[] stringArray2 = o.j.a(this.d, fl.aU > 0 ? fl.aU - 10 : 126);
        n2 = 0 + (stringArray2.length + 1);
        if (bl2) {
            ++n2;
        } else if (Player.mCurentLvSkill[this.b] < 10 && this.b != 0) {
            ++n2;
        }
        if (this.e == 1) {
            ++n2;
        }
        if (this.mLvSkill[n].range_lan > 0) {
            ++n2;
        }
        stringArray = new String[n2];
        n2 = 0;
        if (bl2) {
            stringArray[0] = df.bk;
            ++n2;
        } else if (Player.mCurentLvSkill[this.b] < 10 && this.b != 0) {
            stringArray[0] = String.valueOf(df.dN) + this.mLvSkill[n].e;
            ++n2;
        }
        String string = "[" + df.bB + df.bz + "]";
        if (this.e == 1) {
            string = "[" + df.bB + df.by + "]";
        } else if (this.e == 2) {
            string = "[" + df.bB + df.bA + "]";
        }
        stringArray[n2] = string;
        ++n2;
        int n3 = 0;
        while (n3 < stringArray2.length) {
            stringArray[n2] = stringArray2[n3];
            ++n2;
            ++n3;
        }
        if (this.e == 1) {
            String string2 = String.valueOf(df.cM) + " : ";
            switch (this.g) {
                case 0: {
                    string2 = String.valueOf(string2) + df.bv;
                    break;
                }
                case 1: {
                    string2 = String.valueOf(string2) + df.bu;
                    break;
                }
                case 2: {
                    string2 = String.valueOf(string2) + df.bw;
                    break;
                }
                case 3: {
                    string2 = String.valueOf(string2) + df.bx;
                }
            }
            stringArray[n2++] = string2;
        }
        if (this.mLvSkill[n].range_lan > 0) {
            stringArray[n2] = String.valueOf(df.bt) + this.mLvSkill[n].range_lan;
        }
        return stringArray;
    }

    public static void getContent() {
        int n = 0;
        while (n < y.a.c()) {
            Skill skill = (Skill)y.a.a(n);
            ((Skill)y.a.a(n)).m = null;
            ++n;
        }
    }
}
