import java.util.Enumeration;

/**
 * Tu dong cho pet an TRANG BI trong hanh trang, loc theo mau.
 *
 * Game:
 *   - Pet = vat pham ax.u == 9, co the nam o:
 *       ax.ak (tui pet)          -> src = 0
 *       ax.ah (pet dang dung)    -> src = 1
 *       dz.aL (pet vua mo)       -> src = dz.aM
 *       ax.ai (hanh trang)       -> src = 0
 *   - Trang bi trong hanh trang: ax.ai, ax.u == 3 (giong bo loc trang bi cua game:
 *     ax.ab < 12; ab == 14 la me day nen loai).
 *   - Mau trang bi: ax.U (1 xanh, 2 vang, 3 tim, 4 cam; >=20 la mau nang cap).
 *   - Chi cho an do cang hoa +5 tro xuong: ax.p <= 5 (theo huong dan pet HSO).
 *   - Lenh cho an (giong dialog "Cho an"):
 *       gr.a().a((short)pet.V, (short)item.V, (byte)item.u, src)
 *
 * Menu "Auto pet":
 *   HsoAutoFarm.petFeedOn = bật/tắt; HsoAutoFarm.petFeedColor = 1 xanh..4 cam.
 *   Chỉ cho ăn khi petFeedOn = true (chọn màu KHÔNG tự cho ăn).
 *   Loc "tu mau do tro xuong": xanh=1; vang=1..2; tim=1..3; cam=tat ca.
 */
public final class HsoFeed {
    private static long lastFeedAt;
    private static long lastLog;
    private static int lastItemId = -1;
    private static long lastItemAt;
    /** Vat pham vua cho an (V) de kiem tra server co tieu thu khong. */
    private static int fedV = -1;
    private static long fedAt;
    /** So lan lien tiep server khong an (pet no / do khong hop le). */
    private static int failCount;
    private static long pauseUntil;
    private static long lastPauseLog;

    private HsoFeed() {
    }

    public static void tick(long now) {
        if (!HsoAutoFarm.petFeedOn) {
            return;
        }
        if (now < pauseUntil) {
            if (now - lastPauseLog > 15000L) {
                lastPauseLog = now;
                HsoLog.i("pet an: tam dung " + ((pauseUntil - now) / 1000L)
                        + "s (pet no / khong an duoc)");
            }
            return;
        }
        // Dang co hop thoai thong bao -> KHONG cho an: cho an khi hop thoai mo
        // se lam mo lien tuc hop thoai va khoa nut bam.
        if (er.x != null) {
            return;
        }
        if (checkFed(now)) {
            return; // dang cho server xac nhan mon vua cho an
        }
        cm me = cy.g;
        if (me == null || me.db == 4 || me.bD <= 0) {
            return;
        }
        if (now - lastFeedAt < 1200L) {
            return;
        }

        // Tim pet: tui pet -> pet dang dung -> pet vua mo -> hanh trang.
        ax pet = findPet(ax.ak);
        byte src = 0;
        if (pet == null) {
            pet = findPetEquipped(ax.ah);
            src = 1;
        }
        if (pet == null && dz.aL != null && dz.aL.u == 9 && dz.aL.V > 0) {
            pet = dz.aL;
            src = dz.aM;
        }
        if (pet == null) {
            pet = findPet(ax.ai);
            src = 0;
        }
        if (pet == null) {
            if (now - lastLog > 8000L) {
                lastLog = now;
                HsoLog.i("pet an: chua tim thay pet (u=9) trong ak/ah/ai");
            }
            return;
        }
        // Do no cua pet: cj.aH (hien tai) / cj.aI (toi da). No roi thi khong cho an.
        if (pet instanceof cj) {
            cj p = (cj)pet;
            if (p.aI > 0 && p.aH >= p.aI) {
                if (now - lastLog > 10000L) {
                    lastLog = now;
                    HsoLog.i("pet an: pet da NO (" + p.aH + "/" + p.aI + ") - cho tieu bot");
                }
                return;
            }
        }

        t inv = ax.ai;
        if (inv == null) {
            return;
        }
        int state = HsoAutoFarm.petFeedColor;
        int n = inv.a();
        StringBuffer dbg = null;
        for (int i = 0; i < n; ++i) {
            Object o = inv.a(i);
            if (!(o instanceof ax)) {
                continue;
            }
            ax item = (ax)o;

            // Chi trang bi. Cung dieu kien game dung de loc trang bi: u==3, ab<12.
            if (item.u != 3) {
                continue;
            }
            if (item.V <= 0 || item.V == pet.V) {
                continue;
            }
            if (item.ab < 0 || item.ab >= 12) {
                continue; // me day / o khac
            }
            if (item.p > 5) {
                continue; // chi an do cang hoa +5 tro xuong
            }
            if (item.K) {
                continue; // dang khoa
            }
            if (item.f()) {
                continue;
            }
            // Vua cho an mon nay, cho server cap nhat hanh trang.
            if (item.V == lastItemId && now - lastItemAt < 5000L) {
                continue;
            }

            int color = itemColor(item);
            boolean ok;
            if (state >= 4) {
                ok = true; // cam = an tat ca trang bi
            } else {
                ok = color >= 1 && color <= state;
            }
            if (!ok) {
                continue;
            }
            feed(pet, src, item, now, color);
            fedV = item.V;
            fedAt = now;
            return;
        }
        if (now - lastLog > 8000L) {
            lastLog = now;
            dbg = new StringBuffer();
            for (int i = 0; i < n && i < 10; ++i) {
                Object o = inv.a(i);
                if (!(o instanceof ax)) {
                    continue;
                }
                ax it = (ax)o;
                dbg.append(" [u=").append(it.u)
                        .append(",mau=").append(itemColor(it))
                        .append(",U=").append(it.U)
                        .append(",p=").append(it.p)
                        .append(",ab=").append(it.ab)
                        .append(",K=").append(it.K)
                        .append("]\"").append(it.g).append("\"");
            }
            HsoLog.i("pet an: khong co trang bi phu hop (muc " + state + ") pet=" + pet.V
                    + " src=" + src + " items=" + dbg.toString());
        }
    }

    /**
     * Theo doi mon vua cho an: server tieu thu (bien mat khoi hanh trang) thi OK;
     * con nguyen sau 3s => pet khong an duoc. 3 lan lien tiep => tam dung 5 phut.
     * Tra ve true neu dang cho xac nhan (chua nen cho an mon khac).
     */
    private static boolean checkFed(long now) {
        if (fedV < 0) {
            return false;
        }
        long dt = now - fedAt;
        boolean still = itemStillThere(fedV);
        if (!still) {
            // Server da tieu thu -> OK.
            fedV = -1;
            failCount = 0;
            return false;
        }
        if (dt < 3000L) {
            return true; // cho server cap nhat hanh trang
        }
        // Van con mon -> khong an duoc.
        fedV = -1;
        ++failCount;
        if (failCount >= 3) {
            failCount = 0;
            pauseUntil = now + 300000L;
            lastPauseLog = 0L;
            HsoLog.i("pet an: server khong an sau 3 lan (pet no / do khong hop le)"
                    + " -> tam dung 300s");
        }
        return false;
    }

    private static boolean itemStillThere(int V) {
        t inv = ax.ai;
        if (inv == null) {
            return false;
        }
        for (int i = 0; i < inv.a(); ++i) {
            Object o = inv.a(i);
            if (o instanceof ax && ((ax)o).V == V) {
                return true;
            }
        }
        return false;
    }

    /** Mau hien thi: trang bi dung U; rieng vat lieu u==7 lay mau tu template. */
    private static int itemColor(ax item) {
        int c = item.U;
        if (item.u == 7) {
            try {
                bh t = ax.c(item.V);
                if (t != null && t.U > 0) {
                    c = t.U;
                }
            } catch (Throwable th) {
                // ignore
            }
        }
        return c;
    }

    private static ax findPet(t v) {
        if (v == null) {
            return null;
        }
        for (int i = 0; i < v.a(); ++i) {
            Object o = v.a(i);
            if (o instanceof ax) {
                ax a = (ax)o;
                if (a.u == 9 && a.V > 0) {
                    return a;
                }
            }
        }
        return null;
    }

    /** Pet dang dung nam trong ax.ah (Hashtable theo o). */
    private static ax findPetEquipped(o bag) {
        if (bag == null) {
            return null;
        }
        try {
            Enumeration en = bag.c();
            while (en.hasMoreElements()) {
                Object key = en.nextElement();
                Object v = bag.a((String)key);
                if (v instanceof ax) {
                    ax a = (ax)v;
                    if (a.u == 9 && a.V > 0) {
                        return a;
                    }
                }
            }
        } catch (Throwable t) {
            // ignore
        }
        return null;
    }

    private static void feed(ax pet, byte src, ax item, long now, int color) {
        try {
            gr.a().a((short)pet.V, (short)item.V, (byte)item.u, src);
            lastItemId = item.V;
            lastItemAt = now;
            lastFeedAt = now;
            String no = "";
            if (pet instanceof cj) {
                no = " no=" + ((cj)pet).aH + "/" + ((cj)pet).aI;
            }
            HsoLog.i("pet an: cho an \"" + item.g + "\" V=" + item.V
                    + " mau=" + color + " (+" + item.p + ")"
                    + " pet=" + pet.V + no + " src=" + src);
        } catch (Throwable t) {
            HsoLog.e("pet an: " + t);
        }
    }
}
