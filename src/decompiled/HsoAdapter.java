/*
 * Decompiled with CFR 0.152.
 */
public final class HsoAdapter {
    public HsoState readState() {
        HsoState hsoState = new HsoState();
        ge ge2 = er.u;
        cm cm2 = cy.g;
        if (ge2 == null || cm2 == null || ge2.m <= 0) {
            hsoState.loading = true;
            return hsoState;
        }
        hsoState.tileSize = ge.C;
        hsoState.mapId = ge2.m;
        hsoState.x = cm2.bg;
        hsoState.y = cm2.bh;
        hsoState.hp = cm2.bD;
        hsoState.hpMax = cm2.bE;
        hsoState.isDead = cm2.db == 4 || cm2.bD <= 0;
        hsoState.autoOn = cm.p > -1;
        hsoState.moving = cm2.dl != null;
        this.readMobs(hsoState, cm2.bg, cm2.bh);
        return hsoState;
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

    private void readMobs(HsoState hsoState, int n2, int n3) {
        t t2 = cy.k;
        if (t2 == null) {
            return;
        }
        int n4 = t2.a();
        for (int i2 = 0; i2 < n4; ++i2) {
            Object object = t2.a(i2);
            if (!(object instanceof bi)) continue;
            bj bj2 = (bj)object;
            if (bj2.dg || bj2.bD <= 0 || bj2.cQ != 1) continue;
            if (hsoState.mobCount >= hsoState.mobId.length) break;
            int n5 = hsoState.mobCount++;
            hsoState.mobId[n5] = bj2.cP;
            hsoState.mobTemplate[n5] = ((bi)object).y;
            hsoState.mobX[n5] = bj2.bg;
            hsoState.mobY[n5] = bj2.bh;
            hsoState.mobHp[n5] = bj2.bD;
        }
    }

    public static int dist(int n2, int n3, int n4, int n5) {
        int n6 = n2 - n4;
        int n7 = n3 - n5;
        return (int)Math.sqrt(n6 * n6 + n7 * n7);
    }
}

