/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.OutputStream;

public class gj
implements Runnable {
    public static t a = new t("SaveImageRMS vecSaveImage");
    public static t b = new t("SaveImageRMS vecSaveCharPart");

    public void run() {
        while (true) {
            Object object;
            boolean bl2 = false;
            while (b.a() > 0) {
                bl2 = true;
                object = (fk)b.a(0);
                try {
                    fa.a("img_data_char_" + ((fk)object).c + "_" + ((fk)object).d, ((fk)object).a().toByteArray());
                }
                catch (Exception exception) {
                    // empty catch block
                }
                b.b(0);
            }
            if (bl2) {
                object = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream((OutputStream)object);
                try {
                    dataOutputStream.writeShort(er.Q);
                    fa.a("isIndexPart", ((ByteArrayOutputStream)object).toByteArray());
                    dataOutputStream.close();
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
            if (a.a() <= 0) break;
            try {
                object = (cs)a.a(0);
                cb.a(((cs)object).b, ((cs)object).a);
                a.b(0);
            }
            catch (Exception exception) {}
        }
    }

    public void a() {
        new Thread(this).start();
    }
}

