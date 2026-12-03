/*
 * Decompiled with CFR 0.152.
 */
import java.util.Enumeration;

public class cb {
    public static final short a = 0;
    public static final short b = 1000;
    public static final short c = 2000;
    public static final short d = 3000;
    public static final short e = 4000;
    public static final short f = 5000;
    public static final short g = 5500;
    public static final short h = 6000;
    public static final short i = 7000;
    public static final short j = 9500;
    public static final short k = 9999;
    public static final short l = 10000;
    public static final short m = 10200;
    public static final short n = 10400;
    public static final short o = 10500;
    public static final short p = 10600;
    public static final short q = 10700;
    public static final short r = 13000;
    public static t s = new t("ObjectData vecSaveImage");

    public static fj a(short s2) {
        fj fj2 = (fj)cy.q.a("" + s2);
        if (fj2 == null) {
            p p2;
            fj2 = new fj();
            cy.q.a("" + s2, fj2);
            String string = "/resLocal/npc/" + s2 + ".png";
            if (s2 >= 500) {
                int n2 = s2 - 500;
                string = "/resLocal/npc/icon/" + n2 + ".png";
            }
            fj2.a = (p2 = p.c(string)) == null ? cb.m((short)(s2 + 3000)) : p2;
        }
        if (fj2.a == null) {
            ++fj2.e;
            if (fj2.e >= 200) {
                gr.a().e((short)(s2 + 3000));
                fj2.e = 0;
            }
        }
        return fj2;
    }

    public static fj b(short s2) {
        fj fj2 = (fj)cy.p.a("" + s2);
        if (fj2 == null) {
            fj2 = new fj();
            cy.p.a("" + s2, fj2);
            p p2 = p.c("/resLocal/tree/" + s2 + ".png");
            fj2.a = p2 == null ? cb.m((short)(s2 + 0)) : p2;
        } else if (!er.I) {
            fj2.d = (int)(er.au / 1000L);
        }
        if (fj2.a == null) {
            ++fj2.e;
            if (fj2.e >= 200) {
                gr.a().e((short)(s2 + 0));
                fj2.e = 0;
            }
        }
        return fj2;
    }

    public static fj c(short s2) {
        fj fj2 = (fj)bi.M.a("" + s2);
        if (fj2 == null) {
            fj2 = new fj();
            bi.M.a("" + s2, fj2);
            p p2 = p.c("/resLocal/mons/" + s2 + ".png");
            fj2.a = p2 == null ? cb.m((short)(s2 + 1000)) : p2;
        } else if (!er.I) {
            fj2.d = (int)(er.au / 1000L);
        }
        if (fj2.a == null) {
            ++fj2.e;
            if (fj2.e >= 200) {
                gr.a().e((short)(s2 + 1000));
                fj2.e = 0;
            }
        }
        return fj2;
    }

    public static fj d(short s2) {
        fj fj2 = (fj)ax.ap.a("" + s2);
        if (fj2 == null) {
            fj2 = new fj();
            ax.ap.a("" + s2, fj2);
            p p2 = p.c("/resLocal/icon/icon_" + s2 + ".png");
            fj2.a = p2 == null ? cb.m((short)(s2 + 2000)) : p2;
        }
        if (fj2.a == null) {
            ++fj2.e;
            if (fj2.e >= 200) {
                gr.a().e((short)(s2 + 2000));
                fj2.e = 0;
            }
        }
        return fj2;
    }

    public static fj e(short s2) {
        fj fj2 = (fj)ax.aq.a("" + s2);
        if (fj2 == null) {
            fj2 = new fj();
            ax.aq.a("" + s2, fj2);
            String string = "/resLocal/potion/potionIcon_" + (s2 + 1 >= 10 ? s2 + 1 + "" : "0" + (s2 + 1)) + ".png";
            p p2 = p.c(string);
            fj2.a = p2 == null ? cb.m((short)(s2 + 4000)) : p2;
        }
        if (fj2.a == null) {
            ++fj2.e;
            if (fj2.e >= 200) {
                gr.a().e((short)(s2 + 4000));
                fj2.e = 0;
            }
        }
        return fj2;
    }

    public static fj f(short s2) {
        fj fj2 = (fj)ax.ar.a("" + s2);
        if (fj2 == null) {
            fj2 = new fj();
            ax.ar.a("" + s2, fj2);
            p p2 = p.c("/resLocal/iconq/" + s2 + ".png");
            fj2.a = p2 == null ? cb.m((short)(s2 + 5000)) : p2;
        }
        if (fj2.a == null) {
            ++fj2.e;
            if (fj2.e >= 200) {
                gr.a().e((short)(s2 + 5000));
                fj2.e = 0;
            }
        }
        return fj2;
    }

    public static fj g(short s2) {
        fj fj2 = (fj)ax.as.a("" + s2);
        if (fj2 == null) {
            fj2 = new fj();
            ax.as.a("" + s2, fj2);
            p p2 = p.c("/resLocal/material/" + s2 + ".png");
            fj2.a = p2 == null ? cb.m((short)(s2 + 5500)) : p2;
        }
        if (fj2.a == null) {
            ++fj2.e;
            if (fj2.e >= 200) {
                gr.a().e((short)(s2 + 5500));
                fj2.e = 0;
            }
        }
        return fj2;
    }

    public static fj h(short s2) {
        fj fj2 = (fj)gc.a.a("" + s2);
        if (fj2 == null) {
            fj2 = new fj();
            gc.a.a("" + s2, fj2);
            String string = s2 < 10 ? "/resLocal/skill/iconSkill_0" + s2 + ".png" : "/resLocal/skill/iconSkill_" + s2 + ".png";
            p p2 = p.c(string);
            fj2.a = p2 == null ? cb.m((short)(s2 + 6000)) : p2;
        }
        if (fj2.a == null) {
            ++fj2.e;
            if (fj2.e >= 200) {
                gr.a().e((short)(s2 + 6000));
                fj2.e = 0;
            }
        }
        return fj2;
    }

    public static fj i(short s2) {
        fj fj2 = (fj)ax.at.a("" + s2);
        if (fj2 == null) {
            p p2;
            fj2 = new fj();
            ax.at.a("" + s2, fj2);
            String string = "/resLocal/iconclan/" + s2 + ".png";
            if (s2 >= 500) {
                int n2 = s2 - 500;
                string = "/resLocal/iconclan/shop/" + n2 + ".png";
            }
            fj2.a = (p2 = p.c(string)) == null ? cb.m((short)(s2 + 7000)) : p2;
        } else if (!er.I) {
            fj2.d = (int)(er.au / 1000L);
        }
        if (fj2.a == null) {
            ++fj2.e;
            if (fj2.e >= 200) {
                gr.a().e((short)(s2 + 7000));
                fj2.e = 0;
            }
        }
        return fj2;
    }

    public static fj j(short s2) {
        fj fj2 = (fj)ax.au.a("" + s2);
        if (fj2 == null) {
            fj2 = new fj();
            ax.au.a("" + s2, fj2);
            p p2 = p.c("/resLocal/iconclan/huyhieu/" + s2 + ".png");
            fj2.a = p2 == null ? cb.m((short)(s2 + 9500)) : p2;
        }
        if (fj2.a == null) {
            ++fj2.e;
            if (fj2.e >= 200) {
                gr.a().e((short)(s2 + 9500));
                fj2.e = 0;
            }
        }
        return fj2;
    }

    public static fj k(short s2) {
        fj fj2 = (fj)ax.av.a("" + s2);
        if (fj2 == null) {
            fj2 = new fj();
            ax.av.a("" + s2, fj2);
            p p2 = p.c("/resLocal/pet/icon/icon_pet_" + s2 + ".png");
            fj2.a = p2 == null ? cb.m((short)(s2 + 10000)) : p2;
        }
        return fj2;
    }

    public static fj l(short s2) {
        fj fj2 = (fj)ch.gG.a("" + s2);
        if (fj2 == null) {
            fj2 = new fj();
            ch.gG.a("" + s2, fj2);
            p p2 = p.c("/resLocal/pet/" + s2 + ".png");
            fj2.a = p2 == null ? cb.m((short)(s2 + 10200)) : p2;
        }
        if (fj2.a == null) {
            ++fj2.e;
            if (fj2.e >= 200) {
                gr.a().e((short)(s2 + 10200));
                fj2.e = 0;
            }
        }
        return fj2;
    }

    public static p m(short s2) {
        p p2 = null;
        String string = "image" + s2;
        byte[] byArray = null;
        if (cb.n(s2)) {
            byArray = fa.a("image" + s2);
        }
        if (byArray == null) {
            gr.a().e(s2);
            return p2;
        }
        try {
            p2 = p.a(byArray, 0, byArray.length, string);
        }
        catch (Exception exception) {
            gr.a().e(s2);
            return null;
        }
        return p2;
    }

    public static boolean n(short s2) {
        return s2 >= 4000 && s2 < 5000 || s2 >= 3000 && s2 < 3500 || s2 >= 6000 && s2 < 7000;
    }

    public static void a(byte[] byArray, short s2) {
        try {
            fa.a("image" + s2, byArray);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public static void a(o o2) {
        Enumeration enumeration = o2.c();
        while (enumeration.hasMoreElements()) {
            String string = (String)enumeration.nextElement();
            fj fj2 = (fj)o2.a(string);
            if (er.au / 1000L - (long)fj2.d <= 300L) continue;
            if (fj2.a != null) {
                fj2.a.a();
            }
            o2.c(string);
        }
    }

    public static fj o(short s2) {
        fj fj2 = (fj)ax.aw.a("" + s2);
        if (fj2 == null) {
            fj2 = new fj();
            ax.aw.a("" + s2, fj2);
            p p2 = p.c("/resLocal/mount/" + s2 + ".png");
            fj2.a = p2 == null ? cb.m((short)(s2 + 10700)) : p2;
        }
        if (fj2.a == null) {
            ++fj2.e;
            if (fj2.e >= 200) {
                gr.a().e((short)(s2 + 10700));
                fj2.e = 0;
            }
        }
        return fj2;
    }
}

