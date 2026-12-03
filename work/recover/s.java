/*
 * Decompiled with CFR 0.152.
 */
public class s {
    public static boolean a = false;
    public static String b = "http://dl.teamobi.com/geo/kn.php?ip=";
    public static String[][] c = new String[][]{{"Chi?n Th?n", "hs1.teamobi.com"}, {"R?ng L?a", "hs2.teamobi.com"}, {"Global Server", "hsglobal.teamobi.com"}, {"Ph??ng Hoàng", "hs3.teamobi.com"}, {"Nhân Mã", "hs5.teamobi.com"}, {"Kì Lân", "hs6.teamobi.com"}, {"Thiên Hà (New)", "hs7.teamobi.com"}, {"Thách ??u", "hs4.teamobi.com"}};
    public static String[][] d = new String[][]{{"Chi?n Th?n", "hs1.teamobi.com"}, {"R?ng L?a", "hs2.teamobi.com"}, {"Global Server", "hsglobal.teamobi.com"}, {"Ph??ng Hoàng", "hs3.teamobi.com"}, {"Nhân Mã", "hs5.teamobi.com"}, {"Kì Lân (New)", "hs6.teamobi.com"}, {"Thách ??u", "hs4.teamobi.com"}};
    public static String[][] e = new String[][]{{"Indo Naga", "hsindo.teamobi.com"}, {"Indo Garuda(new)", "hsindo.teamobi.com"}, {"Knight Age (ENG)", "hsglobal.teamobi.com"}};
    public static String[][] f = new String[][]{{"Fire Dragon (ENG)", "46.137.254.172"}, {"Sky Dragon (SPN)", "54.254.156.202"}, {"Knight Age (ENG)", "hsglobal.teamobi.com"}};
    public static int g;
    public static boolean h;
    public static boolean i;
    public static boolean j;
    public static boolean k;
    public static boolean l;
    public static int m;
    public static boolean n;
    public static final byte o = 2;
    public static boolean p;
    public static boolean q;

    public static long a() {
        return System.currentTimeMillis();
    }

    public static void a(String string) {
    }

    public static void b(String string) {
        System.out.println(string);
    }

    public static void b() {
    }

    public static void c(String string) {
    }

    public static void c() {
        System.gc();
    }

    public static int[][] a(int n2, int n3) {
        int[][] nArray = new int[n2][n3];
        return nArray;
    }

    public static String[][] b(int n2, int n3) {
        String[][] stringArray = new String[n2][n3];
        return stringArray;
    }

    public static byte[][] c(int n2, int n3) {
        byte[][] byArray = new byte[n2][n3];
        return byArray;
    }

    public static byte[][][] a(int n2, int n3, int n4) {
        byte[][][] byArray = new byte[n2][n3][n4];
        return byArray;
    }

    public static String[] a(String string, String string2) {
        t t2 = new t("mSys nodes");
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

    public static String d() {
        return "";
    }

    public static void e() {
    }

    public static String f() {
        return "";
    }

    public static String g() {
        return "";
    }

    public static boolean h() {
        return false;
    }

    public static boolean i() {
        return false;
    }

    static {
        i = false;
        j = false;
        k = false;
        l = true;
        m = 0;
        n = true;
        p = false;
        q = false;
    }
}

