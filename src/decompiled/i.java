/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.util.Vector;

class i
implements Runnable {
    public final Vector a;
    private final e b;

    public i(e e2) {
        this.b = e2;
        this.a = new Vector();
    }

    public void a(gm gm2) {
        this.a.addElement(gm2);
    }

    public void a() {
        if (this.a != null) {
            this.a.removeAllElements();
        }
    }

    public void run() {
        try {
            while (this.b.d) {
                if (this.b.k) {
                    while (this.a.size() > 0) {
                        gm gm2 = (gm)this.a.elementAt(0);
                        this.a.removeElementAt(0);
                        e.a(this.b, gm2);
                    }
                }
                try {
                    Thread.sleep(10L);
                }
                catch (InterruptedException interruptedException) {}
            }
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }
}

