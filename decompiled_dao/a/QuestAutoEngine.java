/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.MainQuestHub;
import a.ManagerAttack;
import a.ew;
import a.mVector;
import a.qA;

public final class QuestAutoEngine
implements Runnable {
    public static boolean enabled = false;
    public static int mode = 0;
    public static String status = "TAT";
    private static Thread worker;
    private static long lastAction;

    private QuestAutoEngine() {
    }

    public static synchronized void setEnabled(boolean bl) {
        enabled = bl;
        if (bl) {
            status = "DANG KHOI DONG";
            if (worker == null || !worker.isAlive()) {
                worker = new Thread(new QuestAutoEngine());
                worker.start();
            }
        } else {
            status = "TAT";
            mode = 0;
            MainQuestHub.enabled = false;
            QuestAutoEngine.stopCombat();
        }
    }

    @Override
    public void run() {
        while (enabled) {
            try {
                QuestAutoEngine.update();
                Thread.sleep(1200L);
            }
            catch (Throwable throwable) {
                status = "LOI AUTO NV";
                try {
                    Thread.sleep(2000L);
                }
                catch (Throwable throwable2) {}
            }
        }
    }

    private static ew first(mVector mVector2) {
        if (mVector2 == null) {
            return null;
        }
        for (int i = 0; i < mVector2.c(); ++i) {
            Object object = mVector2.a(i);
            if (!(object instanceof ew)) continue;
            return (ew)object;
        }
        return null;
    }

    private static String title(ew ew2) {
        if (ew2 == null) {
            return "";
        }
        if (ew2.k != null && ew2.k.length() > 0) {
            return ew2.k;
        }
        if (ew2.l != null && ew2.l.length() > 0) {
            return ew2.l;
        }
        if (ew2.n != null && ew2.n.length() > 0) {
            return ew2.n;
        }
        return "";
    }

    private static boolean progressComplete(ew ew2) {
        if (ew2 == null) {
            return false;
        }
        if (ew2.p == null || ew2.q == null) {
            return false;
        }
        if (ew2.p.length == 0 || ew2.q.length < ew2.p.length) {
            return false;
        }
        for (int i = 0; i < ew2.p.length; ++i) {
            if (ew2.q[i] >= ew2.p[i]) continue;
            return false;
        }
        return true;
    }

    private static void stopCombat() {
        try {
            ManagerAttack.isAutoFirePro = false;
            ManagerAttack.nhieuQuai = false;
            ManagerAttack.chiMot = false;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void update() {
        if (!enabled) {
            return;
        }
        ew ew2 = QuestAutoEngine.first(ew.b);
        if (ew2 != null) {
            long l;
            MainQuestHub.enabled = false;
            QuestAutoEngine.stopCombat();
            mode = 6;
            status = "CHO TRA NV: " + QuestAutoEngine.title(ew2);
            qA qA2 = null;
            try {
                qA2 = qA.a(ew2.i, (byte)2);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            if (qA2 != null && (l = System.currentTimeMillis()) - lastAction >= 3500L) {
                lastAction = l;
                status = "DANG TRA NV: " + QuestAutoEngine.title(ew2);
                try {
                    ew2.b();
                }
                catch (Throwable throwable) {
                    status = "LOI MO NPC TRA NV";
                }
            }
            return;
        }
        ew ew3 = QuestAutoEngine.first(ew.c);
        if (ew3 != null) {
            if (QuestAutoEngine.progressComplete(ew3)) {
                MainQuestHub.enabled = false;
                QuestAutoEngine.stopCombat();
                mode = 6;
                status = "DA DU MUC TIEU - CHO SERVER HOAN TAT: " + QuestAutoEngine.title(ew3);
                return;
            }
            MainQuestHub.enabled = true;
            mode = 1;
            status = "DANG LAM: " + QuestAutoEngine.title(ew3);
            MainQuestHub.update();
            return;
        }
        MainQuestHub.enabled = false;
        QuestAutoEngine.stopCombat();
        mode = 2;
        status = "KHONG CO NV CHINH - CHUYEN AUTO TIM NV";
    }

    static {
        lastAction = 0L;
    }
}
