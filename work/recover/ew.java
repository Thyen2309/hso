/*
 * Decompiled with CFR 0.152.
 */
public class ew
extends ex {
    public static boolean a = false;
    public static fe[] b;
    public static int[] c;
    public static int[] d;

    public ew(short s2, short s3, int n2, int n3, int[][] nArray) {
        super(s2, s3, n2, n3, nArray);
        this.x = 0;
    }

    public void a(int n2, int n3) {
        this.H = n2;
        this.I = n3;
    }

    public void b(n n2) {
        fj fj2 = cb.b(this.E);
        if (fj2.a != null) {
            n2.a(fj2.a, this.H + this.F, this.I + this.G, 0, false);
        }
    }

    public static void a(n n2) {
        if (a) {
            if (er.u.m == 58) {
                b[0].b(0, c[0], d[0], 0, n2);
            } else if (er.u.m == 56) {
                b[1].b(0, c[1], d[1], 0, n2);
            } else if (er.u.m == 54) {
                b[2].b(0, c[2], d[2], 0, n2);
            } else if (er.u.m == 60) {
                b[3].b(0, c[3], d[3], 0, n2);
            }
        }
    }

    static {
        c = new int[]{420, 376, 290, 310};
        d = new int[]{188, 447, 426, 105};
    }
}

