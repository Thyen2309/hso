/*
 * Decompiled with CFR 0.152.
 */
public class co {
    public byte a;
    int b;
    int c;
    public static p[] d = null;
    int e = 0;

    public co() {
    }

    public co(int n2, int n3, int n4) {
        this.b = n3;
        this.c = n4;
        this.a = (byte)n2;
        if (d == null) {
            d = new p[9];
            for (int i2 = 0; i2 < d.length; ++i2) {
                co.d[i2] = p.c("/tilethac" + i2 + ".png");
            }
        }
    }

    public void a(n n2) {
        if (d != null && this.a < d.length && d[this.a] != null) {
            n2.a(d[this.a], 0, this.e * 24, 24, 24, this.a > 4 ? 0 : 0, this.b, this.c, 0, false);
        }
    }

    public void a() {
        if (er.at % 4 == 0) {
            this.e = (this.e + 1) % 4;
        }
    }

    public boolean b() {
        return true;
    }
}

