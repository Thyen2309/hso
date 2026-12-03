/*
 * Decompiled with CFR 0.152.
 */
public class dc
extends df {
    public boolean a = false;
    public boolean b = false;
    public boolean c = false;
    public static boolean d = false;
    long e;
    long f;
    public byte[] g;
    public byte[] h;
    public byte[] i;
    public static byte[] j = new byte[]{2, 0, 3, 2, 3, 2, 6, 2, 2, 2, 6, 5, 5, 5, 6, 4, 4, 3, 6, 8, 8, 8, 8, 8, 8, 4, 4, 4, 6, 3, 3, 3, 6, 1, 1, 1, 5, 5, 5, 5, 5, 5, 8, 8, 8, 8, 5, 6, 5, 5, 5, 2, 5, 0};

    public void a() {
        s.c();
        super.a();
        this.e = er.au;
        er.H.a();
        dh.af = 0;
    }

    public void b(n n2) {
        n2.a(0);
        n2.c(0, 0, er.ae, er.af, false);
        if (dd.t != null) {
            n2.a(dd.t, er.ag, er.ah - 16, 3, false);
            n2.a(ez.hi, 0, er.at % 12 * 16, 16, 16, 0, er.ag, er.ah + p.b(dd.t.a) / 2 - 9, 3, false);
            if (this.f > 0L) {
                m.x.a(n2, this.f + "", er.ag, er.ah + p.b(dd.t.a) / 2 - 15, 2, false);
            }
        }
    }

    public void h() {
        if ((er.au - this.e) / 1000L > 180L && er.x != null) {
            er.b(fr.cO, new eo(fr.co, 0));
            if (cy.g != null) {
                cy.g.ad();
            }
        } else if (er.x == null) {
            // empty if block
        }
        if (d && this.a && bm.f && (gj.a.a() <= 5 || (er.au - this.e) / 1000L > 45L)) {
            if (cy.s.c_(0, -5)) {
                er.h = new dk();
                er.h.g();
                er.h.a();
            } else {
                cy.g.m();
                cy.g.dl = null;
                cy.g.ad();
                er.e.a();
                er.e.f();
                if (bm.h.length() > 0 && bm.g) {
                    bm.g = false;
                    er.b(fr.dr + "\n" + bm.h, fr.dq);
                }
                er.ao = er.af / 4 * 3;
                dh.l();
                if (this.b) {
                    cy.a(58, cy.g.cP, cy.g.cQ, cy.g.cP, cy.g.cQ, 0, cy.g.bD);
                    cy.g.bV = true;
                }
                if (er.u.m == 0 && cy.s.c_(5, 8) && (er.L || a.a)) {
                    cy.s.d();
                    cy.s.e();
                }
            }
            if (this.c) {
                cy.s.e();
                this.c = false;
            }
            di.k = true;
            gr.a().c();
            gr.a().i((byte)59);
            aa.a.b();
            this.b();
        }
        boolean bl2 = false;
        if (er.R - s.a() > 0L) {
            this.f = (er.R - s.a()) / 1000L;
        }
        if (er.R - s.a() <= 0L && er.R > 0L) {
            bl2 = true;
        }
        if (bl2) {
            this.f = 0L;
            er.R = 0L;
            er.d.a(er.P);
            di.l = true;
            di.m = true;
        }
        if (er.V > 0L && (s.a() - er.V) / 1000L > 15L) {
            er.V = 0L;
            er.a(fr.U, new eo(fr.ac, 16));
        }
    }

    private void b() {
        r.f();
        if (er.u.m >= j.length - 1 || j[er.u.m] < 0) {
            r.a(0, r.c, true);
        } else {
            r.a((int)j[er.u.m], r.c, true);
        }
    }

    public static void a(gm gm2) {
        try {
            int n2 = gm2.b().readByte();
            for (int i2 = 0; i2 < n2; ++i2) {
                String string = gm2.b().readUTF();
                String string2 = gm2.b().readUTF();
                byte by2 = gm2.b().readByte();
                byte by3 = gm2.b().readByte();
                short s2 = gm2.b().readShort();
                short s3 = gm2.b().readShort();
                byte by4 = gm2.b().readByte();
                byte by5 = gm2.b().readByte();
                byte by6 = gm2.b().readByte();
                by by7 = new by(string, string2, by2, by3, s2, s3, by4, by5, by6);
                by7.dr = gm2.b().readByte() + 500;
                by7.cZ = gm2.b().readUTF();
                by7.cK = gm2.b().readByte();
                by7.cQ = (byte)2;
                cy.a(by7);
                gh.a(new bz(by2, s2, s3));
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

