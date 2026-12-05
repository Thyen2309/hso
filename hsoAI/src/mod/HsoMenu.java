/**
 * Menu TU DONG cua game (cy.q(), nut A):
 *   Goback: Bat/Tat
 *   Luu diem: Bat/Tat
 *   Tu danh: Bat/Tat
 *   Xem log HSO
 *
 * Sau khi bam mot muc va bam Ok tren hop thoai, menu duoc mo lai
 * (cy.b().q()) de do mat thoi gian mo lai menu.
 */
public final class HsoMenu extends ez {
    private static final HsoMenu INSTANCE = new HsoMenu();
    private static eo itemGoback;
    private static eo itemSpot;
    private static eo itemCombat;
    private static eo itemLogin;
    private static eo itemPet;
    private static eo itemApi;
    private static eo itemLog;
    private static boolean wantReopen;
    private static long reopenAt;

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
            if (itemCombat == null) {
                itemCombat = new eo("Tu danh", 80, INSTANCE);
            }
            if (itemLogin == null) {
                itemLogin = new eo("Auto login", 81, INSTANCE);
            }
            if (itemPet == null) {
                itemPet = new eo("Pet an", 82, INSTANCE);
            }
            if (itemApi == null) {
                itemApi = new eo("", 83, INSTANCE);
            }
            if (itemLog == null) {
                itemLog = new eo("Xem log HSO", 79, INSTANCE);
            }
            itemGoback.a = gobackLabel();
            itemSpot.a = spotLabel();
            itemCombat.a = combatLabel();
            itemLogin.a = loginLabel();
            itemPet.a = petLabel();
            itemApi.a = apiLabel();
            vector.a(itemGoback);
            vector.a(itemSpot);
            vector.a(itemCombat);
            vector.a(itemLogin);
            vector.a(itemPet);
            vector.a(itemApi);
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

    private static String combatLabel() {
        String state = HsoAutoFarm.combatOn ? fr.db : fr.dc;
        return "Tu danh: " + state;
    }

    private static String loginLabel() {
        String state = HsoReconnect.enabled ? fr.db : fr.dc;
        return "Auto login: " + state;
    }

    private static String apiLabel() {
        String state = HsoApi.enabled ? fr.db : fr.dc;
        return "AI API: " + state;
    }

    private static String petLabel() {
        switch (HsoAutoFarm.petFeedState) {
            case 1: return "Pet an: Xanh";
            case 2: return "Pet an: Vang";
            case 3: return "Pet an: Tim";
            case 4: return "Pet an: Cam";
            default: return "Pet an: Tat";
        }
    }

    /** Xong 1 hanh dong menu -> xin mo lai menu khi hop thoai Ok dong. */
    private static void requestReopen() {
        wantReopen = true;
        reopenAt = 0L;
    }

    /** Goi moi frame: cho hop thoai dong roi mo lai menu Chuc nang. */
    public static void tick(long now) {
        if (!wantReopen) {
            return;
        }
        if (er.x != null) {
            return;
        }
        if (reopenAt == 0L) {
            reopenAt = now + 250L;
            return;
        }
        if (now < reopenAt) {
            return;
        }
        wantReopen = false;
        reopenAt = 0L;
        try {
            cy.b().q();
        } catch (Throwable t) {
            HsoLog.e("reopen menu: " + t);
        }
    }

    public void a(int id, int arg) {
        String sel = null;
        try {
            if (id == 77) {
                HsoAutoFarm.setManual(!HsoAutoFarm.manualOn);
                itemGoback.a = gobackLabel();
                er.a(itemGoback.a);
                sel = itemGoback.a;
                requestReopen();
            } else if (id == 78) {
                HsoAutoFarm.toggleSpot();
                itemSpot.a = spotLabel();
                er.a(itemSpot.a);
                sel = itemSpot.a;
                requestReopen();
            } else if (id == 80) {
                HsoAutoFarm.combatOn = !HsoAutoFarm.combatOn;
                itemCombat.a = combatLabel();
                er.a(itemCombat.a);
                sel = itemCombat.a;
                requestReopen();
            } else if (id == 81) {
                HsoReconnect.enabled = !HsoReconnect.enabled;
                itemLogin.a = loginLabel();
                er.a(itemLogin.a);
                sel = itemLogin.a;
                requestReopen();
            } else if (id == 82) {
                HsoAutoFarm.petFeedState = (HsoAutoFarm.petFeedState + 1) % 5;
                itemPet.a = petLabel();
                er.a(itemPet.a);
                sel = itemPet.a;
                requestReopen();
            } else if (id == 83) {
                HsoApi.enabled = !HsoApi.enabled;
                itemApi.a = apiLabel();
                er.a(itemApi.a);
                sel = itemApi.a;
                requestReopen();
            } else if (id == 79) {
                er.c(HsoLog.tail(1200), new eo(fr.ac, -1));
                sel = "Xem log HSO";
                requestReopen();
            }
        } catch (Throwable t) {
            HsoLog.e("menu click: " + t);
        }
        // Bao cho "nao AI" biet nguoi choi vua chon muc nao (sau khi da xu ly).
        if (sel != null) {
            try {
                HsoApi.menuSelected(id, sel);
            } catch (Throwable t) {
                HsoLog.e("menu api: " + t);
            }
        }
    }

    public static void selfTest() {
        t v = new t("hso selftest");
        add(v);
        HsoLog.i("menu selfTest ok: \"" + itemGoback.a + "\" / \"" + itemSpot.a
                + "\" / \"" + itemCombat.a + "\" / \"" + itemLogin.a
                + "\" / \"" + itemPet.a + "\" / \"" + itemApi.a
                + "\" / \"" + itemLog.a + "\" items=" + v.a());
    }
}