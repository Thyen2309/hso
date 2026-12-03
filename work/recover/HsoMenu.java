/*
 * Decompiled with CFR 0.152.
 */
public final class HsoMenu
extends ez {
    private static final HsoMenu INSTANCE = new HsoMenu();
    private static eo itemGoback;
    private static eo itemSpot;

    public static void add(t t2) {
        try {
            if (HsoMenu.isFunctionMenu(t2)) {
                return;
            }
            if (itemGoback == null) {
                itemGoback = new eo("", 77, INSTANCE);
            }
            if (itemSpot == null) {
                itemSpot = new eo("", 78, INSTANCE);
            }
            HsoMenu.itemGoback.a = HsoMenu.gobackLabel();
            HsoMenu.itemSpot.a = "Luu diem farm";
            t2.a(itemGoback);
            t2.a(itemSpot);
        }
        catch (Throwable throwable) {
            HsoLog.e("menu add: " + throwable);
        }
    }

    private static boolean isFunctionMenu(t t2) {
        if (t2 == null || t2.a() == 0) {
            return false;
        }
        Object object = t2.a(0);
        return object instanceof eo && ((eo)object).f == 15;
    }

    private static String gobackLabel() {
        String string = HsoAutoFarm.manualOn ? fr.dc : fr.db;
        return "Goback: " + string;
    }

    public void a(int n2, int n3) {
        if (n2 == 77) {
            HsoAutoFarm.setManual(!HsoAutoFarm.manualOn);
            HsoMenu.itemGoback.a = HsoMenu.gobackLabel();
            er.a(HsoMenu.itemGoback.a);
        } else if (n2 == 78) {
            HsoAutoFarm.captureSpot();
            er.a("Da luu diem farm");
        }
    }

    public static void selfTest() {
        t t2 = new t("hso selftest");
        HsoMenu.add(t2);
        HsoLog.i("menu selfTest ok: \"" + HsoMenu.itemGoback.a + "\" / \"" + HsoMenu.itemSpot.a + "\" items=" + t2.a());
    }
}

