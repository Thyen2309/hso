/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import javax.microedition.io.Connector;
import javax.microedition.io.SocketConnection;

public class q {
    SocketConnection a;

    public q(String string, int n2) {
        try {
            this.a = (SocketConnection)Connector.open((String)("socket://" + string + ":" + n2));
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    public void a() {
        try {
            if (this.a != null) {
                this.a.close();
            }
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    public void a(boolean bl2) {
    }

    public DataOutputStream b() {
        try {
            return this.a.openDataOutputStream();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return null;
        }
    }

    public DataInputStream c() {
        try {
            return this.a.openDataInputStream();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return null;
        }
    }
}

