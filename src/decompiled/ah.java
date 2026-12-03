/*
 * Decompiled with CFR 0.152.
 */
public class ah
extends z {
    public static boolean b(int n2) {
        if (n2 < 0 || ac.bm == null || n2 >= ac.bm.length) {
            return false;
        }
        byte[] byArray = ac.bm[n2];
        return byArray != null && byArray.length >= 3 && (byArray[0] & 0xFF) > 0 && (byArray[1] & 0xFF) > 0 && (byArray[2] & 0xFF) > 0;
    }

    public ah(int n2, int n3, int n4, int n5) {
        super(ah.b(n2) ? 58 : -1, n3, n4, n5, (byte)-1, n2);
        if (!ah.b(n2)) {
            this.ds = true;
            return;
        }
        this.do.a = ac.bm[n2][0] & 0xFF;
        this.do.b = ac.bm[n2][1] & 0xFF;
        this.do.c = ac.bm[n2][2] & 0xFF;
    }
}

