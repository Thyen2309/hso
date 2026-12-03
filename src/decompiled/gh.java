/*
 * Decompiled with CFR 0.152.
 */
public class gh {
    public int a;
    public int b;
    public static int c = 1;
    public fw d = new fw();
    public static p e;
    public static t f;
    public static fo g;
    int[] h = new int[]{-15731219, -661753, -4539997, -1173963};

    public void a() {
        if (er.ae > 300 && er.af > 300) {
            c = 3;
        } else if (er.ae > 200 && er.af > 200) {
            c = 2;
        }
        this.a = 25;
        this.b = 20;
        if (this.a > er.u.o) {
            this.a = er.u.o;
        }
        if (this.b > er.u.p) {
            this.b = er.u.p;
        }
        if (er.I) {
            dh.aE = er.ae - er.v.a * c - 55;
        }
        this.d.a((er.u.o - this.a) * c, (er.u.p - this.b) * c, (cy.g.bg / ge.C - this.a / 2) * c, (cy.g.bh / ge.C - this.b / 2) * c);
        e = gh.a(c);
    }

    public void a(n n2) {
        Object object;
        int n3;
        if (cy.t.o() || cy.t.p()) {
            return;
        }
        n2.a(-9164782);
        n2.c(-3, -3, this.a * c + 6, this.b * c + 6, false);
        n2.a(-470164);
        n2.c(-2, -2, this.a * c + 4, this.b * c + 4, false);
        n2.a(-12052464);
        n2.c(-1, -1, this.a * c + 2, this.b * c + 2, false);
        n2.a(0, 0, this.a * c, this.b * c);
        n2.a(-this.d.b, -this.d.c);
        if (e != null && gh.e.a != null) {
            n2.a(e, 0, 0, 0, true);
        }
        if (ge.N == 2) {
            for (n3 = 0; n3 < cy.k.a(); ++n3) {
                object = (bj)cy.k.a(n3);
                if (((bj)object).cQ != 1) continue;
                ez.hy.b(11, ((bj)object).bg / ge.C * c, ((bj)object).bh / ge.C * c, 0, 3, n2);
            }
        }
        for (n3 = 0; n3 < f.a(); ++n3) {
            object = (bz)f.a(n3);
            ez.hy.b(((bz)object).d + 4, ((bz)object).b / ge.C * c, ((bz)object).c / ge.C * c, 0, 3, n2);
        }
        ez.hy.b(cy.g.db == 4 ? 9 : cy.g.dc, cy.g.bg / ge.C * c, cy.g.bh / ge.C * c, 0, 3, n2);
        if (ge.A == 9) {
            n2.a(367554);
        } else {
            n2.a(-16776961);
        }
        if (cm.S != null) {
            for (n3 = 0; n3 < cm.S.b.a(); ++n3) {
                object = (cc)cm.S.b.a(n3);
                if (((cc)object).b.compareTo(cy.g.cX) == 0 || ((cc)object).d != er.u.m) continue;
                ez.hy.b(10, ((cc)object).e / ge.C * c, ((cc)object).f / ge.C * c, 0, 3, n2);
            }
        }
        if (g != null && gh.g.r == er.u.m) {
            n3 = gh.g.c;
            int n4 = gh.g.d;
            if (n3 < this.d.b + 3) {
                n3 = this.d.b + 3;
            }
            if (n3 > this.d.b + this.a * c - 3) {
                n3 = this.d.b + this.a * c - 3;
            }
            if (n4 < this.d.c + 3) {
                n4 = this.d.c + 3;
            }
            if (n4 > this.d.c + this.b * c - 3) {
                n4 = this.d.c + this.b * c - 3;
            }
            dn.m.b(er.at / 2 % dn.m.c, n3, n4, 0, 3, n2);
        }
        n2.c();
    }

    public static void a(bz bz2) {
        bj bj2 = bj.a(bz2.a, (byte)2);
        if (bj2 != null) {
            gh.a(bj2);
            bz2.d = bj2.cJ;
            f.a(bz2);
        }
    }

    public static void a(int n2, byte by2) {
        bj bj2 = bj.a(n2, by2);
        if (bj2 != null) {
            bz bz2 = new bz(n2, bj2.bg, bj2.bh);
            bz2.d = 8;
            for (int i2 = 0; i2 < f.a(); ++i2) {
                bz bz3 = (bz)f.a(i2);
                if (bz3.a != n2 || bz3.d != bz2.d) continue;
                bz3.b = bz2.b;
                bz3.c = bz2.c;
                return;
            }
            f.a(bz2);
        }
    }

    public static void a(bj bj2) {
        bl bl2;
        int n2;
        for (n2 = 0; n2 < bl.i.a(); ++n2) {
            bl2 = (bl)bl.i.a(n2);
            if (bl2.p != bj2.cP || bj2.cJ != 0 && bj2.cJ != 2) continue;
            bj2.cJ = 1;
        }
        for (n2 = 0; n2 < bl.j.a(); ++n2) {
            bl2 = (bl)bl.j.a(n2);
            if (bl2.o != bj2.cP) continue;
            bj2.cJ = 3;
        }
        for (n2 = 0; n2 < bl.k.a(); ++n2) {
            bl2 = (bl)bl.k.a(n2);
            if (bl2.o != bj2.cP || bj2.cJ != 0) continue;
            bj2.cJ = 2;
        }
        for (n2 = 0; n2 < bl.l.a(); ++n2) {
            bl2 = (bl)bl.l.a(n2);
            if (bl2.o != bj2.cP || bj2.cJ != 0) continue;
            bj2.cJ = 2;
        }
    }

    public void a(int n2, int n3, int n4) {
        if (g == null) {
            g = new fo();
        }
        gh.g.c = n2 * c - c / 2;
        gh.g.d = n3 * c - c / 2;
        gh.g.r = n4;
    }

    public static p a(int n2) {
        try {
            int n3;
            p p2 = p.a(er.u.o * n2, er.u.p * n2);
            l l2 = p2.b();
            if (er.G != null) {
                l2.a.setColor(er.G.v);
                l2.a.fillRect(0, 0, p2.a.getWidth(), p2.a.getHeight());
            }
            for (n3 = 0; n3 < er.u.o; ++n3) {
                for (int i2 = 0; i2 < er.u.p; ++i2) {
                    int n4 = er.u.D[i2 * er.u.o + n3] - 1;
                    if (n4 <= -1 || ge.J.a == null) continue;
                    l2.a.drawRegion(ge.J.a, 0 * n.b, n4 * 3 * n.b, n2 * n.b, n2 * n.b, 0, n3 * n2 * n.b, i2 * n2 * n.b, 0);
                }
            }
            block10: for (n3 = 0; n3 < ge.j.a(); ++n3) {
                fo fo2 = (fo)ge.j.a(n3);
                l2.a.setColor(-10621185);
                switch (fo2.p) {
                    case 0: {
                        l2.a.fillRect((fo2.c * n2 / ge.C - n2) * n.b, (fo2.d * n2 / ge.C - 2 * n2) * n.b, n2 * n.b, n2 * 4 * n.b);
                        continue block10;
                    }
                    case 1: {
                        l2.a.fillRect(fo2.c * n2 / ge.C * n.b, (fo2.d * n2 / ge.C - 2 * n2) * n.b, n2 * n.b, n2 * 4 * n.b);
                        continue block10;
                    }
                    case 2: {
                        l2.a.fillRect((fo2.c * n2 / ge.C - 2 * n2) * n.b, fo2.d * n2 / ge.C * n.b, 4 * n2 * n.b, n2 * n.b);
                        continue block10;
                    }
                    case 3: {
                        l2.a.fillRect((fo2.c * n2 / ge.C - 2 * n2) * n.b, fo2.d * n2 / ge.C * n.b, 4 * n2 * n.b, n2 * n.b);
                    }
                }
            }
            return p2;
        }
        catch (Exception exception) {
            s.b("--CreateMiniMap: " + exception.toString());
            return null;
        }
    }

    static {
        f = new t("MiniMap vecNPC_Map");
    }
}

