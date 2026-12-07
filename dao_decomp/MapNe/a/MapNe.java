/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.AUTO;
import a.LoadMap;
import a.Player;
import a.cR;
import a.cT;
import a.cW;
import a.qA;

public final class MapNe {
    public int id;
    public String ten;
    public int[] lienKet;
    public int[] dichChuyen;
    public static MapNe[] all;
    public static MapNe[] lookup;
    private static int lookupSize;

    public MapNe(int id, String ten, int[] lienKet) {
        this(id, ten, lienKet, null);
    }

    public MapNe(int id, String ten, int[] lienKet, int[] dichChuyen) {
        this.id = id;
        this.ten = ten;
        this.lienKet = lienKet;
        this.dichChuyen = dichChuyen;
    }

    public static void buildMap() {
        all = new MapNe[67];
        MapNe.all[0] = new MapNe(1, "L\u00e0ng S\u00f3i Tr\u1eafng", new int[]{3, 7, 50}, new int[]{4, 5, 8, 9, 11, 12, 13, 15, 16, 17, 33});
        MapNe.all[1] = new MapNe(3, "B\u00eca R\u1eebng", new int[]{1, 4});
        MapNe.all[2] = new MapNe(4, "Hang L\u1eeda", new int[]{3, 5}, new int[]{1, 5, 8, 9, 11, 12, 13, 15, 16, 17, 33});
        MapNe.all[3] = new MapNe(5, "R\u1eebng \u1ea2o Gi\u00e1c", new int[]{4}, new int[]{4, 1, 8, 9, 11, 12, 13, 15, 16, 17, 33});
        MapNe.all[4] = new MapNe(7, "C\u00e1nh \u0110\u1ed3ng S\u00f3i", new int[]{1, 8, 11, 15, 18});
        MapNe.all[5] = new MapNe(8, "Thung L\u0169ng K\u1ef3 B\u00ed", new int[]{7, 9}, new int[]{4, 5, 1, 9, 11, 12, 13, 15, 16, 17, 33});
        MapNe.all[6] = new MapNe(9, "H\u1ed3 K\u00fd \u1ee8c", new int[]{8}, new int[]{4, 5, 8, 1, 11, 12, 13, 15, 16, 17, 33});
        MapNe.all[7] = new MapNe(11, "B\u1edd Bi\u1ec3n", new int[]{7, 12}, new int[]{4, 5, 8, 9, 1, 12, 13, 15, 16, 17, 33});
        MapNe.all[8] = new MapNe(12, "V\u1ef1c \u0110\u00e1", new int[]{11, 13}, new int[]{4, 5, 8, 9, 11, 1, 13, 15, 16, 17, 33});
        MapNe.all[9] = new MapNe(13, "R\u1eb7ng \u0110\u00e1 Ng\u1ea7m", new int[]{12}, new int[]{4, 5, 8, 9, 11, 12, 1, 15, 16, 17, 33});
        MapNe.all[10] = new MapNe(15, "\u0110\u1ea7m L\u1ea7y", new int[]{7, 16}, new int[]{4, 5, 8, 9, 11, 12, 13, 1, 16, 17, 33});
        MapNe.all[11] = new MapNe(16, "\u0110\u1ec1n C\u1ed5", new int[]{15, 17}, new int[]{4, 5, 8, 9, 11, 12, 13, 15, 1, 17, 33});
        MapNe.all[12] = new MapNe(17, "Hang D\u01a1i", new int[]{16}, new int[]{4, 5, 8, 9, 11, 12, 13, 15, 16, 1, 33});
        MapNe.all[13] = new MapNe(18, "Hang S\u00f3i Qu\u1ef7", new int[]{7, 25});
        MapNe.all[14] = new MapNe(25, "R\u1eebng Ch\u1ebft", new int[]{18, 26, 33});
        MapNe.all[15] = new MapNe(26, "Su\u1ed1i Ma", new int[]{25, 27}, new int[]{20, 22, 24, 33, 29, 31, 37, 39, 41, 43, 45, 50});
        MapNe.all[16] = new MapNe(27, "Thung L\u0169ng \u0110\u00e1", new int[]{26});
        MapNe.all[17] = new MapNe(33, "Th\u00e0nh Ph\u1ed1 Kho B\u00e1u", new int[]{25, 34, 35}, new int[]{20, 22, 24, 26, 29, 31, 37, 39, 41, 43, 45, 50});
        MapNe.all[18] = new MapNe(34, "Khu ph\u00eda T\u00e2y", new int[]{33, 20});
        MapNe.all[19] = new MapNe(20, "Sa M\u1ea1c", new int[]{34, 23}, new int[]{33, 22, 24, 26, 29, 31, 37, 39, 41, 43, 45, 50});
        MapNe.all[20] = new MapNe(23, "H\u1ed1 T\u1eed Th\u1ea7n", new int[]{20, 24});
        MapNe.all[21] = new MapNe(24, "Ngh\u0129a \u0111\u1ecba c\u00e1t", new int[]{19, 21, 22, 23}, new int[]{20, 22, 33, 26, 29, 31, 37, 39, 41, 43, 45, 50});
        MapNe.all[22] = new MapNe(19, "C\u1eeda Bi\u1ec3n", new int[]{24, 67});
        MapNe.all[23] = new MapNe(21, "\u0110\u1ed3i C\u00e1t", new int[]{24, 37});
        MapNe.all[24] = new MapNe(37, "R\u1eebng cao nguy\u00ean", new int[]{21, 38}, new int[]{20, 22, 24, 26, 29, 31, 33, 39, 41, 43, 45, 50});
        MapNe.all[25] = new MapNe(38, "Con \u0111\u01b0\u1eddng hi\u1ec3m tr\u1edf", new int[]{37, 39});
        MapNe.all[26] = new MapNe(39, "V\u00e1ch \u0111\u00e1 cheo leo", new int[]{38, 40}, new int[]{20, 22, 24, 26, 29, 31, 37, 33, 41, 43, 45, 50});
        MapNe.all[27] = new MapNe(40, "N\u00fai C\u1ea7u V\u00f2ng", new int[]{39, 41});
        MapNe.all[28] = new MapNe(41, "L\u1ed1i l\u00ean Th\u01b0\u1ee3ng gi\u1edbi", new int[]{40, 51}, new int[]{20, 22, 24, 26, 29, 31, 37, 39, 33, 43, 45, 50});
        MapNe.all[29] = new MapNe(51, "C\u1ed5ng thi\u00ean \u0111\u00e0ng", new int[]{41});
        MapNe.all[30] = new MapNe(22, "V\u1ef1c L\u00fan", new int[]{24, 42}, new int[]{20, 33, 24, 26, 29, 31, 37, 39, 41, 43, 45, 50});
        MapNe.all[31] = new MapNe(42, "\u0110\u00e8o hoang s\u01a1", new int[]{22, 43});
        MapNe.all[32] = new MapNe(43, "\u0110\u01b0\u1eddng xu\u1ed1ng l\u00f2ng \u0111\u1ea5t", new int[]{42, 44}, new int[]{20, 22, 24, 26, 29, 31, 37, 39, 41, 33, 45, 50});
        MapNe.all[33] = new MapNe(44, "C\u00e2y c\u1ea7u ma \u00e1m", new int[]{43, 45});
        MapNe.all[34] = new MapNe(45, "C\u1ed5ng v\u00e0o H\u1ea1 gi\u1edbi", new int[]{44, 52}, new int[]{20, 22, 24, 26, 29, 31, 37, 39, 41, 43, 33, 50});
        MapNe.all[35] = new MapNe(52, "C\u1ed5ng \u0111\u1ecba ng\u1ee5c", new int[]{45});
        MapNe.all[36] = new MapNe(35, "Khu ph\u00eda \u0110\u00f4ng", new int[]{33, 29});
        MapNe.all[37] = new MapNe(29, "H\u1ea7m M\u1ed9 T\u1ea7ng 1", new int[]{35, 30}, new int[]{20, 22, 24, 26, 33, 31, 37, 39, 41, 43, 45, 50});
        MapNe.all[38] = new MapNe(30, "H\u1ea7m M\u1ed9 T\u1ea7ng 2", new int[]{29, 31});
        MapNe.all[39] = new MapNe(31, "H\u1ea7m M\u1ed9 T\u1ea7ng 3", new int[]{30}, new int[]{20, 22, 24, 26, 29, 33, 37, 39, 41, 43, 45, 50});
        MapNe.all[40] = new MapNe(50, "Khu v\u01b0\u1eddn", new int[]{1}, new int[]{20, 22, 24, 26, 29, 31, 37, 39, 41, 43, 45, 33});
        MapNe.all[41] = new MapNe(67, "Th\u00e0nh ph\u1ed1 c\u1ea3ng", new int[]{19, 68, 69, 70}, new int[]{50, 74, 77});
        MapNe.all[42] = new MapNe(68, "Khu b\u1edd nam", new int[]{65, 67});
        MapNe.all[43] = new MapNe(65, "R\u1eebng qu\u00e1i v\u1eadt", new int[]{68, 63});
        MapNe.all[44] = new MapNe(63, "R\u1eebng medusa", new int[]{70, 65, 64, 72});
        MapNe.all[45] = new MapNe(70, "Khu b\u1edd t\u00e2y", new int[]{63, 64, 67});
        MapNe.all[46] = new MapNe(64, "R\u1eebng Chimera", new int[]{66, 63, 70, 71});
        MapNe.all[47] = new MapNe(66, "Th\u00e1c reo", new int[]{64, 69});
        MapNe.all[48] = new MapNe(69, "Khu b\u1edd b\u1eafc", new int[]{66, 67});
        MapNe.all[49] = new MapNe(71, "R\u1eebng chu\u1ed9t", new int[]{64, 73});
        MapNe.all[50] = new MapNe(72, "R\u1eebng hoa \u0111\u1ecf", new int[]{63, 73});
        MapNe.all[51] = new MapNe(73, "V\u1ecbnh Caribe", new int[]{71, 72, 74});
        MapNe.all[52] = new MapNe(74, "M\u00ea cung", new int[]{73, 75}, new int[]{50, 67, 77});
        MapNe.all[53] = new MapNe(75, "M\u00ea cung t\u1ea7ng 1", new int[]{74, 76});
        MapNe.all[54] = new MapNe(76, "M\u00ea cung t\u1ea7ng 2", new int[]{75, 77});
        MapNe.all[55] = new MapNe(77, "M\u00ea cung t\u1ea7ng 3", new int[]{76, 78}, new int[]{50, 74, 67});
        MapNe.all[56] = new MapNe(78, "M\u00ea cung t\u1ea7ng 4", new int[]{77, 79});
        MapNe.all[57] = new MapNe(79, "M\u00ea cung t\u1ea7ng cu\u1ed1i", new int[]{78});
        MapNe.all[58] = new MapNe(53, "Chu\u1ea9n b\u1ecb \u00c1nh s\u00e1ng", new int[]{54});
        MapNe.all[59] = new MapNe(54, "L\u00e0ng \u00e1nh s\u00e1ng", new int[]{53, 61});
        MapNe.all[60] = new MapNe(55, "Chu\u1ea9n b\u1ecb Gi\u00f3", new int[]{56});
        MapNe.all[61] = new MapNe(56, "L\u00e0ng gi\u00f3", new int[]{55, 61});
        MapNe.all[62] = new MapNe(57, "Chu\u1ea9n b\u1ecb S\u00e9t", new int[]{58});
        MapNe.all[63] = new MapNe(58, "L\u00e0ng s\u00e9t", new int[]{57, 61});
        MapNe.all[64] = new MapNe(59, "Chu\u1ea9n b\u1ecb L\u1eeda", new int[]{60});
        MapNe.all[65] = new MapNe(60, "L\u00e0ng l\u1eeda", new int[]{59, 61});
        MapNe.all[66] = new MapNe(61, "Chi\u1ebfn tr\u01b0\u1eddng", new int[]{54, 56, 58, 60});
        int maxId = 0;
        for (MapNe m : all) {
            if (m == null || m.id <= maxId) continue;
            maxId = m.id;
        }
        lookupSize = maxId + 1;
        lookup = new MapNe[lookupSize];
        for (MapNe mx : all) {
            if (mx == null) continue;
            MapNe.lookup[mx.id] = mx;
        }
    }

    private static MapNe findMapById(int id) {
        if (lookup == null) {
            MapNe.buildMap();
        }
        return id >= 0 && id < lookupSize ? lookup[id] : null;
    }

    public static String timMapKeTiepTeleport(int idHienTai, int idDich) {
        MapNe nextMap;
        int cur;
        if (!cW.isDichChuyen) {
            return MapNe.timMapKeTiep(idHienTai, idDich);
        }
        if (lookup == null) {
            MapNe.buildMap();
        }
        int size = lookupSize;
        int[] pred = new int[size];
        int[] usedTel = new int[size];
        int[] queue = new int[size];
        for (int i = 0; i < size; ++i) {
            pred[i] = -1;
            usedTel[i] = 0;
        }
        pred[idHienTai] = -2;
        queue[0] = idHienTai;
        int head = 0;
        int tail = 1;
        while (head < tail && (cur = queue[head++]) != idDich) {
            MapNe m = MapNe.findMapById(cur);
            if (m == null) continue;
            int[][] linksArr = new int[][]{m.lienKet, m.dichChuyen};
            for (int type = 0; type < 2; ++type) {
                int[] links = linksArr[type];
                if (links == null) continue;
                for (int next : links) {
                    if (next < 0 || next >= size || pred[next] != -1) continue;
                    pred[next] = cur;
                    usedTel[next] = type;
                    queue[tail++] = next;
                }
            }
        }
        if (pred[idDich] == -1) {
            return MapNe.timMapKeTiep(idHienTai, idDich);
        }
        int nextId = MapNe.getNextStep(pred, idHienTai, idDich);
        if (nextId == -1) {
            return MapNe.timMapKeTiep(idHienTai, idDich);
        }
        if (usedTel[nextId] == 1) {
            cW.Dichchuyen();
            MapNe candidate = MapNe.findMapById(nextId);
            if (candidate != null) {
                cW.tenMapTele = candidate.ten;
            }
        }
        return (nextMap = MapNe.findMapById(nextId)) != null ? nextMap.ten : null;
    }

    private static int getNextStep(int[] pred, int start, int end) {
        if (pred[end] == -1) {
            return -1;
        }
        int cur = end;
        int prev = -1;
        while (cur != -2 && cur != -1) {
            prev = cur;
            if ((cur = pred[cur]) != start) continue;
            return prev;
        }
        return -1;
    }

    public static String timMapKeTiep(int idHienTai, int idDich) {
        if (lookup == null) {
            MapNe.buildMap();
        }
        int size = lookupSize;
        int[] trace = new int[size];
        int[] queue = new int[size];
        for (int i = 0; i < size; ++i) {
            trace[i] = -1;
        }
        trace[idHienTai] = -2;
        queue[0] = idHienTai;
        int h = 0;
        int t = 1;
        while (h < t) {
            int cur;
            MapNe m;
            if ((m = MapNe.findMapById(cur = queue[h++])) == null || m.lienKet == null) continue;
            for (int next : m.lienKet) {
                if (next < 0 || next >= size || trace[next] != -1) continue;
                trace[next] = cur;
                queue[t++] = next;
                if (next != idDich) continue;
                int back = next;
                while (trace[back] != idHienTai && trace[back] != -2) {
                    back = trace[back];
                }
                MapNe candidate = MapNe.findMapById(back);
                return candidate != null ? candidate.ten : null;
            }
        }
        return null;
    }

    public static short[] findPath(int sx, int sy, int ex2, int ey, int maxStep) {
        int W = cT.p.p.length;
        int H = cT.p.p[0].length;
        if (sx >= 0 && sy >= 0 && ex2 >= 0 && ey >= 0 && sx < W && sy < H && ex2 < W && ey < H && qA.c(sx * LoadMap.l, sy * LoadMap.l, ex2 * LoadMap.l, ey * LoadMap.l) > LoadMap.l) {
            int cy;
            int cx;
            int step;
            byte[][] p = cT.p.p;
            int[] n = cT.p.n;
            int stride = cT.p.e;
            int[] qx = new int[W * H];
            int[] qy = new int[W * H];
            int[] DX = new int[]{1, -1, 0, 0, 1, 1, -1, -1};
            int[] DY = new int[]{0, 0, 1, -1, 1, -1, 1, -1};
            for (int y = 0; y < H; ++y) {
                int base = y * stride;
                for (int x2 = 0; x2 < W; ++x2) {
                    int v = n[base + x2];
                    p[x2][y] = (byte)(v != 1 && v != -1 ? 0 : -1);
                }
            }
            p[sx][sy] = 1;
            int head = 0;
            int tail = 0;
            qx[tail] = sx;
            qy[tail++] = sy;
            while (head < tail && (step = p[cx = qx[head]][cy = qy[head++]] & 0xFF) <= maxStep && (cx != ex2 || cy != ey)) {
                for (int d = 0; d < 8; ++d) {
                    int nx = cx + DX[d];
                    int ny = cy + DY[d];
                    if (nx < 0 || ny < 0 || nx >= W || ny >= H || p[nx][ny] != 0 || d >= 4 && (p[cx + DX[d]][cy] == -1 || p[cx][cy + DY[d]] == -1)) continue;
                    p[nx][ny] = (byte)(step + 1);
                    qx[tail] = nx;
                    qy[tail++] = ny;
                }
            }
            if (p[ex2][ey] == 0) {
                return null;
            }
            int steps = p[ex2][ey] & 0xFF;
            short[] path = new short[steps];
            int px = ex2;
            int py = ey;
            block4: for (int i = 0; i < steps; ++i) {
                path[i] = (short)(px << 8 | py);
                int expectedStep = (p[px][py] & 0xFF) - 1;
                for (int dx = 0; dx < 8; ++dx) {
                    int nx = px + DX[dx];
                    int ny = py + DY[dx];
                    if (nx < 0 || ny < 0 || nx >= W || ny >= H || (p[nx][ny] & 0xFF) != expectedStep) continue;
                    px = nx;
                    py = ny;
                    continue block4;
                }
            }
            return path;
        }
        return null;
    }

    public static void goTo(int x2, int y2, int len) {
        cR.f.bf = cR.f.x;
        cR.f.bg = cR.f.y;
        AUTO.Map = MapNe.findPath(x2 / LoadMap.l, y2 / LoadMap.l, cR.f.x / LoadMap.l, cR.f.y / LoadMap.l, len);
        if (AUTO.Map != null && AUTO.Map.length > len) {
            AUTO.Map = null;
        }
        cR.f.cN = AUTO.Map;
        cR.f.cI = 0;
        Player.O = x2;
        Player.P = y2;
        Player.Q = 9;
    }

    public static void goToCT(int x2, int y2, int len) {
        cR.f.bf = cR.f.x;
        cR.f.bg = cR.f.y;
        AUTO.Map = MapNe.findPath(x2 / LoadMap.l, y2 / LoadMap.l, cR.f.x / LoadMap.l, cR.f.y / LoadMap.l, 200);
        if (AUTO.Map != null && AUTO.Map.length > 200) {
            AUTO.Map = null;
        }
        cR.f.cN = AUTO.Map;
        cR.f.cI = 0;
        Player.O = x2;
        Player.P = y2;
        Player.Q = 9;
    }

    public static void goToMC(int x2, int y2, int len) {
        if (cR.f.cF == 0) {
            cR.f.bf = cR.f.x;
            cR.f.bg = cR.f.y;
            AUTO.Map = MapNe.findPath(x2 / LoadMap.l, y2 / LoadMap.l, cR.f.x / LoadMap.l, cR.f.y / LoadMap.l, 200);
            if (AUTO.Map != null && AUTO.Map.length > 200) {
                AUTO.Map = null;
            }
            cR.f.cN = AUTO.Map;
            cR.f.cI = 0;
            Player.O = x2;
            Player.P = y2;
            Player.Q = 9;
        }
    }

    static {
        MapNe.buildMap();
    }
}
