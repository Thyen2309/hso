/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.MainQuestHub;
import a.QuestHub;
import a.cT;
import a.cg;
import a.ew;
import a.iCommand;
import a.mVector;

public final class QuestSyncHub
extends cg {
    private static QuestSyncHub instance;

    public static void open() {
        if (instance == null) {
            instance = new QuestSyncHub();
        }
        instance.menu();
    }

    private void menu() {
        mVector mVector2 = new mVector("DONG BO NV DANG LAM");
        mVector2.add(new iCommand("DOC NV CHINH DANG LAM", 74, 0, (cg)this));
        mVector2.add(new iCommand("DOC NV PHU DANG LAM", 74, 1, (cg)this));
        mVector2.add(new iCommand("DONG BO NV CHINH", 74, 2, (cg)this));
        mVector2.add(new iCommand("QUAY LAI", 74, 9, (cg)this));
        if (cT.o != null) {
            cT.o.a(mVector2, 2, "DONG BO NV DANG LAM", false, null);
        }
    }

    private static ew first(mVector mVector2) {
        if (mVector2 == null || mVector2.c() <= 0) {
            return null;
        }
        Object object = mVector2.a(0);
        if (object instanceof ew) {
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

    private static String norm(String string) {
        if (string == null) {
            return "";
        }
        string = string.toLowerCase();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < string.length(); ++i) {
            char c = string.charAt(i);
            if ((c < 'a' || c > 'z') && (c < '0' || c > '9')) continue;
            stringBuffer.append(c);
        }
        return stringBuffer.toString();
    }

    private static int matchMain(String string) {
        String string2 = QuestSyncHub.norm(string);
        if (string2.length() < 3) {
            return -1;
        }
        String[] stringArray = new String[]{"Khoi Hanh", "Tien vao lang Soi", "Thu Thach Dau Tien", "Bia da co dai", "Nuoc mat hoi phuc", "Noi so oc sen", "Quai thu trong hang dong", "Mon qua cua Hammer", "Tang Da Ghi Nho", "Lanh dia cua loai soi", "Quai vat trong rung", "Ao giap cua chien binh", "Thuy Thu Gap Nan", "Tien ra bo bien", "San bach tuoc", "La nguy trang", "Tran Chien Ngoai Khoi", "Pha giai vong vay", "Chiec Ruong bi an", "Bac thay thuoc no", "Truy tim Giun Quai Thu", "Nguyen lieu cuoi cung", "Chuan bi pha cua hang", "Tien Vao Diet Soi", "Quai vat dam lay", "Bo cap co dai", "Gap go Benjamin", "Nen van minh co dai", "Quai vat Suoi Ma", "Truyen Thuyet Ve Mat Than", "Guardian - quai vat co dai", "Nguoi thay cua Lisa", "Lo thuoc dung cam", "Mon qua dac biet", "Con suoi tu than", "Thung Lung Da Quy", "Manh ghep ban do", "Cuoc tim kiem kho khan", "Bi an lang mo co", "Bong ma trong ham mo", "Nhung chien binh bat tu", "Huyen thoai Quai Vat Dau Bo", "Hanh trinh san tim Quai Vat trong sa mac", "Bang qua cay cau lon", "Tran chien voi Su tu sa mac", "Nghia dia cat", "Bong toi troi day", "Ma luc Da Linh Hon", "Chuyen di san Rong", "Tuong Lai The Gioi"};
        for (int i = 0; i < stringArray.length; ++i) {
            String string3 = QuestSyncHub.norm(stringArray[i]);
            if (!string3.equals(string2) && string3.indexOf(string2) < 0 && string2.indexOf(string3) < 0) continue;
            return i;
        }
        return -1;
    }

    @Override
    public final void a(int n, int n2) {
        if (n != 74) {
            return;
        }
        if (n2 == 0) {
            ew ew2 = QuestSyncHub.first(ew.c);
            cT.a(ew2 == null ? "Khong co NV chinh dang lam." : "NV chinh dang lam: " + QuestSyncHub.title(ew2));
            return;
        }
        if (n2 == 1) {
            ew ew3 = QuestSyncHub.first(ew.d);
            cT.a(ew3 == null ? "Khong co NV phu dang lam." : "NV phu dang lam: " + QuestSyncHub.title(ew3));
            return;
        }
        if (n2 == 2) {
            ew ew4 = QuestSyncHub.first(ew.c);
            if (ew4 == null) {
                cT.a("Chua nhan NV chinh.");
                return;
            }
            String string = QuestSyncHub.title(ew4);
            int n3 = QuestSyncHub.matchMain(string);
            if (n3 < 0) {
                cT.a("Chua khop danh sach: " + string);
                return;
            }
            MainQuestHub.questIndex = n3;
            cT.a("Da dong bo NV " + (n3 + 1) + ": " + string);
            return;
        }
        if (n2 == 9) {
            QuestHub.open();
        }
    }
}
