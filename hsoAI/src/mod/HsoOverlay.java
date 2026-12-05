import javax.microedition.lcdui.Graphics;

/**
 * Ve ESP: duong di (cac o tile trong cy.g.dl) + diem farm.
 * Duoc inject goi o cuoi com.silverknight.a.paint(Graphics) moi frame.
 */
public final class HsoOverlay {
    private HsoOverlay() {
    }

    public static void paint(Graphics g) {
        try {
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
}
