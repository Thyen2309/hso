/*
 * Decompiled with CFR 0.152.
 */
public class bu
extends bi {
    public byte fJ = (byte)-1;
    public byte fK = 0;
    public x fL;
    public int fM;
    public fe fN;
    public int[] fO = new int[]{0, 30, 60, 90, 120, 150, 180, 210, 240, 270, 300, 330};
    public long fP = 0L;

    public bu(int n2, int n3, int n4, String string, int n5, int n6, int n7, int n8) {
        this.cQ = 1;
        this.dG = n4;
        this.cP = n2;
        this.y = n3;
        this.D = n5;
        this.E = n6;
        this.bg = n5;
        this.bh = n6;
        this.cX = string;
        this.bE = n7;
        this.bD = n7;
        this.bM = (short)n8;
        this.O = 1;
        this.dc = 0;
        this.T = 5;
        this.bm = -1;
        this.bl = -1;
        this.bq = 3;
        this.fN = new fe(1);
        this.fM = 120;
        this.A = 60;
        this.x = fa.d(50, 70);
        this.B = 50;
        this.bx = 0;
        this.by = -2;
        this.dw = s.a();
        if (this.y == 110) {
            this.fJ = (byte)52;
            this.fM = 120;
            this.fL = new x(this.fJ, n5, n6, 0, 0, 1, 0);
        }
    }

    public void a(int n2, int n3, short s2) {
        this.fJ = (byte)n2;
        this.fL = new x(this.fJ, this.bg, this.bh, 0, 0, 1, 0);
        this.fM = n3;
        this.bM = s2;
    }

    public void a(long l2) {
        this.fP = l2;
    }

    public boolean w() {
        return true;
    }

    public void a(int n2) {
        this.bM = (byte)n2;
        if (this.y == 110) {
            if (this.bM == 1) {
                this.fJ = (byte)52;
                this.fM = 120;
            }
            if (this.bM == 2) {
                this.fJ = (byte)53;
                this.fM = 130;
            } else if (this.bM == 3) {
                this.fJ = (byte)54;
                this.fM = 140;
            } else if (this.bM == 4) {
                this.fJ = (byte)55;
                this.fM = 150;
            }
            this.fL = new x(this.fJ, this.bg, this.bh, 0, 0, 1, 0);
        }
    }

    public void b(byte by2) {
        this.fJ = by2;
    }

    public void b() {
    }

    public void h() {
        long l2;
        long l3;
        super.h();
        if (!this.du && (l3 = (l2 = s.a()) - this.dw) >= 5000L) {
            this.dw = l2;
            gr.a().c((short)this.cP);
        }
        this.i();
        this.b();
        this.fK = (byte)(this.fK + 1);
        if (this.fK > 10) {
            this.fK = 0;
        }
        if (this.fL != null) {
            this.fL.d();
        }
        boolean bl2 = false;
        if (this.dm != null) {
            if (cy.g.dm != null && this.dm.b == cy.g.dm.b) {
                bl2 = true;
            }
        } else if (this.aa.equals(cy.g.cX)) {
            bl2 = true;
        }
        if (bl2) {
            this.by = 10;
            for (int i2 = 0; i2 < this.fO.length; ++i2) {
                int n2 = i2;
                this.fO[n2] = this.fO[n2] + 1;
                if (this.fO[i2] < 360) continue;
                this.fO[i2] = 0;
            }
        }
    }

    public void b(n n2) {
        if (this.fL != null) {
            this.fL.b(n2);
        }
        boolean bl2 = false;
        if (this.dm != null) {
            if (cy.g.dm != null && this.dm.b == cy.g.dm.b) {
                bl2 = true;
            }
        } else if (this.aa.equals(cy.g.cX)) {
            bl2 = true;
        }
        if (bl2) {
            this.b(n2, this.bg - 1, this.bh - this.by - this.br + this.bt - this.bm - 20, 2);
            String string = "";
            long l2 = this.fP - s.a();
            string = ge.b(l2);
            if (!string.equals("")) {
                m.y.a(n2, string, this.bg, this.bh - this.by - this.br + this.bt - this.bm - 40, 3, false);
            }
            m.y.a(n2, fr.ai + this.bM, this.bg, this.bh - this.by - this.br + this.bt - this.bm - 55, 3, false);
            for (int i2 = 0; i2 < this.fO.length; ++i2) {
                if (this.fN == null) continue;
                this.fN.c(this.fK / 2 % this.fN.c, fa.b(this.fO[i2]) * this.fM / 1024 + this.bg + 2, fa.a(this.fO[i2]) * this.fM / 1024 + this.bh, 0, 3, n2);
            }
        }
    }

    public void U() {
    }

    public void aa() {
    }

    public void Y() {
    }

    public void Z() {
    }
}

