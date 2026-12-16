import java.util.Enumeration;

/**
 * "Check max chi so" luon bat: khi mo bang thong tin 1 mon trang bi (panel dx),
 * tu so cac dong chi so phu voi bang max (HsoMaxStat) theo Lv + phai, roi:
 *   - dong chua max  -> chen chu vang "(+x)" ngay canh dong do (aE/aH);
 *   - dong con thieu -> them dong vang "Thieu <ten>: +<max>" cuoi bang;
 *   - mon da max     -> them dong do "Max chi so".
 *
 * Hook: injector chen HsoItemInfo.onPaint(this) vao dau dx.b(n, boolean) (panel
 * thong tin trang bi). Tim nguoc ra item bang cach so dia chi mang: item.k == panel.aD.
 */
public final class HsoItemInfo {
    private static final int COLOR_YELLOW = 2;   // dx.b(2) = m.y (tahoma vang)
    private static final int COLOR_RED = 6;      // dx.b(6) = m.A (tahoma do)
    // Dong base / cau truc, khong tinh vao "max chi so".
    private static final int[] BASE_IDS = {14, 40, 70, 71, 96, 43, 58, 59, 60};
    private static final String[] NOTE = {
        "C\u00e1c k\u00fd t\u1ef1 m\u00e0u v\u00e0ng tr\u00ean l\u00e0 so s\u00e1nh xem",
        "c\u1ea7n th\u00eam g\u00ec th\u00ec \u0111\u1ed3 c\u1ee7a b\u1ea1n max ch\u1ec9 s\u1ed1"
    };
    private static final String MAX_TEXT = "Max ch\u1ec9 s\u1ed1";

    private static dx lastPanel;
    private static String[] lastSrcK;
    private static String[] lastOutD;
    private static int[] lastOutG;
    private static String[] lastOutE;
    private static int[] lastOutH;
    private static boolean lastIsMax;
    private static int lastAdded;
    private static long lastLog;

    private HsoItemInfo() {
    }

    /** Goi tu dx.b(n, boolean) truoc khi ve panel. */
    public static void onPaint(dx p) {
        try {
            if (p == null) {
                return;
            }
            String[] d = p.aD;
            if (d == null || d.length == 0) {
                if (p == lastPanel) {
                    lastPanel = null;
                }
                return;
            }
            if (p == lastPanel) {
                if (d == lastOutD) {
                    return; // da chen roi
                }
                if (d == lastSrcK && lastOutD != null) {
                    p.aD = lastOutD;
                    p.aG = lastOutG;
                    p.aE = lastOutE;
                    p.aH = lastOutH;
                    adjustTop(p, lastAdded);
                    return;
                }
            }
            ax it = findItem(d);
            if (it == null) {
                if (p == lastPanel) {
                    lastPanel = null;
                }
                return;
            }
            annotate(p, it, d);
        } catch (Throwable t) {
            // ignore
        }
    }

    private static ax findItem(String[] d) {
        try {
            t inv = ax.ai;
            if (inv != null) {
                for (int i = 0; i < inv.a(); ++i) {
                    Object o = inv.a(i);
                    if (o instanceof ax && ((ax) o).k == d) {
                        return (ax) o;
                    }
                }
            }
        } catch (Throwable t) {
        }
        try {
            o eq = ax.ah;
            if (eq != null && eq.a != null) {
                Enumeration en = eq.a.elements();
                while (en.hasMoreElements()) {
                    Object o = en.nextElement();
                    if (o instanceof ax && ((ax) o).k == d) {
                        return (ax) o;
                    }
                }
            }
        } catch (Throwable t) {
        }
        return null;
    }

    private static boolean isBase(int id) {
        for (int i = 0; i < BASE_IDS.length; ++i) {
            if (BASE_IDS[i] == id) {
                return true;
            }
        }
        return false;
    }

    private static int pctOf(int id, byte[] units) {
        if (units != null && id >= 0 && id < units.length) {
            return units[id] & 255;
        }
        return 0;
    }

    private static double toDisplay(int id, int raw, byte[] units) {
        int pct = pctOf(id, units);
        if (pct == 1) {
            return raw / 100.0;
        }
        if (pct == 2) {
            return raw / 1000.0;
        }
        return raw;
    }

    private static String unit(int id, byte[] units) {
        int pct = pctOf(id, units);
        if (pct == 1) {
            return "%";
        }
        if (pct == 2) {
            return "s";
        }
        return "";
    }

    private static String num(double v) {
        if (Math.abs(v - Math.rint(v)) < 0.001) {
            return String.valueOf((long) Math.rint(v));
        }
        return String.valueOf(Math.round(v * 10.0) / 10.0);
    }

    private static void apply(dx p, String[] outD, int[] outG, String[] outE, int[] outH, String[] srcK, boolean isMax) {
        int added = outD.length - (srcK == null ? 0 : srcK.length);
        p.aD = outD;
        p.aG = outG;
        p.aE = outE;
        p.aH = outH;
        adjustTop(p, added);
        lastPanel = p;
        lastSrcK = srcK;
        lastOutD = outD;
        lastOutG = outG;
        lastOutE = outE;
        lastOutH = outH;
        lastIsMax = isMax;
        lastAdded = added;
    }

    /** Keo panel len bang so dong them vao, de khong bi nut Menu/Huy de len. */
    private static void adjustTop(dx p, int added) {
        if (added <= 0 || p.aN <= 0) {
            return;
        }
        p.aN -= added * er.aj;
        if (p.aN < er.aj) {
            p.aN = er.aj;
        }
    }

    private static void annotate(dx p, ax it, String[] d) {
        if (it.u != 3 || it.ac <= 0) {
            return;
        }
        if (it.A >= 1) {
            return; // bo qua do cuong hoa +N (giong tool goc)
        }
        String[] names = ax.d;
        byte[] units = ax.f;
        if (names == null || units == null || it.j == null) {
            return;
        }
        int m = it.j.length;
        int cl = d.length;
        int[] lineId = new int[cl];
        int[] lineRaw = new int[cl];
        boolean[] checkable = new boolean[cl];
        int checkCount = 0;
        boolean isWeapon = false;
        for (int i = 0; i < m; ++i) {
            bg b = it.j[i];
            if (b != null && b.a >= 0 && b.a <= 6 && b.b > 0) {
                isWeapon = true;
            }
        }
        for (int i = 0; i < cl; ++i) {
            lineId[i] = -1;
            String s = d[i];
            if (s == null) {
                continue;
            }
            int bestId = -1;
            int bestLen = -1;
            for (int k = 0; k < m; ++k) {
                bg b = it.j[k];
                if (b == null) {
                    continue;
                }
                int id = b.a;
                if (id < 0 || id >= names.length || names[id] == null) {
                    continue;
                }
                String nm = names[id];
                if ((s.equals(nm) || s.startsWith(nm + ":")) && nm.length() > bestLen) {
                    bestId = id;
                    bestLen = nm.length();
                }
            }
            if (bestId < 0) {
                continue;
            }
            int raw = 0;
            boolean found = false;
            for (int k = 0; k < m; ++k) {
                bg b = it.j[k];
                if (b != null && b.a == bestId) {
                    raw = b.b;
                    found = true;
                    break;
                }
            }
            if (!found) {
                continue;
            }
            lineId[i] = bestId;
            lineRaw[i] = raw;
            int pct = units[bestId] & 255;
            boolean ok = !isBase(bestId) && pct != 4 && pct != 7 && raw > 0;
            checkable[i] = ok;
            if (ok) {
                ++checkCount;
            }
        }

        if (isWeapon) {
            annotateWeapon(p, it, d, names, units, lineId, lineRaw);
            return;
        }
        if (checkCount == 0) {
            return;
        }

        int[] valuesId = new int[checkCount];
        double[] values = new double[checkCount];
        int[] checkIdx = new int[checkCount];
        int ci = 0;
        for (int i = 0; i < cl; ++i) {
            if (!checkable[i]) {
                continue;
            }
            checkIdx[ci] = i;
            valuesId[ci] = lineId[i];
            values[ci] = toDisplay(lineId[i], lineRaw[i], units);
            ++ci;
        }

        HsoMaxStat.Res res = HsoMaxStat.checkBest(it.ac, it.T, valuesId, values);
        if (res == null || !res.applicable) {
            return;
        }

        int extra = res.missMax != null ? res.missMax.length : 0;
        int add = res.isMax ? 1 : NOTE.length;
        int total = cl + extra + add;
        String[] outD = new String[total];
        int[] outG = new int[total];
        String[] outE = new String[total];
        int[] outH = new int[total];
        for (int i = 0; i < cl; ++i) {
            outD[i] = d[i] != null ? d[i] : "";
            outG[i] = (it.m != null && i < it.m.length) ? it.m[i] : 0;
            outE[i] = "";
            outH[i] = 0;
        }
        for (int k = 0; k < checkCount; ++k) {
            int i = checkIdx[k];
            double def = (res.lineDef != null && k < res.lineDef.length) ? res.lineDef[k] : 0.0;
            if (def > 0.0001) {
                outE[i] = "(+" + num(def) + unit(valuesId[k], units) + ")";
                outH[i] = COLOR_YELLOW;
            }
        }
        for (int k = 0; k < extra; ++k) {
            int id = (res.missId != null && k < res.missId.length) ? res.missId[k] : -1;
            String lbl = (id > 0 && id < names.length && names[id] != null) ? names[id] : "dong phu";
            outD[cl + k] = "Thieu " + lbl + ": +" + num(res.missMax[k]) + unit(id, units);
            outG[cl + k] = COLOR_YELLOW;
            outE[cl + k] = "";
            outH[cl + k] = 0;
        }
        if (res.isMax) {
            outD[cl + extra] = MAX_TEXT;
            outG[cl + extra] = COLOR_RED;
            outE[cl + extra] = "";
            outH[cl + extra] = 0;
        } else {
            for (int k = 0; k < NOTE.length; ++k) {
                outD[cl + extra + k] = NOTE[k];
                outG[cl + extra + k] = COLOR_YELLOW;
                outE[cl + extra + k] = "";
                outH[cl + extra + k] = 0;
            }
        }

        apply(p, outD, outG, outE, outH, d, res.isMax);
        logOnce(it, res.rowName, res.isMax, extra);
    }

    private static void annotateWeapon(dx p, ax it, String[] d, String[] names, byte[] units,
            int[] lineId, int[] lineRaw) {
        int dmgId = -1;
        int dmgRaw = -1;
        for (int k = 0; k < it.j.length; ++k) {
            bg b = it.j[k];
            if (b != null && b.a == 40) {
                dmgId = 40;
                dmgRaw = b.b;
                break;
            }
        }
        if (dmgId < 0) {
            for (int k = 0; k < it.j.length; ++k) {
                bg b = it.j[k];
                if (b != null && b.a >= 0 && b.a <= 6 && b.b > dmgRaw) {
                    dmgId = b.a;
                    dmgRaw = b.b;
                }
            }
        }
        if (dmgId < 0 || dmgRaw <= 0) {
            return;
        }
        int[] ids = new int[it.j.length];
        for (int k = 0; k < it.j.length; ++k) {
            ids[k] = it.j[k] != null ? it.j[k].a : -1;
        }
        int elem = HsoMaxStat.elementOf(ids);
        int group = HsoMaxStat.weaponGroup(it.T, elem);
        double max = HsoMaxStat.weaponMax(group, it.ac, it.A);
        boolean isMax = dmgRaw + 0.0001 >= max;

        int li = -1;
        for (int i = 0; i < lineId.length; ++i) {
            if (lineId[i] == dmgId) {
                li = i;
                break;
            }
        }
        if (li < 0) {
            return;
        }

        int cl = d.length;
        int add = isMax ? 1 : NOTE.length;
        int total = cl + add;
        String[] outD = new String[total];
        int[] outG = new int[total];
        String[] outE = new String[total];
        int[] outH = new int[total];
        for (int i = 0; i < cl; ++i) {
            outD[i] = d[i] != null ? d[i] : "";
            outG[i] = (it.m != null && i < it.m.length) ? it.m[i] : 0;
            outE[i] = "";
            outH[i] = 0;
        }
        if (!isMax) {
            outE[li] = "(+" + num(max - dmgRaw) + ")";
            outH[li] = COLOR_YELLOW;
            for (int k = 0; k < NOTE.length; ++k) {
                outD[cl + k] = NOTE[k];
                outG[cl + k] = COLOR_YELLOW;
                outE[cl + k] = "";
                outH[cl + k] = 0;
            }
        } else {
            outD[cl] = MAX_TEXT;
            outG[cl] = COLOR_RED;
            outE[cl] = "";
            outH[cl] = 0;
        }
        apply(p, outD, outG, outE, outH, d, isMax);
        logOnce(it, "weapon group=" + group + " elem=" + elem + " dmg=" + dmgRaw + " max=" + (long) max, isMax, 0);
    }

    private static void logOnce(ax it, String row, boolean isMax, int extra) {
        long now = System.currentTimeMillis();
        if (now - lastLog < 1500L) {
            return;
        }
        lastLog = now;
        try {
            HsoLog.i("MAXCHISO \"" + it.g + "\" u=" + it.u + " lv=" + it.ac + " cls=" + it.T
                    + " +" + it.A + " ab=" + it.ab + " row=" + row + " max=" + isMax + " miss=" + extra);
        } catch (Throwable t) {
        }
    }

    /** Chan doan: dump cac trang bi dang mac / trong tui de hieu field that (test). */
    public static void debugScan() {
        int n = 0;
        try {
            HsoLog.i("ITEMINFO scan: inv=" + (ax.ai != null ? ax.ai.a() : -1)
                    + " equip=" + (ax.ah != null ? ax.ah.b() : -1));
            if (ax.ah != null && ax.ah.a != null) {
                Enumeration en = ax.ah.a.elements();
                while (en.hasMoreElements()) {
                    Object o = en.nextElement();
                    if (o instanceof ax) {
                        dumpItem((ax) o, "equip");
                        ++n;
                    }
                }
            }
            if (ax.ai != null) {
                for (int i = 0; i < ax.ai.a(); ++i) {
                    Object o = ax.ai.a(i);
                    if (o instanceof ax) {
                        dumpItem((ax) o, "inv");
                        ++n;
                    }
                }
            }
            HsoLog.i("ITEMINFO scan done: " + n + " item");
        } catch (Throwable t) {
            HsoLog.e("ITEMINFO scan: " + t);
        }
    }

    private static void dumpItem(ax it, String tag) {
        if (it == null) {
            return;
        }
        StringBuffer sb = new StringBuffer();
        sb.append("ITEMINFO ").append(tag).append(" \"").append(it.g).append("\" u=").append(it.u)
                .append(" lv=").append(it.ac).append(" cls=").append(it.T).append(" +").append(it.A)
                .append(" ab=").append(it.ab);
        if (it.j != null) {
            sb.append(" ids=");
            for (int k = 0; k < it.j.length; ++k) {
                bg b = it.j[k];
                if (b == null) {
                    continue;
                }
                if (k > 0) {
                    sb.append(',');
                }
                sb.append(b.a).append(':').append(b.b);
            }
        }
        if (it.k != null) {
            sb.append(" lines=");
            for (int k = 0; k < it.k.length; ++k) {
                sb.append('[').append(it.k[k]).append(']');
            }
        }
        if (it.u == 3 && it.ac > 0 && it.A == 0 && it.j != null) {
            sb.append(" unit=");
            for (int k = 0; k < it.j.length; ++k) {
                bg b = it.j[k];
                if (b == null) {
                    continue;
                }
                int pct = pctOf(b.a, ax.f);
                if (k > 0) {
                    sb.append(',');
                }
                sb.append(b.a).append("->").append(pct);
            }
        }
        if (it.u == 3 && it.ac > 0 && it.A == 0 && it.k != null && it.k.length > 0 && it.j != null) {
            try {
                dx tmp = new dx();
                annotate(tmp, it, it.k);
                sb.append(" CALC max=").append(lastIsMax).append(" D=");
                for (int k = 0; k < tmp.aD.length; ++k) {
                    sb.append('[').append(tmp.aD[k]).append(']');
                }
                sb.append(" E=");
                if (tmp.aE != null) {
                    for (int k = 0; k < tmp.aE.length; ++k) {
                        sb.append('[').append(tmp.aE[k]).append(']');
                    }
                }
                lastPanel = null;
            } catch (Throwable t) {
                sb.append(" CALC err=").append(t);
            }
        }
        HsoLog.i(sb.toString());
    }
}
