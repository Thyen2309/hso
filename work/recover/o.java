/*
 * Decompiled with CFR 0.152.
 */
import java.util.Enumeration;
import java.util.Hashtable;

public class o {
    public Hashtable a = new Hashtable();

    public void a() {
        this.a.clear();
    }

    public boolean a(Object object) {
        return this.a.contains(object);
    }

    public boolean b(Object object) {
        return this.a.containsKey(object);
    }

    public Object a(String string) {
        return this.a.get(string);
    }

    public int b() {
        return this.a.size();
    }

    public void a(String string, Object object) {
        if (this.a.containsKey(string)) {
            this.a.remove(string);
        }
        this.a.put(string, object);
    }

    public void c(Object object) {
        this.a.remove(object);
    }

    public Enumeration c() {
        return this.a.keys();
    }
}

