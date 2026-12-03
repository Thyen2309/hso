/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public class t {
    private Vector a;
    private String b;

    public t() {
        this.a = new Vector();
        this.b = "EffectManager";
    }

    public t(String string) {
        this.a = new Vector();
        this.b = string;
    }

    public t(Vector vector) {
        this.a = vector;
        this.b = "No Name";
    }

    public void a(Object object) {
        this.a.addElement(object);
    }

    public boolean b(Object object) {
        return this.a.contains(object);
    }

    public int a() {
        if (this.a == null) {
            return 0;
        }
        return this.a.size();
    }

    public Object a(int n2) {
        if (n2 > -1 && n2 < this.a.size()) {
            return this.a.elementAt(n2);
        }
        return null;
    }

    public void a(Object object, int n2) {
        if (n2 > -1 && n2 < this.a.size()) {
            this.a.setElementAt(object, n2);
        }
    }

    public int c(Object object) {
        return this.a.indexOf(object);
    }

    public void b(int n2) {
        if (n2 > -1 && n2 < this.a.size()) {
            this.a.removeElementAt(n2);
        }
    }

    public void d(Object object) {
        this.a.removeElement(object);
    }

    public void b() {
        this.a.removeAllElements();
    }

    public void b(Object object, int n2) {
        this.a.insertElementAt(object, n2);
    }

    public Object c() {
        return this.a.firstElement();
    }

    public Object d() {
        return this.a.lastElement();
    }
}

