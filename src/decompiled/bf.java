/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;

public class bf
extends ez {
    public int a = -1;
    public int b = -5;
    public int c = -2;
    public int d = 0;
    public int e = 0;
    eo f = new eo(fr.af, 0, this);
    eo g = new eo(fr.hf, 0, this);
    public static final byte h = 0;
    public static final byte i = 1;
    public static final byte j = 0;
    public static final byte k = 1;
    public static final byte l = -1;
    public static final byte m = 0;
    public static final byte n = 1;
    public static final byte o = 2;
    public static final byte p = 3;
    public static final byte q = 4;
    public static final byte r = 5;
    public static final byte s = 6;
    public static final byte t = 7;
    public static final byte u = 8;
    public fo v;
    public fe w;
    String[] x;
    public static int[] y = new int[]{-13427660, -16788};
    boolean z;

    public void a() {
        this.f.a = fr.af;
        this.g.a = fr.hf;
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                ++this.b;
                this.e();
                break;
            }
            case 1: {
                er.m();
                this.v = null;
                this.a = -1;
                this.b = 0;
                this.e();
                this.b();
            }
        }
    }

    public void a(byte[] byArray) {
        if (byArray == null) {
            this.a = 0;
            this.b = -5;
        }
    }

    public void b(byte[] byArray) {
        this.v = null;
        if (byArray == null) {
            this.a = 0;
            this.b = -5;
            return;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
        try {
            this.a = dataInputStream.readByte();
            this.b = dataInputStream.readByte();
        }
        catch (Exception exception) {
            this.a = -1;
            this.b = 0;
        }
        if (er.b != er.f) {
            this.e();
        }
    }

    public void b() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeByte(this.a);
            dataOutputStream.writeByte(this.b);
            fa.a((byte)1, byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void a(byte by2, byte by3) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeByte(by2);
            dataOutputStream.writeByte(by3);
            fa.a((byte)1, byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void c() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeByte(0);
            fa.a((byte)2, byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void d() {
        ++this.a;
        this.b = 0;
    }

    public void e() {
        if (er.u.m != 0) {
            return;
        }
        if (cy.aa) {
            return;
        }
        this.f.a = fr.af;
        this.c = -2;
        if (this.f()) {
            this.b();
        }
        if (!er.L && !a.a) {
            if (this.a == 0 && this.b == 1) {
                this.a = 0;
                this.b = 2;
                this.b();
            }
            if (this.a == 1 && this.b == 8) {
                this.a = 1;
                this.b = 9;
                this.b();
            }
            if (this.a == 2 && this.b == 6) {
                this.a = 2;
                this.b = 7;
                this.b();
            }
            if (this.a == 2 && this.b == 11) {
                this.a = 4;
                this.b = 9;
                this.b();
            }
            if (this.a == 7 && this.b == 1) {
                this.a = 8;
                this.b = 0;
                this.b();
            }
            if (this.a == 6 && this.b == 1) {
                this.a = 6;
                this.b = 2;
                this.b();
            }
        }
        String[][] stringArray = fr.hP;
        if (er.I) {
            block0 : switch (this.a) {
                case 0: {
                    if (this.b == 2) {
                        er.m();
                        if (this.b < fr.hQ[this.a].length && fr.hQ[this.a][this.b].length() > 0) {
                            dz dz2 = new dz();
                            dz2.a(fr.hQ[this.a][this.b], this.f, dh.p - 45, dh.q - dh.x - 5, 2, false, 90);
                            er.x = dz2;
                        }
                        return;
                    }
                    if (this.b != 3) break;
                    stringArray = fr.hQ;
                    break;
                }
                case 1: {
                    if (this.b == 0) {
                        er.m();
                        if (this.b < fr.hQ[this.a].length && fr.hQ[this.a][this.b].length() > 0) {
                            dz dz3 = new dz();
                            dz3.a(fr.hQ[this.a][this.b], this.f, dh.al - 40, dh.am - 40, 2, false, 80);
                            er.x = dz3;
                        }
                        return;
                    }
                    if (this.b == 8) {
                        er.m();
                        if (this.b < fr.hQ[this.a].length && fr.hQ[this.a][this.b].length() > 0) {
                            dz dz4 = new dz();
                            dz4.a(fr.hQ[this.a][this.b], this.f, dh.ab[0][0], dh.ab[0][1] + 22, 3, false, 90);
                            er.x = dz4;
                        }
                        return;
                    }
                    if (this.b != 9) break;
                    er.m();
                    if (this.b < fr.hQ[this.a].length && fr.hQ[this.a][this.b].length() > 0) {
                        this.v = new fo();
                        this.v.c = dh.ab[0][0];
                        this.v.g = 80;
                        this.x = m.w.b(fr.hQ[this.a][this.b], this.v.g);
                        this.v.h = this.x.length * er.aj;
                        this.v.d = dh.ab[0][1] + 22 + this.v.h;
                        this.v.q = 3;
                        this.v.o = 1;
                        this.v.r = 1;
                    }
                    return;
                }
                case 2: {
                    switch (this.b) {
                        case 2: 
                        case 3: 
                        case 7: {
                            stringArray = fr.hQ;
                            break block0;
                        }
                        case 4: 
                        case 9: 
                        case 10: {
                            er.m();
                            if (this.b < fr.hQ[this.a].length && fr.hQ[this.a][this.b].length() > 0) {
                                this.v = new fo();
                                this.v.c = dx.a().D + dx.aa + dx.ab * 4;
                                this.v.g = 80;
                                this.x = m.w.b(fr.hQ[this.a][this.b], this.v.g);
                                this.v.h = this.x.length * er.aj;
                                this.v.d = dx.a().E + er.af / 5 + dx.aa * 2 + this.v.h;
                                this.v.q = 3;
                                this.v.o = 1;
                                this.v.r = 1;
                            }
                            this.c = 0;
                            return;
                        }
                    }
                    break;
                }
                case 3: {
                    switch (this.b) {
                        case 4: {
                            if (!er.L && !a.a) {
                                er.m();
                                int n2 = 3;
                                for (int i2 = 0; i2 < ax.ai.a(); ++i2) {
                                    bh bh2 = (bh)ax.ai.a(i2);
                                    if (bh2.u != 3) continue;
                                    n2 = i2 + 1;
                                    break;
                                }
                                s.b("index " + n2);
                                if (this.b < fr.hQ[this.a].length && fr.hQ[this.a][this.b].length() > 0) {
                                    this.v = new fo();
                                    this.v.c = dx.a().D + dx.aa * n2 - 40 + dx.ab * 4;
                                    this.v.g = 80;
                                    this.x = m.w.b(fr.hQ[this.a][this.b], this.v.g);
                                    this.v.h = this.x.length * er.aj;
                                    this.v.d = dx.a().E + er.af / 5 + dx.aa * 2 + this.v.h;
                                    this.v.q = 5;
                                    this.v.o = 1;
                                    this.v.r = 1;
                                }
                                this.c = 0;
                            } else {
                                er.m();
                                if (this.b < fr.hQ[this.a].length && fr.hQ[this.a][this.b].length() > 0) {
                                    this.v = new fo();
                                    this.v.c = dx.a().D + dx.aa * 3 - 40 + dx.ab * 4;
                                    this.v.g = 80;
                                    this.x = m.w.b(fr.hQ[this.a][this.b], this.v.g);
                                    this.v.h = this.x.length * er.aj;
                                    this.v.d = dx.a().E + er.af / 5 + dx.aa * 2 + this.v.h;
                                    this.v.q = 5;
                                    this.v.o = 1;
                                    this.v.r = 1;
                                }
                                this.c = 0;
                            }
                            return;
                        }
                        case 8: {
                            stringArray = fr.hQ;
                        }
                    }
                    break;
                }
                case 4: {
                    if (this.b != 9) break;
                    er.m();
                    if (this.b < fr.hQ[this.a].length && fr.hQ[this.a][this.b].length() > 0) {
                        this.v = new fo();
                        this.v.c = dm.h;
                        this.v.d = dm.i - eo.x;
                        this.v.g = 80;
                        this.x = m.w.b(fr.hQ[this.a][this.b], this.v.g);
                        this.v.h = this.x.length * er.aj;
                        this.v.q = 0;
                        this.v.o = 1;
                        this.v.r = 1;
                    }
                    this.c = -1;
                    return;
                }
                case 5: {
                    switch (this.b) {
                        case 1: {
                            er.m();
                            if (this.b < fr.hQ[this.a].length && fr.hQ[this.a][this.b].length() > 0) {
                                dz dz5 = new dz();
                                dz5.a(fr.hQ[this.a][this.b], this.f, er.ae - 96, er.v.b * gh.c + 16, 5, false, 90);
                                er.x = dz5;
                            }
                            return;
                        }
                        case 2: {
                            er.m();
                            if (this.b < fr.hQ[this.a].length && fr.hQ[this.a][this.b].length() > 0) {
                                dz dz6 = new dz();
                                dz6.a(fr.hQ[this.a][this.b], this.f, er.ae - 96, er.v.b * gh.c + 16, 6, false, 90);
                                er.x = dz6;
                            }
                            er.v.a(51, 2, er.u.m);
                            return;
                        }
                        case 4: {
                            er.m();
                            if (this.b < fr.hQ[this.a].length && fr.hQ[this.a][this.b].length() > 0) {
                                dz dz7 = new dz();
                                dz7.a(fr.hQ[this.a][this.b], this.f, er.ae - er.v.a * gh.c - 96, 45, 4, false, 90);
                                er.x = dz7;
                            }
                            return;
                        }
                        case 5: {
                            er.m();
                            if (this.b < fr.hQ[this.a].length && fr.hQ[this.a][this.b].length() > 0) {
                                dz dz8 = new dz();
                                dz8.a(fr.hQ[this.a][this.b], this.f, dh.ab[3][0] - 96 + 25, dh.ab[3][1] - 10, 1, false, 90);
                                er.x = dz8;
                            }
                            return;
                        }
                        case 6: {
                            er.m();
                            if (this.b < fr.hQ[this.a].length && fr.hQ[this.a][this.b].length() > 0) {
                                dz dz9 = new dz();
                                dz9.a(fr.hQ[this.a][this.b], this.f, dh.ab[2][0] - 96 + 25, dh.ab[2][1] - 10, 1, false, 90);
                                er.x = dz9;
                            }
                            return;
                        }
                        case 7: {
                            er.m();
                            if (this.b < fr.hQ[this.a].length && fr.hQ[this.a][this.b].length() > 0) {
                                dz dz10 = new dz();
                                dz10.a(fr.hQ[this.a][this.b], this.f, dh.ab[1][0], dh.ab[1][1] + 45, 3, false, 90);
                                er.x = dz10;
                            }
                            return;
                        }
                    }
                    break;
                }
                case 6: {
                    if (this.b != 2) break;
                    er.m();
                    if (this.b < fr.hQ[this.a].length && fr.hQ[this.a][this.b].length() > 0) {
                        this.v = new fo();
                        this.v.c = dh.ab[0][0];
                        this.v.g = 80;
                        this.x = m.w.b(fr.hQ[this.a][this.b], this.v.g);
                        this.v.h = this.x.length * er.aj;
                        this.v.d = dh.ab[0][1] + this.v.h + 22;
                        this.v.q = 3;
                        this.v.o = 1;
                        this.v.r = 1;
                    }
                    return;
                }
                case 7: {
                    switch (this.b) {
                        case 6: 
                        case 9: {
                            stringArray = fr.hQ;
                        }
                    }
                    break;
                }
                case 8: {
                    if (this.b != 7) break;
                    stringArray = fr.hQ;
                    break;
                }
                case 9: {
                    if (this.b != 1 && this.b != 5) break;
                    stringArray = fr.hQ;
                }
            }
        }
        switch (this.a) {
            case 0: {
                this.a(stringArray);
                break;
            }
            case 1: {
                this.b(stringArray);
                break;
            }
            case 2: {
                this.k(stringArray);
                break;
            }
            case 3: {
                this.c(stringArray);
                break;
            }
            case 4: {
                this.d(stringArray);
                break;
            }
            case 5: {
                this.e(stringArray);
                break;
            }
            case 6: {
                this.f(stringArray);
                break;
            }
            case 7: {
                this.g(stringArray);
                break;
            }
            case 8: {
                this.l(stringArray);
                break;
            }
            case 9: {
                this.h(stringArray);
            }
        }
    }

    public boolean f() {
        switch (this.a) {
            case 0: {
                if (this.b != 0) break;
                return true;
            }
            case 1: {
                if (this.b != 1 && this.b != 9) break;
                return true;
            }
            case 2: {
                if (this.b != 4 && this.b != 9) break;
                return true;
            }
            case 3: {
                if (this.b != 4 && this.b != 8) break;
                return true;
            }
            case 5: {
                if (this.b != 0 && this.b != 8) break;
                return true;
            }
            case 6: {
                if (this.b != 2 && this.b != 0) break;
                return true;
            }
            case 7: {
                if (this.b != 6 && this.b != 9) break;
                return true;
            }
            case 8: {
                if (this.b != 7 && this.b != 10) break;
                return true;
            }
            case 9: {
                if (this.b != 1 && this.b != 7) break;
                return true;
            }
        }
        return false;
    }

    public boolean c_(int n2, int n3) {
        return this.a == n2 && this.b == n3;
    }

    public void g() {
        if (this.a >= 0) {
            if (this.e > 0) {
                --this.e;
                if (this.e == 1) {
                    if (er.x == null && er.y == null) {
                        this.e();
                    } else {
                        this.e = 20;
                    }
                }
            }
            switch (this.a) {
                case 0: {
                    if (this.b == -4 || this.b == -2) {
                        ++this.d;
                        if (er.x != null) {
                            er.m();
                            this.e = -1;
                        }
                        if (cy.g.dl == null && this.d > 10) {
                            ++this.b;
                            this.e();
                        }
                    }
                    if (this.b == -3) {
                        if (er.x != null) {
                            er.m();
                        }
                        ++this.d;
                        if (this.d > 60) {
                            ++this.b;
                            this.e();
                            this.d = 0;
                        }
                    }
                    if (this.b != 5 || this.v == null || fa.f(cy.g.bg - this.v.c) >= 10 || fa.f(cy.g.bh - this.v.d) >= 10) break;
                    this.v = null;
                    this.d();
                    this.e();
                    break;
                }
                case 2: {
                    if (er.t.a || this.b != 10) break;
                    this.b = 9;
                    break;
                }
                case 5: {
                    if (this.b != 0) break;
                    ++this.d;
                    if (this.d < 20) break;
                    ++this.b;
                    this.e();
                }
            }
        }
    }

    public void a(n n2) {
        if (this.a != 2 && this.a != 3 && this.a != 4 && this.a != 7 && this.a != 8 && (this.a != 9 || this.b == 0) && this.v != null && this.v.o == 0 && this.w != null) {
            this.w.b(er.at / 2 % this.w.c, this.v.c, this.v.d, 0, 3, n2);
        }
    }

    public void c(n n2) {
        if (this.a != 2 && this.a != 3 && this.a != 4 && this.a != 7 && this.a != 8 && (this.a != 9 || this.b == 0) && this.v != null && this.v.o == 1) {
            if (this.v.r == 0) {
                if (this.w != null) {
                    this.w.b(er.at / 2 % this.w.c, this.v.c, this.v.d, 0, 3, n2);
                }
            } else if (this.v.r == 1) {
                bf.a(n2, this.v.c, this.v.d, this.v.g, this.v.h, this.v.q, this.x);
            }
        }
    }

    public int i() {
        switch (this.a) {
            case 1: {
                if (this.b != 9) break;
                return 0;
            }
            case 2: {
                if (this.b == 4) {
                    return 0;
                }
                if (this.b == 9) {
                    return 1;
                }
                if (this.b != 10) break;
                return 4;
            }
            case 3: {
                if (this.b != 4) break;
                return 0;
            }
            case 6: {
                if (this.b != 2) break;
                return 0;
            }
        }
        return -1;
    }

    public void a(n n2, ax ax2, byte by2) {
        if (this.c != by2 && this.c != -1) {
            return;
        }
        switch (this.a) {
            case 2: {
                if (!(er.L || a.a || this.b != 4 && this.b != 9)) {
                    return;
                }
                if (this.b != 4 && this.b != 9 || ax2 == null || ax2.u != 4 || ax2.O != 0 || this.v == null) break;
                er.a(n2);
                bf.a(n2, this.v.c, this.v.d, this.v.g, this.v.h, this.v.q, this.x);
                break;
            }
            case 3: {
                if (this.b == 4 && ax2 != null && ax2.u == 3 && ax2.ab == 6 && this.v != null) {
                    er.a(n2);
                    bf.a(n2, this.v.c, this.v.d, this.v.g, this.v.h, this.v.q, this.x);
                }
                if (this.b != 8 || this.v == null) break;
                er.a(n2);
                bf.a(n2, this.v.c, this.v.d, this.v.g, this.v.h, this.v.q, this.x);
                break;
            }
            case 4: {
                if (this.b != 9 || this.v == null) break;
                er.a(n2);
                bf.a(n2, this.v.c, this.v.d, this.v.g, this.v.h, this.v.q, this.x);
                break;
            }
            case 7: {
                if (this.b != 6 && this.b != 9 || this.v == null) break;
                er.a(n2);
                bf.a(n2, this.v.c, this.v.d, this.v.g, this.v.h, this.v.q, this.x);
                break;
            }
            case 8: {
                if (this.b != 7 || this.v == null) break;
                er.a(n2);
                bf.a(n2, this.v.c, this.v.d, this.v.g, this.v.h, this.v.q, this.x);
                break;
            }
            case 9: {
                if (this.b != 1 || this.v == null) break;
                er.a(n2);
                bf.a(n2, this.v.c, this.v.d, this.v.g, this.v.h, this.v.q, this.x);
            }
        }
    }

    public static void a(n n2, int n3, int n4, int n5, int n6, int n7, String[] stringArray) {
        int n8 = n4 - n6;
        int n9 = n3;
        n2.a(y[0]);
        n2.c(n9 - 3, n8, n5 + 6, n6, false);
        n2.c(n9, n8 - 3, n5, n6 + 6, false);
        n2.a(y[1]);
        n2.c(n9 - 2, n8 - 2, n5 + 4, n6 + 4, false);
        n2.a(ea.j[0], 0, 0, 3, 3, 0, n9 - 3, n8 - 3, 0, false);
        n2.a(ea.j[0], 0, 3, 3, 3, 0, n9 + n5, n8 - 3, 0, false);
        n2.a(ea.j[0], 0, 9, 3, 3, 0, n9 - 3, n8 + n6, 0, false);
        n2.a(ea.j[0], 0, 6, 3, 3, 0, n9 + n5, n8 + n6, 0, false);
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            m.w.a(n2, stringArray[i2], n9 + n5 / 2, n8 + 1 + i2 * er.aj, 2, false);
        }
        switch (n7) {
            case 0: {
                n2.a(ez.hf, n3, n4 + 2 + er.at / 2 % 4, 0, false);
                break;
            }
            case 1: {
                n2.a(ez.hf, n3 + n5, n4 + 2 + er.at / 2 % 4, 24, false);
                break;
            }
            case 2: {
                if (!(er.L || a.a || cy.s.a != 8 || cy.s.b != 3 && cy.s.b != 2)) {
                    return;
                }
                n2.a(ez.hf, n3 + n5 / 2, n4 + 2 + er.at / 2 % 4, 17, false);
                break;
            }
            case 3: {
                n2.a(ez.hf, 0, 0, 12, 16, 1, n3, n4 - n6 - 20 + 2 + er.at / 2 % 4, 0, false);
                break;
            }
            case 4: {
                n2.a(ez.hf, 0, 0, 12, 16, 1, n3 + n5, n4 - n6 - 20 + 2 + er.at / 2 % 4, 24, false);
                break;
            }
            case 5: {
                n2.a(ez.hf, 0, 0, 12, 16, 1, n3 + n5 / 2, n4 - n6 - 20 + 2 + er.at / 2 % 4, 17, false);
                break;
            }
            case 7: {
                n2.a(ez.hf, 0, 0, 12, 16, 5, n3 + er.at / 2 % 4, n4 - n6 / 2, 10, false);
                break;
            }
            case 8: {
                n2.a(ez.hf, 0, 0, 12, 16, 4, n3 + n5 + 1 + er.at / 2 % 4, n4 - n6 / 2, 6, false);
            }
        }
    }

    public void a(String[][] stringArray) {
        switch (this.b) {
            case -5: {
                break;
            }
            case -4: {
                this.d = 0;
                this.c();
                cm.m = true;
                cy.g.dl = null;
                cy.g.ad();
                cy.g.bn = cy.g.bg;
                cy.g.bo = cy.g.bh;
                cy.g.cG = 0;
                cy.g.cH = 0;
                cy.g.dl = er.e.a(10, 16, cy.g.bg / ge.C, cy.g.bh / ge.C, 40);
                break;
            }
            case -3: {
                cm.m = true;
                cy.g.dl = null;
                cy.g.ad();
                cy.g.dc = 2;
                cy.g.da = "...";
                this.d = 0;
                break;
            }
            case -2: {
                this.d = 0;
                cm.m = true;
                cy.g.ad();
                cy.g.bn = cy.g.bg;
                cy.g.bo = cy.g.bh;
                cy.g.cG = 0;
                cy.g.cH = 0;
                cy.g.dl = er.e.a(24 + fa.h(3), 21 + fa.h(3), cy.g.bg / ge.C, cy.g.bh / ge.C, 40);
                break;
            }
            case -1: {
                t t2 = new t("MainHelp menu");
                t2.a(this.g);
                eo eo2 = new eo(fr.hg, 1, this);
                t2.a(eo2);
                er.a(fr.dQ, t2);
                break;
            }
            case 4: {
                int n2;
                int n3;
                int n4;
                if (cm.m) {
                    cm.m = false;
                }
                if (!cm.n) {
                    cm.n = true;
                }
                if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
                    n4 = er.ae - 30;
                    if (n4 > 200) {
                        n4 = 200;
                    }
                    n3 = er.ag - n4 / 2;
                    n2 = er.af - er.ai * 2;
                    dz dz2 = new dz();
                    dz2.a(stringArray[this.a][this.b], this.f, n3, n2, -1, false, n4);
                    er.x = dz2;
                }
                n4 = 80;
                n3 = 0;
                n2 = 0;
                do {
                    ++n3;
                    int n5 = cy.g.bg + fa.c(40, n4);
                    int n6 = cy.g.bh + fa.c(40, n4);
                    int n7 = er.u.a(n5, n6);
                    if (cy.e(n5, n6) && n7 != -1 && n7 != 1) {
                        n2 = 1;
                        this.v = new fo();
                        this.v.c = n5;
                        this.v.d = n6;
                        this.v.o = 0;
                        this.v.r = 0;
                        this.w = dh.I;
                    }
                    if (n3 <= 10) continue;
                    n4 += 10;
                    n3 = 0;
                } while (n2 == 0);
                break;
            }
            case 5: {
                er.m();
                break;
            }
            default: {
                er.m();
                this.j(stringArray);
            }
        }
    }

    public void b(String[][] stringArray) {
        switch (this.b) {
            case 2: {
                er.m();
                break;
            }
            case 5: {
                er.m();
                break;
            }
            case 9: {
                er.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                this.v = new fo();
                this.v.c = 3;
                this.v.d = er.af - er.ai - 14;
                this.v.g = 80;
                this.x = m.w.b(stringArray[this.a][this.b], this.v.g);
                this.v.h = this.x.length * er.aj;
                this.v.q = 2;
                this.v.o = 1;
                this.v.r = 1;
                break;
            }
            default: {
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                int n2 = er.ae - 30;
                if (n2 > 200) {
                    n2 = 200;
                }
                int n3 = er.ag - n2 / 2;
                int n4 = er.af - er.ai * 2;
                dz dz2 = new dz();
                dz2.a(stringArray[this.a][this.b], this.f, n3, n4, -1, false, n2);
                er.x = dz2;
            }
        }
    }

    private void k(String[][] stringArray) {
        switch (this.b) {
            case 0: {
                er.m();
                this.a(0, stringArray);
                break;
            }
            case 1: {
                er.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dz dz2 = new dz();
                dz2.a(stringArray[this.a][this.b], this.f, dx.a().D + dx.aa + dx.ab * 3, dx.a().E + er.af / 5 + dx.aa * 2 + 22, 5, false, 90);
                er.x = dz2;
                break;
            }
            case 2: 
            case 3: 
            case 7: 
            case 8: {
                er.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dz dz3 = new dz();
                dz3.a(stringArray[this.a][this.b], this.f, dx.a().D + dx.aa + dx.ab * 4, dx.a().E + er.af / 5 + dx.aa * 2 + 22, 3, false, 90);
                er.x = dz3;
                break;
            }
            case 4: {
                er.m();
                if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
                    this.v = new fo();
                    this.v.c = er.ag - 40;
                    this.v.d = er.af - er.ai - 14;
                    this.v.g = 80;
                    this.x = m.w.b(stringArray[this.a][this.b], this.v.g);
                    this.v.h = this.x.length * er.aj;
                    this.v.q = 2;
                    this.v.o = 1;
                    this.v.r = 1;
                }
                this.c = 0;
                break;
            }
            case 5: 
            case 6: {
                er.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dz dz4 = new dz();
                dz4.a(stringArray[this.a][this.b], this.f, er.ag - 45, dx.a().E + er.af / 5 + dx.aa * 2 + 22, 6, false, 90);
                er.x = dz4;
                break;
            }
            case 9: {
                er.m();
                if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
                    this.v = new fo();
                    this.v.c = er.ag - 40;
                    this.v.d = er.af - er.ai - 14;
                    this.v.g = 80;
                    this.x = m.w.b(stringArray[this.a][this.b], this.v.g);
                    this.v.h = this.x.length * er.aj;
                    this.v.q = 2;
                    this.v.o = 1;
                    this.v.r = 1;
                }
                this.c = 0;
                break;
            }
            case 10: {
                this.c = 0;
                break;
            }
            case 11: 
            case 12: {
                er.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dz dz5 = new dz();
                dz5.a(stringArray[this.a][this.b], this.f, dx.a().D + dx.aa * 2 + dx.ab * 4, dx.a().E + er.af / 5 + dx.aa * 2 + 22, 3, false, 90);
                er.x = dz5;
                break;
            }
            case 13: {
                this.d();
                this.e();
                break;
            }
        }
    }

    public void c(String[][] stringArray) {
        switch (this.b) {
            case 0: 
            case 1: 
            case 2: 
            case 3: {
                er.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dz dz2 = new dz();
                dz2.a(stringArray[this.a][this.b], this.f, dx.a().D + dx.aa * 3 - 40 + dx.ab * 4, dx.a().E + er.af / 5 + dx.aa * 2 + 22, 5, false, 90);
                er.x = dz2;
                break;
            }
            case 4: {
                er.m();
                if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
                    this.v = new fo();
                    this.v.c = er.ag - 40;
                    this.v.d = er.af - er.ai - 14;
                    this.v.g = 80;
                    this.x = m.w.b(stringArray[this.a][this.b], this.v.g);
                    this.v.h = this.x.length * er.aj;
                    this.v.q = 2;
                    this.v.o = 1;
                    this.v.r = 1;
                }
                this.c = 0;
                break;
            }
            case 5: 
            case 6: {
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dz dz3 = new dz();
                dz3.a(stringArray[this.a][this.b], this.f, er.ag - 45, dx.a().E + er.af / 5 + dx.aa * 2 + 22, 6, false, 90);
                er.x = dz3;
                break;
            }
            case 7: {
                er.m();
                this.a(1, stringArray);
                break;
            }
            case 8: {
                er.m();
                if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
                    this.v = new fo();
                    this.v.c = dx.a().D + dx.ab + dx.ab / 2;
                    this.v.g = 80;
                    this.x = m.w.b(stringArray[this.a][this.b], this.v.g);
                    this.v.h = this.x.length * er.aj;
                    this.v.d = dx.a().E + er.af / 5 + dx.aa * 2 + 16 + this.v.h;
                    this.v.q = 3;
                    this.v.o = 1;
                    this.v.r = 1;
                }
                this.c = -1;
                break;
            }
        }
    }

    public void d(String[][] stringArray) {
        switch (this.b) {
            case 0: 
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: {
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dz dz2 = new dz();
                dz2.a(stringArray[this.a][this.b], this.f, er.ag - 45, dx.a().E + er.af / 5 + dx.aa * 2 + 22, 6, false, 90);
                er.x = dz2;
                break;
            }
            case 1: {
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dz dz3 = new dz();
                dz3.a(stringArray[this.a][this.b], this.f, dx.a().D + dx.aa + dx.ab * 3 + dx.U / 5 * 2 + ei.aV + 16, dx.a().E + er.af / 5 + dx.aa * 2 + dx.V / 12 * 8 / 2, 7, false, 90);
                er.x = dz3;
                break;
            }
            case 2: {
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dz dz4 = new dz();
                dz4.a(stringArray[this.a][this.b], this.f, dx.a().D + dx.aa + dx.ab * 3 + dx.U / 5 * 2 + ei.aV - 16, dx.a().E + er.af / 5 + dx.aa * 2 + dx.V / 12 * 8 / 2, 8, false, 90);
                er.x = dz4;
                break;
            }
            case 3: {
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dz dz5 = new dz();
                dz5.a(stringArray[this.a][this.b], this.f, dx.a().D + dx.U / 2, dx.a().E + er.af / 5 + dx.aa + dx.V - dx.aa * 2 - dx.ab - 20, 2, false, 90);
                er.x = dz5;
                break;
            }
            case 9: {
                er.m();
                if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
                    this.v = new fo();
                    this.v.c = er.ae - 83;
                    this.v.d = er.af - er.ai - 14;
                    this.v.g = 80;
                    this.x = m.w.b(stringArray[this.a][this.b], this.v.g);
                    this.v.h = this.x.length * er.aj;
                    this.v.q = 2;
                    this.v.o = 1;
                    this.v.r = 1;
                }
                this.c = -1;
                break;
            }
        }
    }

    public void e(String[][] stringArray) {
        switch (this.b) {
            case 0: {
                if (!er.L && !a.a) break;
                er.m();
                this.v = null;
                cy.g.da = fr.ds;
                this.d = 0;
                break;
            }
            case 1: {
                er.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dz dz2 = new dz();
                dz2.a(stringArray[this.a][this.b], this.f, er.ae - 96, er.af - 23 - er.v.b * gh.c - 16, 2, false, 90);
                er.x = dz2;
                break;
            }
            case 2: {
                er.m();
                if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
                    dz dz3 = new dz();
                    dz3.a(stringArray[this.a][this.b], this.f, er.ae - 96, er.af - 23 - er.v.b * gh.c - 16, -1, false, 90);
                    er.x = dz3;
                }
                er.v.a(51, 2, er.u.m);
                break;
            }
            case 3: {
                er.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dz dz4 = new dz();
                dz4.a(stringArray[this.a][this.b], this.f, 3, 60, 5, false, 90);
                er.x = dz4;
                break;
            }
            case 4: {
                er.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dz dz5 = new dz();
                dz5.a(stringArray[this.a][this.b], this.f, er.ae - 93, 45, 5, false, 90);
                er.x = dz5;
                break;
            }
            case 5: {
                er.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dz dz6 = new dz();
                dz6.a(stringArray[this.a][this.b], this.f, er.ae - 93, er.af - er.ai, 2, false, 90);
                er.x = dz6;
                break;
            }
            case 6: {
                er.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dz dz7 = new dz();
                dz7.a(stringArray[this.a][this.b], this.f, er.ag - 45, er.af - er.ai - 14 - 25, 2, false, 90);
                er.x = dz7;
                break;
            }
            case 7: {
                er.m();
                this.j(stringArray);
                break;
            }
            case 8: {
                if (!er.L && !a.a) {
                    if (this.z) break;
                    er.m();
                    this.v = null;
                    cy.g.da = fr.ds;
                    this.d = 0;
                    er.m();
                    this.z = true;
                    break;
                }
                er.m();
                break;
            }
        }
    }

    public void f(String[][] stringArray) {
        switch (this.b) {
            case 0: 
            case 1: {
                this.j(stringArray);
                break;
            }
            case 2: {
                er.m();
                this.i(stringArray);
                break;
            }
        }
    }

    public void g(String[][] stringArray) {
        switch (this.b) {
            case 0: {
                er.m();
                this.a(2, stringArray);
                break;
            }
            case 1: 
            case 2: 
            case 3: {
                er.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dz dz2 = new dz();
                int n2 = 20;
                if (er.I) {
                    n2 = 24;
                }
                dz2.a(stringArray[this.a][this.b], this.f, dx.a().D + dx.U / 2, n2 * fr.hv.length + dx.a().E + er.af / 5 + dx.aa + 20, 5, false, 90);
                er.x = dz2;
                break;
            }
            case 4: {
                er.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dz dz3 = new dz();
                int n3 = 20;
                if (er.I) {
                    n3 = 24;
                }
                dz3.a(stringArray[this.a][this.b], this.f, dx.a().D + dx.U / 2, n3 * fr.hv.length + dx.a().E + er.af / 5 + dx.aa, 2, false, 90);
                er.x = dz3;
                break;
            }
            case 5: 
            case 7: 
            case 8: {
                er.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dz dz4 = new dz();
                dz4.a(stringArray[this.a][this.b], this.f, er.ag - 45, dx.a().E + er.af / 5 + dx.aa * 2 + 22, 6, false, 90);
                er.x = dz4;
                break;
            }
            case 6: {
                er.m();
                if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
                    int n4 = dx.a().D + dx.U / 4 + 30;
                    int n5 = dx.a().E + er.aj + er.af / 5 + 4 + (er.I ? 4 : 0);
                    this.v = new fo();
                    this.v.c = n4;
                    this.v.g = 80;
                    this.x = m.w.b(stringArray[this.a][this.b], this.v.g);
                    this.v.h = this.x.length * er.aj;
                    this.v.d = n5;
                    this.v.q = 2;
                    this.v.o = 1;
                    this.v.r = 1;
                }
                this.c = 2;
                break;
            }
            case 9: {
                er.m();
                if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
                    this.v = new fo();
                    this.v.c = dx.a().D + dx.ab + dx.ab / 2;
                    this.v.g = 80;
                    this.x = m.w.b(stringArray[this.a][this.b], this.v.g);
                    this.v.h = this.x.length * er.aj;
                    this.v.d = dx.a().E + er.af / 5 + dx.aa + dx.aa * 3 + 16 + this.v.h;
                    this.v.q = 3;
                    this.v.o = 1;
                    this.v.r = 1;
                }
                this.c = -1;
                break;
            }
        }
    }

    private void l(String[][] stringArray) {
        switch (this.b) {
            case 0: {
                if (!er.L && !a.a) {
                    er.m();
                    this.a(3, stringArray);
                    er.B.a = 3;
                    break;
                }
                er.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dz dz2 = new dz();
                dz2.a(stringArray[this.a][this.b], this.f, er.ag - 45, dx.a().E + er.af / 5 + dx.aa * 2 + 22, 6, false, 90);
                er.x = dz2;
                break;
            }
            case 4: {
                if (!er.L && !a.a) {
                    er.m();
                    this.a = -1;
                    this.b = 0;
                    this.b();
                    break;
                }
                er.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dz dz3 = new dz();
                dz3.a(stringArray[this.a][this.b], this.f, er.ag - 45, dx.a().E + er.af / 5 + dx.aa * 2 + 22, 6, false, 90);
                er.x = dz3;
                break;
            }
            case 5: 
            case 6: 
            case 8: 
            case 9: {
                er.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dz dz4 = new dz();
                dz4.a(stringArray[this.a][this.b], this.f, er.ag - 45, dx.a().E + er.af / 5 + dx.aa * 2 + 22, 6, false, 90);
                er.x = dz4;
                break;
            }
            case 1: {
                if (!er.L && !a.a) {
                    er.m();
                    this.a(4, stringArray);
                    er.B.a = 4;
                    break;
                }
                er.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dz dz5 = new dz();
                dz5.a(stringArray[this.a][this.b], this.f, dx.a().D + dx.ab + dx.U / 2 + dx.U / 8, dx.a().E + er.af / 5 + dx.aa + dx.V / 2, 7, false, 90);
                er.x = dz5;
                break;
            }
            case 2: {
                if (!er.L && !a.a) {
                    er.m();
                    if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                    dz dz6 = new dz();
                    dz6.a(stringArray[this.a][this.b], this.f, dx.a().D + dx.ab + dx.U / 2 + dx.U / 8, dx.a().E + er.af / 5 + dx.aa + dx.V / 2, 2, false, 90);
                    er.x = dz6;
                    break;
                }
                er.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dz dz7 = new dz();
                dz7.a(stringArray[this.a][this.b], this.f, dx.a().D + dx.ab + dx.U / 2 + dx.U / 8, dx.a().E + er.af / 5 + dx.aa + dx.V / 2, 7, false, 90);
                er.x = dz7;
                break;
            }
            case 3: {
                if (!er.L && !a.a) {
                    er.m();
                    if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                    dz dz8 = new dz();
                    dz8.a(stringArray[this.a][this.b], this.f, dx.a().D + dx.ab + dx.U / 4 * 3, dx.a().E + er.af / 5 + dx.aa + dx.V / 2, 2, false, 90);
                    er.x = dz8;
                    break;
                }
                er.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dz dz9 = new dz();
                dz9.a(stringArray[this.a][this.b], this.f, dx.a().D + dx.ab + dx.U / 4 * 3, dx.a().E + er.af / 5 + dx.aa + dx.V / 2, 8, false, 90);
                er.x = dz9;
                break;
            }
            case 7: {
                er.m();
                if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
                    this.v = new fo();
                    this.v.c = dx.a().D + dx.ab + dx.ab / 2 + dx.U / 8 * 3;
                    this.v.g = 80;
                    this.x = m.w.b(stringArray[this.a][this.b], this.v.g);
                    this.v.h = this.x.length * er.aj;
                    this.v.d = dx.a().E + er.af / 5 + dx.aa;
                    this.v.q = -1;
                    this.v.o = 1;
                    this.v.r = 1;
                }
                this.c = 3;
                break;
            }
            case 10: {
                er.m();
            }
        }
    }

    public void h(String[][] stringArray) {
        switch (this.b) {
            case 0: {
                er.m();
                this.j(stringArray);
                break;
            }
            case 1: {
                er.m();
                if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
                    this.v = new fo();
                    this.v.c = dx.a().D + dx.ab + dx.ab / 2;
                    this.v.g = 80;
                    this.x = m.w.b(stringArray[this.a][this.b], this.v.g);
                    this.v.h = this.x.length * er.aj;
                    this.v.d = dx.a().E + er.af / 5 + dx.aa * 5 + 16 + this.v.h;
                    this.v.q = 3;
                    this.v.o = 1;
                    this.v.r = 1;
                }
                this.c = -1;
                break;
            }
            case 2: 
            case 5: 
            case 6: {
                er.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dz dz2 = new dz();
                dz2.a(stringArray[this.a][this.b], this.f, er.ag - 45, dx.a().E + er.af / 5 + dx.aa * 2 + 22, 6, false, 90);
                er.x = dz2;
                break;
            }
            case 3: {
                er.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dz dz3 = new dz();
                dz3.a(stringArray[this.a][this.b], this.f, dx.a().D + dx.aa + dx.U / 4 - 45, dx.a().E + dx.aa + er.af / 5 + 22, 5, false, 90);
                er.x = dz3;
                break;
            }
            case 4: {
                er.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dz dz4 = new dz();
                dz4.a(stringArray[this.a][this.b], this.f, dx.a().D + dx.aa + dx.U / 4 * 3 - 45, dx.a().E + dx.aa + er.af / 5 + 22, 5, false, 90);
                er.x = dz4;
                break;
            }
            case 7: {
                er.m();
                this.a = -1;
                this.b = 0;
                this.b();
            }
        }
    }

    public void i(String[][] stringArray) {
        if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
            this.v = new fo();
            this.v.c = 3;
            this.v.d = er.af - er.ai - 14;
            this.v.g = 80;
            this.x = m.w.b(stringArray[this.a][this.b], this.v.g);
            this.v.h = this.x.length * er.aj;
            this.v.q = 2;
            this.v.o = 1;
            this.v.r = 1;
        }
    }

    public void j(String[][] stringArray) {
        if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
            int n2 = er.ae - 30;
            if (n2 > 200) {
                n2 = 200;
            }
            int n3 = er.ag - n2 / 2;
            int n4 = er.af - er.ai * 2;
            dz dz2 = new dz();
            dz2.a(stringArray[this.a][this.b], this.f, n3, n4, -1, false, n2);
            er.x = dz2;
        }
    }

    public void a(int n2, String[][] stringArray) {
        er.m();
        if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
            dz dz2 = new dz();
            dz2.a(stringArray[this.a][this.b], this.f, dx.a().D + dx.ab + dx.ab / 2, dx.a().E + er.af / 5 + dx.aa + 16 + n2 * dx.aa, 3, false, 90);
            er.x = dz2;
        }
    }
}

