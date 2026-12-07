/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.CLASSchonkhu;
import a.Item;
import a.LoadMap;
import a.MECUNG;
import a.ManagerAttack;
import a.MapNe;
import a.Player;
import a.ToolBuon;
import a.aS;
import a.ah;
import a.be;
import a.bs;
import a.bv;
import a.bx;
import a.cE;
import a.cI;
import a.cP;
import a.cR;
import a.cT;
import a.cW;
import a.ck;
import a.co;
import a.df;
import a.dr;
import a.dw;
import a.dy;
import a.ea;
import a.k;
import a.l;
import a.qA;
import a.x;

public class AUTO {
    public static AUTO instance;
    public static long timeUpdate;
    public static boolean isAutoHpMp;
    public static boolean isAutoHS;
    public static boolean isHSVeLang;
    public static boolean isHSVang;
    public static boolean isHSVatPham;
    public static boolean isHSNgoc;
    public static long timeHS;
    public static int ratioHp;
    public static int ratioMp;
    public static long timeUseHpMp;
    public static long timeStart;
    private static int isBeginAction;
    public static boolean isAutoLogin;
    private static int timeLogin;
    public static boolean isAutoFarm;
    public static boolean isAutoNgua;
    public static int saveNgua;
    private static int Ngua;
    public static boolean isAutoDotLua;
    public static int saveMapLuathieng;
    public static int saveKhuLuathieng;
    public static boolean isAutoKhu2;
    public static boolean isAutoKhu;
    public static int Khu;
    public static int KhuCT;
    public static int selectKhu2;
    public static short[] Map;
    public static int toadoX;
    public static int toadoY;
    public static int idMap;
    public static boolean isAutoFocus;
    public static String nameFocus;
    public static String[] listNameFocus;
    public static boolean isAutoChoPetAn;
    public static boolean isDoTimKhoa;
    public static boolean isDoTimKhongKhoa;
    public static boolean isDoTimKhoaVaKhongKhoa;
    public static long Gold;
    private static int isBeginActionSet;
    public static int diemchoan;
    public static long TimeAutoFarm;
    public static int TimeFarm;
    public static boolean isAttackBoss;
    public static boolean isAttackNPC;
    public static boolean isFocusListNr;
    public static String[] listName;
    public static boolean MKR;
    public static int radarTick;
    public static boolean isLanggio;
    public static boolean isLanganhsang;
    public static boolean isLangset;
    public static boolean isLanglua;
    public static boolean iMecung;
    public static boolean omnhagio;
    public static boolean omnhaanhsang;
    public static boolean omnhaset;
    public static boolean omnhalua;

    public static AUTO gI() {
        if (instance == null) {
            instance = new AUTO();
        }
        return instance;
    }

    public static void BeginLogin() {
        try {
            if (++isBeginAction > 1) {
                isBeginAction = 1;
            }
            if (++isBeginActionSet > 1) {
                isBeginActionSet = 1;
            }
        }
        catch (Exception var1) {
            var1.printStackTrace();
        }
    }

    public static void BeginSetLoadAuto() {
        try {
            AUTO.AutoBuffMacDinh();
        }
        catch (Exception var1) {
            var1.printStackTrace();
        }
    }

    public static void update() {
        try {
            if (cT.ai % 30 == 0 && cT.q() && isBeginAction > 0) {
                --isBeginAction;
                if (!cR.aN) {
                    cR.aN = false;
                }
                if (qA.cg == 0) {
                    qA.cg = 1;
                }
                cE.gI().b((short)-125, (byte)-125, (byte)0);
                cE.gI().b((short)-125, (byte)-125, (byte)4);
                cT.g.a("TH\u00d4NG B\u00c1O", "", "\n- T\u1ef1 \u0110\u00f3ng B\u1ea3ng Th\u00f4ng B\u00e1o M\u1edbi V\u00e0o Game.\n- T\u1ef1 T\u1eaft R\u01a1i NL Tr\u1eafng, Xanh V\u00e0 Tinh T\u00fa.\n- T\u1ef1 B\u1eadt K\u1ef9 N\u0103ng Buff.\n- T\u1ef1 \u1ea8n To\u00e0n B\u1ed9 Ng\u01b0\u1eddi Ch\u01a1i V\u00e0 Hi\u1ec7u \u1ee8ng.\n- T\u1ef1 H\u1ed3i Sinh B\u1eb1ng V\u1eadt Ph\u1ea9m, V\u00e0ng V\u00e0 V\u1ec1 L\u00e0ng.\n- T\u1ef1 B\u01a1m 70% HP, 50% MP.\n- T\u1ef1 \u0110\u1ed9ng L\u00ean Ng\u1ef1a Tr\u1eafng.", (byte)1, true);
            }
            if (cT.ai % 30 == 0 && omnhagio && cT.q()) {
                if (LoadMap.b() == KhuCT) {
                    AUTO.Omnhagio();
                }
                cW.GobackLangGio();
                CLASSchonkhu.chonKhuchidinhomnhagio();
            }
            if (cT.ai % 30 == 0 && omnhaanhsang && cT.q()) {
                if (LoadMap.b() == KhuCT) {
                    AUTO.Omnhaanhsang();
                }
                cW.GobackLangAnhsang();
                CLASSchonkhu.chonKhuChidinhomnhaanhsang();
            }
            if (cT.ai % 30 == 0 && omnhaset && cT.q()) {
                if (LoadMap.b() == KhuCT) {
                    AUTO.Omnhaset();
                }
                cW.GobackLangSet();
                CLASSchonkhu.chonKhuChidinhomnhaset();
            }
            if (cT.ai % 30 == 0 && omnhalua && cT.q()) {
                if (LoadMap.b() == KhuCT) {
                    AUTO.Omnhalua();
                }
                cW.GobackLangLua();
                CLASSchonkhu.chonKhuChidinhomnhalua();
            }
            if (cT.ai % 50 == 0 && cT.q() && isBeginActionSet > 0) {
                --isBeginActionSet;
                Gold = cR.f.bC;
                timeStart = cT.aj;
            }
            if (cT.ai % 50 == 0 && cT.q()) {
                cW.actionGoback();
            }
            if (cT.ai % 5 == 0 && iMecung && cT.q()) {
                MECUNG.diChuyen();
            }
            if (cT.ai % 30 == 0 && isLanggio && cT.q()) {
                if (LoadMap.b() == KhuCT) {
                    AUTO.Langgio();
                }
                cW.GobackChientruong();
                CLASSchonkhu.chonKhuChiDinh();
            }
            if (cT.ai % 30 == 0 && isLanganhsang && cT.q()) {
                if (LoadMap.b() == KhuCT) {
                    AUTO.Langanhsang();
                }
                cW.GobackChientruong();
                CLASSchonkhu.chonKhuChiDinh();
            }
            if (cT.ai % 30 == 0 && isLangset && cT.q()) {
                if (LoadMap.b() == KhuCT) {
                    AUTO.Langset();
                }
                cW.GobackChientruong();
                CLASSchonkhu.chonKhuChiDinh();
            }
            if (cT.ai % 30 == 0 && isLanglua && cT.q()) {
                if (LoadMap.b() == KhuCT) {
                    AUTO.Langlua();
                }
                cW.GobackChientruong();
                CLASSchonkhu.chonKhuChiDinh();
            }
            if (cT.ai % 50 == 0 && isAutoLogin && !cT.q() && ++timeLogin >= 20) {
                cT.o();
                if (l.a().b()) {
                    cE.gI().a(bs.f.j(), bs.g.j(), k.a, "0", "0", "0", x.b, LoadMap.u);
                    ah.k = true;
                    cR.f.n_();
                    if (ck.a == null || dr.b == null) {
                        cE.gI().g((byte)61);
                    }
                    timeLogin = 0;
                }
            }
            if (cT.ai % 100 == 0 && isAutoChoPetAn && cT.q()) {
                AUTO.actionTuChoPetAn();
            }
            if (cT.ai % 50 == 0 && cP.isAutoLPS && cT.q()) {
                cP.actionAutoLPS();
            }
            if (cT.ai % 5 == 0 && isAutoFocus && cT.q()) {
                AUTO.acctionAutoFocusFollow();
            }
            if (cT.ai % 50 == 0 && cT.q() && cT.p.d == idMap && isAutoKhu && cR.f.cF != 4 && !LoadMap.a()) {
                CLASSchonkhu.actionChonKhuDeUp();
            }
            if (cT.ai % 50 == 0 && cT.q() && cT.p.d == idMap && CLASSchonkhu.isKhuItNguoi && cR.f.cF != 4 && !LoadMap.a()) {
                CLASSchonkhu.actionKhuItNguoi();
            }
            if (cT.ai % 50 == 0 && cT.q() && selectKhu2 != 0 && cT.p.d == idMap && isAutoKhu2 && cR.f.cF != 4 && !LoadMap.a()) {
                cP.actionAutokhu2();
            }
            if (cT.ai % 50 == 0 && cT.q() && isAutoNgua && cR.f.ee == -1) {
                Ngua = AUTO.MenuNgua(saveNgua);
                cE.gI().e((short)Ngua);
            }
            if (cT.ai % 50 == 0 && cT.q() && saveKhuLuathieng == LoadMap.b() && saveMapLuathieng == cT.p.d && Player.o == 1 && isAutoDotLua && !LoadMap.a()) {
                AUTO.autoDotLua();
            }
        }
        catch (Exception var1) {
            dw.a("L\u1ed7i Update \u1ede Manager Thien");
        }
        ToolBuon.updateAuto();
    }

    public static void GetTabChoose(String object) {
        try {
            if (object.startsWith("B\u1ea1n b\u1ecb")) {
                AUTO.Logout();
            }
            if (object.equals("B\u1ea1n c\u00f3 mu\u1ed1n h\u1ed3i sinh t\u1ea1i ch\u1ed7 kh\u00f4ng ?") && isAutoHS) {
                dy.c();
            }
            if (object.endsWith("5 ng\u1ecdc?") && selectKhu2 == 2 && isAutoKhu2) {
                cE.gI().dialog_Server((short)0, (byte)42, (byte)1);
            }
            if (object.endsWith("5 ng\u1ecdc?") && selectKhu2 == 1 && isAutoKhu2) {
                isAutoKhu2 = false;
                CLASSchonkhu.isKhuItNguoi = true;
                cI.ThongBao((String)"H\u1ebft Ng\u1ecdc Ho\u1eb7c V\u00e9! T\u1ef1 \u0110\u1ed9ng Chuy\u1ec3n Qua Khu \u00cdt Ng\u01b0\u1eddi", (int)1);
            }
            if (aS.isPhoBan && aS.isFree && object.endsWith("Ng\u00e3 T\u01b0 T\u1eed Th\u1ea7n m\u1ed9t m\u00ecnh?")) {
                cE.gI().dialog_Server((short)0, (byte)5, (byte)1);
            }
            if (aS.isPhoBan && aS.isNgoc && object.endsWith("Ph\u00ed: 5 ng\u1ecdc")) {
                cE.gI().dialog_Server((short)0, (byte)5, (byte)1);
            }
            if (aS.isPhoBan && aS.isFreeNgoc && object.endsWith("Ng\u00e3 T\u01b0 T\u1eed Th\u1ea7n m\u1ed9t m\u00ecnh?")) {
                cE.gI().dialog_Server((short)0, (byte)5, (byte)1);
            }
            if (aS.isPhoBan && aS.isFreeNgoc && object.endsWith("Ph\u00ed: 5 ng\u1ecdc")) {
                cE.gI().dialog_Server((short)0, (byte)5, (byte)1);
            }
            if (aS.isPhoBan && aS.isFree && object.endsWith("Ph\u00ed: 5 ng\u1ecdc")) {
                aS.isFree = false;
                aS.isPhoBan = false;
                cT.g.a("TB Ph\u00f3 B\u1ea3n", "Th\u00f4ng b\u00e1o", "\n B\u1ea1n \u0111\u00e3 \u0111i h\u1ebft l\u01b0\u1ee3t ph\u00f3 b\u1ea3n free ho\u1eb7c h\u1ebft v\u00e9.\n => T\u1eaft Ph\u00f3 B\u1ea3n Free V\u00e0 Horae", (byte)1, true);
            }
        }
        catch (Exception var2) {
            var2.printStackTrace();
        }
    }

    public static void Logout() {
        if (cR.f != null) {
            cR.f.N();
        }
        l.a().c();
        cT.b.c();
        if (!isAutoLogin) {
            cT.a(df.ck);
            bv.c = false;
            cR.aP = false;
        }
    }

    private static int MenuNgua(int n) {
        try {
            for (int i = 0; i < Item.V.c(); ++i) {
                Item bw2 = (Item)Item.V.a(i);
                if (bw2 == null || bw2.itemName == null) continue;
                if (n == 0 && bw2.u == 4 && bw2.itemName.endsWith("Ng\u1ef1a tr\u1eafng")) {
                    return bw2.O;
                }
                if (n == 1 && bw2.u == 4 && bw2.itemName.endsWith("Ng\u1ef1a n\u00e2u")) {
                    return bw2.O;
                }
                if (n == 2 && bw2.u == 4 && bw2.itemName.endsWith("Ng\u1ef1a chi\u1ebfn gi\u00e1p")) {
                    return bw2.O;
                }
                if (n == 3 && bw2.u == 4 && bw2.itemName.endsWith("Ng\u1ef1a x\u00edch th\u1ed1")) {
                    return bw2.O;
                }
                if (n != 4 || bw2.u != 4 || !bw2.itemName.endsWith("Ng\u1ef1a \u0111en")) continue;
                return bw2.O;
            }
        }
        catch (Exception var31) {
            var31.printStackTrace();
        }
        return -1;
    }

    public static void autoDotLua() {
        if (cR.f != null && cR.i != null) {
            qA mainObject = null;
            for (int i = 0; i < cR.i.c(); ++i) {
                qA obj = (qA)cR.i.a(i);
                if (obj == null || obj.cu != 1 || !"L\u1eeda thi\u00eang".equals(obj.cB)) continue;
                mainObject = obj;
                break;
            }
            Item bwLuaThieng = null;
            Item bwBinhDau = null;
            for (int ix = 0; ix < Item.V.c(); ++ix) {
                Item item = (Item)Item.V.a(ix);
                if (item == null || item.itemName == null || item.K <= 0) continue;
                if ("L\u1eeda thi\u00eang".equals(item.itemName) && bwLuaThieng == null) {
                    bwLuaThieng = item;
                } else if ("B\u00ecnh d\u1ea7u".equals(item.itemName) && bwBinhDau == null) {
                    bwBinhDau = item;
                }
                if (bwLuaThieng != null && bwBinhDau != null) break;
            }
            if (mainObject == null && bwLuaThieng != null) {
                cE.gI().e((short)bwLuaThieng.O);
            } else if (mainObject != null && mainObject.by < 4 && bwBinhDau != null) {
                cE.gI().e((short)bwBinhDau.O);
            }
        }
    }

    public static void saveLuathieng() {
        saveMapLuathieng = cT.p.d;
        saveKhuLuathieng = LoadMap.b();
    }

    public static void ToaDo() {
        toadoX = cR.f.x;
        toadoY = cR.f.y;
        idMap = cT.p.d;
    }

    public static void Graphics(bx g) {
        try {
            int ty;
            int tx;
            int ix;
            int ty2;
            int tx2;
            qA mo;
            int py;
            int px;
            if (cT.p.d == idMap && (CLASSchonkhu.isKhuItNguoi || isAutoKhu || isAutoKhu2)) {
                g.a(0xFFFFFF);
                g.b(toadoX - 120, toadoY - 120, 240, 240);
            }
            if (ManagerAttack.isAutoFirePro && ManagerAttack.quaiThuong) {
                px = cR.f.x;
                py = cR.f.y;
                for (int i = 0; i < cR.i.c(); ++i) {
                    mo = (qA)cR.i.a(i);
                    if (mo == null || mo.cF == 4 || mo.cu != 1) continue;
                    tx2 = mo.x;
                    ty2 = mo.y;
                    g.a(65535);
                    g.a(px, py, tx2, ty2);
                    g.a(0xFFFF00);
                    g.c(tx2 - 4, ty2 - 4, 8, 8);
                    g.a(0);
                    g.b(tx2 - 4, ty2 - 4, 8, 8);
                }
            }
            if (ManagerAttack.isAutoFirePro && ManagerAttack.nhieuQuai) {
                px = cR.f.x;
                py = cR.f.y;
                for (ix = 0; ix < cR.i.c(); ++ix) {
                    mo = (qA)cR.i.a(ix);
                    for (int r = 0; r < ManagerAttack.nameMonters.c(); ++r) {
                        String namene = (String)ManagerAttack.nameMonters.a(r);
                        if (mo == null || !mo.cB.equals(namene) || "".equals(namene) || mo.cF == 4) continue;
                        int tx22 = mo.x;
                        int ty22 = mo.y;
                        g.a(65535);
                        g.a(px, py, tx22, ty22);
                        g.a(0xFFFF00);
                        g.c(tx22 - 4, ty22 - 4, 8, 8);
                        g.a(0);
                        g.b(tx22 - 4, ty22 - 4, 8, 8);
                    }
                }
            }
            if (ManagerAttack.isAutoFirePro && ManagerAttack.chiMot) {
                px = cR.f.x;
                py = cR.f.y;
                for (ix = 0; ix < cR.i.c(); ++ix) {
                    mo = (qA)cR.i.a(ix);
                    if (mo == null || !mo.cB.equals(ManagerAttack.nameChiMot) || "".equals(ManagerAttack.nameChiMot) || mo.cF == 4) continue;
                    tx2 = mo.x;
                    ty2 = mo.y;
                    g.a(65535);
                    g.a(px, py, tx2, ty2);
                    g.a(0xFFFF00);
                    g.c(tx2 - 4, ty2 - 4, 8, 8);
                    g.a(0);
                    g.b(tx2 - 4, ty2 - 4, 8, 8);
                }
            }
            if (isAutoFocus) {
                px = cR.f.x;
                py = cR.f.y;
                for (int ixx = 0; ixx < cR.i.c(); ++ixx) {
                    mo = (qA)cR.i.a(ixx);
                    if (mo == null || !mo.cB.equals(nameFocus) || "".equals(nameFocus) || mo.cF == 4) continue;
                    tx2 = mo.x;
                    ty2 = mo.y;
                    g.a(65535);
                    g.a(px, py, tx2, ty2);
                    g.a(0xFFFF00);
                    g.c(tx2 - 4, ty2 - 4, 8, 8);
                    g.a(0);
                    g.b(tx2 - 4, ty2 - 4, 8, 8);
                }
            }
            if (isLanggio && Map != null && Map.length < 200) {
                px = cR.f.x;
                py = cR.f.y;
                String[] targetNames = new String[]{"hi\u1ec7p s\u1ef9 x\u01b0\u01a1ng tr\u1eafng", "th\u1eb1n l\u1eb1n m\u1eadp", "th\u1ea7n ch\u1ebft", "r\u1eafn l\u01b0ng g\u00f9", "s\u00f3i \u0111\u00f4", "r\u1ed3ng b\u1ee5ng b\u1ef1", "X\u00e0 n\u1eef"};
                for (int ixxx = 0; ixxx < cR.i.c(); ++ixxx) {
                    qA mo2 = (qA)cR.i.a(ixxx);
                    if (mo2 == null || mo2.cB == null || mo2.cF == 4) continue;
                    for (String target : targetNames) {
                        if (!mo2.cB.equals(target)) continue;
                        tx = mo2.x;
                        ty = mo2.y;
                        g.a(65535);
                        g.a(px, py, tx, ty);
                        g.a(0xFFFF00);
                        g.c(tx - 4, ty - 4, 8, 8);
                        g.a(0);
                        g.b(tx - 4, ty - 4, 8, 8);
                    }
                }
            }
            if (isLanganhsang && Map != null && Map.length < 200) {
                px = cR.f.x;
                py = cR.f.y;
                String[] targetNames = new String[]{"hi\u1ec7p s\u1ef9 x\u01b0\u01a1ng tr\u1eafng", "th\u1eb1n l\u1eb1n m\u1eadp", "th\u1ea7n ch\u1ebft", "r\u1eafn l\u01b0ng g\u00f9", "thi\u1ebft ch\u00f9y h\u1ed9 v\u1ec7", "thi\u1ebft k\u00edch h\u1ed9 v\u1ec7", "X\u00e0 n\u1eef"};
                for (int ixxxx = 0; ixxxx < cR.i.c(); ++ixxxx) {
                    qA mo3 = (qA)cR.i.a(ixxxx);
                    if (mo3 == null || mo3.cB == null || mo3.cF == 4) continue;
                    for (String targetx : targetNames) {
                        if (!mo3.cB.equals(targetx)) continue;
                        tx = mo3.x;
                        ty = mo3.y;
                        g.a(65535);
                        g.a(px, py, tx, ty);
                        g.a(0xFFFF00);
                        g.c(tx - 4, ty - 4, 8, 8);
                        g.a(0);
                        g.b(tx - 4, ty - 4, 8, 8);
                    }
                }
            }
            if (isLangset && Map != null && Map.length < 200) {
                px = cR.f.x;
                py = cR.f.y;
                String[] targetNames = new String[]{"hi\u1ec7p s\u1ef9 x\u01b0\u01a1ng tr\u1eafng", "th\u1eb1n l\u1eb1n m\u1eadp", "s\u00f3i \u0111\u00f4", "r\u1ed3ng b\u1ee5ng b\u1ef1", "thi\u1ebft ch\u00f9y h\u1ed9 v\u1ec7", "thi\u1ebft k\u00edch h\u1ed9 v\u1ec7", "X\u00e0 n\u1eef"};
                for (int ixxxxx = 0; ixxxxx < cR.i.c(); ++ixxxxx) {
                    qA mo4 = (qA)cR.i.a(ixxxxx);
                    if (mo4 == null || mo4.cB == null || mo4.cF == 4) continue;
                    for (String targetxx : targetNames) {
                        if (!mo4.cB.equals(targetxx)) continue;
                        tx = mo4.x;
                        ty = mo4.y;
                        g.a(65535);
                        g.a(px, py, tx, ty);
                        g.a(0xFFFF00);
                        g.c(tx - 4, ty - 4, 8, 8);
                        g.a(0);
                        g.b(tx - 4, ty - 4, 8, 8);
                    }
                }
            }
            if (isLanglua && Map != null && Map.length < 200) {
                px = cR.f.x;
                py = cR.f.y;
                String[] targetNames = new String[]{"th\u1ea7n ch\u1ebft", "r\u1eafn l\u01b0ng g\u00f9", "s\u00f3i \u0111\u00f4", "r\u1ed3ng b\u1ee5ng b\u1ef1", "thi\u1ebft ch\u00f9y h\u1ed9 v\u1ec7", "thi\u1ebft k\u00edch h\u1ed9 v\u1ec7", "X\u00e0 n\u1eef"};
                for (int ixxxxxx = 0; ixxxxxx < cR.i.c(); ++ixxxxxx) {
                    qA mo5 = (qA)cR.i.a(ixxxxxx);
                    if (mo5 == null || mo5.cB == null || mo5.cF == 4) continue;
                    for (String targetxxx : targetNames) {
                        if (!mo5.cB.equals(targetxxx)) continue;
                        tx = mo5.x;
                        ty = mo5.y;
                        g.a(65535);
                        g.a(px, py, tx, ty);
                        g.a(0xFFFF00);
                        g.c(tx - 4, ty - 4, 8, 8);
                        g.a(0);
                        g.b(tx - 4, ty - 4, 8, 8);
                    }
                }
            }
            if (omnhagio && Map != null && Map.length < 200) {
                px = cR.f.x;
                py = cR.f.y;
                String[] targetNames = new String[]{"Nh\u00e0 gi\u00f3"};
                for (int ixxxxxxx = 0; ixxxxxxx < cR.i.c(); ++ixxxxxxx) {
                    qA mo6 = (qA)cR.i.a(ixxxxxxx);
                    if (mo6 == null || mo6.cB == null || mo6.cF == 4) continue;
                    for (String targetxxxx : targetNames) {
                        if (!mo6.cB.equals(targetxxxx)) continue;
                        tx = mo6.x;
                        ty = mo6.y;
                        g.a(65535);
                        g.a(px, py, tx, ty);
                        g.a(0xFFFF00);
                        g.c(tx - 4, ty - 4, 8, 8);
                        g.a(0);
                        g.b(tx - 4, ty - 4, 8, 8);
                    }
                }
            }
            if (omnhaanhsang && Map != null && Map.length < 200) {
                px = cR.f.x;
                py = cR.f.y;
                String[] targetNames = new String[]{"Nh\u00e0 \u00e1nh s\u00e1ng"};
                for (int ixxxxxxxx = 0; ixxxxxxxx < cR.i.c(); ++ixxxxxxxx) {
                    qA mo7 = (qA)cR.i.a(ixxxxxxxx);
                    if (mo7 == null || mo7.cB == null || mo7.cF == 4) continue;
                    for (String targetxxxxx : targetNames) {
                        if (!mo7.cB.equals(targetxxxxx)) continue;
                        tx = mo7.x;
                        ty = mo7.y;
                        g.a(65535);
                        g.a(px, py, tx, ty);
                        g.a(0xFFFF00);
                        g.c(tx - 4, ty - 4, 8, 8);
                        g.a(0);
                        g.b(tx - 4, ty - 4, 8, 8);
                    }
                }
            }
            if (omnhaset && Map != null && Map.length < 200) {
                px = cR.f.x;
                py = cR.f.y;
                String[] targetNames = new String[]{"Nh\u00e0 s\u00e9t"};
                for (int ixxxxxxxxx = 0; ixxxxxxxxx < cR.i.c(); ++ixxxxxxxxx) {
                    qA mo8 = (qA)cR.i.a(ixxxxxxxxx);
                    if (mo8 == null || mo8.cB == null || mo8.cF == 4) continue;
                    for (String targetxxxxxx : targetNames) {
                        if (!mo8.cB.equals(targetxxxxxx)) continue;
                        tx = mo8.x;
                        ty = mo8.y;
                        g.a(65535);
                        g.a(px, py, tx, ty);
                        g.a(0xFFFF00);
                        g.c(tx - 4, ty - 4, 8, 8);
                        g.a(0);
                        g.b(tx - 4, ty - 4, 8, 8);
                    }
                }
            }
            if (omnhalua && Map != null && Map.length < 200) {
                px = cR.f.x;
                py = cR.f.y;
                String[] targetNames = new String[]{"Nh\u00e0 l\u1eeda"};
                for (int ixxxxxxxxxx = 0; ixxxxxxxxxx < cR.i.c(); ++ixxxxxxxxxx) {
                    qA mo9 = (qA)cR.i.a(ixxxxxxxxxx);
                    if (mo9 == null || mo9.cB == null || mo9.cF == 4) continue;
                    for (String targetxxxxxxx : targetNames) {
                        if (!mo9.cB.equals(targetxxxxxxx)) continue;
                        tx = mo9.x;
                        ty = mo9.y;
                        g.a(65535);
                        g.a(px, py, tx, ty);
                        g.a(0xFFFF00);
                        g.c(tx - 4, ty - 4, 8, 8);
                        g.a(0);
                        g.b(tx - 4, ty - 4, 8, 8);
                    }
                }
            }
        }
        catch (Exception var12) {
            var12.printStackTrace();
        }
    }

    public static void Omnhalua() {
        try {
            if (!omnhalua || cR.i == null || cR.i.c() == 0) {
                return;
            }
            String[] priorityTarget = new String[]{"Nh\u00e0 l\u1eeda"};
            String[] secondaryTargets = new String[]{"Nh\u00e0 l\u1eeda"};
            Object mainObject = null;
            int minDistance = 9999;
            qA var6x = AUTO.findTarget(priorityTarget, minDistance);
            if (var6x == null) {
                var6x = AUTO.findTarget(secondaryTargets, minDistance);
            }
            if (var6x == null || var6x.cF == 4) {
                CLASSchonkhu.chonKhuChidinhomnhalua();
            }
            int distance = qA.c(cR.f.x, cR.f.y, var6x.x, var6x.y);
            if (cR.f.cF != 1 && distance > 100) {
                MapNe.goToCT(var6x.x, var6x.y, 200);
            }
            if (distance < 150) {
                Player.o_();
                cR.h = var6x;
                ManagerAttack.TanCongCT();
            }
        }
        catch (Exception var6) {
            var6.printStackTrace();
        }
    }

    public static void Omnhaset() {
        try {
            if (!omnhaset || cR.i == null || cR.i.c() == 0) {
                return;
            }
            String[] priorityTarget = new String[]{"Nh\u00e0 s\u00e9t"};
            String[] secondaryTargets = new String[]{"Nh\u00e0 s\u00e9t"};
            Object mainObject = null;
            int minDistance = 9999;
            qA var6x = AUTO.findTarget(priorityTarget, minDistance);
            if (var6x == null) {
                var6x = AUTO.findTarget(secondaryTargets, minDistance);
            }
            if (var6x == null || var6x.cF == 4) {
                CLASSchonkhu.chonKhuChidinhomnhaset();
            }
            int distance = qA.c(cR.f.x, cR.f.y, var6x.x, var6x.y);
            if (cR.f.cF != 1 && distance > 100) {
                MapNe.goToCT(var6x.x, var6x.y, 200);
            }
            if (distance < 150) {
                Player.o_();
                cR.h = var6x;
                ManagerAttack.TanCongCT();
            }
        }
        catch (Exception var6) {
            var6.printStackTrace();
        }
    }

    public static void Omnhaanhsang() {
        try {
            if (!omnhaanhsang || cR.i == null || cR.i.c() == 0) {
                return;
            }
            String[] priorityTarget = new String[]{"Nh\u00e0 \u00e1nh s\u00e1ng"};
            String[] secondaryTargets = new String[]{"Nh\u00e0 \u00e1nh s\u00e1ng"};
            Object mainObject = null;
            int minDistance = 9999;
            qA var6x = AUTO.findTarget(priorityTarget, minDistance);
            if (var6x == null) {
                var6x = AUTO.findTarget(secondaryTargets, minDistance);
            }
            if (var6x == null || var6x.cF == 4) {
                CLASSchonkhu.chonKhuChidinhomnhaanhsang();
            }
            int distance = qA.c(cR.f.x, cR.f.y, var6x.x, var6x.y);
            if (cR.f.cF != 1 && distance > 100) {
                MapNe.goToCT(var6x.x, var6x.y, 200);
            }
            if (distance < 150) {
                Player.o_();
                cR.h = var6x;
                ManagerAttack.TanCongCT();
            }
        }
        catch (Exception var6) {
            var6.printStackTrace();
        }
    }

    public static void Omnhagio() {
        try {
            if (!omnhagio || cR.i == null || cR.i.c() == 0) {
                return;
            }
            String[] priorityTarget = new String[]{"Nh\u00e0 gi\u00f3"};
            String[] secondaryTargets = new String[]{"Nh\u00e0 gi\u00f3"};
            Object mainObject = null;
            int minDistance = 9999;
            qA var6x = AUTO.findTarget(priorityTarget, minDistance);
            if (var6x == null) {
                var6x = AUTO.findTarget(secondaryTargets, minDistance);
            }
            if (var6x == null || var6x.cF == 4) {
                CLASSchonkhu.chonKhuchidinhomnhagio();
            }
            int distance = qA.c(cR.f.x, cR.f.y, var6x.x, var6x.y);
            if (cR.f.cF != 1 && distance > 100) {
                MapNe.goToCT(var6x.x, var6x.y, 200);
            }
            if (distance < 150) {
                Player.o_();
                cR.h = var6x;
                ManagerAttack.TanCongCT();
            }
        }
        catch (Exception var6) {
            var6.printStackTrace();
        }
    }

    public static void Langlua() {
        try {
            if (!isLanglua || cR.i == null || cR.i.c() == 0) {
                return;
            }
            String[] priorityTarget = new String[]{"X\u00e0 n\u1eef"};
            String[] secondaryTargets = new String[]{"th\u1ea7n ch\u1ebft", "r\u1eafn l\u01b0ng g\u00f9", "s\u00f3i \u0111\u00f4", "r\u1ed3ng b\u1ee5ng b\u1ef1", "thi\u1ebft ch\u00f9y h\u1ed9 v\u1ec7", "thi\u1ebft k\u00edch h\u1ed9 v\u1ec7"};
            Object mainObject = null;
            int minDistance = 9999;
            qA var6x = AUTO.findTarget(priorityTarget, minDistance);
            if (var6x == null) {
                var6x = AUTO.findTarget(secondaryTargets, minDistance);
            }
            if (var6x == null || var6x.cF == 4) {
                return;
            }
            int distance = qA.c(cR.f.x, cR.f.y, var6x.x, var6x.y);
            if (cR.f.cF != 1 && distance > 100) {
                MapNe.goToCT(var6x.x, var6x.y, 200);
                cI.ThongBao((String)("\u0110\u1ed5i M\u1ee5c Ti\u00eau: " + var6x.cB), (int)2);
            }
            if (distance < 150) {
                Player.o_();
                cR.h = var6x;
                ManagerAttack.TanCongCT();
            }
        }
        catch (Exception var6) {
            var6.printStackTrace();
        }
    }

    public static void Langset() {
        try {
            if (!isLangset || cR.i == null || cR.i.c() == 0) {
                return;
            }
            String[] priorityTarget = new String[]{"X\u00e0 n\u1eef"};
            String[] secondaryTargets = new String[]{"hi\u1ec7p s\u1ef9 x\u01b0\u01a1ng tr\u1eafng", "th\u1eb1n l\u1eb1n m\u1eadp", "s\u00f3i \u0111\u00f4", "r\u1ed3ng b\u1ee5ng b\u1ef1", "thi\u1ebft ch\u00f9y h\u1ed9 v\u1ec7", "thi\u1ebft k\u00edch h\u1ed9 v\u1ec7"};
            Object mainObject = null;
            int minDistance = 9999;
            qA var6x = AUTO.findTarget(priorityTarget, minDistance);
            if (var6x == null) {
                var6x = AUTO.findTarget(secondaryTargets, minDistance);
            }
            if (var6x == null || var6x.cF == 4) {
                return;
            }
            int distance = qA.c(cR.f.x, cR.f.y, var6x.x, var6x.y);
            if (cR.f.cF != 1 && distance > 100) {
                MapNe.goToCT(var6x.x, var6x.y, 200);
                cI.ThongBao((String)("\u0110\u1ed5i M\u1ee5c Ti\u00eau: " + var6x.cB), (int)2);
            }
            if (distance < 150) {
                Player.o_();
                cR.h = var6x;
                ManagerAttack.TanCongCT();
            }
        }
        catch (Exception var6) {
            var6.printStackTrace();
        }
    }

    public static void Langanhsang() {
        try {
            if (!isLanganhsang || cR.i == null || cR.i.c() == 0) {
                return;
            }
            String[] priorityTarget = new String[]{"X\u00e0 n\u1eef"};
            String[] secondaryTargets = new String[]{"hi\u1ec7p s\u1ef9 x\u01b0\u01a1ng tr\u1eafng", "th\u1eb1n l\u1eb1n m\u1eadp", "th\u1ea7n ch\u1ebft", "r\u1eafn l\u01b0ng g\u00f9", "thi\u1ebft ch\u00f9y h\u1ed9 v\u1ec7", "thi\u1ebft k\u00edch h\u1ed9 v\u1ec7"};
            Object mainObject = null;
            int minDistance = 9999;
            qA var6x = AUTO.findTarget(priorityTarget, minDistance);
            if (var6x == null) {
                var6x = AUTO.findTarget(secondaryTargets, minDistance);
            }
            if (var6x == null || var6x.cF == 4) {
                return;
            }
            int distance = qA.c(cR.f.x, cR.f.y, var6x.x, var6x.y);
            if (cR.f.cF != 1 && distance > 100) {
                MapNe.goToCT(var6x.x, var6x.y, 200);
                cI.ThongBao((String)("\u0110\u1ed5i M\u1ee5c Ti\u00eau: " + var6x.cB), (int)2);
            }
            if (distance < 150) {
                Player.o_();
                cR.h = var6x;
                ManagerAttack.TanCongCT();
            }
        }
        catch (Exception var6) {
            var6.printStackTrace();
        }
    }

    public static void Langgio() {
        try {
            if (!isLanggio || cR.i == null || cR.i.c() == 0) {
                return;
            }
            String[] priorityTarget = new String[]{"X\u00e0 n\u1eef"};
            String[] secondaryTargets = new String[]{"hi\u1ec7p s\u1ef9 x\u01b0\u01a1ng tr\u1eafng", "th\u1eb1n l\u1eb1n m\u1eadp", "th\u1ea7n ch\u1ebft", "r\u1eafn l\u01b0ng g\u00f9", "s\u00f3i \u0111\u00f4", "r\u1ed3ng b\u1ee5ng b\u1ef1"};
            Object mainObject = null;
            int minDistance = 9999;
            qA var6x = AUTO.findTarget(priorityTarget, minDistance);
            if (var6x == null) {
                var6x = AUTO.findTarget(secondaryTargets, minDistance);
            }
            if (var6x == null || var6x.cF == 4) {
                return;
            }
            int distance = qA.c(cR.f.x, cR.f.y, var6x.x, var6x.y);
            if (cR.f.cF != 1 && distance > 100) {
                MapNe.goToCT(var6x.x, var6x.y, 200);
                cI.ThongBao((String)("\u0110\u1ed5i M\u1ee5c Ti\u00eau: " + var6x.cB), (int)2);
            }
            if (distance < 150) {
                Player.o_();
                cR.h = var6x;
                ManagerAttack.TanCongCT();
            }
        }
        catch (Exception var6) {
            var6.printStackTrace();
        }
    }

    private static qA findTarget(String[] targetList, int currentMinDistance) {
        qA closestTarget = null;
        int minDistance = currentMinDistance;
        block0: for (int i = 0; i < cR.i.c(); ++i) {
            qA obj = (qA)cR.i.a(i);
            if (!AUTO.isValidTarget(obj)) continue;
            for (String targetName : targetList) {
                if (!targetName.equals(obj.cB)) continue;
                int distance = qA.c(cR.f.x, cR.f.y, obj.x, obj.y);
                if (distance >= minDistance) continue block0;
                minDistance = distance;
                closestTarget = obj;
                continue block0;
            }
        }
        return closestTarget;
    }

    private static boolean isValidTarget(qA obj) {
        return obj != null && obj.cB != null && obj.cF != 4;
    }

    public static void acctionAutoFocusFollow() {
        try {
            if (!isAutoFocus || cR.i == null || cR.i.c() == 0 || nameFocus == null || nameFocus.length() == 0) {
                return;
            }
            if (isFocusListNr) {
                AUTO.updateNameFocusFromList();
            }
            int n = Integer.MAX_VALUE;
            qA mainObject = null;
            for (int i = 0; i < cR.i.c(); ++i) {
                int n2;
                qA mainObject2 = (qA)cR.i.a(i);
                if (mainObject2 == null || mainObject2.cB == null || mainObject2.cF == 4 || "".equals(nameFocus) || !mainObject2.cB.equals(nameFocus) || (n2 = qA.c(cR.f.x, cR.f.y, mainObject2.x, mainObject2.y)) >= n) continue;
                n = n2;
                mainObject = mainObject2;
            }
            if (mainObject == null || mainObject.cF == 4) {
                return;
            }
            if (cR.f.cF != 1 && n > 150) {
                Player.o_();
                cR.f.bf = cR.f.x;
                cR.f.bg = cR.f.y;
                Map = MapNe.findPath(mainObject.x / LoadMap.l, mainObject.y / LoadMap.l, cR.f.x / LoadMap.l, cR.f.y / LoadMap.l, 200);
                if (Map != null && Map.length > 200) {
                    Map = null;
                }
                cR.f.cN = Map;
                cR.f.cI = 0;
                Player.O = mainObject.x;
                Player.P = mainObject.y;
                Player.Q = 9;
                return;
            }
            if (n < 150) {
                if (cR.h != mainObject) {
                    cR.h = mainObject;
                }
                if (cR.f.cF == 0) {
                    if (isAttackBoss) {
                        ManagerAttack.Attack();
                    }
                    if (isAttackNPC) {
                        ManagerAttack.AttackNPC();
                    }
                }
            }
        }
        catch (Exception var51) {
            var51.printStackTrace();
        }
    }

    public static void updateNameFocusFromList() {
        if (isFocusListNr && listName != null && listName.length != 0) {
            for (int i = 0; i < cR.i.c(); ++i) {
                qA mainObject = (qA)cR.i.a(i);
                if (mainObject == null || mainObject.cB == null) continue;
                for (String name : listName) {
                    if (!mainObject.cB.equals(name)) continue;
                    nameFocus = name;
                    return;
                }
            }
        }
    }

    public static void GetTabOk(String string) {
        try {
            if (string.endsWith("s\u01b0\u01a1ng")) {
                cP.isAutoLPS = false;
                cI.ThongBao((String)"B\u1ea1n \u0110\u00e3 H\u1ebft V\u00e9 V\u00e0o L\u00e0ng Ph\u1ee7 S\u01b0\u01a1ng", (int)1);
            }
            if (string.startsWith("Ch\u1ee9c")) {
                dy.c();
            }
            if (string.equals("B\u1ea1n \u0111ang \u1edf khu v\u1ef1c n\u00e0y")) {
                dy.c();
            }
            if (string.equals("Kh\u00f4ng \u0111\u1ee7 v\u00e0ng h\u1ed3i sinh") && isHSVang) {
                isHSVang = false;
                cI.ThongBao((String)"Kh\u00f4ng Th\u1ec3 H\u1ed3i Sinh B\u1eb1ng V\u00e0ng! T\u1ef1 \u0110\u1ed9ng H\u1ed3i Sinh B\u1eb1ng V\u00e0ng \u0110\u00e3 T\u1eaft", (int)1);
            }
            if (string.equals("Kh\u00f4ng \u0111\u1ee7 ng\u1ecdc h\u1ed3i sinh") && isHSNgoc) {
                isHSNgoc = false;
                cI.ThongBao((String)"Kh\u00f4ng Th\u1ec3 H\u1ed3i Sinh B\u1eb1ng Ng\u1ecdc! T\u1ef1 \u0110\u1ed9ng H\u1ed3i Sinh B\u1eb1ng Ng\u1ecdc \u0110\u00e3 T\u1eaft", (int)1);
            }
        }
        catch (Exception var2) {
            var2.printStackTrace();
        }
    }

    public static void GetTabSend(String string) {
        try {
            MKR = string.equals("M\u1eadt kh\u1ea9u r\u01b0\u01a1ng");
        }
        catch (Exception var2) {
            var2.printStackTrace();
        }
    }

    public static void thongBaoSuDungAuto(String s2) {
        cI.ThongBao((String)s2, (int)2);
    }

    public static void ThongBao(String info) {
        cI.ThongBao((String)info, (int)1);
    }

    private static void actionTuChoPetAn() {
        ah.i = (ea)Item.U.a("5");
        if (ah.i == null) {
            cI.ThongBao((String)"Ch\u01b0a Trang B\u1ecb Pet", (int)2);
            isAutoChoPetAn = false;
        } else {
            if (ah.i != null) {
                cT.a((ea)((Item)Item.U.a("5")), (byte)0);
                cT.s = null;
            }
            if (ah.i.ar >= 280) {
                cI.ThongBao((String)"Pet \u0110\u00e3 No", (int)2);
            } else {
                if (ah.i.ar < 250) {
                    ea ea2 = ah.i;
                    Item bw2 = null;
                    for (int i = 0; i < Item.V.c(); ++i) {
                        Item bw3 = (Item)Item.V.a(i);
                        if (!(bw3.u == 3 && bw3.itemName.indexOf("+") == -1 && bw3.itemName.indexOf("M\u1ec1 \u0111ay") == -1 && (bw3.color <= 2 || bw3.color == 3 && bw3.B == 1 && isDoTimKhoa || bw3.color == 3 && bw3.B == 0 && isDoTimKhongKhoa || bw3.color == 3 && isDoTimKhoaVaKhongKhoa))) continue;
                        bw2 = bw3;
                        break;
                    }
                    if (bw2 != null) {
                        cE.gI().a((short)ea2.O, (short)bw2.O, (byte)bw2.u, (byte)1);
                        cI.ThongBao((String)("\u0110\u00e3 Cho Pet \u0102n Trang B\u1ecb " + bw2.itemName), (int)1);
                    }
                }
                if (ah.i.ar != -1) {
                    diemchoan = ah.i.ar;
                }
            }
        }
    }

    public static void AutoBuffMacDinh() {
        if (Player.mCurentLvSkill != null && ah.f != null && ah.b != 0) {
            for (int i = 0; i < ah.b; ++i) {
                if (Player.mCurentLvSkill[ah.f[i][0]] <= 0) continue;
                ah.f[i][1] = 1;
                Player.p = 1;
            }
        }
        if (Player.q == null || Player.q.a != 3 || Player.q.b != 0 || Player.q.c != 0) {
            Player.q = new be(3, 0, 0);
        }
        if (!Player.l) {
            ah.e[0] = 90;
            ah.e[1] = 50;
            Player.l = true;
        }
        co.b();
    }

    public static String getnameFocus() {
        try {
            if (cR.h != null) {
                return "(" + cR.h.cB + ")";
            }
        }
        catch (Exception var1) {
            var1.printStackTrace();
        }
        return "(Kh\u00f4ng C\u00f3)";
    }

    public static void ToolUpdate_IngameScreen() {
        try {
            if (cT.aj - timeUpdate < 100L) {
                return;
            }
            timeUpdate = cT.aj;
            if (!l.a().b() && l.a().a == null && cT.q()) {
                AUTO.Logout();
            }
            if (isAutoFarm && cT.q() && !LoadMap.a() && cT.aj - TimeAutoFarm > 1000L) {
                if (cR.f.cF != 0 && Player.o != 1) {
                    TimeFarm = 0;
                } else if (cR.f.cF == 0) {
                    if (TimeFarm < 5) {
                        ++TimeFarm;
                    }
                    switch (TimeFarm) {
                        default: {
                            break;
                        }
                        case 4: {
                            ManagerAttack.Attack();
                            break;
                        }
                        case 5: {
                            ManagerAttack.Attack();
                        }
                    }
                }
                TimeAutoFarm = cT.aj;
            }
            if (isAutoHS && cR.f.cF == 4 && cT.aj - timeHS > 1000L) {
                timeHS = cT.aj;
                AUTO.AutoHoiSinh();
            }
            if (isAutoHpMp && cR.f.cF != 4 && cT.aj - timeUseHpMp > 300L) {
                AUTO.autoHpMp();
                timeUseHpMp = cT.aj;
            }
        }
        catch (Exception var1) {
            dw.a("L\u1ed7i Manager Tool Update In Game Screen");
        }
    }

    public static void AutoHoiSinh() {
        if (cR.f != null && cR.f.cF == 4) {
            if (isHSVang || isHSVatPham || isHSNgoc) {
                cE.gI().b((byte)1);
            } else if (isHSVeLang) {
                cE.gI().b((byte)0);
                cI.ThongBao((String)"\u0110\u00e3 T\u1ef1 \u0110\u1ed9ng V\u1ec1 L\u00e0ng", (int)1);
            }
        }
    }

    public static void actioneHoiSinh(int id, int type) {
        try {
            if (cR.f == null || cR.f.cF != 4 || !isAutoHS) {
                return;
            }
            if (type == 8) {
                if (isHSVang) {
                    cE.gI().dialog_Server((short)id, (byte)type, (byte)1);
                    cI.ThongBao((String)"\u0110\u00e3 H\u1ed3i Sinh B\u1eb1ng V\u00e0ng", (int)1);
                    return;
                }
                if (!isHSVang && isHSVatPham) {
                    isHSVatPham = false;
                    cI.ThongBao((String)"Kh\u00f4ng Th\u1ec3 H\u1ed3i Sinh B\u1eb1ng V\u1eadt Ph\u1ea9m! T\u1ef1 \u0110\u1ed9ng H\u1ed3i Sinh B\u1eb1ng V\u1eadt Ph\u1ea9m \u0110\u00e3 T\u1eaft", (int)1);
                }
                if (!isHSVang && isHSNgoc) {
                    isHSNgoc = false;
                    cI.ThongBao((String)"Kh\u00f4ng Th\u1ec3 H\u1ed3i Sinh B\u1eb1ng V\u1eadt Ph\u1ea9m! T\u1ef1 \u0110\u1ed9ng H\u1ed3i Sinh B\u1eb1ng V\u1eadt Ph\u1ea9m \u0110\u00e3 T\u1eaft", (int)1);
                }
                return;
            }
            if (type == 9) {
                if (isHSVatPham && Item.V != null) {
                    boolean itemhs = false;
                    for (int i = 0; i < Item.V.c(); ++i) {
                        Item item = (Item)Item.V.a(i);
                        if (item == null || item.u != 4 || item.O != 61 || item.K <= 0) continue;
                        itemhs = true;
                        break;
                    }
                    if (itemhs) {
                        cE.gI().b((short)-51, (byte)0, (byte)0);
                        cI.ThongBao((String)"\u0110\u00e3 H\u1ed3i Sinh B\u1eb1ng V\u1eadt Ph\u1ea9m", (int)1);
                    } else {
                        isHSVatPham = false;
                        cI.ThongBao((String)"Kh\u00f4ng Th\u1ec3 H\u1ed3i Sinh B\u1eb1ng V\u1eadt Ph\u1ea9m! T\u1ef1 \u0110\u1ed9ng H\u1ed3i Sinh B\u1eb1ng V\u1eadt Ph\u1ea9m \u0110\u00e3 T\u1eaft", (int)1);
                    }
                }
                if (isHSNgoc) {
                    cE.gI().b((short)-51, (byte)0, (byte)1);
                    cI.ThongBao((String)"\u0110\u00e3 H\u1ed3i Sinh B\u1eb1ng Ng\u1ecdc", (int)1);
                }
                if (!isHSVatPham && isHSVang) {
                    isHSVang = false;
                    cI.ThongBao((String)"Kh\u00f4ng Th\u1ec3 H\u1ed3i Sinh B\u1eb1ng V\u00e0ng! T\u1ef1 \u0110\u1ed9ng H\u1ed3i Sinh B\u1eb1ng V\u00e0ng \u0110\u00e3 T\u1eaft", (int)1);
                }
            }
        }
        catch (Exception var51) {
            dw.a("C\u00f3 l\u1ed7i x\u1ea3y ra khi H\u1ed3i Sinh");
        }
    }

    public static void autoHpMp() {
        if (cR.f != null && Item.V != null && Item.V.c() != 0) {
            int ptHp = cR.f.maxHp > 0 ? cR.f.hp * 100 / cR.f.maxHp : 0;
            int ptMp = cR.f.maxMp > 0 ? cR.f.mp * 100 / cR.f.maxMp : 0;
            int idHp = -1;
            int idMp = -1;
            int slotHp = -1;
            int slotMp = -1;
            if (ptMp <= ratioMp || ptHp <= ratioHp) {
                for (int i = 0; i < Item.V.c(); ++i) {
                    Item item = (Item)Item.V.a(i);
                    if (item == null || item.u != 4 || cR.f.cF == 4) continue;
                    if (!(item.O != 0 && item.O != 1 && item.O != 2 && item.O != 25 || idHp != -1 && item.O >= idHp)) {
                        idHp = item.O;
                        slotHp = item.L;
                    }
                    if (item.O != 3 && item.O != 4 && item.O != 5 || idMp != -1 && item.O >= idMp) continue;
                    idMp = item.O;
                    slotMp = item.L;
                }
                if (ptHp <= ratioHp && idHp > -1 && slotHp >= 0 && slotHp < Player.timeDelayPotion.length && Player.timeDelayPotion[slotHp] != null && Player.timeDelayPotion[slotHp].value <= 0) {
                    AUTO.useItem(idHp);
                    Player.timeDelayPotion[slotHp].value = 2000;
                    Player.timeDelayPotion[slotHp].limit = 2000;
                    Player.timeDelayPotion[slotHp].timebegin = dw.a();
                }
                if (ptMp <= ratioMp && idMp > -1 && slotMp >= 0 && slotMp < Player.timeDelayPotion.length && Player.timeDelayPotion[slotMp] != null && Player.timeDelayPotion[slotMp].value <= 0) {
                    AUTO.useItem(idMp);
                    Player.timeDelayPotion[slotMp].value = 2000;
                    Player.timeDelayPotion[slotMp].limit = 2000;
                    Player.timeDelayPotion[slotMp].timebegin = dw.a();
                }
            }
        }
    }

    public static void useItem(int id) {
        cE.gI().e((short)id);
    }

    public static long getElapsedTimeInSeconds() {
        return timeStart < 0L ? 0L : (cT.aj - timeStart) / 1000L;
    }

    public static String getTime() {
        long t = System.currentTimeMillis() + 25200000L;
        int secOfDay = (int)(t / 1000L % 86400L);
        int h = secOfDay / 3600;
        int m = secOfDay % 3600 / 60;
        int s2 = secOfDay % 60;
        int days = (int)(t / 86400000L);
        int dow = (days + 4) % 7;
        String[] thu = new String[]{"CN", "T.2", "T.3", "T.4", "T.5", "T.6", "T.7"};
        int y2 = 1970;
        while (true) {
            int d;
            boolean leap = y2 % 4 == 0 && (y2 % 100 != 0 || y2 % 400 == 0);
            int n = d = leap ? 366 : 365;
            if (days < d) {
                int[] mdays = new int[]{31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
                if (leap) {
                    mdays[1] = 29;
                }
                int mo = 0;
                while (days >= mdays[mo]) {
                    days -= mdays[mo++];
                }
                int dx2 = days + 1;
                return "[" + thu[dow] + " " + dx2 + "/" + (mo + 1) + "/" + y2 + " " + (h < 10 ? "0" : "") + h + ":" + (m < 10 ? "0" : "") + m + ":" + (s2 < 10 ? "0" : "") + s2 + "]";
            }
            days -= d;
            ++y2;
        }
    }

    static {
        timeUpdate = 0L;
        isAutoHpMp = true;
        isAutoHS = true;
        isHSVeLang = true;
        isHSVang = true;
        isHSVatPham = true;
        isHSNgoc = false;
        ratioHp = 70;
        ratioMp = 50;
        timeUseHpMp = 0L;
        timeStart = -29L;
        isBeginAction = 0;
        isAutoLogin = false;
        isAutoFarm = false;
        isAutoNgua = true;
        saveNgua = 0;
        isAutoDotLua = false;
        Khu = 1;
        KhuCT = 1;
        nameFocus = "";
        listNameFocus = new String[]{"B\u1ecd c\u1ea1p ch\u00faa", "Qu\u1ef7 m\u1ed9t m\u1eaft", "X\u00e0 n\u1eef", "D\u00ea V\u00e0ng", "D\u00ea B\u1ea1c", "Qu\u1ef7 \u0111\u1ea7u b\u00f2", "K\u1ef5 s\u0129 \u0111\u1ecba ng\u1ee5c", "Nh\u1ec7n ch\u00faa", "Giant Skeleton"};
        radarTick = 0;
        isLanggio = false;
        isLanganhsang = false;
        isLangset = false;
        isLanglua = false;
        iMecung = false;
        omnhagio = false;
        omnhaanhsang = false;
        omnhaset = false;
        omnhalua = false;
    }
}
