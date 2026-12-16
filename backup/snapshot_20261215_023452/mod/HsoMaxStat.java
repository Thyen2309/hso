/*
 * MaxChiSo — "tài liệu riêng" các bảng CHỈ SỐ MAX trang bị (HSO).
 *
 * Dữ liệu transcribe từ 4 ảnh trong Anhmoi/ (bảng HSO - HoangDucAnh):
 *   1) content_1779209825_6f151aaaee8da569.png : bảng CHỈ SỐ MAX ĐỒ (14 mốc Lv
 *      5..135) cho MŨ / ÁO / VÁY-QUẦN / GĂNG / DÂY CHUYỀN / GIÀY / NHẪN.
 *   2) content_1768815425_230dcb90a2f71886.jpg : CHỈ SỐ MAX VŨ KHÍ (sát thương
 *      theo Lv + phái/nguyên tố).
 *   3) content_1783838627_b0aa9e19df6c4336.png : hệ số nhân vũ khí +1..+15.
 *   4) content_1779209919_a45b085523f6a2bb.jpg : số liệu NÂNG CẤP CÁNH (nguyên
 *      liệu theo cấp) — chỉ là dữ liệu tham chiếu, không dùng cho badge "max".
 *
 * Mỗi Row = 1 "khuôn" trang bị của 1 vị trí. Mỗi cột có:
 *   - ids[c]   : id chỉ số trong game (Item.nameInfoItem) — dùng để gắn NHÃN cho
 *                dòng còn thiếu và ưu tiên chọn khuôn. -1 = không rõ.
 *   - cols[c]  : 14 giá trị max theo LV = {5,15,...,135}.
 *   - classes  : tập phái áp dụng (0=CB,1=ST,2=PS,3=XT), null = mọi phái.
 *
 * CÁCH KIỂM: check(slot, level, classChar, itemIds, itemVals).
 *   itemIds/itemVals = các dòng phụ CÓ THỂ CHECK của trang bị (đã bỏ dòng base:
 *   id 14 Phòng thủ phẳng, id 40 S.thương cơ bản, các id cấu trúc 43/58-60/70/71/96).
 *   Chọn khuôn: ưu tiên theo phái (classes), sau đó theo độ khớp vị trí (DP) và
 *   độ khớp id. So từng dòng item với từng cột -> thiếu bao nhiêu.
 *
 * GHI CHÚ: bảng gốc dùng viết tắt (PS-XT, CB-ST, VẬT LÍ, DAME, THỦ, ID, 4D,
 * HỒI...) chưa có tài liệu giải mã chính thức. Phần ids[] dưới đây là SUY LUẬN
 * theo ngữ cảnh + đối chiếu item thật (vd Nhẫn địa ngục Lv64
 * [+Phòng thủ,+Máu,hồi máu] khớp khuôn "Nhẫn Thủ"). Nếu hiển thị tên dòng chưa
 * đúng, chỉnh trực tiếp ids[]/cols[] của Row tương ứng.
 */
public final class HsoMaxStat {

    /** 14 mốc level của bảng mới. */
    public static final int[] LV = {5, 15, 25, 35, 45, 55, 65, 75, 85, 95, 105, 115, 125, 135};

    /** 1 dòng bảng: tên + ids chỉ số mỗi cột + giá trị max mỗi cột theo LV + phái. */
    public static final class Row {
        public final String name;
        public final int[] ids;
        public final double[][] cols;
        public final int[] classes;   // null = mọi phái

        private Row(String n, int[] id, int[] cls, double[]... c) {
            name = n;
            ids = id;
            classes = cls;
            cols = c;
        }

        public int width() {
            return cols == null ? 0 : cols.length;
        }

        public boolean forClass(int cl) {
            if (classes == null) {
                return true;
            }
            for (int c : classes) {
                if (c == cl) {
                    return true;
                }
            }
            return false;
        }
    }

    /** Kết quả check cho 1 món. */
    public static final class Res {
        public boolean applicable;
        public boolean isMax;
        public double cost;
        public String rowName = "";
        /** per-dòng item: cột khớp (-1 = không khớp) */
        public int[] lineCol = new int[0];
        /** per-dòng item: mức thiếu (0 = đạt/vượt) */
        public double[] lineDef = new double[0];
        /** các cột còn thiếu */
        public int[] missCol = new int[0];
        public double[] missMax = new double[0];
        public int[] missId = new int[0];
    }

    private static double[] r(double... v) {
        return v;
    }

    private static int[] ids(int... v) {
        return v;
    }

    private static int[] cls(int... v) {
        return v;
    }

    // ==================== Bảng ĐỒ (Lv 5..135) ====================

    // ---- MŨ (slot 2) ----
    private static final Row[] MU = {
        new Row("Mũ giáp (PS-XT)", ids(7, 27, 29), cls(2, 3),
                r(12, 15, 18, 21, 25, 28, 31, 34, 38, 41, 44, 48, 51, 54),
                r(8, 10, 12, 14, 16, 18, 20, 22, 24, 26, 28, 30, 32, 33),
                r(2, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5.4, 5.6, 5)),
        new Row("Mũ giáp (CB-ST)", ids(7, 27, 29), cls(0, 1),
                r(11, 13, 16, 19, 23, 26, 29, 32, 36, 39, 42, 45, 48, 51),
                r(7, 9, 11, 13, 15, 17, 19, 21, 23, 25, 27, 29, 31, 33),
                r(2, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5.4, 5.6, 5)),
    };

    // ---- ÁO (slot 0) ----
    private static final Row[] AO = {
        new Row("Áo (PS-XT)", ids(15, 16, 27), cls(2, 3),
                r(3, 5, 7, 9, 12, 14, 16, 18, 21, 25, 28, 31, 33, 35),
                r(7, 8, 8, 9, 10, 10, 10, 11, 11, 12, 12, 13, 13, 14),
                r(10, 12, 14, 16, 18, 21, 23, 25, 27, 29, 32, 33, 35, 37)),
        new Row("Áo (CB-ST)", ids(15, 16, 27), cls(0, 1),
                r(3, 5, 7, 9, 12, 14, 16, 18, 21, 25, 28, 33, 35, 37),
                r(6, 7, 7, 8, 9, 9, 9, 10, 10, 11, 11, 12, 12, 15),
                r(10, 11, 13, 15, 17, 20, 21, 23, 25, 27, 30, 31, 33, 35)),
    };

    // ---- VÁY / QUẦN (slot 1) ----
    private static final Row[] VAY = {
        new Row("Váy (PS-XT)", ids(16, 24, 29), cls(2, 3),
                r(5, 6, 6, 7, 7, 8, 8, 9, 9, 10, 10, 11, 11, 12),
                r(18, 20, 23, 25, 28, 32, 34, 37, 39, 42, 46, 48, 51, 53),
                r(2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 7, 8, 8, 9)),
        new Row("Váy (CB-ST)", ids(16, 24, 29), cls(0, 1),
                r(4, 5, 6, 6, 6, 7, 7, 8, 8, 9, 9, 10, 10, 11),
                r(17, 19, 22, 24, 27, 30, 33, 35, 38, 40, 44, 46, 49, 51),
                r(2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 7, 8, 8, 9)),
    };

    // ---- GĂNG ĐAME (slot 3) ----
    private static final Row[] GANG = {
        new Row("Găng (PS-XT)", ids(7, 24, 25), cls(2, 3),
                r(12, 15, 18, 21, 25, 28, 31, 34, 38, 41, 44, 48, 51, 54),
                r(2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 7, 8, 8, 9),
                r(2, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5.4, 5.6, 5)),
        new Row("Găng (CB-ST)", ids(7, 24, 25), cls(0, 1),
                r(11, 13, 16, 19, 23, 26, 29, 32, 36, 39, 42, 45, 48, 51),
                r(2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 7, 8, 8, 9),
                r(2, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5.4, 5.6, 5)),
        new Row("Găng vật lí", ids(7, 23, 26), null,
                r(12, 15, 18, 21, 25, 28, 31, 34, 38, 41, 44, 48, 51, 54),
                r(7, 10, 12, 14, 16, 18, 20, 21, 23, 25, 28, 29, 31, 33),
                r(7, 10, 12, 14, 16, 18, 20, 21, 23, 25, 28, 29, 31, 33)),
    };

    // ---- ĐỒ 4 DÒNG (GĂNG + DÂY CHUYỀN "4D"): 4 dòng chỉ số, mỗi dòng max = N ----
    private static final Row[] D4 = {
        new Row("Đồ 4 dòng", ids(23, 24, 25, 26), null,
                r(10, 11, 13, 15, 19, 20, 22, 23, 25, 27, 30, 30, 30, 30),
                r(10, 11, 13, 15, 19, 20, 22, 23, 25, 27, 30, 30, 30, 30),
                r(10, 11, 13, 15, 19, 20, 22, 23, 25, 27, 30, 30, 30, 30),
                r(10, 11, 13, 15, 19, 20, 22, 23, 25, 27, 30, 30, 30, 30)),
    };

    // ---- DÂY CHUYỀN (slot 5) ----
    private static final Row[] DAY = {
        new Row("Dây chuyền ID", ids(27, 37), null,
                r(19, 21, 23, 27, 31, 33, 36, 38, 41, 44, 48, 50, 53, 56),
                r(3, 3, 3, 3, 3, 4, 4, 5, 5, 5, 6, 6.5, 6.75, 6.8)),
        new Row("Dây 1 dòng HP/MP", ids(27), null,
                r(14, 16, 18, 20, 22, 24, 26, 28, 30, 32, 34, 36, 38, 40)),
    };

    // ---- GIÀY + GĂNG "HỒI" (giày & găng; slot 6 và 3) ----
    private static final Row HORI =
            new Row("Giày/găng hồi", ids(27, 28, 29, 30), null,
                    r(12, 14, 16, 18, 20, 22, 24, 26, 28, 30, 32, 34, 36, 38),
                    r(12, 14, 16, 18, 20, 22, 24, 26, 28, 30, 32, 34, 36, 38),
                    r(2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 7, 8, 8, 9),
                    r(2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 7, 8, 8, 9));

    // ---- GIÀY + GĂNG "THỦ" (giày & găng; slot 6 và 3) ----
    private static final Row THU =
            new Row("Giày/găng thủ", ids(15, 24, 25), null,
                    r(11, 13, 16, 19, 23, 26, 29, 32, 36, 39, 42, 45, 48, 51),
                    r(9, 10, 12, 14, 16, 18, 20, 21, 23, 25, 28, 29, 31, 33),
                    r(9, 10, 12, 14, 16, 18, 20, 21, 23, 25, 28, 29, 31, 33));

    // ---- NHẪN (slot 4) ----
    private static final Row[] NHAN = {
        new Row("Nhẫn DAME", ids(7, 27, 29), null,
                r(11, 13, 16, 19, 23, 26, 29, 32, 36, 39, 42, 45, 48, 51),
                r(11, 12, 14, 16, 18, 21, 23, 25, 27, 29, 32, 33, 35, 37),
                r(2, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5.4, 5.6, 5)),
        new Row("Nhẫn vật lí", ids(7, 31, 32), null,
                r(11, 13, 16, 19, 23, 26, 29, 32, 36, 39, 42, 45, 48, 51),
                r(6, 7, 9, 10, 12, 14, 15, 16, 18, 20, 22, 23, 24, 26),
                r(6, 7, 9, 10, 12, 14, 15, 16, 18, 20, 22, 23, 24, 26)),
        new Row("Nhẫn Thủ", ids(15, 27, 29), null,
                r(11, 13, 16, 19, 23, 26, 29, 32, 36, 39, 42, 45, 48, 51),
                r(7, 9, 11, 13, 15, 17, 19, 21, 23, 25, 27, 29, 31, 33),
                r(2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 7, 8, 8, 9)),
    };

    /** Danh sách khuôn áp dụng cho 1 slot (Item.type_Only_Item). null = không áp dụng. */
    public static Row[] rowsFor(int slot) {
        switch (slot) {
            case 0:
                return AO;
            case 1:
                return VAY;
            case 2:
                return MU;
            case 3:
                return cat(GANG, new Row[]{HORI}, new Row[]{THU}, D4);
            case 4:
                return NHAN;
            case 5:
                return cat(DAY, new Row[]{HORI}, D4);
            case 6:
                return cat(new Row[]{HORI}, new Row[]{THU}, D4);
            default:
                return null;
        }
    }

    private static Row[] cat(Row[]... arrs) {
        int n = 0;
        for (Row[] a : arrs) {
            n += a.length;
        }
        Row[] out = new Row[n];
        int k = 0;
        for (Row[] a : arrs) {
            for (Row r : a) {
                out[k++] = r;
            }
        }
        return out;
    }

    private static final double PEN = 8.0;   // phạt mỗi dòng item không khớp cột nào

    public static double[] at(Row row, int level) {
        int w = row.width();
        double[] out = new double[w];
        for (int c = 0; c < w; c++) {
            out[c] = interpAt(LV, row.cols[c], level);
        }
        return out;
    }

    private static double interpAt(int[] xs, double[] ys, int level) {
        int n = xs.length;
        if (level <= xs[0]) {
            return ys[0];
        }
        if (level >= xs[n - 1]) {
            return ys[n - 1];
        }
        for (int i = 0; i < n - 1; i++) {
            if (level >= xs[i] && level <= xs[i + 1]) {
                double t = (level - xs[i]) / (double) (xs[i + 1] - xs[i]);
                return ys[i] + t * (ys[i + 1] - ys[i]);
            }
        }
        return ys[n - 1];
    }

    /**
     * @param slot      type_Only_Item
     * @param level     LvItem
     * @param classChar classcharItem (0=CB,1=ST,2=PS,3=XT,>3 = mọi phái)
     * @param itemIds   id chỉ số từng dòng phụ có thể check
     * @param itemVals  giá trị hiển thị (đã bỏ base), cùng thứ tự
     */
    public static Res check(int slot, int level, int classChar, int[] itemIds, double[] itemVals) {
        Res res = new Res();
        if (itemVals == null || itemVals.length == 0 || level <= 0) {
            return res;
        }
        Row[] all = rowsFor(slot);
        if (all == null) {
            return res;
        }
        // Ưu tiên khuôn đúng phái; nếu không có thì dùng tất cả.
        Row[] rows = filterByClass(all, classChar);
        res.applicable = true;
        int m = itemVals.length;

        Row best = null;
        double bestCost = Double.MAX_VALUE;
        double[][] bestF = null;
        double[] bestM = null;

        for (Row row : rows) {
            double[] M = at(row, level);
            int n = M.length;
            double[][] f = new double[m + 1][n + 1];
            for (int j = 1; j <= n; j++) {
                f[0][j] = f[0][j - 1] + M[j - 1];
            }
            for (int i = 1; i <= m; i++) {
                f[i][0] = f[i - 1][0] + PEN;
            }
            for (int i = 1; i <= m; i++) {
                for (int j = 1; j <= n; j++) {
                    double skipCol = f[i][j - 1] + M[j - 1];
                    double skipItem = f[i - 1][j] + PEN;
                    double match = f[i - 1][j - 1] + Math.max(0.0, M[j - 1] - itemVals[i - 1]);
                    double mn = skipCol;
                    if (skipItem < mn) {
                        mn = skipItem;
                    }
                    if (match < mn) {
                        mn = match;
                    }
                    f[i][j] = mn;
                }
            }
            double cost = f[m][n];
            // Ưu tiên khuôn có nhiều cột khớp id chỉ số (quan trọng với đồ 4 dòng:
            // nếu chỉ so giá trị, 2 dòng nhỏ có thể bị ghép nhầm vào cột hồi máu/mana).
            cost -= ID_WEIGHT * idMatches(row, itemIds);
            if (cost < bestCost) {
                bestCost = cost;
                best = row;
                bestF = f;
                bestM = M;
            }
        }
        if (best == null) {
            return res;
        }

        double[] M = bestM;
        int n = M.length;
        double[][] f = bestF;
        int[] lineCol = new int[m];
        double[] lineDef = new double[m];
        java.util.Arrays.fill(lineCol, -1);
        boolean[] usedCol = new boolean[n];
        int i = m;
        int j = n;
        while (i > 0 && j > 0) {
            double match = f[i - 1][j - 1] + Math.max(0.0, M[j - 1] - itemVals[i - 1]);
            if (Math.abs(f[i][j] - match) < 1e-9) {
                lineCol[i - 1] = j - 1;
                lineDef[i - 1] = Math.max(0.0, M[j - 1] - itemVals[i - 1]);
                usedCol[j - 1] = true;
                i--;
                j--;
            } else if (Math.abs(f[i][j] - (f[i][j - 1] + M[j - 1])) < 1e-9) {
                j--;
            } else {
                i--;
            }
        }

        int mc = 0;
        for (int c = 0; c < n; c++) {
            if (!usedCol[c]) {
                mc++;
            }
        }
        int[] missCol = new int[mc];
        double[] missMax = new double[mc];
        int[] missId = new int[mc];
        int k = 0;
        for (int c = 0; c < n; c++) {
            if (!usedCol[c]) {
                missCol[k] = c;
                missMax[k] = M[c];
                missId[k] = (best.ids != null && c < best.ids.length) ? best.ids[c] : -1;
                k++;
            }
        }

        res.rowName = best.name;
        res.lineCol = lineCol;
        res.lineDef = lineDef;
        res.missCol = missCol;
        res.missMax = missMax;
        res.missId = missId;
        res.cost = bestCost;

        // isMax: mọi dòng item đều khớp 1 cột, không còn cột thiếu, và không thiếu giá trị.
        boolean allMatched = true;
        for (int a = 0; a < m; a++) {
            if (lineCol[a] < 0) {
                allMatched = false;
            }
        }
        res.isMax = allMatched && missCol.length == 0;
        if (res.isMax) {
            for (int a = 0; a < m; a++) {
                if (lineDef[a] > 0.0001) {
                    res.isMax = false;
                    break;
                }
            }
        }
        return res;
    }

    /** Chon khuon tot nhat tren MOI vi tri (dung khi khong chac so slot cua client). */
    public static Res checkBest(int level, int classChar, int[] itemIds, double[] itemVals) {
        Res best = null;
        for (int slot = 0; slot <= 6; slot++) {
            Res r = check(slot, level, classChar, itemIds, itemVals);
            if (!r.applicable) {
                continue;
            }
            if (best == null || r.cost < best.cost) {
                best = r;
            }
        }
        return best;
    }

    private static Row[] filterByClass(Row[] all, int cl) {        int n = 0;
        for (Row r : all) {
            if (r.forClass(cl)) {
                n++;
            }
        }
        if (n == 0) {
            return all;
        }
        Row[] out = new Row[n];
        int k = 0;
        for (Row r : all) {
            if (r.forClass(cl)) {
                out[k++] = r;
            }
        }
        return out;
    }

    /** Trọng số mỗi cột khớp id khi chọn khuôn (đủ lớn để thắng lệch giá trị nhỏ). */
    private static final double ID_WEIGHT = 5.0;

    /**
     * Gom các id cùng nhóm về 1 id đại diện để so khớp:
     *   7..13  -> 7  (+S.thương mọi nguyên tố)
     *   28     -> 27 (+Mana coi như nhóm +Máu/+Mana)
     *   30     -> 29 (hồi mana coi như nhóm hồi máu/mana)
     *   16..22 -> 16 (Kháng mọi nguyên tố)
     */
    private static int normId(int id) {
        if (id >= 7 && id <= 13) {
            return 7;
        }
        if (id == 28) {
            return 27;
        }
        if (id == 30) {
            return 29;
        }
        if (id >= 16 && id <= 22) {
            return 16;
        }
        return id;
    }

    private static int idMatches(Row row, int[] itemIds) {
        if (row.ids == null || itemIds == null) {
            return 0;
        }
        int c = 0;
        for (int id : row.ids) {
            if (id <= 0) {
                continue;
            }
            int nid = normId(id);
            for (int it : itemIds) {
                if (normId(it) == nid) {
                    c++;
                    break;
                }
            }
        }
        return c;
    }

    // ==================== Bảng VŨ KHÍ (+N) ====================

    private static final double[] PLUS_MULT = {
        1.00, 1.10, 1.20, 1.30, 1.40, 1.50, 1.60, 1.72, 1.84,
        1.96, 2.08, 2.20, 2.35, 2.50, 2.65, 2.80
    };

    // 4 nhóm khuôn vũ khí (Lv 5..135):
    //  G1 = CB lửa / PS vật lý / XT vật lý
    //  G2 = CB vật lý / PS băng / XT điện
    //  G3 = Sát thủ độc
    //  G4 = Sát thủ vật lý
    private static final double[][] WEAPON = {
        {72, 99, 140, 196, 260, 339, 428, 534, 646, 772, 909, 1265, 1473, 1670},
        {76, 104, 149, 202, 270, 349, 439, 546, 659, 786, 926, 1286, 1495, 1688},
        {72, 99, 140, 196, 260, 339, 428, 534, 646, 772, 909, 1329, 1548, 1750},
        {76, 104, 149, 202, 270, 349, 439, 546, 659, 786, 926, 1351, 1570, 1772},
    };

    /** id nguyên tố (0..6 & 7..13) -> 0 vật lý, 1 băng, 2 lửa, 3 điện, 4 độc, -1 khác. */
    public static int elementOf(int[] statIds) {
        if (statIds == null) {
            return -1;
        }
        for (int id : statIds) {
            int e = id % 7;
            if (id >= 0 && id <= 13 && (id != 5 && id != 6 && id != 12 && id != 13)) {
                return e;
            }
            if (id == 5 || id == 6 || id == 12 || id == 13) {
                return -1;   // bóng tối / ánh sáng: chưa có trong bảng
            }
        }
        return -1;
    }

    /** Nhóm khuôn vũ khí 1..4 theo phái + nguyên tố. */
    public static int weaponGroup(int classChar, int element) {
        switch (classChar) {
            case 1:   // Sát thủ
                return element == 4 ? 3 : 4;
            case 0:   // Chiến binh
                return element == 2 ? 1 : 2;
            case 2:   // Pháp sư
                return element == 1 ? 2 : 1;
            case 3:   // Xạ thủ
                return element == 3 ? 2 : 1;
            default:
                return 1;
        }
    }

    /** Sát thương max vũ khí tại Lv + cấp cường hóa (+N). */
    public static double weaponMax(int group, int level, int plus) {
        int g = group - 1;
        if (g < 0 || g >= WEAPON.length) {
            g = 0;
        }
        double base = interpAt(LV, WEAPON[g], level);
        double mul = (plus >= 1 && plus < PLUS_MULT.length) ? PLUS_MULT[plus] : 1.0;
        return base * mul;
    }

    // ==================== Bảng NÂNG CẤP CÁNH (tham chiếu) ====================
    // Cấp 1..30: {Lồng, Xanh, Đỏ, Vàng, Xương, Đá CH, KLVT}
    public static final int[][] WING_UP = {
        {10, 10, 10, 10, 50, 20},
        {12, 12, 12, 12, 54, 22},
        {15, 15, 15, 15, 60, 25},
        {19, 19, 19, 19, 68, 29},
        {24, 24, 24, 24, 78, 34},
        {30, 30, 30, 30, 90, 40},
        {37, 37, 37, 37, 104, 47},
        {45, 45, 45, 45, 120, 55},
        {54, 54, 54, 54, 138, 64},
        {64, 64, 64, 64, 158, 74},
        {75, 75, 75, 75, 180, 85},
        {87, 87, 87, 87, 204, 97},
        {100, 100, 100, 100, 230, 110},
        {114, 114, 114, 114, 258, 124},
        {129, 129, 129, 129, 288, 139},
        {145, 145, 145, 145, 320, 155},
        {162, 162, 162, 162, 354, 172},
        {180, 180, 180, 180, 390, 190},
        {199, 199, 199, 199, 428, 209},
        {219, 219, 219, 219, 468, 229},
        {240, 240, 240, 240, 510, 250},
        {262, 262, 262, 262, 554, 272},
        {285, 285, 285, 285, 600, 295},
        {309, 309, 309, 309, 648, 319},
        {334, 334, 334, 334, 698, 344},
        {360, 360, 360, 360, 750, 370},
        {387, 387, 387, 387, 804, 397},
        {415, 415, 415, 415, 860, 425},
        {444, 444, 444, 444, 918, 454},
        {474, 474, 474, 474, 978, 484},
    };

    public static final String[] WING_MAT = {"Xanh", "Đỏ", "Vàng", "Xương", "Đá CH", "KLVT"};

    /** Nguyên liệu cần để nâng cánh từ cấp (level) lên 1 cấp; null nếu ngoài bảng. */
    public static int[] wingUpgrade(int level) {
        if (level < 1 || level > WING_UP.length) {
            return null;
        }
        return WING_UP[level - 1];
    }
}
