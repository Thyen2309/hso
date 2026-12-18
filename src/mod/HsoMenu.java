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
    private static eo itemAutoMine;
    private static eo itemAutoMineOn;
    private static eo itemMinePk;
    private static eo itemMineAttack;
    private static eo itemMineGoback;
    private static eo itemMineBack;
    private static eo itemLogin;
    private static eo itemPet;
    private static eo itemPetOn;
    private static eo itemPetColor;
    private static eo itemGoMap;
    private static eo itemQuest;
    private static eo itemQuestDaily;
    private static eo itemDungeon;
    private static eo itemDungeonFree;
    private static eo itemDungeonGems;
    private static eo itemDungeonBoth;
    private static eo itemDungeonOff;
    private static eo itemMecung;
    private static eo itemGraphDump;
    private static eo itemSpeed;
    private static eo itemSkillPick;
    private static eo itemCd;
    private static eo itemLog;
    private static boolean wantReopen;
    private static boolean reopenPet;
    private static boolean reopenMine;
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
        if (itemAutoMine == null) {
            itemAutoMine = new eo("Auto chiem mo", 89, INSTANCE);
        }
        if (itemAutoMineOn == null) {
            itemAutoMineOn = new eo("Auto chiem mo", 60, INSTANCE);
        }
        if (itemMinePk == null) {
            itemMinePk = new eo("Danh nguoi", 62, INSTANCE);
        }
        if (itemMineAttack == null) {
            itemMineAttack = new eo("Danh mo", 61, INSTANCE);
        }
        if (itemMineGoback == null) {
            itemMineGoback = new eo("Giu mo (goback)", 64, INSTANCE);
        }
        if (itemMineBack == null) {
            itemMineBack = new eo("Quay lai", 63, INSTANCE);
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
        if (itemQuestDaily == null) {
            itemQuestDaily = new eo("Auto nhi\u1ec7m v\u1ee5 th\u01b0\u1eddng", 99, INSTANCE);
        }
        if (itemDungeon == null) itemDungeon = new eo("Auto Pho Ban", 88, INSTANCE);
        if (itemDungeonFree == null) itemDungeonFree = new eo("Vao mien phi", 93, INSTANCE);
        if (itemDungeonGems == null) itemDungeonGems = new eo("Vao bang ngoc (5)", 94, INSTANCE);
        if (itemDungeonBoth == null) itemDungeonBoth = new eo("Free hoac ngoc", 95, INSTANCE);
        if (itemDungeonOff == null) itemDungeonOff = new eo("Tat Auto Pho Ban", 96, INSTANCE);
        if (itemMecung == null) itemMecung = new eo("Auto Me Cung", 97, INSTANCE);
        if (itemGraphDump == null) itemGraphDump = new eo("Dump do thi duong di", 65, INSTANCE);
        if (itemSpeed == null) itemSpeed = new eo("Toc do danh", 66, INSTANCE);
        if (itemSkillPick == null) itemSkillPick = new eo("Chon chieu danh", 67, INSTANCE);
        if (itemCd == null) itemCd = new eo("Hoi chieu", 68, INSTANCE);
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
        itemAutoMine.a = autoMineLabel();
        itemLogin.a = loginLabel();
        itemPet.a = "Auto pet";
        itemQuest.a = questLabel();
        itemQuestDaily.a = dailyQuestLabel();
        itemDungeon.a = dungeonLabel();
        itemMecung.a = mecungLabel();
        itemGraphDump.a = "Dump do thi duong di";
        itemSpeed.a = speedLabel();
        itemSkillPick.a = skillPickLabel();
        itemCd.a = cdMenuLabel();
        vector.a(itemGoback);
        vector.a(itemSpot);
        vector.a(itemCombat);
        vector.a(itemSpecial);
        vector.a(itemAutoMine);
        vector.a(itemLogin);
        vector.a(itemPet);
        vector.a(itemGoMap);
        vector.a(itemQuest);
        vector.a(itemQuestDaily);
        vector.a(itemDungeon);
        vector.a(itemMecung);
        vector.a(itemGraphDump);
        vector.a(itemSpeed);
        vector.a(itemSkillPick);
        vector.a(itemCd);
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

    /** Menu con "Auto chiem mo": bat/tat + danh nguoi (khac co) + danh mo. */
    public static void showMineMenu() {
        try {
            if (er.t == null) {
                return;
            }
            if (er.x != null || er.y != null) {
                return;
            }
            ensureItems();
            itemAutoMineOn.a = autoMineLabel();
            itemMinePk.a = minePkLabel();
            itemMineAttack.a = mineAttackLabel();
            itemMineGoback.a = mineGobackLabel();
            t vector = new t("HsoMineMenu");
            vector.a(itemAutoMineOn);
            vector.a(itemMinePk);
            vector.a(itemMineAttack);
            vector.a(itemMineGoback);
            vector.a(itemMineBack);
            er.l();
            er.q();
            er.t.a(vector, 2, "Auto chiem mo", false, null);
        } catch (Throwable t) {
            HsoLog.e("mine menu: " + t);
        }
    }

    public static void showDungeonMenu() {
        try {
            if (er.t == null || er.x != null || er.y != null) return;
            ensureItems();
            t vector = new t("HsoDungeonMenu");
            vector.a(itemDungeonFree);
            vector.a(itemDungeonGems);
            vector.a(itemDungeonBoth);
            vector.a(itemDungeonOff);
            er.l(); er.q();
            er.t.a(vector, 2, "Auto Pho Ban", false, null);
        } catch (Throwable t) { HsoLog.e("dungeon menu: " + t); }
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
        return "Tan cong DB (quai): " + state;
    }

    private static String autoMineLabel() {
        return "Auto chiem mo: " + (HsoCombat.autoMine ? fr.db : fr.dc);
    }

    private static String minePkLabel() {
        return "Danh nguoi (khac co): " + (HsoCombat.attackPlayers ? fr.db : fr.dc);
    }

    private static String mineAttackLabel() {
        return "Danh mo: " + (HsoCombat.mineAttack ? fr.db : fr.dc);
    }

    private static String mineGobackLabel() {
        return "Giu mo (goback): " + (HsoAutoFarm.mineGoback ? fr.db : fr.dc);
    }

    private static String speedLabel() {
        return "Toc do danh: " + HsoSpeed.label();
    }

    private static String skillPickLabel() {
        String n = HsoCombat.selectedSkillName();
        return "Chon chieu danh: " + (n == null ? "Tu dong" : n);
    }

    private static String cdMenuLabel() {
        return "Hoi chieu: " + HsoSpeed.cdLabel();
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

    private static String dailyQuestLabel() {
        String state = HsoAutoFarm.dailyQuestOn ? fr.db : fr.dc;
        return "Auto nhi\u1ec7m v\u1ee5 th\u01b0\u1eddng: " + state;
    }

    private static String mecungLabel() {
        String state = HsoMecung.enabled ? fr.db : fr.dc;
        return "Auto Me Cung: " + state;
    }

    private static String dungeonLabel() {
        int mode = HsoDungeon.mode;
        String selected = mode == HsoDungeon.FREE ? "Free" : mode == HsoDungeon.GEMS ? "Ngoc"
                : mode == HsoDungeon.FREE_OR_GEMS ? "Free/Ngoc" : "Tat";
        return "Auto Pho Ban: " + selected;
    }

    /** Xong 1 hanh dong menu -> xin mo lai menu khi hop thoai Ok dong. */
    private static void requestReopen() {
        wantReopen = true;
        reopenPet = false;
        reopenMine = false;
        reopenAt = 0L;
    }

    /** Nhu tren nhung mo lai menu con "Auto pet". */
    private static void requestReopenPet() {
        wantReopen = true;
        reopenPet = true;
        reopenMine = false;
        reopenAt = 0L;
    }

    /** Nhu tren nhung mo lai menu con "Auto chiem mo". */
    private static void requestReopenMine() {
        wantReopen = true;
        reopenPet = false;
        reopenMine = true;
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
        } else if (reopenMine) {
            reopenMine = false;
            showMineMenu();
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
            } else if (id == 89) {
                showMineMenu();
            } else if (id == 60) {
                HsoCombat.autoMine = !HsoCombat.autoMine;
                if (!HsoCombat.autoMine) {
                    HsoAutoFarm.setMineGoback(false);
                }
                itemAutoMineOn.a = autoMineLabel();
                er.a(itemAutoMineOn.a);
                requestReopenMine();
            } else if (id == 64) {
                HsoAutoFarm.setMineGoback(!HsoAutoFarm.mineGoback);
                itemMineGoback.a = mineGobackLabel();
                er.a(itemMineGoback.a);
                requestReopenMine();
            } else if (id == 62) {
                HsoCombat.attackPlayers = !HsoCombat.attackPlayers;
                itemMinePk.a = minePkLabel();
                er.a(itemMinePk.a);
                requestReopenMine();
            } else if (id == 61) {
                HsoCombat.mineAttack = !HsoCombat.mineAttack;
                itemMineAttack.a = mineAttackLabel();
                er.a(itemMineAttack.a);
                requestReopenMine();
            } else if (id == 63) {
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
                if (HsoAutoFarm.guildQuestOn) {
                    HsoAutoFarm.dailyQuestOn = false;
                }
                HsoQuest.reset();
                itemQuest.a = questLabel();
                itemQuestDaily.a = dailyQuestLabel();
                er.a(itemQuest.a);
                requestReopen();
            } else if (id == 99) {
                HsoAutoFarm.dailyQuestOn = !HsoAutoFarm.dailyQuestOn;
                if (HsoAutoFarm.dailyQuestOn) {
                    HsoAutoFarm.guildQuestOn = false;
                }
                HsoQuest.reset();
                itemQuest.a = questLabel();
                itemQuestDaily.a = dailyQuestLabel();
                er.a(itemQuestDaily.a);
                requestReopen();
            } else if (id == 88) {
                showDungeonMenu();
            } else if (id == 93) {
                HsoDungeon.setMode(HsoDungeon.FREE);
                requestReopen();
            } else if (id == 94) {
                HsoDungeon.setMode(HsoDungeon.GEMS);
                requestReopen();
            } else if (id == 95) {
                HsoDungeon.setMode(HsoDungeon.FREE_OR_GEMS);
                requestReopen();
            } else if (id == 96) {
                HsoDungeon.setMode(HsoDungeon.OFF);
                requestReopen();
            } else if (id == 97) {
                HsoMecung.enabled = !HsoMecung.enabled;
                HsoMecung.reset();
                itemMecung.a = mecungLabel();
                er.a(itemMecung.a);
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
            } else if (id == 67) {
                HsoCombat.cycleSkill();
                itemSkillPick.a = skillPickLabel();
                er.a(itemSkillPick.a);
                requestReopen();
            } else if (id == 66) {
                HsoSpeed.cycle();
                itemSpeed.a = speedLabel();
                er.a(itemSpeed.a);
                requestReopen();
            } else if (id == 68) {
                HsoSpeed.cycleCd();
                itemCd.a = cdMenuLabel();
                er.a(itemCd.a);
                requestReopen();
            } else if (id == 65) {
                HsoLog.i("HSO graph dump: requested");
                HsoMapGraph.dump();
                er.a("Da in do thi ra log");
                requestReopen();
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
                    + "\" / \"" + itemQuest.a + "\" / \"" + itemQuestDaily.a
                    + "\" / \"" + itemLog.a + "\" items=" + v.a());
        } catch (Throwable t) {
            HsoLog.e("menu selfTest: " + t);
        }
    }
}
