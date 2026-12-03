/*
 * Decompiled with CFR 0.152.
 */
import com.silverknight.TemMidlet;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public class gs
extends ez {
    short a;
    byte b;
    public static final byte c = 0;
    public static final byte d = 1;
    public static final byte e = 2;
    public static final byte f = 3;
    public static byte g = (byte)100;
    public static byte h = 0;
    public static byte i = 1;
    public static byte j = (byte)2;
    public static byte k = (byte)3;
    public static byte l = (byte)4;
    public static byte m = (byte)5;
    public static byte n = (byte)6;
    public static byte o = (byte)7;
    public static byte p = (byte)8;
    public static byte q = (byte)9;
    public static byte r = (byte)10;
    public static byte s = (byte)11;
    public static byte t = (byte)12;
    public static byte u = (byte)13;
    public static byte v = (byte)14;
    public static byte w = (byte)15;
    public static byte x = (byte)16;
    public static byte y = (byte)17;
    public static byte z = (byte)18;
    public static byte A = (byte)19;
    public static byte B = (byte)20;
    public static byte C = (byte)21;
    String D = "";
    String E = "";

    public void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                gr.a().a((byte)1, this.E, (byte)0, (short)0, 0);
                er.l();
                break;
            }
            case 1: {
                gr.a().b((byte)2, this.D);
                er.l();
                break;
            }
            case 2: {
                er.l();
                if (n3 < 0) break;
                gr.a().c(this.a, this.b, (byte)n3);
                break;
            }
            case 3: {
                bj.cN = (byte)(bj.cN + 1);
                if (bj.cN >= bj.cM.length - 1) {
                    er.t.a(null, bj.cM[bj.cM.length - 1], n3, (byte)2, false, 2);
                    break;
                }
                t t2 = new t("ReadMessenge menu");
                eo eo2 = new eo(fr.af, 3, n3, (ez)this);
                t2.a(eo2);
                er.t.a(t2, bj.cM[bj.cN], n3, (byte)2, false, 2);
                break;
            }
            case 4: {
                er.t.k();
                gr.a().b((byte)2, (short)0);
                er.a(fr.aQ, new eo(fr.ac, -1));
                break;
            }
            case 20: {
                if (s.h()) {
                    TemMidlet.makePurchase(TemMidlet.google_productIds[n3]);
                    break;
                }
                if (TemMidlet.currentIAPStore == 2) {
                    TemMidlet.makePurchase(TemMidlet.google_productIds[n3]);
                    break;
                }
                if (TemMidlet.currentIAPStore != 1) break;
                if (TemMidlet.isBlockNOKIAStore) {
                    er.a("Comming soon !");
                    break;
                }
                if (TemMidlet.isBlockNOKIAStore) break;
                er.a(fr.aQ, new eo(fr.ac, -1));
                TemMidlet.makePurchase(TemMidlet.productIds[0]);
            }
        }
    }

    public void a(gm gm2) {
        try {
            er.l();
            el.bC = 1;
            el.bD = gm2.b().readByte();
            el.bO = gm2.b().readUTF();
            el.bQ.b();
            short s2 = gm2.b().readShort();
            byte by2 = gm2.b().readByte();
            if (s2 != -1 && by2 == 7) {
                bh bh2 = ax.c(s2);
                if (bh2 != null) {
                    el.bm = bh2;
                } else {
                    el.bm = new bh();
                    el.bm.V = s2;
                    el.bm.u = 7;
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void b(gm gm2) {
        try {
            int n2;
            int n3;
            short s2;
            short s3 = gm2.b().readShort();
            String string = gm2.b().readUTF();
            string = string.toLowerCase();
            int n4 = gm2.b().readInt();
            int n5 = gm2.b().readInt();
            int n6 = gm2.b().readInt();
            int n7 = gm2.b().readInt();
            byte by2 = gm2.b().readByte();
            byte by3 = gm2.b().readByte();
            byte by4 = gm2.b().readByte();
            byte by5 = gm2.b().readByte();
            if (cy.g == null) {
                cy.g = new cm(s3, 0, string.toLowerCase(), 50, 50);
            }
            cy.g.a((int)by2, (int)by4, (int)by5);
            byte by6 = gm2.b().readByte();
            bg[] bgArray = new bg[by6];
            int n8 = 0;
            for (s2 = 0; s2 < cy.g.P.length; ++s2) {
                cy.g.P[s2] = "0";
            }
            for (s2 = 0; s2 < by6; ++s2) {
                bgArray[s2] = es.a.equals("1.1.0") ? new bg(gm2.b().readUnsignedByte(), gm2.b().readUnsignedShort()) : new bg(gm2.b().readUnsignedByte(), gm2.b().readInt());
                if (bgArray[s2].a >= 16 && bgArray[s2].a <= 20) {
                    cy.g.P[bgArray[s2].a - 16] = bh.g(bgArray[s2].b);
                }
                if (bgArray[s2].a < 23 || bgArray[s2].a > 26) continue;
                ++n8;
            }
            if (n8 == 0) {
                cy.g.Q = bgArray;
            } else {
                cy.g.Q = new bg[by6 - n8];
                n8 = 0;
                for (s2 = 0; s2 < bgArray.length; ++s2) {
                    if (bgArray[s2].a >= 23 && bgArray[s2].a <= 26) continue;
                    cy.g.Q[n8] = new bg(bgArray[s2].a, bgArray[s2].b);
                    ++n8;
                }
            }
            cy.g.bM = gm2.b().readShort();
            cy.g.bN = gm2.b().readShort();
            cm.w = gm2.b().readShort();
            cm.x = gm2.b().readShort();
            for (s2 = 0; s2 < cm.y[0].length; ++s2) {
                cm.y[0][s2] = gm2.b().readShort();
            }
            for (s2 = 0; s2 < cm.y[0].length; ++s2) {
                cm.y[1][s2] = gm2.b().readShort();
            }
            cm.N = new int[cm.f];
            for (s2 = 0; s2 < cm.f; ++s2) {
                cm.N[s2] = gm2.b().readByte();
            }
            for (s2 = 0; s2 < cm.f; ++s2) {
                cm.O[s2] = gm2.b().readByte();
            }
            for (s2 = 0; s2 < cm.f; ++s2) {
                n3 = -1;
                boolean bl2 = true;
                if (cm.N[s2] > 0) {
                    if (s2 < 9) {
                        for (n2 = 0; n2 < 3; ++n2) {
                            fx fx2 = cm.z[cm.d][n2];
                            if (fx2 == null) continue;
                            if (n3 == -1) {
                                if (fx2.c != fx.e) continue;
                                n3 = n2;
                                bl2 = false;
                                continue;
                            }
                            if (fx2.c != fx.f || fx2.a != s2) continue;
                            n3 = -1;
                            break;
                        }
                    }
                } else {
                    bl2 = false;
                }
                if (n3 != -1) {
                    cm.z[cm.d][n3].a(s2, fx.f, (byte)0);
                }
                if (bl2) break;
            }
            cy.g.cR = gm2.b().readByte();
            cy.g.cW = gm2.b().readShort();
            cm.A = gm2.b().readByte();
            em.bQ = (byte)(cm.A / 42);
            s2 = gm2.b().readShort();
            if (s2 >= 0) {
                n3 = gm2.b().readInt();
                cy.g.dm = new bc(n3, s2, gm2.b().readUTF(), gm2.b().readByte());
            }
            cy.ah = gm2.b().readUTF();
            cy.ai = gm2.b().readLong();
            gc.c();
            cy.g.cQ = 0;
            cy.g.cX = string.toLowerCase();
            cy.g.cP = s3;
            cy.g.bD = n4;
            if (cy.g.bD > 0 && cy.g.db == 4) {
                cy.g.ad();
                cy.g.fa = 0;
                cy.g.db = 0;
                cy.g.dD.b();
                gr.a().a((short)cy.g.bg, (short)cy.g.bh);
            }
            cy.g.bE = n5;
            cy.g.bH = n5 / 10;
            cy.g.bF = n6;
            cy.g.bG = n7;
            cy.g.bK = by3;
            cy.g.fa = 0;
            if (!cm.k) {
                cx.p.b();
                cx.q.b();
                if (!cy.k.equals(cy.g)) {
                    cy.a(cy.g);
                }
                cy.g.c();
                cm.k = true;
                dy.i.b();
                er.i.a(fr.dg, "", fr.eI, (byte)1, false);
                cm.Z = new short[0];
                bm.a();
                gr.a().i((byte)59);
                dh.t = 0;
                cy.l.b();
                cy.m.b();
                cy.t.at = null;
                cy.t.au = null;
                cy.t.av = null;
                cm.D = 0;
                if (cy.g.bM == 1) {
                    cm.p = (byte)-1;
                }
                gr.a().a((byte)1, (byte)4, (byte[])null);
                gr.a().a((byte)1, (byte)3, (byte[])null);
                TemMidlet.submitPurchase();
            }
            dx.aC = 0;
            n3 = gm2.b().readByte();
            short[] sArray = new short[n3];
            for (n2 = 0; n2 < n3; ++n2) {
                sArray[n2] = -1;
                sArray[n2] = gm2.b().readShort();
            }
            cy.g.eh = sArray;
            er.S = gm2.b().readByte();
            n2 = -1;
            try {
                n2 = gm2.b().readShort();
            }
            catch (Exception exception) {
                n2 = -1;
                exception.printStackTrace();
            }
            cy.g.aT = (short)n2;
            try {
                byte by7 = gm2.b().readByte();
                cy.g.eW = by7 == 1;
            }
            catch (Exception exception) {
                // empty catch block
            }
            int n9 = -1;
            try {
                n9 = gm2.b().readShort();
            }
            catch (Exception exception) {
                n9 = -1;
            }
            cy.g.aU = (short)n9;
            int n10 = -1;
            try {
                n10 = gm2.b().readShort();
            }
            catch (Exception exception) {
                n10 = -1;
            }
            cy.g.aV = (short)n10;
            int n11 = -1;
            try {
                n11 = gm2.b().readShort();
            }
            catch (Exception exception) {
                n11 = -1;
            }
            cy.g.aW = (short)n11;
            int n12 = -1;
            try {
                n12 = gm2.b().readShort();
            }
            catch (Exception exception) {
                n12 = -1;
            }
            cy.g.aX = (short)n12;
            int n13 = -1;
            try {
                n13 = gm2.b().readShort();
            }
            catch (Exception exception) {
                n12 = -1;
            }
            cy.g.aY = (short)n13;
            int n14 = -1;
            try {
                n14 = gm2.b().readShort();
            }
            catch (Exception exception) {
                n14 = -1;
            }
            cy.g.aZ = (short)n14;
            int n15 = -1;
            try {
                n15 = gm2.b().readShort();
            }
            catch (Exception exception) {
                // empty catch block
            }
            cy.g.ba = (short)n15;
            int n16 = -1;
            try {
                n16 = gm2.b().readShort();
            }
            catch (Exception exception) {
                // empty catch block
            }
            cy.g.bb = (short)n16;
            int n17 = -1;
            try {
                n17 = gm2.b().readShort();
            }
            catch (Exception exception) {
                // empty catch block
            }
            cy.g.bc = (short)n17;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    public void c(gm gm2) {
        try {
            while (gm2.b().available() > 0) {
                ce ce2;
                bj bj2;
                byte by2 = gm2.b().readByte();
                short s2 = gm2.b().readShort();
                short s3 = gm2.b().readShort();
                short s4 = gm2.b().readShort();
                short s5 = gm2.b().readShort();
                byte by3 = gm2.b().readByte();
                if (!dc.d) continue;
                if (by3 != 127) {
                    bj2 = bj.a(s3, by2);
                    if (bj2 == null) {
                        if (by2 == 1) {
                            bi.a(s3, (int)s4, (int)s5, (int)s2);
                            gr.a().c(s3);
                            continue;
                        }
                        if (by2 == 0) {
                            ce2 = new ce(s3, by2, "", s4, s5);
                            ce2.dc = fa.g(4);
                            ce2.a((byte[])null);
                            cy.a(ce2);
                            gr.a().a(s3);
                            ce2.cm = er.au;
                            continue;
                        }
                        if (by2 != 2) continue;
                        ce2 = new ce(s3, by2, "", s4, s5);
                        ce2.cL = true;
                        cy.a(ce2);
                        gr.a().b(s3);
                        continue;
                    }
                    if (bj2.dg) {
                        return;
                    }
                    if (bj2 == cy.g) {
                        if (fa.f(cy.g.bg - s4) > 24 || fa.f(cy.g.bh - s5) > 24) {
                            cm.m = true;
                            cm.n = false;
                            cy.g.bn = cy.g.bg;
                            cy.g.bo = cy.g.bh;
                            cy.g.cG = s4;
                            cy.g.cH = s5;
                            try {
                                cy.g.dl = er.e.a(s4 / ge.C, s5 / ge.C, cy.g.bg / ge.C, cy.g.bh / ge.C, 20);
                            }
                            catch (Exception exception) {
                                bj2.bg = s4;
                                bj2.bh = s5;
                                cy.g.dl = null;
                                cm.m = false;
                                cm.n = true;
                            }
                        }
                        if (cy.g.dl != null && cy.g.dl.length < 20) continue;
                        bj2.bg = s4;
                        bj2.bh = s5;
                        cy.g.dl = null;
                        cm.m = false;
                        cm.n = true;
                        continue;
                    }
                    if (bj2.cQ == 1) {
                        bj2.bn = s4;
                        bj2.bo = s5;
                        bj2.ef = true;
                        if (by3 == 126) {
                            if (bj2.et != 1) {
                                cy.a(54, bj2.bg, bj2.bh - 20);
                            }
                            bj2.bg = bj2.bn;
                            bj2.bh = bj2.bo;
                            bj2.ef = false;
                            bj2.et = (byte)-1;
                            continue;
                        }
                        if (by3 != 125) continue;
                        bj2.et = 0;
                        continue;
                    }
                    if (bj2.db == 2 || bj2.db == 4 || bj2.cV != -1) continue;
                    bj2.bn = s4;
                    bj2.bo = s5;
                    bj2.bO = 0;
                    if (cm.S == null) continue;
                    cm.S.a(bj2.cX, s4, s5, bj2.bD, bj2.bE);
                    continue;
                }
                if (by3 != 127) continue;
                bj2 = bj.a(s3, by2);
                if (bj2 != null) {
                    if (bj2.dg) {
                        return;
                    }
                    bj2.fh = true;
                    bj2.fi = s4;
                    bj2.fj = s5;
                    continue;
                }
                if (by2 != 0) continue;
                ce2 = new ce(s3, by2, "", s4, s5);
                ce2.dc = fa.g(4);
                ce2.a((byte[])null);
                cy.a(ce2);
                gr.a().a(s3);
                ce2.cm = er.au;
                bj2.fh = true;
                bj2.fi = s4;
                bj2.fj = s5;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void d(gm gm2) {
        try {
            short s2 = gm2.b().readShort();
            String string = gm2.b().readUTF();
            int n2 = gm2.b().readInt();
            int n3 = gm2.b().readInt();
            short s3 = gm2.b().readShort();
            short s4 = gm2.b().readShort();
            short s5 = gm2.b().readShort();
            byte by2 = gm2.b().readByte();
            byte by3 = gm2.b().readByte();
            String string2 = gm2.b().readUTF();
            short s6 = gm2.b().readShort();
            bj bj2 = bj.a(s2, (byte)2);
            if (bj2 == null || bj2.dg) {
                s.a("New npc is null");
                return;
            }
            bj2.cX = string;
            bj2.bg = s4;
            bj2.bh = s5;
            bj2.bn = s4;
            bj2.bo = s5;
            bj2.bM = s3;
            bj2.bE = n2;
            bj2.bD = n3;
            bj2.bH = n2 / 10;
            bj2.dq = s6;
            bj2.cQ = (byte)2;
            if (s6 == -1) {
                int n4;
                short s7;
                short s8;
                byte by4 = gm2.b().readByte();
                byte by5 = gm2.b().readByte();
                byte by6 = gm2.b().readByte();
                bj2.a((int)by4, (int)by5, (int)by6);
                byte[] byArray = new byte[12];
                for (s8 = 0; s8 < byArray.length; ++s8) {
                    byArray[s8] = -1;
                }
                s8 = gm2.b().readByte();
                for (s7 = 0; s7 < s8; ++s7) {
                    byte by7;
                    n4 = gm2.b().readByte();
                    byArray[n4] = by7 = gm2.b().readByte();
                }
                bj2.a(byArray);
                s7 = gm2.b().readShort();
                if (s7 != -1) {
                    n4 = gm2.b().readInt();
                    String string3 = gm2.b().readUTF();
                    byte by8 = gm2.b().readByte();
                    bj2.dm = new bc(n4, s7, string3, by8);
                } else {
                    bj2.dm = null;
                }
            } else {
                byte by9 = gm2.b().readByte();
                short s9 = gm2.b().readShort();
                bj2.ed = by9;
                bj2.dr = s9;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void e(gm gm2) {
        try {
            boolean bl2;
            int n2;
            int n3;
            int n4;
            int n5;
            short s2 = gm2.b().readShort();
            String string = gm2.b().readUTF();
            string = string.toLowerCase();
            short s3 = gm2.b().readShort();
            short s4 = gm2.b().readShort();
            byte by3 = gm2.b().readByte();
            byte by4 = gm2.b().readByte();
            byte by5 = gm2.b().readByte();
            byte by6 = gm2.b().readByte();
            byte by7 = gm2.b().readByte();
            short s5 = gm2.b().readShort();
            int n6 = gm2.b().readInt();
            int n7 = gm2.b().readInt();
            byte by8 = gm2.b().readByte();
            short s6 = gm2.b().readShort();
            bj bj2 = bj.a(s2, (byte)0);
            if (bj2 == null || bj2.dg) {
                return;
            }
            if (by4 == -126 && string.endsWith(",")) {
                bj2.dk = true;
                string = string.substring(0, string.length() - 1);
            }
            bj2.cX = string;
            bj2.bn = s3;
            bj2.bo = s4;
            bj2.bK = by3;
            bj2.fa = 0;
            bj2.bM = s5;
            bj2.bE = n7;
            bj2.bD = n6;
            bj2.cR = by8;
            bj2.bH = n7 / 10;
            bj2.cW = s6;
            bj2.es = by4;
            if (bj2.ak()) {
                bj2.cY = bj2.cX;
                bj2.cZ = fr.cf;
                gh.a(new bz(bj2.es, s3, s4));
            }
            if (by4 == -126) {
                bj2.cU = 1;
            }
            bj2.a((int)by5, (int)by6, (int)by7);
            if (cm.S != null) {
                cm.S.a(bj2);
            }
            if (bj2.bD <= 0) {
                bj2.bD = 0;
                bj2.bF = 0;
                bj2.ad();
                bj2.db = 4;
                bj2.be = er.au;
            }
            byte[] byArray = new byte[12];
            short[][] sArrayArray = new short[12][];
            for (n5 = 0; n5 < sArrayArray.length; ++n5) {
                sArrayArray[n5] = new short[3];
            }
            for (n5 = 0; n5 < sArrayArray.length; ++n5) {
                for (n4 = 0; n4 < sArrayArray[n5].length; ++n4) {
                    sArrayArray[n5][n4] = -1;
                }
            }
            for (n5 = 0; n5 < byArray.length; ++n5) {
                byArray[n5] = -1;
            }
            n5 = gm2.b().readByte();
            bj2.ay();
            for (n4 = 0; n4 < n5; ++n4) {
                int bj3;
                n3 = gm2.b().readByte();
                byArray[n3] = n2 = gm2.b().readByte();
                int by2 = gm2.b().readByte();
                for (bj3 = 0; bj3 < by2; ++bj3) {
                    sArrayArray[n3][bj3] = gm2.b().readShort();
                }
                bj3 = gm2.b().readShort();
                if (bj3 == -1) continue;
                if (n3 == 0) {
                    bj2.g(1, bj3);
                    continue;
                }
                if (n3 == 2) {
                    bj2.g(0, bj3);
                    continue;
                }
                if (n3 != 1) continue;
                bj2.g(2, bj3);
            }
            bj2.a(byArray);
            bj2.a(sArrayArray);
            n4 = gm2.b().readShort();
            if (n4 >= 0) {
                n3 = gm2.b().readInt();
                bj2.dm = new bc(n3, (short)n4, gm2.b().readUTF(), gm2.b().readByte());
            } else {
                bj2.dm = null;
            }
            n3 = gm2.b().readByte();
            if (n3 >= 0) {
                ch bl22;
                n2 = gm2.b().readByte();
                byte sArray = gm2.b().readByte();
                bj bj3 = cy.b(bj2);
                if (bj3 != null) {
                    cy.k.d(bj3);
                }
                if ((bl22 = ch.a(bj2, (short)n3, sArray, (byte)n2)) != null) {
                    cy.a(bl22);
                }
            }
            n2 = gm2.b().readByte();
            short[] sArray = new short[n2];
            for (int exception = 0; exception < n2; ++exception) {
                sArray[exception] = -1;
                sArray[exception] = gm2.b().readShort();
            }
            bj2.eh = sArray;
            try {
                bj2.bP = gm2.b().readShort();
            }
            catch (Exception by9) {
                // empty catch block
            }
            byte by2 = gm2.b().readByte();
            bj2.ca = bl2 = gm2.b().readBoolean();
            bj2.fn = by2;
            byte by9 = gm2.b().readByte();
            byte by10 = gm2.b().readByte();
            bj2.ex = by9;
            bj2.ey = by10;
            int n8 = -1;
            try {
                n8 = gm2.b().readShort();
            }
            catch (Exception by12) {
                n8 = -1;
            }
            bj2.aT = (short)n8;
            try {
                byte exception = gm2.b().readByte();
                bj2.eW = exception == 1;
            }
            catch (Exception n10) {
                // empty catch block
            }
            int n9 = -1;
            try {
                n9 = gm2.b().readShort();
            }
            catch (Exception n11) {
                n9 = -1;
            }
            bj2.aU = (short)n9;
            int n10 = -1;
            try {
                n10 = gm2.b().readShort();
            }
            catch (Exception n12) {
                n10 = -1;
            }
            bj2.aV = (short)n10;
            int n11 = -1;
            try {
                n11 = gm2.b().readShort();
            }
            catch (Exception n13) {
                n11 = -1;
            }
            bj2.aW = (short)n11;
            int n12 = -1;
            try {
                n12 = gm2.b().readShort();
            }
            catch (Exception n14) {
                n12 = -1;
            }
            bj2.aX = (short)n12;
            int n13 = -1;
            try {
                n13 = gm2.b().readShort();
            }
            catch (Exception n15) {
                n13 = -1;
            }
            bj2.aY = (short)n13;
            int n14 = -1;
            try {
                n14 = gm2.b().readShort();
            }
            catch (Exception n16) {
                n14 = -1;
            }
            bj2.aZ = (short)n14;
            int n15 = -1;
            try {
                n15 = gm2.b().readShort();
            }
            catch (Exception n17) {
                // empty catch block
            }
            bj2.ba = (short)n15;
            int n16 = -1;
            try {
                n16 = gm2.b().readShort();
            }
            catch (Exception n18) {
                // empty catch block
            }
            bj2.bb = (short)n16;
            int n17 = -1;
            try {
                n17 = gm2.b().readShort();
            }
            catch (Exception exception) {
                // empty catch block
            }
            bj2.bc = (short)n17;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void f(gm gm2) {
        try {
            String string;
            int n2;
            short s2;
            short s3 = gm2.b().readShort();
            int n3 = gm2.b().readUnsignedByte();
            short s4 = gm2.b().readShort();
            short s5 = gm2.b().readShort();
            int n4 = gm2.b().readInt();
            int n5 = gm2.b().readInt();
            byte by2 = gm2.b().readByte();
            int n6 = gm2.b().readInt();
            bi bi2 = (bi)bj.a(s3, (byte)1);
            if (bi2 == null || bi2.dg) {
                return;
            }
            bi2.bM = (short)n3;
            bi2.bn = s4;
            bi2.bo = s5;
            bi2.bD = n4;
            bi2.bE = n5;
            bi2.du = true;
            bi2.a(n3);
            bi2.ec = n6;
            if (n6 == -2) {
                bi2.cT = 1;
            }
            if (n6 == -3) {
                String string2 = gm2.b().readUTF();
                bi2.cT = (byte)2;
                bj.dO.b();
                bj.dP = "";
                cy.i = bi2;
                er.c(fr.et);
            }
            if (n6 == -4) {
                bi2.cT = (byte)3;
                bi2.F = gm2.b().readShort();
                bi2.G = gm2.b().readShort();
            }
            if (n6 == -5) {
                bi2.cT = (byte)4;
                bi2.F = gm2.b().readShort();
                bi2.G = gm2.b().readShort();
            }
            if ((s2 = gm2.b().readShort()) >= 0) {
                n2 = gm2.b().readInt();
                bi2.dm = new bc(n2, s2, gm2.b().readUTF(), gm2.b().readByte());
            } else {
                bi2.dm = null;
            }
            bi2.dN = new gb(by2);
            if (bi2.bD <= 0) {
                bi2.bD = 0;
                bi2.bF = 0;
                if (bi2.db != 4) {
                    bj.a(bi2, cy.g.cP, fa.g(3));
                }
            }
            if (bi2.dG == 7) {
                gh.a(bi2.cP, (byte)1);
                bi2.cX = gm2.b().readUTF();
            }
            n2 = gm2.b().readByte();
            byte by3 = gm2.b().readByte();
            byte by4 = gm2.b().readByte();
            bi2.eg = n2 == 1;
            bi2.bq = by3;
            bi2.dc = by4;
            bi2.aa = string = gm2.b().readUTF();
            if (!string.equals("") || bi2.az()) {
                bi2.d(by3);
            }
            long l2 = gm2.b().readLong();
            bi2.cO = gm2.b().readByte();
            bi2.a(l2);
            aa.a(bi2);
        }
        catch (Exception exception) {
            s.b("loi cho nay ne monsterinfo " + exception.toString());
            exception.printStackTrace();
        }
    }

    public void g(gm gm2) {
        try {
            bj bj2;
            short s2 = gm2.b().readShort();
            if (s2 == cy.g.cP) {
                return;
            }
            bj bj3 = bj.a(s2, (byte)0);
            if (bj3 != null && !bj3.dg) {
                bj2 = (ch)bj.a(bj3.cP, (byte)9);
                if (bj2 != null) {
                    cy.a(35, bj2.bg, bj2.bh - 20);
                    bj2.dj = true;
                }
                cy.a(35, bj3.bg, bj3.bh - 20);
                bj3.dj = true;
            }
            if ((bj2 = bj.a(s2, (byte)1)) != null && !bj2.dg) {
                cy.a(35, bj2.bg, bj2.bh - 20);
                bj2.dj = true;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void h(gm gm2) {
        block24: {
            boolean bl2 = false;
            try {
                short s2;
                er.e.av = 0;
                er.e.ay = false;
                cy.t.a = (short)-1;
                cy.t.b = (short)-1;
                dc.d = false;
                if (cm.p > -1) {
                    cm.aK();
                }
                if (er.b != er.f) {
                    er.f.a();
                }
                cy.r();
                cy.t();
                er.u.m = gm2.b().readShort();
                er.g.a(er.u.m);
                cy.t.a(er.u.m, s.a(), 30);
                cy.g.bg = gm2.b().readShort() * 24;
                cy.g.bh = gm2.b().readShort() * 24;
                cy.g.cD = cy.g.bg;
                cy.g.cE = cy.g.bh;
                cy.g.m();
                cy.g.dl = null;
                cy.g.ad();
                if (cy.h != null) {
                    cy.h.bg = cy.g.bg;
                    cy.h.bh = cy.g.bh;
                    cy.h.aG();
                }
                er.u.n = gm2.b().readShort();
                er.u.B = gm2.b().readUTF();
                short s3 = gm2.b().readShort();
                byte[] byArray = null;
                if (s3 > 0) {
                    byArray = new byte[s3];
                    gm2.b().read(byArray);
                }
                er.u.b(byArray);
                byte by2 = gm2.b().readByte();
                if (by2 >= 0) {
                    s2 = gm2.b().readShort();
                    er.G = new ey();
                    er.G.a(by2, s2);
                } else {
                    er.G = null;
                }
                s2 = gm2.b().readShort();
                er.f.g = null;
                if (s2 > 0) {
                    er.f.g = new byte[s2];
                    gm2.b().read(er.f.g);
                    er.u.c(er.f.g);
                }
                cy.g.ev = false;
                if (er.u.m == 19) {
                    cy.t.bj = new x(50, 1080, 96, 0, 0, 1, 0);
                } else if (er.u.m == 67) {
                    cy.t.bj = new x(50, 360, 672, 0, 0, 1, 0);
                }
                bl2 = true;
                ge.j.b();
                int n2 = gm2.b().readByte();
                for (int i2 = 0; i2 < n2; ++i2) {
                    fo fo2 = new fo();
                    fo2.c = gm2.b().readShort();
                    fo2.d = gm2.b().readShort();
                    fo2.v = gm2.b().readUTF();
                    int n3 = 100;
                    if (fo2.c < n3) {
                        fo2.o = 0;
                        fo2.m = fo2.c - 8;
                        fo2.n = fo2.d - 18;
                        fo2.p = 0;
                        fo2.k = -1;
                    } else if (fo2.c > er.u.o * ge.C - n3) {
                        fo2.o = 1;
                        fo2.p = 1;
                        fo2.m = fo2.c + 8;
                        fo2.n = fo2.d - 18;
                        fo2.k = 1;
                    } else if (fo2.d < er.u.o * ge.C / 2) {
                        fo2.d -= 10;
                        fo2.o = 2;
                        fo2.p = 2;
                        fo2.m = fo2.c;
                        fo2.n = fo2.d + 10;
                        fo2.l = -1;
                    } else {
                        fo2.o = 3;
                        fo2.p = 2;
                        fo2.m = fo2.c;
                        fo2.n = fo2.d - 20;
                        fo2.l = 1;
                    }
                    ge.j.a(fo2);
                }
                try {
                    er.v.a();
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
                byte by3 = gm2.b().readByte();
                ge.L = gm2.b().readByte();
                er.l();
                er.o();
                er.f.b = false;
                if (by3 == 1) {
                    er.f.b = true;
                }
                cy.al = (ge.N = gm2.b().readByte()) == 3;
                dc.d = true;
                er.R = 0L;
                er.V = 0L;
                try {
                    cy.ar = gm2.b().readBoolean();
                    cy.aq = gm2.b().readBoolean();
                }
                catch (Exception exception) {
                    cy.aq = false;
                    cy.ar = false;
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
                if (!bl2) break block24;
                dc.d = true;
            }
        }
    }

    public void i(gm gm2) {
        try {
            this.a(gm2, (byte)0, (byte)1);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void j(gm gm2) {
        block30: {
            bj bj2 = null;
            try {
                byte by2;
                byte by3;
                short s2;
                short s4;
                short s5;
                byte by6;
                int n2;
                int n3;
                int n4;
                short s6 = gm2.b().readShort();
                bj2 = bj.a(s6, (byte)0);
                if (bj2 == null || bj2.dg) {
                    return;
                }
                int n5 = gm2.b().readByte();
                byte[] byArray = new byte[n5];
                for (n4 = 0; n4 < byArray.length; ++n4) {
                    byArray[n4] = -1;
                }
                if (bj2 == cy.g) {
                    ax.ah.a();
                    if (cy.h != null) {
                        cy.k.d(cy.h);
                    }
                    for (n4 = 0; n4 < bj2.fy.length; ++n4) {
                        bj2.fy[n4] = -1;
                    }
                }
                n4 = 0;
                bj2.ay();
                for (n3 = 0; n3 < n5; ++n3) {
                    n2 = gm2.b().readByte();
                    if (n2 > -1) {
                        int n6;
                        byte by4;
                        String string = gm2.b().readUTF();
                        by6 = gm2.b().readByte();
                        byte by7 = gm2.b().readByte();
                        s5 = gm2.b().readShort();
                        s4 = gm2.b().readByte();
                        byte by5 = gm2.b().readByte();
                        s2 = gm2.b().readShort();
                        by3 = gm2.b().readByte();
                        byArray[n3] = s4;
                        by2 = gm2.b().readByte();
                        bg[] by10 = new bg[by2];
                        for (by4 = 0; by4 < by2; ++by4) {
                            n6 = gm2.b().readUnsignedByte();
                            int bg3 = gm2.b().readInt();
                            by10[by4] = new bg(n6, bg3);
                            if (n2 != 8 || n6 != 67) continue;
                            n4 = 1;
                        }
                        by4 = gm2.b().readByte();
                        bh bh2 = bh.a(n2, string, s5, by5, by3, by6, 3, by10, by7, false, (short)-1, 0L, s2, (byte)0, (byte)0, 0, (byte)0, by4);
                        if (bj2 == cy.g) {
                            ax.ah.a("" + n2, bh2);
                            if (bh2.M.a() > 0) {
                                for (n6 = 0; n6 < bh2.M.a(); ++n6) {
                                    fg bg4 = (fg)bh2.M.a(n6);
                                    if (bg4.a >= 23 && bg4.a <= 27) {
                                        bj2.fy[n6] = 0;
                                        continue;
                                    }
                                    if (bg4.a >= 28 && bg4.a <= 32) {
                                        bj2.fy[n6] = 1;
                                        continue;
                                    }
                                    if (bg4.a != -1) continue;
                                    bj2.fy[n6] = -1;
                                }
                            }
                        }
                        if (by7 == 1) {
                            for (n6 = 0; n6 < by10.length; ++n6) {
                                bg s7 = by10[n6];
                                if (s7.a != 71) continue;
                                bj2.g(2, s7.b);
                            }
                        }
                        if (by7 == 0) {
                            for (n6 = 0; n6 < by10.length; ++n6) {
                                bg bg2 = by10[n6];
                                if (bg2.a != 71) continue;
                                bj2.g(1, bg2.b);
                            }
                        }
                        if (by7 != 2) continue;
                        for (n6 = 0; n6 < by10.length; ++n6) {
                            bg bg3 = by10[n6];
                            if (bg3.a != 71) continue;
                            bj2.g(0, bg3.b);
                        }
                        continue;
                    }
                    byArray[n3] = -1;
                }
                bj2.ca = n4;
                n3 = 9;
                n2 = 14;
                byte by8 = gm2.b().readByte();
                s.a("petId=" + by8);
                byte by9 = 0;
                by6 = 6;
                if (by8 > -1) {
                    int n7;
                    int n8;
                    String string = gm2.b().readUTF();
                    s5 = gm2.b().readByte();
                    s4 = gm2.b().readShort();
                    short s3 = gm2.b().readShort();
                    s2 = gm2.b().readByte();
                    by9 = by3 = gm2.b().readByte();
                    by6 = by2 = gm2.b().readByte();
                    byte by5 = gm2.b().readByte();
                    int n9 = gm2.b().readInt();
                    short s7 = gm2.b().readShort();
                    short s8 = gm2.b().readShort();
                    short s9 = gm2.b().readShort();
                    short s10 = gm2.b().readShort();
                    short s11 = gm2.b().readShort();
                    short s12 = gm2.b().readShort();
                    short s13 = gm2.b().readShort();
                    int n10 = gm2.b().readByte();
                    bg[] bgArray = new bg[n10];
                    for (int i2 = 0; i2 < n10; ++i2) {
                        n8 = gm2.b().readUnsignedByte();
                        n7 = gm2.b().readInt();
                        int n11 = gm2.b().readInt();
                        bgArray[i2] = new bg(n8, n7, n11);
                    }
                    cj cj2 = new cj(by8, string, s2, by5, s5, n3, bgArray, n2, s4, s2, by2, by3);
                    cj2.a(n9, s7, s9, s10, s11, s12, s8, s13, s3);
                    n8 = gm2.b().readByte();
                    if (n8 == 1) {
                        n7 = gm2.b().readInt();
                        String string2 = gm2.b().readUTF();
                        cj2.a(n7, Long.parseLong(string2));
                    }
                    if (bj2 == cy.g) {
                        ax.ah.a("" + by8, cj2);
                    }
                    byArray[5] = s2;
                    if (er.y != null && er.y.z == 14 && dz.aM == 1) {
                        dz.aL = cj2;
                    }
                }
                bj2.b(byArray);
                if (bj2.equals(cy.g)) {
                    ch ch2 = null;
                    if (cy.g.cu != -1) {
                        ch2 = ch.a(cy.g, (short)cy.g.cu, by6, by9);
                    }
                    if ((cy.h = ch2) != null) {
                        cy.a(cy.h);
                    }
                }
                byte by11 = gm2.b().readByte();
                short[] sArray = new short[by11];
                for (s4 = 0; s4 < by11; ++s4) {
                    sArray[s4] = -1;
                    sArray[s4] = gm2.b().readShort();
                }
                bj2.eh = sArray;
            }
            catch (Exception exception) {
                s.b("loi char wearing");
                s.c(">>>>>>>>>>>> wearing ");
                if (cy.g == null) {
                    return;
                }
                if (bj2 == cy.g) break block30;
                bj2.dg = true;
            }
        }
    }

    public void k(gm gm2) {
        try {
            short s2 = gm2.b().readShort();
            short s3 = gm2.b().readShort();
            bj bj2 = bj.a(s3, (byte)1);
            if (cy.s.c_(1, 2) && s2 == cy.g.cP) {
                ++cy.s.b;
                cy.s.e();
                cm.p = (byte)-1;
            }
            if (bj2 == null || bj2.dg) {
                return;
            }
            if (bj2.bD != 0) {
                bj2.bD = 0;
            }
            bj2.dZ = 100;
            if (bj2.db == 4 || bj2.dH) {
                if (bj2.cT != 0) {
                    bj2.dg = true;
                    if (bj2.cT == 2) {
                        bj.dC = null;
                    }
                }
                bj2.be = er.au;
            } else {
                bj2.bD = 0;
                if (bj2.cT != 0) {
                    bj2.dg = true;
                    if (bj2.cT == 2) {
                        bj.dC = null;
                    }
                } else {
                    bj.a((bi)bj2, s2, fa.g(3));
                }
                if (s2 == cy.g.cP && bj2.ec >= 0) {
                    bl.a(s3);
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void l(gm gm2) {
        try {
            int n2;
            int n3;
            s.a("--- Pet Attack Message --- ");
            byte by2 = gm2.b().readByte();
            short s2 = gm2.b().readShort();
            byte by3 = gm2.b().readByte();
            int n4 = gm2.b().readByte();
            t t2 = new t("ReadMessenge vecObjectBeAttacked");
            for (int i2 = 0; i2 < n4; ++i2) {
                short s3 = gm2.b().readShort();
                n3 = gm2.b().readInt();
                n2 = gm2.b().readInt();
                gb gb2 = new gb(14);
                cd cd2 = new cd(s3, by3, gb2);
                cd2.a(n3, n2);
                bj bj2 = bj.a(s3, by3);
                if (bj2 == null || bj2.dg) continue;
                t2.a(cd2);
            }
            ch ch2 = (ch)bj.a(s2, (byte)9);
            bj bj3 = bj.a(s2, (byte)0);
            n3 = gm2.b().readInt();
            n2 = gm2.b().readInt();
            if (bj3 != null) {
                bj3.bD = n3;
                bj3.bF = n2;
            }
            if (ch2 != null) {
                ch2.Y = t2;
                ch2.b((byte)2);
                ch2.c(by2);
            }
        }
        catch (Exception exception) {
            s.b("loi ham pet attack " + exception.toString());
        }
    }

    public void m(gm gm2) {
        int n2 = -1;
        int n3 = -1;
        try {
            n2 = gm2.b().readByte();
            short s2 = gm2.b().readShort();
            bi bi2 = (bi)bj.a(s2, (byte)1);
            if (bi2 == null || bi2.dg) {
                return;
            }
            boolean bl2 = bi2.c_();
            if (bi2.db == 4) {
                if (bi2.ec < 0) {
                    return;
                }
                bi2.g();
            }
            bi2.ef = false;
            bi2.bj = 0;
            bi2.bk = 0;
            if (n2 == 1) {
                int n4;
                Object object;
                int n5 = gm2.b().readInt();
                byte by2 = gm2.b().readByte();
                n3 = gm2.b().readByte();
                bi2.bD = n5;
                if (n3 <= 0) {
                    return;
                }
                if (bi2.Y != null && bi2.Y.a() > 0) {
                    object = (cd)bi2.Y.a(0);
                    bi2.do = ((cd)object).a;
                    if (bi2.dN == null) {
                        bi2.dN = new gb(14);
                    }
                    if (!bl2) {
                        ((cd)object).h = bi2.dN;
                    }
                    bi2.n();
                    bi2.m();
                }
                object = new t("ReadMessenge vecBe");
                boolean bl3 = false;
                t t2 = new t("ReadMessenge allPlayerDie");
                for (n4 = 0; n4 < n3; ++n4) {
                    short s3 = gm2.b().readShort();
                    int n6 = gm2.b().readInt();
                    int n7 = gm2.b().readInt();
                    byte by3 = gm2.b().readByte();
                    gb gb2 = new gb(by3);
                    cd cd2 = new cd(s3, by2, gb2);
                    cd2.a(n6, n7);
                    int n8 = gm2.b().readByte();
                    cd2.f = new int[n8];
                    cd2.g = new int[n8];
                    for (int i2 = 0; i2 < n8; ++i2) {
                        cd2.f[i2] = gm2.b().readByte();
                        cd2.g[i2] = gm2.b().readInt();
                    }
                    bj bj2 = bj.a(s3, by2);
                    if (bj2 == null || bj2.dg) continue;
                    ((t)object).a(cd2);
                    if (bj2.bD > 0) {
                        bj2.bD = n7;
                    }
                    if (bj2.cP == cy.g.cP) {
                        int n9 = cy.g.bE;
                        int n10 = n7 / n9 * 100;
                        cy.g.a((byte)4, n10 > 20);
                    }
                    if (bj2.bD > 0) continue;
                    bl3 = true;
                    t2.a(bj2);
                }
                bi2.Y = object;
                bi2.bD = n5;
                bi2.ds = true;
                bi2.V = 3000;
                bi2.X = er.au;
                if (bl3 || bi2.cT == 1 || bi2.cT == 2) {
                    cd cd3 = (cd)bi2.Y.a(0);
                    bi2.do = cd3.a;
                    if (bi2.dN == null) {
                        bi2.dN = new gb(14);
                    }
                    if (!bl2) {
                        cd3.h = bi2.dN;
                    }
                    bi2.n();
                    bi2.m();
                }
                for (n4 = 0; n4 < t2.a(); ++n4) {
                    bj bj3 = (bj)t2.a(n4);
                    bj3.ad();
                    bj3.db = 4;
                    bj3.be = er.au;
                    bj3.bi = 0;
                    cy.a(11, bj3.bg, bj3.bh);
                }
            } else if (n2 == 0) {
                if (bi2.Y != null && bi2.Y.a() > 0) {
                    cd cd4 = (cd)bi2.Y.a(0);
                    bi2.do = cd4.a;
                    if (bi2.dN == null) {
                        bi2.dN = new gb(14);
                    }
                    if (!bl2) {
                        cd4.h = bi2.dN;
                    }
                    bi2.n();
                    bi2.m();
                }
                bi2.ds = false;
                bi2.dl = null;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
            s.c(n2 + " istarget");
            s.c(n3 + " size");
        }
    }

    public void n(gm gm2) {
        try {
            short s2 = gm2.b().readShort();
            String string = "" + s2;
            byte[] byArray = new byte[gm2.b().available()];
            gm2.b().read(byArray);
            if (s2 == 9999) {
                bj.dC = p.a(byArray, 0, byArray.length, string);
                return;
            }
            if (cb.n(s2)) {
                gj.a.a(new cs(s2, byArray));
            }
            p p2 = p.a(byArray, 0, byArray.length, string);
            if (s2 >= 13000) {
                ax.ap.a("" + (s2 - 2000), new fj(p2));
            } else if (s2 >= 10700) {
                ax.aw.a("" + (s2 - 10700), new fj(p2));
            } else if (s2 >= 10600) {
                ge.J = p2;
                er.v.a();
            } else if (s2 >= 10500) {
                ge.I = p2;
            } else if (s2 >= 10400) {
                ge.H = p2;
            } else if (s2 >= 10200) {
                ch.gG.a("" + (s2 - 10200), new fj(p2));
            } else if (s2 >= 10000) {
                ax.av.a("" + (s2 - 10000), new fj(p2));
            } else if (s2 >= 9500) {
                ax.au.a("" + (s2 - 9500), new fj(p2));
            } else if (s2 >= 7000) {
                ax.at.a("" + (s2 - 7000), new fj(p2));
            } else if (s2 >= 6000) {
                gc.a.a("" + (s2 - 6000), new fj(p2));
            } else if (s2 >= 5500) {
                ax.as.a("" + (s2 - 5500), new fj(p2));
            } else if (s2 >= 5000) {
                ax.ar.a("" + (s2 - 5000), new fj(p2));
            } else if (s2 >= 4000) {
                ax.aq.a("" + (s2 - 4000), new fj(p2));
            } else if (s2 >= 3000) {
                cy.q.a("" + (s2 - 3000), new fj(p2));
            } else if (s2 >= 2000) {
                ax.ap.a("" + (s2 - 2000), new fj(p2));
            } else if (s2 >= 1000) {
                bi.M.a("" + (s2 - 1000), new fj(p2));
            } else {
                cy.p.a("" + s2, new fj(p2));
            }
        }
        catch (Exception exception) {
            s.b("loi ham load img ");
            exception.printStackTrace();
        }
    }

    public void o(gm gm2) {
        this.a(gm2, ax.ai, (byte)0);
    }

    public static byte a(short s2, int n2) {
        for (int i2 = 0; i2 < ax.ai.a(); ++i2) {
            ax ax2 = (ax)ax.ai.a(i2);
            if (ax2 == null || ax2.u != 7 || ax2.V != s2 || ax2.N < n2) continue;
            return 1;
        }
        return 0;
    }

    public static String b(short s2, int n2) {
        for (int i2 = 0; i2 < ax.ai.a(); ++i2) {
            ax ax2 = (ax)ax.ai.a(i2);
            if (ax2 == null || ax2.u != 7 || ax2.V != s2) continue;
            return ax2.N + "/" + n2;
        }
        return "0/" + n2;
    }

    public void p(gm gm2) {
        try {
            int n2 = 8;
            String string = "";
            boolean bl2 = false;
            String string2 = gm2.b().readUTF();
            byte by2 = gm2.b().readByte();
            em.br = false;
            if (by2 < 0) {
                bj bj2 = bj.a(by2, (byte)2);
                if (bj2 != null && !bj2.dg) {
                    bj2.da = string2;
                }
            } else {
                int n3;
                int n4;
                short s2;
                int n5;
                er.a(fr.aN);
                int n6 = gm2.b().readShort();
                t t2 = new t("ReadMessenge vectorInfoNPC");
                byte by4 = em.aQ;
                byte by5 = em.aQ;
                if (by2 == y) {
                    bl2 = true;
                    by5 = em.bg;
                    for (n5 = 0; n5 < n6; ++n5) {
                        byte by3;
                        byte by6;
                        short s3;
                        s2 = gm2.b().readByte();
                        if (s2 == 3) {
                            byte by7;
                            s3 = gm2.b().readShort();
                            String string3 = gm2.b().readUTF();
                            by6 = gm2.b().readByte();
                            by3 = gm2.b().readByte();
                            short l5 = gm2.b().readShort();
                            byte bh19 = gm2.b().readByte();
                            short lArray = gm2.b().readShort();
                            byte by17 = gm2.b().readByte();
                            n4 = gm2.b().readByte();
                            bg[] n12 = new bg[n4];
                            for (by7 = 0; by7 < n4; ++by7) {
                                int n9 = gm2.b().readUnsignedByte();
                                n3 = gm2.b().readInt();
                                n12[by7] = new bg(n9, n3);
                            }
                            by7 = gm2.b().readByte();
                            bh bh9 = bh.a(s3, string3, l5, bh19, by17, by6, 3, n12, by3, false, s3, 0L, lArray, (byte)0, (byte)0, 0, by7, (byte)0);
                            t2.a(bh9);
                        }
                        if (s2 == 7) {
                            s3 = gm2.b().readShort();
                            short s6 = gm2.b().readShort();
                            by6 = gm2.b().readByte();
                            by3 = gm2.b().readByte();
                            long n10 = gm2.b().readLong();
                            bh bgArray = ax.c(s3);
                            if (bgArray != null) {
                                bh stringArray = bh.b(s3, bgArray.g, bgArray.t, 7, n10, (byte)0, bgArray.h, bgArray.Y, bgArray.B, s6, by6, by3);
                                t2.a(stringArray);
                            } else {
                                bh bh10 = new bh();
                                bh10.V = s3;
                                bh10.N = s6;
                                bh10.y = by6;
                                bh10.z = by3;
                                bh10.q = n10;
                                bh10.Z = 0;
                                bh10.u = 7;
                                ax.d(s3);
                                t2.a(bh10);
                            }
                        }
                        if (s2 != 4) continue;
                        s3 = gm2.b().readShort();
                        short s7 = gm2.b().readShort();
                        long l3 = gm2.b().readLong();
                        fm by19 = fm.b(s3);
                        if (by19 == null) continue;
                        bh bh2 = new bh(by19.a, by19.b, by19.c, by19.p, s7, 4, l3, by19.o, 0, 0, 0);
                        t2.a(bh2);
                    }
                    em.bO = n5 = gm2.b().readShort();
                } else if (by2 == u) {
                    by5 = em.bc;
                    for (n5 = 0; n5 < n6; ++n5) {
                        byte by8;
                        s2 = gm2.b().readShort();
                        String string4 = gm2.b().readUTF();
                        byte by11 = gm2.b().readByte();
                        byte by12 = gm2.b().readByte();
                        short s3 = gm2.b().readShort();
                        long n18 = gm2.b().readLong();
                        short bh20 = gm2.b().readShort();
                        byte i3 = gm2.b().readByte();
                        n4 = gm2.b().readByte();
                        bg[] bgArray = new bg[n4];
                        for (by8 = 0; by8 < n4; ++by8) {
                            int n7 = gm2.b().readUnsignedByte();
                            n3 = gm2.b().readInt();
                            bgArray[by8] = new bg(n7, n3);
                        }
                        by8 = gm2.b().readByte();
                        bh i2 = bh.a(s2, string4, s3, (byte)0, i3, by11, 3, bgArray, by12, false, s2, n18, bh20, (byte)0, (byte)0, 0, by8, (byte)0);
                        t2.a(i2);
                    }
                } else if (by2 == h) {
                    for (n5 = 0; n5 < n6; ++n5) {
                        s2 = gm2.b().readShort();
                        fm fm3 = fm.b(s2);
                        if (fm3 == null) continue;
                        bh bh8 = new bh(fm3.a, fm3.b, fm3.c, fm3.p, 1, 4, fm3.n, fm3.o, fm3.m, 0, 0);
                        t2.a(bh8);
                    }
                } else if (by2 == i || by2 == r || by2 == g) {
                    if (by2 == r) {
                        by5 = em.aY;
                    }
                    for (n5 = 0; n5 < n6; ++n5) {
                        byte by9;
                        s2 = gm2.b().readShort();
                        String string5 = gm2.b().readUTF();
                        byte by15 = gm2.b().readByte();
                        byte by16 = gm2.b().readByte();
                        short ax2 = gm2.b().readShort();
                        long l2 = gm2.b().readLong();
                        short s4 = gm2.b().readShort();
                        byte by10 = gm2.b().readByte();
                        n4 = gm2.b().readByte();
                        bg[] bgArray = new bg[n4];
                        for (by9 = 0; by9 < n4; ++by9) {
                            int n8 = gm2.b().readUnsignedByte();
                            n3 = gm2.b().readInt();
                            bgArray[by9] = new bg(n8, n3);
                        }
                        by9 = gm2.b().readByte();
                        bh bh3 = bh.a(s2, string5, ax2, (byte)0, by10, by15, 3, bgArray, by16, false, s2, l2, s4, (byte)0, (byte)0, 0, by9, (byte)0);
                        if (by2 == g) {
                            bh3.ad = gm2.b().readUTF();
                        }
                        t2.a(bh3);
                    }
                    if (by2 == g) {
                        string = gm2.b().readUTF();
                    }
                } else if (by2 == C) {
                    by5 = em.bk;
                    for (n5 = 0; n5 < n6; ++n5) {
                        s2 = gm2.b().readShort();
                        String string6 = gm2.b().readUTF();
                        byte by18 = gm2.b().readByte();
                        short s10 = gm2.b().readShort();
                        byte ax3 = gm2.b().readByte();
                        int n9 = gm2.b().readUnsignedByte();
                        byte[] byArray = new byte[n9];
                        long[] lArray = new long[n9];
                        String[] stringArray = new String[n9];
                        for (n4 = 0; n4 < n9; ++n4) {
                            byArray[n4] = gm2.b().readByte();
                            lArray[n4] = gm2.b().readLong();
                            stringArray[n4] = gm2.b().readUTF();
                        }
                        n4 = gm2.b().readUnsignedByte();
                        String[] stringArray2 = new String[n4];
                        byte[] byArray2 = new byte[n4];
                        for (int i2 = 0; i2 < n4; ++i2) {
                            stringArray2[i2] = gm2.b().readUTF();
                            byArray2[i2] = gm2.b().readByte();
                        }
                        t2.a(bh.a(s2, string6, by18, s10, ax3, byArray, lArray, stringArray, stringArray2, byArray2));
                    }
                    if (em.a(string2, t2)) {
                        er.l();
                        return;
                    }
                } else if (by2 == j) {
                    by5 = em.aR;
                    for (n5 = 0; n5 < n6; ++n5) {
                        s2 = gm2.b().readShort();
                        String string7 = gm2.b().readUTF();
                        short s11 = gm2.b().readShort();
                        long l6 = gm2.b().readLong();
                        byte by11 = gm2.b().readByte();
                        int n10 = gm2.b().readByte();
                        bg[] bgArray = new bg[n10];
                        for (int i3 = 0; i3 < n10; ++i3) {
                            n4 = gm2.b().readUnsignedByte();
                            int n11 = gm2.b().readInt();
                            bgArray[i3] = new bg(n4, n11);
                        }
                        bh bh4 = bh.a(s2, string7, s11, (byte)0, 6, bgArray, false, s2, l6, by11, (byte)0, (byte)0);
                        t2.a(bh4);
                    }
                } else if (by2 == k) {
                    by4 = em.aS;
                    n2 = 9;
                    if (ax.aj.a() == 0) {
                        gr.a().a((byte)-1, (short)0, (byte)0, (short)0);
                    }
                    t2 = ax.aj;
                } else if (by2 == s) {
                    by4 = em.aZ;
                    n2 = 13;
                    by5 = em.aZ;
                } else if (by2 == l) {
                    n2 = 8;
                    for (n5 = 0; n5 < n6; ++n5) {
                        bh bh11;
                        s2 = gm2.b().readShort();
                        bh bh12 = ax.c(s2);
                        if (bh12 != null) {
                            bh11 = bh.b(s2, bh12.g, bh12.t, 7, bh12.q, bh12.Z, bh12.h, (short)bh12.Y, bh12.B, (short)1, bh12.y, bh12.z);
                            t2.a(bh11);
                            continue;
                        }
                        bh11 = new bh();
                        bh11.V = s2;
                        bh11.u = 7;
                        t2.a(bh11);
                    }
                } else if (by2 == m || by2 == t) {
                    by4 = em.aT;
                    n2 = 10;
                    if (by2 == t) {
                        em.br = true;
                    }
                } else if (by2 == A) {
                    by4 = em.bi;
                    n2 = 10;
                } else if (by2 == B) {
                    by4 = em.bj;
                    n2 = 10;
                } else if (by2 == z) {
                    by4 = em.bh;
                    n2 = 10;
                } else if (by2 == w) {
                    by4 = em.be;
                    n2 = 10;
                } else if (by2 == x) {
                    by4 = em.bf;
                    n2 = 10;
                } else if (by2 == v) {
                    by4 = em.bd;
                    n2 = 10;
                } else if (by2 == n || by2 == o) {
                    n2 = 8;
                    by5 = em.aU;
                    for (n5 = 0; n5 < n6; ++n5) {
                        s2 = 0;
                        if (by2 == o) {
                            s2 = em.by;
                        }
                        bh bh13 = new bh(gm2.b().readShort(), s2);
                        t2.a(bh13);
                    }
                } else if (by2 == p) {
                    n2 = 8;
                    by5 = em.aQ;
                    for (n5 = 0; n5 < n6; ++n5) {
                        s2 = gm2.b().readShort();
                        fm fm4 = fm.b(s2);
                        if (fm4 == null) continue;
                        bh bh14 = new bh(fm4.a, fm4.b, fm4.c, fm4.p, 1, 4, fm4.n, fm4.o, fm4.m, 0, 0);
                        t2.a(bh14);
                    }
                } else if (by2 == q) {
                    by4 = em.aW;
                    n2 = 10;
                }
                t t3 = new t("ReadMessenge vec11");
                if (by2 != n && by2 != o && by2 != p) {
                    em em2 = new em(ax.ai, 0, fr.ek, -1, by4);
                    em2.bP = bl2;
                    t3.a(em2);
                }
                dx dx2 = null;
                if (by2 == m || by2 == t) {
                    dx2 = new el(string2, el.aR);
                    boolean bl3 = dx2.as = by2 == t;
                    if (by2 == t) {
                        em.br = true;
                    }
                    el.bm = null;
                    el.bn = null;
                    el.bo = null;
                    for (int i4 = 0; i4 < el.br.length; ++i4) {
                        ax s13;
                        bh bh15 = ax.c(el.br[i4]);
                        int n13 = 0;
                        if (bh15 != null && (s13 = ax.a(bh15.u, (short)bh15.V)) != null) {
                            n13 = s13.N;
                        }
                        el.bq[i4] = n13;
                    }
                } else if (by2 == v) {
                    dx2 = new el(string2, el.aU);
                    el.bQ.b();
                    el.bm = null;
                    el.bn = null;
                    el.bo = null;
                    for (int i5 = 0; i5 < el.br.length; ++i5) {
                        ax ax6;
                        bh bh16 = ax.c(el.br[i5]);
                        int n14 = 0;
                        if (bh16 != null && (ax6 = ax.a(bh16.u, (short)bh16.V)) != null) {
                            n14 = ax6.N;
                        }
                        el.bq[i5] = n14;
                    }
                } else if (by2 == x) {
                    dx2 = new el(string2, el.aW);
                    el.bQ.b();
                    el.bm = null;
                    el.bn = null;
                    el.bo = null;
                    for (int i6 = 0; i6 < el.br.length; ++i6) {
                        ax ax7;
                        bh bh17 = ax.c(el.br[i6]);
                        int n15 = 0;
                        if (bh17 != null && (ax7 = ax.a(bh17.u, (short)bh17.V)) != null) {
                            n15 = ax7.N;
                        }
                        el.bq[i6] = n15;
                    }
                } else if (by2 == A) {
                    int n16;
                    dx2 = new el(string2, el.aX);
                    dx2.av = true;
                    el.bQ.b();
                    el.bm = null;
                    el.bn = null;
                    el.bo = null;
                    for (n16 = 0; n16 < el.br.length; ++n16) {
                        ax ax8;
                        bh bh18 = ax.c(el.br[n16]);
                        int n17 = 0;
                        if (bh18 != null && (ax8 = ax.a(bh18.u, (short)bh18.V)) != null) {
                            n17 = ax8.N;
                        }
                        el.bq[n16] = n17;
                    }
                    n16 = gm2.b().readByte();
                    el.bQ.b();
                    for (int i7 = 0; i7 < n16; ++i7) {
                        short s12 = gm2.b().readShort();
                        short s5 = gm2.b().readShort();
                        int n12 = 7;
                        if (s12 == -1 || n12 != 7) continue;
                        el.bc[i7] = gs.a(s12, s5);
                        el.bb[i7] = gs.b(s12, s5);
                        bh bh5 = ax.c(s12);
                        if (bh5 != null) {
                            el.bQ.a(bh5);
                        }
                        if (bh5 != null) continue;
                        bh bh6 = new bh();
                        bh6.V = s12;
                        bh6.u = 7;
                        el.bQ.a(bh6);
                    }
                } else if (by2 == B) {
                    dx2 = new el(string2, el.aX);
                    dx2.aw = true;
                    el.bQ.b();
                    el.bm = null;
                    el.bn = null;
                    el.bo = null;
                    for (int i8 = 0; i8 < el.br.length; ++i8) {
                        ax ax2;
                        bh bh21 = ax.c(el.br[i8]);
                        int n19 = 0;
                        if (bh21 != null && (ax2 = ax.a(bh21.u, (short)bh21.V)) != null) {
                            n19 = ax2.N;
                        }
                        el.bq[i8] = n19;
                    }
                } else if (by2 == z) {
                    dx2 = new el(string2, el.aX);
                    el.bQ.b();
                    el.bm = null;
                    el.bn = null;
                    el.bo = null;
                    for (int i9 = 0; i9 < el.br.length; ++i9) {
                        ax ax3;
                        bh bh22 = ax.c(el.br[i9]);
                        int n20 = 0;
                        if (bh22 != null && (ax3 = ax.a(bh22.u, (short)bh22.V)) != null) {
                            n20 = ax3.N;
                        }
                        el.bq[i9] = n20;
                    }
                } else if (by2 == w) {
                    dx2 = new el(string2, el.aV);
                    el.bQ.b();
                    el.bm = null;
                    el.bn = null;
                    el.bo = null;
                    for (int i10 = 0; i10 < el.br.length; ++i10) {
                        ax ax4;
                        bh bh23 = ax.c(el.br[i10]);
                        int n21 = 0;
                        if (bh23 != null && (ax4 = ax.a(bh23.u, (short)bh23.V)) != null) {
                            n21 = ax4.N;
                        }
                        el.bq[i10] = n21;
                    }
                } else if (by2 == q) {
                    dx2 = new el(string2, el.aS);
                    el.bm = null;
                    el.bn = null;
                    el.bo = null;
                } else {
                    dx2 = new em(t2, (byte)n2, string2, by2, by5);
                    if (by2 == g) {
                        dx2.a(string);
                    }
                }
                t3.a(dx2);
                er.C = new dm();
                er.C.a = by2 != n && by2 != o && by2 != p ? 1 : 0;
                er.C.a(t3);
                er.C.a(cy.b());
                er.l();
                if (by2 == m || by2 == q || by2 == t) {
                    dx2.b();
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void q(gm gm2) {
        try {
            int n2;
            int exception;
            int by2;
            byte by4;
            int n4;
            short s2;
            int n5;
            int n6 = gm2.b().readShort();
            for (n5 = 0; n5 < n6; ++n5) {
                s2 = gm2.b().readShort();
                n4 = gm2.b().readShort();
                long l2 = gm2.b().readLong();
                String string = gm2.b().readUTF();
                String string2 = gm2.b().readUTF();
                byte by5 = gm2.b().readByte();
                byte by6 = gm2.b().readByte();
                by4 = gm2.b().readByte();
                short by3 = gm2.b().readShort();
                by2 = gm2.b().readBoolean();
                fm s4 = new fm(s2, (short)n4, l2, string, string2, by5, by6, by4, by3, by2 != 0);
                fm.W.a("" + s2, s4);
            }
            n5 = gm2.b().readUnsignedByte();
            ax.d = new String[n5];
            ax.e = new byte[n5];
            ax.f = new byte[n5];
            for (s2 = 0; s2 < n5; ++s2) {
                ax.d[s2] = gm2.b().readUTF();
                ax.e[s2] = gm2.b().readByte();
                ax.f[s2] = gm2.b().readByte();
            }
            s2 = gm2.b().readShort();
            for (n4 = 0; n4 < s2; ++n4) {
                short s3 = gm2.b().readShort();
                exception = gm2.b().readShort();
                long l3 = gm2.b().readLong();
                String string = gm2.b().readUTF();
                String string3 = gm2.b().readUTF();
                by4 = gm2.b().readByte();
                byte by3 = gm2.b().readByte();
                by2 = gm2.b().readByte();
                short s4 = gm2.b().readShort();
                byte by5 = gm2.b().readByte();
                byte by6 = gm2.b().readByte();
                bh bh2 = bh.b(s3, string, exception, 7, l3, by3, string3, s4, by4, (short)1, by2, by5);
                bh2.f(by6);
                fm.X.a("" + s3, bh2);
            }
            em.bs = gm2.b().readShort();
            em.bt = gm2.b().readShort();
            em.bu = gm2.b().readShort();
            em.bv = gm2.b().readShort();
            em.bw = gm2.b().readShort();
            em.bx = gm2.b().readShort();
            em.by = gm2.b().readShort();
            em.bz = gm2.b().readByte();
            dd.r = 0;
            n4 = gm2.b().readByte();
            s.a("size pet template = " + n4);
            for (n2 = 0; n2 < n4; ++n2) {
                exception = gm2.b().readShort();
                byte by9 = gm2.b().readByte();
                fm.aa.a("" + exception, new Byte(by9));
            }
            try {
                n2 = gm2.b().readByte();
                bj.ei = new short[n2];
                for (exception = 0; exception < n2; ++exception) {
                    bj.ei[exception] = gm2.b().readShort();
                }
            }
            catch (Exception exception2) {
                s.b("----Err Readmess:-- itemTemplate");
            }
            byte by10 = 0;
            try {
                dh.bm = by10 = gm2.b().readByte();
            }
            catch (Exception n7) {
                dh.bm = 0;
            }
            try {
                int exception3 = gm2.b().readByte();
                cy.f = new short[exception3];
                for (int i2 = 0; i2 < exception3; ++i2) {
                    cy.f[i2] = (short)gm2.b().readUnsignedByte();
                }
            }
            catch (Exception exception4) {
                cy.f = new short[0];
            }
        }
        catch (Exception exception) {
            e.a().c();
            t t2 = new t("ReadMessenge vec7");
            if (di.k && er.b != er.d) {
                t2.a(new eo(fr.dt, 0));
            }
            t2.a(new eo(fr.co, 6));
            er.a(fr.cO, t2);
            exception.printStackTrace();
        }
    }

    public void r(gm gm2) {
        try {
            byte[] byArray;
            Object object;
            int n2;
            Object object2;
            int n3;
            int n4;
            int n5;
            int n6;
            int n7;
            int n8 = gm2.b().readShort();
            for (n7 = 0; n7 < n8; ++n7) {
                n6 = gm2.b().readShort();
                String string = gm2.b().readUTF();
                n5 = gm2.b().readUnsignedByte();
                n4 = gm2.b().readInt();
                n3 = gm2.b().readByte();
                object2 = new am(n6, n5, n4, n3, string);
                bi.N.a(object2);
            }
            n7 = gm2.b().readByte();
            bx.n = new byte[n7][];
            for (n6 = 0; n6 < n7; ++n6) {
                byte by2 = gm2.b().readByte();
                bx.n[n6] = new byte[by2];
                for (n5 = 0; n5 < by2; ++n5) {
                    bx.n[n6][n5] = gm2.b().readByte();
                }
            }
            n7 = gm2.b().readByte();
            bx.o = new byte[n7][];
            for (n6 = 0; n6 < n7; ++n6) {
                byte by3 = gm2.b().readByte();
                bx.o[n6] = new byte[by3];
                for (n5 = 0; n5 < by3; ++n5) {
                    bx.o[n6][n5] = gm2.b().readByte();
                }
            }
            n7 = gm2.b().readByte();
            bx.p = new byte[n7][];
            for (n6 = 0; n6 < n7; ++n6) {
                byte by4 = gm2.b().readByte();
                bx.p[n6] = new byte[by4];
                for (n5 = 0; n5 < by4; ++n5) {
                    bx.p[n6][n5] = gm2.b().readByte();
                }
            }
            n7 = gm2.b().readByte();
            bx.q = new byte[n7][];
            for (n6 = 0; n6 < n7; ++n6) {
                byte by5 = gm2.b().readByte();
                bx.q[n6] = new byte[by5];
                for (n5 = 0; n5 < by5; ++n5) {
                    bx.q[n6][n5] = gm2.b().readByte();
                }
            }
            n7 = gm2.b().readByte();
            bx.s = new byte[n7][];
            for (n6 = 0; n6 < n7; ++n6) {
                byte by6 = gm2.b().readByte();
                bx.s[n6] = new byte[by6];
                for (n5 = 0; n5 < by6; ++n5) {
                    bx.s[n6][n5] = gm2.b().readByte();
                }
            }
            n7 = gm2.b().readByte();
            bx.t = new byte[n7][];
            for (n6 = 0; n6 < n7; ++n6) {
                byte by7 = gm2.b().readByte();
                bx.t[n6] = new byte[by7];
                for (n5 = 0; n5 < by7; ++n5) {
                    bx.t[n6][n5] = gm2.b().readByte();
                }
            }
            n7 = gm2.b().readByte();
            bx.u = new byte[n7][];
            for (n6 = 0; n6 < n7; ++n6) {
                byte by8 = gm2.b().readByte();
                bx.u[n6] = new byte[by8];
                for (n5 = 0; n5 < by8; ++n5) {
                    bx.u[n6][n5] = gm2.b().readByte();
                }
            }
            n7 = gm2.b().readByte();
            bx.v = new byte[n7][];
            for (n6 = 0; n6 < n7; ++n6) {
                byte by9 = gm2.b().readByte();
                bx.v[n6] = new byte[by9];
                for (n5 = 0; n5 < by9; ++n5) {
                    bx.v[n6][n5] = gm2.b().readByte();
                }
            }
            n7 = gm2.b().readByte();
            bx.m = new byte[n7];
            for (n6 = 0; n6 < n7; ++n6) {
                bx.m[n6] = gm2.b().readByte();
            }
            n6 = gm2.b().readByte();
            ax.aA = new byte[n6];
            for (n2 = 0; n2 < n6; ++n2) {
                ax.aA[n2] = gm2.b().readByte();
            }
            try {
                n2 = gm2.b().readByte();
                ch.gH = new byte[n2];
                for (n5 = 0; n5 < n2; ++n5) {
                    ch.gH[n5] = gm2.b().readByte();
                }
            }
            catch (Exception exception) {
                ch.gH = new byte[]{2, 1, 0, 2, 0, 1};
            }
            try {
                byte by10 = gm2.b().readByte();
                fm.U = new int[by10];
                for (n5 = 0; n5 < by10; ++n5) {
                    fm.U[n5] = gm2.b().readByte();
                }
            }
            catch (Exception exception) {
                fm.U = new int[]{-1, 0, 3, 4, 5, 12, 2, 1, 6, 4, 7, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2};
            }
            try {
                byte by11 = gm2.b().readByte();
                fm.V = new int[by11];
                for (n5 = 0; n5 < by11; ++n5) {
                    fm.V[n5] = gm2.b().readByte();
                }
            }
            catch (Exception exception) {
                fm.V = new int[]{1, 7, 6, 2, -1, 4, 8, 10, 0, 0, 0, 0, 5};
            }
            try {
                byte by12 = gm2.b().readByte();
                bi.ab = new short[by12];
                for (n5 = 0; n5 < by12; ++n5) {
                    bi.ab[n5] = gm2.b().readShort();
                }
            }
            catch (Exception exception) {
                bi.ab = new short[]{104, 103, 105, 106, 135};
            }
            try {
                byte by13 = gm2.b().readByte();
                cm.J = new byte[by13];
                for (n5 = 0; n5 < by13; ++n5) {
                    cm.J[n5] = gm2.b().readByte();
                }
            }
            catch (Exception exception) {
                cm.J = null;
            }
            try {
                byte by14 = gm2.b().readByte();
                for (n5 = 0; n5 < by14; ++n5) {
                    n4 = gm2.b().readByte();
                    n3 = gm2.b().readShort();
                    if (n3 <= 0) continue;
                    object2 = new byte[n3];
                    for (int i2 = 0; i2 < n3; ++i2) {
                        object2[i2] = gm2.b().readByte();
                    }
                    t t2 = new t();
                    ao ao2 = new ao((byte[])object2, n4, true);
                    t2.a(ao2);
                    ch.ga.a("" + n4, t2);
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
            try {
                n5 = gm2.b().readShort();
                object = new byte[n5][];
                for (n4 = 0; n4 < n5; ++n4) {
                    n3 = gm2.b().readByte();
                    object[n4] = new byte[n3];
                    for (int i3 = 0; i3 < n3; ++i3) {
                        object[n4][i3] = gm2.b().readByte();
                    }
                }
            }
            catch (Exception exception) {
                object = null;
            }
            if (object != null) {
                ac.bm = object;
            }
            byte by15 = 0;
            try {
                by15 = gm2.b().readByte();
                byArray = new byte[by15];
                for (n3 = 0; n3 < by15; ++n3) {
                    byArray[n3] = gm2.b().readByte();
                }
            }
            catch (Exception exception) {
                byArray = null;
            }
            if (byArray != null) {
                bx.r = byArray;
                by15 = 0;
            }
            bx.a(gm2.b());
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void s(gm gm2) {
        try {
            int n2;
            dd.k();
            dd.l();
            cy.g = new cm(0, 0, "unname", 0, 0);
            ax.ai.b();
            ax.aj.b();
            di.f.b();
            int n3 = gm2.b().readByte();
            t t2 = new t("ReadMessenge vList");
            int n4 = n2 = (er.ae - 150) / 4;
            for (int i2 = 0; i2 < n3; ++i2) {
                byte by2;
                int n5;
                int n6 = er.ah - 25 - 20 * ((i2 + 1) % 2);
                int n7 = gm2.b().readInt();
                String string = gm2.b().readUTF();
                byte by3 = gm2.b().readByte();
                byte by4 = gm2.b().readByte();
                byte by5 = gm2.b().readByte();
                byte by6 = gm2.b().readByte();
                byte[] byArray = new byte[12];
                for (n5 = 0; n5 < byArray.length; ++n5) {
                    byArray[n5] = -1;
                }
                for (n5 = 0; n5 < by6; ++n5) {
                    byte by7;
                    by2 = gm2.b().readByte();
                    byArray[by2] = by7 = gm2.b().readByte();
                }
                n5 = gm2.b().readShort();
                by2 = gm2.b().readByte();
                gm2.b().readByte();
                gm2.b().readByte();
                ce ce2 = new ce(n7, 0, string, 0, 0);
                short s2 = gm2.b().readShort();
                if (s2 >= 0) {
                    ce2.dm = new bc(0, s2, gm2.b().readUTF(), gm2.b().readByte());
                }
                ce2.bK = by2;
                ce2.a((int)by3, (int)by5, (int)by4);
                ce2.a(byArray);
                ce2.bM = (short)n5;
                ce2.bg = n4 + 25;
                ce2.bh = n6 + 50;
                n4 += 50 + n2;
                t2.a(ce2);
            }
            er.k.a(t2);
            if (n3 == 0) {
                er.l = new cw();
                er.l.a((byte)0);
            } else {
                er.k.a();
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void t(gm gm2) {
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
                bj bj2 = bj.a(by2, (byte)2);
                boolean bl2 = true;
                if (bj2 == null) {
                    bj2 = new by(string, string2, by2, by3, s2, s3, by4, by5, by6);
                } else {
                    bl2 = false;
                    bj2.cX = string;
                    bj2.cY = string2;
                    bj2.dq = by3;
                    bj2.bg = s2;
                    bj2.bh = s3;
                }
                bj2.dg = false;
                bj2.dr = gm2.b().readByte() + 500;
                bj2.cZ = gm2.b().readUTF();
                bj2.cK = gm2.b().readByte();
                bj2.bW = gm2.b().readByte() == 1;
                bj2.cQ = (byte)2;
                cy.a(bj2);
                gh.a(new bz(by2, s2, s3));
                if (by2 != -52) continue;
                bw bw2 = new bw(0, 2, s2 + 48, s3 + 10);
                if (!cy.k.b(bw2)) {
                    cy.a(bw2);
                }
                bw2 = null;
                bw2 = new bw(2, 0, s2 + 43, s3 - 4);
                if (!cy.k.b(bw2)) {
                    cy.a(bw2);
                }
                bw2 = null;
                bw2 = new bw(3, 3, s2 - 18, s3 + 7);
                if (cy.k.b(bw2)) continue;
                cy.a(bw2);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void u(gm gm2) {
        try {
            int n2;
            short s2;
            int n3;
            byte by2 = gm2.b().readByte();
            if (by2 < 3) {
                n3 = gm2.b().readByte();
                s2 = 0;
                n2 = 0;
                byte by3 = 0;
                byte by4 = 0;
                String string = "";
                bl bl2 = null;
                if (by2 == 0) {
                    bl.i.b();
                } else if (by2 == 1) {
                    bl.j.b();
                } else if (by2 == 2) {
                    bl.k.b();
                    bl.l.b();
                }
                block7: for (int n4 = 0; n4 < n3; n4 = (int)((byte)(n4 + 1))) {
                    s2 = gm2.b().readShort();
                    n2 = gm2.b().readBoolean();
                    string = gm2.b().readUTF();
                    switch (by2) {
                        case 0: {
                            byte by5 = gm2.b().readByte();
                            String string2 = gm2.b().readUTF();
                            by3 = gm2.b().readByte();
                            String string3 = gm2.b().readUTF();
                            bl2 = new bl(s2, n2 != 0, string, by5, string2, by3, string3);
                            bl.i.a(bl2);
                            continue block7;
                        }
                        case 1: {
                            by4 = gm2.b().readByte();
                            String string4 = gm2.b().readUTF();
                            String string5 = gm2.b().readUTF();
                            bl2 = new bl((int)s2, n2 != 0, string, by4, string4, string5);
                            bl.j.a(bl2);
                            continue block7;
                        }
                        case 2: {
                            byte by6;
                            short[] sArray;
                            short[] sArray2;
                            short[] sArray3;
                            by3 = gm2.b().readByte();
                            String string6 = gm2.b().readUTF();
                            String string7 = gm2.b().readUTF();
                            by4 = gm2.b().readByte();
                            if (by3 == 0) {
                                byte by7 = gm2.b().readByte();
                                sArray3 = new short[by7];
                                sArray2 = new short[by7];
                                sArray = new short[by7];
                                for (by6 = 0; by6 < by7; by6 = (byte)(by6 + 1)) {
                                    sArray3[by6] = gm2.b().readShort();
                                    sArray[by6] = gm2.b().readShort();
                                    sArray2[by6] = gm2.b().readShort();
                                }
                                bl2 = new bl(s2, n2 != 0, string, string7, by3, string6, by4, sArray3, sArray2, sArray, 0);
                            } else if (by3 == 1) {
                                byte by8 = gm2.b().readByte();
                                sArray3 = new short[by8];
                                sArray2 = new short[by8];
                                sArray = new short[by8];
                                for (by6 = 0; by6 < by8; by6 = (byte)(by6 + 1)) {
                                    sArray3[by6] = gm2.b().readShort();
                                    sArray[by6] = gm2.b().readShort();
                                    sArray2[by6] = gm2.b().readShort();
                                }
                                bl2 = new bl(s2, n2 != 0, string, string7, by3, string6, by4, sArray3, sArray2, sArray, 1);
                            } else if (by3 == 2) {
                                by4 = gm2.b().readByte();
                                String string8 = gm2.b().readUTF();
                                bl2 = new bl((int)s2, n2 != 0, string, string7, by4, string8);
                            }
                            if (bl2 == null) continue block7;
                            if (n2) {
                                bl.k.a(bl2);
                                continue block7;
                            }
                            bl.l.a(bl2);
                        }
                    }
                }
                if (by2 != 0 && (by2 == 1 || by2 == 2)) {
                    ((dx)er.B.b.a(4)).b();
                }
            } else {
                n3 = gm2.b().readByte();
                s2 = gm2.b().readByte();
            }
            for (n3 = 0; n3 < cy.k.a(); ++n3) {
                bj bj2 = (bj)cy.k.a(n3);
                if (bj2.cQ != 2) continue;
                if (by2 == 0) {
                    if (bj2.cJ == 1) {
                        bj2.cJ = 0;
                    }
                } else if (by2 == 1) {
                    if (bj2.cJ == 3) {
                        bj2.cJ = 0;
                    }
                } else if (by2 == 2 && bj2.cJ == 2) {
                    bj2.cJ = 0;
                }
                for (n2 = 0; n2 < bl.i.a(); n2 += 1) {
                    bl bl3 = (bl)bl.i.a(n2);
                    if (bl3.p != bj2.cP || bj2.cJ == 3) continue;
                    bj2.cJ = 1;
                }
                for (n2 = 0; n2 < bl.j.a(); n2 += 1) {
                    bl bl4 = (bl)bl.j.a(n2);
                    if (bl4.o != bj2.cP) continue;
                    bj2.cJ = 3;
                }
                for (n2 = 0; n2 < bl.k.a(); n2 += 1) {
                    bl bl5 = (bl)bl.k.a(n2);
                    if (bl5.o != bj2.cP || bj2.cJ != 0) continue;
                    bj2.cJ = 2;
                }
                for (n2 = 0; n2 < bl.l.a(); n2 += 1) {
                    bl bl6 = (bl)bl.l.a(n2);
                    if (bl6.o != bj2.cP || bj2.cJ != 0) continue;
                    bj2.cJ = 2;
                }
            }
            for (n3 = 0; n3 < gh.f.a(); ++n3) {
                bj bj3;
                bz bz2 = (bz)gh.f.a(n3);
                if (by2 == 0) {
                    if (bz2.d == 1) {
                        bz2.d = 0;
                    }
                } else if (by2 == 1) {
                    if (bz2.d == 3) {
                        bz2.d = 0;
                    }
                } else if (by2 == 2 && bz2.d == 2) {
                    bz2.d = 0;
                }
                if ((bj3 = bj.a(bz2.a, (byte)2)) == null || bj3.dg) continue;
                bz2.d = bj3.cJ;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void v(gm gm2) {
        try {
            short s2 = gm2.b().readShort();
            byte by2 = gm2.b().readByte();
            int n2 = gm2.b().readByte();
            t t2 = new t("ReadMessenge cmd");
            for (int i2 = 0; i2 < n2; ++i2) {
                eo eo2 = new eo(gm2.b().readUTF(), null);
                t2.a(eo2);
            }
            String string = gm2.b().readUTF();
            er.t.a(t2, 2, by2, s2, string);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void w(gm gm2) {
        try {
            int n2 = gm2.b().readByte();
            ei.aZ = new bg[n2];
            ei.ba = new bg[n2];
            for (int i2 = 0; i2 < n2; ++i2) {
                int n3 = gm2.b().readUnsignedByte();
                int n4 = gm2.b().readInt();
                bg bg2 = new bg(n3, n4);
                if (bg2.a >= 16 && bg2.a <= 20) {
                    ei.bd[bg2.a - 16] = bh.g(bg2.b);
                }
                ei.aZ[i2] = bg2;
                ei.ba[i2] = bg2;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void x(gm gm2) {
        try {
            short s2 = gm2.b().readShort();
            bj bj2 = bj.a(s2, (byte)0);
            if (bj2 != null && !bj2.dg) {
                bj2.bN = gm2.b().readShort();
                int n2 = gm2.b().readInt();
                if (!er.J || bj2 == cy.g) {
                    cy.a(n2 + "xp", bj2.bg, bj2.bh - bj2.bm, 1, (int)s2);
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void y(gm gm2) {
        try {
            short s2 = gm2.b().readShort();
            bj bj2 = bj.a(s2, (byte)0);
            if (bj2 != null && !bj2.dg) {
                bj2.bM = gm2.b().readByte();
                cy.a(42, (int)s2, (byte)0, (int)s2, (byte)0, 0, 0);
                if (bj2 == cy.g && cy.s.c_(5, 8)) {
                    cy.s.d();
                    cy.s.e();
                    if (cm.p == -1) {
                        cm.p = 0;
                    }
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void z(gm gm2) {
        try {
            short s2 = gm2.b().readShort();
            byte[] byArray = new byte[s2];
            gm2.b().read(byArray);
            ge.a(byArray);
            cy.an.b();
            dh.bn = -1;
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void A(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            short s2 = gm2.b().readShort();
            short s3 = gm2.b().readShort();
            short s4 = gm2.b().readShort();
            String string = gm2.b().readUTF();
            byte by3 = 0;
            if (by2 == 3 || by2 == 4 || by2 == 7) {
                by3 = gm2.b().readByte();
            }
            short s5 = gm2.b().readShort();
            bj bj2 = bj.a(s2, (byte)1);
            if (bj2 != null && !bj2.dg) {
                int n2 = bj2.bg;
                int n3 = bj2.bh;
                ay ay2 = new ay(s4, by2, string, n2, n3, s3, by3);
                cy.a(ay2);
            } else {
                bj bj3 = bj.a(s5, (byte)0);
                if (bj3 != null) {
                    int n4 = bj3.bg;
                    int n5 = bj3.bh;
                    ay ay3 = new ay(s4, by2, string, n4, n5, s3, by3);
                    cy.a(ay3);
                    return;
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void B(gm gm2) {
        try {
            bj bj2;
            byte by2 = gm2.b().readByte();
            short s2 = gm2.b().readShort();
            short s3 = gm2.b().readShort();
            bj bj3 = bj.a_(s2, by2);
            if (bj3 == null || bj3.dg) {
                return;
            }
            if (by2 == 5 && s3 == cy.g.cP) {
                bl.a(bj3.dq, bj3.cX);
            }
            if ((bj2 = bj.a(s3, (byte)0)) != null && !bj2.dg) {
                if (!er.J || bj3 == cy.g) {
                    if (bj3.cQ == 3 && bj3.cO > 0) {
                        cy.a(bj3.cX, bj2.bg, bj2.bh - bj2.bm / 2, (int)(-bj3.cO), (int)s3);
                    } else {
                        cy.a(bj3.cX, bj2.bg, bj2.bh - bj2.bm / 2, 5, (int)s3);
                    }
                }
                bj3.f(bj2.bg, bj2.bh - bj2.bm / 2);
                bj3.ds = true;
            } else {
                bj3.dg = true;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void C(gm gm2) {
        try {
            short s2 = gm2.b().readShort();
            String string = gm2.b().readUTF();
            byte by2 = gm2.b().readByte();
            byte by3 = gm2.b().readByte();
            byte by4 = gm2.b().readByte();
            short s3 = gm2.b().readShort();
            int n2 = gm2.b().readByte();
            int[] nArray = new int[n2];
            byte[] byArray = new byte[n2];
            for (int i2 = 0; i2 < n2; ++i2) {
                byArray[i2] = gm2.b().readByte();
                nArray[i2] = gm2.b().readInt();
            }
            fm fm2 = new fm(s2, string, by2, by3, by4, s3, nArray, byArray);
            fm.Z.a("" + s2, fm2);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void D(gm gm2) {
        try {
            int n2;
            int n3;
            dz.r = 0;
            t t2 = new t("ReadMessenge vec14");
            int n4 = gm2.b().readByte();
            for (n3 = 0; n3 < n4; ++n3) {
                gc gc2 = new gc();
                gc2.b = gm2.b().readByte();
                gc2.f = gm2.b().readByte();
                gc2.c = gm2.b().readUTF();
                gc2.e = gm2.b().readByte();
                if (gc2.e == 1) {
                    dz.r = (byte)(dz.r + 1);
                }
                gc2.i = gm2.b().readShort();
                gc2.d = gm2.b().readUTF();
                gc2.g = gm2.b().readByte();
                gc2.h = gm2.b().readByte();
                n2 = gm2.b().readByte();
                gc2.l = new fz[n2];
                for (int i2 = 0; i2 < n2; ++i2) {
                    gc2.l[i2] = new fz();
                    gc2.l[i2].a = gm2.b().readShort();
                    gc2.l[i2].e = gm2.b().readShort();
                    if (i2 == 0) {
                        gc2.j = gc2.l[i2].e;
                    }
                    gc2.l[i2].g = gm2.b().readInt();
                    gc2.l[i2].h = gm2.b().readInt();
                    gc2.l[i2].i = gm2.b().readByte();
                    gc2.l[i2].b = gm2.b().readShort();
                    gc2.l[i2].c = gm2.b().readShort();
                    gc2.l[i2].d = gm2.b().readShort();
                    int n5 = gm2.b().readByte();
                    gc2.l[i2].k = new bg[n5];
                    for (int i3 = 0; i3 < n5; ++i3) {
                        gc2.l[i2].k[i3] = new bg(gm2.b().readUnsignedByte(), gm2.b().readInt());
                    }
                    gc2.l[i2].j = gm2.b().readByte();
                    gc2.l[i2].f = gm2.b().readShort();
                }
                gc2.k = gm2.b().readShort();
                gc2.t = gm2.b().readByte();
                t2.a(gc2);
            }
            t2 = fa.c(t2);
            en.bd = fa.d(t2);
            ga.c(cy.g.bK);
            cy.g.aa.b(en.bd);
            er.f.a = true;
            dz.ap = s.a(dz.r, 3);
            n3 = 0;
            for (n2 = 0; n2 < en.bd.a(); ++n2) {
                gc gc3 = (gc)en.bd.a(n2);
                if (gc3.e != 1) continue;
                dz.ap[n3][0] = gc3.b;
                dz.ap[n3][1] = 0;
                dz.ap[n3][2] = n2;
                ++n3;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void E(gm gm2) {
        try {
            byte by2;
            dm.g = 5;
            byte by3 = gm2.b().readByte();
            short s2 = gm2.b().readShort();
            short s3 = gm2.b().readShort();
            ax ax2 = null;
            bj bj2 = bj.a(s2, by3);
            if (bj2 == null || bj2.dg) {
                return;
            }
            if (s3 != -1 && bj2 == cy.g && (ax2 = ax.a(4, s3)) != null) {
                --ax2.N;
                if (ax2.N <= 0) {
                    ax.ai.d(ax2);
                }
            }
            if ((by2 = gm2.b().readByte()) == 0) {
                bj2.bE = gm2.b().readInt();
                bj2.bD = gm2.b().readInt();
                int n2 = gm2.b().readInt();
                if (bj2.bD > 0) {
                    if (bj2.db == 4) {
                        bj2.ad();
                        bj2.db = 0;
                        bj2.dD.b();
                        if (bj2 == cy.g) {
                            gr.a().a((short)cy.g.bg, (short)cy.g.bh);
                        }
                    }
                } else {
                    bj2.bD = 0;
                    bj2.bF = 0;
                    if (bj2.db != 4) {
                        if (by3 == 1) {
                            bj.a((bi)bj2, cy.g.cP, fa.g(3));
                        } else {
                            bj2.ad();
                            bj2.db = 4;
                            bj2.be = er.au;
                            bj2.bi = 0;
                            cy.a(11, bj2.bg, bj2.bh);
                        }
                    }
                }
                if (!er.J || bj2 == cy.g) {
                    if (n2 > 0) {
                        cy.a("+" + n2, bj2.bg, bj2.bh - bj2.bm / 2, 3, (int)s2);
                    } else if (n2 < 0) {
                        cy.a("" + n2, bj2.bg, bj2.bh - bj2.bm / 2, 3, (int)s2);
                    }
                }
            } else if (by2 == 1) {
                bj2.bG = gm2.b().readInt();
                bj2.bF = gm2.b().readInt();
                int n3 = gm2.b().readInt();
                if (!er.J || bj2 == cy.g) {
                    if (n3 > 0) {
                        cy.a("+" + n3, bj2.bg, bj2.bh - bj2.bm / 2, 4, (int)s2);
                    } else if (n3 < 0) {
                        cy.a("" + n3, bj2.bg, bj2.bh - bj2.bm / 2, 3, (int)s2);
                    }
                }
            } else if (by2 == 2) {
                bj2.bE = gm2.b().readInt();
                bj2.bD = gm2.b().readInt();
                int n4 = gm2.b().readInt();
                if (!er.J) {
                    if (n4 > 0) {
                        s.a("dzo day ---");
                        cy.a("+" + n4, bj2.bg, bj2.bh - bj2.bm / 2, 3, (int)s2);
                    } else if (n4 < 0) {
                        s.a("hoac dzo day ---");
                        cy.a("" + n4, bj2.bg, bj2.bh - bj2.bm / 2, 6, (int)s2);
                    }
                }
            } else if (by2 == 3) {
                bj2.bD = gm2.b().readInt();
                int n5 = gm2.b().readInt();
                cy.a("" + n5, bj2.bg, bj2.bh - bj2.bm / 2, 9, (int)s2);
                cy.a(0, bj2.bg, bj2.bh + bj2.bk * 2 / 1000 - 5);
                cy.a(9, bj2.bg, bj2.bh + bj2.bk * 2 / 1000 + 5);
                cy.a(4, bj2.bg, bj2.bh);
            }
            if (cm.S != null) {
                cm.S.a(bj2.cX, bj2.bg, bj2.bh, bj2.bD, bj2.bE);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void F(gm gm2) {
        try {
            short s2 = gm2.b().readShort();
            byte by2 = gm2.b().readByte();
            bj bj2 = bj.a(s2, by2);
            if (bj2 != null && !bj2.dg) {
                String string = gm2.b().readUTF();
                if (string == null || string.trim().length() == 0) {
                    return;
                }
                bj2.da = string;
                er.i.a(fr.dg, bj2.cX + ": ", string, (byte)1, false);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void G(gm gm2) {
        try {
            String string = gm2.b().readUTF();
            String string2 = gm2.b().readUTF();
            if (string2 == null || string2.trim().length() == 0) {
                return;
            }
            if (string.compareTo(fr.dg) == 0) {
                er.i.a(string, fr.fs + ": ", string2, (byte)1, false);
            } else if (string.compareTo(fr.fS) == 0) {
                er.i.a(string, "", string2, (byte)1, false);
            } else if (string.compareTo(fr.fT) == 0) {
                er.i.a(string, "", string2, (byte)0, false);
            } else if (string.compareTo(fr.bd) == 0) {
                er.i.a(string, "", string2, (byte)0, false);
            } else {
                er.i.a(string, string + ": ", string2, (byte)0, false);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void H(gm gm2) {
        try {
            s.a("friend list");
            String string = fr.bw;
            byte by2 = gm2.b().readByte();
            if (by2 == 0) {
                String string2 = gm2.b().readUTF();
                er.j.a(string2, (byte)1, fr.fl, 0);
            } else if (by2 == 4 || by2 == 1) {
                int n2 = -1;
                if (by2 == 4) {
                    string = gm2.b().readUTF();
                    n2 = gm2.b().readByte();
                }
                int n3 = 1;
                if (by2 == 4) {
                    n3 = gm2.b().readUnsignedByte();
                }
                s.a("friend sizelist= " + n3 + " type=" + by2);
                t t2 = new t("ReadMessenge vec6");
                for (int i2 = 0; i2 < n3; ++i2) {
                    short s2;
                    int n4;
                    s.a("friend list i=" + i2);
                    String string3 = gm2.b().readUTF();
                    s.a("friendname list i=" + string3);
                    byte by3 = gm2.b().readByte();
                    byte by4 = gm2.b().readByte();
                    byte by5 = gm2.b().readByte();
                    s.a("friendhair list i=" + by5);
                    short s3 = gm2.b().readShort();
                    byte by6 = gm2.b().readByte();
                    s.a("frienditemsize list i=" + by6);
                    byte[] byArray = new byte[12];
                    s.a("friend11 list i=" + i2);
                    for (n4 = 0; n4 < byArray.length; ++n4) {
                        byArray[n4] = -1;
                    }
                    for (n4 = 0; n4 < by6; ++n4) {
                        byte by7 = gm2.b().readByte();
                        s2 = gm2.b().readByte();
                        byArray[s2] = by7;
                    }
                    s.a("friend22 list i=" + i2);
                    n4 = gm2.b().readByte();
                    bj bj2 = new bj(0, 0, string3, 0, 0);
                    s2 = gm2.b().readShort();
                    if (s2 >= 0) {
                        bj2.dm = new bc(0, s2, gm2.b().readUTF(), gm2.b().readByte());
                    }
                    s.a("friend33 list i=" + i2);
                    bj2.a((int)by3, (int)by4, (int)by5);
                    bj2.cS = (byte)n4;
                    bj2.bM = s3;
                    bj2.a(byArray);
                    bj2.cZ = fr.ai + s3;
                    s.a("friend44 list i=" + i2);
                    if (by2 == 1) {
                        er.c(bj2.cX + fr.ey);
                        db.c.a(bj2);
                        if (db.b().P == 0) {
                            db.b().i();
                            db.b().j();
                            db.b().k();
                        }
                    } else {
                        t2.a(bj2);
                    }
                    s.a("ok i roi i=" + i2);
                }
                if (by2 == 4) {
                    db.c.b();
                    db.b().P = 0;
                    db.c = t2;
                    db.b().b = t2;
                    db.b().a((byte)0);
                    db.b().l();
                    db.b().i();
                    db.b().j();
                    db.b().k();
                    db.b().N = string;
                    db.b().O = (byte)99;
                    db.e = true;
                    if (er.b != db.b()) {
                        if (er.b.aV != db.b()) {
                            db.b().a(er.b);
                        } else {
                            db.b().a(er.e);
                        }
                    } else {
                        er.l();
                    }
                    s.a("ok load");
                }
                er.l();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void I(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            er.R = s.a() + (long)(by2 * 1000);
            cy.g.ad();
            e.a().c();
            cy.g = new cm(0, 0, "unname", 0, 0);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void J(gm gm2) {
        try {
            String string = gm2.b().readUTF();
            er.a(string);
            byte by2 = 0;
            try {
                by2 = gm2.b().readByte();
            }
            catch (Exception exception) {
                by2 = 0;
            }
            if (by2 == 0) {
                gp.d = false;
            }
            if (by2 == 1) {
                gp.d = true;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void K(gm gm2) {
        try {
            boolean bl2 = gm2.b().readBoolean();
            String string = gm2.b().readUTF();
            if (bl2) {
                er.d.e = 0;
                er.d.o();
            }
            er.a(string);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void L(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            if (by2 == 0) {
                cm.S = new bk(cy.g.cX, cy.g.bM, er.u.m, ge.e());
                er.a(fr.cN);
            } else if (by2 == 1) {
                this.D = gm2.b().readUTF();
                er.j.a(this.D, (byte)2, fr.fm, 0);
            } else if (by2 == 2) {
                bk bk2 = null;
                int n2 = gm2.b().readByte();
                for (int i2 = 0; i2 < n2; ++i2) {
                    if (i2 == 0) {
                        bk2 = new bk(gm2.b().readUTF(), gm2.b().readShort(), gm2.b().readUnsignedByte(), gm2.b().readByte());
                        continue;
                    }
                    bk2.a(gm2.b().readUTF(), gm2.b().readShort(), gm2.b().readUnsignedByte(), gm2.b().readByte());
                }
                cm.S = bk2;
                dz.f = -1;
            } else if (by2 == 3) {
                er.a(fr.cK);
                cm.S = null;
            } else if (by2 == 4) {
                er.a(fr.cL);
                cm.S = null;
            } else if (by2 == 5) {
                er.a(fr.cM);
                cm.S = null;
            }
            if (cm.S != null) {
                cm.S.b();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void M(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            if (by2 == 0) {
                this.E = gm2.b().readUTF();
                er.j.a(this.E, (byte)3, fr.fn, 0);
            } else if (by2 == 1) {
                String string = gm2.b().readUTF();
                er.F = new cu();
                er.F.a(string);
                er.F.a(er.b);
            } else if (by2 == 2 || by2 == 3) {
                Object object;
                byte by3 = gm2.b().readByte();
                byte by4 = gm2.b().readByte();
                short s2 = gm2.b().readShort();
                short s3 = gm2.b().readShort();
                short s4 = 1;
                byte by5 = 0;
                byte by6 = 0;
                short s5 = 0;
                byte by7 = 0;
                String string = "";
                String string2 = null;
                bg[] bgArray = null;
                if (by4 == 4) {
                    s4 = gm2.b().readShort();
                    object = (fm)fm.W.a("" + s2);
                    string2 = ((fm)object).p;
                    string = ((fm)object).c;
                } else if (by4 == 3) {
                    string = gm2.b().readUTF();
                    by5 = gm2.b().readByte();
                    by6 = gm2.b().readByte();
                    s5 = gm2.b().readShort();
                    by7 = gm2.b().readByte();
                    int n2 = gm2.b().readByte();
                    bgArray = new bg[n2];
                    for (int i2 = 0; i2 < n2; ++i2) {
                        int n3 = gm2.b().readUnsignedByte();
                        int n4 = gm2.b().readInt();
                        bgArray[i2] = new bg(n3, n4);
                    }
                } else if (by4 == 7) {
                    s4 = gm2.b().readShort();
                    bh bh2 = ax.c(s2);
                    if (bh2 != null) {
                        string2 = bh2.h;
                        string = bh2.g;
                    } else {
                        string2 = "";
                        string = "";
                    }
                }
                object = new bh(s2, string, s4, s3, by4, string2, bgArray, by5, by6, s5, by7, 0, 0);
                cu.a((bh)object, by2, by3);
            } else if (by2 == 4) {
                er.F.u = gm2.b().readByte();
                if (er.F.u == 1) {
                    er.F.gU = null;
                    er.F.gS = null;
                }
                if (er.F.u == 2) {
                    er.F.gU = null;
                    er.F.gS = er.F.z;
                    er.F.b();
                }
            } else if (by2 == 5) {
                byte by8 = gm2.b().readByte();
                if (by8 == 0) {
                    er.F.gS = null;
                    er.F.gT = null;
                    er.F.gU = new eo(fr.aC, 8);
                    er.F.b();
                    er.F.r = 0;
                    er.a(fr.dz + er.F.p + fr.dA);
                } else if (by8 == 1) {
                    er.F.r = 1;
                } else if (by8 == 2) {
                    if (er.F.aV.aV != null) {
                        er.F.aV.a(er.F.aV.aV);
                    } else {
                        er.F.aV.a();
                    }
                    er.F = null;
                    er.a(fr.cV);
                }
            } else if (by2 == 6) {
                if (er.F.aV.aV != null) {
                    er.F.aV.a(er.F.aV.aV);
                } else {
                    er.F.aV.a();
                }
                er.F = null;
                er.a(fr.cQ);
            } else if (by2 == 7) {
                er.F.s[1] = gm2.b().readInt();
            } else if (by2 == 8) {
                er.F.s[0] = gm2.b().readInt();
            } else if (by2 == 9) {
                String string;
                er.F.H[1] = string = gm2.b().readUTF();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void N(gm gm2) {
        try {
            bg[] bgArray;
            Object object;
            byte by2 = gm2.b().readByte();
            byte by3 = gm2.b().readByte();
            short s2 = gm2.b().readShort();
            byte by4 = gm2.b().readByte();
            int n2 = gm2.b().readInt();
            short s3 = gm2.b().readShort();
            byte by5 = gm2.b().readByte();
            bj bj2 = null;
            bj2 = by3 == 6 ? bj.a(s2, (byte)9) : (by3 == 4 ? bj.a(s2, (byte)1) : bj.a(s2, (byte)0));
            bj bj3 = bj.a(s3, by5);
            if (bj2 != null && !bj2.dg && bj2 != cy.g && by2 == 0 && bj2.db != 4 && bj2.db != 2) {
                if (bj3 != null) {
                    if (by3 == 4 && bj3 == bj2 && !bj3.dg) {
                        cy.a(ga.am[by3][by4], bj2.cP, bj2.cQ, bj2.cP, bj2.cQ, 0, bj2.bD, (byte)ga.an[by3][by4], 850);
                    }
                } else {
                    object = new t("ReadMessenge vec");
                    cd cd2 = new cd((short)bj2.cP, bj2.cQ);
                    ((t)object).a(cd2);
                    if (by3 == 6) {
                        bgArray = (bg[])bj2;
                        bgArray.b((byte)2);
                    }
                    bj2.dF.a(bj2, (t)object, (int)by4, by3);
                }
            }
            if (bj3 != null && !bj3.dg) {
                bj3.b(ga.an[by3][by4], n2, 0);
                if (bj3 == cy.g && (object = bb.a(ga.an[by3][by4], 0)) != null) {
                    ((bb)object).o = gm2.b().readByte();
                    byte by6 = gm2.b().readByte();
                    ((bb)object).s = new bg[by6];
                    bgArray = new bg[by6];
                    for (int i2 = 0; i2 < bgArray.length; ++i2) {
                        bgArray[i2] = new bg(gm2.b().readUnsignedByte(), gm2.b().readInt());
                    }
                    ((bb)object).s = bgArray;
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void O(gm gm2) {
        try {
            this.a(gm2, (byte)0, (byte)0);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void P(gm gm2) {
        try {
            short s2 = gm2.b().readShort();
            short s3 = gm2.b().readShort();
            short s4 = gm2.b().readShort();
            byte by2 = gm2.b().readByte();
            bj bj2 = bj.a(s2, (byte)0);
            bj bj3 = bj.a(s3, by2);
            if (bj3 != null && !bj3.dg && by2 == 0) {
                bj3.cW = s4;
            }
            if (bj2 == null || bj2.dg || bj2.db == 4) {
                return;
            }
            bj2.bD = 0;
            bj2.ad();
            bj2.db = 4;
            bj2.be = er.au;
            cy.a(11, bj2.bg, bj2.bh);
            if (cy.g == bj2 && !cy.t.e(er.u.m)) {
                if (ge.N == 1) {
                    cy.b().gU = cm.c;
                    cm.c.a(er.ag, er.af - eo.x / 2 - 2, null, cm.c.a);
                } else if (ge.N == 2) {
                    cy.b().gU = cm.b;
                    cm.b.a(er.ag, er.af - eo.x / 2 - 2, null, cm.b.a);
                } else if (!cy.t.o()) {
                    cy.b().gS = cm.b;
                    cy.b().gT = cm.c;
                    cm.b.a(eo.w / 2, er.af - eo.x / 2 - 2, null, cm.b.a);
                    cm.c.a(er.ae - eo.w / 2, er.af - eo.x / 2 - 2, null, cm.c.a);
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void Q(gm gm2) {
        try {
            short s2 = gm2.b().readShort();
            byte by2 = gm2.b().readByte();
            bj bj2 = bj.a(s2, (byte)0);
            if (bj2 != null && !bj2.dg) {
                bj2.cR = by2;
                if (bj2 == cy.g) {
                    cy.g.cW = gm2.b().readShort();
                    String string = fr.dc + " " + fr.da;
                    if (cy.g.cR != 0) {
                        string = fr.db + " " + fr.da;
                    }
                    cy.b().L.a = string;
                    if (by2 > 0) {
                        gr.a().c((byte)2, "");
                    }
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void a(gm gm2, byte by2, byte by3) {
        try {
            bj bj2;
            int n2;
            int n3;
            int n4;
            int n5;
            if (!dc.d) {
                return;
            }
            short s2 = gm2.b().readShort();
            bj bj3 = bj.a(s2, by2);
            if (bj3 == null || bj3.dg) {
                return;
            }
            byte by4 = gm2.b().readByte();
            int n6 = gm2.b().readByte();
            if (n6 <= 0) {
                return;
            }
            t t2 = new t("ReadMessenge vec5");
            for (n5 = 0; n5 < n6; ++n5) {
                int n7;
                int n8;
                n4 = gm2.b().readShort();
                cd cd2 = new cd((short)n4, by3);
                n3 = gm2.b().readInt();
                n2 = gm2.b().readInt();
                cd2.a(n3, n2);
                if (n4 == cy.g.cP) {
                    n8 = cy.g.bE;
                    n7 = n3 / n8 * 100;
                    cy.g.a((byte)4, n7 > 20);
                }
                n8 = gm2.b().readByte();
                cd2.f = new int[n8];
                cd2.g = new int[n8];
                for (n7 = 0; n7 < n8; ++n7) {
                    cd2.f[n7] = gm2.b().readByte();
                    cd2.g[n7] = gm2.b().readInt();
                }
                bj2 = bj.a(cd2.a, by3);
                if (bj2 == null || bj2.dg) continue;
                t2.a(cd2);
            }
            n5 = gm2.b().readInt();
            n4 = gm2.b().readInt();
            byte by5 = gm2.b().readByte();
            n3 = gm2.b().readInt();
            if (s2 == cy.g.cP) {
                for (n2 = 0; n2 < t2.a(); ++n2) {
                    int n9;
                    cd cd3 = (cd)t2.a(n2);
                    bj2 = bj.a(cd3.a, by3);
                    if (bj2 == null || bj2.dg) continue;
                    int n10 = 2;
                    if (bj3 != null && !bj3.dg && (n9 = ac.a(cd3.f, bj3, bj2, cd3.g)) != -1) {
                        n10 = n9;
                    }
                    if (bj2.cP != cy.g.cP) {
                        if (cd3.c == 0) {
                            n10 = 6;
                            cy.a(fr.dd, bj2.bg, bj2.bh - bj2.bm, n10, bj2.cP);
                        } else {
                            cy.a("-" + cd3.c, bj2.bg, bj2.bh - bj2.bm, n10, bj2.cP);
                        }
                        if (n3 > 0) {
                            cy.a("-" + n3, bj2.bg, bj2.bh - bj2.bm, (int)by5, bj2.cP);
                        }
                    }
                    bj2.bD = cd3.d;
                    if (bj2.cQ != 1 || bj2.bD > 0) continue;
                    bj.a((bi)bj2, s2, fa.g(3));
                    if (bj2.ec < 0) continue;
                    bl.a(bj2.cP);
                }
            } else if (bj3 != null && !bj3.dg && t2.a() > 0) {
                bj3.dl = null;
                bj3.dp = t2;
                bj3.dF.a(bj3, t2, (int)by4, (byte)-1);
            }
            if (bj3 != null && !bj3.dg) {
                bj3.bD = n5;
                bj3.bF = n4;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void R(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            switch (by2) {
                case 0: {
                    Object object;
                    int n2;
                    byte by3;
                    String string = gm2.b().readUTF();
                    short s2 = gm2.b().readShort();
                    String string2 = gm2.b().readUTF();
                    byte by4 = gm2.b().readByte();
                    byte[] byArray = new byte[by4];
                    for (by3 = 0; by3 < byArray.length; ++by3) {
                        byArray[by3] = -1;
                    }
                    ep.a.a();
                    for (by3 = 0; by3 < by4; ++by3) {
                        n2 = gm2.b().readByte();
                        if (n2 > -1) {
                            byte by5;
                            String string3 = gm2.b().readUTF();
                            byte by6 = gm2.b().readByte();
                            byte by7 = gm2.b().readByte();
                            short s3 = gm2.b().readShort();
                            byte by8 = gm2.b().readByte();
                            byte by9 = gm2.b().readByte();
                            short s4 = gm2.b().readShort();
                            byte by10 = gm2.b().readByte();
                            byArray[by3] = by8;
                            byte by11 = gm2.b().readByte();
                            bg[] bgArray = new bg[by11];
                            for (by5 = 0; by5 < by11; ++by5) {
                                int n3 = gm2.b().readUnsignedByte();
                                int n4 = gm2.b().readInt();
                                bgArray[by5] = new bg(n3, n4);
                            }
                            by5 = gm2.b().readByte();
                            object = bh.a(n2, string3, s3, by9, by10, by6, 3, bgArray, by7, false, (short)-1, 0L, s4, (byte)0, (byte)0, 0, (byte)0, (byte)0);
                            ((bh)object).a(by5);
                            ep.a.a("" + n2, object);
                            continue;
                        }
                        byArray[by3] = -1;
                    }
                    by3 = gm2.b().readByte();
                    n2 = gm2.b().readByte();
                    object = new String[n2];
                    for (int i2 = 0; i2 < n2; ++i2) {
                        object[i2] = gm2.b().readUTF();
                    }
                    if (er.o == null) {
                        er.o = new ep();
                    }
                    er.o.a(by3);
                    er.o.aY = string;
                    er.o.C = s2;
                    er.o.D = string2;
                    er.o.E = object;
                    er.o.a(er.b);
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void S(gm gm2) {
        try {
            Object object;
            byte by2;
            byte by3;
            int n2;
            short s4;
            byte by4;
            byte by5;
            short s5;
            short s6;
            short s7;
            byte by6;
            short s8;
            bj bj2 = new bj();
            bj2.cP = gm2.b().readShort();
            bj2.cX = gm2.b().readUTF();
            bj2.bK = gm2.b().readByte();
            bj2.co = gm2.b().readByte();
            bj2.cr = gm2.b().readByte();
            bj2.cs = gm2.b().readByte();
            bj2.bM = gm2.b().readShort();
            bj2.bD = gm2.b().readInt();
            bj2.bE = gm2.b().readInt();
            bj2.cR = gm2.b().readByte();
            bj2.cW = gm2.b().readShort();
            byte by7 = gm2.b().readByte();
            byte[] byArray = new byte[by7];
            for (s8 = 0; s8 < byArray.length; ++s8) {
                byArray[s8] = -1;
            }
            cz.c.a();
            for (s8 = 0; s8 < by7; ++s8) {
                by6 = gm2.b().readByte();
                if (by6 > -1) {
                    String string = gm2.b().readUTF();
                    s7 = gm2.b().readByte();
                    s6 = gm2.b().readByte();
                    s5 = gm2.b().readShort();
                    by5 = gm2.b().readByte();
                    by4 = gm2.b().readByte();
                    s4 = gm2.b().readShort();
                    n2 = gm2.b().readByte();
                    byArray[s8] = by5;
                    by3 = gm2.b().readByte();
                    bg[] bgArray = new bg[by3];
                    for (by2 = 0; by2 < by3; ++by2) {
                        int s3 = gm2.b().readUnsignedByte();
                        int n3 = gm2.b().readInt();
                        bgArray[by2] = new bg(s3, n3);
                    }
                    by2 = gm2.b().readByte();
                    object = bh.a(by6, string, s5, by4, n2, s7, 3, bgArray, s6, false, (short)-1, 0L, s4, (byte)0, (byte)0, 0, (byte)0, (byte)0);
                    ((bh)object).a(by2);
                    cz.c.a("" + by6, object);
                    continue;
                }
                byArray[s8] = -1;
            }
            bj2.b(byArray);
            s8 = gm2.b().readShort();
            if (s8 >= 0) {
                bj2.dm = new bc(0, s8, gm2.b().readUTF(), gm2.b().readByte());
                bj2.dm.d = gm2.b().readUTF();
            }
            if ((by6 = gm2.b().readByte()) > -1) {
                object = gm2.b().readUTF();
                byte by8 = gm2.b().readByte();
                s7 = gm2.b().readShort();
                s6 = gm2.b().readShort();
                s5 = gm2.b().readByte();
                by5 = gm2.b().readByte();
                by4 = gm2.b().readByte();
                s4 = gm2.b().readByte();
                n2 = gm2.b().readInt();
                by3 = gm2.b().readShort();
                short s9 = gm2.b().readShort();
                by2 = gm2.b().readShort();
                short s2 = gm2.b().readShort();
                short s3 = gm2.b().readShort();
                short s10 = gm2.b().readShort();
                short s11 = gm2.b().readShort();
                int n4 = gm2.b().readByte();
                bg[] bgArray = new bg[n4];
                for (int i2 = 0; i2 < n4; ++i2) {
                    int n5 = gm2.b().readUnsignedByte();
                    int n6 = gm2.b().readInt();
                    int n7 = gm2.b().readInt();
                    bgArray[i2] = new bg(n5, n6, n7);
                }
                cj cj2 = new cj(by6, (String)object, s5, s4, by8, 9, bgArray, 14, s7, s5, by4, by5);
                cj2.a(n2, by3, by2, s2, s3, s10, s9, s11, s6);
                cz.c.a("" + by6, cj2);
                byArray[5] = s5;
                cz.a = cj2;
            } else {
                cz.a = null;
            }
            cz.b = bj2;
            byte by9 = gm2.b().readByte();
            if (er.n == null) {
                er.n = new cz();
            }
            er.n.a(by9);
            er.n.a(er.b);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void T(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            short s2 = gm2.b().readShort();
            bj bj2 = bj.a(s2, by2);
            if (bj2 != null && !bj2.dg) {
                byte by3 = gm2.b().readByte();
                byte by4 = gm2.b().readByte();
                bb.a(by3, by4, bj2);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void U(gm gm2) {
        try {
            s.a("nhan change Area");
            dc.d = false;
            if (er.b != er.f) {
                er.f.a();
            }
            cy.t();
            dc.d = true;
            ge.L = gm2.b().readByte();
            cy.g.bg = gm2.b().readShort() * 24;
            cy.g.bh = gm2.b().readShort() * 24;
            cy.g.m();
            cy.g.dl = null;
            cy.g.ad();
            if (cy.h != null) {
                cy.h.bg = cy.g.bg;
                cy.h.bh = cy.g.bh;
                cy.h.aG();
            }
            er.l();
            er.o();
            er.f.b = false;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void V(gm gm2) {
        try {
            int n2;
            int n3;
            ge.M = gm2.b().readByte();
            ge.F = new int[ge.M];
            String[] stringArray = new String[ge.M];
            for (n3 = 0; n3 < ge.M; ++n3) {
                ge.F[n3] = gm2.b().readByte();
                n2 = gm2.b().readByte();
                if (n2 == 0) continue;
                ge.F[n3] = n2;
            }
            for (n3 = 0; n3 < ge.M; ++n3) {
                stringArray[n3] = gm2.b().readUTF();
            }
            er.a(fr.aN, new eo(fr.ac, -1));
            cy.aD = false;
            t t2 = new t("ReadMessenge menu4");
            for (n2 = 0; n2 < ge.M; ++n2) {
                eo eo2 = new eo(stringArray[n2], 13, n2, (ez)cy.b());
                eo2.a(dh.M, 1, ge.F[n2]);
                t2.a(eo2);
            }
            er.t.a(t2, 2, fr.dH, false, null);
            er.l();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void W(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            short s2 = gm2.b().readShort();
            bj bj2 = bj.a_(s2, by2);
            if (bj2 != null && !bj2.dg) {
                if (by2 == 1) {
                    if (bj2.cT == 4) {
                        byte by3 = gm2.b().readByte();
                        if (by3 == 0) {
                            bj2.dQ = true;
                            bj2.bq = 6;
                        } else {
                            bj2.dj = true;
                        }
                    } else if (bj2.cT == 3) {
                        byte by4 = gm2.b().readByte();
                        if (by4 == 0) {
                            bj2.dQ = true;
                            bj2.bq = 6;
                        } else {
                            bj2.dj = true;
                        }
                    } else if (bj2.cT == 2) {
                        byte by5 = gm2.b().readByte();
                        if (by5 == 1) {
                            cy.a(80, bj2.bg, bj2.bh - 70, 200, s2, (byte)1);
                            bj2.dj = true;
                            return;
                        }
                        bj2.dj = true;
                        bj.dC = null;
                    } else {
                        bj2.dj = true;
                    }
                } else if (by2 == 2) {
                    byte by6 = gm2.b().readByte();
                    if (by6 == 1) {
                        bj2.dQ = true;
                        ge.x = ge.z;
                    } else {
                        cy.a(35, bj2.bg, bj2.bh - 20);
                        bj2.dj = true;
                    }
                } else {
                    if (by2 == 0) {
                        cy.a(35, bj2.bg, bj2.bh - 20);
                    }
                    bj2.dj = true;
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void X(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            short s2 = gm2.b().readShort();
            byte[] byArray = null;
            if (s2 > 0) {
                byArray = new byte[s2];
                for (int i2 = 0; i2 < byArray.length; ++i2) {
                    byArray[i2] = gm2.b().readByte();
                }
            }
            s.a("nhan k=" + by2 + "   di=" + s2);
            bm.a(by2, byArray);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void Y(gm gm2) {
        try {
            int n2 = gm2.b().readByte();
            cm.Z = new short[n2];
            for (int i2 = 0; i2 < n2; ++i2) {
                cm.Z[i2] = gm2.b().readShort();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void Z(gm gm2) {
        try {
            int n2;
            s.a("list server");
            String string = "List";
            byte by2 = gm2.b().readByte();
            string = gm2.b().readUTF();
            byte by3 = gm2.b().readByte();
            int n3 = gm2.b().readInt();
            int n4 = gm2.b().readUnsignedByte();
            t t2 = new t("ReadMessenge vec8");
            if (by2 == 3) {
                for (n2 = 0; n2 < n4; ++n2) {
                    String string2 = gm2.b().readUTF();
                    int n5 = gm2.b().readInt();
                    short s2 = gm2.b().readShort();
                    String string3 = gm2.b().readUTF();
                    String string4 = gm2.b().readUTF();
                    bc bc2 = new bc(n5, s2, string3, 122);
                    bc2.d = string2;
                    bc2.e = string4;
                    bc2.k = n3 > n4 && n2 == n4 - 1 ? n3 : n2;
                    t2.a(bc2);
                }
            } else {
                for (n2 = 0; n2 < n4; ++n2) {
                    int n6;
                    String string5 = gm2.b().readUTF();
                    byte by4 = gm2.b().readByte();
                    byte by5 = gm2.b().readByte();
                    byte by6 = gm2.b().readByte();
                    short s3 = gm2.b().readShort();
                    byte by7 = gm2.b().readByte();
                    byte[] byArray = new byte[12];
                    for (n6 = 0; n6 < byArray.length; ++n6) {
                        byArray[n6] = -1;
                    }
                    for (n6 = 0; n6 < by7; ++n6) {
                        byte by8 = gm2.b().readByte();
                        byte by9 = gm2.b().readByte();
                        byArray[by9] = by8;
                    }
                    n6 = gm2.b().readByte();
                    String string6 = gm2.b().readUTF();
                    bj bj2 = new bj(0, 0, string5, 0, 0);
                    short s4 = gm2.b().readShort();
                    if (s4 >= 0) {
                        bj2.dm = new bc(0, s4, gm2.b().readUTF(), gm2.b().readByte());
                    }
                    bj2.a((int)by4, (int)by5, (int)by6);
                    bj2.cS = (byte)n6;
                    bj2.bM = s3;
                    bj2.a(byArray);
                    bj2.cZ = string6;
                    bj2.bS = n3 > n4 && n2 == n4 - 1 ? n3 : n2;
                    t2.a(bj2);
                }
            }
            if (t2.a() == 0) {
                return;
            }
            if (by2 == 1) {
                if (n3 > n4) {
                    bj bj3 = new bj(0, 0, "...", 0, 0);
                    bj3.bS = -1;
                    t2.b(bj3, n4 - 1);
                }
            } else if (by2 == 3) {
                if (n3 > n4) {
                    bc bc3 = new bc(0, -1, "...", 122);
                    bc3.k = -1;
                    t2.b(bc3, n4 - 1);
                }
            } else if (by2 == 6 && n3 > n4) {
                bj bj4 = new bj(0, 0, "...", 0, 0);
                bj4.bS = -1;
                t2.b(bj4, n4 - 1);
            }
            db.b().b = t2;
            db.b().a(by2);
            db.b().l();
            db.b().i();
            db.b().j();
            db.b().k();
            db.b().N = string;
            db.b().O = by3;
            if (er.b != db.b()) {
                if (er.b.aV != db.b()) {
                    db.b().a(er.b);
                } else {
                    db.b().a(er.e);
                }
            } else {
                er.l();
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void aa(gm gm2) {
        try {
            cm.e = gm2.b().readInt();
            cm.i = gm2.b().readInt();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void ab(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            bj bj2 = bj.a(by2, (byte)2);
            if (bj2 != null && !bj2.dg) {
                bj2.da = gm2.b().readUTF();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void ac(gm gm2) {
        try {
            String string = gm2.b().readUTF();
            String string2 = gm2.b().readUTF();
            byte by2 = gm2.b().readByte();
            if (cy.g != null && cy.g.db != 2 && cy.g.db != 4) {
                cy.g.ad();
                cy.g.dl = null;
            }
            if (by2 == 15) {
                er.a(string, by2);
            } else if (string2.length() == 0) {
                er.a(string);
            } else {
                er.a(string, string2);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void ad(gm gm2) {
        try {
            int n2;
            int n3;
            int n4;
            int n5 = gm2.b().readUnsignedByte();
            String[] stringArray = new String[n5];
            for (n4 = 0; n4 < n5; ++n4) {
                stringArray[n4] = gm2.b().readUTF();
            }
            dn.l = stringArray;
            n4 = gm2.b().readByte();
            String[] stringArray2 = new String[n4];
            for (n3 = 0; n3 < n4; ++n3) {
                stringArray2[n3] = gm2.b().readUTF();
            }
            ek.bg = stringArray2;
            n3 = gm2.b().readByte();
            el.bi = new String[n3];
            el.br = new short[n3];
            el.bq = new int[n3];
            for (n2 = 0; n2 < n3; ++n2) {
                el.br[n2] = gm2.b().readShort();
                bh bh2 = ax.c(el.br[n2]);
                if (bh2 == null) continue;
                el.bi[n2] = bh2.g;
            }
            n2 = gm2.b().readByte();
            el.bl = new dq[n2];
            for (int i2 = 0; i2 < n2; ++i2) {
                el.bl[i2] = new dq();
                el.bl[i2].c = gm2.b().readByte();
                el.bl[i2].e = gm2.b().readInt();
                el.bl[i2].f = gm2.b().readShort();
                el.bl[i2].g = new byte[4];
                for (int i3 = 0; i3 < 4; ++i3) {
                    el.bl[i2].g[i3] = gm2.b().readByte();
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void ae(gm gm2) {
        try {
            byte by2;
            cm.D = by2 = gm2.b().readByte();
            cm.j = er.au;
            cm.g = gm2.b().readShort();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    public void af(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            short s2 = gm2.b().readShort();
            String string = "" + s2;
            int n2 = gm2.b().readInt();
            byte[] byArray = new byte[n2];
            gm2.b().read(byArray);
            int n3 = 0;
            if (gm2.b().available() > 0) {
                n3 = gm2.b().available();
            }
            byte[] byArray2 = new byte[1];
            if (n3 > 0) {
                byArray2 = new byte[n3];
                gm2.b().read(byArray2);
            }
            if (by2 < 100) {
                p p2 = p.a(byArray, 0, 0, string);
                if (by2 < 50) {
                    fk fk2 = (fk)an.a.a(by2 + "_" + s2);
                    if (fk2 == null) {
                        fk2 = new fk(p2, byArray2);
                        an.a.a(by2 + "_" + s2, fk2);
                    } else {
                        fk2.a = p2;
                        fk2.g = byArray2;
                    }
                } else {
                    fk fk3 = (fk)fa.a.a(by2 - 50 + "_" + s2);
                    if (fk3 == null) {
                        fk3 = new fk(p2, byArray2);
                        fa.a.a(by2 - 50 + "_" + s2, fk3);
                    } else {
                        fk3.a = p2;
                        fk3.g = byArray2;
                    }
                }
            } else if (by2 == 110) {
                et et2 = (et)et.a.a("" + s2);
                if (et2 != null) {
                    et2.c = er.au;
                    et2.e = p.a(byArray, 0, 0, string);
                }
            } else if (by2 == 111) {
                w w2;
                eu eu2 = (eu)eu.a.a("" + s2);
                if (eu2 != null) {
                    eu2.b = er.au;
                    eu2.d = p.a(byArray, 0, 0, string);
                }
                if ((w2 = (w)x.t.a("" + s2)) != null) {
                    fa.a("data_eff" + s2, byArray2);
                    w2.c = er.au;
                    w2.a(byArray2);
                }
            } else if (by2 == 112) {
                as as2;
                aw aw2 = (aw)au.d.a("" + (s2 + au.a));
                if (aw2 != null) {
                    aw2.c = er.au;
                    aw2.a = p.a(byArray, 0, 0, string);
                }
                if ((as2 = (as)ap.z.a("" + (s2 + au.a))) != null) {
                    as2.b = er.au;
                    as2.a(byArray2);
                }
            } else if (by2 == 113) {
                ap ap2;
                aw aw3 = (aw)au.d.a("" + (s2 + au.a));
                if (aw3 != null) {
                    aw3.c = er.au;
                    aw3.a = p.a(byArray, 0, 0, string);
                }
                if ((ap2 = bj.l(s2)) != null) {
                    ap2.a(byArray2);
                }
            }
            ++dz.aI;
        }
        catch (Exception exception) {
            s.b("loi ne " + exception.toString());
        }
    }

    public void ag(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            if (by2 != 100) {
                if (by2 == 4) {
                    int n2;
                    short s2 = gm2.b().readShort();
                    byte[] byArray = new byte[s2];
                    for (n2 = 0; n2 < byArray.length; ++n2) {
                        byArray[n2] = gm2.b().readByte();
                    }
                    n2 = gm2.b().readShort();
                    int n3 = gm2.b().readByte();
                    for (int i2 = 0; i2 < n3; ++i2) {
                        byte by3;
                        short s3 = gm2.b().readShort();
                        bj bj2 = cy.a(s3, by3 = gm2.b().readByte());
                        if (bj2 == null) continue;
                        x x2 = new x(n2, bj2.bg, bj2.bh, byArray);
                        cy.ak.a(x2);
                    }
                } else if (by2 == 3) {
                    short s4 = gm2.b().readShort();
                    byte by4 = gm2.b().readByte();
                    int n4 = gm2.b().readUnsignedByte();
                    bj bj3 = bj.a(s4, by4);
                    if (bj3 != null) {
                        bj3.s(n4);
                    }
                } else if (by2 == 101) {
                    short s5 = gm2.b().readShort();
                    for (int i3 = 0; i3 < ge.k.a(); ++i3) {
                        ex ex2 = (ex)ge.k.a(i3);
                        if (ex2 == null || ex2.L != s5) continue;
                        ge.k.d(ex2);
                    }
                } else {
                    int n5;
                    short s6 = gm2.b().readShort();
                    byte[] byArray = new byte[s6];
                    for (n5 = 0; n5 < byArray.length; ++n5) {
                        byArray[n5] = gm2.b().readByte();
                    }
                    n5 = gm2.b().readByte();
                    byte by5 = gm2.b().readByte();
                    int n6 = gm2.b().readUnsignedByte();
                    switch (by2) {
                        case 0: {
                            short s7 = gm2.b().readShort();
                            byte by6 = gm2.b().readByte();
                            byte by7 = gm2.b().readByte();
                            short s8 = gm2.b().readShort();
                            byte by8 = gm2.b().readByte();
                            long l2 = (long)(s8 * 1000) + s.a();
                            bj bj4 = bj.a(s7, by6);
                            if (bj4 == null) break;
                            bj4.a(n6, bj4.bg, bj4.bh, 0, 0, 0, 0, byArray, by7, l2, by8, n5, by5);
                            break;
                        }
                        case 1: {
                            Object object;
                            short s9 = gm2.b().readShort();
                            short s10 = gm2.b().readShort();
                            byte by9 = gm2.b().readByte();
                            byte by10 = gm2.b().readByte();
                            short s11 = gm2.b().readShort();
                            short s12 = gm2.b().readShort();
                            byte by11 = gm2.b().readByte();
                            if (by10 != 0 && s11 != 0 && (object = bj.a(s11, by11)) != null) {
                                ((bj)object).bm = by10;
                            }
                            if (by9 == 3) {
                                object = new x(n6, s9, s10, 0, 0, by9, 5, byArray, s12);
                                cy.ak.a(object);
                                break;
                            }
                            if (by11 == 1) {
                                for (int i4 = 0; i4 < ge.k.a(); ++i4) {
                                    ex ex3 = (ex)ge.k.a(i4);
                                    if (ex3 == null || ex3.L != s11) continue;
                                    return;
                                }
                                x x3 = new x(n6, s9, s10, 0, 0, by9, 0, byArray);
                                x3.b(s11);
                                ge.k.a(x3);
                                er.u.a(s9, s10, n5, by5);
                                fa.b(ge.k);
                                break;
                            }
                            object = new x(n6, s9, s10, 0, 0, by9, 0, byArray);
                            ((x)object).b(s11);
                            ge.k.a(object);
                            er.u.a(s9, s10, n5, by5);
                            fa.b(ge.k);
                            break;
                        }
                        case 2: {
                            short s13 = gm2.b().readShort();
                            byte by12 = gm2.b().readByte();
                            byte by13 = gm2.b().readByte();
                            int n7 = gm2.b().readInt();
                            if (by13 == 17) {
                                if (n7 < 0) {
                                    cy.g.a(n6, byArray, n5, by5);
                                    break;
                                }
                                if (n7 <= 0) break;
                                long l3 = (long)n7 + s.a();
                                cy.g.a(n6, byArray, n5, (int)by5, l3, by13);
                                break;
                            }
                            bj bj5 = bj.a(s13, by12);
                            if (bj5 == null) break;
                            if (n7 < 0) {
                                bj5.a(n6, byArray, n5, (int)by5);
                                break;
                            }
                            if (n7 > 0) {
                                long l4 = (long)n7 + s.a();
                                bj5.a(n6, byArray, n5, (int)by5, l4, by13);
                                break;
                            }
                            bj5.b(n6, byArray, n5, by5, 0L, by13);
                        }
                    }
                }
            } else if (by2 == 100) {
                bj bj6;
                short s14 = gm2.b().readShort();
                int n8 = gm2.b().readUnsignedByte();
                byte by14 = gm2.b().readByte();
                byte by15 = gm2.b().readByte();
                if ((by14 == 0 || by14 == 1) && (bj6 = bj.a(s14, by14)) != null) {
                    if (by15 == 0) {
                        for (int i5 = 0; i5 < bj6.dV.a(); ++i5) {
                            x x4 = (x)bj6.dV.a(i5);
                            if (x4 == null || x4.E != n8) continue;
                            bj6.dV.d(x4);
                        }
                    } else if (by15 == 1) {
                        for (int i6 = 0; i6 < bj6.dW.a(); ++i6) {
                            x x5 = (x)bj6.dW.a(i6);
                            if (x5 == null || x5.E != n8) continue;
                            bj6.dW.d(x5);
                        }
                    }
                }
            }
        }
        catch (Exception exception) {
            s.b("loadImageDataAutoEff loi  " + exception.toString());
        }
    }

    public void ah(gm gm2) {
        try {
            short s2 = gm2.b().readShort();
            int n2 = gm2.b().readByte();
            String[] stringArray = new String[n2];
            for (int i2 = 0; i2 < n2; ++i2) {
                stringArray[i2] = gm2.b().readUTF();
            }
            String string = gm2.b().readUTF();
            String string2 = gm2.b().readUTF();
            if (s2 == 1) {
                er.l();
                er.a(stringArray, new eo(string, 0), s2, (short)-1, string2);
            } else if (s.h()) {
                t t2 = new t("ReadMessenge vec9");
                for (int i3 = 0; i3 < TemMidlet.google_listGems.length; ++i3) {
                    eo eo2 = new eo(TemMidlet.google_listGems[i3], 20, i3, (ez)this);
                    eo2.a(ez.hD, 1, 1);
                    t2.a(eo2);
                }
                er.t.a(t2, 2, fr.ev, false, null);
            } else if (TemMidlet.currentIAPStore == 2) {
                t t3 = new t("ReadMessenge vec9");
                for (int i4 = 0; i4 < TemMidlet.google_listGems.length; ++i4) {
                    eo eo3 = new eo(TemMidlet.google_listGems[i4], 20, i4, (ez)this);
                    eo3.a(ez.hD, 1, 1);
                    t3.a(eo3);
                }
                er.t.a(t3, 2, fr.ev, false, null);
            } else if (TemMidlet.currentIAPStore == 1) {
                t t4 = new t("ReadMessenge vec10");
                for (int i5 = 0; i5 < TemMidlet.listGems.length; ++i5) {
                    eo eo4 = new eo(TemMidlet.listGems[i5], 20, i5, (ez)this);
                    eo4.a(ez.hD, 1, 1);
                    t4.a(eo4);
                }
                er.t.a(t4, 2, fr.ev, false, null);
            } else if (TemMidlet.currentIAPStore == 0) {
                er.l();
                er.a(stringArray, new eo(string, 0), s2, (short)-1, string2);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void ai(gm gm2) {
        try {
            if (er.O != -1) {
                TemMidlet.delRMS();
            }
            byte by2 = gm2.b().readByte();
            byte[] byArray = new byte[]{by2};
            fa.a("isIndexRes", byArray);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aj(gm gm2) {
        this.a(gm2, ax.aj, (byte)9);
    }

    private cj aU(gm gm2) {
        try {
            int n2 = 9;
            int n3 = 14;
            String string = gm2.b().readUTF();
            byte by2 = gm2.b().readByte();
            short s2 = gm2.b().readShort();
            short s3 = gm2.b().readShort();
            short s4 = gm2.b().readShort();
            byte by3 = gm2.b().readByte();
            byte by4 = gm2.b().readByte();
            byte by5 = gm2.b().readByte();
            byte by6 = gm2.b().readByte();
            int n4 = gm2.b().readInt();
            short s5 = gm2.b().readShort();
            short s6 = gm2.b().readShort();
            short s7 = gm2.b().readShort();
            short s8 = gm2.b().readShort();
            short s9 = gm2.b().readShort();
            short s10 = gm2.b().readShort();
            short s11 = gm2.b().readShort();
            int n5 = gm2.b().readByte();
            bg[] bgArray = new bg[n5];
            for (int i2 = 0; i2 < n5; ++i2) {
                int n6 = gm2.b().readUnsignedByte();
                int n7 = gm2.b().readInt();
                int n8 = gm2.b().readInt();
                bgArray[i2] = new bg(n6, n7, n8);
            }
            cj cj2 = new cj(s2, string, by3, by6, by2, n2, bgArray, n3, s3, by3, by5, by4);
            cj2.a(n4, s5, s7, s8, s9, s10, s6, s11, s4);
            return cj2;
        }
        catch (Exception exception) {
            return null;
        }
    }

    private bh aV(gm gm2) {
        try {
            int n2;
            int n3 = 3;
            String string = gm2.b().readUTF();
            byte by3 = gm2.b().readByte();
            short s2 = gm2.b().readShort();
            byte by4 = gm2.b().readByte();
            short s3 = gm2.b().readShort();
            byte by5 = gm2.b().readByte();
            short s4 = gm2.b().readShort();
            byte by6 = gm2.b().readByte();
            byte by7 = gm2.b().readByte();
            byte by8 = gm2.b().readByte();
            int n4 = gm2.b().readByte();
            bg[] bgArray = new bg[n4];
            for (n2 = 0; n2 < n4; ++n2) {
                int by2 = gm2.b().readUnsignedByte();
                int bh2 = gm2.b().readInt();
                bgArray[n2] = new bg(by2, bh2);
            }
            n2 = gm2.b().readInt();
            byte by2 = gm2.b().readByte();
            bh bh2 = new bh(s2, string, s3, by5, by6, by3, n3, bgArray, by4, false, -1, 0L, s4, by7, by8, n2, 0, by2);
            return bh2;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public void ak(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            byte by3 = gm2.b().readByte();
            byte by4 = gm2.b().readByte();
            byte by5 = 0;
            t t2 = ax.ak;
            if (by3 == 0) {
                fm.a(by4, t2);
                if (by4 == 3) {
                    by5 = gm2.b().readByte();
                    int n2 = gm2.b().readByte();
                    for (int i2 = 0; i2 < n2; ++i2) {
                        bh bh2 = this.aV(gm2);
                        t2.a(bh2);
                    }
                } else if (by4 == 9) {
                    cj cj2;
                    int n3;
                    by5 = gm2.b().readByte();
                    int n4 = gm2.b().readByte();
                    for (n3 = 0; n3 < n4; ++n3) {
                        cj2 = this.aU(gm2);
                        t2.a(cj2);
                    }
                    if (cy.al) {
                        for (n3 = 0; n3 < ax.ak.a(); ++n3) {
                            cj2 = (cj)t2.a(n3);
                            ch ch2 = (ch)bj.a(cj2.V, (byte)9);
                            if (er.y != null && er.y.z == 14 && dz.aM == 0) {
                                s.a(" Id item pet in MsgDialog = " + dz.aL.V);
                                if (dz.aL.V == cj2.V) {
                                    dz.aL = cj2;
                                }
                            }
                            if (ch2 != null) continue;
                            ch ch3 = ch.a((short)cj2.aD, cj2.V, cj2.aC, cj2.aB);
                            cy.a(ch3);
                        }
                    }
                }
            } else if (by3 == 1) {
                if (by4 == 3) {
                    by5 = gm2.b().readByte();
                    bh bh3 = this.aV(gm2);
                    ax ax2 = ax.a(by5, (short)bh3.V, t2);
                    if (ax2 == null) {
                        t2.a(bh3);
                    } else {
                        t2.a(bh3, t2.c(ax2));
                    }
                } else if (by4 == 9) {
                    by5 = gm2.b().readByte();
                    cj cj3 = this.aU(gm2);
                    ax ax3 = ax.a(by5, (short)cj3.V, t2);
                    if (ax3 == null) {
                        t2.a(cj3);
                    } else {
                        t2.a(cj3, t2.c(ax3));
                    }
                    if (cy.al) {
                        ch ch4 = ch.a((short)cj3.aD, cj3.V, cj3.aC, cj3.aB);
                        cy.a(ch4);
                    }
                }
            } else if (by3 == 2) {
                ch ch5;
                cj cj4;
                short s2;
                by5 = gm2.b().readByte();
                ax ax4 = ax.a(by5, s2 = gm2.b().readShort(), t2);
                if (ax4 != null) {
                    t2.d(ax4);
                }
                if ((cj4 = (cj)ax4) != null && cj4.aD >= 0 && (ch5 = (ch)bj.a_(cj4.V, 9)) != null) {
                    cy.k.d(ch5);
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void al(gm gm2) {
        try {
            er.l();
            this.a = gm2.b().readShort();
            this.b = gm2.b().readByte();
            String string = gm2.b().readUTF();
            t t2 = new t("ReadMessenge vec4");
            t2.a(new eo("Ok", 2, 1, (ez)this));
            t2.a(new eo(fr.aC, 2, 0, (ez)this));
            er.a(string, t2);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void a(gm gm2, t t2, byte by2) {
        block56: {
            try {
                byte by3;
                byte by4;
                byte by5;
                block57: {
                    block59: {
                        int n2;
                        block58: {
                            s.a("<<<<<<<<< update inventory >>>>>>>>>>>>");
                            fm.e = false;
                            if (by2 == 9) {
                                cm.B = gm2.b().readByte();
                            }
                            by5 = gm2.b().readByte();
                            by4 = gm2.b().readByte();
                            if (by2 == 0) {
                                long l2 = gm2.b().readLong();
                                n2 = gm2.b().readInt();
                                cy.g.bR = l2;
                                cy.g.bQ = n2;
                            }
                            by3 = 0;
                            if (by5 == 0) {
                                fm.a(by4, t2);
                                if (by4 == 4) {
                                    by3 = gm2.b().readByte();
                                    byte by6 = gm2.b().readByte();
                                    for (n2 = 0; n2 < by6; ++n2) {
                                        short s2 = gm2.b().readShort();
                                        short s3 = gm2.b().readShort();
                                        byte by7 = gm2.b().readByte();
                                        byte by8 = gm2.b().readByte();
                                        fm fm2 = (fm)fm.W.a("" + s2);
                                        s.a("content=" + fm2.p);
                                        bh bh2 = new bh(s2, fm2.b, fm2.c, fm2.p, s3, by3, fm2.n, fm2.o, fm2.m, by7, by8);
                                        t2.a(bh2);
                                    }
                                    if (by2 == 0) {
                                        bh.a((byte)1, false);
                                        bh.a((byte)0, false);
                                    }
                                } else if (by4 == 3) {
                                    by3 = gm2.b().readByte();
                                    byte by9 = gm2.b().readByte();
                                    s.a("size item=" + by9);
                                    for (n2 = 0; n2 < by9; ++n2) {
                                        int n3;
                                        byte by10;
                                        int n4;
                                        String string = gm2.b().readUTF();
                                        byte by11 = gm2.b().readByte();
                                        short s4 = gm2.b().readShort();
                                        byte by12 = gm2.b().readByte();
                                        short s5 = gm2.b().readShort();
                                        byte by13 = gm2.b().readByte();
                                        short s6 = gm2.b().readShort();
                                        byte by14 = gm2.b().readByte();
                                        byte by15 = gm2.b().readByte();
                                        byte by16 = gm2.b().readByte();
                                        int n5 = gm2.b().readByte();
                                        bg[] bgArray = new bg[n5];
                                        for (n4 = 0; n4 < n5; ++n4) {
                                            by10 = gm2.b().readUnsignedByte();
                                            n3 = gm2.b().readInt();
                                            bgArray[n4] = new bg(by10, n3);
                                        }
                                        n4 = gm2.b().readInt();
                                        by10 = gm2.b().readByte();
                                        n3 = gm2.b().readByte();
                                        int n6 = -1;
                                        String string2 = "-1";
                                        if (n3 == 1) {
                                            n6 = gm2.b().readInt();
                                            string2 = gm2.b().readUTF();
                                        }
                                        byte by17 = gm2.b().readByte();
                                        bh bh3 = null;
                                        bh3 = new bh(s4, string, s5, by13, by14, by11, by3, bgArray, by12, false, -1, 0L, s6, by15, by16, n4, 0, by10, n6, Long.parseLong(string2));
                                        bh3.b(by17);
                                        t2.a(bh3);
                                    }
                                } else if (by4 == 5) {
                                    by3 = gm2.b().readByte();
                                    byte by18 = gm2.b().readByte();
                                    s.a("size item quest=" + by18);
                                    for (n2 = 0; n2 < by18; ++n2) {
                                        short s7 = gm2.b().readShort();
                                        String string = gm2.b().readUTF();
                                        short s8 = gm2.b().readShort();
                                        String string3 = fr.eK;
                                        byte by19 = gm2.b().readByte();
                                        byte by20 = gm2.b().readByte();
                                        bh bh4 = new bh(s7, string, (int)s8, string3, by19, by20);
                                        t2.a(bh4);
                                    }
                                } else if (by4 == 7) {
                                    by3 = gm2.b().readByte();
                                    byte by21 = gm2.b().readByte();
                                    s.a("size material=" + by21);
                                    for (n2 = 0; n2 < by21; ++n2) {
                                        bh bh5;
                                        short s9 = gm2.b().readShort();
                                        short s10 = gm2.b().readShort();
                                        byte by22 = gm2.b().readByte();
                                        byte by23 = gm2.b().readByte();
                                        bh bh6 = ax.c(s9);
                                        if (bh6 != null) {
                                            bh5 = bh.b(s9, bh6.g, bh6.t, 7, bh6.q, bh6.Z, bh6.h, bh6.Y, bh6.B, s10, by22, by23);
                                            t2.a(bh5);
                                            continue;
                                        }
                                        bh5 = new bh();
                                        bh5.V = s9;
                                        bh5.N = s10;
                                        bh5.y = by22;
                                        bh5.z = by23;
                                        bh5.u = 7;
                                        ax.d(s9);
                                        t2.a(bh5);
                                    }
                                }
                                if (by2 == 0 && by4 != 3) {
                                    em.bA = true;
                                }
                                break block56;
                            }
                            if (by5 != 1) break block57;
                            if (by4 != 4) break block58;
                            by3 = gm2.b().readByte();
                            short s11 = gm2.b().readShort();
                            n2 = gm2.b().readShort();
                            byte by24 = gm2.b().readByte();
                            byte by25 = gm2.b().readByte();
                            ax ax2 = ax.a(by3, s11, t2);
                            if (ax2 != null) {
                                ax2.N = n2;
                                ax2.y = by24;
                                ax2.z = by25;
                            } else {
                                fm fm3 = (fm)fm.W.a("" + s11);
                                bh bh7 = new bh(s11, fm3.b, fm3.c, fm3.p, n2, by3, fm3.n, fm3.o, fm3.m, by24, by25);
                                t2.a(bh7);
                            }
                            if (by2 != 0) break block59;
                            bh.a((byte)1, false);
                            bh.a((byte)0, false);
                            if (!cy.s.c_(1, 5)) break block59;
                            ++cy.s.b;
                            cy.s.e();
                            break block59;
                        }
                        if (by4 == 3) {
                            int n7;
                            by3 = gm2.b().readByte();
                            String string = gm2.b().readUTF();
                            n2 = gm2.b().readByte();
                            short s12 = gm2.b().readShort();
                            ax ax3 = ax.a(by3, s12, t2);
                            byte by26 = gm2.b().readByte();
                            short s13 = gm2.b().readShort();
                            byte by27 = gm2.b().readByte();
                            short s14 = gm2.b().readShort();
                            byte by28 = gm2.b().readByte();
                            byte by29 = gm2.b().readByte();
                            byte by30 = gm2.b().readByte();
                            int n8 = gm2.b().readByte();
                            bg[] bgArray = new bg[n8];
                            for (n7 = 0; n7 < n8; ++n7) {
                                bgArray[n7] = new bg(gm2.b().readUnsignedByte(), gm2.b().readInt());
                            }
                            n7 = gm2.b().readInt();
                            byte by31 = gm2.b().readByte();
                            byte by32 = gm2.b().readByte();
                            int n9 = -1;
                            String string4 = "-1";
                            if (by32 == 1) {
                                n9 = gm2.b().readInt();
                                string4 = gm2.b().readUTF();
                            }
                            byte by33 = gm2.b().readByte();
                            bh bh8 = bh.a(s12, string, s13, by27, by28, n2, by3, bgArray, by26, false, (short)-1, 0L, s14, by29, by30, n7, (byte)0, by31, n9, Long.parseLong(string4));
                            bh8.b(by33);
                            if (ax3 == null) {
                                t2.a(bh8);
                            } else {
                                t2.a(bh8, t2.c(ax3));
                            }
                        } else if (by4 == 9) {
                            by3 = gm2.b().readByte();
                            cj cj2 = this.aU(gm2);
                            ax ax4 = ax.a(by3, (short)cj2.V, t2);
                            if (ax4 == null) {
                                t2.a(cj2);
                            } else {
                                s.a("replace pet");
                                t2.a(cj2, t2.c(ax4));
                            }
                        } else if (by4 == 5) {
                            by3 = gm2.b().readByte();
                            short s15 = gm2.b().readShort();
                            String string = gm2.b().readUTF();
                            short s16 = gm2.b().readShort();
                            String string5 = fr.eK;
                            byte by34 = gm2.b().readByte();
                            byte by35 = gm2.b().readByte();
                            ax ax5 = ax.a(by3, s15, t2);
                            if (ax5 == null) {
                                bh bh9 = new bh(s15, string, (int)s16, string5, by34, by35);
                                t2.a(bh9);
                            } else {
                                ax5.N = s16;
                                ax5.y = by34;
                                ax5.z = by35;
                            }
                        } else if (by4 == 7) {
                            bh bh10;
                            by3 = gm2.b().readByte();
                            short s17 = gm2.b().readShort();
                            n2 = gm2.b().readShort();
                            byte by36 = gm2.b().readByte();
                            byte by37 = gm2.b().readByte();
                            ax ax6 = ax.a(by3, s17, t2);
                            if (ax6 != null) {
                                ax6.N = n2;
                                ax6.y = by36;
                                ax6.z = by37;
                            } else {
                                bh bh11 = ax.c(s17);
                                if (bh11 != null) {
                                    ax6 = bh.b(s17, bh11.g, bh11.t, 7, bh11.q, bh11.Z, bh11.h, bh11.z, bh11.B, (short)n2, by36, by37);
                                    t2.a(ax6);
                                } else {
                                    bh10 = new bh();
                                    bh10.V = s17;
                                    bh10.N = n2;
                                    bh10.y = by36;
                                    bh10.z = by37;
                                    bh10.u = 7;
                                    ax.d(s17);
                                    t2.a(bh10);
                                }
                            }
                            if (by2 == 0) {
                                for (int i2 = 0; i2 < el.br.length; ++i2) {
                                    ax ax7;
                                    bh10 = ax.c(el.br[i2]);
                                    int n10 = 0;
                                    if (bh10 != null && (ax7 = ax.a(bh10.u, (short)bh10.V)) != null) {
                                        n10 = ax7.N;
                                    }
                                    el.bq[i2] = n10;
                                }
                            }
                        }
                    }
                    if (by2 == 0) {
                        if (cy.s.a == 1 && cy.s.b == 5) {
                            ++cy.s.b;
                            cy.s.e();
                        }
                        if (by4 != 3) {
                            em.bA = true;
                        }
                    }
                    break block56;
                }
                if (by5 == 2) {
                    short s18;
                    by3 = gm2.b().readByte();
                    ax ax8 = ax.a(by3, s18 = gm2.b().readShort(), t2);
                    if (ax8 != null) {
                        t2.d(ax8);
                    }
                    if (by2 == 0) {
                        if (by4 == 4) {
                            bh.a((byte)1, false);
                            bh.a((byte)0, false);
                        } else if (by4 == 7 && by2 == 0) {
                            for (int i3 = 0; i3 < el.br.length; ++i3) {
                                ax ax9;
                                bh bh12 = ax.c(el.br[i3]);
                                int n11 = 0;
                                if (bh12 != null && (ax9 = ax.a(bh12.u, (short)bh12.V)) != null) {
                                    n11 = ax9.N;
                                }
                                el.bq[i3] = n11;
                            }
                        }
                    }
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        fm.e = true;
        dx.aC = 0;
    }

    public void am(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            if (by2 == 0) {
                short s2 = gm2.b().readShort();
                byte by3 = gm2.b().readByte();
                if (by3 == 3) {
                    ax ax2 = ax.a((int)by3, s2);
                    if (ax2 != null && el.bC == 0) {
                        el.bm = bh.a(s2, ax2.i, ax2.t, ax2.A, ax2.U, ax2.T, by3, ax2.j, ax2.ab, false, ax2.v, ax2.q, (short)ax2.ac, ax2.y, ax2.z, 0, (byte)0, (byte)0);
                    }
                } else {
                    el.bE = true;
                }
                el.bB = el.bC == 0 ? (el.bA = gm2.b().readUTF()) : gm2.b().readUTF();
            } else if (by2 == 1) {
                byte by4 = gm2.b().readByte();
                if (by4 == 3) {
                    el.bm = null;
                } else {
                    el.bE = false;
                }
                el.bB = el.bC == 0 ? (el.bA = gm2.b().readUTF()) : gm2.b().readUTF();
            } else if (by2 == 2) {
                er.l();
                el.bC = 1;
                el.bD = gm2.b().readByte();
                el.bO = gm2.b().readUTF();
                s.c("thanh cong hay that bai=" + el.bD);
            } else if (by2 == 3) {
                er.l();
                String string = gm2.b().readUTF();
                er.t.a(null, string, fn.H, (byte)2, false, 0);
            } else if (by2 == 4) {
                short s3 = gm2.b().readShort();
                short s4 = gm2.b().readShort();
                String string = gm2.b().readUTF();
                byte by5 = gm2.b().readByte();
                ax ax3 = ax.a((int)by5, s3);
                if (ax3 != null) {
                    short s5;
                    bh bh2;
                    el.bm = bh.a(s3, ax3.i, ax3.t, ax3.A, ax3.U, ax3.T, by5, ax3.j, ax3.ab, false, ax3.v, ax3.q, (short)ax3.ac, ax3.y, ax3.z, 0, (byte)0, (byte)0);
                    el.bm.az = null;
                    el.bm.L = s.a(string, "|");
                    bh bh3 = ax.c(el.bm.V);
                    if (bh3 != null) {
                        el.bm.g = bh3.g;
                    }
                    if ((bh2 = ax.c(s5 = s4)) != null) {
                        if (bh2.k()) {
                            el.bm.az = bh2.m();
                        }
                    } else {
                        bh bh4 = new bh();
                        bh4.V = s5;
                        bh4.u = 7;
                        el.bm.az = bh4;
                    }
                }
            } else if (by2 == 5) {
                er.l();
                el.bC = 1;
                el.bD = gm2.b().readByte();
                el.bO = gm2.b().readUTF();
            } else if (by2 == 6) {
                el.bm = null;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void an(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            if (by2 == 0) {
                short s2 = gm2.b().readShort();
                byte by3 = gm2.b().readByte();
                ax ax2 = ax.a(3, s2);
                if (ax2 != null) {
                    if (by3 == 1) {
                        el.bn = bh.a(s2, ax2.i, ax2.t, ax2.A, ax2.U, ax2.T, 3, ax2.j, ax2.ab, false, ax2.v, ax2.q, (short)ax2.ac, ax2.y, ax2.z, 0, (byte)0, (byte)0);
                    } else if (by3 == 0) {
                        el.bo = bh.a(s2, ax2.i, ax2.t, ax2.A, ax2.U, ax2.T, 3, ax2.j, ax2.ab, false, ax2.v, ax2.q, (short)ax2.ac, ax2.y, ax2.z, 0, (byte)0, (byte)0);
                    }
                } else {
                    s.a("k le no null=");
                }
            } else if (by2 == 1) {
                er.l();
                short s3 = gm2.b().readShort();
                if (el.bn == null || el.bo == null) {
                    return;
                }
                t t2 = new t("ReadMessenge menu3");
                t2.a(new eo(fr.gi, 4, this));
                er.t.a(t2, fr.gj + el.bn.g + fr.gk + el.bo.g + "? " + fr.gh + ": " + s3 + " " + fr.cm + ".", fn.H, (byte)2, false, 0);
            } else if (by2 == 2) {
                er.l();
                el.bO = gm2.b().readUTF();
                el.bC = 1;
            } else if (by2 == 3) {
                er.l();
                String string = gm2.b().readUTF();
                er.t.a(null, string, fn.H, (byte)2, false, 0);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void ao(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            if (by2 == 0) {
                String string = gm2.b().readUTF();
                short s2 = gm2.b().readShort();
                er.j.a(string, (byte)4, fr.fq, s2);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void ap(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            bj bj2 = bj.a(by2, (byte)2);
            if (bj2 == null || bj2.dg) {
                return;
            }
            String string = gm2.b().readUTF();
            bj.cM = m.a(string, "\b");
            bj.cN = 0;
            t t2 = new t("ReadMessenge menu2");
            eo eo2 = new eo(fr.af, 3, by2, (ez)this);
            t2.a(eo2);
            er.t.a(t2, bj.cM[0], (int)by2, (byte)2, false, 2);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aq(gm gm2) {
        block36: {
            try {
                byte by2 = gm2.b().readByte();
                String string = "";
                String string2 = "";
                long l2 = 0L;
                int n2 = 0;
                byte by3 = 122;
                short s2 = 0;
                block1 : switch (by2) {
                    case 10: {
                        string = gm2.b().readUTF();
                        er.j.a(string, (byte)5, fr.fz, 0);
                        break;
                    }
                    case 14: {
                        string = gm2.b().readUTF();
                        short s3 = gm2.b().readShort();
                        by3 = gm2.b().readByte();
                        l2 = gm2.b().readLong();
                        n2 = gm2.b().readInt();
                        er.a(fr.fO + ": " + string + " " + fr.ai + s3 + "\n" + fr.fP + bc.a(by3) + "\n" + fr.fF + fr.cl + ": " + l2 + "\n" + fr.fF + fr.cm + ": " + n2);
                        break;
                    }
                    case 15: {
                        byte by4 = gm2.b().readByte();
                        byte by5 = gm2.b().readByte();
                        if (by5 == 0) {
                            int n3 = gm2.b().readInt();
                            s2 = gm2.b().readShort();
                            string2 = gm2.b().readUTF();
                            string = gm2.b().readUTF();
                            short s4 = gm2.b().readShort();
                            short s5 = gm2.b().readShort();
                            short s6 = gm2.b().readShort();
                            short s7 = gm2.b().readShort();
                            short s8 = gm2.b().readShort();
                            String string3 = gm2.b().readUTF();
                            String string4 = gm2.b().readUTF();
                            String string5 = gm2.b().readUTF();
                            l2 = gm2.b().readLong();
                            n2 = gm2.b().readInt();
                            byte by6 = gm2.b().readByte();
                            bo[] boArray = null;
                            if (by6 > 0) {
                                boArray = new bo[by6];
                                for (int i2 = 0; i2 < boArray.length; ++i2) {
                                    boArray[i2] = new bo(gm2.b().readByte(), gm2.b().readByte(), gm2.b().readUTF());
                                }
                            }
                            if (by4 == 0) {
                                if (cy.g.dm == null) {
                                    cy.g.dm = new bc(n3, s2, string2, 122);
                                }
                                cy.g.dm.a(string, s4, s5, s6, s7, s8, string4, string5, string3, l2, n2, boArray);
                                if (er.p == null) {
                                    er.p = new cv();
                                }
                                er.p.a(cy.g.dm, by4);
                                er.p.a(er.b);
                            } else {
                                bc bc2 = new bc(n3, s2, string2, 122);
                                bc2.a(string, s4, s5, s6, s7, s8, string4, string5, string3, l2, n2, boArray);
                                if (er.p == null) {
                                    er.p = new cv();
                                }
                                er.p.a(bc2, by4);
                                er.p.a(er.b);
                            }
                            er.l();
                            break;
                        }
                        if (by5 == 1) {
                            if (cy.g.dm == null) break;
                            cy.g.dm.n = gm2.b().readLong();
                            cy.g.dm.l = gm2.b().readInt();
                            break;
                        }
                        if (by5 == 2) {
                            if (cy.g.dm == null) break;
                            cy.g.dm.g = gm2.b().readUTF();
                            cv.a = true;
                            break;
                        }
                        if (by5 != 3 || cy.g.dm == null) break;
                        cy.g.dm.e = gm2.b().readUTF();
                        cv.a = true;
                        break;
                    }
                    case 19: {
                        short s9 = gm2.b().readShort();
                        String string6 = gm2.b().readUTF();
                        int n4 = gm2.b().readInt();
                        if (n4 != -1) {
                            string = gm2.b().readUTF();
                            string2 = gm2.b().readUTF();
                            s2 = gm2.b().readShort();
                            by3 = gm2.b().readByte();
                        }
                        bj bj2 = null;
                        if (s9 != 32000 && (bj2 = bj.a(s9, (byte)0)) != null) {
                            if (n4 == -1) {
                                if (bj2.dm != null) {
                                    bj2.dm.W = true;
                                }
                            } else if (bj2.dm == null) {
                                bj2.dm = new bc(n4, s2, string2, by3);
                            } else {
                                bj2.dm.b = n4;
                                bj2.dm.a = s2;
                                bj2.dm.c = string2.toUpperCase();
                                bj2.dm.o = by3;
                            }
                        }
                        if (er.b != db.b() || db.b().P != 4) break;
                        for (int i3 = 0; i3 < db.b().b.a(); ++i3) {
                            bj bj3 = (bj)db.b().b.a(i3);
                            if (bj3.cX.compareTo(string6) != 0) continue;
                            if (bj3.dm != null) {
                                if (n4 == -1) {
                                    bj3.dm.o = (byte)121;
                                    break block1;
                                }
                                bj3.dm.o = by3;
                                break block1;
                            }
                            break block36;
                        }
                        break;
                    }
                    case 20: {
                        String string7 = gm2.b().readUTF();
                        er.a(string7);
                        break;
                    }
                    case 21: {
                        byte by7 = gm2.b().readByte();
                        if (by7 == 3) {
                            ax.al.b();
                            int n5 = gm2.b().readShort();
                            for (int i4 = 0; i4 < n5; ++i4) {
                                short s10 = gm2.b().readShort();
                                short s11 = gm2.b().readShort();
                                fm fm2 = (fm)fm.W.a("" + s10);
                                bh bh2 = new bh(s10, fm2.b, fm2.c, fm2.p, s11, 4, fm2.n, fm2.o, fm2.m, 0, 0);
                                ax.al.a(bh2);
                            }
                            t t2 = new t("ReadMessenge vec3");
                            em em2 = new em(ax.al, 12, fr.fT, -1, em.aQ);
                            t2.a(em2);
                            er.C = new dm();
                            er.C.a = 0;
                            er.C.a(t2);
                            er.C.a(cy.b());
                            er.l();
                            break;
                        }
                        if (by7 == 2) {
                            short s12 = gm2.b().readShort();
                            ax ax2 = ax.a(4, s12, ax.al);
                            if (ax2 != null) {
                                ax.al.d(ax2);
                            }
                            break;
                        }
                        if (by7 != 0) break;
                        short s13 = gm2.b().readShort();
                        short s14 = gm2.b().readShort();
                        ax ax3 = ax.a(4, s13, ax.al);
                        if (ax3 != null) {
                            ax3.N = s14;
                            break;
                        }
                        fm fm3 = (fm)fm.W.a("" + s13);
                        bh bh3 = new bh(s13, fm3.b, fm3.c, fm3.p, s14, 4, fm3.n, fm3.o, fm3.m, 0, 0);
                        ax.al.a(bh3);
                        break;
                    }
                    case 22: {
                        if (cy.g.dm == null) break;
                        cy.g.dm.p = gm2.b().readByte();
                        cy.g.dm.q = gm2.b().readShort();
                    }
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    public void ar(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            short s2 = gm2.b().readShort();
            short s3 = gm2.b().readShort();
            byte by3 = gm2.b().readByte();
            bj bj2 = bj.a(by3, (byte)2);
            if (bj2 != null && !bj2.dg) {
                bj2.bD = s2;
                bj2.bE = s3;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void as(gm gm2) {
        try {
            int n2;
            er.l();
            this.a = gm2.b().readShort();
            this.b = gm2.b().readByte();
            String string = gm2.b().readUTF();
            int n3 = gm2.b().readByte();
            String[] stringArray = new String[n3];
            String[] stringArray2 = new String[n3];
            byte by2 = 1;
            byte[] byArray = new byte[n3];
            for (n2 = 0; n2 < n3; ++n2) {
                stringArray[n2] = gm2.b().readUTF();
                byArray[n2] = gm2.b().readByte();
                stringArray2[n2] = "";
            }
            try {
                for (n2 = 0; n2 < n3; ++n2) {
                    stringArray2[n2] = gm2.b().readUTF();
                }
                by2 = gm2.b().readByte();
            }
            catch (Exception exception) {
                // empty catch block
            }
            er.a(stringArray, new eo("OK", 1), this.b, this.a, string, stringArray2, by2);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void at(gm gm2) {
        try {
            String string = gm2.b().readUTF();
            byte by2 = gm2.b().readByte();
            if (by2 == 0) {
                er.c(string);
            } else if (by2 == 1) {
                er.b(string);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void au(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            byte by3 = gm2.b().readByte();
            short s2 = gm2.b().readShort();
            short s3 = gm2.b().readShort();
            byte by4 = gm2.b().readByte();
            short s4 = gm2.b().readShort();
            bj bj2 = bj.a(s2, by3);
            s.a("Effect from server type = " + bj2.cX);
            if (by2 >= 0 && bj2 != null && !bj2.dg) {
                switch (by2) {
                    case 0: {
                        cy.a(38, bj2.bg, bj2.bh - 20);
                        break;
                    }
                    case 1: {
                        for (int i2 = 0; i2 < fc.b.a(); ++i2) {
                            ae ae2 = (ae)fc.b.a(i2);
                            if (ae2.cS != 85 || ae2.dl == null || ae2.dl.cP != s2) continue;
                            if (s3 == 0) {
                                ae2.dt = true;
                            }
                            return;
                        }
                        cy.a(85, bj2.bg, bj2.bh, (int)s3, s2, by3);
                        break;
                    }
                    case 2: {
                        for (int i3 = 0; i3 < fc.b.a(); ++i3) {
                            ae ae3 = (ae)fc.b.a(i3);
                            if (ae3.cS != 87 || ae3.dl == null || ae3.dl.cP != s2 || s3 != 0) continue;
                            ae3.dt = true;
                            return;
                        }
                        cy.a(87, bj2.bg, bj2.bh, (int)s3, s2, by3);
                        break;
                    }
                    case 3: {
                        cy.a(43, bj2.bg, bj2.bh);
                        if (by4 <= 0) break;
                        ge.K = by4;
                        break;
                    }
                    case 4: {
                        cy.b(94, bj2.bg, bj2.bh, s3, s2, by3, s4, (byte)1, false);
                        if (by4 <= 0) break;
                        ge.K = by4;
                        break;
                    }
                    case 5: {
                        cy.b(100, bj2.bg, bj2.bh, s3, s2, by3, s4, (byte)1, false);
                        if (by4 <= 0) break;
                        ge.K = by4;
                        break;
                    }
                    case 6: {
                        cy.b(101, bj2.bg, bj2.bh, s3, s2, by3, s4, (byte)1, false);
                        if (by4 <= 0) break;
                        ge.K = by4;
                        break;
                    }
                    case 7: {
                        cy.b(102, bj2.bg, bj2.bh, s3, s2, by3, s4, (byte)1, false);
                        if (by4 <= 0) break;
                        ge.K = by4;
                        break;
                    }
                    case 8: {
                        cy.b(107, bj2.bg, bj2.bh, s3, s2, by3, s4, (byte)1, false);
                        if (by4 <= 0) break;
                        ge.K = by4;
                        break;
                    }
                    case 9: {
                        bj2.n();
                        cy.b(103, bj2.bg, bj2.bh, s3, s2, by3, s4, (byte)1, false);
                        if (by4 <= 0) break;
                        ge.K = by4;
                        break;
                    }
                    case 10: {
                        bj2.e(12, (int)s3);
                        if (by4 <= 0) break;
                        ge.K = by4;
                        break;
                    }
                    case 11: {
                        bj2.e(13, (int)s3);
                        if (by4 <= 0) break;
                        ge.K = by4;
                        break;
                    }
                    case 12: {
                        bj2.e(11, (int)s3);
                        if (by4 <= 0) break;
                        ge.K = by4;
                        break;
                    }
                    case 13: {
                        bj2.e(14, (int)s3);
                        if (by4 <= 0) break;
                        ge.K = by4;
                    }
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void av(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            if (by2 == -1) {
                for (int i2 = 0; i2 < cy.r.a(); ++i2) {
                    u u2 = (u)cy.r.a(i2);
                    if (u2.g != 0 && u2.g != 2 && u2.g != 1 && u2.g != 4) continue;
                    u2.b();
                }
            } else {
                short s2 = gm2.b().readShort();
                short s3 = gm2.b().readShort();
                if (s3 == 0) {
                    for (int i3 = 0; i3 < cy.r.a(); ++i3) {
                        u u3 = (u)cy.r.a(i3);
                        if (u3.g != by2) continue;
                        u3.m = true;
                        return;
                    }
                } else if (by2 == 0 || by2 == 2 || by2 == 1 || by2 == 4) {
                    for (int i4 = 0; i4 < cy.r.a(); ++i4) {
                        u u4 = (u)cy.r.a(i4);
                        if (u4.g != by2) continue;
                        u4.m = true;
                        break;
                    }
                    cy.a(by2, true, (int)s2, (int)s3);
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aw(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            short s2 = gm2.b().readShort();
            String string = gm2.b().readUTF();
            byte by3 = gm2.b().readByte();
            bj bj2 = bj.a(s2, by2);
            if (bj2 != null && !bj2.dg) {
                cy.a(string, bj2.bg, bj2.bh - bj2.bm / 2, 8, (int)by3, (int)s2);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void ax(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            if (by2 == 0) {
                int n2;
                int n3;
                el.bx = gm2.b().readInt();
                el.bw = gm2.b().readUTF();
                el.bu = gm2.b().readInt();
                el.by = gm2.b().readShort();
                el.bv = gm2.b().readInt();
                int n4 = gm2.b().readByte();
                el.bt = new dq[n4];
                for (n3 = 0; n3 < n4; ++n3) {
                    short s2 = gm2.b().readShort();
                    n2 = gm2.b().readShort();
                    el.bt[n3] = new dq(s2, (short)n2);
                }
                el.bs = new int[n4];
                for (n3 = 0; n3 < el.bt.length; ++n3) {
                    ax ax2;
                    bh bh2 = ax.c(el.bt[n3].a);
                    n2 = 0;
                    if (bh2 != null && (ax2 = ax.a(bh2.u, (short)bh2.V)) != null) {
                        n2 = ax2.N;
                    }
                    el.bs[n3] = n2;
                }
            } else if (by2 == 1) {
                String string = gm2.b().readUTF();
                el.bp = null;
                t t2 = new t("ReadMessenge vec12");
                em em2 = new em(ax.ai, 0, fr.ek, -1, em.aX);
                t2.a(em2);
                el el2 = null;
                el2 = new el(string, el.aT);
                t2.a(el2);
                er.C = new dm();
                er.C.a = 1;
                er.C.a(t2);
                er.C.a(cy.b());
                er.l();
                ((dx)el2).b();
            } else if (by2 == 2) {
                short s3 = gm2.b().readShort();
                if (s3 == -1) {
                    el.bp = null;
                } else {
                    ax ax3 = ax.a(3, s3);
                    if (ax3 != null && el.bC == 0) {
                        el.bp = bh.a(s3, ax3.i, ax3.t, ax3.A, ax3.U, ax3.T, 3, ax3.j, ax3.ab, false, ax3.v, ax3.q, (short)ax3.ac, ax3.y, ax3.z, 0, (byte)0, (byte)0);
                    }
                }
            } else if (by2 == 5) {
                er.l();
                el.bO = gm2.b().readUTF();
                el.bz = gm2.b().readShort();
                el.bC = 1;
            } else if (by2 == 4) {
                er.l();
                String string = gm2.b().readUTF();
                er.t.a(null, string, fn.H, (byte)2, false, 0);
            } else if (by2 == 6) {
                el.bp = null;
                el.bt = null;
                el.bu = 0;
                el.bv = 0;
                el.bw = "";
                el.bx = 0;
                el.by = 0;
                el.bz = 0;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void ay(gm gm2) {
        s.a("<<<<<<<<< mo ruong >>>>>>>>>>>>");
        try {
            String string = gm2.b().readUTF();
            int n2 = gm2.b().readByte();
            bh[] bhArray = new bh[n2];
            for (int i2 = 0; i2 < n2; ++i2) {
                String string2 = gm2.b().readUTF();
                short by2 = gm2.b().readShort();
                int n3 = gm2.b().readInt();
                byte by3 = gm2.b().readByte();
                byte by4 = gm2.b().readByte();
                byte by5 = gm2.b().readByte();
                bhArray[i2] = new bh(string2, by2, n3, by3, by4, by5);
            }
            String string3 = gm2.b().readUTF();
            byte by6 = gm2.b().readByte();
            byte by7 = gm2.b().readByte();
            if (n2 == 0) {
                return;
            }
            er.a(string, string3, bhArray, by6, by7);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void az(gm gm2) {
        s.a("--------- Nhan message -57");
        try {
            er.Q = gm2.b().readShort();
            short s2 = gm2.b().readShort();
            er.k();
            dz.aI = 0;
            dz.aH = s2;
            s.a("==========" + er.Q);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void aA(gm gm2) {
        s.a(" -------------------- Nhan message - 54");
        try {
            er.Q = gm2.b().readShort();
            int n2 = gm2.b().readShort();
            int n3 = 0;
            for (int i2 = 0; i2 < n2; ++i2) {
                byte by2 = gm2.b().readByte();
                short s2 = gm2.b().readShort();
                int n4 = gm2.b().readInt();
                byte[] byArray = null;
                try {
                    boolean bl2 = false;
                    byArray = fa.a("img_data_char_" + by2 + "_" + s2);
                    if (byArray == null) {
                        bl2 = true;
                    } else {
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
                        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
                        short s3 = dataInputStream.readShort();
                        if (n4 != s3) {
                            bl2 = true;
                        }
                    }
                    if (!bl2) continue;
                    gr.a().a(by2, s2);
                    ++n3;
                    continue;
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
            if (n3 > 0) {
                er.k();
                dz.aI = 0;
                dz.aH = n3;
            }
            s.a("==========" + er.Q);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aB(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            switch (by2) {
                case 0: {
                    byte by3 = gm2.b().readByte();
                    short s2 = gm2.b().readShort();
                    bj bj2 = bj.a(s2, (byte)0);
                    if (bj2 == null) break;
                    bj2.fn = by3;
                    break;
                }
                case 1: {
                    byte by4 = gm2.b().readByte();
                    byte by5 = gm2.b().readByte();
                    short s3 = gm2.b().readShort();
                    short s4 = gm2.b().readShort();
                    bj bj3 = bj.a(s3, (byte)1);
                    if (bj3 == null) break;
                    bj3.a((int)by5, (int)s4, by4);
                    break;
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aC(gm gm2) {
        try {
            int n2 = gm2.b().readByte();
            s.a("size = " + n2);
            for (int i2 = 0; i2 < n2; ++i2) {
                byte by2 = gm2.b().readByte();
                byte by3 = gm2.b().readByte();
                short s2 = gm2.b().readShort();
                gb.P.a("" + by2, new Short(s2));
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aD(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            byte by3 = gm2.b().readByte();
            short s2 = gm2.b().readShort();
            short s3 = gm2.b().readShort();
            short s4 = gm2.b().readShort();
            byte by4 = gm2.b().readByte();
            byte by5 = gm2.b().readByte();
            byte by6 = gm2.b().readByte();
            byte by7 = gm2.b().readByte();
            byte by8 = gm2.b().readByte();
            byte by9 = gm2.b().readByte();
            bi bi2 = (bi)bj.a(s2, by3);
            block1 : switch (by2) {
                case 0: {
                    bi2.bq = 8;
                    bi2.bn = s3;
                    bi2.bo = s4;
                    bi2.ee = true;
                    break;
                }
                case 1: {
                    switch (by4) {
                        case 0: {
                            cy.a(38, bi2.bg, bi2.bh - 20);
                            break;
                        }
                        case 1: {
                            cy.a(85, bi2.bg, bi2.bh, (int)by5, s2, by3);
                            break;
                        }
                        case 2: {
                            cy.a(87, bi2.bg, bi2.bh, (int)by5, s2, by3);
                            break;
                        }
                        case 3: {
                            cy.a(36, bi2.bg, bi2.bh);
                        }
                    }
                    bi2.bg = s3;
                    bi2.bh = s4;
                    switch (by6) {
                        case 0: {
                            cy.a(38, bi2.bg, bi2.bh - 20);
                            break block1;
                        }
                        case 1: {
                            cy.a(85, bi2.bg, bi2.bh, (int)by7, s2, by3);
                            break block1;
                        }
                        case 2: {
                            cy.a(87, bi2.bg, bi2.bh, (int)by7, s2, by3);
                            break block1;
                        }
                        case 3: {
                            bi2.ee = true;
                        }
                    }
                    break;
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void aE(gm gm2) {
        try {
            short s2 = gm2.b().readShort();
            short s3 = gm2.b().readShort();
            short s4 = gm2.b().readShort();
            int n2 = gm2.b().readInt();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aF(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            if (by2 == 0) {
                ax.am.b();
                int n2 = gm2.b().readByte();
                for (int i2 = 0; i2 < n2; ++i2) {
                    short s2;
                    byte by3 = gm2.b().readByte();
                    if (by3 == 3) {
                        String string = gm2.b().readUTF();
                        s2 = gm2.b().readByte();
                        short s3 = gm2.b().readShort();
                        byte by4 = gm2.b().readByte();
                        short s4 = gm2.b().readShort();
                        byte by5 = gm2.b().readByte();
                        short s5 = gm2.b().readShort();
                        byte by6 = gm2.b().readByte();
                        int n3 = gm2.b().readByte();
                        bg[] bgArray = new bg[n3];
                        for (int i3 = 0; i3 < n3; ++i3) {
                            int n4 = gm2.b().readUnsignedByte();
                            int n5 = gm2.b().readInt();
                            bgArray[i3] = new bg(n4, n5);
                        }
                        bh bh2 = new bh(s3, string, s4, by5, by6, s2, by3, bgArray, by4, false, -1, 0L, s5, 0, 0, -1, 0, 0);
                        ax.am.a(bh2);
                        continue;
                    }
                    if (by3 == 4) {
                        short s6 = gm2.b().readShort();
                        s2 = gm2.b().readShort();
                        fm fm2 = (fm)fm.W.a("" + s6);
                        bh bh3 = new bh(s6, fm2.b, fm2.c, fm2.p, s2, 4, fm2.n, fm2.o, fm2.m, 0, 0);
                        ax.am.a(bh3);
                        continue;
                    }
                    if (by3 != 7) continue;
                    short s7 = gm2.b().readShort();
                    s2 = gm2.b().readShort();
                    bh bh4 = ax.c(s7);
                    if (bh4 != null) {
                        bh bh5 = bh.b(s7, bh4.g, bh4.t, 7, bh4.q, bh4.Z, bh4.h, bh4.Y, bh4.B, s2, (byte)0, (byte)0);
                        ax.am.a(bh5);
                        continue;
                    }
                    bh bh6 = new bh();
                    bh6.V = s7;
                    bh6.u = 7;
                    bh6.N = s2;
                    ax.am.a(bh6);
                }
                t t2 = new t("ReadMessenge vec13");
                eh eh2 = new eh(fr.gW, ax.am, 0);
                t2.a(eh2);
                er.C = new dm();
                er.C.a = 0;
                er.C.a(t2);
                er.C.a(cy.b());
                er.l();
            } else if (by2 == 1) {
                byte by7 = gm2.b().readByte();
                byte by8 = gm2.b().readByte();
                eh.a((byte)1);
                eh.b(by8);
                eh.aS = false;
                s.a("itemIndex = " + by7);
                s.a("posIndex = " + by8);
            } else if (by2 == 2) {
                byte by9 = gm2.b().readByte();
                if (by9 == 1) {
                    byte by10 = gm2.b().readByte();
                    byte by11 = gm2.b().readByte();
                    eh.b(by11);
                    eh.aT = true;
                } else {
                    byte by12 = gm2.b().readByte();
                    byte by13 = gm2.b().readByte();
                    eh.b(by12);
                    eh.aT = false;
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void aG(gm gm2) {
        try {
            String string = gm2.b().readUTF();
            String string2 = gm2.b().readUTF();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeUTF(string);
            dataOutputStream.writeUTF(string2);
            fa.a("user_pass", byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
            dd.u = string;
            dd.m.b(string);
            dd.n.b(string2);
            dd.o = string;
            dd.p = string2;
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aH(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            byte by3 = gm2.b().readByte();
            short s2 = gm2.b().readShort();
            byte by4 = gm2.b().readByte();
            cy.t.a(by2, by3, s2);
            if (by4 == 0) {
                long l2;
                cy.aj = l2 = gm2.b().readLong();
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void aI(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            if (by2 == 0) {
                short s2 = gm2.b().readShort();
                short s3 = gm2.b().readShort();
                bj bj2 = bj.a(s2, (byte)0);
                if (bj2 != null) {
                    bj2.ej = s3;
                }
            } else if (by2 == 1) {
                ew.a = true;
            } else if (by2 == 2) {
                short s4 = gm2.b().readShort();
                byte by3 = gm2.b().readByte();
                bj bj3 = bj.a(s4, (byte)1);
                if (bj3 != null && by3 != 0) {
                    bj3.a(by3, bj3.bg, bj3.bh, 0, 0, by3 == 57 ? 2 : 0, 0);
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aJ(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            switch (by2) {
                case 0: {
                    byte by3 = gm2.b().readByte();
                    if (by3 == 1) {
                        aa.x = true;
                        break;
                    }
                    aa.x = false;
                    break;
                }
                case 1: {
                    short s2 = gm2.b().readShort();
                    short s3 = gm2.b().readShort();
                    bj bj2 = bj.a(s3, (byte)0);
                    if (bj2 == null) break;
                    bj2.bP = s2;
                    break;
                }
                case 2: {
                    byte by4 = gm2.b().readByte();
                    short s4 = gm2.b().readShort();
                    bj bj3 = bj.a(s4, (byte)0);
                    if (bj3 == null) break;
                    if (by4 == 1) {
                        bj3.ek = true;
                        break;
                    }
                    bj3.ek = false;
                    break;
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aK(gm gm2) {
        try {
            int n2;
            int n3;
            int n4;
            short s2 = gm2.b().readShort();
            short s3 = gm2.b().readShort();
            short s4 = gm2.b().readShort();
            short s5 = gm2.b().readShort();
            byte by2 = gm2.b().readByte();
            byte by3 = gm2.b().readByte();
            byte by4 = gm2.b().readByte();
            byte by5 = gm2.b().readByte();
            byte by6 = gm2.b().readByte();
            String string = gm2.b().readUTF();
            String string2 = gm2.b().readUTF();
            byte by7 = gm2.b().readByte();
            byte by8 = gm2.b().readByte();
            byte[] byArray = new byte[by8];
            for (n4 = 0; n4 < byArray.length; ++n4) {
                byArray[n4] = (byte)gm2.b().readShort();
            }
            n4 = gm2.b().readShort();
            byte[] byArray2 = new byte[n4];
            for (n3 = 0; n3 < byArray2.length; ++n3) {
                byArray2[n3] = gm2.b().readByte();
            }
            n3 = gm2.b().readByte();
            byte[] byArray3 = new byte[n3];
            for (n2 = 0; n2 < byArray3.length; ++n2) {
                byArray3[n2] = gm2.b().readByte();
            }
            n2 = gm2.b().readByte();
            for (int i2 = 0; i2 < cy.k.a(); ++i2) {
                bj bj2 = (bj)cy.k.a(i2);
                if (!bj2.an() || bj2.cP != n2) continue;
                bj2.a(by7, s2, s3, by4, by5, by6, string, string2, s4, s5, by2, by3, byArray, byArray2, byArray3);
                return;
            }
            ca ca2 = new ca(by7, s2, s3, by4, by5, by6, string, string2, s4, s5, by2, by3, byArray, byArray2, byArray3);
            ca2.cP = n2;
            cy.k.a(ca2);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void aL(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            short s2 = gm2.b().readShort();
            cy.g.ev = true;
            if (by2 == 0) {
                cy.t.bi = true;
                dj.b().a(s2);
            } else if (by2 == 2) {
                dj.b().k = true;
            }
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    public void aM(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            switch (by2) {
                case 0: {
                    short s2 = gm2.b().readShort();
                    int n2 = gm2.b().readInt();
                    int n3 = gm2.b().readInt();
                    bj bj2 = bj.a(s2, (byte)0);
                    if (bj2 == null) break;
                    bj2.bF = n2;
                    bj2.bG = n3;
                    break;
                }
                case 1: {
                    byte by3 = gm2.b().readByte();
                    dh.aL = s.a() / 1000L + (long)by3;
                    break;
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aN(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            switch (by2) {
                case 1: {
                    short s2 = gm2.b().readShort();
                    String string = gm2.b().readUTF();
                    bj bj2 = cy.a(s2);
                    if (bj2 == null) break;
                    bj2.b(string);
                    break;
                }
                case 2: {
                    short s3 = gm2.b().readShort();
                    bj bj3 = cy.a(s3);
                    if (cy.g != null && s3 == cy.g.cP) {
                        ax.ao.b();
                        ax.an.b();
                    }
                    if (bj3 == null) break;
                    bj3.au();
                    break;
                }
                case 3: {
                    ax.an.b();
                    int n2 = gm2.b().readByte();
                    for (int i2 = 0; i2 < n2; ++i2) {
                        byte by3;
                        byte by4;
                        short s4;
                        byte by5 = gm2.b().readByte();
                        if (by5 == 3) {
                            byte by6;
                            s4 = gm2.b().readShort();
                            String string = gm2.b().readUTF();
                            by4 = gm2.b().readByte();
                            by3 = gm2.b().readByte();
                            short s5 = gm2.b().readShort();
                            byte by7 = gm2.b().readByte();
                            short s6 = gm2.b().readShort();
                            byte by8 = gm2.b().readByte();
                            byte by9 = gm2.b().readByte();
                            bg[] bgArray = new bg[by9];
                            for (by6 = 0; by6 < by9; ++by6) {
                                int n3 = gm2.b().readUnsignedByte();
                                int n4 = gm2.b().readInt();
                                bgArray[by6] = new bg(n3, n4);
                            }
                            by6 = gm2.b().readByte();
                            bh bh2 = bh.a(s4, string, s5, by7, by8, by4, 3, bgArray, by3, false, s4, 0L, s6, (byte)0, (byte)0, 0, by6, (byte)0);
                            bh2.K = true;
                            ax.an.a(bh2);
                        }
                        if (by5 == 7) {
                            s4 = gm2.b().readShort();
                            short s7 = gm2.b().readShort();
                            by4 = gm2.b().readByte();
                            by3 = gm2.b().readByte();
                            long l2 = gm2.b().readLong();
                            bh bh3 = ax.c(s4);
                            if (bh3 != null) {
                                bh bh4 = bh.b(s4, bh3.g, bh3.t, 7, l2, (byte)0, bh3.h, bh3.Y, bh3.B, s7, by4, by3);
                                bh4.K = true;
                                ax.an.a(bh4);
                            } else {
                                bh bh5 = new bh();
                                bh5.V = s4;
                                bh5.N = s7;
                                bh5.y = by4;
                                bh5.z = by3;
                                bh5.q = l2;
                                bh5.Z = 0;
                                bh5.K = true;
                                bh5.u = 7;
                                ax.d(s4);
                                ax.an.a(bh5);
                            }
                        }
                        if (by5 != 4) continue;
                        s4 = gm2.b().readShort();
                        short s8 = gm2.b().readShort();
                        long l3 = gm2.b().readInt();
                        fm fm2 = fm.b(s4);
                        if (fm2 == null) continue;
                        bh bh6 = new bh(fm2.a, fm2.b, fm2.c, fm2.p + ". " + fr.bt + " " + bh.a(l3) + " " + fr.cl, s8, 4, l3, fm2.o, fm2.m, 0, 0);
                        ax.an.a(bh6);
                    }
                    break;
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aO(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            switch (by2) {
                case 0: {
                    short s2 = gm2.b().readShort();
                    String string = gm2.b().readUTF();
                    bj bj2 = cy.b(s2);
                    if (bj2 == null) break;
                    bj2.c(string);
                    break;
                }
                case 1: {
                    short s3 = gm2.b().readShort();
                    short s4 = gm2.b().readShort();
                    cy.t.a = s3;
                    cy.t.b = s4;
                    break;
                }
                case 2: {
                    short s5 = gm2.b().readShort();
                    short s6 = gm2.b().readShort();
                    short s7 = gm2.b().readShort();
                    short s8 = gm2.b().readShort();
                    int n2 = gm2.b().readByte();
                    bj bj3 = cy.c(s5);
                    if (bj3 == null) break;
                    for (int i2 = 0; i2 < n2; ++i2) {
                        short s9 = gm2.b().readShort();
                        int n3 = gm2.b().readInt();
                        bj bj4 = cy.c(s9);
                        if (bj4 == null) continue;
                        cy.a(15, bj3, bj4, bj3.bg, bj3.bh, n3, s6, s7, (int)s8);
                    }
                    break;
                }
                case 3: {
                    break;
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aP(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            switch (by2) {
                case 0: {
                    int n2 = gm2.b().readInt();
                    String string = gm2.b().readUTF();
                    dh.bn = n2;
                    dh.bo = string;
                    break;
                }
                case 1: {
                    cy.an.b();
                    int n3 = gm2.b().readByte();
                    for (int i2 = 0; i2 < n3; ++i2) {
                        short s2 = gm2.b().readShort();
                        String string = gm2.b().readUTF();
                        if (s2 <= 0) continue;
                        cp cp2 = new cp(s2, string, er.ae / 2, er.aj + 10 + i2 * er.aj);
                        cy.an.a(cp2);
                    }
                    break;
                }
                case 2: {
                    int n4 = gm2.b().readByte();
                    if (n4 > 0) {
                        cy.as = new String[n4];
                        for (int i3 = 0; i3 < n4; ++i3) {
                            cy.as[i3] = gm2.b().readUTF();
                        }
                        break;
                    }
                    cy.as = null;
                    break;
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aQ(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            switch (by2) {
                case 0: {
                    el.bQ.b();
                    int n2 = gm2.b().readByte();
                    short s2 = gm2.b().readShort();
                    for (int i2 = 0; i2 < n2; ++i2) {
                        bh bh2 = ax.c(s2);
                        if (bh2 != null) {
                            el.bQ.a(bh2);
                            continue;
                        }
                        bh bh3 = new bh();
                        bh3.V = s2;
                        el.bm.u = 7;
                        el.bQ.a(bh3);
                    }
                    break;
                }
                case 1: {
                    el.bQ.b();
                    break;
                }
                case 2: {
                    er.l();
                    el.bC = 1;
                    el.bD = gm2.b().readByte();
                    el.bO = gm2.b().readUTF();
                    el.bQ.b();
                    short s3 = gm2.b().readShort();
                    byte by3 = gm2.b().readByte();
                    if (s3 == -1 || by3 != 7) break;
                    bh bh4 = ax.c(s3);
                    if (bh4 != null) {
                        el.bm = bh4;
                        break;
                    }
                    el.bm = new bh();
                    el.bm.V = s3;
                    el.bm.u = 7;
                    break;
                }
                case 3: {
                    int n2;
                    int n4;
                    er.l();
                    el.bC = 1;
                    el.bm = null;
                    el.bD = gm2.b().readByte();
                    el.bO = gm2.b().readUTF();
                    el.bQ.b();
                    if (el.bD != 3) break;
                    byte by5 = gm2.b().readByte();
                    String string = gm2.b().readUTF();
                    byte by6 = gm2.b().readByte();
                    short s4 = gm2.b().readShort();
                    byte by7 = gm2.b().readByte();
                    short s5 = gm2.b().readShort();
                    byte by8 = gm2.b().readByte();
                    short s6 = gm2.b().readShort();
                    byte by9 = gm2.b().readByte();
                    byte by10 = gm2.b().readByte();
                    byte by11 = gm2.b().readByte();
                    int n5 = gm2.b().readByte();
                    bg[] bgArray = new bg[n5];
                    for (n4 = 0; n4 < n5; ++n4) {
                        int by4 = gm2.b().readUnsignedByte();
                        n2 = gm2.b().readInt();
                        bgArray[n4] = new bg(by4, n2);
                    }
                    n4 = gm2.b().readInt();
                    byte by3 = gm2.b().readByte();
                    n2 = gm2.b().readByte();
                    int n3 = -1;
                    String string2 = "-1";
                    if (n2 == 1) {
                        n3 = gm2.b().readInt();
                        string2 = gm2.b().readUTF();
                    }
                    byte by4 = gm2.b().readByte();
                    bh bh2 = null;
                    bh2 = new bh(s4, string, s5, by8, by9, by6, by5, bgArray, by7, false, -1, 0L, s6, by10, by11, n4, 0, by3, n3, Long.parseLong(string2));
                    bh2.b(by4);
                    el.bm = bh2;
                    break;
                }
                case 4: {
                    int n7 = gm2.b().readByte();
                    el.bQ.b();
                    for (int i3 = 0; i3 < n7; ++i3) {
                        short s7 = gm2.b().readShort();
                        short s8 = gm2.b().readShort();
                        int n8 = 7;
                        if (s7 == -1 || n8 != 7) continue;
                        el.bc[i3] = gs.a(s7, s8);
                        el.bb[i3] = gs.b(s7, s8);
                        bh bh6 = ax.c(s7);
                        if (bh6 != null) {
                            el.bQ.a(bh6);
                            continue;
                        }
                        bh bh7 = new bh();
                        bh7.V = s7;
                        bh7.u = 7;
                        el.bQ.a(bh7);
                    }
                    break;
                }
                case 5: {
                    er.l();
                    el.bC = 1;
                    el.bm = null;
                    el.bD = gm2.b().readByte();
                    el.bO = gm2.b().readUTF();
                    el.bQ.b();
                    short s9 = gm2.b().readShort();
                    ax ax2 = ax.a(3, s9);
                    if (ax2 == null) break;
                    el.bm = bh.a(s9, ax2.i, ax2.t, ax2.A, ax2.U, ax2.T, 3, ax2.j, ax2.ab, false, ax2.v, ax2.q, (short)ax2.ac, ax2.y, ax2.z, 0, (byte)0, (byte)0);
                    break;
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aR(gm gm2) {
        try {
            short s2 = gm2.b().readShort();
            short s3 = gm2.b().readShort();
            long l2 = gm2.b().readLong();
            String string = gm2.b().readUTF();
            String string2 = gm2.b().readUTF();
            byte by2 = gm2.b().readByte();
            byte by3 = gm2.b().readByte();
            byte by4 = gm2.b().readByte();
            short s4 = gm2.b().readShort();
            byte by5 = gm2.b().readByte();
            byte by6 = gm2.b().readByte();
            bh bh2 = (bh)fm.X.a(s2 + "");
            if (bh2 != null) {
                bh2.a(s2, string, s3, 7, l2, by3, string2, s4, by2, (short)1, by4, by5);
                bh2.f(by6);
            }
            for (int i2 = 0; i2 < ax.ai.a(); ++i2) {
                bh bh3 = (bh)ax.ai.a(i2);
                if (bh3 == null || bh3.u != 7 || bh3.V != s2) continue;
                bh3.a(s2, string, s3, 7, l2, by3, string2, s4, by2, (short)1, by4, by5);
                bh3.f(by6);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aS(gm gm2) {
        try {
            byte by2 = gm2.b().readByte();
            switch (by2) {
                case 0: {
                    er.e.ay = false;
                    er.e.ax = gm2.b().readInt();
                    er.e.at = gm2.b().readShort();
                    er.e.au = gm2.b().readShort();
                    er.e.av = gm2.b().readShort();
                    er.e.aw = gm2.b().readShort();
                    break;
                }
                case 1: {
                    er.e.ax = gm2.b().readInt();
                    er.e.ay = true;
                    break;
                }
                case 2: {
                    byte by3 = gm2.b().readByte();
                    short s2 = gm2.b().readShort();
                    short s3 = gm2.b().readShort();
                    String string = gm2.b().readUTF();
                    byte by4 = 0;
                    if (by3 == 3 || by3 == 4 || by3 == 7) {
                        by4 = gm2.b().readByte();
                    }
                    short s4 = gm2.b().readShort();
                    short s5 = gm2.b().readShort();
                    ay ay2 = new ay(s3, by3, string, s4, s5, s2, by4);
                    cy.a(ay2);
                    break;
                }
                case 3: {
                    int n2 = gm2.b().readInt();
                    er.e.az = null;
                    if (n2 > 0) {
                        byte[] byArray = new byte[n2];
                        if (n2 > 0) {
                            for (int i2 = 0; i2 < n2; ++i2) {
                                byArray[i2] = gm2.b().readByte();
                            }
                            er.e.az = p.a(byArray, 0, byArray.length, "");
                            er.e.aC = true;
                        }
                        break;
                    }
                    er.e.az = null;
                    cy.g.I = -1;
                    break;
                }
                case 4: {
                    cy.g.j();
                    cy.g.I = gm2.b().readInt();
                    break;
                }
                case 5: {
                    byte by5 = gm2.b().readByte();
                    if (by5 != 1) break;
                    this.a();
                    break;
                }
                case 6: {
                    int n3 = gm2.b().readInt();
                    String string = gm2.b().readUTF();
                    if (n3 > 0) {
                        long l2 = s.a() + (long)(n3 * 1000);
                        cy.aA = new fb(l2, string);
                    }
                    if (n3 >= 0) break;
                    cy.aA = null;
                    break;
                }
                case 7: {
                    short s6 = gm2.b().readShort();
                    short s7 = gm2.b().readShort();
                    short s8 = gm2.b().readShort();
                    ap ap2 = new ap(s6, (int)s7, (int)s8, null);
                    cy.aB.a(ap2);
                    break;
                }
                case 8: {
                    short s9 = gm2.b().readShort();
                    byte by6 = gm2.b().readByte();
                    short s10 = gm2.b().readShort();
                    if (by6 == 0) {
                        bj bj2 = cy.a(s10);
                        if (bj2 != null) {
                            ap ap3 = new ap(s9, bj2.bg, bj2.bh, null);
                            cy.aB.a(ap3);
                        }
                    } else {
                        bj bj3 = cy.b(s10);
                        if (bj3 != null) {
                            ap ap4 = new ap(s9, bj3.bg, bj3.bh, null);
                            cy.aB.a(ap4);
                        }
                    }
                    break;
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aT(gm gm2) {
    }

    public void a() {
        try {
            cy.i = null;
            cy.g.e();
            cy.g.aG();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

