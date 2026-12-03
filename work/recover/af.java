/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;

public class af {
    public static o a = new o();
    public o b = new o();
    public ag[] c;
    short[] d;

    public af(int n2, byte[] byArray) {
        this.a(n2, byArray);
    }

    public void a(int n2, byte[] byArray) {
        try {
            InputStream inputStream = null;
            inputStream = byArray != null ? new ByteArrayInputStream(byArray) : p.e("/eff_" + n2);
            if (inputStream != null) {
                int n3;
                int n4;
                int n5;
                DataInputStream dataInputStream;
                if (n2 < 34) {
                    if (!s.i) {
                        dataInputStream = new DataInputStream(inputStream);
                    } else {
                        DataInputStream dataInputStream2 = new DataInputStream(inputStream);
                        byte[] byArray2 = new byte[dataInputStream2.available()];
                        dataInputStream2.read(byArray2);
                        for (n5 = 0; n5 < byArray2.length; ++n5) {
                            byArray2[n5] = (byte)(byArray2[n5] ^ 3);
                        }
                        dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray2));
                    }
                } else {
                    dataInputStream = new DataInputStream(inputStream);
                }
                int n6 = dataInputStream.readUnsignedByte();
                for (n4 = 0; n4 < n6; ++n4) {
                    fl fl2 = new fl(dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte());
                    this.b.a("" + fl2.e, fl2);
                }
                n4 = dataInputStream.readShort();
                this.c = new ag[n4];
                for (n5 = 0; n5 < n4; ++n5) {
                    n3 = dataInputStream.readByte();
                    this.c[n5] = new ag();
                    this.c[n5].a = new cf[n3];
                    for (int i2 = 0; i2 < n3; ++i2) {
                        this.c[n5].a[i2] = new cf();
                        this.c[n5].a[i2].a = dataInputStream.readShort();
                        this.c[n5].a[i2].b = dataInputStream.readShort();
                        this.c[n5].a[i2].c = dataInputStream.readByte();
                    }
                }
                n5 = dataInputStream.readShort();
                this.d = new short[n5];
                for (n3 = 0; n3 < n5; ++n3) {
                    this.d[n3] = dataInputStream.readShort();
                }
                dataInputStream.readByte();
                dataInputStream.readByte();
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
            s.b("err effauto 2 id=" + n2);
        }
    }
}

