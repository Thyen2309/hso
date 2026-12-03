/*
 * Decompiled with CFR 0.152.
 */
public final class HsoAutoFarm {
    private static final HsoAdapter ADAPTER = new HsoAdapter();
    public static boolean manualOn;
    private static HsoSpot spot;
    private static boolean started;
    private static boolean wasLoading;
    private static boolean selfTested;
    private static int lastAction;
    private static long lastTick;
    private static long lastLog;
    private static long lastMoveAt;
    private static int moveFails;

    private HsoAutoFarm() {
    }

    public static void setManual(boolean bl2) {
        manualOn = bl2;
        HsoLog.i(bl2 ? "manual ON (menu)" : "manual OFF (menu)");
        if (!bl2) {
            started = false;
            ADAPTER.stopMoving();
        }
    }

    public static void tick() {
        long l2 = System.currentTimeMillis();
        if (l2 - lastTick < 150L) {
            return;
        }
        lastTick = l2;
        try {
            boolean bl2;
            HsoState hsoState = ADAPTER.readState();
            if (!selfTested) {
                selfTested = true;
                try {
                    HsoMenu.selfTest();
                }
                catch (Throwable throwable) {
                    HsoLog.e("menu selfTest: " + throwable);
                }
            }
            boolean bl3 = bl2 = manualOn || hsoState.autoOn;
            if (hsoState.loading) {
                if (!wasLoading) {
                    HsoLog.i("waiting for game state (login/loading)");
                }
                wasLoading = true;
                return;
            }
            if (wasLoading) {
                HsoLog.i("game state ready | " + hsoState);
                wasLoading = false;
            }
            if (bl2 && !started && !hsoState.isDead) {
                spot = new HsoSpot(hsoState.mapId, hsoState.x, hsoState.y);
                started = true;
                moveFails = 0;
                HsoLog.i("START (manual=" + manualOn + " gameAuto=" + hsoState.autoOn + ") FARM_SPOT map=" + HsoAutoFarm.spot.mapId + " (" + HsoAutoFarm.spot.x + "," + HsoAutoFarm.spot.y + ")");
            } else if (!bl2 && started) {
                started = false;
                ADAPTER.stopMoving();
                HsoLog.i("STOP (manual=false gameAuto=false, da huy duong di)");
            }
            int n2 = HsoBrain.decide(hsoState, spot);
            if (n2 != lastAction) {
                HsoLog.i("state changed -> " + HsoBrain.name(n2) + " | " + hsoState);
                lastAction = n2;
                lastLog = l2;
            } else if (l2 - lastLog >= 3000L) {
                HsoLog.i("observe " + HsoBrain.name(n2) + " | " + hsoState + " spot=" + (spot == null ? "-" : HsoAutoFarm.spot.mapId + "(" + HsoAutoFarm.spot.x + "," + HsoAutoFarm.spot.y + ")"));
                lastLog = l2;
            }
            if (!started || spot == null) {
                return;
            }
            if (n2 == 3) {
                if (!hsoState.moving && l2 - lastMoveAt > 800L) {
                    lastMoveAt = l2;
                    if (ADAPTER.moveTo(HsoAutoFarm.spot.x, HsoAutoFarm.spot.y)) {
                        moveFails = 0;
                    } else if (++moveFails >= 3) {
                        moveFails = 0;
                        lastMoveAt = l2 + 5000L;
                        HsoLog.e("GO_SPOT: khong tim duoc duong, thu lai sau 5s");
                    }
                }
            } else if (n2 == 2) {
                HsoLog.i("TODO GO_MAP: map hien tai " + hsoState.mapId + " != farm " + HsoAutoFarm.spot.mapId);
            } else if (n2 == 1) {
                HsoLog.i("TODO REVIVE");
            } else if (n2 == 4) {
                HsoLog.i("TODO HEAL hp=" + hsoState.hp + "/" + hsoState.hpMax);
            }
        }
        catch (Throwable throwable) {
            HsoLog.e("tick: " + throwable);
        }
    }

    static {
        lastAction = -1;
    }
}

