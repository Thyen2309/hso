/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;
import java.io.IOException;
import javax.microedition.lcdui.Image;

public class p {
    public Image a;

    public static String a(String string) {
        return string;
    }

    public void a() {
    }

    public static p b(String string) {
        p p2 = new p();
        String string2 = "/x" + n.b + string;
        try {
            DataInputStream dataInputStream = null;
            dataInputStream = new DataInputStream("".getClass().getResourceAsStream(string2));
            int n2 = dataInputStream.available();
            byte[] byArray = new byte[n2];
            dataInputStream.read(byArray, 0, n2);
            for (int i2 = 0; i2 < byArray.length; ++i2) {
                byArray[i2] = (byte)(byArray[i2] ^ 3);
            }
            p2.a = Image.createImage((byte[])byArray, (int)0, (int)n2);
        }
        catch (IOException iOException) {
            s.a("IOException :" + iOException.getMessage());
        }
        catch (IllegalArgumentException illegalArgumentException) {
            s.a(string2 + " IllegalArgumentException :" + illegalArgumentException.getMessage());
        }
        catch (NullPointerException nullPointerException) {
            s.a(string2 + " NullPointerException :" + nullPointerException.getMessage());
        }
        if (p2.a == null) {
            return null;
        }
        return p2;
    }

    public static String a(String string, String string2, String string3) {
        String string4 = "";
        String string5 = "";
        int n2 = string.lastIndexOf(46);
        if (n2 > 0) {
            string4 = string.substring(n2 + 1, string.length());
            string5 = string.substring(0, n2 + 1);
        }
        if (string4.compareTo(string2) == 0) {
            StringBuffer stringBuffer = new StringBuffer(string5);
            stringBuffer.append(string3);
            return stringBuffer.toString();
        }
        return string;
    }

    public static p c(String string) {
        string = p.a(string, "img", "png");
        String string2 = "";
        int n2 = string.lastIndexOf(46);
        if (n2 > 0) {
            string2 = string.substring(n2 + 1, string.length());
        }
        if (string2.compareTo("img") == 0) {
            return p.b(string);
        }
        p p2 = new p();
        try {
            p2.a = Image.createImage((String)("/x" + n.b + string));
        }
        catch (Exception exception) {
            // empty catch block
        }
        if (p2.a == null) {
            return null;
        }
        return p2;
    }

    public static p d(String string) {
        p p2 = new p();
        try {
            p2.a = Image.createImage((String)string);
        }
        catch (Exception exception) {
            // empty catch block
        }
        if (p2.a == null) {
            return null;
        }
        return p2;
    }

    public static DataInputStream e(String string) {
        DataInputStream dataInputStream = null;
        dataInputStream = new DataInputStream("".getClass().getResourceAsStream(p.a(string)));
        return dataInputStream;
    }

    public static p a(int n2, int n3) {
        p p2 = new p();
        p2.a = Image.createImage((int)(n2 * n.b), (int)(n3 * n.b));
        return p2;
    }

    public static p a(byte[] byArray, int n2, int n3, String string) {
        p p2 = new p();
        p2.a = Image.createImage((byte[])byArray, (int)0, (int)byArray.length);
        return p2;
    }

    public l b() {
        l l2 = new l();
        l2.a = this.a.getGraphics();
        return l2;
    }

    public static int a(Image image) {
        return image.getWidth() / n.b;
    }

    public int c() {
        return this.a.getWidth();
    }

    public int d() {
        return this.a.getHeight();
    }

    public static int b(Image image) {
        return image.getHeight() / n.b;
    }

    public void a(int[] nArray, int n2, int n3, int n4, int n5, int n6, int n7) {
        this.a.getRGB(nArray, n2, n3, n4, n5, n6, n7);
    }

    public static p a(int[] nArray, int n2, int n3, boolean bl2) {
        p p2 = new p();
        p2.a = Image.createRGBImage((int[])nArray, (int)n2, (int)n3, (boolean)bl2);
        return p2;
    }
}

