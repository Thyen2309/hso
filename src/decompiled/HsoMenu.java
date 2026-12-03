/*
 * Decompiled with CFR 0.152.
 */
public final class HsoMenu
extends ez {
    private static final HsoMenu INSTANCE = new HsoMenu();
    private static eo item;

    public static void add(t t2) {
        try {
            if (item == null) {
                item = new eo("", 77, INSTANCE);
            }
            HsoMenu.item.a = HsoMenu.label();
            t2.a(item);
        }
        catch (Throwable throwable) {
            HsoLog.e("menu add: " + throwable);
        }
    }

    private static String label() {
        String string = HsoAutoFarm.manualOn ? fr.dc : fr.db;
        return "Goback: " + string;
    }

    public void a(int n2, int n3) {
        HsoAutoFarm.setManual(!HsoAutoFarm.manualOn);
        HsoMenu.item.a = HsoMenu.label();
        er.a(HsoMenu.label());
    }

    public static void selfTest() {
        t t2 = new t("hso selftest");
        HsoMenu.add(t2);
        HsoLog.i("menu selfTest ok: \"" + HsoMenu.item.a + "\" items=" + t2.a());
    }
}

