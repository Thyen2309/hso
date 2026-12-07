/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.AutoBuonEngine;
import a.BuonRmsBridge;
import a.ToolBuon;
import a.cT;
import a.cg;
import a.iCommand;
import a.mVector;

final class BuonConfig
extends cg {
    private static BuonConfig a;
    private static boolean autoBuon;
    private static boolean huongBuon;
    private static boolean saphia;
    private static boolean ruby;
    private static boolean kimcuong;
    private static boolean ngoctrai;
    private static int thuVang;
    private static int thuNau;
    private static int tocdo;
    private static int hoisinh;
    private static int hp;
    private static boolean loaded;
    private static final String RMS_AUTO = "auto_buon_on";

    BuonConfig() {
    }

    public static void open() {
        BuonConfig.loadAuto();
        if (a == null) {
            a = new BuonConfig();
        }
        a.menu();
    }

    private static void loadAuto() {
        if (loaded) {
            return;
        }
        loaded = true;
        try {
            byte[] byArray = BuonRmsBridge.read(RMS_AUTO);
            if (byArray != null && byArray.length > 0) {
                boolean bl = autoBuon = byArray[0] == 1;
            }
            if (byArray != null && byArray.length > 1) {
                boolean bl = huongBuon = byArray[1] != 0;
            }
            if (autoBuon) {
                AutoBuonEngine.ensureStarted();
            }
        }
        catch (Exception exception) {
            autoBuon = false;
        }
    }

    private static void saveAuto() {
        try {
            BuonRmsBridge.write(RMS_AUTO, new byte[]{(byte)(autoBuon ? 1 : 0), (byte)(huongBuon ? 1 : 0)});
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public static boolean isAutoBuon() {
        BuonConfig.loadAuto();
        return autoBuon;
    }

    public static boolean isHuongBuon() {
        BuonConfig.loadAuto();
        return huongBuon;
    }

    public static boolean isHuongCuop() {
        BuonConfig.loadAuto();
        return !huongBuon;
    }

    private void add(mVector mVector2, String string, int n) {
        mVector2.add(new iCommand(string, 97, n, (cg)this));
    }

    private void show(mVector mVector2, String string) {
        if (cT.o != null) {
            cT.o.a(mVector2, 2, string, false, null);
        }
    }

    private String autoText() {
        return autoBuon ? "[X] AUTO BUON" : "[ ] AUTO BUON";
    }

    private String vangText() {
        String string;
        String string2 = string = huongBuon ? "[X] THU BUON 1 - BUON: " : "[ ] THU BUON 1 - BUON: ";
        if (thuVang == 1) {
            return string + "LUA VANG";
        }
        if (thuVang == 2) {
            return string + "LAC DA VANG";
        }
        if (thuVang == 3) {
            return string + "VOI VANG";
        }
        return string + "BO VANG";
    }

    private String nauText() {
        String string;
        String string2 = string = !huongBuon ? "[X] THU BUON 2 - CUOP: " : "[ ] THU BUON 2 - CUOP: ";
        if (thuNau == 1) {
            return string + "LUA NAU";
        }
        if (thuNau == 2) {
            return string + "LAC DA NAU";
        }
        if (thuNau == 3) {
            return string + "VOI NAU";
        }
        return string + "BO NAU";
    }

    private String spText() {
        return saphia ? "[X] SAPHIA" : "[ ] SAPHIA";
    }

    private String rbText() {
        return ruby ? "[X] RUBY" : "[ ] RUBY";
    }

    private String kcText() {
        return kimcuong ? "[X] KIM CUONG" : "[ ] KIM CUONG";
    }

    private String ntText() {
        return ngoctrai ? "[X] NGOC TRAI DEN" : "[ ] NGOC TRAI DEN";
    }

    private String tdText() {
        return tocdo == 0 ? "DI CHUYEN: CHAM" : "DI CHUYEN: NHANH";
    }

    private String hsText() {
        if (hoisinh == 1) {
            return "HOI SINH: 5s";
        }
        if (hoisinh == 2) {
            return "HOI SINH: 10s";
        }
        return "HOI SINH: 1s";
    }

    private String hpText() {
        if (hp == 1) {
            return "THAY THU HP: 50%";
        }
        if (hp == 2) {
            return "THAY THU HP: 70%";
        }
        return "THAY THU HP: 30%";
    }

    private void menu() {
        mVector mVector2 = new mVector("CAI DAT AUTO BUON");
        this.add(mVector2, this.autoText(), 0);
        this.add(mVector2, this.vangText(), 1);
        this.add(mVector2, this.nauText(), 2);
        this.add(mVector2, this.spText(), 3);
        this.add(mVector2, this.rbText(), 4);
        this.add(mVector2, this.kcText(), 5);
        this.add(mVector2, this.ntText(), 6);
        this.add(mVector2, this.tdText(), 7);
        this.add(mVector2, this.hsText(), 8);
        this.add(mVector2, this.hpText(), 9);
        this.add(mVector2, "CHUYEN MAP THU CONG", 10);
        this.add(mVector2, "QUAY LAI", 11);
        this.show(mVector2, "CAI DAT AUTO BUON");
    }

    private void manualMenu() {
        mVector mVector2 = new mVector("CHUYEN MAP THU CONG");
        this.add(mVector2, "MAP 1 - CUA BIEN", 20);
        this.add(mVector2, "MAP 2 - VACH DA CHEO LEO", 21);
        this.add(mVector2, "MAP 3 - CONG DIA NGUC", 22);
        this.add(mVector2, "VE GRAHAM - THUNG LUNG KY BI", 23);
        this.add(mVector2, "VE FRANK - HANG DOI", 25);
        this.add(mVector2, "QUAY LAI", 24);
        this.show(mVector2, "CHUYEN MAP THU CONG");
    }

    @Override
    public final void a(int n, int n2) {
        if (n != 97) {
            return;
        }
        switch (n2) {
            case 0: {
                autoBuon = !autoBuon;
                BuonConfig.saveAuto();
                if (autoBuon) {
                    AutoBuonEngine.ensureStarted();
                    break;
                }
                AutoBuonEngine.stop();
                break;
            }
            case 1: {
                huongBuon = true;
                thuVang = (thuVang + 1) % 4;
                BuonConfig.saveAuto();
                break;
            }
            case 2: {
                huongBuon = false;
                thuNau = (thuNau + 1) % 4;
                BuonConfig.saveAuto();
                break;
            }
            case 3: {
                saphia = !saphia;
                break;
            }
            case 4: {
                ruby = !ruby;
                break;
            }
            case 5: {
                kimcuong = !kimcuong;
                break;
            }
            case 6: {
                ngoctrai = !ngoctrai;
                break;
            }
            case 7: {
                tocdo = 1 - tocdo;
                break;
            }
            case 8: {
                hoisinh = (hoisinh + 1) % 3;
                break;
            }
            case 9: {
                hp = (hp + 1) % 3;
                break;
            }
            case 10: {
                this.manualMenu();
                return;
            }
            case 11: {
                ToolBuon.open();
                return;
            }
            case 20: {
                AutoBuonEngine.manualGoToMap(19);
                return;
            }
            case 21: {
                AutoBuonEngine.manualGoToMap(39);
                return;
            }
            case 22: {
                AutoBuonEngine.manualGoToMap(52);
                return;
            }
            case 23: {
                AutoBuonEngine.manualGoToMap(8);
                return;
            }
            case 25: {
                AutoBuonEngine.manualGoToMap(21);
                return;
            }
            case 24: {
                this.menu();
                return;
            }
            default: {
                return;
            }
        }
        this.menu();
    }

    static {
        huongBuon = true;
        saphia = true;
        ruby = true;
        kimcuong = true;
        ngoctrai = true;
    }
}
