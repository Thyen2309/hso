/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.AUTO;
import a.CLASSchonkhu;
import a.Item;

public class ManagerChienTruong {
    public static boolean isAutoHsChienTruong = false;
    public static long time = 0L;
    public static long timeII = 0L;
    public static boolean isAutoItemCT = false;
    public static boolean isThoatKetDiemLag = false;
    public static boolean isAutoDangKyCT = false;
    public static boolean isSauCTVemapUp = false;
    private static int currentKhuItem = 1;
    private static int currentItemIndex = 0;
    private static long nextActionAt = 0L;
    private static final long[] khuCooldownUntil = new long[6];
    private static final String[] ITEM_CT = new String[]{"Cuong no Nha", "Cuong no Linh", "Bien hinh"};

    public static void update() {
        if (isAutoItemCT) {
            ManagerChienTruong.updateAutoItemCT();
        }
        if (isThoatKetDiemLag) {
            ManagerChienTruong.updateThoatKet();
        }
        if (isAutoDangKyCT) {
            ManagerChienTruong.goToDangKy();
        }
        if (isSauCTVemapUp) {
            ManagerChienTruong.updateSauCT();
        }
    }

    public static void goToDangKy() {
    }

    private static void updateAutoItemCT() {
        long l = System.currentTimeMillis();
        if (l < nextActionAt) {
            return;
        }
        if (currentKhuItem < 1 || currentKhuItem > 5) {
            currentKhuItem = 1;
        }
        if (l < khuCooldownUntil[currentKhuItem]) {
            ManagerChienTruong.moveNextKhu(l);
            return;
        }
        int n = ManagerChienTruong.findItemId(currentItemIndex);
        if (n >= 0) {
            AUTO.useItem(n);
        }
        if (++currentItemIndex >= 3) {
            currentItemIndex = 0;
            ManagerChienTruong.khuCooldownUntil[ManagerChienTruong.currentKhuItem] = l + 270000L;
            ManagerChienTruong.moveNextKhu(l);
        } else {
            nextActionAt = l + 1000L;
        }
    }

    private static void moveNextKhu(long l) {
        if (++currentKhuItem > 5) {
            currentKhuItem = 1;
        }
        AUTO.KhuCT = currentKhuItem;
        CLASSchonkhu.chonKhuChiDinh();
        nextActionAt = l + 2000L;
    }

    private static int findItemId(int n) {
        if (n < 0 || n >= 3 || Item.V == null) {
            return -1;
        }
        String string = ITEM_CT[n];
        int n2 = Item.V.c();
        for (int i = 0; i < n2; ++i) {
            String string2;
            Object object = Item.V.a(i);
            if (!(object instanceof Item)) continue;
            Item item = (Item)object;
            if (item.itemName == null || (string2 = ManagerChienTruong.normalizeVietnamese(item.itemName)).indexOf(string.toLowerCase()) < 0) continue;
            return item.O;
        }
        return -1;
    }

    private static String normalizeVietnamese(String string) {
        if (string == null) {
            return "";
        }
        string = string.toLowerCase();
        String string2 = "\u00e0\u00e1\u1ea1\u1ea3\u00e3\u00e2\u1ea7\u1ea5\u1ead\u1ea9\u1eab\u0103\u1eb1\u1eaf\u1eb7\u1eb3\u1eb5\u00e8\u00e9\u1eb9\u1ebb\u1ebd\u00ea\u1ec1\u1ebf\u1ec7\u1ec3\u1ec5\u00ec\u00ed\u1ecb\u1ec9\u0129\u00f2\u00f3\u1ecd\u1ecf\u00f5\u00f4\u1ed3\u1ed1\u1ed9\u1ed5\u1ed7\u01a1\u1edd\u1edb\u1ee3\u1edf\u1ee1\u00f9\u00fa\u1ee5\u1ee7\u0169\u01b0\u1eeb\u1ee9\u1ef1\u1eed\u1eef\u1ef3\u00fd\u1ef5\u1ef7\u1ef9\u0111";
        String string3 = "aaaaaaaaaaaaaaaaaeeeeeeeeeeeiiiiiooooooooooooooooouuuuuuuuuuuyyyyyd";
        StringBuffer stringBuffer = new StringBuffer(string.length());
        for (int i = 0; i < string.length(); ++i) {
            char c = string.charAt(i);
            int n = string2.indexOf(c);
            stringBuffer.append(n >= 0 ? string3.charAt(n) : c);
        }
        return stringBuffer.toString();
    }

    private static void updateThoatKet() {
    }

    private static void updateSauCT() {
    }
}
