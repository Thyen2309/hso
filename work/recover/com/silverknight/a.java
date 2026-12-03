/*
 * Decompiled with CFR 0.152.
 */
package com.silverknight;

import java.util.Vector;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Graphics;

public class a
extends Canvas
implements Runnable {
    public static a a;
    public static er b;
    public static l c;
    public static int d;
    public static int e;
    private int g;
    private int h;
    private volatile boolean i = false;
    public static Vector f;

    public a() {
        a = this;
        this.setFullScreenMode(true);
        e = this.getHeight();
        this.g = d = this.getWidth();
        this.h = e;
        this.a(d, e);
        er.I = this.hasPointerEvents();
        b = new er();
        new Thread(gf.a).start();
    }

    private void a(int n2, int n3) {
        n.b = 1;
        d = (d + n.b - 1) / n.b;
        e = (e + n.b - 1) / n.b;
    }

    public void a() {
        new Thread(this).start();
    }

    protected void sizeChanged(int n2, int n3) {
        this.i = true;
    }

    protected void showNotify() {
        this.i = true;
    }

    private void c() {
        int n2 = this.getWidth();
        int n3 = this.getHeight();
        if (!this.i && n2 == this.g && n3 == this.h) {
            return;
        }
        this.i = false;
        if (n2 <= 0 || n3 <= 0 || n2 == this.g && n3 == this.h) {
            return;
        }
        this.g = n2;
        this.h = n3;
        int n4 = n.b;
        d = (n2 + n4 - 1) / n4;
        e = (n3 + n4 - 1) / n4;
        if (b != null) {
            b.t();
        }
    }

    protected void paint(Graphics graphics) {
        com.silverknight.a.c.a = graphics;
        b.a(c);
    }

    protected void b() {
        HsoAutoFarm.tick();
        b.c();
    }

    public void run() {
        while (true) {
            long l2 = s.a();
            this.c();
            this.b();
            this.repaint();
            this.serviceRepaints();
            long l3 = s.a() - l2;
            try {
                if (l3 < 40L) {
                    Thread.sleep(40L - l3);
                    continue;
                }
                s.c(l3 + "  >>>>>>>>");
                Thread.sleep(1L);
                er.au = s.a();
            }
            catch (InterruptedException interruptedException) {
            }
        }
    }

    protected void keyPressed(int n2) {
        b.c(n2);
    }

    protected void keyReleased(int n2) {
        b.d(n2);
    }

    protected void pointerDragged(int n2, int n3) {
        b.a(n2, n3);
    }

    protected void pointerPressed(int n2, int n3) {
        b.b(n2, n3);
    }

    protected void pointerReleased(int n2, int n3) {
        b.c(n2, n3);
    }

    static {
        c = new l();
    }
}

