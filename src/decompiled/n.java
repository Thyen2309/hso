/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public class n {
    public Graphics a;
    public static int b = 1;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 4;
    public static final int f = 8;
    public static final int g = 16;
    public static final int h = 32;
    public static final int i = 64;
    public static final int j = 0;
    public static final int k = 1;
    public static final boolean l = true;
    public static final boolean m = false;
    int n;
    int o;

    public n(Graphics graphics) {
        this.a = graphics;
    }

    public n() {
    }

    public void a(p p2, int n2, int n3, int n4, boolean bl2) {
        this.a.drawImage(p2.a, n2 *= b, n3 *= b, n4);
    }

    public void a(int n2, int n3, int n4, int n5, boolean bl2) {
        n2 *= b;
        n3 *= b;
        n4 *= b;
        n5 *= b;
        for (int i2 = 0; i2 < b; ++i2) {
            this.a.drawLine(n2 + i2, n3 + i2, n4 + i2, n5 + i2);
            if (i2 <= 0) continue;
            this.a.drawLine(n2 + i2, n3, n4 + i2, n5);
            this.a.drawLine(n2, n3 + i2, n4, n5 + i2);
        }
    }

    public void b(int n2, int n3, int n4, int n5, boolean bl2) {
        n2 *= b;
        n3 *= b;
        n4 *= b;
        n5 *= b;
        for (int i2 = 0; i2 < b; ++i2) {
            this.a.drawRect(n2 + i2, n3 + i2, n4 - i2 * 2, n5 - i2 * 2);
        }
    }

    public void a(p p2, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, boolean bl2) {
        this.a.drawRegion(p2.a, n2 *= b, n3 *= b, n4 *= b, n5 *= b, n6, n7 *= b, n8 *= b, n9);
    }

    public void a(int n2, int n3, int n4, int n5, int n6, int n7, boolean bl2) {
        this.a.drawRoundRect(n2 *= b, n3 *= b, n4 *= b, n5 *= b, n6 *= b, n7 *= b);
    }

    public void a(String string, int n2, int n3, int n4, boolean bl2) {
        this.a.drawString(string, n2 *= b, n3 *= b, n4);
    }

    public void c(int n2, int n3, int n4, int n5, boolean bl2) {
        this.a.fillRect(n2 *= b, n3 *= b, n4 *= b, n5 *= b);
    }

    public void b(int n2, int n3, int n4, int n5, int n6, int n7, boolean bl2) {
        this.a.fillRoundRect(n2 *= b, n3 *= b, n4 *= b, n5 *= b, n6 *= b, n7 *= b);
    }

    public void c(int n2, int n3, int n4, int n5, int n6, int n7, boolean bl2) {
        this.a.drawArc(n2 *= b, n3 *= b, n4 *= b, n5 *= b, n6, n7);
    }

    public void d(int n2, int n3, int n4, int n5, int n6, int n7, boolean bl2) {
        this.a.fillTriangle(n2 *= b, n3 *= b, n4 *= b, n5 *= b, n6 *= b, n7 *= b);
    }

    public int a() {
        return this.a.getTranslateX() / b;
    }

    public int b() {
        return this.a.getTranslateY() / b;
    }

    public void a(int n2, int n3, int n4, int n5) {
        this.a.setClip(n2 *= b, n3 *= b, n4 *= b, n5 *= b);
    }

    public void c() {
    }

    public void a(int n2) {
        this.a.setColor(n2);
    }

    public void a(int n2, float f2) {
        this.a.setColor(n2);
    }

    public void a(int n2, int n3) {
        this.a.translate(n2 *= b, n3 *= b);
    }

    public void a(int n2, int n3, int n4, int n5, int n6) {
        this.b(0, 0, er.u.o * 24, n3, n6);
        this.b(0, n3, n2, er.u.p * 24 - n3, n6);
        this.b(n2, n3 + n5, er.u.o * 24 - n2, er.u.p * 24 - (n3 + n5), n6);
        this.b(n2 + n4, n3, er.u.o * 24 - (n2 + n4), n5, n6);
    }

    public void b(int n2, int n3, int n4, int n5, int n6) {
        this.a(n6);
        this.c(n2, n3, n4, n5, false);
    }

    public void e(int n2, int n3, int n4, int n5, int n6, int n7, boolean bl2) {
        n2 *= b;
        n3 *= b;
        n4 *= b;
        n5 *= b;
        if (this.n != p.a(ez.hr.a)) {
            this.n = p.a(ez.hr.a);
        }
        if (this.o != p.b(ez.hr.a)) {
            this.o = p.b(ez.hr.a);
        }
        this.a(n2, n3, n4, n5);
        for (int i2 = n2 % this.n; i2 < n4 + this.n; i2 += this.n) {
            for (int i3 = n3 % this.o; i3 < n5 + this.o; i3 += this.o) {
                this.a(ez.hr, n2 + n4 - i2, n3 + n5 - i3, 20, true);
            }
        }
        this.a(-this.a.getTranslateX(), -this.a.getTranslateY(), er.ae, er.af);
    }

    public void d() {
    }

    public void e() {
    }

    public void b(int n2, int n3, int n4, int n5) {
    }

    public static void a(n n2) {
    }

    public void b(int n2, int n3) {
    }
}

