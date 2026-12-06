/**
 * Menu rieng cua mod, mo bang nut "dt" tren HUD (HsoOverlay).
 *
 * Khong con chen vao menu "Tu dong" (chu A) cua game nua, de tranh lan voi
 * Auto cua game. Cac muc:
 *   Goback / Luu diem / Tu danh / Auto login / Pet an / Xem log.
 *
 * Sau khi bam 1 muc + Ok, menu mod tu mo lai.
 */
public final class HsoMenu extends ez {
    private static final HsoMenu INSTANCE = new HsoMenu();
    private static eo itemGoback;
    private static eo itemSpot;
    private static eo itemCombat;
    private static eo itemSpecial;
    private static eo itemLogin;
    private static eo itemPet;
    private static eo itemPetOn;
    private static eo itemPetColor;
    private static eo itemGoMap;
    private static eo itemQuest;
    private static eo itemLog;
    private static boolean wantReopen;
    private static boolean reopenPet;
    private static long reopenAt;
    private static int mapPage;
    private static final int MAP_PAGE = 12;

    /** Menu game van goi hook nay, nhung mod khong chen item vao menu Auto nua. */
    public static void add(t vector) {
        // Khong lam gi: menu mod nam o nut "dt" tren HUD.
    }

    private static void ensureItems() {
        if (itemGoback == null) {
            itemGoback = new eo("", 77, INSTANCE);
        }
        if (itemSpot == null) {
            itemSpot = new eo("Luu diem", 78, INSTANCE);
        }
        if (itemCombat == null) {
            itemCombat = new eo("Tu danh", 80, INSTANCE);
        }
        if (itemSpecial == null) {
            itemSpecial = new eo("Tan cong dac biet", 87, INSTANCE);
        }
        if (itemLogin == null) {
            itemLogin = new eo("Auto login", 81, INSTANCE);
        }
        if (itemPet == null) {
            itemPet = new eo("Auto pet", 82, INSTANCE);
        }
        if (itemPetOn == null) {
            itemPetOn = new eo("Auto pet", 84, INSTANCE);
        }
        if (itemPetColor == null) {
            itemPetColor = new eo("Do", 85, INSTANCE);
        }
        if (itemGoMap == null) {
            itemGoMap = new eo("GoMap", 83, INSTANCE);
        }
        if (itemQuest == null) {
            itemQuest = new eo("Auto nhi\u1ec7m v\u1ee5 bang", 86, INSTANCE);
        }
        if (itemLog == null) {
            itemLog = new eo("Xem log HSO", 79, INSTANCE);
        }
    }

    private static void build(t vector) {
        ensureItems();
        itemGoback.a = gobackLabel();
        itemSpot.a = spotLabel();
        itemCombat.a = combatLabel();
        itemSpecial.a = specialLabel();
        itemLogin.a = loginLabel();
        itemPet.a = "Auto pet";
        itemQuest.a = questLabel();
        vector.a(itemGoback);
        vector.a(itemSpot);
        vector.a(itemCombat);
        vector.a(itemSpecial);
        vector.a(itemLogin);
        vector.a(itemPet);
        vector.a(itemGoMap);
        vector.a(itemQuest);
        vector.a(itemLog);
    }

    /** Mo menu mod (goi tu nut "dt" tren HUD hoac sau khi dong hop thoai). */
    public static void show() {
        try {
            if (er.t == null) {
                return;
            }
            if (er.x != null || er.y != null) {
                return; // dang co hop thoai khac
            }
            t vector = new t("HsoModMenu");
            build(vector);
            // Reset input de cu cham "dt" khong an vao menu vua mo.
            er.l();
            er.q();
            er.t.a(vector, 2, "HSO Mod", false, null);
        } catch (Throwable t) {
            HsoLog.e("menu show: " + t);
        }
    }

    /** Danh sach map de GoMap (chia trang, bam ten map la di). */
    public static void showMapList() {
        try {
            if (er.t == null) {
                return;
            }
            if (er.x != null || er.y != null) {
                return;
            }
            int pages = (HsoMapGraph.N + MAP_PAGE - 1) / MAP_PAGE;
            if (mapPage < 0) {
                mapPage = 0;
            }
            if (mapPage >= pages) {
                mapPage = pages - 1;
            }
            int start = mapPage * MAP_PAGE;
            int end = start + MAP_PAGE;
            if (end > HsoMapGraph.N) {
                end = HsoMapGraph.N;
            }

            t vector = new t("HsoGoMapList");
            if (mapPage > 0) {
                vector.a(new eo("<< Trang truoc", 90, INSTANCE));
            }
            int slot = 0;
            for (int i = start; i < end; ++i) {
                String name = HsoMapGraph.name(i);
                if (name != null && name.length() > 0) {
                    // id 100+slot (byte-safe); map id truyen qua arg (byte).
                    vector.a(new eo("[" + i + "] " + name, 100 + slot, i, INSTANCE));
                }
                ++slot;
            }
            if (end < HsoMapGraph.N) {
                vector.a(new eo("Trang sau >>", 91, INSTANCE));
            }
            vector.a(new eo("Dong", 92, INSTANCE));
            er.l();
            er.q();
            er.t.a(vector, 2, "GoMap " + (mapPage + 1) + "/" + pages, false, null);
        } catch (Throwable t) {
            HsoLog.e("GoMap list: " + t);
        }
    }

    /** Menu con "Auto pet": bat/tat + chon mau do (chon mau khong tu cho an). */
    public static void showPetMenu() {
        try {
            if (er.t == null) {
                return;
            }
            if (er.x != null || er.y != null) {
                return;
            }
            ensureItems();
            itemPetOn.a = petOnLabel();
            itemPetColor.a = petColorLabel();
            t vector = new t("HsoPetMenu");
            vector.a(itemPetOn);
            vector.a(itemPetColor);
            er.l();
            er.q();
            er.t.a(vector, 2, "Auto pet", false, null);
        } catch (Throwable t) {
            HsoLog.e("pet menu: " + t);
        }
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

    private static String specialLabel() {
        String state = HsoCombat.specialOn ? fr.db : fr.dc;
        return "Tan cong DB: " + state;
    }

    private static String loginLabel() {
        String state = HsoReconnect.enabled ? fr.db : fr.dc;
        return "Auto login: " + state;
    }

    private static String petOnLabel() {
        String state = HsoAutoFarm.petFeedOn ? fr.db : fr.dc;
        return "Auto pet: " + state;
    }

    private static String petColorLabel() {
        switch (HsoAutoFarm.petFeedColor) {
            case 2: return "Do: Vang";
            case 3: return "Do: Tim";
            case 4: return "Do: Cam";
            default: return "Do: Xanh";
        }
    }

    private static String questLabel() {
        String state = HsoAutoFarm.guildQuestOn ? fr.db : fr.dc;
        return "Auto nhi\u1ec7m v\u1ee5 bang: " + state;
    }

    /** Xong 1 hanh dong menu -> xin mo lai menu khi hop thoai Ok dong. */
    private static void requestReopen() {
        wantReopen = true;
        reopenPet = false;
        reopenAt = 0L;
    }

    /** Nhu tren nhung mo lai menu con "Auto pet". */
    private static void requestReopenPet() {
        wantReopen = true;
        reopenPet = true;
        reopenAt = 0L;
    }

    /** Goi moi frame: cho hop thoai dong roi mo lai menu mod. */
    public static void tick(long now) {
        if (!wantReopen) {
            return;
        }
        if (er.x != null || er.y != null) {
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
        if (reopenPet) {
            reopenPet = false;
            showPetMenu();
        } else {
            show();
        }
    }

    public void a(int id, int arg) {
        try {
            if (id == 77) {
                HsoAutoFarm.setManual(!HsoAutoFarm.manualOn);
                itemGoback.a = gobackLabel();
                er.a(itemGoback.a);
                requestReopen();
            } else if (id == 78) {
                HsoAutoFarm.toggleSpot();
                itemSpot.a = spotLabel();
                er.a(itemSpot.a);
                requestReopen();
            } else if (id == 80) {
                HsoAutoFarm.combatOn = !HsoAutoFarm.combatOn;
                itemCombat.a = combatLabel();
                er.a(itemCombat.a);
                requestReopen();
            } else if (id == 87) {
                HsoCombat.specialOn = !HsoCombat.specialOn;
                if (HsoCombat.specialOn) {
                    HsoAutoFarm.combatOn = false;
                }
                itemSpecial.a = specialLabel();
                er.a(itemSpecial.a);
                requestReopen();
            } else if (id == 81) {
                HsoReconnect.enabled = !HsoReconnect.enabled;
                itemLogin.a = loginLabel();
                er.a(itemLogin.a);
                requestReopen();
            } else if (id == 82) {
                showPetMenu();
            } else if (id == 84) {
                HsoAutoFarm.petFeedOn = !HsoAutoFarm.petFeedOn;
                itemPetOn.a = petOnLabel();
                er.a(itemPetOn.a);
                requestReopenPet();
            } else if (id == 85) {
                int c = HsoAutoFarm.petFeedColor + 1;
                if (c > 4) {
                    c = 1;
                }
                HsoAutoFarm.petFeedColor = c;
                itemPetColor.a = petColorLabel();
                er.a(itemPetColor.a);
                requestReopenPet();
            } else if (id == 86) {
                HsoAutoFarm.guildQuestOn = !HsoAutoFarm.guildQuestOn;
                HsoQuest.reset();
                itemQuest.a = questLabel();
                er.a(itemQuest.a);
                requestReopen();
            } else if (id == 83) {
                mapPage = 0;
                showMapList();
            } else if (id == 91) {
                int pages = (HsoMapGraph.N + MAP_PAGE - 1) / MAP_PAGE;
                if (mapPage + 1 < pages) {
                    ++mapPage;
                }
                showMapList();
            } else if (id == 90) {
                if (mapPage > 0) {
                    --mapPage;
                }
                showMapList();
            } else if (id == 92) {
                er.t.k();
            } else if (id >= 100 && id < 100 + MAP_PAGE) {
                HsoAutoFarm.setGoMapTarget(arg);
                er.t.k();
            } else if (id == 79) {
                er.c(HsoLog.tail(1200), new eo(fr.ac, -1));
                requestReopen();
            }
        } catch (Throwable t) {
            HsoLog.e("menu click: " + t);
        }
    }

    public static void selfTest() {
        try {
            ensureItems();
            t v = new t("hso selftest");
            build(v);
            HsoLog.i("menu selfTest ok: \"" + itemGoback.a + "\" / \"" + itemSpot.a
                    + "\" / \"" + itemCombat.a + "\" / \"" + itemLogin.a
                    + "\" / \"" + itemPet.a + "\" / \"" + itemGoMap.a
                    + "\" / \"" + itemQuest.a + "\" / \"" + itemLog.a + "\" items=" + v.a());
        } catch (Throwable t) {
            HsoLog.e("menu selfTest: " + t);
        }
    }
}
