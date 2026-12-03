/*
 * Decompiled with CFR 0.152.
 */
public class fv {
    public float a;
    public float b;

    public fv() {
        this.a = 0.0f;
        this.b = 0.0f;
    }

    public fv(float f2, float f3) {
        this.a = f2;
        this.b = f3;
    }

    public void a(fv fv2) {
        this.a = fv2.a;
        this.b = fv2.b;
    }

    public fv b(fv fv2) {
        this.a -= fv2.a;
        this.b -= fv2.b;
        return this;
    }

    public fv c(fv fv2) {
        this.a += fv2.a;
        this.b += fv2.b;
        return this;
    }

    public fv a(float f2, float f3) {
        this.a += f2;
        this.b += f3;
        return this;
    }

    public fv d(fv fv2) {
        this.a += fv2.a;
        this.b += fv2.b;
        return this;
    }

    public float a() {
        return fa.a(this.a * this.a + this.b * this.b);
    }

    public fv b() {
        float f2 = this.a();
        if (f2 != 0.0f) {
            this.a /= f2;
            this.b /= f2;
        }
        return this;
    }

    public static float a(fv fv2, fv fv3) {
        float f2 = fv3.a - fv2.a;
        float f3 = fv3.b - fv2.b;
        return fa.a(f2 * f2 + f3 * f3);
    }

    public static fv b(fv fv2, fv fv3) {
        float f2 = fv3.a - fv2.a;
        float f3 = fv3.b - fv2.b;
        return new fv(f2, f3);
    }
}

