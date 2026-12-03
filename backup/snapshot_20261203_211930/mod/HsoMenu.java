/**
 * Menu TU DONG cua game (cy.q(), nut A):
 *   Goback: Bat/Tat
 *   Luu diem farm
 *   Xem log HSO
 */
public final class HsoMenu extends ez {
    private static final HsoMenu INSTANCE = new HsoMenu();
    private static eo itemGoback;
    private static eo itemSpot;
    private static eo itemLog;

    public static void add(t vector) {
        try {
            if (isFunctionMenu(vector)) {
                return;
            }
            if (itemGoback == null) {
                itemGoback = new eo("", 77, INSTANCE);
            }
            if (itemSpot == null) {
                itemSpot = new eo("Luu diem", 78, INSTANCE);
            }
            if (itemLog == null) {
                itemLog = new eo("Xem log HSO", 79, INSTANCE);
            }
            itemGoback.a = gobackLabel();
            itemSpot.a = spotLabel();
            vector.a(itemGoback);
            vector.a(itemSpot);
            vector.a(itemLog);
        } catch (Throwable t) {
            HsoLog.e("menu add: " + t);
        }
    }

    private static boolean isFunctionMenu(t v) {
        if (v == null || v.a() == 0) {
            return false;
        }
        Object o = v.a(0);
        return o instanceof eo && ((eo)o).f == 15;
    }

    private static String gobackLabel() {
        String state = HsoAutoFarm.manualOn ? fr.db : fr.dc;
        return "Goback: " + state;
    }

    private static String spotLabel() {
        String state = HsoAutoFarm.spotEnabled ? fr.db : fr.dc;
        return "Luu diem: " + state;
    }

    public void a(int id, int arg) {
        try {
            if (id == 77) {
                HsoAutoFarm.setManual(!HsoAutoFarm.manualOn);
                itemGoback.a = gobackLabel();
                er.a(itemGoback.a);
            } else if (id == 78) {
                HsoAutoFarm.toggleSpot();
                itemSpot.a = spotLabel();
                er.a(itemSpot.a);
            } else if (id == 79) {
                er.c(HsoLog.tail(1200), new eo(fr.ac, -1));
            }
        } catch (Throwable t) {
            HsoLog.e("menu click: " + t);
        }
    }

    public static void selfTest() {
        t v = new t("hso selftest");
        add(v);
        HsoLog.i("menu selfTest ok: \"" + itemGoback.a + "\" / \"" + itemSpot.a + "\" / \"" + itemLog.a + "\" items=" + v.a());
    }
}
