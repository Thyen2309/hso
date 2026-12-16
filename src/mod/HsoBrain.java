/*
 * Decompiled with CFR 0.152.
 */
public final class HsoBrain {
    public static final int WAIT = 0;
    public static final int REVIVE = 1;
    public static final int GO_MAP = 2;
    public static final int GO_SPOT = 3;
    public static final int HEAL = 4;
    public static final int FARM = 5;

    private HsoBrain() {
    }

    public static String name(int n2) {
        switch (n2) {
            case 0: {
                return "WAIT";
            }
            case 1: {
                return "REVIVE";
            }
            case 2: {
                return "GO_MAP";
            }
            case 3: {
                return "GO_SPOT";
            }
            case 4: {
                return "HEAL";
            }
            case 5: {
                return "FARM";
            }
        }
        return "?";
    }

    public static int decide(HsoState hsoState, HsoSpot hsoSpot) {
        if (hsoState.loading || hsoState.mapId < 0) {
            return 0;
        }
        if (hsoState.isDead) {
            return 1;
        }
        if (hsoSpot == null) {
            return 0;
        }
        if (hsoState.mapId != hsoSpot.mapId) {
            return 2;
        }
        int radius = HsoAutoFarm.gobackActive ? HsoConfig.ARRIVE_RADIUS_PX : HsoConfig.FARM_RADIUS_PX;
        if (HsoAdapter.dist(hsoState.x, hsoState.y, hsoSpot.x, hsoSpot.y) > radius) {
            return 3;
        }
        if (hsoState.hpMax > 0 && hsoState.hp * 100 < hsoState.hpMax * 45) {
            return 4;
        }
        return 5;
    }
}

