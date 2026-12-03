/*
 * Decompiled with CFR 0.152.
 */
class h
implements Runnable {
    private final g a;

    h(g g2) {
        this.a = g2;
    }

    public void run() {
        try {
            Thread.sleep(20000L);
        }
        catch (InterruptedException interruptedException) {
            // empty catch block
        }
        if (g.a((g)this.a).e) {
            try {
                e.a(g.a(this.a)).a();
            }
            catch (Exception exception) {
                // empty catch block
            }
            e.o = true;
            g.a((g)this.a).e = false;
            g.a((g)this.a).d = false;
            g.a((g)this.a).c.a();
        }
    }
}

