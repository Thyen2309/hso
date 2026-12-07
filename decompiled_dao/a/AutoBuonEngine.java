/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.BuonConfig;
import a.LoadMap;
import a.MapNe;
import a.Player;
import a.cE;
import a.cR;
import a.cT;
import a.cW;
import a.qA;
import java.util.Calendar;

public final class AutoBuonEngine
implements Runnable {
    private static boolean running;
    private static Thread thread;
    private static int targetMap;
    private static long lastAction;
    private static long lastStockMessage;
    private static boolean lastModeBuon;

    public static synchronized void ensureStarted() {
        if (running) {
            return;
        }
        running = true;
        thread = new Thread(new AutoBuonEngine());
        thread.start();
    }

    public static synchronized void stop() {
        running = false;
    }

    @Override
    public void run() {
        while (running) {
            try {
                if (!BuonConfig.isAutoBuon()) {
                    running = false;
                    break;
                }
                AutoBuonEngine.tick();
                Thread.sleep(900L);
            }
            catch (Throwable throwable) {
                try {
                    Thread.sleep(1500L);
                }
                catch (Throwable throwable2) {}
            }
        }
    }

    private static boolean isForbiddenTime() {
        try {
            int n = Calendar.getInstance().get(11);
            return n >= 10 && n < 16;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void syncMode() {
        boolean bl = BuonConfig.isHuongBuon();
        if (bl != lastModeBuon) {
            lastModeBuon = bl;
            targetMap = bl ? 19 : 21;
            lastAction = 0L;
        }
        if (bl) {
            if (targetMap != 19 && targetMap != 39 && targetMap != 52 && targetMap != 8) {
                targetMap = 19;
            }
        } else if (targetMap != 21) {
            targetMap = 21;
        }
    }

    private static void tick() {
        if (cT.p == null || cR.f == null) {
            return;
        }
        AutoBuonEngine.syncMode();
        if (AutoBuonEngine.isForbiddenTime()) {
            return;
        }
        int n = cT.p.d;
        if (n != targetMap) {
            cW.diChuyenToiMap((int)targetMap);
            return;
        }
        if (BuonConfig.isHuongCuop()) {
            if (targetMap == 21) {
                AutoBuonEngine.approachNpc("Frank");
            }
            return;
        }
        if (targetMap == 19 || targetMap == 39 || targetMap == 52) {
            AutoBuonEngine.approachNpc("Dylan");
        } else if (targetMap == 8) {
            AutoBuonEngine.approachNpc("Graham");
        }
    }

    private static boolean containsIgnoreCase(String string, String string2) {
        return string != null && string2 != null && string.toLowerCase().indexOf(string2.toLowerCase()) >= 0;
    }

    private static boolean npcNameMatches(qA qA2, String string) {
        return AutoBuonEngine.containsIgnoreCase(qA2.cB, string) || AutoBuonEngine.containsIgnoreCase(qA2.cC, string) || AutoBuonEngine.containsIgnoreCase(qA2.cD, string) || AutoBuonEngine.containsIgnoreCase(qA2.cE, string);
    }

    private static void approachNpc(String string) {
        if (cR.i == null || cR.f == null) {
            return;
        }
        qA qA2 = null;
        int n = Integer.MAX_VALUE;
        for (int i = 0; i < cR.i.c(); ++i) {
            int n2;
            qA qA3;
            Object object = cR.i.a(i);
            if (!(object instanceof qA) || !AutoBuonEngine.npcNameMatches(qA3 = (qA)object, string) || (n2 = qA.c(cR.f.x, cR.f.y, qA3.x, qA3.y)) >= n) continue;
            n = n2;
            qA2 = qA3;
        }
        if (qA2 == null) {
            return;
        }
        if (n >= 50) {
            cR.f.bf = cR.f.x;
            cR.f.bg = cR.f.y;
            short[] sArray = MapNe.findPath(qA2.x / LoadMap.l, qA2.y / LoadMap.l, cR.f.x / LoadMap.l, cR.f.y / LoadMap.l, 200);
            if (sArray != null && sArray.length <= 200) {
                cR.f.cN = sArray;
                cR.f.cI = 0;
                Player.O = qA2.x;
                Player.P = qA2.y;
                Player.Q = 9;
            }
            return;
        }
        long l = System.currentTimeMillis();
        if (l - lastAction < 2500L) {
            return;
        }
        lastAction = l;
        if (cT.o != null && cT.o.a) {
            return;
        }
        cE.gI().getlist_from_npc((byte)qA2.ct);
        try {
            long l2 = System.currentTimeMillis() + 1800L;
            while (!(System.currentTimeMillis() >= l2 || cT.o != null && cT.o.a)) {
                Thread.sleep(100L);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (cT.o != null && cT.o.a) {
            cE.gI().l((byte)2);
        }
    }

    public static synchronized void nextSellerMap() {
        if (!BuonConfig.isHuongBuon()) {
            targetMap = 21;
            lastAction = 0L;
            return;
        }
        targetMap = targetMap == 19 ? 39 : (targetMap == 39 ? 52 : 19);
        lastAction = 0L;
    }

    public static synchronized void goSell() {
        targetMap = BuonConfig.isHuongBuon() ? 8 : 21;
        lastAction = 0L;
    }

    public static synchronized void goBuyAgain() {
        targetMap = BuonConfig.isHuongBuon() ? 19 : 21;
        lastAction = 0L;
    }

    public static synchronized void manualGoToMap(int n) {
        targetMap = n;
        lastAction = 0L;
        try {
            cW.diChuyenToiMap((int)n);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (BuonConfig.isAutoBuon()) {
                AutoBuonEngine.ensureStarted();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean isOutOfStockMessage(String string) {
        if (string == null) {
            return false;
        }
        String string2 = string.toLowerCase();
        if (string2.indexOf("het hang") >= 0 || string2.indexOf("h?t h?ng") >= 0) {
            return true;
        }
        if (string2.indexOf("khong con hang") >= 0 || string2.indexOf("kh?ng c?n h?ng") >= 0) {
            return true;
        }
        if (string2.indexOf("het da") >= 0 || string2.indexOf("h?t ??") >= 0) {
            return true;
        }
        if (string2.indexOf("het") >= 0 || string2.indexOf("h?t") >= 0) {
            return string2.indexOf("saph") >= 0 || string2.indexOf("ruby") >= 0 || string2.indexOf("kim") >= 0 || string2.indexOf("ngoc trai") >= 0 || string2.indexOf("ng?c trai") >= 0;
        }
        return false;
    }

    private static boolean isBoughtMessage(String string) {
        if (string == null) {
            return false;
        }
        String string2 = string.toLowerCase();
        return string2.indexOf("mua") >= 0 && (string2.indexOf("thanh cong") >= 0 || string2.indexOf("th?nh c?ng") >= 0 || string2.indexOf("da mua") >= 0);
    }

    private static boolean isSoldMessage(String string) {
        if (string == null) {
            return false;
        }
        String string2 = string.toLowerCase();
        return !(string2.indexOf("ban") < 0 && string2.indexOf("b?n") < 0 || string2.indexOf("thanh cong") < 0 && string2.indexOf("th?nh c?ng") < 0 && string2.indexOf("hoan thanh") < 0 && string2.indexOf("ho?n th?nh") < 0);
    }

    public static synchronized void onServerMessage(String string) {
        try {
            if (!BuonConfig.isAutoBuon()) {
                return;
            }
            if (AutoBuonEngine.isOutOfStockMessage(string)) {
                long l = System.currentTimeMillis();
                if (l - lastStockMessage < 3000L) {
                    return;
                }
                lastStockMessage = l;
                AutoBuonEngine.nextSellerMap();
                cT.r = null;
                return;
            }
            if (BuonConfig.isHuongBuon() && AutoBuonEngine.isBoughtMessage(string)) {
                AutoBuonEngine.goSell();
                cT.r = null;
                return;
            }
            if (AutoBuonEngine.isSoldMessage(string)) {
                AutoBuonEngine.goBuyAgain();
                cT.r = null;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    static {
        targetMap = 19;
        lastModeBuon = true;
    }
}
