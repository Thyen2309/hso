/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import javax.microedition.rms.RecordStore;

public final class HsoMapGraph {
    public static final int N = 92;
    public static final int MAX_LEARNED = 96;
    private static final byte[][] LINK = new byte[92][92];
    private static final byte[][] BAD = new byte[92][92];
    private static final int[] L_FROM = new int[96];
    private static final int[] L_TO = new int[96];
    private static final int[] L_X = new int[96];
    private static final int[] L_Y = new int[96];
    private static int learnedCount;
    private static boolean loaded;
    // Lop canh THAT: map da "thu hoach" danh sach cong that -> REAL[map][*].
    private static final boolean[] SEEN = new boolean[92];
    /** Thu hoach duoc coi la day du chua (moi cong deu giai duoc map dich). */
    private static final boolean[] COMPLETE = new boolean[92];
    private static final boolean[][] REAL = new boolean[92][92];
    // Dem so lan di qua cong that bi that bai (cong co that nhung vi tri/di chuyen loi).
    private static final byte[][] FAIL = new byte[92][92];
    private static boolean loaded2;
    // Canh di bang NPC/thuyen (khong phai cong map): vi du Cua Bien(19) -> Thanh pho cang(67).
    private static final boolean[][] BOAT = new boolean[92][92];

    private HsoMapGraph() {
    }

    public static void add(int n2, int n3) {
        if (!HsoMapGraph.valid(n2) || !HsoMapGraph.valid(n3)) {
            return;
        }
        HsoMapGraph.LINK[n2][n3] = 1;
        HsoMapGraph.LINK[n3][n2] = 1;
    }

    public static void markBad(int n2, int n3) {
        if (!HsoMapGraph.valid(n2) || !HsoMapGraph.valid(n3)) {
            return;
        }
        HsoMapGraph.ensureLoaded2();
        if (SEEN[n2]) {
            // Map da thu hoach: chi co REAL[n2][n3] moi la canh that.
            if (!REAL[n2][n3]) {
                return; // khong phai canh that -> khong co gi de danh dau
            }
            if (FAIL[n2][n3] < 3) {
                ++FAIL[n2][n3];
                if (FAIL[n2][n3] < 3) {
                    HsoLog.i("graph: that bai " + n2 + "-" + n3 + " lan " + FAIL[n2][n3]);
                    return; // cong co that, chi la di chuyen loi -> thu lai
                }
            }
        }
        HsoMapGraph.BAD[n2][n3] = 1;
        HsoMapGraph.BAD[n3][n2] = 1;
        HsoLog.i("graph: bo canh sai " + n2 + " - " + n3);
    }

    public static boolean valid(int n2) {
        return n2 >= 0 && n2 < 92;
    }

    public static int nextHop(int n2, int n3) {
        int n4;
        if (!HsoMapGraph.valid(n2) || !HsoMapGraph.valid(n3) || n2 == n3) {
            return -1;
        }
        int[] nArray = new int[92];
        int[] nArray2 = new int[92];
        int[] nArray3 = new int[92];
        for (n4 = 0; n4 < 92; ++n4) {
            nArray[n4] = -1;
            nArray2[n4] = -1;
        }
        n4 = 0;
        int n5 = 0;
        nArray[n2] = 0;
        nArray3[n5++] = n2;
        while (n4 < n5) {
            int n6 = nArray3[n4++];
            for (int i2 = 0; i2 < 92; ++i2) {
                if (!HsoMapGraph.usable(n6, i2) || nArray[i2] >= 0) continue;
                nArray[i2] = nArray[n6] + 1;
                int n7 = nArray2[i2] = n6 == n2 ? i2 : nArray2[n6];
                if (i2 == n3) {
                    return nArray2[i2];
                }
                nArray3[n5++] = i2;
            }
        }
        return -1;
    }

    public static boolean nameMatches(int n2, String string) {
        String[] stringArray = fr.hK;
        if (stringArray == null || n2 < 0 || n2 >= stringArray.length || string == null) {
            return false;
        }
        String string2 = HsoMapGraph.norm(stringArray[n2]);
        String string3 = HsoMapGraph.norm(string);
        if (string2.length() == 0 || string3.length() == 0) {
            return false;
        }
        if (string2.equals(string3)) {
            return true;
        }
        return string2.length() >= 4 && (string3.indexOf(string2) >= 0 || string2.indexOf(string3) >= 0);
    }

    public static int idByName(String string) {
        String[] stringArray = fr.hK;
        if (stringArray == null || string == null) {
            return -1;
        }
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            if (!HsoMapGraph.nameMatches(i2, string)) continue;
            return i2;
        }
        return -1;
    }

    /** Map ids reachable from {@code from}, nearest first (BFS over learned links). */
    public static int[] bfsOrder(int from) {
        int[] dist = new int[92];
        int[] order = new int[92];
        for (int i2 = 0; i2 < 92; ++i2) {
            dist[i2] = -1;
        }
        if (!HsoMapGraph.valid(from)) {
            return new int[0];
        }
        int head = 0;
        int tail = 0;
        dist[from] = 0;
        order[tail++] = from;
        while (head < tail) {
            int cur = order[head++];
            for (int i2 = 0; i2 < 92; ++i2) {
                if (!HsoMapGraph.usable(cur, i2) || dist[i2] >= 0) continue;
                dist[i2] = dist[cur] + 1;
                order[tail++] = i2;
            }
        }
        int[] out = new int[tail];
        System.arraycopy(order, 0, out, 0, tail);
        return out;
    }

    /** True khi map khong phai vung thanh pho/khong co quai (do thi hunt bo qua). */
    public static boolean isHuntingMap(int id) {
        if (!HsoMapGraph.valid(id)) {
            return false;
        }
        String n2 = HsoMapGraph.norm(HsoMapGraph.name(id));
        if (n2.length() == 0 || n2.startsWith("map ") || n2.startsWith("khu ")) {
            return false;
        }
        return true;
    }

    public static String name(int n2) {
        try {
            if (fr.hK != null && n2 >= 0 && n2 < fr.hK.length) {
                return fr.hK[n2];
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return "?";
    }

    private static String norm(String string) {
        if (string == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        boolean bl2 = false;
        for (int i2 = 0; i2 < string.length(); ++i2) {
            char c2 = string.charAt(i2);
            if (c2 == ' ' || c2 == '\t' || c2 == '\n' || c2 == '\r' || c2 == '-' || c2 == '_') {
                bl2 = true;
                continue;
            }
            if (bl2 && stringBuffer.length() > 0) {
                stringBuffer.append(' ');
            }
            bl2 = false;
            stringBuffer.append(c2);
        }
        return stringBuffer.toString().trim().toLowerCase();
    }

    public static void learn(int n2, int n3, int n4, int n5) {
        if (!HsoMapGraph.valid(n2) || !HsoMapGraph.valid(n3)) {
            return;
        }
        HsoMapGraph.add(n2, n3);
        REAL[n2][n3] = true;
        HsoMapGraph.BAD[n2][n3] = 0;
        HsoMapGraph.BAD[n3][n2] = 0;
        if (n4 < 0 || n5 < 0) {
            return;
        }
        for (int i2 = 0; i2 < learnedCount; ++i2) {
            if (L_FROM[i2] != n2 || L_TO[i2] != n3) continue;
            HsoMapGraph.L_X[i2] = n4;
            HsoMapGraph.L_Y[i2] = n5;
            HsoMapGraph.save();
            return;
        }
        if (learnedCount >= 96) {
            return;
        }
        HsoMapGraph.L_FROM[HsoMapGraph.learnedCount] = n2;
        HsoMapGraph.L_TO[HsoMapGraph.learnedCount] = n3;
        HsoMapGraph.L_X[HsoMapGraph.learnedCount] = n4;
        HsoMapGraph.L_Y[HsoMapGraph.learnedCount] = n5;
        ++learnedCount;
        HsoMapGraph.save();
    }

    public static boolean learnedPortal(int n2, int n3, int[] nArray) {
        HsoMapGraph.ensureLoaded();
        for (int i2 = 0; i2 < learnedCount; ++i2) {
            if (L_FROM[i2] != n2 || L_TO[i2] != n3) continue;
            nArray[0] = L_X[i2];
            nArray[1] = L_Y[i2];
            return true;
        }
        return false;
    }

    public static void ensureLoaded() {
        if (loaded) {
            return;
        }
        loaded = true;
        try {
            RecordStore recordStore = RecordStore.openRecordStore((String)"hso_graph", (boolean)true);
            if (recordStore.getNumRecords() > 0) {
                byte[] byArray = recordStore.getRecord(1);
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
                int n2 = dataInputStream.readUnsignedByte();
                for (int i2 = 0; i2 < n2 && i2 < 96; ++i2) {
                    int n3 = dataInputStream.readUnsignedByte();
                    int n4 = dataInputStream.readUnsignedByte();
                    short s2 = dataInputStream.readShort();
                    short s3 = dataInputStream.readShort();
                    if (!HsoMapGraph.valid(n3) || !HsoMapGraph.valid(n4)) continue;
                    HsoMapGraph.L_FROM[HsoMapGraph.learnedCount] = n3;
                    HsoMapGraph.L_TO[HsoMapGraph.learnedCount] = n4;
                    HsoMapGraph.L_X[HsoMapGraph.learnedCount] = s2;
                    HsoMapGraph.L_Y[HsoMapGraph.learnedCount] = s3;
                    HsoMapGraph.add(n3, n4);
                    ++learnedCount;
                }
                dataInputStream.close();
            }
            recordStore.closeRecordStore();
            HsoLog.i("graph: load " + learnedCount + " canh da hoc");
        }
        catch (Throwable throwable) {
            HsoLog.i("graph: khong doc duoc RMS (" + throwable + ")");
        }
        HsoMapGraph.ensureLoaded2();
    }

    private static void save() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(learnedCount);
            for (int i2 = 0; i2 < learnedCount; ++i2) {
                dataOutputStream.writeByte(L_FROM[i2]);
                dataOutputStream.writeByte(L_TO[i2]);
                dataOutputStream.writeShort(L_X[i2]);
                dataOutputStream.writeShort(L_Y[i2]);
            }
            dataOutputStream.close();
            byte[] byArray = byteArrayOutputStream.toByteArray();
            RecordStore recordStore = RecordStore.openRecordStore((String)"hso_graph", (boolean)true);
            if (recordStore.getNumRecords() == 0) {
                recordStore.addRecord(byArray, 0, byArray.length);
            } else {
                recordStore.setRecord(1, byArray, 0, byArray.length);
            }
            recordStore.closeRecordStore();
        }
        catch (Throwable throwable) {
            HsoLog.e("graph: save RMS: " + throwable);
        }
    }

    // ---------------- Lop canh THAT (harvest) ----------------

    /** Canh (a->b) co dung duoc khong: uu tien canh THAT khi map da thu hoach. */
    private static boolean usable(int a, int b) {
        if (a < 0 || a >= 92 || b < 0 || b >= 92) return false;
        if (BAD[a][b] != 0) return false;
        if (BOAT[a][b]) return true;
        if (SEEN[a]) return REAL[a][b];
        return LINK[a][b] != 0;
    }

    public static boolean isSeen(int id) {
        return id >= 0 && id < 92 && SEEN[id];
    }

    public static boolean isComplete(int id) {
        return id >= 0 && id < 92 && COMPLETE[id];
    }

    /** Thu hoach danh sach cong THAT cua 1 map: bo canh doan sai + ghi canh that.
     *  complete=true khi MOI cong deu giai duoc map dich (luc do moi dam bo canh doan). */
    public static void harvest(int map, int[] targets, int n, boolean complete) {
        if (!valid(map)) return;
        ensureLoaded2();
        for (int i = 0; i < n; ++i) {
            int t = targets[i];
            if (valid(t) && t != map) {
                REAL[map][t] = true;
                FAIL[map][t] = 0;
            }
        }
        if (!complete) {
            HsoLog.i("graph: harvest (partial) " + map + " -> n=" + n);
            return;
        }
        boolean[] present = new boolean[92];
        int cnt = 0;
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < n; ++i) {
            int t = targets[i];
            if (!valid(t) || t == map) continue;
            if (!present[t]) {
                present[t] = true;
                if (cnt++ > 0) sb.append(',');
                sb.append(t);
            }
        }
        SEEN[map] = true;
        COMPLETE[map] = true;
        for (int t = 0; t < 92; ++t) {
            if (t == map) continue;
            if (!present[t] && LINK[map][t] != 0 && !REAL[map][t]) {
                LINK[map][t] = 0;
                HsoLog.i("graph: drop guess " + map + "-" + t);
            }
        }
        save2();
        HsoLog.i("graph: harvest " + map + " -> [" + sb.toString() + "]");
    }

    /** BFS tren canh THAT: tra ve cac map CHUA thu hoach, gan nhat truoc. */
    public static int[] frontier(int from) {
        if (!valid(from)) return new int[0];
        ensureLoaded2();
        int[] dist = new int[92];
        int[] q = new int[92];
        for (int i = 0; i < 92; ++i) dist[i] = -1;
        int head = 0;
        int tail = 0;
        dist[from] = 0;
        q[tail++] = from;
        int[] tmp = new int[92];
        int m = 0;
        while (head < tail) {
            int cur = q[head++];
            for (int i = 0; i < 92; ++i) {
                if (!usable(cur, i) || dist[i] >= 0) continue;
                if (isHuntingMap(i) && !SEEN[i]) tmp[m++] = i;
                dist[i] = dist[cur] + 1;
                q[tail++] = i;
            }
        }
        int[] out = new int[m];
        System.arraycopy(tmp, 0, out, 0, m);
        return out;
    }

    /** Cong THAT (khong doan): a -> b di duoc bang canh da xac nhan (hoac thuyen). */
    private static boolean proven(int a, int b) {
        if (a < 0 || a >= 92 || b < 0 || b >= 92) return false;
        if (BAD[a][b] != 0) return false;
        if (BOAT[a][b]) return true;
        // REAL gom ca canh tu thu hoach day du lan thu hoach mot phan (deu la canh that).
        return REAL[a][b];
    }

    /**
     * Chon map "bien" (chua thu hoach / chua day du) gan nhat de di toi hoc them duong.
     * BFS tren CANH THAT (khong dung doan). Bo qua map da thu (tried). -1 neu khong con.
     */
    public static int pickFrontier(int from, int dst, boolean[] tried) {
        if (!valid(from)) return -1;
        ensureLoaded2();
        int[] dist = new int[92];
        int[] q = new int[92];
        for (int i = 0; i < 92; ++i) dist[i] = -1;
        int head = 0;
        int tail = 0;
        dist[from] = 0;
        q[tail++] = from;
        int best = -1;
        int bestD = 1 << 30;
        int bestTie = 1 << 30;
        while (head < tail) {
            int cur = q[head++];
            for (int i = 0; i < 92; ++i) {
                if (!proven(cur, i) || dist[i] >= 0) continue;
                dist[i] = dist[cur] + 1;
                q[tail++] = i;
                if (tried != null && tried[i]) continue;
                if (SEEN[i] && COMPLETE[i]) continue;
                String nm = name(i);
                if (nm == null || nm.length() == 0) continue;
                int tie = i - dst;
                if (tie < 0) tie = -tie;
                if (dist[i] < bestD || (dist[i] == bestD && tie < bestTie)) {
                    bestD = dist[i];
                    bestTie = tie;
                    best = i;
                }
            }
        }
        return best;
    }

    /** Mo ta ngan gon trang thai do thi cho log (seen + frontier + tried). */
    public static String describe(int cur, int dst, boolean[] tried) {
        ensureLoaded2();
        int seen = 0;
        for (int i = 0; i < 92; ++i) if (SEEN[i]) ++seen;
        StringBuffer fr = new StringBuffer();
        int n = 0;
        for (int i = 0; i < 92 && n < 12; ++i) {
            if (tried != null && tried[i]) continue;
            if (SEEN[i] && COMPLETE[i]) continue;
            String nm = name(i);
            if (nm == null || nm.length() == 0) continue;
            if (n++ > 0) fr.append(',');
            fr.append(i);
        }
        StringBuffer tr = new StringBuffer();
        int m = 0;
        if (tried != null) {
            for (int i = 0; i < 92 && m < 12; ++i) {
                if (!tried[i]) continue;
                if (m++ > 0) tr.append(',');
                tr.append(i);
            }
        }
        return "seen=" + seen + " frontier=[" + fr.toString() + "] tried=[" + tr.toString() + "]";
    }

    /** In toan bo do thi da biet ra log (1 dong/map + dong ket). */
    public static void dump() {
        ensureLoaded2();
        int seen = 0;
        int re = 0;
        int ge = 0;
        int bad = 0;
        for (int i = 0; i < 92; ++i) {
            if (SEEN[i]) ++seen;
            for (int j = 0; j < 92; ++j) {
                if (REAL[i][j]) ++re;
                if (LINK[i][j] != 0 && !REAL[i][j]) ++ge;
                if (BAD[i][j] != 0) ++bad;
            }
        }
        int[] xy = new int[2];
        for (int i = 0; i < 92; ++i) {
            boolean any = SEEN[i];
            for (int j = 0; j < 92 && !any; ++j) {
                if (REAL[i][j] || (LINK[i][j] != 0 && !REAL[i][j]) || BAD[i][j] != 0 || FAIL[i][j] != 0) any = true;
            }
            if (!any) continue;
            StringBuffer sb = new StringBuffer();
            sb.append("HSO graph dump: m=").append(i).append('(').append(ascii(name(i))).append(')')
              .append(" seen=").append(SEEN[i] ? 1 : 0)
              .append(" complete=").append(COMPLETE[i] ? 1 : 0);
            sb.append(" real=[");
            int c = 0;
            for (int j = 0; j < 92; ++j) {
                if (!REAL[i][j]) continue;
                if (c++ > 0) sb.append(',');
                sb.append(j);
                if (learnedPortal(i, j, xy)) {
                    sb.append('(').append(xy[0]).append(',').append(xy[1]).append(')');
                } else {
                    sb.append("(?,?)");
                }
            }
            sb.append("] guess=[");
            c = 0;
            for (int j = 0; j < 92; ++j) {
                if (LINK[i][j] == 0 || REAL[i][j]) continue;
                if (c++ > 0) sb.append(',');
                sb.append(j);
            }
            sb.append("] bad=[");
            c = 0;
            for (int j = 0; j < 92; ++j) {
                if (BAD[i][j] == 0) continue;
                if (c++ > 0) sb.append(',');
                sb.append(j);
            }
            sb.append("] fail=[");
            c = 0;
            for (int j = 0; j < 92; ++j) {
                if (FAIL[i][j] == 0) continue;
                if (c++ > 0) sb.append(',');
                sb.append(j).append(':').append(FAIL[i][j]);
            }
            sb.append(']');
            HsoLog.i(sb.toString());
        }
        HsoLog.i("HSO graph dump: end seen=" + seen + " real_edges=" + re
                + " guess_edges=" + ge + " bad=" + bad);
    }

    private static String ascii(String s2) {
        if (s2 == null) return "?";
        StringBuffer b = new StringBuffer();
        for (int i = 0; i < s2.length(); ++i) {
            char c = s2.charAt(i);
            b.append(c < 128 ? c : '?');
        }
        return b.toString();
    }

    // ---------------- RMS hso_graph2 (SEEN + REAL) ----------------

    private static void ensureLoaded2() {
        if (loaded2) return;
        loaded2 = true;
        try {
            RecordStore rs = RecordStore.openRecordStore("hso_graph2", true);
            if (rs.getNumRecords() > 0) {
                byte[] b = rs.getRecord(1);
                DataInputStream in = new DataInputStream(new ByteArrayInputStream(b));
                int maps = in.readUnsignedByte();
                for (int i = 0; i < maps; ++i) {
                    int map = in.readUnsignedByte();
                    int c = in.readUnsignedByte();
                    if (!valid(map)) {
                        for (int k = 0; k < c; ++k) in.readUnsignedByte();
                        continue;
                    }
                    SEEN[map] = true;
                    COMPLETE[map] = true;
                    for (int k = 0; k < c; ++k) {
                        int t = in.readUnsignedByte();
                        if (valid(t)) REAL[map][t] = true;
                    }
                }
                in.close();
                HsoLog.i("graph: load2 xong (seed seen maps)");
            }
            rs.closeRecordStore();
        } catch (Throwable t) {
            // ignore
        }
    }

    private static void save2() {
        try {
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            DataOutputStream out = new DataOutputStream(bos);
            int maps = 0;
            for (int i = 0; i < 92; ++i) if (SEEN[i]) ++maps;
            out.writeByte(maps);
            for (int i = 0; i < 92; ++i) {
                if (!SEEN[i]) continue;
                out.writeByte(i);
                int c = 0;
                for (int t = 0; t < 92; ++t) if (REAL[i][t]) ++c;
                out.writeByte(c);
                for (int t = 0; t < 92; ++t) if (REAL[i][t]) out.writeByte(t);
            }
            out.close();
            byte[] b = bos.toByteArray();
            RecordStore rs = RecordStore.openRecordStore("hso_graph2", true);
            if (rs.getNumRecords() == 0) rs.addRecord(b, 0, b.length);
            else rs.setRecord(1, b, 0, b.length);
            rs.closeRecordStore();
        } catch (Throwable t) {
            HsoLog.e("graph: save2: " + t);
        }
    }

    /** Xoa du lieu da hoc + da thu hoach (de test lai tu dau). */
    public static void resetLearned() {
        for (int i = 0; i < 92; ++i) {
            SEEN[i] = false;
            COMPLETE[i] = false;
            for (int j = 0; j < 92; ++j) {
                REAL[i][j] = false;
                FAIL[i][j] = 0;
            }
        }
        loaded2 = true;
        save2();
        HsoLog.i("graph: reset learned");
    }

    static {
        HsoMapGraph.add(0, 1);
        HsoMapGraph.add(1, 2);
        HsoMapGraph.add(1, 3);
        HsoMapGraph.add(1, 7);
        HsoMapGraph.add(1, 50);
        HsoMapGraph.add(3, 4);
        HsoMapGraph.add(4, 5);
        HsoMapGraph.add(5, 6);
        HsoMapGraph.add(7, 8);
        HsoMapGraph.add(7, 11);
        HsoMapGraph.add(7, 15);
        HsoMapGraph.add(8, 9);
        HsoMapGraph.add(9, 10);
        HsoMapGraph.add(11, 12);
        HsoMapGraph.add(12, 13);
        HsoMapGraph.add(13, 14);
        HsoMapGraph.add(15, 16);
        HsoMapGraph.add(15, 18);
        HsoMapGraph.add(16, 17);
        HsoMapGraph.add(18, 25);
        HsoMapGraph.add(18, 15);
        HsoMapGraph.add(19, 24);
        HsoMapGraph.add(19, 47);
        HsoMapGraph.add(20, 23);
        HsoMapGraph.add(20, 34);
        HsoMapGraph.add(21, 24);
        HsoMapGraph.add(21, 37);
        HsoMapGraph.add(22, 24);
        HsoMapGraph.add(22, 42);
        HsoMapGraph.add(23, 24);
        HsoMapGraph.add(25, 26);
        HsoMapGraph.add(25, 33);
        HsoMapGraph.add(26, 27);
        HsoMapGraph.add(27, 28);
        HsoMapGraph.add(29, 30);
        HsoMapGraph.add(29, 35);
        HsoMapGraph.add(30, 31);
        HsoMapGraph.add(31, 32);
        HsoMapGraph.add(33, 34);
        HsoMapGraph.add(33, 35);
        HsoMapGraph.add(33, 36);
        HsoMapGraph.add(34, 82);
        HsoMapGraph.add(37, 38);
        HsoMapGraph.add(38, 39);
        HsoMapGraph.add(39, 40);
        HsoMapGraph.add(40, 41);
        HsoMapGraph.add(41, 51);
        HsoMapGraph.add(42, 43);
        HsoMapGraph.add(43, 44);
        HsoMapGraph.add(44, 45);
        HsoMapGraph.add(45, 52);
        HsoMapGraph.add(52, 62);
        HsoMapGraph.add(53, 54);
        HsoMapGraph.add(55, 56);
        HsoMapGraph.add(57, 58);
        HsoMapGraph.add(59, 60);
        HsoMapGraph.add(32, 57);
        HsoMapGraph.add(58, 54);
        HsoMapGraph.add(56, 60);
        HsoMapGraph.add(59, 14);
        HsoMapGraph.add(83, 87);
        HsoMapGraph.add(84, 87);
        HsoMapGraph.add(85, 87);
        HsoMapGraph.add(86, 87);
        HsoMapGraph.add(67, 19);
        HsoMapGraph.add(67, 68);
        // 37 that ra chi noi "Doi Cat"(21) va "Con Duong hiem tro"(38); 37-68 va 37-19 la doan sai.
        // harvest se tu bo cac canh doan sai khi map duoc thu hoach.
        HsoMapGraph.add(63, 64);
        HsoMapGraph.add(63, 65);
        HsoMapGraph.add(63, 70);
        HsoMapGraph.add(63, 72);
        HsoMapGraph.add(64, 66);
        HsoMapGraph.add(64, 70);
        HsoMapGraph.add(64, 71);
        HsoMapGraph.add(65, 68);
        HsoMapGraph.add(66, 69);
        HsoMapGraph.add(67, 69);
        HsoMapGraph.add(67, 70);
        HsoMapGraph.add(71, 73);
        HsoMapGraph.add(72, 73);
        HsoMapGraph.add(73, 74);
        HsoMapGraph.add(74, 75);
        HsoMapGraph.add(75, 76);
        HsoMapGraph.add(76, 77);
        HsoMapGraph.add(77, 78);
        HsoMapGraph.add(78, 79);
        // Di thuyen: NPC "Mr Haku" o Cua Bien (19) <-> Thanh pho cang (67).
        HsoMapGraph.BOAT[19][67] = true;
        HsoMapGraph.BOAT[67][19] = true;
    }
}

