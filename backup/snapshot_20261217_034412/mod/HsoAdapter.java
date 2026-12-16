/**
 * Adapter cho KnightOnline v4.0.4 (Java ME).
 *
 *   er.u          -> ge    : map dang chay, er.u.m = map id, ge.C = 24px/o
 *   cy.g          -> cm    : nhan vat minh (cm extends bj)
 *   bj.bg / bj.bh -> x / y : toa do pixel
 *   bj.bD / bj.bE -> hp / hp max
 *   cm.p          -> nut Auto cua game (-1 = tat)
 *   cy.k          -> vector object; quai = instanceof bi, cQ == 1
 *   ge.j          -> danh sach cong (fo)
 */
public final class HsoAdapter {

    public HsoState readState() {
        HsoState s = new HsoState();
        ge map = er.u;
        cm me = cy.g;
        if (map == null || me == null || map.o <= 0 || map.p <= 0) {
            s.loading = true;
            return s;
        }
        s.tileSize = ge.C;
        s.mapId = map.m;
        s.playerName = me.cX == null ? "" : me.cX;
        s.x = me.bg;
        s.y = me.bh;
        s.hp = me.bD;
        s.hpMax = me.bE;
        s.db = me.db;
        s.isDead = me.bD <= 0 || me.db == 4;
        s.autoOn = cm.p > -1;
        s.moving = me.dl != null;
        s.channel = ge.L;
        readZones(s);
        readMobs(s);
        readNpcs(s);
        readItems(s);
        readPortals(s);
        return s;
    }

    /** NPC / bang bieu / cong cu (cQ >= 2), de tim "bang khu". */
    private void readNpcs(HsoState s) {
        t all = cy.k;
        if (all == null) {
            return;
        }
        int n = all.a();
        for (int i = 0; i < n; ++i) {
            Object o = all.a(i);
            if (o instanceof bi) {
                continue;
            }
            if (!(o instanceof bj)) {
                continue;
            }
            bj b = (bj)o;
            if (b.dg || b.cQ < 2) {
                continue;
            }
            if (s.npcCount >= s.npcId.length) {
                break;
            }
            int k = s.npcCount++;
            s.npcId[k] = b.cP;
            s.npcCq[k] = b.cQ;
            s.npcX[k] = b.bg;
            s.npcY[k] = b.bh;
            s.npcName[k] = b.cX;
        }
    }

    /** Bam vao NPC/bang (cmd 20) - giong luc nguoi choi bam. */
    public void talkTo(int id, int cq) {
        try {
            gr.a().a((short)id, (byte)cq);
            HsoLog.i("talk NPC id=" + id + " type=" + cq);
        } catch (Throwable t) {
            HsoLog.e("talkTo: " + t);
        }
    }

    /**
     * Mo hoi thoai NPC dung nhu click: goi ac() cua object NPC.
     * Lop by.ac() se build menu "Bang Hoi / Nhiem vu ..." (server options).
     */
    public boolean talkNpcObj(int id) {
        try {
            t all = cy.k;
            if (all == null) {
                return false;
            }
            for (int i = 0; i < all.a(); ++i) {
                Object o = all.a(i);
                if (!(o instanceof bj)) {
                    continue;
                }
                bj b = (bj)o;
                if (b.cP == id && b.cQ == 2) {
                    HsoLog.i("talkNpcObj id=" + id + " ten=\"" + b.cX + "\"");
                    b.ac();
                    return true;
                }
            }
        } catch (Throwable t) {
            HsoLog.e("talkNpcObj: " + t);
        }
        return false;
    }

    private void readPortals(HsoState s) {
        t list = ge.j;
        if (list == null) {
            return;
        }
        try {
            int n = list.a();
            for (int i = 0; i < n; ++i) {
                Object o = list.a(i);
                if (!(o instanceof fo)) {
                    continue;
                }
                if (s.portalCount >= s.portalX.length) {
                    break;
                }
                fo p = (fo)o;
                int k = s.portalCount++;
                s.portalX[k] = p.c;
                s.portalY[k] = p.d;
                s.portalName[k] = p.v;
            }
        } catch (Throwable t) {
            HsoLog.e("readPortals: " + t);
        }
    }

    private void readZones(HsoState s) {
        if (ge.F == null) {
            return;
        }
        s.zoneCount = ge.M;
        if (s.zoneCount > s.zoneIds.length) {
            s.zoneCount = s.zoneIds.length;
        }
        for (int i = 0; i < s.zoneCount; ++i) {
            s.zoneIds[i] = ge.F[i];
        }
    }

    /** Xin server danh sach khu (cmd 54). Server tra ve V -> ge.F[] va mo menu. */
    public void requestZoneList() {
        try {
            gr.a().e();
            HsoLog.i("xin danh sach khu");
        } catch (Throwable t) {
            HsoLog.e("requestZoneList: " + t);
        }
    }

    /** Chon khu theo index trong danh sach (cmd 51). */
    public void switchZone(int index) {
        try {
            gr.a().e((byte)index);
            HsoLog.i("chuyen khu index=" + index);
        } catch (Throwable t) {
            HsoLog.e("switchZone: " + t);
        }
    }

    /** Dong menu dang mo (menu khu vua hien ra). */
    public void closeMenu() {
        try {
            if (er.t != null) {
                er.t.k();
            }
        } catch (Throwable t) {
            // bo qua
        }
    }

    private void readMobs(HsoState s) {
        t all = cy.k;
        if (all == null) {
            return;
        }
        int n = all.a();
        for (int i = 0; i < n; ++i) {
            Object o = all.a(i);
            if (!(o instanceof bi)) {
                continue;
            }
            bj b = (bj)o;
            if (b.dg || b.bD <= 0 || b.cQ != 1) {
                continue;
            }
            if (s.mobCount >= s.mobId.length) {
                break;
            }
            int k = s.mobCount++;
            s.mobId[k] = b.cP;
            s.mobTemplate[k] = ((bi)o).y;
            s.mobX[k] = b.bg;
            s.mobY[k] = b.bh;
            s.mobHp[k] = b.bD;
            s.mobName[k] = b.cX;
        }
    }

    /** Vat pham roi tren dat (cQ == 3). dq = item id, cX = ten. */
    private void readItems(HsoState s) {
        t all = cy.k;
        if (all == null) {
            return;
        }
        int n = all.a();
        for (int i = 0; i < n; ++i) {
            Object o = all.a(i);
            if (!(o instanceof bj)) {
                continue;
            }
            bj b = (bj)o;
            if (b.dg || b.cQ != 3) {
                continue;
            }
            if (s.itemCount >= s.itemId.length) {
                break;
            }
            int k = s.itemCount++;
            s.itemId[k] = b.dq;
            s.itemName[k] = b.cX;
            s.itemX[k] = b.bg;
            s.itemY[k] = b.bh;
        }
    }

    public static int dist(int x1, int y1, int x2, int y2) {
        int dx = x1 - x2;
        int dy = y1 - y2;
        return (int)Math.sqrt(dx * dx + dy * dy);
    }

    private static int packed(int px, int py) {
        return ((px / ge.C) << 8) | (py / ge.C);
    }

    /**
     * Di bo toi (tx,ty) bang A* cua game (cy.a).
     *
     * Map rong: A* full co the that bai (qua 1000 buoc duyet / path > 126 o),
     * nen neu full that bai thi chia thanh tung doan ngan (PATH_STEP_PX) roi
     * di tiep. Nho vay khong con dung yen o map rong.
     */
    public boolean moveTo(int tx, int ty) {
        cm me = cy.g;
        if (me == null || er.e == null) {
            return false;
        }
        try {
            int sx = me.bg;
            int sy = me.bh;
            int myT = packed(sx, sy);
            int tgT = packed(tx, ty);
            if (myT == tgT) {
                return false;
            }
            int dx = tx - sx;
            int dy = ty - sy;
            int total = (int)Math.sqrt((double)(dx * dx + dy * dy));
            if (total < ge.C / 2) {
                return false;
            }

            // 1. Thu duong day du truoc (map khong qua rong / khong bi chan).
            if (tryPath(me, sx, sy, tx, ty, myT, tgT, HsoConfig.PATH_MAX_LEN, total, false)) {
                return true;
            }

            // 2. Chia doan: di toi 1 diem gan hon tren duong toi dich.
            int base = Math.min(total, HsoConfig.PATH_STEP_PX);
            int[] frac = new int[]{100, 75, 50, 33, 25};
            double[] angles = new double[]{0.0, 0.55, -0.55, 1.0, -1.0};
            double ux = (double)dx / (double)total;
            double uy = (double)dy / (double)total;

            for (int f = 0; f < frac.length; ++f) {
                int step = base * frac[f] / 100;
                if (step < ge.C) {
                    continue;
                }
                for (int a = 0; a < angles.length; ++a) {
                    int nx;
                    int ny;
                    if (a == 0) {
                        nx = sx + (int)((long)dx * step / total);
                        ny = sy + (int)((long)dy * step / total);
                    } else {
                        double ca = Math.cos(angles[a]);
                        double sa = Math.sin(angles[a]);
                        double vx = ux * ca - uy * sa;
                        double vy = ux * sa + uy * ca;
                        nx = sx + (int)Math.round(vx * (double)step);
                        ny = sy + (int)Math.round(vy * (double)step);
                    }
                    int maxX = er.u.o * ge.C - 1;
                    int maxY = er.u.p * ge.C - 1;
                    if (nx < 0) nx = 0;
                    if (ny < 0) ny = 0;
                    if (nx > maxX) nx = maxX;
                    if (ny > maxY) ny = maxY;
                    int nt = packed(nx, ny);
                    if (nt == myT) {
                        continue;
                    }
                    // O bi chan / ngoai map -> thu huong khac.
                    if (er.u.a(nx, ny) == 1) {
                        continue;
                    }
                    int n6 = step / ge.C + 30;
                    if (n6 > HsoConfig.PATH_MAX_LEN) {
                        n6 = HsoConfig.PATH_MAX_LEN;
                    }
                    if (tryPath(me, sx, sy, nx, ny, myT, nt, n6, total, true)) {
                        return true;
                    }
                }
            }

            // 3. Fallback: BFS tren toan bo collision cua map (map rong / duong vong).
            if (tryBfs(me, sx, sy, tx, ty)) {
                return true;
            }

            HsoLog.i("moveTo (" + tx + "," + ty + "): khong co duong"
                    + " (total=" + total + ", my=(" + sx + "," + sy + "))");
            return false;
        } catch (Throwable t) {
            HsoLog.e("moveTo: " + t);
            return false;
        }
    }

    /**
     * BFS fallback tren collision toan map. Dung khi A* cua game that bai
     * (map rong / duong vong qua tuong). Path tra ve cung dinh dang voi game.
     */
    private boolean tryBfs(cm me, int sx, int sy, int tx, int ty) {
        int o = er.u.o;
        int p = er.u.p;
        if (o <= 0 || p <= 0) {
            return false;
        }
        int sxT = sx / ge.C;
        int syT = sy / ge.C;
        int txT = tx / ge.C;
        int tyT = ty / ge.C;
        if (sxT < 0 || syT < 0 || sxT >= o || syT >= p) {
            return false;
        }
        if (txT < 0) txT = 0;
        if (tyT < 0) tyT = 0;
        if (txT >= o) txT = o - 1;
        if (tyT >= p) tyT = p - 1;
        if (sxT == txT && syT == tyT) {
            return false;
        }

        int n = o * p;
        int[] prev = new int[n];
        int[] q = new int[n];
        for (int i = 0; i < n; ++i) {
            prev[i] = -1;
        }
        int start = syT * o + sxT;
        int target = tyT * o + txT;
        int head = 0;
        int tail = 0;
        q[tail++] = start;
        prev[start] = start;
        boolean found = false;
        while (head < tail) {
            int cur = q[head++];
            if (cur == target) {
                found = true;
                break;
            }
            int cx = cur % o;
            int cy = cur / o;
            // 4 huong, tranh cat cheo qua goc tuong.
            if (cx + 1 < o) {
                int ni = cur + 1;
                if (prev[ni] < 0 && (ni == target || walkable(cx + 1, cy))) {
                    prev[ni] = cur;
                    q[tail++] = ni;
                }
            }
            if (cx - 1 >= 0) {
                int ni = cur - 1;
                if (prev[ni] < 0 && (ni == target || walkable(cx - 1, cy))) {
                    prev[ni] = cur;
                    q[tail++] = ni;
                }
            }
            if (cy + 1 < p) {
                int ni = cur + o;
                if (prev[ni] < 0 && (ni == target || walkable(cx, cy + 1))) {
                    prev[ni] = cur;
                    q[tail++] = ni;
                }
            }
            if (cy - 1 >= 0) {
                int ni = cur - o;
                if (prev[ni] < 0 && (ni == target || walkable(cx, cy - 1))) {
                    prev[ni] = cur;
                    q[tail++] = ni;
                }
            }
        }
        if (!found) {
            return false;
        }

        int len = 0;
        int cur = target;
        while (cur != start) {
            ++len;
            cur = prev[cur];
        }
        ++len;
        short[] path = new short[len];
        cur = target;
        int pos = len - 1;
        while (cur != start) {
            int x = cur % o;
            int y = cur / o;
            path[pos--] = (short)((x << 8) + y);
            cur = prev[cur];
        }
        path[0] = (short)((sxT << 8) + syT);

        // Cat bot neu qua dai de nhan vat di tung doan, tranh bi ngat giua duong.
        int use = len;
        if (use > 100) {
            use = 100;
        }
        short[] out = path;
        if (use < len) {
            out = new short[use];
            System.arraycopy(path, 0, out, 0, use);
        }
        int last = out[use - 1] & 0xFFFF;
        int lx = (last >> 8) & 0xFF;
        int ly = last & 0xFF;

        me.bn = sx;
        me.bo = sy;
        me.cG = lx * ge.C + ge.C / 2;
        me.cH = ly * ge.C + ge.C / 2;
        me.de = 0;
        me.dl = out;
        HsoLog.i("moveTo BFS (" + tx + "," + ty + ") len=" + out.length
                + " stepTo=(" + lx + "," + ly + ")");
        return true;
    }

    private boolean walkable(int x, int y) {
        try {
            int o = er.u.o;
            int p = er.u.p;
            if (x < 0 || y < 0 || x >= o || y >= p) {
                return false;
            }
            int v = er.u.E[y * o + x];
            return v != 1 && v != -1;
        } catch (Throwable t) {
            return false;
        }
    }

    /** Tra ve true neu tim duoc path va da gan vao me.dl. */
    private boolean tryPath(cm me, int sx, int sy, int tx, int ty,
                            int myT, int tgT, int maxLen, int total, boolean chunk) {
        short[] path = er.e.a(tx / ge.C, ty / ge.C, sx / ge.C, sy / ge.C, maxLen);
        if (path == null || path.length < 2
                || path[0] != myT || path[path.length - 1] != tgT) {
            return false;
        }
        me.bn = sx;
        me.bo = sy;
        me.cG = tx;
        me.cH = ty;
        me.de = 0;
        me.dl = path;
        if (chunk) {
            HsoLog.i("moveTo chunk (" + tx + "," + ty + ") path=" + path.length
                    + " / dich cuoi (" + total + "px)");
        } else {
            HsoLog.i("moveTo (" + tx + "," + ty + ") path=" + path.length);
        }
        return true;
    }

    public void stopMoving() {
        cm me = cy.g;
        if (me != null) {
            me.dl = null;
            me.de = 0;
        }
    }

    /** Hien bong bong chat tren dau nhan vat (font cua game, ho tro tieng Viet). */
    public void say(String msg) {
        try {
            if (cy.g != null) {
                cy.g.a(msg, true);
            }
        } catch (Throwable t) {
            HsoLog.e("say: " + t);
        }
    }

    /** Bat lai Auto cua game (cm.p = 0). */
    public void enableGameAuto() {
        if (!(cm.p > -1)) {
            cm.p = 0;
            cm.fX = true;
            HsoLog.i("re-bat Auto cua game");
        }
    }

    /**
     * Tat Auto cua game de mod tu dieu khien di chuyen (tranh Auto keo nhan vat
     * di theo quai, khong di theo duong cua mod).
     */
    public void disableGameAuto() {
        try {
            if (cm.p > -1) {
                cm.p = -1;
                cm.fX = false;
                HsoLog.i("tam tat Auto cua game de tu di");
            }
        } catch (Throwable t) {
            HsoLog.e("disableGameAuto: " + t);
        }
    }
}
