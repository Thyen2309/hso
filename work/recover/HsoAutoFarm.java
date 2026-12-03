/*
 * Decompiled with CFR 0.152.
 */
public final class HsoAutoFarm {
    private static final HsoAdapter ADAPTER = new HsoAdapter();
    public static boolean manualOn;
    private static HsoSpot spot;
    private static boolean spotManual;
    private static boolean started;
    private static boolean wasLoading;
    private static boolean selfTested;
    private static int lastAction;
    private static long lastTick;
    private static long lastLog;
    private static long lastMoveAt;
    private static int moveFails;
    private static int lastMapId;
    private static int lastX;
    private static int lastY;
    private static int lastAliveMap;
    private static int lastAliveX;
    private static int lastAliveY;
    private static int lastAliveChannel;
    private static boolean lastDead;
    private static int lastPortalCount;
    private static int[] lastPortalX;
    private static int[] lastPortalY;
    private static boolean gobackActive;
    private static long deadSince;
    private static long lastReviveAt;
    private static int reviveTries;
    private static int pendingDest;
    private static int pendingPx;
    private static int pendingPy;
    private static long pendingSince;
    private static long lastPortalMove;
    private static long lastPortalLog;
    private static long lastNoRouteLog;
    private static long deathWindowStart;
    private static int deathCount;
    private static boolean autoWasOn;

    private HsoAutoFarm() {
    }

    public static void setManual(boolean bl2) {
        manualOn = bl2;
        HsoLog.i(bl2 ? "manual ON (menu)" : "manual OFF (menu)");
        if (!bl2) {
            started = false;
            gobackActive = false;
            pendingDest = -1;
            ADAPTER.stopMoving();
        }
    }

    public static void captureSpot() {
        HsoState hsoState = ADAPTER.readState();
        if (hsoState.loading) {
            HsoLog.i("captureSpot: game chua san sang");
            return;
        }
        spot = new HsoSpot(hsoState.mapId, hsoState.x, hsoState.y, hsoState.channel);
        spotManual = true;
        gobackActive = false;
        pendingDest = -1;
        HsoLog.i("SPOT map=" + hsoState.mapId + " (" + HsoMapGraph.name(hsoState.mapId) + ") pos=(" + hsoState.x + "," + hsoState.y + ") khu=" + hsoState.channel);
    }

    public static void tick() {
        long l2 = System.currentTimeMillis();
        if (l2 - lastTick < 150L) {
            return;
        }
        lastTick = l2;
        try {
            int n2;
            boolean bl2;
            HsoMapGraph.ensureLoaded();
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
            HsoAutoFarm.onMapChanged(hsoState, l2);
            HsoAutoFarm.learnLiveEdges(hsoState);
            HsoAutoFarm.snapshot(hsoState);
            boolean bl3 = bl2 = manualOn || hsoState.autoOn;
            if (bl2 && !started && !hsoState.isDead) {
                if (spot == null || !spotManual) {
                    spot = new HsoSpot(hsoState.mapId, hsoState.x, hsoState.y, hsoState.channel);
                    spotManual = false;
                }
                started = true;
                moveFails = 0;
                pendingDest = -1;
                HsoLog.i("START (manual=" + manualOn + " gameAuto=" + hsoState.autoOn + ") FARM_SPOT map=" + HsoAutoFarm.spot.mapId + " (" + HsoMapGraph.name(HsoAutoFarm.spot.mapId) + ") (" + HsoAutoFarm.spot.x + "," + HsoAutoFarm.spot.y + ")" + (spotManual ? " [da luu tay]" : ""));
            } else if (!bl2 && started && !hsoState.isDead && !gobackActive) {
                started = false;
                gobackActive = false;
                pendingDest = -1;
                ADAPTER.stopMoving();
                HsoLog.i("STOP (manual=false gameAuto=false, da huy duong di)");
            }
            if (hsoState.isDead) {
                HsoAutoFarm.handleDeath(hsoState, l2);
                return;
            }
            if (deadSince != 0L) {
                HsoLog.i("da hoi sinh | " + hsoState);
                deadSince = 0L;
                reviveTries = 0;
                HsoAutoFarm.resumeAuto();
            }
            if ((n2 = HsoBrain.decide(hsoState, spot)) != lastAction) {
                HsoLog.i("state changed -> " + HsoBrain.name(n2) + " | " + hsoState);
                lastAction = n2;
                lastLog = l2;
            } else if (l2 - lastLog >= 3000L) {
                HsoLog.i("observe " + HsoBrain.name(n2) + " | " + hsoState + " spot=" + (spot == null ? "-" : HsoAutoFarm.spot.mapId + "(" + HsoAutoFarm.spot.x + "," + HsoAutoFarm.spot.y + ")") + (gobackActive ? " goback" : ""));
                lastLog = l2;
            }
            if (!started || spot == null) {
                return;
            }
            if (gobackActive && hsoState.mapId == HsoAutoFarm.spot.mapId && HsoAdapter.dist(hsoState.x, hsoState.y, HsoAutoFarm.spot.x, HsoAutoFarm.spot.y) <= 144) {
                gobackActive = false;
                HsoAutoFarm.resumeAuto();
                HsoLog.i("goback: da ve toi diem farm (" + HsoAutoFarm.spot.x + "," + HsoAutoFarm.spot.y + "), tiep tuc farm");
            }
            if (n2 == 2) {
                HsoAutoFarm.doGoMap(hsoState, l2);
            } else if (n2 == 3) {
                HsoAutoFarm.doGoSpot(hsoState, l2);
            } else if (n2 == 1) {
                HsoAutoFarm.handleDeath(hsoState, l2);
            } else if (n2 == 4) {
                HsoLog.i("TODO HEAL hp=" + hsoState.hp + "/" + hsoState.hpMax);
            }
        }
        catch (Throwable throwable) {
            HsoLog.e("tick: " + throwable);
        }
    }

    private static void onMapChanged(HsoState hsoState, long l2) {
        int n2;
        if (lastMapId == -1) {
            lastMapId = hsoState.mapId;
            return;
        }
        if (lastMapId == hsoState.mapId) {
            return;
        }
        HsoLog.i("MAP " + lastMapId + " (" + HsoMapGraph.name(lastMapId) + ") -> " + hsoState.mapId + " (" + HsoMapGraph.name(hsoState.mapId) + ")" + (pendingDest >= 0 ? " | du kien " + pendingDest : ""));
        if (pendingDest >= 0) {
            HsoMapGraph.learn(lastMapId, hsoState.mapId, pendingPx, pendingPy);
            if (hsoState.mapId == pendingDest) {
                HsoLog.i("goback: qua cong dung map " + hsoState.mapId);
            } else {
                HsoLog.i("goback: cong dan sang map " + hsoState.mapId + " (du kien " + pendingDest + ")");
                HsoMapGraph.markBad(lastMapId, pendingDest);
            }
        } else if (!lastDead && (n2 = HsoAutoFarm.nearestLastPortal(lastX, lastY, 64)) >= 0) {
            HsoMapGraph.learn(lastMapId, hsoState.mapId, lastPortalX[n2], lastPortalY[n2]);
            HsoLog.i("graph: hoc canh " + lastMapId + " -> " + hsoState.mapId + " qua cong (" + lastPortalX[n2] + "," + lastPortalY[n2] + ")");
        }
        pendingDest = -1;
        if (gobackActive && hsoState.mapId == HsoAutoFarm.spot.mapId) {
            HsoLog.i("goback: da ve map farm " + hsoState.mapId + ", di toi (" + HsoAutoFarm.spot.x + "," + HsoAutoFarm.spot.y + ")");
        }
        lastMapId = hsoState.mapId;
    }

    private static int nearestLastPortal(int n2, int n3, int n4) {
        int n5 = -1;
        int n6 = n4 + 1;
        for (int i2 = 0; i2 < lastPortalCount; ++i2) {
            int n7 = HsoAdapter.dist(n2, n3, lastPortalX[i2], lastPortalY[i2]);
            if (n7 >= n6) continue;
            n6 = n7;
            n5 = i2;
        }
        return n5;
    }

    private static void snapshot(HsoState hsoState) {
        lastX = hsoState.x;
        lastY = hsoState.y;
        lastDead = hsoState.isDead;
        if (!hsoState.isDead) {
            lastAliveMap = hsoState.mapId;
            lastAliveX = hsoState.x;
            lastAliveY = hsoState.y;
            lastAliveChannel = hsoState.channel;
            autoWasOn = hsoState.autoOn;
        }
        lastPortalCount = hsoState.portalCount;
        for (int i2 = 0; i2 < hsoState.portalCount && i2 < lastPortalX.length; ++i2) {
            HsoAutoFarm.lastPortalX[i2] = hsoState.portalX[i2];
            HsoAutoFarm.lastPortalY[i2] = hsoState.portalY[i2];
        }
    }

    private static void learnLiveEdges(HsoState hsoState) {
        int n2;
        if (hsoState.portalCount == 0) {
            return;
        }
        for (int i2 = 0; i2 < hsoState.portalCount; ++i2) {
            n2 = HsoMapGraph.idByName(hsoState.portalName[i2]);
            if (n2 < 0 || n2 == hsoState.mapId) continue;
            HsoMapGraph.add(hsoState.mapId, n2);
        }
        if (System.currentTimeMillis() - lastPortalLog > 10000L) {
            lastPortalLog = System.currentTimeMillis();
            StringBuffer stringBuffer = new StringBuffer();
            for (n2 = 0; n2 < hsoState.portalCount; ++n2) {
                stringBuffer.append(" [").append(n2).append("](").append(hsoState.portalX[n2]).append(',').append(hsoState.portalY[n2]).append(")=").append(hsoState.portalName[n2]);
            }
            HsoLog.i("portals map " + hsoState.mapId + ":" + stringBuffer.toString());
        }
    }

    private static void handleDeath(HsoState hsoState, long l2) {
        boolean bl2;
        if (spot == null && lastAliveMap >= 0) {
            spot = new HsoSpot(lastAliveMap, lastAliveX, lastAliveY, lastAliveChannel);
            spotManual = true;
            HsoLog.i("DEAD: lay vi tri song cuoi cung lam spot map=" + HsoAutoFarm.spot.mapId + " (" + HsoAutoFarm.spot.x + "," + HsoAutoFarm.spot.y + ")");
        }
        if (deadSince == 0L) {
            deadSince = l2;
            reviveTries = 0;
            lastReviveAt = 0L;
            if (l2 - deathWindowStart > 600000L) {
                deathWindowStart = l2;
                deathCount = 0;
            }
            HsoLog.i("DEAD lan " + ++deathCount + " tai map " + hsoState.mapId + " (" + HsoMapGraph.name(hsoState.mapId) + ") | hp=" + hsoState.hp + " db=" + hsoState.db + " started=" + started + " manual=" + manualOn + " auto=" + hsoState.autoOn + " spot=" + (spot == null ? "-" : HsoAutoFarm.spot.mapId + "(" + HsoAutoFarm.spot.x + "," + HsoAutoFarm.spot.y + ")"));
            if (deathCount > 5) {
                HsoLog.e("chet qua 5 lan trong 10 phut -> dung mod");
                started = false;
                gobackActive = false;
                manualOn = false;
                ADAPTER.stopMoving();
                return;
            }
        }
        if (!started && !manualOn) {
            return;
        }
        if (spot == null) {
            return;
        }
        if (l2 - deadSince < 1500L) {
            return;
        }
        if (lastReviveAt != 0L && l2 - lastReviveAt < 5000L) {
            return;
        }
        if (reviveTries >= 4) {
            if (l2 - lastLog >= 3000L) {
                HsoLog.e("khong hoi sinh duoc sau " + reviveTries + " lan thu");
                lastLog = l2;
            }
            return;
        }
        boolean bl3 = bl2 = HsoAutoFarm.spot.mapId == 0 || HsoMapGraph.nextHop(0, HsoAutoFarm.spot.mapId) >= 0;
        byte by2 = !bl2 ? (byte)1 : (reviveTries >= 2 ? (byte)1 : 0);
        gobackActive = by2 == 0;
        pendingDest = -1;
        ADAPTER.stopMoving();
        try {
            if (cy.g != null) {
                if (by2 == 0) {
                    cy.g.a(3, 0);
                } else {
                    cy.g.a(1, 0);
                }
            } else {
                gr.a().c(by2);
            }
            lastReviveAt = l2;
            HsoLog.i("REVIVE try=" + ++reviveTries + " " + (by2 == 0 ? "ve lang (0)" : "hoi sinh tai cho (1)") + " | spot map " + HsoAutoFarm.spot.mapId + (bl2 ? "" : " [khong co duong tu lang]"));
        }
        catch (Throwable throwable) {
            HsoLog.e("revive: " + throwable);
        }
    }

    private static void resumeAuto() {
        try {
            if (autoWasOn && cm.p < 0) {
                cm.p = 0;
                cm.fX = true;
                HsoLog.i("bat lai Auto cua game");
            }
        }
        catch (Throwable throwable) {
            HsoLog.e("resumeAuto: " + throwable);
        }
    }

    private static void doGoMap(HsoState hsoState, long l2) {
        boolean bl2;
        if (hsoState.mapId == HsoAutoFarm.spot.mapId) {
            gobackActive = true;
            return;
        }
        int n2 = HsoMapGraph.nextHop(hsoState.mapId, HsoAutoFarm.spot.mapId);
        if (n2 < 0) {
            if (l2 - lastNoRouteLog > 5000L) {
                lastNoRouteLog = l2;
                HsoLog.e("GO_MAP: khong co duong map " + hsoState.mapId + " (" + HsoMapGraph.name(hsoState.mapId) + ") -> " + HsoAutoFarm.spot.mapId + " (" + HsoMapGraph.name(HsoAutoFarm.spot.mapId) + ")");
            }
            return;
        }
        int[] nArray = HsoAutoFarm.findPortal(hsoState, n2);
        if (nArray == null) {
            HsoMapGraph.markBad(hsoState.mapId, n2);
            if (l2 - lastNoRouteLog > 2000L) {
                lastNoRouteLog = l2;
                HsoLog.e("GO_MAP: map " + hsoState.mapId + " khong co cong sang map " + n2 + " (" + HsoMapGraph.name(n2) + ")");
            }
            return;
        }
        int n3 = nArray[0];
        int n4 = nArray[1];
        boolean bl3 = HsoAdapter.dist(hsoState.x, hsoState.y, n3, n4) <= 30;
        boolean bl4 = bl2 = pendingDest == n2 && l2 - pendingSince > 2500L && l2 - lastPortalMove > 8000L;
        if (!hsoState.moving && l2 - lastPortalMove > 700L || bl2) {
            lastPortalMove = l2;
            pendingDest = n2;
            pendingPx = n3;
            pendingPy = n4;
            pendingSince = l2;
            boolean bl5 = ADAPTER.moveTo(n3, n4);
            HsoLog.i("GO_MAP: map " + hsoState.mapId + " -> " + n2 + " (" + HsoMapGraph.name(n2) + ") qua cong (" + n3 + "," + n4 + ")" + (bl3 ? " [dang dung tai cong]" : "") + (bl5 ? "" : " [path=null, thu lai]"));
        }
    }

    private static int[] findPortal(HsoState hsoState, int n2) {
        int n3;
        int[] nArray = new int[2];
        if (HsoMapGraph.learnedPortal(hsoState.mapId, n2, nArray) && (n3 = HsoAutoFarm.nearestPortal(hsoState, nArray[0], nArray[1], 64)) >= 0) {
            return new int[]{hsoState.portalX[n3], hsoState.portalY[n3]};
        }
        n3 = -1;
        int n4 = 0x40000000;
        for (int i2 = 0; i2 < hsoState.portalCount; ++i2) {
            int n5;
            if (!HsoMapGraph.nameMatches(n2, hsoState.portalName[i2]) || (n5 = HsoAdapter.dist(hsoState.x, hsoState.y, hsoState.portalX[i2], hsoState.portalY[i2])) >= n4) continue;
            n4 = n5;
            n3 = i2;
        }
        if (n3 >= 0) {
            return new int[]{hsoState.portalX[n3], hsoState.portalY[n3]};
        }
        if (hsoState.portalCount == 1) {
            return new int[]{hsoState.portalX[0], hsoState.portalY[0]};
        }
        return null;
    }

    private static int nearestPortal(HsoState hsoState, int n2, int n3, int n4) {
        int n5 = -1;
        int n6 = n4 + 1;
        for (int i2 = 0; i2 < hsoState.portalCount; ++i2) {
            int n7 = HsoAdapter.dist(n2, n3, hsoState.portalX[i2], hsoState.portalY[i2]);
            if (n7 >= n6) continue;
            n6 = n7;
            n5 = i2;
        }
        return n5;
    }

    private static void doGoSpot(HsoState hsoState, long l2) {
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
    }

    static {
        lastAction = -1;
        lastMapId = -1;
        lastAliveMap = -1;
        lastPortalX = new int[16];
        lastPortalY = new int[16];
        pendingDest = -1;
    }
}

