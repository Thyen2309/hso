/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;
import java.io.IOException;

public class m {
    public static final int a = 0;
    public static final byte b = 1;
    public static final byte c = 2;
    public static final byte d = 0;
    public static final byte e = 1;
    public static final byte f = 2;
    public static final byte g = 3;
    public static final byte h = 4;
    public static final byte i = 5;
    public static final byte j = 6;
    public static final byte k = 7;
    public static final byte l = 8;
    private int M;
    private int N;
    private p O;
    private String P;
    private int[][] Q;
    public static String m = " 0123456789+-*='_?.,<>/[]{}!@#$%^&*():aáà?ã?â???????????bcd?eéè???ê?????fghiíì???jklmnoóò?õ?ô???????????pqrstuúù?????????vxyý????zwAÁÀ?Ã???????Â?????BCD?EÉÈ???Ê?????FGHIÍÌ???JKLMNOÓÒ?Õ?Ô???????????PQRSTUÚÙ?????????VXYÝ????ZW";
    public static m n;
    public static m o;
    public static m p;
    public static m q;
    public static m r;
    public static m s;
    public static m t;
    public static m u;
    public static m v;
    public static m w;
    public static m x;
    public static m y;
    public static m z;
    public static m A;
    public static m B;
    public static m C;
    public static m D;
    public static m E;
    public static m F;
    public static m G;
    public static m H;
    public static m I;
    public static m J;
    public static m K;
    String L;

    public static void a() {
        n = new m(m, "/mfont/tahoma_7b_orange.png", "/mfont/tahoma_7b", 0);
        o = new m(m, "/mfont/tahoma_7b_blue.png", "/mfont/tahoma_7b", 0);
        p = new m(m, "/mfont/tahoma_7b_black.png", "/mfont/tahoma_7b", 0);
        q = new m(m, "/mfont/tahoma_7b_yellow.png", "/mfont/tahoma_7b", 0);
        r = new m(m, "/mfont/tahoma_7b_violet.png", "/mfont/tahoma_7b", 0);
        s = new m(m, "/mfont/tahoma_7b_white.png", "/mfont/tahoma_7b", 0);
        t = new m(m, "/mfont/tahoma_7b_green.png", "/mfont/tahoma_7b", 0);
        v = new m(m, "/mfont/tahoma_7b_brown.png", "/mfont/tahoma_7b", 0);
        u = new m(m, "/mfont/tahoma_7b_red.png", "/mfont/tahoma_7b", 0);
        w = new m(m, "/mfont/tahoma_7_black.png", "/mfont/tahoma_7", 0);
        x = new m(m, "/mfont/tahoma_7_white.png", "/mfont/tahoma_7", 0);
        y = new m(m, "/mfont/tahoma_7_yellow.png", "/mfont/tahoma_7", 0);
        z = new m(m, "/mfont/tahoma_7_orange.png", "/mfont/tahoma_7", 0);
        A = new m(m, "/mfont/tahoma_7_red.png", "/mfont/tahoma_7", 0);
        B = new m(m, "/mfont/tahoma_7_blue.png", "/mfont/tahoma_7", 0);
        C = new m(m, "/mfont/tahoma_7_green.png", "/mfont/tahoma_7", 0);
        D = new m(m, "/mfont/tahoma_7_violet.png", "/mfont/tahoma_7", 0);
        K = new m(m, "/mfont/tahoma_7_gray.png", "/mfont/tahoma_7", 0);
        E = new m(" 0123456789+-", "/mfont/number_yellow.png", "/mfont/number", 0);
        F = new m(" 0123456789+-", "/mfont/number_red.png", "/mfont/number", 0);
        G = new m(" 0123456789+-", "/mfont/number_green.png", "/mfont/number", 0);
        H = new m(" 0123456789+-", "/mfont/number_white.png", "/mfont/number", 0);
        I = new m(" 0123456789+-", "/mfont/number_orange.png", "/mfont/number", 0);
        J = new m(" 0123456789+-", "/mfont/number_yellow.png", "/mfont/number", 0);
    }

    public m(String string, String string2, String string3, int n2) {
        try {
            this.P = string;
            this.M = n2;
            this.L = string2;
            DataInputStream dataInputStream = null;
            this.b();
            try {
                dataInputStream = p.e(string3);
                this.Q = new int[dataInputStream.readShort()][];
                for (int i2 = 0; i2 < this.Q.length; ++i2) {
                    this.Q[i2] = new int[4];
                    this.Q[i2][0] = dataInputStream.readShort();
                    this.Q[i2][1] = dataInputStream.readShort();
                    this.Q[i2][2] = dataInputStream.readShort();
                    this.Q[i2][3] = dataInputStream.readShort();
                }
                this.a(this.Q[this.Q.length - 1][3]);
            }
            catch (Exception exception) {
                try {
                    dataInputStream.close();
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
            s.b("paht data:" + string2);
        }
    }

    public void b() {
        this.O = p.c(this.L);
    }

    public void c() {
        this.O = null;
    }

    public int d() {
        return this.N;
    }

    public void a(int n2) {
        this.N = n2;
    }

    public int a(String string) {
        int n2 = 0;
        for (int i2 = 0; i2 < string.length(); ++i2) {
            int n3 = this.P.indexOf(string.charAt(i2));
            if (n3 == -1) {
                n3 = 0;
            }
            n2 += this.Q[n3][2] + this.M;
        }
        return n2;
    }

    public void a(n n2, String string, int n3, int n4, int n5, boolean bl2) {
        int n6 = string.length();
        int n7 = n5 == 0 ? n3 : (n5 == 1 ? n3 - this.a(string) : n3 - (this.a(string) >> 1));
        for (int i2 = 0; i2 < n6; ++i2) {
            int n8 = this.P.indexOf(string.charAt(i2));
            if (n8 == -1) {
                n8 = 0;
            }
            if (n8 > -1) {
                n2.a(this.O, this.Q[n8][0], this.Q[n8][1], this.Q[n8][2], this.Q[n8][3], 0, n7, n4, 20, bl2);
            }
            n7 += this.Q[n8][2] + this.M;
        }
    }

    public void a(n n2, String string, int n3, int n4, int n5, m m2, boolean bl2) {
        int n6 = string.length();
        int n7 = n5 == 0 ? n3 : (n5 == 1 ? n3 - this.a(string) : n3 - (this.a(string) >> 1));
        for (int i2 = 0; i2 < n6; ++i2) {
            int n8 = this.P.indexOf(string.charAt(i2));
            if (n8 == -1) {
                n8 = 0;
            }
            if (n8 > -1) {
                n2.a(m2.O, this.Q[n8][0], this.Q[n8][1], this.Q[n8][2], this.Q[n8][3], 0, n7 + 1, n4, 20, bl2);
                n2.a(m2.O, this.Q[n8][0], this.Q[n8][1], this.Q[n8][2], this.Q[n8][3], 0, n7, n4 + 1, 20, bl2);
                n2.a(this.O, this.Q[n8][0], this.Q[n8][1], this.Q[n8][2], this.Q[n8][3], 0, n7, n4, 20, bl2);
            }
            n7 += this.Q[n8][2] + this.M;
        }
    }

    public void a(n n2, String string, int n3, int n4, int n5, m m2, m m3, boolean bl2) {
        int n6 = string.length();
        int n7 = n5 == 0 ? n3 : (n5 == 1 ? n3 - this.a(string) : n3 - (this.a(string) >> 1));
        for (int i2 = 0; i2 < n6; ++i2) {
            int n8 = this.P.indexOf(string.charAt(i2));
            if (n8 == -1) {
                n8 = 0;
            }
            if (n8 > -1) {
                n2.a(m2.O, this.Q[n8][0], this.Q[n8][1], this.Q[n8][2], this.Q[n8][3], 0, n7 + 1, n4, 20, bl2);
                n2.a(m3.O, this.Q[n8][0], this.Q[n8][1], this.Q[n8][2], this.Q[n8][3], 0, n7, n4 + 1, 20, bl2);
                n2.a(this.O, this.Q[n8][0], this.Q[n8][1], this.Q[n8][2], this.Q[n8][3], 0, n7, n4, 20, bl2);
            }
            n7 += this.Q[n8][2] + this.M;
        }
    }

    public t a(String string, int n2) {
        t t2 = new t("mFont lines");
        String string2 = "";
        for (int i2 = 0; i2 < string.length(); ++i2) {
            if (string.charAt(i2) == '\n') {
                t2.a(string2);
                string2 = "";
                continue;
            }
            if (this.a(string2 = string2 + string.charAt(i2)) > n2) {
                int n3 = 0;
                for (n3 = string2.length() - 1; n3 >= 0 && string2.charAt(n3) != ' '; --n3) {
                }
                if (n3 < 0) {
                    n3 = string2.length() - 1;
                }
                t2.a(string2.substring(0, n3));
                i2 = i2 - (string2.length() - n3) + 1;
                string2 = "";
            }
            if (i2 != string.length() - 1 || string2.trim().equals("")) continue;
            t2.a(string2);
        }
        return t2;
    }

    public static String[] a(String string, String string2) {
        t t2 = new t("mFont nodes");
        int n2 = string.indexOf(string2);
        while (n2 >= 0) {
            t2.a(string.substring(0, n2));
            string = string.substring(n2 + string2.length());
            n2 = string.indexOf(string2);
        }
        t2.a(string);
        String[] stringArray = new String[t2.a()];
        if (t2.a() > 0) {
            for (int i2 = 0; i2 < t2.a(); ++i2) {
                stringArray[i2] = (String)t2.a(i2);
            }
        }
        return stringArray;
    }

    public String b(String string) {
        String string2 = "";
        boolean bl2 = false;
        for (int i2 = 0; i2 < string.length(); ++i2) {
            if (!bl2) {
                String string3 = string.substring(i2, string.length());
                string2 = this.b(string3, " ") ? string2 + string.charAt(i2) + "-" : string2 + string3;
                bl2 = true;
                continue;
            }
            if (string.charAt(i2) != ' ') continue;
            bl2 = false;
        }
        return string2;
    }

    public String[] b(String string, int n2) {
        t t2 = this.a(string, n2);
        String[] stringArray = new String[t2.a()];
        for (int i2 = 0; i2 < t2.a(); ++i2) {
            stringArray[i2] = t2.a(i2).toString();
        }
        return stringArray;
    }

    public boolean b(String string, String string2) {
        for (int i2 = 0; i2 < string.length(); ++i2) {
            if (!String.valueOf(string.charAt(i2)).equals(string2)) continue;
            return true;
        }
        return false;
    }
}

