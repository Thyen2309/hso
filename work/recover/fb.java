/*
 * Decompiled with CFR 0.152.
 */
public class fb {
    private long f;
    private int g;
    public boolean a;
    public String b = "";
    long c;
    int d;
    int e;

    public fb(long l2, String string) {
        this.b = string;
        this.f = l2;
        this.g = 60;
        this.d = (int)(this.f - s.a());
    }

    public void a(n n2, int n3, int n4) {
        int n5 = 0;
        long l2 = this.f - s.a();
        n5 = (int)(60L - l2 * (long)this.g / (long)this.d);
        n2.a(ez.ht, 0, 0, 62, 9, 0, n3, n4, 0, false);
        n2.a(ez.hb, 0, 7, n5, 7, 0, n3 + 1, n4 + 1, 0, false);
        m.w.a(n2, this.b, n3 + this.g / 2 + 1, n4 - 10 + 1 - 3, 2, false);
        m.x.a(n2, this.b, n3 + this.g / 2, n4 - 10 - 3, 2, false);
        m.s.a(n2, "" + this.e + "%", n3 + this.g / 2, n4 - 1, 2, false);
    }

    public void a() {
        long l2 = this.f - s.a();
        this.e = (int)(100L - l2 * 100L / (long)this.d);
        if (this.f - s.a() <= 0L) {
            this.a = true;
        }
    }
}

