/*
 * Decompiled with CFR 0.152.
 */
public class fc
extends t {
    public static fc a = new fc();
    public static fc b = new fc();

    public void e() {
        for (int i2 = this.a() - 1; i2 >= 0; --i2) {
            ae ae2 = (ae)this.a(i2);
            if (ae2 == null) continue;
            ae2.d();
            if (!ae2.ds) continue;
            ae2.n();
            this.b(i2);
        }
    }

    public void a(n n2) {
        for (int i2 = 0; i2 < this.a(); ++i2) {
            ae ae2 = (ae)this.a(i2);
            if (ae2 == null || ae2.ds) continue;
            ae2.a(n2);
        }
    }

    public void f() {
        for (int i2 = this.a() - 1; i2 >= 0; --i2) {
            ae ae2 = (ae)this.a(i2);
            if (ae2 == null) continue;
            ae2.ds = true;
            ae2.n();
            this.b(i2);
        }
    }

    public static void a(ae ae2) {
        b.a(ae2);
    }

    public static void b(ae ae2) {
        a.a(ae2);
    }
}

