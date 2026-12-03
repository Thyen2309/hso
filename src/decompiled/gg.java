/*
 * Decompiled with CFR 0.152.
 */
public class gg
implements Runnable {
    int a = -1;
    int b = -1;
    int c = -1;
    int d = -1;
    int e = -1;
    int f = -1;
    int g = -1;
    int h = -1;
    int i = -1;
    dr j;
    public boolean k = false;
    public byte[] l = null;

    public void a(int n2, int n3) {
        if (this.a == -1 && this.b == -1) {
            this.a = n2;
            this.b = n3;
        }
    }

    public void a(int n2, int n3, int n4) {
        if (this.c == -1 && this.d == -1) {
            this.c = n2;
            this.d = n3;
            this.e = n4;
        }
    }

    public void run() {
        while (true) {
            try {
                Thread.sleep(500L);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
                s.b("loi Cres 6");
            }
            if (this.a != -1 && this.b != -1) {
                fa.b(0, this.a, this.b);
                this.a = -1;
                this.b = -1;
            }
            if (this.c == -1 || this.d == -1) continue;
            fa.a(this.c, this.d, this.e);
            this.c = -1;
            this.d = -1;
        }
    }
}

