/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.AUTO;
import a.AutoPointHub;
import a.BossGuard;
import a.CLASSchonkhu;
import a.Da;
import a.Item;
import a.LoadMap;
import a.MainScreen;
import a.ManagerAttack;
import a.ManagerChienTruong;
import a.MapNe;
import a.Player;
import a.ToolBuon;
import a.ToolModHub;
import a.aS;
import a.cI;
import a.cP;
import a.cR;
import a.cT;
import a.cW;
import a.cX;
import a.cg;
import a.en;
import a.iCommand;
import a.mVector;
import a.xX;

public class AMenu
extends MainScreen {
    public static AMenu instance;
    private int selectBaoHiemCap = -1;

    public static AMenu gI() {
        if (instance == null) {
            instance = new AMenu();
        }
        return instance;
    }

    public void open() {
        mVector mVector2 = new mVector("iCommand  TEST");
        mVector2.add(new iCommand("Auto Theo Doi Va Tan Cong Doi NPC ", 1, 9, (cg)this));
        mVector2.add(new iCommand("AUTO GoBack & Target Map", 1, 12, (cg)this));
        mVector2.add(new iCommand("AUTO PHO BAN", 1, 34, (cg)this));
        mVector2.add(new iCommand("AUTO DAP DO", 1, 36, (cg)this));
        mVector2.add(new iCommand("AUTO LEN NGUA", 1, 4, (cg)this));
        mVector2.add(new iCommand("CHON KHU UP", 1, 3, (cg)this));
        mVector2.add(new iCommand((AUTO.isAutoFarm ? "TAT" : "BAT") + " AUTO TU DANH KHI PLAYER DUNG YEN", 1, 6, (cg)this));
        mVector2.add(new iCommand("AUTO VAO LANG PHU SUONG", 1, 10, (cg)this));
        mVector2.add(new iCommand("AUTO CHO PET AN", 1, 11, (cg)this));
        mVector2.add(new iCommand((AUTO.iMecung ? "TAT" : "BAT") + " AUTO ME CUNG", 1, 40, (cg)this));
        mVector2.add(new iCommand((AUTO.isAutoLogin ? "TAT" : "BAT") + " AUTO DANG NHAP", 1, 5, (cg)this));
        mVector2.add(new iCommand("TOOL MOD", 57, 0, (cg)this));
        mVector2.add(new iCommand("AUTO CONG DIEM", 54, 0, (cg)this));
        mVector2.add(new iCommand("DI BUON", 53, 0, (cg)this));
        cT.o.a(mVector2, 2, "\u0110\u1ea1o mod hso 0868341900", false, null);
    }

    public void MenuDapDo() {
        mVector mVector2 = new mVector("iCommand Menu Dap Do");
        mVector2.add(new iCommand((xX.isDapDo ? "T\u1eaft" : "B\u1eadt") + " Auto \u0110\u1eadp \u0110\u1ed3 L\u00ean +" + xX.CapDap, 36, 0, (cg)this));
        mVector2.add(new iCommand("T\u0103ng [+]", 36, 1, (cg)this));
        mVector2.add(new iCommand("Gi\u1ea3m [-]", 36, 2, (cg)this));
        mVector2.add(new iCommand("Ch\u1ecdn B\u1ea3o Hi\u1ec3m Cho C\u1ea5p \u0110\u1eadp", 36, -4, (cg)this));
        mVector2.add(new iCommand("Kho\u1ea3ng Ngh\u1ec9: " + xX.timeDapDo + " [+]", 36, 3, (cg)this));
        mVector2.add(new iCommand("Kho\u1ea3ng Ngh\u1ec9: " + xX.timeDapDo + " [-]", 36, 4, (cg)this));
        mVector2.add(new iCommand("Xem Danh S\u00e1ch \u0110\u1ed3 C\u1ea7n \u0110\u1eadp", 36, 5, (cg)this));
        mVector2.add(new iCommand("Quay L\u1ea1i Menu", 36, 6, (cg)this));
        cT.o.a(mVector2, 2, "Menu \u0110\u1eadp \u0110\u1ed3", false, null);
    }

    public void selectMenuDapDo(int n) {
        switch (n) {
            case -6: {
                xX.itemsDap.clear();
                this.MenuDanhSachDo();
                break;
            }
            case -5: {
                this.MenuDapDo();
                break;
            }
            case -4: {
                this.MenuChonBaoHiem();
            }
            default: {
                break;
            }
            case 0: {
                if (xX.CapDap <= 0) {
                    cI.ThongBao("Kh\u00f4ng th\u1ec3 \u0111\u1eadp \u0111\u1ed3 l\u00ean +0, h\u00e3y t\u0103ng c\u1ea5p mu\u1ed1n \u0111\u1eadp!", 3);
                } else {
                    xX.isDapDo = !xX.isDapDo;
                    cT.c("\u0110\u00e3 " + (xX.isDapDo ? "B\u1eadt" : "T\u1eaft") + " Auto \u0110\u1eadp \u0110\u1ed3");
                }
                this.MenuDapDo();
                break;
            }
            case 1: {
                if (xX.CapDap < 15) {
                    cT.c("C\u1ea5p \u0111\u1eadp t\u0103ng: " + ++xX.CapDap);
                } else {
                    cT.c("\u0110\u00e3 \u0111\u1ea1t c\u1ea5p \u0111\u1eadp cao nh\u1ea5t!");
                }
                this.MenuDapDo();
                break;
            }
            case 2: {
                if (xX.CapDap > 1) {
                    cT.c("C\u1ea5p \u0111\u1eadp gi\u1ea3m: " + --xX.CapDap);
                } else {
                    cT.c("\u0110\u00e3 \u0111\u1ea1t c\u1ea5p \u0111\u1eadp th\u1ea5p nh\u1ea5t!");
                }
                this.MenuDapDo();
                break;
            }
            case 3: {
                cT.c("Kho\u1ea3ng ngh\u1ec9 t\u0103ng: " + ++xX.timeDapDo);
                this.MenuDapDo();
                break;
            }
            case 4: {
                if (xX.timeDapDo > 0) {
                    cT.c("Kho\u1ea3ng ngh\u1ec9 gi\u1ea3m: " + --xX.timeDapDo);
                }
                this.MenuDapDo();
                break;
            }
            case 5: {
                this.MenuDanhSachDo();
                break;
            }
            case 6: {
                this.open();
            }
        }
    }

    public void MenuChonBaoHiem() {
        mVector mVector2 = new mVector("iCommand Menu Chon Bao Hiem");
        for (int i = 1; i <= 15; ++i) {
            String string = xX.BaoDiem[xX.DapDo[i]];
            mVector2.add(new iCommand("C\u1ea5p +" + i + " (" + string + ")", 51, i, (cg)this));
        }
        mVector2.add(new iCommand("Quay L\u1ea1i Menu \u0110\u1eadp \u0110\u1ed3", 51, -1, (cg)this));
        cT.o.a(mVector2, 2, "Ch\u1ecdn B\u1ea3o Hi\u1ec3m", false, null);
    }

    public void selectMenuChonBaoHiem(int n) {
        if (n == -1) {
            this.MenuDapDo();
        } else {
            this.selectBaoHiemCap = n;
            mVector mVector2 = new mVector("Ch\u1ecdn Lo\u1ea1i B\u1ea3o Hi\u1ec3m cho C\u1ea5p +" + this.selectBaoHiemCap);
            for (int i = 0; i < xX.BaoDiem.length; ++i) {
                mVector2.add(new iCommand(xX.BaoDiem[i], 52, i, (cg)this));
            }
            mVector2.add(new iCommand("Quay L\u1ea1i Menu Ch\u1ecdn B\u1ea3o Hi\u1ec3m", 52, -1, (cg)this));
            cT.o.a(mVector2, 2, "Ch\u1ecdn Lo\u1ea1i B\u1ea3o Hi\u1ec3m", false, null);
        }
    }

    public void selectMenuBaoHiemType(int n) {
        if (n == -1) {
            this.MenuChonBaoHiem();
        } else {
            if (this.selectBaoHiemCap >= 1 && this.selectBaoHiemCap <= 15) {
                xX.DapDo[this.selectBaoHiemCap] = n;
                cI.ThongBao("\u0110\u1eadp c\u1ea5p +" + this.selectBaoHiemCap + ": " + xX.BaoDiem[n], 0);
            }
            this.MenuChonBaoHiem();
        }
    }

    private void MenuDanhSachDo() {
        mVector mVector2 = new mVector("Danh s\u00e1ch \u0110\u1ed3 \u0110\u1eadp");
        if (xX.itemsDap.isEmpty()) {
            mVector2.add(new iCommand("(Tr\u1ed1ng)", 36, 5, (cg)this));
        } else {
            for (Item item : xX.itemsDap) {
                mVector2.add(new iCommand(item.itemName, 36, 5, (cg)this));
            }
        }
        mVector2.add(new iCommand("==============", 36, 5, (cg)this));
        mVector2.add(new iCommand("X\u00f3a h\u1ebft danh s\u00e1ch", 36, -6, (cg)this));
        mVector2.add(new iCommand("Quay L\u1ea1i Menu \u0110\u1eadp \u0110\u1ed3", 36, -5, (cg)this));
        cT.o.a(mVector2, 2, "Danh s\u00e1ch \u0110\u1ed3 \u0110\u1eadp", false, null);
    }

    public void menuPhoBan() {
        mVector mVector2 = new mVector("Menu Ng\u00e3 T\u01b0 T\u1eed Th\u1ea7n");
        mVector2.add(new iCommand((aS.isFree ? "T\u1eaft" : "B\u1eadt") + " V\u00e0o B\u1eb1ng L\u01b0\u1ee3t Free, \u0110\u1ed3ng Horea", 34, 0, (cg)this));
        mVector2.add(new iCommand((aS.isNgoc ? "T\u1eaft" : "B\u1eadt") + " V\u00e0o B\u1eb1ng Ng\u1ecdc", 34, 1, (cg)this));
        mVector2.add(new iCommand((aS.isFreeNgoc ? "T\u1eaft" : "B\u1eadt") + " V\u00e0o B\u1eb1ng C\u1ea3 L\u01b0\u1ee3t Free, \u0110\u1ed3ng Horea v\u00e0 Ng\u1ecdc", 34, 2, (cg)this));
        mVector2.add(new iCommand("Quay L\u1ea1i Menu Ch\u00ednh", 34, 3, (cg)this));
        cT.o.a(mVector2, 2, "Menu Ng\u00e3 T\u01b0 T\u1eed Th\u1ea7n", false, null);
    }

    public void menuChientruong() {
        mVector mVector2 = new mVector("Menu Chi\u1ebfn Tr\u01b0\u1eddng");
        mVector2.add(new iCommand((AUTO.isLangset ? "T\u1eaft" : "B\u1eadt") + " Thu\u1ed9c L\u00e0ng S\u00c9T \u0110i Fam Qu\u00e1i (Khu: " + AUTO.KhuCT + ")", 39, 2, (cg)this));
        mVector2.add(new iCommand((AUTO.isLanglua ? "T\u1eaft" : "B\u1eadt") + " Thu\u1ed9c L\u00e0ng L\u1eecA \u0110i Fam Qu\u00e1i (Khu: " + AUTO.KhuCT + ")", 39, 3, (cg)this));
        mVector2.add(new iCommand((AUTO.isLanggio ? "T\u1eaft" : "B\u1eadt") + " Thu\u1ed9c L\u00e0ng GI\u00d3 \u0110i Fam Qu\u00e1i (Khu: " + AUTO.KhuCT + ")", 39, 0, (cg)this));
        mVector2.add(new iCommand((AUTO.isLanganhsang ? "T\u1eaft" : "B\u1eadt") + " Thu\u1ed9c L\u00e0ng \u00c1NH S\u00c1NG \u0110i Fam Qu\u00e1i (Khu: " + AUTO.KhuCT + ")", 39, 1, (cg)this));
        cT.o.a(mVector2, 2, "Menu Chi\u1ebfn Tr\u01b0\u1eddng", false, null);
    }

    public void MenuHoiSinh() {
        mVector mVector2 = new mVector("iCommand Menu Hoi Sinh");
        mVector2.add(new iCommand((!AUTO.isHSVatPham && !AUTO.isHSVang ? "B\u1eadt" : "T\u1eaft") + " H\u1ed3i Sinh B\u1eb1ng V\u1eadt Ph\u1ea9m V\u00e0 V\u00e0ng", 2, 0, (cg)this));
        mVector2.add(new iCommand((AUTO.isHSNgoc ? "T\u1eaft" : "B\u1eadt") + " H\u1ed3i Sinh B\u1eb1ng Ng\u1ecdc", 2, 1, (cg)this));
        mVector2.add(new iCommand((AUTO.isHSVeLang ? "T\u1eaft" : "B\u1eadt") + " V\u1ec1 L\u00e0ng", 2, 2, (cg)this));
        mVector2.add(new iCommand((AUTO.isHSVatPham ? "T\u1eaft" : "B\u1eadt") + " H\u1ed3i Sinh B\u1eb1ng V\u1eadt Ph\u1ea9m", 2, 3, (cg)this));
        mVector2.add(new iCommand((AUTO.isHSVang ? "T\u1eaft" : "B\u1eadt") + " H\u1ed3i Sinh B\u1eb1ng V\u00e0ng", 2, 4, (cg)this));
        mVector2.add(new iCommand("Quay L\u1ea1i Menu Ch\u00ednh", 2, 5, (cg)this));
        cT.o.a(mVector2, 2, "Menu Auto H\u1ed3i Sinh", false, null);
    }

    public void menuHpMp() {
        mVector mVector2 = new mVector("iCommand Menu Hp Mp");
        mVector2.add(new iCommand((AUTO.isAutoHpMp ? "T\u1eaft" : "B\u1eadt") + " T\u1ef1 \u0110\u1ed9ng B\u01a1m " + AUTO.ratioHp + "% HP, " + AUTO.ratioMp + "% MP", 3, 0, (cg)this));
        mVector2.add(new iCommand("Click \u0110\u1ec3 Thi\u1ebft L\u1eadp HP, MP", 3, 1, (cg)this));
        mVector2.add(new iCommand("Quay L\u1ea1i Menu Ch\u00ednh", 3, 2, (cg)this));
        cT.o.a(mVector2, 2, "Menu Auto B\u01a1m HP, MP", false, null);
    }

    public void MenuLenNgua() {
        mVector mVector2 = new mVector();
        StringBuilder stringBuilder = new StringBuilder().append(!AUTO.isAutoNgua ? "B\u1eadt" : "T\u1eaft").append(" T\u1ef1 \u0110\u1ed9ng L\u00ean ");
        int n = AUTO.saveNgua;
        mVector2.add(new iCommand(stringBuilder.append(AUTO.saveNgua == 0 ? "Ng\u1ef1a Tr\u1eafng" : (n == 1 ? "Ng\u1ef1a N\u00e2u" : (n == 2 ? "Ng\u1ef1a Chi\u1ebfn G\u00e1p" : (n == 3 ? "Ng\u1ef1a X\u00edch Th\u1ed1" : (n == 4 ? "Ng\u1ef1a \u0110en" : "Ng\u1ef1a (Ch\u01b0a Ch\u1ecdn)"))))).toString(), 4, 0, (cg)this));
        mVector2.add(new iCommand("Click \u0110\u1ec3 Ch\u1ecdn Lo\u1ea1i Ng\u1ef1a", 4, 1, (cg)this));
        mVector2.add(new iCommand("Quay L\u1ea1i Menu Ch\u00ednh", 4, 2, (cg)this));
        cT.o.a(mVector2, 2, "Menu L\u00ean Ng\u1ef1a", false, null);
    }

    public void MenuChonNgua() {
        mVector mVector2 = new mVector("iCommand Menu Chon Ngua");
        mVector2.add(new iCommand("NGUA TRANG", 5, 0, (cg)this));
        mVector2.add(new iCommand("NGUA NAU", 5, 1, (cg)this));
        mVector2.add(new iCommand("NGUA CHIEN GIAP", 5, 2, (cg)this));
        mVector2.add(new iCommand("NGUA XICH THO", 5, 3, (cg)this));
        mVector2.add(new iCommand("NGUA DEN", 5, 4, (cg)this));
        mVector2.add(new iCommand("Kh\u00f4ng Ch\u1ecdn Ng\u1ef1a", 5, 5, (cg)this));
        cT.o.a(mVector2, 2, "Menu CHON LOAI NGUA", false, null);
    }

    public void MenuChonKhuDeUp() {
        mVector mVector2 = new mVector();
        mVector2.add(new iCommand((!CLASSchonkhu.isKhuItNguoi ? "B\u1eadt" : "T\u1eaft") + " Auto Ch\u1ecdn Khu \u00cdt Ng\u01b0\u1eddi", 7, 0, (cg)this));
        mVector2.add(new iCommand((!AUTO.isAutoKhu ? "B\u1eadt" : "T\u1eaft") + " Auto Khu (\u0110ang ch\u1ecdn Khu: " + AUTO.Khu + ")", 7, 1, (cg)this));
        mVector2.add(new iCommand("Click Nhanh \u0110\u1ec3 Ch\u1ecdn Khu Nhanh", 7, 2, (cg)this));
        mVector2.add(new iCommand("Click \u0110\u1ec3 Nh\u1eadp Khu Mu\u1ed1n UP", 7, 3, (cg)this));
        mVector2.add(new iCommand("==============================", 7, 4, (cg)this));
        int n = AUTO.selectKhu2;
        mVector2.add(new iCommand((!AUTO.isAutoKhu2 ? "B\u1eadt" : "T\u1eaft") + " Auto Khu 2 (\u0110ang ch\u1ecdn: " + (n == 1 ? "\u0110\u1ed3ng b\u1ea1c Tyche" : (n == 2 ? "Ng\u1ecdc" : "(Ch\u01b0a Ch\u1ecdn)")) + ")", 7, 5, (cg)this));
        mVector2.add(new iCommand("Click \u0110\u1ec3 Ch\u1ecdn \u0110\u1ed3ng Ti\u1ec1n Tyche", 7, 6, (cg)this));
        mVector2.add(new iCommand("Click \u0110\u1ec3 ch\u1ecdn Ng\u1ecdc", 7, 7, (cg)this));
        mVector2.add(new iCommand("Quay L\u1ea1i Menu Ch\u00ednh", 7, 8, (cg)this));
        cT.o.a(mVector2, 2, "Menu Ch\u1ecdn Khu \u0110\u1ec3 UP", false, null);
    }

    public void selectKhu() {
        mVector mVector2 = new mVector("iCommand Menu Khu");
        for (int n = 1; n < 7; n = (int)((byte)(n + 1))) {
            if (n == 2 || n == 6) continue;
            mVector2.add(new iCommand("Khu ".concat(String.valueOf(n)), 8, n + 10, (cg)this));
        }
        cT.o.a(mVector2, 2, "Menu Ch\u1ecdn Khu Nhanh", false, null);
    }

    public void selectKhuCT() {
        mVector mVector2 = new mVector("iCommand Menu KhuCT");
        for (int n = 1; n <= 20; n = (int)((byte)(n + 1))) {
            mVector2.add(new iCommand("Khu ".concat(String.valueOf(n)), 40, n + 10, (cg)this));
        }
        cT.o.a(mVector2, 2, "Menu Ch\u1ecdn Khu Chi\u1ebfn Tr\u01b0\u1eddng", false, null);
    }

    public void MenuFocus() {
        mVector mVector2 = new mVector();
        mVector2.add(new iCommand((!AUTO.isAutoFocus ? "Bat" : "Tat") + " THEO DOI VA TAN CONG : " + (AUTO.nameFocus != "" ? AUTO.nameFocus : "(Kh\u00f4ng C\u00f3)"), 9, 0, (cg)this));
        mVector2.add(new iCommand("Click DE THEO DOI DOI TUONG " + AUTO.getnameFocus(), 9, 1, (cg)this));
        mVector2.add(new iCommand("NHAP TEN DE Follow & Focus", 9, 2, (cg)this));
        mVector2.add(new iCommand("DANH SACH BOSS", 9, 3, (cg)this));
        mVector2.add(new iCommand((!AUTO.isAttackBoss ? "BAT" : "TAT") + " TAN CONG BOSS VA QUAI", 9, 4, (cg)this));
        mVector2.add(new iCommand((!AUTO.isAttackNPC ? "BAT" : "TAT") + " TAN CONG NPC,BOSS", 9, 5, (cg)this));
        mVector2.add(new iCommand((!AUTO.isFocusListNr ? "BAT" : "TAT") + " Follow & Focus NGOC RONG", 9, 6, (cg)this));
        mVector2.add(new iCommand("Quay L\u1ea1i Menu Ch\u00ednh", 9, 7, (cg)this));
        cT.o.a(mVector2, 2, "Menu Theo Doi Va Tan Cong Doi Tuong", false, null);
    }

    public void menuFocusDef() {
        mVector mVector2 = new mVector("iCommand Menu Focus");
        for (int i = 0; i < AUTO.listNameFocus.length; ++i) {
            mVector2.add(new iCommand(AUTO.listNameFocus[i], 10, i, (cg)this));
        }
        mVector2.add(new iCommand("Quay L\u1ea1i Menu Follow & Focus", 10, AUTO.listNameFocus.length + 1, (cg)this));
        cT.o.a(mVector2, 2, "Menu Ch\u1ecdn T\u00ean Boss", false, null);
    }

    public void MenuLPS() {
        mVector mVector2 = new mVector();
        mVector2.add(new iCommand((!cP.isAutoLPS ? "B\u1eadt" : "T\u1eaft") + " T\u1ef1 \u0110\u1ed9ng V\u00e0o L\u00e0ng Ph\u1ee7 S\u01b0\u01a1ng", 11, 0, (cg)this));
        mVector2.add(new iCommand("Xem H\u01b0\u1edbng D\u1eabn", 11, 1, (cg)this));
        mVector2.add(new iCommand("Quay L\u1ea1i Menu Ch\u00ednh", 11, 2, (cg)this));
        cT.o.a(mVector2, 2, "Menu L\u00e0ng Ph\u1ee7 S\u01b0\u01a1ng", false, null);
    }

    public void MenuChoPetAn() {
        mVector mVector2 = new mVector();
        mVector2.add(new iCommand((!AUTO.isAutoChoPetAn ? "B\u1eadt" : "T\u1eaft") + " T\u1ef1 \u0110\u1ed9ng Cho Pet \u0102n", 12, 0, (cg)this));
        mVector2.add(new iCommand((!AUTO.isDoTimKhoa ? "B\u1eadt" : "T\u1eaft") + " Cho \u0102n \u0110\u1ed3 T\u00edm (Kh\u00f3a)", 12, 1, (cg)this));
        mVector2.add(new iCommand((!AUTO.isDoTimKhongKhoa ? "B\u1eadt" : "T\u1eaft") + " Cho \u0102n \u0110\u1ed3 T\u00edm (Kh\u00f4ng Kh\u00f3a)", 12, 2, (cg)this));
        mVector2.add(new iCommand((!AUTO.isDoTimKhoaVaKhongKhoa ? "B\u1eadt" : "T\u1eaft") + " Cho \u0102n C\u1ea3 \u0110\u1ed3 T\u00edm (Kh\u00f3a & Kh\u00f4ng Kh\u00f3a)", 12, 3, (cg)this));
        mVector2.add(new iCommand("Xem H\u01b0\u1edbng D\u1eabn", 12, 4, (cg)this));
        mVector2.add(new iCommand("Quay L\u1ea1i Menu Ch\u00ednh", 12, 5, (cg)this));
        cT.o.a(mVector2, 2, "Menu Cho Pet \u0102n", false, null);
    }

    public void MenuGoBack() {
        mVector mVector2 = new mVector();
        mVector2.add(new iCommand((!cW.isGoback ? "B\u1eadt" : "T\u1eaft") + " T\u1ef1 \u0110\u1ed9ng GoBack & Target", 13, 0, (cg)this));
        mVector2.add(new iCommand((!cW.isDichChuyen ? "B\u1eadt" : "T\u1eaft") + " D\u1ecbch Chuy\u1ec3n", 13, 1, (cg)this));
        mVector2.add(new iCommand("Ch\u1ecdn Map Target", 13, 2, (cg)this));
        mVector2.add(new iCommand(ToolBuon.lvLabel(), 13, 4, (cg)this));
        mVector2.add(new iCommand("Quay L\u1ea1i Menu Ch\u00ednh", 13, 3, (cg)this));
        cT.o.a(mVector2, 2, "Menu GoBack & Target", false, null);
    }

    public void menuChonMapTarget() {
        mVector mVector2 = new mVector("iCommand Ch\u1ecdn Map Target");
        for (int i = 0; i < MapNe.all.length; ++i) {
            MapNe mapNe = MapNe.all[i];
            if (mapNe == null || mapNe.ten == null) continue;
            mVector2.add(new iCommand(mapNe.ten, 14, mapNe.id, (cg)this));
        }
        mVector2.add(new iCommand("Quay L\u1ea1i Menu GoBack & Target", 14, -1, (cg)this));
        cT.o.a(mVector2, 2, "Menu Ch\u1ecdn Map Target", false, null);
    }

    public void menuDo() {
        mVector mVector2 = new mVector("iCommand Menu Do");
        mVector2.add(new iCommand("G\u1eafn B\u1ed9 I", 15, 0, (cg)this));
        mVector2.add(new iCommand("G\u1eafn B\u1ed9 II", 15, 1, (cg)this));
        cT.o.a(mVector2, 2, "G\u1eafn \u0110\u1ed3", false, null);
    }

    public void menuNhan() {
        mVector mVector2 = new mVector("iCommand Menu Do");
        mVector2.add(new iCommand("G\u1eafn Nh\u1eabn I", 16, 0, (cg)this));
        mVector2.add(new iCommand("G\u1eafn Nh\u1eabn II", 16, 1, (cg)this));
        cT.o.a(mVector2, 2, "G\u1eafn Nh\u1eabn", false, null);
    }

    public void menuQuai() {
        mVector mVector2 = new mVector("iCommand Menu Quai");
        mVector2.add(new iCommand("Th\u00eam [" + (cR.h != null ? cR.h.cB : "No Name") + "] V\u00e0o Danh S\u00e1ch", 18, -11, (cg)this));
        for (int i = 0; i < ManagerAttack.nameMonters.c(); ++i) {
            mVector2.add(new iCommand((String)ManagerAttack.nameMonters.a(i), 18, i, (cg)this));
        }
        mVector2.add(new iCommand("Quay L\u1ea1i Menu T\u1ea5n C\u00f4ng \u0110\u1eb7c Bi\u1ec7t", 18, ManagerAttack.nameMonters.c(), (cg)this));
        cT.o.a(mVector2, 2, "Menu Qu\u00e1i - Nh\u1ea5n \u0110\u1ec3 X\u00f3a", false, null);
    }

    public void selectMenuPhoBan(int n) {
        switch (n) {
            case 0: {
                aS.isFree = !aS.isFree;
                aS.isNgoc = false;
                aS.isFreeNgoc = false;
                aS.isPhoBan = aS.isFree;
                cT.c("Ph\u00f3 B\u1ea3n Free V\u00e0 Horae " + (aS.isFree ? "B\u1eadt" : "T\u1eaft"));
                this.menuPhoBan();
                break;
            }
            case 1: {
                aS.isNgoc = !aS.isNgoc;
                aS.isFree = false;
                aS.isFreeNgoc = false;
                aS.isPhoBan = aS.isNgoc;
                cT.c("Ph\u00f3 B\u1ea3n Ng\u1ecdc " + (aS.isNgoc ? "B\u1eadt" : "T\u1eaft"));
                this.menuPhoBan();
                break;
            }
            case 2: {
                aS.isFreeNgoc = !aS.isFreeNgoc;
                aS.isFree = false;
                aS.isNgoc = false;
                aS.isPhoBan = aS.isFreeNgoc;
                cT.c("PB C\u1ea3 Free, Horae V\u00e0 Ng\u1ecdc " + (aS.isFreeNgoc ? "B\u1eadt" : "T\u1eaft"));
                this.menuPhoBan();
                break;
            }
            case 3: {
                this.open();
            }
        }
    }

    public void selectChientruong(int n) {
        switch (n) {
            case -1: {
                this.selectKhuCT();
                break;
            }
            case 0: {
                ManagerChienTruong.isAutoHsChienTruong = AUTO.isLanggio = !AUTO.isLanggio;
                AUTO.isLanganhsang = false;
                AUTO.isLangset = false;
                AUTO.isLanglua = false;
                AUTO.omnhaanhsang = false;
                AUTO.omnhaset = false;
                AUTO.omnhalua = false;
                AUTO.omnhagio = false;
                cT.c("Thu\u1ed9c L\u00e0ng Gi\u00f3 " + (AUTO.isLanggio ? "B\u1eadt" : "T\u1eaft"));
                this.open();
                break;
            }
            case 1: {
                ManagerChienTruong.isAutoHsChienTruong = AUTO.isLanganhsang = !AUTO.isLanganhsang;
                AUTO.isLanggio = false;
                AUTO.isLangset = false;
                AUTO.isLanglua = false;
                AUTO.omnhaanhsang = false;
                AUTO.omnhaset = false;
                AUTO.omnhalua = false;
                AUTO.omnhagio = false;
                cT.c("Thu\u1ed9c L\u00e0ng \u00c1nh S\u00e1ng " + (AUTO.isLanganhsang ? "B\u1eadt" : "T\u1eaft"));
                this.open();
                break;
            }
            case 2: {
                ManagerChienTruong.isAutoHsChienTruong = AUTO.isLangset = !AUTO.isLangset;
                AUTO.isLanggio = false;
                AUTO.isLanganhsang = false;
                AUTO.isLanglua = false;
                AUTO.omnhaanhsang = false;
                AUTO.omnhaset = false;
                AUTO.omnhalua = false;
                AUTO.omnhagio = false;
                cT.c("Thu\u1ed9c L\u00e0ng S\u00e9t " + (AUTO.isLangset ? "B\u1eadt" : "T\u1eaft"));
                this.open();
                break;
            }
            case 3: {
                ManagerChienTruong.isAutoHsChienTruong = AUTO.isLanglua = !AUTO.isLanglua;
                AUTO.isLanggio = false;
                AUTO.isLanganhsang = false;
                AUTO.isLangset = false;
                AUTO.omnhaanhsang = false;
                AUTO.omnhaset = false;
                AUTO.omnhalua = false;
                AUTO.omnhagio = false;
                cT.c("Thu\u1ed9c L\u00e0ng L\u1eeda " + (AUTO.isLanglua ? "B\u1eadt" : "T\u1eaft"));
                this.open();
                break;
            }
            case 4: {
                this.open();
            }
        }
    }

    public void selectOmnhachinh(int n) {
        switch (n) {
            case -1: {
                this.selectKhuCT();
                break;
            }
            case 0: {
                ManagerChienTruong.isAutoHsChienTruong = AUTO.omnhagio = !AUTO.omnhagio;
                AUTO.omnhaanhsang = false;
                AUTO.omnhaset = false;
                AUTO.omnhalua = false;
                AUTO.isLanggio = false;
                AUTO.isLanganhsang = false;
                AUTO.isLanglua = false;
                AUTO.isLangset = false;
                cT.c("\u00d4m L\u00e0ng Gi\u00f3 " + (AUTO.omnhagio ? "B\u1eadt" : "T\u1eaft"));
                this.open();
                break;
            }
            case 1: {
                ManagerChienTruong.isAutoHsChienTruong = AUTO.omnhaanhsang = !AUTO.omnhaanhsang;
                AUTO.omnhagio = false;
                AUTO.omnhaset = false;
                AUTO.omnhalua = false;
                AUTO.isLanggio = false;
                AUTO.isLanganhsang = false;
                AUTO.isLanglua = false;
                AUTO.isLangset = false;
                cT.c("\u00d4m L\u00e0ng \u00c1nh S\u00e1ng " + (AUTO.omnhaanhsang ? "B\u1eadt" : "T\u1eaft"));
                this.open();
                break;
            }
            case 2: {
                ManagerChienTruong.isAutoHsChienTruong = AUTO.omnhaset = !AUTO.omnhaset;
                AUTO.omnhagio = false;
                AUTO.omnhaanhsang = false;
                AUTO.omnhalua = false;
                AUTO.isLanggio = false;
                AUTO.isLanganhsang = false;
                AUTO.isLanglua = false;
                AUTO.isLangset = false;
                cT.c("\u00d4m L\u00e0ng S\u00e9t " + (AUTO.omnhaset ? "B\u1eadt" : "T\u1eaft"));
                this.open();
                break;
            }
            case 3: {
                ManagerChienTruong.isAutoHsChienTruong = AUTO.omnhalua = !AUTO.omnhalua;
                AUTO.omnhagio = false;
                AUTO.omnhaanhsang = false;
                AUTO.omnhaset = false;
                AUTO.isLanggio = false;
                AUTO.isLanganhsang = false;
                AUTO.isLanglua = false;
                AUTO.isLangset = false;
                cT.c("\u00d4m L\u00e0ng L\u1eeda " + (AUTO.omnhalua ? "B\u1eadt" : "T\u1eaft"));
                this.open();
                break;
            }
            case 4: {
                this.open();
            }
        }
    }

    @Override
    public final void a(int n, int n2) {
        if (n == 57) {
            ToolModHub.open();
            return;
        }
        if (n == 54) {
            AutoPointHub.open();
            return;
        }
        if (n == 1) {
            this.selectItem(n2);
        }
        if (n == 2) {
            this.seclectHoiSinh(n2);
        }
        if (n == 3) {
            this.selectHpMp(n2);
        }
        if (n == 4) {
            this.selectAutoNgua(n2);
        }
        if (n == 5) {
            this.selectNgua(n2);
        }
        if (n == 6) {
            this.selectMap(n2);
        }
        if (n == 7) {
            this.selectChonKhuDeUp(n2);
        }
        if (n == 8) {
            this.khu(n2);
        }
        if (n == 9) {
            this.selectMenuFocus(n2);
        }
        if (n == 10) {
            this.selectFocusDef(n2);
        }
        if (n == 11) {
            this.selectMenuLPS(n2);
        }
        if (n == 12) {
            this.selectMenuChoPetAn(n2);
        }
        if (n == 13) {
            this.selectMenuGoBack(n2);
        }
        if (n == 14) {
            this.selectChonMapTarget(n2);
        }
        if (n == 15) {
            this.selectGan(n2);
        }
        if (n == 16) {
            this.selectNhan(n2);
        }
        if (n == 17) {
            this.selectTanCong(n2);
        }
        if (n == 18) {
            this.selectMenuQuai(n2);
        }
        if (n == 34) {
            this.selectMenuPhoBan(n2);
        }
        if (n == 36) {
            this.selectMenuDapDo(n2);
        }
        if (n == 51) {
            this.selectMenuChonBaoHiem(n2);
        }
        if (n == 52) {
            this.selectMenuBaoHiemType(n2);
        }
        if (n == 39) {
            this.selectChientruong(n2);
        }
        if (n == 40) {
            this.khuCT(n2);
        }
        if (n == 41) {
            this.selectOmnhachinh(n2);
        }
        if (n == 53) {
            ToolBuon.open();
        }
    }

    public void selectMenuQuai(int n) {
        if (n == ManagerAttack.nameMonters.c()) {
            this.open();
        }
        if (n == -11) {
            String string = (cR.h != null ? cR.h.cB : "No Name").trim();
            ManagerAttack.ThemQuai(string);
            this.menuQuai();
        }
        for (int i = 0; i < ManagerAttack.nameMonters.c(); ++i) {
            if (n != i) continue;
            ManagerAttack.nameMonters.b(i);
            this.menuQuai();
        }
    }

    public void selectTanCong(int n) {
        boolean bl2;
        if (n == 0) {
            bl2 = ManagerAttack.isAutoFirePro = !ManagerAttack.isAutoFirePro;
            if (ManagerAttack.isAutoFirePro) {
                ManagerAttack.quaiThuong = true;
                ManagerAttack.nhieuQuai = false;
                ManagerAttack.chiMot = false;
                AUTO.isAutoFarm = false;
            }
            cI.ThongBao("\u0110\u00e3 " + (ManagerAttack.isAutoFirePro ? "B\u1eadt" : "T\u1eaft") + " T\u1ea5n C\u00f4ng \u0110\u1eb7c Bi\u1ec7t", 0);
            this.open();
        }
        if (n == 1) {
            bl2 = ManagerAttack.quaiThuong = !ManagerAttack.quaiThuong;
            if (ManagerAttack.nhieuQuai) {
                ManagerAttack.chiMot = false;
                ManagerAttack.nhieuQuai = false;
            } else {
                ManagerAttack.isAutoFirePro = false;
            }
            cI.ThongBao("\u0110\u00e3 " + (ManagerAttack.quaiThuong ? "B\u1eadt" : "T\u1eaft") + " T\u1ea5n C\u00f4ng Qu\u00e1i Th\u01b0\u1eddng", 0);
            this.open();
        }
        if (n == 2) {
            bl2 = ManagerAttack.nhieuQuai = !ManagerAttack.nhieuQuai;
            if (ManagerAttack.nhieuQuai) {
                ManagerAttack.chiMot = false;
                ManagerAttack.quaiThuong = false;
            }
            cI.ThongBao("\u0110\u00e3 " + (ManagerAttack.nhieuQuai ? "B\u1eadt" : "T\u1eaft") + " T\u1ea5n C\u00f4ng Theo Danh S\u00e1ch", 0);
            this.open();
        }
        if (n == 3) {
            bl2 = ManagerAttack.chiMot = !ManagerAttack.chiMot;
            if (ManagerAttack.chiMot) {
                ManagerAttack.nhieuQuai = false;
                ManagerAttack.quaiThuong = false;
            }
            cI.ThongBao("\u0110\u00e3 " + (ManagerAttack.chiMot ? "B\u1eadt" : "T\u1eaft") + " T\u1ea5n C\u00f4ng " + ManagerAttack.nameChiMot, 0);
            this.open();
        }
        if (n == -4) {
            ManagerAttack.nameChiMot = cR.h == null ? "No Name" : cR.h.cB;
            this.open();
        }
        if (n == -3) {
            this.open();
        }
        if (n == 4) {
            this.open();
        }
        if (n == 5) {
            this.inputEditNameBox();
        }
        if (n == 6) {
            this.menuQuai();
        }
        if (n == 7) {
            this.open();
        }
    }

    public void selectGan(int n) {
        xX.GanDo(n);
    }

    public void selectNhan(int n) {
        xX.GanNhan(n);
    }

    public void selectChonMapTarget(int n) {
        if (n == -1) {
            this.MenuGoBack();
        } else {
            cW.setSaveMap(n);
            cW.isGoback = true;
            this.MenuGoBack();
        }
    }

    public void selectMenuGoBack(int n) {
        if (n == 0) {
            cW.isGoback = !cW.isGoback;
            cW.saveMapGoback();
            this.MenuGoBack();
        }
        if (n == 1) {
            cW.isDichChuyen = !cW.isDichChuyen;
            this.MenuGoBack();
        }
        if (n == 2) {
            this.menuChonMapTarget();
        }
        if (n == 3) {
            this.open();
        }
        ToolBuon.handleLv(n);
    }

    public void selectMenuChoPetAn(int n) {
        if (n == 0) {
            AUTO.isAutoChoPetAn = !AUTO.isAutoChoPetAn;
            this.MenuChoPetAn();
        }
        if (n == 1) {
            AUTO.isDoTimKhoa = !AUTO.isDoTimKhoa;
            AUTO.isDoTimKhongKhoa = false;
            AUTO.isDoTimKhoaVaKhongKhoa = false;
            this.MenuChoPetAn();
        }
        if (n == 2) {
            AUTO.isDoTimKhongKhoa = !AUTO.isDoTimKhongKhoa;
            AUTO.isDoTimKhoa = false;
            AUTO.isDoTimKhoaVaKhongKhoa = false;
            this.MenuChoPetAn();
        }
        if (n == 3) {
            AUTO.isDoTimKhoaVaKhongKhoa = !AUTO.isDoTimKhoaVaKhongKhoa;
            AUTO.isDoTimKhongKhoa = false;
            AUTO.isDoTimKhoa = false;
            this.MenuChoPetAn();
        }
        if (n == 4) {
            cT.a("#Kh\u00f4ng Cho \u0102n:\n- \u0110\u1ed3 +1 Tr\u1edf L\u00ean.\n- \u0110\u1ed3 Cam (K\u1ec3 C\u1ea3 Kh\u00f3a V\u00e0 Kh\u00f4ng Kh\u00f3a).\n- Ch\u1ec9 Cho \u0102n Khi \u0110i\u1ec3m T\u1eeb 250/300 Tr\u1edf Xu\u1ed1ng.\n- #Cho \u0102n:\n- \u0110\u1ed3 V\u00e0ng Tr\u1edf Xu\u1ed1ng K\u1ec3 C\u1ea3 Kh\u00f3a V\u00e0 Kh\u00f4ng Kh\u00f3a.");
        }
        if (n == 5) {
            this.open();
        }
    }

    public void selectMenuLPS(int n) {
        if (n == 0) {
            cP.isAutoLPS = !cP.isAutoLPS;
            this.MenuLPS();
        }
        if (n == 1) {
            cT.a("Trong R\u01b0\u01a1ng Ph\u1ea3i C\u00f3 S\u1eb5n V\u00e9.\n H\u1ebft Th\u1eddi Gian S\u1ebd T\u1ef1 \u0110\u1ed9ng V\u00e0o L\u1ea1i Map UP.\nN\u1ebfu Tr\u1edf V\u1ec1 L\u00e0ng S\u00f3i Tr\u1eafng C\u0169ng S\u1ebd T\u1ef1 \u0110\u1ed9ng V\u00e0o L\u1ea1i Map \u0110\u1ec3 UP.\nCh\u1ec9 C\u1ea7n C\u00f3 V\u00e9 C\u00f2n L\u1ea1i \u0110\u1ec3 Auto Lo.");
            this.MenuLPS();
        }
        if (n == 2) {
            this.open();
        }
    }

    public void selectMenuFocus(int n) {
        if (n == 4) {
            BossGuard.toggleAttackBoss();
            this.MenuFocus();
            return;
        }
        if (n == 0) {
            AUTO.isAutoFocus = !AUTO.isAutoFocus;
            this.MenuFocus();
        }
        if (n == 1) {
            if (cR.h != null) {
                AUTO.nameFocus = cR.h.cB;
            } else {
                AUTO.nameFocus = "";
                cT.a("B\u1eadt Th\u1ea5t B\u1ea1i! Ch\u01b0a C\u00f3 \u0110\u1ed1i T\u01b0\u1ee3ng \u0110\u1ec3 Focus");
            }
            this.MenuFocus();
        }
        if (n == 2) {
            this.inputFocusBox();
        }
        if (n == 3) {
            this.menuFocusDef();
        }
        if (n == 4) {
            AUTO.isAttackBoss = !AUTO.isAttackBoss;
            this.MenuFocus();
        }
        if (n == 5) {
            AUTO.isAttackNPC = !AUTO.isAttackNPC;
            this.MenuFocus();
        }
        if (n == 6) {
            boolean bl2 = AUTO.isFocusListNr = !AUTO.isFocusListNr;
            if (AUTO.isFocusListNr) {
                AUTO.listName = new String[]{"Ng\u1ecdc 1 sao", "Ng\u1ecdc 2 sao", "Ng\u1ecdc 3 sao", "Ng\u1ecdc 4 sao", "Ng\u1ecdc 5 sao", "Ng\u1ecdc 6 sao", "Ng\u1ecdc 7 sao"};
            } else {
                AUTO.listName = new String[0];
                AUTO.nameFocus = "";
            }
            this.MenuFocus();
        }
        if (n == 7) {
            this.open();
        }
    }

    public void khu(int n) {
        for (byte by2 = 1; by2 < LoadMap.v; by2 = (byte)(by2 + 1)) {
            if (n != by2 + 10) continue;
            AUTO.Khu = by2;
        }
        this.MenuChonKhuDeUp();
    }

    public void khuCT(int n) {
        for (int n2 = 1; n2 <= 20; n2 = (int)((byte)(n2 + 1))) {
            if (n != n2 + 10) continue;
            AUTO.KhuCT = n2;
        }
        this.open();
    }

    public void selectChonKhuDeUp(int n) {
        boolean bl2;
        if (n == 0) {
            CLASSchonkhu.isKhuItNguoi = !CLASSchonkhu.isKhuItNguoi;
            AUTO.thongBaoSuDungAuto("\u0110\u00e3 " + (CLASSchonkhu.isKhuItNguoi ? "B\u1eadt" : "T\u1eaft") + " \nAuto Khu \u00cdt Ng\u01b0\u1eddi");
            bl2 = CLASSchonkhu.isKhuItNguoi;
            if (CLASSchonkhu.isKhuItNguoi) {
                AUTO.isAutoKhu = false;
                AUTO.isAutoKhu2 = false;
                AUTO.ToaDo();
            }
            this.MenuChonKhuDeUp();
        }
        if (n == 1) {
            AUTO.isAutoKhu = !AUTO.isAutoKhu;
            AUTO.Khu = LoadMap.b();
            AUTO.thongBaoSuDungAuto("\u0110\u00e3 " + (AUTO.isAutoKhu ? "B\u1eadt" : "T\u1eaft") + " \nAuto Khu: " + AUTO.Khu);
            if (AUTO.isAutoKhu) {
                AUTO.isAutoKhu2 = false;
                CLASSchonkhu.isKhuItNguoi = false;
                AUTO.ToaDo();
            }
            this.MenuChonKhuDeUp();
        }
        if (n == 2) {
            this.selectKhu();
        }
        if (n == 3) {
            this.inputZoneBox();
        }
        if (n == 4) {
            this.MenuChonKhuDeUp();
        }
        if (n == 5) {
            AUTO.isAutoKhu2 = !AUTO.isAutoKhu2;
            AUTO.thongBaoSuDungAuto("\u0110\u00e3 " + (AUTO.isAutoKhu2 ? "B\u1eadt" : "T\u1eaft") + " \nAuto Khu: 2");
            bl2 = AUTO.isAutoKhu2;
            if (AUTO.isAutoKhu2) {
                AUTO.isAutoKhu = false;
                CLASSchonkhu.isKhuItNguoi = false;
                AUTO.ToaDo();
            }
            this.MenuChonKhuDeUp();
        }
        if (n == 6) {
            AUTO.selectKhu2 = 1;
            this.MenuChonKhuDeUp();
        }
        if (n == 7) {
            AUTO.selectKhu2 = 2;
            this.MenuChonKhuDeUp();
        }
        if (n == 8) {
            this.open();
        }
    }

    public void selectMap(int n) {
        for (int i = 0; i < LoadMap.a.c(); ++i) {
            en en2 = (en)LoadMap.a.a(i);
            if (en2.m + 50 != n) continue;
            cR.f.bf = cR.f.x;
            cR.f.bg = cR.f.y;
            short[] sArray = cT.c.a((short)(en2.a / LoadMap.l), (short)(en2.b / LoadMap.l), cR.f.x / LoadMap.l, cR.f.y / LoadMap.l, 1500);
            if (sArray != null && sArray.length > 1500) {
                sArray = null;
            }
            cR.f.cN = sArray;
            Player.O = en2.a;
            Player.P = en2.b;
            Player.Q = 9;
        }
        if (n == 105) {
            this.open();
        }
    }

    public void selectFocusDef(int n) {
        if (n == AUTO.listNameFocus.length + 1) {
            this.MenuFocus();
        } else {
            AUTO.nameFocus = AUTO.listNameFocus[n];
            this.MenuFocus();
        }
    }

    public void selectNgua(int n) {
        if (n == 0) {
            AUTO.saveNgua = 0;
            this.MenuLenNgua();
        }
        if (n == 1) {
            AUTO.saveNgua = 1;
            this.MenuLenNgua();
        }
        if (n == 2) {
            AUTO.saveNgua = 2;
            this.MenuLenNgua();
        }
        if (n == 3) {
            AUTO.saveNgua = 3;
            this.MenuLenNgua();
        }
        if (n == 4) {
            AUTO.saveNgua = 4;
            this.MenuLenNgua();
        }
        if (n == 5) {
            AUTO.saveNgua = -1;
            this.MenuLenNgua();
        }
    }

    public void selectAutoNgua(int n) {
        if (n == 0) {
            boolean bl2 = AUTO.isAutoNgua = !AUTO.isAutoNgua;
            if (AUTO.saveNgua == -1) {
                cT.a("Ch\u01b0a Ch\u1ecdn Ng\u1ef1a Mu\u1ed1n S\u1eed D\u1ee5ng");
                AUTO.isAutoNgua = false;
                return;
            }
            cT.c("\u0110\u00e3 " + (AUTO.isAutoNgua ? "B\u1eadt" : "T\u1eaft") + " T\u1ef1 \u0110\u1ed9ng L\u00ean Ng\u1ef1a");
            this.MenuLenNgua();
        }
        if (n == 1) {
            this.MenuChonNgua();
        }
        if (n == 2) {
            this.open();
        }
    }

    public void selectHpMp(int n) {
        if (n == 0) {
            AUTO.isAutoHpMp = !AUTO.isAutoHpMp;
            cT.c("\u0110\u00e3 " + (AUTO.isAutoHpMp ? "B\u1eadt" : "T\u1eaft") + " T\u1ef1 \u0110\u1ed9ng B\u01a1m HP, MP");
            this.menuHpMp();
        }
        if (n == 1) {
            this.inputBox();
        }
        if (n == 2) {
            this.open();
        }
    }

    public void seclectHoiSinh(int n) {
        switch (n) {
            case 0: {
                AUTO.isHSVatPham = !AUTO.isHSVatPham;
                AUTO.isHSVang = !AUTO.isHSVang;
                cT.c("\u0110\u00e3 " + (!AUTO.isHSVatPham && !AUTO.isHSVang ? "T\u1eaft" : "B\u1eadt") + " T\u1ef1 \u0110\u1ed9ng H\u1ed3i Sinh B\u1eb1ng V\u1eadt Ph\u1ea9m V\u00e0 V\u00e0ng");
                this.MenuHoiSinh();
                break;
            }
            case 1: {
                AUTO.isHSNgoc = !AUTO.isHSNgoc;
                cT.c("\u0110\u00e3 " + (AUTO.isHSNgoc ? "B\u1eadt" : "T\u1eaft") + " T\u1ef1 \u0110\u1ed9ng H\u1ed3i Sinh B\u1eb1ng Ng\u1ecdc");
                this.MenuHoiSinh();
                break;
            }
            case 2: {
                AUTO.isHSVeLang = !AUTO.isHSVeLang;
                cT.c("\u0110\u00e3 " + (AUTO.isHSVeLang ? "B\u1eadt" : "T\u1eaft") + " T\u1ef1 \u0110\u1ed9ng H\u1ed3i Sinh B\u1eb1ng V\u1ec1 L\u00e0ng");
                this.MenuHoiSinh();
                break;
            }
            case 3: {
                AUTO.isHSVatPham = !AUTO.isHSVatPham;
                cT.c("\u0110\u00e3 " + (AUTO.isHSVatPham ? "B\u1eadt" : "T\u1eaft") + " T\u1ef1 \u0110\u1ed9ng H\u1ed3i Sinh B\u1eb1ng V\u1eadt Ph\u1ea9m");
                this.MenuHoiSinh();
                break;
            }
            case 4: {
                AUTO.isHSVang = !AUTO.isHSVang;
                cT.c("\u0110\u00e3 " + (AUTO.isHSVang ? "B\u1eadt" : "T\u1eaft") + " T\u1ef1 \u0110\u1ed9ng H\u1ed3i Sinh B\u1eb1ng V\u00e0ng");
                this.MenuHoiSinh();
                break;
            }
            case 5: {
                this.open();
            }
        }
        AUTO.isAutoHS = AUTO.isHSVang || AUTO.isHSVatPham || AUTO.isHSNgoc || AUTO.isHSVeLang;
    }

    public void selectItem(int n) {
        if (n == -2) {
            this.open();
        }
        if (n == -1) {
            Da.Info = !Da.Info;
            cT.c("\u0110\u00e3 " + (Da.Info ? "Hi\u1ec7n" : "\u1ea8n") + " Th\u00f4ng Tin");
        }
        if (n == 1) {
            this.MenuHoiSinh();
        }
        if (n == 2) {
            this.menuHpMp();
        }
        if (n == 3) {
            this.MenuChonKhuDeUp();
        }
        if (n == 4) {
            this.MenuLenNgua();
        }
        if (n == 5) {
            AUTO.isAutoLogin = !AUTO.isAutoLogin;
            cT.c("\u0110\u00e3 " + (AUTO.isAutoLogin ? "B\u1eadt" : "T\u1eaft") + " T\u1ef1 \u0110\u1ed9ng \u0110\u0103ng Nh\u1eadp");
            this.open();
        }
        if (n == 6) {
            AUTO.isAutoFarm = !AUTO.isAutoFarm;
            ManagerAttack.isAutoFirePro = false;
            cT.c("\u0110\u00e3 " + (AUTO.isAutoFarm ? "B\u1eadt" : "T\u1eaft") + " T\u1ef1 \u0110\u1ed9ng \u0110\u00e1nh Khi Player \u0110\u1ee9ng Y\u00ean");
            this.open();
        }
        if (n == 7) {
            AUTO.isAutoDotLua = !AUTO.isAutoDotLua;
            AUTO.saveLuathieng();
            cT.c("\u0110\u00e3 " + (AUTO.isAutoDotLua ? "B\u1eadt" : "T\u1eaft") + " T\u1ef1 \u0110\u1ed9ng \u0110\u1ed1t L\u1eeda Thi\u00eang");
            this.open();
        }
        if (n == 9) {
            this.MenuFocus();
        }
        if (n == 10) {
            this.MenuLPS();
        }
        if (n == 11) {
            this.MenuChoPetAn();
        }
        if (n == 12) {
            this.MenuGoBack();
        }
        if (n == 14) {
            xX.isAutoBanDo = !xX.isAutoBanDo;
            cT.c("\u0110\u00e3 " + (xX.isAutoBanDo ? "B\u1eadt" : "T\u1eaft") + " T\u1ef1 D\u00f9ng B\u00f9a V\u1ec1 L\u00e0ng B\u00e1n \u0110\u1ed3 T\u00edm Tr\u1edf Xu\u1ed1ng");
            this.open();
        }
        if (n == 15) {
            xX.ViewDo();
        }
        if (n == 17) {
            aS.isPhoBan = !aS.isPhoBan;
            cT.c("\u0110\u00e3 " + (aS.isPhoBan ? "B\u1eadt" : "T\u1eaft") + " T\u1ef1 \u0110\u1ed9ng Ho\u00e0n Th\u00e0nh Ph\u00f3 B\u1ea3n");
            this.open();
        }
        if (n == 33) {
            ManagerChienTruong.isAutoHsChienTruong = !ManagerChienTruong.isAutoHsChienTruong;
            cT.c("\u0110\u00e3 " + (ManagerChienTruong.isAutoHsChienTruong ? "Bat" : "Tat") + " Tu dong hoi sinh trong chien truong ");
            this.open();
        }
        if (n == 34) {
            this.menuPhoBan();
        }
        if (n == 36) {
            this.MenuDapDo();
        }
        if (n == 37) {
            xX.isXoaDoGan = !xX.isXoaDoGan;
            this.open();
        }
        if (n == 38) {
            AUTO.isLanggio = !AUTO.isLanggio;
            cT.c("\u0110\u00e3 " + (AUTO.isLanggio ? "B\u1eadt" : "T\u1eaft") + " Thu\u1ed9c L\u00e0ng Gi\u00f3");
            this.open();
        }
        if (n == 39) {
            this.menuChientruong();
        }
        if (n == 40) {
            AUTO.iMecung = !AUTO.iMecung;
            cT.c("\u0110\u00e3 " + (AUTO.iMecung ? "B\u1eadt" : "T\u1eaft") + " Auto M\u00ea Cung");
            this.open();
        }
        if (n == 41) {
            this.open();
        }
    }

    public void inputBox() {
        String[] stringArray = new String[]{"%Hp", "%Mp"};
        iCommand iCommand2 = new iCommand("Ok", 0);
        String string = "Thi\u1ebft L\u1eadp Auto HpMp";
        String[] stringArray2 = new String[]{String.valueOf(AUTO.ratioHp), String.valueOf(AUTO.ratioMp)};
        cX.start_input(stringArray, iCommand2, (short)0, (short)0, string, stringArray2);
    }

    public void inputZoneBox() {
        String[] stringArray = new String[]{"Nh\u1eadp Khu (Kh\u00f4ng Ch\u1ecdn Khu 2, 6)"};
        iCommand iCommand2 = new iCommand("OK", 1);
        String string = "Thi\u1ebft L\u1eadp Ch\u1ecdn Khu";
        String[] stringArray2 = new String[]{""};
        cX.start_input(stringArray, iCommand2, (short)0, (short)0, string, stringArray2);
    }

    public void inputFocusBox() {
        String[] stringArray = new String[]{"Nh\u1eadp T\u00ean Mu\u1ed1n Focus V\u00e0o"};
        iCommand iCommand2 = new iCommand("OK", 2);
        String string = "Thi\u1ebft L\u1eadp Focus V\u00e0o \u0110\u1ed1i T\u01b0\u1ee3ng";
        String[] stringArray2 = new String[]{AUTO.nameFocus};
        cX.start_input(stringArray, iCommand2, (short)0, (short)0, string, stringArray2);
    }

    public void inputEditNameBox() {
        String[] stringArray = new String[]{"Nh\u1eadp T\u00ean Qu\u00e1i Mu\u1ed1n \u0110\u00e1nh"};
        iCommand iCommand2 = new iCommand("OK", 3);
        String string = "Ch\u1ec9 \u0110\u00e1nh M\u1ed9t Qu\u00e1i";
        String[] stringArray2 = new String[]{ManagerAttack.nameChiMot};
        cX.start_input(stringArray, iCommand2, (short)0, (short)0, string, stringArray2);
    }

    public void inputAddNameBox() {
        String[] stringArray = new String[]{"Nh\u1eadp T\u00ean Qu\u00e1i Mu\u1ed1n Th\u00eam"};
        iCommand iCommand2 = new iCommand("OK", 4);
        String string = "Th\u00eam Qu\u00e1i V\u00e0o Danh S\u00e1ch";
        String[] stringArray2 = new String[]{""};
        cX.start_input(stringArray, iCommand2, (short)0, (short)0, string, stringArray2);
    }
}
