/*
 * Decompiled with CFR 0.152.
 */
public class fz {
    public short a;
    public short b;
    public short c;
    public short d;
    public short e;
    public short f;
    public int g;
    public int h;
    public byte i;
    public byte j;
    public bg[] k;

    public int a() {
        if (cy.g.I > 0) {
            return cy.g.I;
        }
        return this.g;
    }

    public String[] b() {
        String[] stringArray = null;
        int n2 = 0;
        if (this.a > 0) {
            ++n2;
        }
        if (this.h > 0) {
            ++n2;
        }
        if (this.i > 0) {
            ++n2;
        }
        if (this.b > 0) {
            ++n2;
        }
        if (this.c > 0) {
            ++n2;
        }
        if (this.d > 0) {
            ++n2;
        }
        if (this.g > 0) {
            ++n2;
        }
        stringArray = new String[n2];
        n2 = 0;
        if (this.a > 0) {
            stringArray[n2++] = fr.bG + this.a;
        }
        if (this.g > 0) {
            stringArray[n2++] = fr.bH + this.g / 1000 + "s";
        }
        if (this.h > 0) {
            stringArray[n2++] = fr.bI + this.h / 1000 + "s";
        }
        if (this.i > 0) {
            stringArray[n2++] = fr.bJ + this.i;
        }
        if (this.b > 0) {
            stringArray[n2++] = fr.bK + this.b / 1000 + "s";
        }
        if (this.c > 0) {
            stringArray[n2++] = fr.bL + this.c / 10 + "%";
        }
        if (this.d > 0) {
            stringArray[n2++] = fr.bM + this.d / 10 + "%";
        }
        return stringArray;
    }
}

