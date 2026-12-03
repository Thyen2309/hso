/*
 * Decompiled with CFR 0.152.
 */
class f
implements Runnable {
    private final e a;

    f(e e2) {
        this.a = e2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void run() {
        try {
            gm gm2;
            while (this.a.b() && (gm2 = this.a()) != null) {
                try {
                    if (gm2.a == -40) {
                        this.a(gm2);
                        continue;
                    }
                    this.a.c.a(gm2);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        if (this.a.d) {
            if (this.a.c != null) {
                if (s.a() - this.a.m > 500L) {
                    this.a.c.b();
                } else {
                    this.a.c.a();
                }
            }
            if (e.a(this.a) != null) {
                e.c(this.a);
            }
        }
    }

    private void a(gm gm2) {
        int n2;
        int n3 = gm2.b().readByte();
        this.a.l = new byte[n3];
        for (n2 = 0; n2 < n3; ++n2) {
            this.a.l[n2] = gm2.b().readByte();
        }
        for (n2 = 0; n2 < this.a.l.length - 1; ++n2) {
            int n4 = n2 + 1;
            this.a.l[n4] = (byte)(this.a.l[n4] ^ this.a.l[n2]);
        }
        this.a.k = true;
    }

    private gm a() {
        byte by2;
        int n2;
        byte[] byArray;
        ++e.q;
        byte by3 = this.a.b.readByte();
        if (this.a.k) {
            by3 = e.a(this.a, by3);
        }
        if (this.a.k) {
            if (by3 == -51 || by3 == -52 || by3 == -54 || by3 == 126) {
                if (by3 == 126) {
                    by3 = this.a.b.readByte();
                    by3 = e.a(this.a, by3);
                }
                byArray = new byte[]{this.a.b.readByte(), this.a.b.readByte(), this.a.b.readByte(), this.a.b.readByte()};
                n2 = e.a(this.a, byArray[3]) & 0xFF | (e.a(this.a, byArray[2]) & 0xFF) << 8 | (e.a(this.a, byArray[1]) & 0xFF) << 16 | (e.a(this.a, byArray[0]) & 0xFF) << 24;
            } else {
                byte by4 = this.a.b.readByte();
                by2 = this.a.b.readByte();
                n2 = (e.a(this.a, by4) & 0xFF) << 8 | e.a(this.a, by2) & 0xFF;
            }
        } else {
            n2 = this.a.b.readUnsignedShort();
        }
        byArray = new byte[n2];
        by2 = 0;
        int n3 = 0;
        while (by2 != -1 && n3 < n2) {
            by2 = this.a.b.read(byArray, n3, n2 - n3);
            if (by2 <= 0) continue;
            this.a.j += 5 + (n3 += by2);
        }
        if (this.a.k) {
            for (int i2 = 0; i2 < byArray.length; ++i2) {
                byArray[i2] = e.a(this.a, byArray[i2]);
            }
        }
        gm gm2 = new gm(by3, byArray);
        return gm2;
    }
}

