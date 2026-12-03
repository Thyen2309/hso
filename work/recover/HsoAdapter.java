/*
 * Decompiled with CFR 0.152.
 */
public final class HsoAdapter {
    public HsoState readState() {
        HsoState hsoState = new HsoState();
        ge ge2 = er.u;
        cm cm2 = cy.g;
        if (ge2 == null || cm2 == null || ge2.o <= 0 || ge2.p <= 0) {
            hsoState.loading = true;
            return hsoState;
        }
        hsoState.tileSize = ge.C;
        hsoState.mapId = ge2.m;
        hsoState.x = cm2.bg;
        hsoState.y = cm2.bh;
        hsoState.hp = cm2.bD;
        hsoState.hpMax = cm2.bE;
        hsoState.db = cm2.db;
        hsoState.isDead = cm2.bD <= 0;
        hsoState.autoOn = cm.p > -1;
        hsoState.moving = cm2.dl != null;
        hsoState.channel = er.P;
        this.readMobs(hsoState);
        this.readPortals(hsoState);
        return hsoState;
    }

    private void readPortals(HsoState hsoState) {
        t t2 = ge.j;
        if (t2 == null) {
            return;
        }
        try {
            int n2 = t2.a();
            for (int i2 = 0; i2 < n2; ++i2) {
                Object object = t2.a(i2);
                if (!(object instanceof fo)) continue;
                if (hsoState.portalCount < hsoState.portalX.length) {
                    fo fo2 = (fo)object;
                    int n3 = hsoState.portalCount++;
                    hsoState.portalX[n3] = fo2.c;
                    hsoState.portalY[n3] = fo2.d;
                    hsoState.portalName[n3] = fo2.v;
                    continue;
                }
                break;
            }
        }
        catch (Throwable throwable) {
            HsoLog.e("readPortals: " + throwable);
        }
    }

    private void readMobs(HsoState hsoState) {
        t t2 = cy.k;
        if (t2 == null) {
            return;
        }
        int n2 = t2.a();
        for (int i2 = 0; i2 < n2; ++i2) {
            Object object = t2.a(i2);
            if (!(object instanceof bi)) continue;
            bj bj2 = (bj)object;
            if (bj2.dg || bj2.bD <= 0 || bj2.cQ != 1) continue;
            if (hsoState.mobCount >= hsoState.mobId.length) break;
            int n3 = hsoState.mobCount++;
            hsoState.mobId[n3] = bj2.cP;
            hsoState.mobTemplate[n3] = ((bi)object).y;
            hsoState.mobX[n3] = bj2.bg;
            hsoState.mobY[n3] = bj2.bh;
            hsoState.mobHp[n3] = bj2.bD;
        }
    }

    public static int dist(int n2, int n3, int n4, int n5) {
        int n6 = n2 - n4;
        int n7 = n3 - n5;
        return (int)Math.sqrt(n6 * n6 + n7 * n7);
    }

    public boolean moveTo(int n2, int n3) {
        cm cm2 = cy.g;
        if (cm2 == null || er.e == null) {
            return false;
        }
        try {
            short[] sArray = er.e.a(n2 / ge.C, n3 / ge.C, cm2.bg / ge.C, cm2.bh / ge.C, 20);
            cm2.bn = cm2.bg;
            cm2.bo = cm2.bh;
            cm2.cG = n2;
            cm2.cH = n3;
            cm2.de = 0;
            cm2.dl = sArray;
            HsoLog.i("moveTo (" + n2 + "," + n3 + ") path=" + (sArray == null ? "null" : "" + sArray.length));
            return sArray != null && sArray.length > 0;
        }
        catch (Throwable throwable) {
            HsoLog.e("moveTo: " + throwable);
            return false;
        }
    }

    public void stopMoving() {
        cm cm2 = cy.g;
        if (cm2 != null) {
            cm2.dl = null;
            cm2.de = 0;
        }
    }
}

