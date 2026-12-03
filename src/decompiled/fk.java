/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.OutputStream;

public class fk {
    public p a;
    public int b = -1;
    public byte c;
    public short d;
    public short e;
    public long f = 0L;
    public byte[] g = null;
    public byte[] h = null;

    public fk() {
    }

    public fk(byte[] byArray, byte[] byArray2, byte by2, short s2, short s3) {
        this.h = byArray;
        this.b = 0;
        this.g = byArray2;
        this.c = by2;
        this.d = s2;
        this.e = s3;
    }

    public fk(p p2, byte[] byArray) {
        this.a = p2;
        this.b = 0;
        this.g = byArray;
    }

    public ByteArrayOutputStream a() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeShort(this.e);
            dataOutputStream.writeInt(this.h.length);
            ((OutputStream)dataOutputStream).write(this.h);
            dataOutputStream.writeShort(this.g.length);
            ((OutputStream)dataOutputStream).write(this.g);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return byteArrayOutputStream;
    }
}

