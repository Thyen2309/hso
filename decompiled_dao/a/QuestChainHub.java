/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.MainQuestHub;
import a.QuestHub;
import a.cT;
import a.cg;
import a.iCommand;
import a.mVector;

public final class QuestChainHub
extends cg {
    private static QuestChainHub instance;
    private static final String[] Q;
    private static final String[] NPC;

    public static void open() {
        if (instance == null) {
            instance = new QuestChainHub();
        }
        instance.menu();
    }

    private static int idx() {
        int n = MainQuestHub.questIndex;
        if (n < 0) {
            n = 0;
        }
        if (n >= Q.length) {
            n = Q.length - 1;
        }
        return n;
    }

    private void menu() {
        int n = QuestChainHub.idx();
        mVector mVector2 = new mVector("THEO DOI CHUOI NV");
        mVector2.add(new iCommand("NV DANG THEO DOI", 73, 0, (cg)this));
        mVector2.add(new iCommand("NV TIEP THEO", 73, 1, (cg)this));
        mVector2.add(new iCommand("NPC NV TIEP", 73, 2, (cg)this));
        mVector2.add(new iCommand("CHUYEN NV +1", 73, 3, (cg)this));
        mVector2.add(new iCommand("CHUYEN NV -1", 73, 4, (cg)this));
        mVector2.add(new iCommand("QUAY LAI", 73, 9, (cg)this));
        if (cT.o != null) {
            cT.o.a(mVector2, 2, "THEO DOI CHUOI NV", false, null);
        }
    }

    @Override
    public final void a(int n, int n2) {
        if (n != 73) {
            return;
        }
        int n3 = QuestChainHub.idx();
        if (n2 == 0) {
            cT.a("Dang theo doi: " + Q[n3]);
            return;
        }
        if (n2 == 1) {
            if (n3 + 1 < Q.length) {
                cT.a("NV tiep: " + Q[n3 + 1]);
            } else {
                cT.a("Da den NV cuoi.");
            }
            return;
        }
        if (n2 == 2) {
            if (n3 + 1 < Q.length) {
                cT.a("NPC tiep: " + NPC[n3 + 1]);
            } else {
                cT.a("Khong co NV tiep.");
            }
            return;
        }
        if (n2 == 3) {
            if (MainQuestHub.questIndex < Q.length - 1) {
                ++MainQuestHub.questIndex;
            }
            this.menu();
            return;
        }
        if (n2 == 4) {
            if (MainQuestHub.questIndex > 0) {
                --MainQuestHub.questIndex;
            }
            this.menu();
            return;
        }
        if (n2 == 9) {
            QuestHub.open();
        }
    }

    static {
        Q = new String[]{"Khoi Hanh", "Tien vao lang Soi", "Thu Thach Dau Tien", "Bia da co dai", "Nuoc mat hoi phuc", "Noi so oc sen", "Quai thu trong hang dong", "Mon qua cua Hammer", "Tang Da Ghi Nho", "Lanh dia cua loai soi", "Quai vat trong rung", "Ao giap cua chien binh", "Thuy Thu Gap Nan", "Tien ra bo bien", "San bach tuoc", "La nguy trang", "Tran Chien Ngoai Khoi", "Pha giai vong vay", "Chiec Ruong bi an", "Bac thay thuoc no", "Truy tim Giun Quai Thu", "Nguyen lieu cuoi cung", "Chuan bi pha cua hang", "Tien Vao Diet Soi", "Quai vat dam lay", "Bo cap co dai", "Gap go Benjamin", "Nen van minh co dai", "Quai vat Suoi Ma", "Truyen Thuyet Ve Mat Than", "Guardian - quai vat co dai", "Nguoi thay cua Lisa", "Lo thuoc dung cam", "Mon qua dac biet", "Con suoi tu than", "Thung Lung Da Quy", "Manh ghep ban do", "Cuoc tim kiem kho khan", "Bi an lang mo co", "Bong ma trong ham mo", "Nhung chien binh bat tu", "Huyen thoai Quai Vat Dau Bo", "Hanh trinh san tim Quai Vat trong sa mac", "Bang qua cay cau lon", "Tran chien voi Su tu sa mac", "Nghia dia cat", "Bong toi troi day", "Ma luc Da Linh Hon", "Chuyen di san Rong", "Tuong Lai The Gioi"};
        NPC = new String[]{"Linh gac", "Linh gac", "Theo huong dan NV", "Zulu", "Theo huong dan NV", "Lisa", "Hammer", "Lisa", "Theo huong dan NV", "Doubar", "Doubar", "Doubar", "Thuy thu/Linh gac", "Lisa", "Lisa", "Lisa", "Theo huong dan NV", "Theo huong dan NV", "Zoro", "Theo huong dan NV", "Theo huong dan NV", "Theo huong dan NV", "Linh gac Hang Soi Quy", "Linh gac Hang Soi Quy", "Zulu", "Zulu", "Benjamin", "Theo huong dan NV", "Theo huong dan NV", "Black Eye", "Theo huong dan NV", "Theo huong dan NV", "Theo huong dan NV", "Lisa", "Linh gac cong Nam", "Linh gac cong Nam", "Black Eye", "Black Eye", "Theo huong dan NV", "Linh gac ham", "Linh gac ham", "Benjamin", "Theo huong dan NV", "Linh gac cong Tay", "Emma", "Benjamin", "Black Eye", "Theo huong dan NV", "Theo huong dan NV", "Benjamin"};
    }
}
