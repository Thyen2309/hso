/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;

public class gm {
    public byte a;
    private ByteArrayOutputStream b = null;
    private DataOutputStream c = null;
    private ByteArrayInputStream d = null;
    private DataInputStream e = null;

    public gm() {
    }

    public gm(int n2) {
        this.a = (byte)n2;
        this.b = new ByteArrayOutputStream();
        this.c = new DataOutputStream(this.b);
    }

    public gm(byte by2) {
        this.a = by2;
        this.b = new ByteArrayOutputStream();
        this.c = new DataOutputStream(this.b);
    }

    public gm(byte by2, byte[] byArray) {
        this.a = by2;
        this.d = new ByteArrayInputStream(byArray);
        this.e = new DataInputStream(this.d);
    }

    public byte[] a() {
        return this.b.toByteArray();
    }

    public DataInputStream b() {
        return this.e;
    }

    public DataOutputStream c() {
        return this.c;
    }

    public void d() {
    }
}

