/*
 * Decompiled with CFR 0.152.
 */
public class ad {
    int a = 1;
    int[][] b = new int[][]{{-1, -1, -1052689, -1052689, -4079167, -4079167, -6250336}, {-14097665, -14097665, -14104585, -14104585, -14114080, -14114080, -14249063}, {-1280, -1280, -1251840, -1251840, -3949821, -3949821, -5594621}, {-423937, -423937, -1473281, -1473281, -3768833, -3768833, -5934642}, {-20158, -20158, -26313, -26313, -34787, -34787, -3179218}};
    int[] c = new int[]{1, 1, 1, 1, 1};

    public void a(int n2, int n3, int n4, int n5, n n6, int n7) {
        int n8;
        int n9;
        int n10;
        if (n4 <= 0) {
            return;
        }
        int n11 = n5;
        int n12 = 0;
        int n13 = (n4 - 1) % 5;
        n6.a(this.b[n13][6]);
        n6.b(n2 - n5 / 2 - n7, n3 - n5 / 2 - n7, n5, n5, true);
        for (n10 = n12; n10 < this.c.length; ++n10) {
            n9 = n2 - n11 / 2 + this.b(er.at * 1 - n10 * this.a, n5);
            n8 = n3 - n11 / 2 + this.a(er.at * 1 - n10 * this.a, n5);
            n6.a(this.b[n13][n10]);
            n6.c(n9 - this.c[n10] / 2 - n7, n8 - this.c[n10] / 2 - n7, this.c[n10], this.c[n10], true);
        }
        if (n4 >= 6 && n4 < 11) {
            for (n10 = n12; n10 < this.c.length; ++n10) {
                n9 = n2 - n11 / 2 + this.b((er.at - n11 * 2) * 1 - n10 * this.a, n5);
                n8 = n3 - n11 / 2 + this.a((er.at - n11 * 2) * 1 - n10 * this.a, n5);
                n6.a(this.b[n13][n10]);
                n6.c(n9 - this.c[n10] / 2 - n7, n8 - this.c[n10] / 2 - n7, this.c[n10], this.c[n10], true);
            }
        }
        if (n4 >= 11) {
            for (n10 = n12; n10 < this.c.length; ++n10) {
                n9 = n2 - n11 / 2 + this.b((er.at - n11 * 13 / 10) * 1 - n10 * this.a, n5);
                n8 = n3 - n11 / 2 + this.a((er.at - n11 * 13 / 10) * 1 - n10 * this.a, n5);
                n6.a(this.b[n13][n10]);
                n6.c(n9 - this.c[n10] / 2 - n7, n8 - this.c[n10] / 2 - n7, this.c[n10], this.c[n10], true);
            }
            for (n10 = n12; n10 < this.c.length; ++n10) {
                n9 = n2 - n11 / 2 + this.b((er.at - n11 * 13 / 5) * 1 - n10 * this.a, n5);
                n8 = n3 - n11 / 2 + this.a((er.at - n11 * 13 / 5) * 1 - n10 * this.a, n5);
                n6.a(this.b[n13][n10]);
                n6.c(n9 - this.c[n10] / 2 - n7, n8 - this.c[n10] / 2 - n7, this.c[n10], this.c[n10], true);
            }
        }
    }

    public int a(int n2, int n3) {
        int n4 = n3;
        int n5 = n2 % (4 * n4);
        if (0 <= n5 && n5 < n4) {
            return 0;
        }
        if (n4 <= n5 && n5 < n4 * 2) {
            return n5 % n4;
        }
        if (n4 * 2 <= n5 && n5 < n4 * 3) {
            return n4;
        }
        return n4 - n5 % n4;
    }

    public int b(int n2, int n3) {
        int n4 = n3;
        int n5 = n2 % (4 * n4);
        if (0 <= n5 && n5 < n4) {
            return n5 % n4;
        }
        if (n4 <= n5 && n5 < n4 * 2) {
            return n4;
        }
        if (n4 * 2 <= n5 && n5 < n4 * 3) {
            return n4 - n5 % n4;
        }
        return 0;
    }
}

