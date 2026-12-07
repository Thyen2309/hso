/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.AUTO;
import a.Cu;
import a.LoadMap;
import a.LvSkill;
import a.MainListSkill;
import a.MainTemplateItem;
import a.MapNe;
import a.Object_Effect_Skill;
import a.Player;
import a.Skill;
import a.ak;
import a.ao;
import a.cE;
import a.cI;
import a.cR;
import a.dw;
import a.mVector;
import a.qA;

public class ManagerAttack {
    public static boolean isAutoFirePro = false;
    public static mVector listSkill = new mVector("List Skill");
    public static mVector nameMonters = new mVector("List name monter");
    public static boolean quaiThuong = true;
    public static boolean nhieuQuai = false;
    public static boolean chiMot = false;
    public static String nameChiMot = "No name";
    public static boolean isStart = false;
    public static final String CSDL_NAME_MONTERS = "NAME_MONTERS";

    public static void update() {
        try {
            if (!isStart) {
                isStart = true;
            }
            ManagerAttack.AutoFire();
        }
        catch (Exception var1) {
            cI.ThongBao((String)"L\u1ed7i \u1ede Manager T\u1ea5n C\u00f4ng", (int)0);
        }
    }

    public static void Setup() {
        try {
            if (nameMonters == null) {
                nameMonters = new mVector();
            }
        }
        catch (Exception var1) {
            dw.a("L\u1ed7i Setup Qu\u00e1i Trong Danh S\u00e1ch");
        }
    }

    public static void GetSkill() {
        for (int i = 0; i < 21; ++i) {
            if (Player.mCurentLvSkill[i] <= 0) continue;
            listSkill.add(i);
        }
    }

    public static void ThemQuai(String name) {
        if (!nameMonters.b(name)) {
            cI.ThongBao((String)"\u0110\u00e3 Th\u00eam T\u00ean Qu\u00e1i V\u00e0o Danh S\u00e1ch", (int)0);
            nameMonters.add(name);
        } else {
            cI.ThongBao((String)"Qu\u00e1i \u0110\u00e3 C\u00f3 Trong Danh S\u00e1ch", (int)0);
        }
    }

    public static void AutoFire() {
        if (isAutoFirePro) {
            if (listSkill.c() == 0) {
                ManagerAttack.GetSkill();
            }
            for (int i = 0; i < listSkill.c(); ++i) {
                int index = (Integer)listSkill.a(i);
                Skill skill = MainListSkill.getSkillFormId(index);
                int var10001 = Player.mCurentLvSkill[index] + Player.mPlusLvSkill[index];
                LvSkill lvSkill = MainListSkill.getSkillFormId((int)index).mLvSkill[var10001 - 1];
                if (lvSkill.mpLost > cR.f.mp || Player.timeDelaySkill[index].value > 0 || skill.mLvSkill[Player.mCurentLvSkill[index] + Player.mPlusLvSkill[index] - 1].nTarget <= 0) continue;
                mVector mVector3 = new mVector("Monter attack focus by user");
                for (int j = 0; j < cR.i.c(); ++j) {
                    Object_Effect_Skill o;
                    qA mainObject2 = (qA)cR.i.a(j);
                    if (qA.c(cR.f.x, cR.f.y, mainObject2.x, mainObject2.y) > 160 || mainObject2.hp <= 0 || mainObject2.cF == 4) continue;
                    if (quaiThuong && mainObject2.cu == 1) {
                        o = new Object_Effect_Skill((short)mainObject2.ct, mainObject2.cu);
                        mVector3.add(o);
                    }
                    if (nhieuQuai) {
                        for (int r = 0; r < nameMonters.c(); ++r) {
                            String name = (String)nameMonters.a(r);
                            if (!name.equals(mainObject2.cB)) continue;
                            Object_Effect_Skill o2 = new Object_Effect_Skill((short)mainObject2.ct, mainObject2.cu);
                            mVector3.add(o2);
                            break;
                        }
                    }
                    if (chiMot && nameChiMot.equals(mainObject2.cB)) {
                        o = new Object_Effect_Skill((short)mainObject2.ct, mainObject2.cu);
                        mVector3.add(o);
                    }
                    if (mVector3.c() < skill.mLvSkill[Player.mCurentLvSkill[index] + Player.mPlusLvSkill[index] - 1].nTarget || cR.f.mp < lvSkill.mpLost) continue;
                    cE.gI().fire_monster(mVector3, (byte)index);
                    Player.timeDelaySkill[index].value = lvSkill.getdelay();
                    Player.timeDelaySkill[index].limit = lvSkill.getdelay();
                    Player.timeDelaySkill[index].timebegin = dw.a();
                    if (lvSkill.mpLost > 0) {
                        cR.f.mp -= lvSkill.mpLost;
                    }
                    if ((skill = MainListSkill.getSkillFormId(index)) != null && skill.e == 0) {
                        Player.timeDelaySkill[index].isSkillAttack = true;
                    }
                    return;
                }
                if (mVector3.c() <= 0) continue;
                cE.gI().fire_monster(mVector3, (byte)index);
                Player.timeDelaySkill[index].value = lvSkill.getdelay();
                Player.timeDelaySkill[index].limit = lvSkill.getdelay();
                Player.timeDelaySkill[index].timebegin = dw.a();
                if (lvSkill.mpLost > 0) {
                    cR.f.mp -= lvSkill.mpLost;
                }
                if ((skill = MainListSkill.getSkillFormId(index)) != null && skill.e == 0) {
                    Player.timeDelaySkill[index].isSkillAttack = true;
                }
                return;
            }
        }
    }

    public static void KiemTraTruocTanCong(int khu) {
        if (khu != LoadMap.b() || cR.f.cF == 1 || ak.e(AUTO.toadoX - cR.f.x) <= 150 && ak.e(AUTO.toadoY - cR.f.y) <= 150) {
            if (cR.f.cF == 0 && !isAutoFirePro) {
                ManagerAttack.Attack();
            }
        } else {
            Player.o_();
            cR.f.bf = cR.f.x;
            cR.f.bg = cR.f.y;
            AUTO.Map = MapNe.findPath(AUTO.toadoX / LoadMap.l, AUTO.toadoY / LoadMap.l, cR.f.x / LoadMap.l, cR.f.y / LoadMap.l, 200);
            if (AUTO.Map != null && AUTO.Map.length > 200) {
                AUTO.Map = null;
            }
            cR.f.cN = AUTO.Map;
            cR.f.cI = 0;
            Player.O = AUTO.toadoX;
            Player.P = AUTO.toadoY;
            Player.Q = 9;
        }
    }

    public static void Attack() {
        try {
            if (LoadMap.a() || cR.f.cF != 0 || cR.h == null || cR.h.cF == 4 || cR.h.cx == 2) {
                return;
            }
            if (cR.h.cu == 1 && Player.o != 1) {
                cR.f.v();
            } else if (cR.h.cu != 1) {
                if (Player.X) {
                    cR.f.q();
                } else {
                    Player.X = true;
                }
            }
        }
        catch (Exception var1) {
            dw.a("L\u1ed7i \u1ede T\u1ea5n C\u00f4ng");
        }
    }

    public static void AttackNPC() {
        if (cR.h != null && cR.h.cF != 4 && cR.h.cx != 2) {
            if ((cR.h.cu == 2 || cR.h.cu == 0) && cR.h.cv == -1) {
                return;
            }
            if (!Player.X) {
                cR.f.v();
            }
            for (int i = 0; i < Player.w[0].length; ++i) {
                Cu cooldown;
                ao keyskill = Player.w[Player.d][i];
                if (keyskill.b != 0 || keyskill.b == ao.f || !MainTemplateItem.d || (cooldown = Player.timeDelaySkill[keyskill.a]) == null || cooldown.value > 0 || cooldown.limit < 0) continue;
                cR.f.m(i, false);
            }
        }
    }

    public static void TanCongCT() {
        if (cR.h != null && cR.h.cF != 4 && cR.h.cx != 2) {
            if ((cR.h.cu == 2 || cR.h.cu == 0) && cR.h.cv == -1) {
                return;
            }
            if (!Player.X) {
                cR.f.v();
            }
            for (int i = 0; i < Player.w[0].length; ++i) {
                Cu cooldown;
                ao keyskill = Player.w[Player.d][i];
                if (keyskill.b != 0 || keyskill.b == ao.f || !MainTemplateItem.d || (cooldown = Player.timeDelaySkill[keyskill.a]) == null || cooldown.value > 0 || cooldown.limit < 0) continue;
                cR.f.m(i, false);
            }
        }
    }

    public static void TanCongAnubis() {
        if (cR.h != null && cR.h.cF != 4 && cR.h.cx != 2) {
            if (!Player.X) {
                cR.f.v();
            }
            for (int i = 0; i < Player.w[0].length; ++i) {
                Cu cooldown;
                ao keyskill = Player.w[Player.d][i];
                if (keyskill.b != 0 || keyskill.b == ao.f || !MainTemplateItem.d || (cooldown = Player.timeDelaySkill[keyskill.a]) == null || cooldown.value > 0 || cooldown.limit < 0) continue;
                cR.f.m(i, false);
            }
        }
    }

    public static String getStatus() {
        if (isAutoFirePro) {
            if (quaiThuong) {
                return "Qu\u00e1i Th\u01b0\u1eddng";
            }
            if (nhieuQuai) {
                return "Theo Danh S\u00e1ch";
            }
            if (chiMot) {
                return nameChiMot;
            }
        }
        return "T\u1eaft";
    }
}
