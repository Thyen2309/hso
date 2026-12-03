/*
 * Decompiled with CFR 0.152.
 */
import com.silverknight.TemMidlet;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;

public class de
extends df {
    int a;
    public static String b = "";
    public static boolean c = false;
    public static String d = "DEFAULT";
    private static String e;

    public de() {
        try {
            DataInputStream dataInputStream;
            InputStream inputStream;
            boolean bl2;
            byte[] byArray = fa.a("listServer");
            byte[] byArray2 = fa.a("isIndexServer");
            byte[] byArray3 = fa.a("selectedServerHost");
            if (byArray3 != null) {
                e = new String(byArray3, "UTF-8");
            }
            boolean bl3 = bl2 = byArray2 == null && e == null;
            if (byArray != null) {
                inputStream = new DataInputStream(new ByteArrayInputStream(byArray));
                if (de.b(inputStream.readUTF(), bl2)) {
                    d = "RMS";
                }
                inputStream.close();
            }
            if (de.b(b = TemMidlet.connectHTTP(er.W), bl2)) {
                d = "HTTP";
            } else if (byArray != null && de.b(b = (dataInputStream = new DataInputStream(inputStream = new ByteArrayInputStream(byArray))).readUTF(), bl2)) {
                d = "RMS";
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void b(n n2) {
        n2.a(0);
        n2.c(0, 0, er.ae, er.af, false);
    }

    public void b() {
    }

    public void h() {
        ++this.a;
        if (this.a > 60) {
            this.a = 0;
            er.d.a();
        }
    }

    public static void a(String string, boolean bl2) {
        de.b(string, bl2);
    }

    public static boolean f() {
        b = TemMidlet.connectHTTP(er.W);
        if (!de.b(b, false)) {
            return false;
        }
        d = "HTTP";
        return true;
    }

    public static boolean b(String string, boolean bl2) {
        int n2;
        Object[] objectArray;
        if (string == null || string.length() == 0) {
            return false;
        }
        String string2 = e;
        if (!bl2 && er.P >= 0 && er.P < s.c.length && string2 == null) {
            string2 = s.c[er.P][1];
        }
        String[] stringArray = m.a(string.trim(), ",");
        int n3 = 0;
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            objectArray = m.a(stringArray[i2].trim(), ":");
            if (objectArray.length < 4) continue;
            ++n3;
        }
        if (n3 == 0) {
            return false;
        }
        String[][] stringArray2 = new String[n3][2];
        objectArray = new int[n3];
        int[] nArray = new int[n3];
        int n4 = 0;
        try {
            for (n2 = 0; n2 < stringArray.length; ++n2) {
                String[] stringArray3 = m.a(stringArray[n2].trim(), ":");
                if (stringArray3.length < 4) continue;
                stringArray2[n4][0] = stringArray3[0].trim();
                stringArray2[n4][1] = stringArray3[1].trim();
                objectArray[n4] = (String)Integer.parseInt(stringArray3[2].trim());
                nArray[n4] = Byte.parseByte(stringArray3[3].trim());
                ++n4;
            }
        }
        catch (Exception exception) {
            return false;
        }
        s.c = stringArray2;
        er.T = (int[])objectArray;
        er.U = nArray;
        n2 = -1;
        if (string2 != null) {
            for (int i3 = 0; i3 < stringArray2.length; ++i3) {
                if (!string2.equals(stringArray2[i3][1])) continue;
                n2 = i3;
                break;
            }
        }
        if (n2 < 0) {
            n2 = 0;
        }
        er.L = er.U[er.P = (byte)n2] == 0;
        de.a(string);
        de.i();
        return true;
    }

    public static void g() {
        try {
            e = s.c[er.P][1];
            fa.a("selectedServerHost", e.getBytes("UTF-8"));
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public static void i() {
        bm.h = "";
        dd.r = 1;
        if (er.ae < 200 || er.af < 200) {
            dd.r = (byte)2;
        } else if (er.I && er.ae < 380 && er.ae > 315 && er.ae < 380) {
            dd.r = (byte)2;
        }
        er.a(fr.aQ, null);
        if (!er.L) {
            er.r = new fs();
            dd.t = s.k ? p.c("/interface/logoeip.png") : p.c("/interface/logoe.png");
        } else {
            er.r = new fr();
            dd.t = s.k ? p.c("/interface/logoip.png") : p.c("/interface/logo.png");
        }
        a.a();
        b.a();
        db.b().f();
        er.a();
        dn.l = null;
        er.l();
    }

    public static void a(String string) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeUTF(string);
            fa.a("listServer", byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

