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
     * Di bo toi (tx,ty) bang BFS cua game (cy.a).
     * LUU Y: cy.a tra ve mang rong (toan 0) khi khong tim duoc duong trong ban kinh,
     * neu khong kiem tra thi nhan vat se di ve goc (0,0) => dam vao tuong.
     */
    public boolean moveTo(int tx, int ty) {
        cm me = cy.g;
        if (me == null || er.e == null) {
            return false;
        }
        try {
            int myT = packed(me.bg, me.bh);
            int tgT = packed(tx, ty);
            if (myT == tgT) {
                return false;
            }
            short[] path = er.e.a(tx / ge.C, ty / ge.C, me.bg / ge.C, me.bh / ge.C, 100);
            if (path == null || path.length < 2
                    || path[0] != myT || path[path.length - 1] != tgT) {
                HsoLog.i("moveTo (" + tx + "," + ty + "): khong co duong"
                        + (path == null ? " (null)" : " len=" + path.length));
                return false;
            }
            me.bn = me.bg;
            me.bo = me.bh;
            me.cG = tx;
            me.cH = ty;
            me.de = 0;
            me.dl = path;
            HsoLog.i("moveTo (" + tx + "," + ty + ") path=" + path.length);
            return true;
        } catch (Throwable t) {
            HsoLog.e("moveTo: " + t);
            return false;
        }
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
}
