/*
 * Decompiled with CFR 0.152.
 */
public class bl
extends ez {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 3;
    public static final int e = 0;
    public static final int f = 1;
    public static final int g = 0;
    public static final int h = 1;
    public static t i = new t("MainQuest vecQuestList");
    public static t j = new t("MainQuest vecQuestFinish");
    public static t k = new t("MainQuest vecQuestDoing_Main");
    public static t l = new t("MainQuest vecQuestDoing_Sub");
    public byte m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public boolean s = false;
    public boolean t;
    public String u;
    public String v;
    public String w;
    public String[] x;
    public String[] y;
    public String[] z;
    public String A;
    public String B;
    public String C;
    public short[] D;
    public short[] E;
    public short[] F;
    int G = 0;

    public bl(int n2, boolean bl2, String string, int n3, String string2, byte by2, String string3) {
        this.n = n2;
        this.t = bl2;
        this.p = n3;
        this.q = n3;
        this.u = string;
        this.A = string2;
        this.B = string3;
        this.m = by2;
        this.r = 0;
        this.y = m.a(string2, ">");
    }

    public bl(int n2, boolean bl2, String string, int n3, String string2, String string3) {
        this.n = n2;
        this.t = bl2;
        this.o = n3;
        this.q = n3;
        this.u = string;
        this.A = string2;
        this.B = string3;
        this.z = m.x.b(string3, dx.U - 35);
        this.r = 1;
        this.y = m.a(string2, ">");
    }

    public bl(int n2, boolean bl2, String string, String string2, byte by2, String string3, int n3, short[] sArray, short[] sArray2, short[] sArray3, int n4) {
        this.n = n2;
        this.t = bl2;
        this.o = n3;
        this.q = n3;
        this.u = string;
        this.m = by2;
        this.w = string3;
        this.B = string2;
        this.D = sArray;
        this.E = sArray2;
        this.F = sArray3;
    }

    public bl(int n2, boolean bl2, String string, String string2, int n3, String string3) {
        this.n = n2;
        this.t = bl2;
        this.u = string;
        this.w = string3;
        this.B = string2;
        this.o = n3;
        this.q = n3;
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                if (er.t.u != null && !er.t.u.b()) {
                    return;
                }
                this.d();
                break;
            }
            case 1: {
                String string;
                if (er.t.u != null && !er.t.u.b()) {
                    return;
                }
                bj bj2 = bj.a(this.q, (byte)2);
                if (bj2 != null) {
                    bj2.dI = null;
                }
                if ((string = this.B) == null) {
                    string = "sai roi";
                }
                cy.g.dI = null;
                if (this.m == 3) {
                    gr.a().a((short)this.n, (byte)(!this.t ? 1 : 0), (byte)1);
                } else {
                    er.a(string, this.u, this.n, this.r, (byte)(!this.t ? 1 : 0));
                }
                cy.g.R = null;
                cy.b().gU = null;
                er.o();
                er.aa = false;
            }
        }
    }

    public void a() {
        this.G = 0;
        cy.g.R = this;
        this.d();
    }

    public void b() {
        if (this.w == null || bj.a(this.q, (byte)2) == null) {
            return;
        }
        bj.a((int)this.q, (byte)2).da = this.B;
    }

    public eo c() {
        eo eo2 = null;
        eo2 = this.G < this.y.length - 1 ? new eo(fr.af, 0, this) : new eo(fr.af, 1, this);
        return eo2;
    }

    public void d() {
        if (bj.a(this.q, (byte)2) == null) {
            cy.g.R = null;
            return;
        }
        if (this.y[this.G].trim().startsWith("0")) {
            bj.a((int)this.q, (byte)2).dI = null;
            t t2 = new t("MainQuest menu");
            eo eo2 = this.c();
            t2.a(eo2);
            er.t.a(t2, this.y[this.G].substring(1, this.y[this.G].length()), cy.g.cP, (byte)0, true, 0);
        } else {
            cy.g.dI = null;
            t t3 = new t("MainQuest menu2");
            eo eo3 = this.c();
            t3.a(eo3);
            er.t.a(t3, this.y[this.G].substring(1, this.y[this.G].length()), this.q, (byte)2, true, 0);
        }
        ++this.G;
    }

    public static void a(int n2) {
        int n3;
        bl bl2;
        int n4;
        bi bi2 = (bi)bj.a(n2, (byte)1);
        if (bi2 == null) {
            return;
        }
        String string = "";
        for (n4 = 0; n4 < k.a(); ++n4) {
            bl2 = (bl)k.a(n4);
            if (bl2.m != 1) continue;
            for (n3 = 0; n3 < bl2.D.length; ++n3) {
                if (bl2.D[n3] != bi2.y || bl2.F[n3] >= bl2.E[n3]) continue;
                int n5 = n3;
                bl2.F[n5] = (short)(bl2.F[n5] + 1);
                if (string.length() > 0) {
                    string = string + " , ";
                }
                string = string + bl2.F[n3] + "/" + bl2.E[n3];
            }
        }
        for (n4 = 0; n4 < l.a(); ++n4) {
            bl2 = (bl)l.a(n4);
            if (bl2.m != 1) continue;
            for (n3 = 0; n3 < bl2.D.length; ++n3) {
                if (bl2.D[n3] != bi2.y || bl2.F[n3] >= bl2.E[n3]) continue;
                int n6 = n3;
                bl2.F[n6] = (short)(bl2.F[n6] + 1);
                if (string.length() > 0) {
                    string = string + " , ";
                }
                string = string + bl2.F[n3] + "/" + bl2.E[n3];
            }
        }
        if (string.length() > 0) {
            string = fr.eq + bi2.cX + ": " + string;
            er.c(string);
        }
    }

    public static void a(int n2, String string) {
        int n3;
        bl bl2;
        int n4;
        String string2 = "";
        for (n4 = 0; n4 < k.a(); ++n4) {
            bl2 = (bl)k.a(n4);
            if (bl2.m != 0) continue;
            for (n3 = 0; n3 < bl2.D.length; ++n3) {
                if (bl2.D[n3] != n2 || bl2.F[n3] >= bl2.E[n3]) continue;
                int n5 = n3;
                bl2.F[n5] = (short)(bl2.F[n5] + 1);
                if (string2.length() > 0) {
                    string2 = string2 + " , ";
                }
                string2 = string2 + bl2.F[n3] + "/" + bl2.E[n3];
            }
        }
        for (n4 = 0; n4 < l.a(); ++n4) {
            bl2 = (bl)l.a(n4);
            if (bl2.m != 0) continue;
            for (n3 = 0; n3 < bl2.D.length; ++n3) {
                System.out.println(bl2.D[n3] + "  " + n2);
                if (bl2.D[n3] != n2 || bl2.F[n3] >= bl2.E[n3]) continue;
                int n6 = n3;
                bl2.F[n6] = (short)(bl2.F[n6] + 1);
                if (string2.length() > 0) {
                    string2 = string2 + " , ";
                }
                string2 = string2 + bl2.F[n3] + "/" + bl2.E[n3];
            }
        }
        if (string2.length() > 0) {
            string2 = fr.er + string + ": " + string2;
            er.c(string2);
        }
    }
}

