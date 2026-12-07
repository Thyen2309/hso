/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.QuestAutoEngine;
import a.QuestHub;
import a.cT;
import a.cg;
import a.iCommand;
import a.mVector;

public final class QuestAutoHub
extends cg {
    private static QuestAutoHub instance;

    public static void open() {
        if (instance == null) {
            instance = new QuestAutoHub();
        }
        instance.menu();
    }

    private void menu() {
        mVector mVector2 = new mVector("AUTO DONG BO + TIM NV");
        mVector2.add(new iCommand((QuestAutoEngine.enabled ? "TAT" : "BAT") + " AUTO TIM NV", 75, 0, (cg)this));
        mVector2.add(new iCommand("TRANG THAI AUTO", 75, 1, (cg)this));
        mVector2.add(new iCommand("QUET NV NGAY", 75, 2, (cg)this));
        mVector2.add(new iCommand("QUAY LAI", 75, 9, (cg)this));
        if (cT.o != null) {
            cT.o.a(mVector2, 2, "AUTO DONG BO + TIM NV", false, null);
        }
    }

    @Override
    public final void a(int n, int n2) {
        if (n != 75) {
            return;
        }
        if (n2 == 0) {
            QuestAutoEngine.setEnabled(!QuestAutoEngine.enabled);
            this.menu();
            return;
        }
        if (n2 == 1) {
            cT.a(QuestAutoEngine.status);
            return;
        }
        if (n2 == 2) {
            QuestAutoEngine.update();
            cT.a(QuestAutoEngine.status);
            return;
        }
        if (n2 == 9) {
            QuestHub.open();
        }
    }
}
