/*
 * Decompiled with CFR 0.152.
 */
class g
implements Runnable {
    private final String a;
    private final int b;
    private final e c;

    g(e e2, String string, int n2) {
        this.c = e2;
        this.a = string;
        this.b = n2;
    }

    public void run() {
        block5: {
            e.o = false;
            new Thread(new h(this)).start();
            this.c.e = true;
            Thread.currentThread().setPriority(1);
            this.c.d = true;
            try {
                this.a(this.a, this.b);
                this.c.c.c();
            }
            catch (Exception exception) {
                try {
                    Thread.sleep(500L);
                }
                catch (InterruptedException interruptedException) {
                    // empty catch block
                }
                if (e.o) {
                    return;
                }
                if (this.c.c == null) break block5;
                this.c.c();
                this.c.c.a();
            }
        }
    }

    public void a(String string, int n2) {
        e.a(this.c, new q(string, n2));
        e.a(this.c).a(true);
        e.a(this.c, e.a(this.c).b());
        this.c.b = e.a(this.c).c();
        new Thread(e.b(this.c)).start();
        this.c.g = new Thread(new f(this.c));
        this.c.g.start();
        this.c.m = s.a();
        e.a(this.c, new gm(-40));
        this.c.e = false;
    }

    static e a(g g2) {
        return g2.c;
    }
}

