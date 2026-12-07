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
                if (LINK[n6][i2] == 0 || BAD[n6][i2] != 0 || nArray[i2] >= 0) continue;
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
                if (LINK[cur][i2] == 0 || BAD[cur][i2] != 0 || dist[i2] >= 0) continue;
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
        HsoMapGraph.add(68, 37);
        HsoMapGraph.add(19, 37);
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
    }
}

