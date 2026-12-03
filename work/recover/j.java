/*
 * Decompiled with CFR 0.152.
 */
import com.silverknight.TemMidlet;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.TextBox;
import javax.microedition.midlet.MIDlet;

public class j
extends ez {
    public static final byte a = 14;
    public static final byte b = 15;
    public static final byte c = 19;
    public int d;
    public int e;
    public int f;
    public int g = 0;
    public int h;
    public boolean i;
    public boolean j = false;
    public boolean k = true;
    public boolean l = true;
    public static int m = 1;
    public static final int[] n = new int[]{18, 14, 11, 9, 6, 4, 2};
    public static int o = 0;
    public static final int p = 1;
    public static final int q = 5;
    public static final int r = 5;
    public static final int s = 10;
    public static final int t = 0;
    public static final int u = 1;
    public static final int v = 2;
    public static final int w = 3;
    public static String[] x = new String[]{" 0", ".,@?!_1\"/$-():*+<=>;%&~#%^&*{}[];'/1", "abc2â?", "def3?ê", "ghi4", "jkl5", "mno6ô?", "pqrs7", "tuv8?", "wxyz9", "*", "#"};
    private static String[] af = new String[]{"0", "1", "abc2", "def3", "ghi4", "jkl5", "mno6", "pqrs7", "tuv8", "wxyz9", "0", "0"};
    private static String[] ag = new String[]{" 0", "er1", "ty2", "ui3", "df4", "gh5", "jk6", "cv7", "bn8", "m9", "0", "0", "qw!", "as?", "zx", "op.", "l,"};
    private String ah = "";
    private String ai = "";
    public String y = "";
    public int z = 0;
    public int A = 0;
    private int aj = 500;
    public int B = 0;
    private static int ak = -1984;
    public int C = 0;
    private int al = 0;
    public int D = 10;
    private int am = 0;
    public static boolean E;
    public static int F;
    public static final byte G = 0;
    public static final byte H = 1;
    public static final byte I = 2;
    public static final byte J = 3;
    public static int K;
    public static int L;
    public static final String[] M;
    public static final int N = 0;
    public static final int O = 1;
    public static final int P = 2;
    public static final int Q = 3;
    public static int R;
    public static int S;
    public eo T;
    public String U = "";
    public String V = "";
    public String W = "";
    public static int X;
    public static int Y;
    int Z = 0;
    public boolean aa = true;
    public static boolean ab;
    private int an = -1;
    private int ao = 0;
    private int ap = 0;
    private long aq = 0L;
    private static String ar;
    int ac = 0;
    boolean ad = false;
    public static int[][] ae;

    public void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                if (!this.i) break;
                this.d();
            }
        }
    }

    public static void a_(int n2) {
        if (n2 == 1) {
            j.x[0] = "0";
            j.x[10] = " *";
            j.x[11] = "#";
            R = 35;
            S = 42;
        } else if (n2 == 0) {
            j.x[0] = " 0";
            j.x[10] = "*";
            j.x[11] = "#";
            R = 35;
            S = 42;
        } else if (n2 == 2) {
            j.x[0] = "0";
            j.x[10] = "*";
            j.x[11] = " #";
            R = 42;
            S = 35;
        }
    }

    public void a(boolean bl2) {
        if (this.i != bl2) {
            K = 0;
        }
        ak = -1984;
        L = er.u();
        this.i = bl2;
    }

    public eo a() {
        return this.T;
    }

    public static int b() {
        if (er.I) {
            return 28;
        }
        return 20;
    }

    private void n() {
        o = m.w.d() + 1;
        this.T = new eo(fr.W, 0, this);
    }

    public static void b(boolean bl2) {
        E = bl2;
        F = m.w.a("ABC") + 5;
        if (bl2) {
            F = 0;
        }
    }

    public j() {
        this.n();
        this.a(false);
        this.c();
    }

    public j(int n2, int n3) {
        this.d = n2;
        this.e = n3;
        this.n();
        this.a(false);
        this.c();
    }

    public j(int n2, int n3, int n4) {
        this.d = n2;
        this.e = n3;
        this.f = n4;
        this.g = 0;
        this.n();
        this.a(false);
        this.c();
    }

    public j(int n2, int n3, int n4, int n5) {
        this.d = n2;
        this.e = n3;
        this.f = n4;
        this.g = n5;
        this.n();
        this.a(false);
        this.c();
    }

    public void c() {
        this.h = 20;
        if (er.I) {
            this.h = 28;
        }
    }

    public void a(String string) {
        this.W = string;
    }

    public void d() {
        if (this.z > 0 && this.ah.length() > 0) {
            this.ah = this.ah.substring(0, this.z - 1) + this.ah.substring(this.z, this.ah.length());
            --this.z;
            this.b(0);
            this.p();
        }
    }

    public void b(int n2) {
        int n3;
        this.y = this.am == 2 ? this.ai : this.ah;
        int n4 = m.w.a(this.y.substring(0, this.z));
        if (n2 == -1) {
            if (n4 + this.B < 15 && this.z > 0 && this.z < this.y.length()) {
                this.B += m.w.a(this.y.substring(this.z, this.z + 1));
            }
        } else if (n2 == 1) {
            if (n4 + this.B > this.f - 25 && this.z < this.y.length() && this.z > 0) {
                this.B -= m.w.a(this.y.substring(this.z - 1, this.z));
            }
        } else {
            this.B = -(n4 - (this.f - 12));
        }
        if (this.B > 0) {
            this.B = 0;
        } else if (this.B < 0 && this.B < -(n3 = m.w.a(this.y) - (this.f - 12))) {
            this.B = -n3;
        }
    }

    private void h(int n2) {
        String[] stringArray = null;
        stringArray = er.X ? ag : (this.am == 2 || this.am == 3 ? af : x);
        if (er.X && (n2 = this.g(n2)) == -1) {
            return;
        }
        if (n2 == ak) {
            this.al = (this.al + 1) % stringArray[n2 - 48].length();
            char c2 = stringArray[n2 - 48].charAt(this.al);
            c2 = K == 0 ? Character.toLowerCase(c2) : (K == 1 ? Character.toUpperCase(c2) : (K == 2 ? Character.toUpperCase(c2) : stringArray[n2 - 48].charAt(stringArray[n2 - 48].length() - 1)));
            String string = this.ah.substring(0, this.z - 1) + c2;
            if (this.z < this.ah.length()) {
                string = string + this.ah.substring(this.z, this.ah.length());
            }
            this.ah = string;
            this.C = n[m];
            this.p();
        } else if (this.ah.length() < this.aj) {
            if (K == 1 && ak != -1984) {
                K = 0;
            }
            this.al = 0;
            char c3 = stringArray[n2 - 48].charAt(this.al);
            c3 = K == 0 ? Character.toLowerCase(c3) : (K == 1 ? Character.toUpperCase(c3) : (K == 2 ? Character.toUpperCase(c3) : stringArray[n2 - 48].charAt(stringArray[n2 - 48].length() - 1)));
            String string = this.ah.substring(0, this.z) + c3;
            if (this.z < this.ah.length()) {
                string = string + this.ah.substring(this.z, this.ah.length());
            }
            this.ah = string;
            this.C = n[m];
            ++this.z;
            this.p();
            this.b(0);
        }
        ak = n2;
    }

    private void i(int n2) {
        if (!(this.am != 2 && this.am != 3 || n2 >= 48 && n2 <= 57 || n2 >= 65 && n2 <= 90 || n2 >= 97 && n2 <= 122)) {
            return;
        }
        if (this.ah.length() < this.aj) {
            String string = this.ah.substring(0, this.z) + (char)n2;
            if (this.z < this.ah.length()) {
                string = string + this.ah.substring(this.z, this.ah.length());
            }
            this.ah = string;
            ++this.z;
            this.p();
            this.b(0);
        }
    }

    public static void e() {
        if (++K > 3) {
            K = 0;
        }
        ak = R;
        L = er.u();
    }

    public void c(int n2) {
        if (this.am == 0 || this.am == 2 || this.am == 3) {
            this.h(n2);
        } else if (this.am == 1) {
            this.i(n2);
            this.C = 1;
        }
    }

    public boolean d(int n2) {
        if (er.X) {
            if (n2 == 8 || n2 == 127) {
                this.d();
            }
        } else if (n2 == 8 || n2 == -8 || n2 == 204) {
            this.d();
            return true;
        }
        if (!er.I && !er.X && n2 >= 65 && n2 <= 122) {
            E = true;
            F = 0;
            byte[] byArray = new byte[]{1};
            try {
                fa.a("isQty", byArray);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        if (E && !er.X) {
            if (n2 == 45) {
                if (n2 == ak && this.C < n[m]) {
                    this.y = this.ah = this.ah.substring(0, this.z - 1) + '_';
                    this.p();
                    this.b(0);
                    ak = -1984;
                    return false;
                }
                ak = 45;
            }
            if (n2 >= 32) {
                this.i(n2);
                return false;
            }
        }
        if (!E && n2 == R) {
            j.e();
            this.C = 1;
            ak = n2;
            return false;
        }
        if (n2 == S && this.am == 0) {
            this.o();
            return false;
        }
        if (n2 == 42) {
            n2 = 58;
        }
        if (n2 == 35) {
            n2 = 59;
        }
        if (er.X && n2 >= 48) {
            if (E) {
                this.i(n2);
                this.C = 1;
            } else {
                this.c(n2);
            }
        } else if (n2 >= 48 && n2 <= 59) {
            this.c(n2);
        } else {
            this.al = 0;
            ak = -1984;
            if (n2 == 14 && !this.j) {
                if (this.z > 0) {
                    --this.z;
                    this.b(0);
                    this.D = 10;
                    return false;
                }
            } else if (n2 == 15 && !this.j) {
                if (this.z < this.ah.length()) {
                    ++this.z;
                    this.b(0);
                    this.D = 10;
                    return false;
                }
            } else {
                if (n2 == 19) {
                    this.d();
                    return false;
                }
                ak = n2;
            }
        }
        return true;
    }

    private void o() {
        this.aq = s.a() / 100L;
        if (this.an == -1) {
            for (int i2 = this.z; i2 > 0; --i2) {
                char c2 = this.ah.charAt(i2 - 1);
                for (int i3 = 0; i3 < ar.length(); ++i3) {
                    char c3 = ar.charAt(i3);
                    if (c2 != c3) continue;
                    this.ao = i3;
                    this.ap = 0;
                    this.an = i2 - 1;
                    return;
                }
            }
            this.an = -1;
        } else {
            ++this.ap;
            if (this.ap >= 6) {
                this.ap = 0;
            }
            String string = this.ah.substring(0, this.an);
            String string2 = this.ah.substring(this.an + 1);
            String string3 = ar.substring(this.ao + this.ap, this.ao + this.ap + 1);
            this.ah = string + string3 + string2;
        }
    }

    public void a(n n2) {
        int n3;
        boolean bl2 = this.f();
        m m2 = m.w;
        int n4 = 0;
        if (this.am == 2) {
            this.y = this.ai;
            n4 = 3;
        } else {
            this.y = this.ah;
        }
        int n5 = 0;
        n2.a(12621920);
        ++this.ac;
        if (bl2 && (n3 = this.y.length()) > 0 && this.z > 0) {
            n5 = m.w.a(this.y.substring(0, this.z));
        }
        ez.b(n2, this.d, this.e, this.f, this.h + 2, bl2);
        if (this.y.length() == 0) {
            n4 = 0;
            this.y = this.W;
            m2 = m.x;
        }
        m2.a(n2, this.y, this.d + 4, this.e + this.h / 2 - 5 + n4, 0, true);
        if (bl2 && this.ac % 16 > 12) {
            n2.a(0);
            n2.c(this.d + 3 + n5, this.e + this.h / 2 - 7, 1, 14, false);
        }
    }

    public void b(n n2) {
        int n3;
        boolean bl2 = this.f();
        m m2 = m.w;
        int n4 = 0;
        if (this.am == 2) {
            this.y = this.ai;
            n4 = 3;
        } else {
            this.y = this.ah;
        }
        int n5 = 0;
        n2.a(12621920);
        ++this.ac;
        if (bl2 && (n3 = this.y.length()) > 0 && this.z > 0) {
            n5 = m.w.a(this.y.substring(0, this.z));
        }
        ez.b(n2, this.d, this.e, this.f, this.h + 2, bl2);
        n2.a(this.d + 2, this.e + 2, this.f - 4, this.h - 3);
        n3 = n2.a();
        int n6 = n2.b();
        n2.a(-this.Z, 0);
        if (this.y.length() == 0) {
            n4 = 0;
            this.y = this.W;
            m2 = m.x;
        }
        m2.a(n2, this.y, this.d + 4, this.e + this.h / 2 - 5 + n4, 0, true);
        if (bl2 && this.ac % 16 > 12) {
            n2.a(0);
            n2.c(this.d + 3 + n5, this.e + this.h / 2 - 7, 1, 14, false);
        }
        n2.c();
        n2.a(0, 0, er.ae, er.af);
        n2.c();
        er.a(n2);
        n2.a(n3, n6);
    }

    public boolean f() {
        return this.i;
    }

    private void p() {
        if (this.am == 2) {
            this.ai = "";
            for (int i2 = 0; i2 < this.ah.length(); ++i2) {
                this.ai = this.ai + "*";
            }
            if (this.C > 0 && this.z > 0) {
                this.ai = this.ai.substring(0, this.z - 1) + this.ah.charAt(this.z - 1) + this.ai.substring(this.z, this.ai.length());
            }
        }
    }

    public void g() {
        this.j();
    }

    public void h() {
        if (this.i) {
            String string = this.am == 2 ? this.ai : this.ah;
            this.Z = -this.f / 2 + this.z * 5 + 4;
            int n2 = m.w.a(string) - this.f + 8;
            if (this.Z > n2) {
                this.Z = n2;
            }
            if (this.Z < 0) {
                this.Z = 0;
            }
        } else {
            this.Z = 0;
        }
        ++this.A;
        if (this.C > 0) {
            --this.C;
            if (this.C == 0 || K > 2) {
                this.al = 0;
                if (this.i && K == 1 && ak != R) {
                    K = 0;
                }
                ak = -1984;
                this.p();
            }
        }
        if (this.D > 0) {
            --this.D;
        }
        if (this.an != -1 && s.a() / 100L - this.aq > 5L) {
            this.an = -1;
        }
        if (this.i) {
            if (er.av[4]) {
                --this.z;
                if (this.z < 0) {
                    this.z = 0;
                }
                this.b(-1);
                er.av[4] = false;
            } else if (er.av[6]) {
                ++this.z;
                if (this.z > this.l().length()) {
                    this.z = this.l().length();
                }
                this.b(1);
                er.av[6] = false;
            }
        }
    }

    public void i() {
        if (!this.i) {
            this.i = true;
            if (!ab) {
                ab = true;
                er.aa = false;
                this.m();
                return;
            }
        } else if (!ab) {
            ab = true;
            er.aa = false;
            this.m();
            return;
        }
    }

    public void j() {
        if (er.aa && er.c(0, 0, er.ae, er.af - er.ai / 2)) {
            if (er.c(this.d, this.e - 6, this.f - this.g, this.h + 12)) {
                if (!this.i) {
                    this.i = true;
                    if (!ab) {
                        ab = true;
                        er.aa = false;
                        this.m();
                        return;
                    }
                } else if (!ab) {
                    ab = true;
                    er.aa = false;
                    this.m();
                    return;
                }
            } else if (this.l) {
                this.i = false;
            }
        }
    }

    public void k() {
        this.i = true;
        ab = true;
        er.aa = false;
        this.m();
    }

    public String l() {
        return this.ah;
    }

    public void b(String string) {
        if (string == null) {
            return;
        }
        ak = -1984;
        this.C = 0;
        this.al = 0;
        this.ah = string;
        this.y = string;
        this.p();
        this.z = string.length();
        this.b(0);
    }

    public void e(int n2) {
        this.aj = n2;
    }

    public void f(int n2) {
        this.am = n2;
    }

    public int g(int n2) {
        for (int i2 = 0; i2 < ae.length; ++i2) {
            for (int i3 = 0; i3 < ae[i2].length; ++i3) {
                if (ae[i2][i3] != n2) continue;
                return i2 + 48;
            }
        }
        return -1;
    }

    public void m() {
        TextBox textBox = new TextBox(this.V, this.U, 200, 0);
        textBox.addCommand(new Command("OK", 4, 0));
        textBox.addCommand(new Command("Cancel", 3, 0));
        textBox.setCommandListener((CommandListener)new k(this, textBox));
        try {
            if (this.am == 2) {
                textBox.setConstraints(65536);
            } else if (this.am == 1) {
                textBox.setConstraints(2);
            } else {
                textBox.setConstraints(0);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        textBox.setString(this.l());
        textBox.setMaxSize(this.aj);
        Display.getDisplay((MIDlet)TemMidlet.instance).setCurrent((Displayable)textBox);
    }

    static {
        K = 0;
        M = new String[]{"abc", "Abc", "ABC", "123"};
        R = 11;
        ab = false;
        ar = "aáà?ã?â???????????eéè???ê?????iíì???oóò?õ?ô???????????uúù?????????yý????";
        ae = new int[][]{{32, 48}, {49, 69}, {50, 84}, {51, 85}, {52, 68}, {53, 71}, {54, 74}, {55, 67}, {56, 66}, {57, 77}, {42, 128}, {35, 137}, {33, 113}, {63, 97}, {64, 121, 122}, {46, 111}, {44, 108}};
    }
}

