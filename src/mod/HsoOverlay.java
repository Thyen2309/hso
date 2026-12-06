import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;

/**
 * Overlay HUD:
 *   - Nut "dt" o goc tren-phai de mo menu mod (khong can mo menu Auto cua game).
 *   - ESP duong di / diem farm / bang khu (nhu cu).
 *
 * Duoc inject goi o cuoi com.silverknight.a.paint(Graphics) moi frame.
 * Touch duoc inject o pointerPressed/Released/Dragged cua canvas.
 */
public final class HsoOverlay {
    private static final int BTN_W = 40;
    private static final int BTN_H = 20;
    private static final int BTN_MARGIN = 4;
    private static boolean pressed;
    private static int pendingSkill = -1;

    private HsoOverlay() {
    }

    private static boolean inGame() {
        return er.b == er.e && er.u != null && er.u.o > 0 && cy.g != null;
    }

    /**
     * Dat nut "dt" ngay duoi nut nhan tin ben trai.
     * dh.ab[1] la vi tri nut chat/mail ben trai cua HUD game.
     */
    private static int btnX() {
        try {
            if (dh.ab != null && dh.ab.length > 1 && dh.ab[1][0] >= 0) {
                return dh.ab[1][0];
            }
        } catch (Throwable t) {
            // ignore
        }
        return 8;
    }

    private static int btnY() {
        try {
            if (dh.ab != null && dh.ab.length > 1 && dh.ab[1][1] > 20) {
                return dh.ab[1][1] + 22;
            }
        } catch (Throwable t) {
            // ignore
        }
        return 95;
    }

    private static boolean inButton(int x, int y) {
        int bx = btnX();
        int by = btnY();
        return x >= bx && x < bx + BTN_W && y >= by && y < by + BTN_H;
    }

    public static void paint(Graphics g) {
        try {
            if (!inGame()) {
                return;
            }
            drawButton(g);
            if (!HsoAutoFarm.manualOn || cy.g == null || df.aW == null) {
                return;
            }
            int scale = n.b > 0 ? n.b : 1;
            int ox = g.getTranslateX();
            int oy = g.getTranslateY();
            int cx = df.aW.b; // camera
            int cy0 = df.aW.c;

            // Duong di hien tai
            short[] path = cy.g.dl;
            if (path != null) {
                g.setColor(0x00FF66);
                int step = path.length > 60 ? path.length / 60 : 1;
                for (int i = 0; i < path.length; i += step) {
                    int tx = (path[i] >> 8) & 0xFF;
                    int ty = path[i] & 0xFF;
                    int sx = (tx * ge.C + ge.C / 2 - cx) * scale - ox;
                    int sy = (ty * ge.C + ge.C / 2 - cy0) * scale - oy;
                    g.fillRect(sx - scale, sy - scale, scale * 3, scale * 3);
                }
            }

            // Diem farm (chi khi cung map)
            HsoSpot spot = HsoAutoFarm.spot;
            if (spot != null && spot.mapId == er.u.m) {
                g.setColor(0xFF00FF);
                int sx = (spot.x - cx) * scale - ox;
                int sy = (spot.y - cy0) * scale - oy;
                g.drawRect(sx - 4 * scale, sy - 4 * scale, 8 * scale, 8 * scale);
                g.drawRect(sx - 2 * scale, sy - 2 * scale, 4 * scale, 4 * scale);
            }

            // ESP chi toi bang doi khu ("khu") khi can doi khu.
            if (HsoAutoFarm.zoneBoardValid) {
                int bx = HsoAutoFarm.zoneBoardX;
                int by = HsoAutoFarm.zoneBoardY;
                int sx = (bx - cx) * scale - ox;
                int sy = (by - cy0) * scale - oy;
                int px = (cy.g.bg - cx) * scale - ox;
                int py = (cy.g.bh - cy0) * scale - oy;
                g.setColor(0x00FFFF);
                g.drawLine(px, py, sx, sy);
                g.drawRect(sx - 6 * scale, sy - 10 * scale, 12 * scale, 20 * scale);
                g.drawRect(sx - 4 * scale, sy - 8 * scale, 8 * scale, 16 * scale);
            }
        } catch (Throwable t) {
            // khong lam hong paint cua game
        }
    }

    private static void drawButton(Graphics g) {
        int ox = g.getTranslateX();
        int oy = g.getTranslateY();
        int x = btnX() - ox;
        int y = btnY() - oy;
        g.setColor(0x000000);
        g.fillRect(x, y, BTN_W, BTN_H);
        g.setColor(pressed ? 0xFFFF00 : 0x00FFFF);
        g.drawRect(x, y, BTN_W - 1, BTN_H - 1);
        g.setColor(0xFFFF00);
        Font f = Font.getDefaultFont();
        g.setFont(f);
        int tw = f.stringWidth("dt");
        g.drawString("dt", x + (BTN_W - tw) / 2, y + (BTN_H - f.getHeight()) / 2,
                Graphics.TOP | Graphics.LEFT);
    }

    /** Canvas pointerPressed: consume neu bam vao nut. */
    public static boolean touchDown(int x, int y) {
        try {
            HsoLog.i("TOUCH down raw=(" + x + "," + y + ") btn=(" + btnX() + "," + btnY()
                    + ") ingame=" + inGame() + " hit=" + (inGame() && inButton(x, y))
                    + " scale=" + (n.b > 0 ? n.b : 1));
        } catch (Throwable t) {
            // ignore
        }
        if (!inGame()) {
            return false;
        }
        // Catch slot six separately; the original painter only lays out five
        // slots and its tab switch occupies the next hit area.
        try {
            if (dh.ax && cm.z != null && cm.z[cm.d] != null) {
                int top = dh.as + 11 - dh.an / 2;
                int slot = (x - dh.ar + 11) / dh.an;
                int left = dh.ar + 11 - dh.an / 2;
                if (slot == 5 && x >= left + 5 * dh.an && x < left + 6 * dh.an
                        && y >= top && y < top + dh.an && slot < cm.z[cm.d].length) {
                    pendingSkill = slot;
                    return true;
                }
                int switchX = left + 6 * dh.an;
                if (x >= switchX && x < switchX + dh.an && y >= top && y < top + dh.an)
                    return true;
            }
        } catch (Throwable t) {
            pendingSkill = -1;
        }
        if (inButton(x, y)) {
            pressed = true;
            HsoLog.i("HUD dt: bam nut menu");
            return true;
        }
        pressed = false;
        return false;
    }

    /** Canvas pointerReleased: mo menu mod neu tha tren nut. */
    public static boolean touchUp(int x, int y) {
        if (pendingSkill >= 0) {
            int s = pendingSkill;
            pendingSkill = -1;
            try {
                if (cy.g != null && cm.z != null && cm.z[cm.d] != null
                        && s < cm.z[cm.d].length) {
                    cy.g.a(s, true);
                }
            } catch (Throwable t) {
                HsoLog.e("skill bar slot " + s + ": " + t);
            }
            return true;
        }
        if (!pressed) {
            return false;
        }
        boolean hit = inButton(x, y);
        pressed = false;
        if (hit) {
            HsoLog.i("HUD dt: mo menu mod");
            HsoMenu.show();
        }
        return hit;
    }

    /** Canvas pointerDragged: giu event neu dang bam nut. */
    public static boolean touchDrag(int x, int y) {
        return pressed;
    }
}
