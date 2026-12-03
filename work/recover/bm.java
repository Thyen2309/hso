/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;

public class bm {
    public static final byte a = 0;
    public static final byte b = 1;
    public static final byte c = 2;
    public static final byte d = 3;
    public static final byte e = 4;
    public static boolean f = false;
    public static boolean g = true;
    public static String h = "";

    public static void a() {
        gr.a().a((byte)1, (byte)0, (byte[])null);
        bm.a((byte)0, null);
    }

    public static void a(byte by2, byte[] byArray) {
        switch (by2) {
            case 0: {
                if (cy.g == null) break;
                en.a(byArray);
                break;
            }
            case 1: {
                cy.s.b(byArray);
                er.f.c = true;
                if (er.L || a.a || cy.s.a <= 0 && cy.s.b <= -5) break;
                cy.aa = true;
                er.l();
                cm.m = false;
                break;
            }
            case 2: {
                cy.s.a(byArray);
                f = true;
                break;
            }
            case 3: {
                if (byArray == null) break;
                bm.a(byArray);
                break;
            }
            case 4: {
                if (byArray == null) break;
                if (er.I) {
                    dh.ax = byArray[0] == 1;
                    dh.n();
                }
                if (byArray.length <= 1) break;
                dh.ay = byArray[1] == 1;
            }
        }
    }

    public static void a(byte[] byArray) {
        int n2;
        boolean bl2;
        h = "";
        boolean bl3 = false;
        cm.l = byArray[0] == 1;
        dz.ag[0] = byArray[1];
        dz.ag[1] = byArray[2];
        if (cm.l && dh.ay) {
            bl3 = true;
            h = h + fr.dp + "\n  +" + fr.hy[0] + dz.ag[0] + "%\n  +" + fr.hy[1] + dz.ag[1] + "%";
        }
        boolean bl4 = bl2 = byArray[3] == 1;
        if (bl2) {
            cm.r = new al(byArray[4], byArray[5], byArray[6]);
        }
        if (bl2 && dh.ay) {
            if (bl3) {
                h = h + "\n";
            } else {
                bl3 = true;
            }
            h = h + fr.dS + "\n  +" + fr.hB[0] + ": " + fr.hR[0][cm.r.a];
            h = h + "\n  +" + fr.hB[1] + ": " + fr.hR[1][cm.r.b];
            h = h + "\n  +" + fr.hB[2] + ": " + fr.hR[2][cm.r.c];
        }
        cm.q = byArray[7];
        int n3 = dz.r;
        if (byArray.length - 7 >= n3) {
            n3 -= fa.f(n3 - (byArray.length - 7)) + 1;
        }
        for (n2 = 0; n2 < n3; ++n2) {
            dz.ap[n2][1] = byArray[8 + n2];
        }
        if (cm.q == 1 && dh.ay) {
            if (bl3) {
                h = h + "\n";
            } else {
                bl3 = true;
            }
            h = h + fr.fr;
            for (n2 = 0; n2 < n3; ++n2) {
                if (dz.ap[n2][1] != 1) continue;
                gc gc2 = (gc)en.bd.a(dz.ap[n2][2]);
                h = h + "\n  " + gc2.c;
            }
        }
        if (h.length() > 0 && g && er.b == er.e) {
            g = false;
            er.b(fr.dr + "\n  " + h, fr.dq);
        }
    }

    public static void b() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeByte(cm.l ? 1 : 0);
            dataOutputStream.writeByte(dz.ag[0]);
            dataOutputStream.writeByte(dz.ag[1]);
            dataOutputStream.writeByte(cm.r == null ? 0 : 1);
            if (cm.r == null) {
                dataOutputStream.writeByte(0);
                dataOutputStream.writeByte(0);
                dataOutputStream.writeByte(0);
            } else {
                dataOutputStream.writeByte(cm.r.a);
                dataOutputStream.writeByte(cm.r.b);
                dataOutputStream.writeByte(cm.r.c);
            }
            dataOutputStream.writeByte(cm.q);
            for (int i2 = 0; i2 < dz.r; ++i2) {
                dataOutputStream.writeByte(dz.ap[i2][1]);
            }
            fa.a((byte)3, byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public static void c() {
        byte[] byArray = new byte[]{(byte)(dh.ax ? 1 : 0), (byte)(dh.ay ? 1 : 0)};
        try {
            fa.a((byte)4, byArray);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

