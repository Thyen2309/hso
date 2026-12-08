/**
 * Tu dong dang nhap lai khi bi vang (mat ket noi server).
 *
 * - Chi kich hoat sau khi da vao game it nhat 1 lan (everOnline).
 * - Khi mat ket noi: hen lai sau 12s (HsoConfig.AUTO_LOGIN_DELAY_MS).
 * - Moi lan thu: dong socket cu, ve man hinh dang nhap, nap tai khoan da luu
 *   trong RMS (user_pass), roi gui lai goi tin dang nhap nhu luc bam tay.
 * - Neu dang o man hinh gioi thieu (dk) thi tu bam "Next" de vao game.
 */
public final class HsoReconnect {
    /** Cong tac menu "Auto login". */
    public static boolean enabled = true;
    /** Uu tien chon nhan vat co ten chua chuoi nay khi auto-login (vd "bongtoi"). */
    public static String preferCharName;

    private static boolean everOnline;
    private static boolean online;
    private static boolean armed;
    private static long nextAt;
    private static long lastAttemptAt;
    private static long lastAdvanceAt;
    private static int attempts;
    private static long lastLog;
    /** Chi tu bam Next o man hinh gioi thieu khi vua auto-login lai. */
    private static boolean advancing;
    /** Hen tu chon nhan vat khi dang o danh sach nhan vat (db). */
    private static long selectAt;
    private static long lastDbLog;
    private static long islandSentAt;
    /** Man hinh dang nhap (dd) co san nut "Choi Tiep": tu bam sau 12s. */
    private static boolean loginScreenArmed;
    private static long loginScreenAt;
    private static boolean credsTried;

    private HsoReconnect() {
    }

    /**
     * Goi moi frame tu HsoAutoFarm.tick().
     * Tra ve true neu dang offline / dang thu dang nhap lai -> mod khong nen
     * xu ly goback/combat tren du lieu cu.
     */
    public static boolean tick(long now) {
        if (!enabled) {
            return false;
        }

        // Man hinh dang nhap (co nut "Choi Tiep" + tai khoan da luu):
        // tu bam Choi Tiep sau 12s, du la moi mo game hay bi thoat ra.
        if (isLoginScreen()) {
            if (hasSavedAccount()) {
                if (!loginScreenArmed) {
                    loginScreenArmed = true;
                    loginScreenAt = now + HsoConfig.AUTO_LOGIN_DELAY_MS;
                    HsoLog.i("AUTO LOGIN: dang o man hinh dang nhap, tu bam Choi Tiep sau "
                            + (HsoConfig.AUTO_LOGIN_DELAY_MS / 1000L) + "s");
                }
                if (now >= loginScreenAt) {
                    loginFromScreen(now);
                    loginScreenAt = now + HsoConfig.AUTO_LOGIN_DELAY_MS;
                }
            }
            return everOnline;
        }
        loginScreenArmed = false;
        loginScreenAt = 0L;
        credsTried = false;

        boolean connected = isConnected();
        boolean alive = connected && !gp.b && isAliveScreen();

        if (alive) {
            boolean inGame = er.b == er.e;
            boolean atDb = false;
            boolean atK = false;
            try {
                atK = er.k != null && er.b == er.k;
            } catch (Throwable t) {
                // ignore
            }
            try {
                atDb = er.b == db.b();
            } catch (Throwable t) {
                // ignore
            }
            if (!online && everOnline && now - lastLog > 3000L) {
                lastLog = now;
                HsoLog.i("AUTO LOGIN: da ket noi lai / dang o man hinh game");
            }
            if (inGame) {
                advancing = false;
                selectAt = 0L;
                islandSentAt = 0L;
            }
            online = true;
            everOnline = true;
            armed = false;
            attempts = 0;
            nextAt = 0L;
            if (atK) {
                // Man hinh chon nhan vat dang dao (di / er.k): doi 3s roi tu chon.
                autoSelectIsland(now);
                return true;
            }
            if (atDb) {
                // Dang o danh sach nhan vat: doi 3s roi tu chon.
                autoSelectCharacter(now);
                return true;
            }
            selectAt = 0L;
            autoAdvance(now);
            // Chi tam dung mod o MAN HINH GIOI THIEU (dk = er.h). Cac man hinh trong
            // game (Hanh trang, cua hang, menu...) van de mod tick de con tan cong/skill.
            boolean intro = false;
            try {
                intro = er.h != null && er.b == er.h;
            } catch (Throwable t) {
                // ignore
            }
            return intro;
        }

        // Vua mat ket noi.
        if (everOnline && online && (!connected || gp.b)) {
            online = false;
            armed = true;
            attempts = 0;
            selectAt = 0L;
            nextAt = now + HsoConfig.AUTO_LOGIN_DELAY_MS;
            lastLog = now;
            HsoLog.i("AUTO LOGIN: mat ket noi" + (gp.b ? " (gp.b)" : "")
                    + " -> thu dang nhap lai sau " + (HsoConfig.AUTO_LOGIN_DELAY_MS / 1000L) + "s");
            return true;
        }

        // Dang offline nhung chua hen (vi du app bi treo roi thuc day).
        if (everOnline && !online && !armed && (!connected || gp.b)) {
            armed = true;
            attempts = 0;
            selectAt = 0L;
            nextAt = now + HsoConfig.AUTO_LOGIN_DELAY_MS;
            HsoLog.i("AUTO LOGIN: dang offline -> hen dang nhap lai sau "
                    + (HsoConfig.AUTO_LOGIN_DELAY_MS / 1000L) + "s");
            return true;
        }

        // Dang o man hinh loading/ket noi sau khi da tung vao game:
        // doi het 12s, neu van ket o day thi dong ra dang nhap lai.
        if (everOnline && connected && !gp.b && isConnectingScreen()) {
            online = false;
            armed = true;
            if (nextAt == 0L) {
                nextAt = now + HsoConfig.AUTO_LOGIN_DELAY_MS;
            }
            if (now < nextAt) {
                return true;
            }
            // het thoi gian cho -> xuong attempt() ben duoi
        }

        // Bi day ve man hinh dang nhap (dd) nhung socket van mo:
        // cung coi nhu mat phien, hen dang nhap lai.
        if (everOnline && connected && !gp.b && er.b == er.d) {
            online = false;
            if (!armed) {
                armed = true;
                nextAt = now + HsoConfig.AUTO_LOGIN_DELAY_MS;
                HsoLog.i("AUTO LOGIN: quay ve man hinh dang nhap -> thu lai sau "
                        + (HsoConfig.AUTO_LOGIN_DELAY_MS / 1000L) + "s");
            }
            if (now < nextAt) {
                return true;
            }
            // het thoi gian cho -> xuong attempt() ben duoi
        }

        if (armed && now >= nextAt) {
            attempt(now);
            nextAt = now + HsoConfig.AUTO_LOGIN_DELAY_MS;
            return true;
        }
        // Da tung vao game nhung hien khong o man hinh game (login/logout...):
        // tam dung mod, tranh dieu khien tren du lieu cu.
        if (everOnline && !alive) {
            return true;
        }
        return armed;
    }

    private static boolean isLoginScreen() {
        try {
            return er.b == er.d;
        } catch (Throwable t) {
            return false;
        }
    }

    /** Co tai khoan da luu de bam "Choi Tiep" khong. */
    private static boolean hasSavedAccount() {
        try {
            if (dd.m != null && dd.m.l().length() > 0) {
                return true;
            }
            if (dd.o != null && dd.o.length() > 0) {
                return true;
            }
            if (!credsTried) {
                credsTried = true;
                try {
                    dd.m();
                } catch (Throwable t) {
                    // ignore
                }
                if (dd.m != null && dd.m.l().length() > 0) {
                    return true;
                }
                if (dd.o != null && dd.o.length() > 0) {
                    return true;
                }
            }
        } catch (Throwable t) {
            // ignore
        }
        return false;
    }

    /** Bam "Choi Tiep" o man hinh dang nhap (dd.b(0,0) = nut id 0). */
    private static void loginFromScreen(long now) {
        lastAttemptAt = now;
        ++attempts;
        advancing = true;
        selectAt = 0L;
        HsoLog.i("AUTO LOGIN: bam Choi Tiep o man hinh dang nhap (lan " + attempts + ")");
        try {
            gp.b = false;
            gp.c = 0L;
            gp.d = false;
            er.l();
            try {
                dd.m();
            } catch (Throwable t) {
                // ignore
            }
            String user = dd.m == null ? "" : dd.m.l();
            String pass = dd.n == null ? "" : dd.n.l();
            if (user.length() == 0 && dd.o != null && dd.o.length() > 0) {
                user = dd.o;
                pass = dd.p == null ? "" : dd.p;
                // Nut "Choi Tiep" cho tai khoan dac biet (o/p) la id 4.
                try {
                    e.a().c();
                } catch (Throwable t) {
                    // ignore
                }
                er.d.b(4, 0);
            } else {
                if (user.length() == 0 || pass.length() == 0) {
                    HsoLog.e("AUTO LOGIN: man hinh dang nhap khong co tai khoan da luu");
                    loginScreenArmed = false;
                    return;
                }
                try {
                    e.a().c();
                } catch (Throwable t) {
                    // ignore
                }
                er.d.b(0, 0); // nut "Choi Tiep"
            }
            HsoAutoFarm.onReconnected();
            HsoLog.i("AUTO LOGIN: da bam Choi Tiep user=" + user);
        } catch (Throwable t) {
            HsoLog.e("AUTO LOGIN: loi bam Choi Tiep: " + t);
        }
    }

    private static boolean isConnected() {
        try {
            return e.a().b();
        } catch (Throwable t) {
            return false;
        }
    }

    /** Man hinh co the coi la da dang nhap (game / gioi thieu / danh sach nhan vat). */
    private static boolean isAliveScreen() {
        try {
            if (er.b == er.e) {
                return true;
            }
            // Dang trong game nhung mo MAN HINH PHU (Hanh trang, cua hang, menu...):
            // nhan vat + map van ton tai -> van coi la "dang choi" de mod tiep tuc chay.
            if (cy.g != null && er.u != null && er.u.m > 0) {
                return true;
            }
            if (er.h != null && er.b == er.h) {
                return true; // man hinh gioi thieu (dk)
            }
            if (er.k != null && er.b == er.k) {
                return true; // man hinh chon nhan vat dang dao (di)
            }
            if (er.b == db.b()) {
                return true; // danh sach nhan vat
            }
        } catch (Throwable t) {
            // ignore
        }
        return false;
    }

    /** Man hinh dang trong qua trinh ket noi / login. */
    private static boolean isConnectingScreen() {
        try {
            return er.b == er.f; // dc - loading/connecting
        } catch (Throwable t) {
            return false;
        }
    }

    /** Tu bam Next o man hinh gioi thieu de vao game. */
    private static void autoAdvance(long now) {
        try {
            if (!advancing) {
                return;
            }
            if (er.h != null && er.b == er.h && now - lastAdvanceAt > 600L) {
                lastAdvanceAt = now;
                er.h.g();
                HsoLog.i("AUTO LOGIN: tu qua man hinh gioi thieu");
            }
        } catch (Throwable t) {
            // ignore
        }
    }

    /**
     * Man hinh chon nhan vat dang dao (di / er.k): doi 3s roi bam chon
     * nhan vat hien tai (hoac index 0 neu index hien tai khong hop le).
     */
    /** Tim index nhan vat theo ten (chua key) tren man hinh chon nhan vat (di). */
    private static int findCharIndex(String key) {
        try {
            if (di.f == null) {
                return -1;
            }
            for (int i = 0; i < di.f.a(); ++i) {
                Object o = di.f.a(i);
                if (o instanceof bj) {
                    String nm = ((bj)o).cX;
                    if (nm != null && nm.toLowerCase().indexOf(key) >= 0) {
                        return i;
                    }
                }
            }
        } catch (Throwable t) {
            // ignore
        }
        return -1;
    }

    private static void autoSelectIsland(long now) {
        try {
            di d = er.k;
            if (d == null) {
                return;
            }
            if (d.h) {
                // Dang chay animation chon nhan vat. Neu qua 10s van ket thi reset.
                if (islandSentAt != 0L && now - islandSentAt > 10000L) {
                    islandSentAt = 0L;
                    d.h = false;
                    d.i = false;
                    selectAt = now + HsoConfig.AUTO_SELECT_DELAY_MS;
                    HsoLog.e("AUTO LOGIN: chon nhan vat qua 10s chua vao game -> thu lai");
                }
                return;
            }
            int count = di.f == null ? 0 : di.f.a();
            if (count <= 0) {
                if (now - lastDbLog > 5000L) {
                    lastDbLog = now;
                    HsoLog.i("AUTO LOGIN: man hinh chon nhan vat nhung chua co nhan vat");
                }
                return;
            }
            if (selectAt == 0L) {
                selectAt = now + HsoConfig.AUTO_SELECT_DELAY_MS;
                HsoLog.i("AUTO LOGIN: dang o man hinh chon nhan vat, cho 3s roi tu chon");
                return;
            }
            if (now < selectAt) {
                return;
            }
            selectAt = now + 8000L; // neu 8s van con o day thi chon lai

            int idx = d.c;
            if (preferCharName != null && preferCharName.length() > 0) {
                int pi = findCharIndex(preferCharName.toLowerCase());
                if (pi >= 0) {
                    idx = pi;
                }
            }
            if (idx < 0 || idx >= count) {
                idx = 0;
                d.c = 0;
            }
            d.c = idx;
            HsoLog.i("AUTO LOGIN: tu chon nhan vat island index " + idx + " / " + count);
            islandSentAt = now;
            d.i(); // giong bam vao dao nhan vat
        } catch (Throwable t) {
            HsoLog.e("AUTO LOGIN: chon nhan vat island: " + t);
        }
    }

    /**
     * Dang o danh sach nhan vat (db, che do P == 0): doi 3s roi chon nhan vat
     * hop le dau tien (hoac nhan vat dang duoc chon neu hop le).
     */
    private static void autoSelectCharacter(long now) {
        try {
            db d = db.b();
            if (now - lastDbLog > 5000L) {
                lastDbLog = now;
                HsoLog.i("AUTO LOGIN: man hinh db P=" + d.P
                        + " so nhan vat=" + (d.b == null ? -1 : d.b.a()));
            }
            if (d.P != 0) {
                selectAt = 0L;
                return; // khong phai danh sach nhan vat luc dang nhap
            }
            if (d.b == null || d.b.a() <= 0) {
                return; // danh sach chua ve
            }
            if (selectAt == 0L) {
                selectAt = now + HsoConfig.AUTO_SELECT_DELAY_MS;
                HsoLog.i("AUTO LOGIN: dang o danh sach nhan vat, cho 3s roi tu chon");
                return;
            }
            if (now < selectAt) {
                return;
            }
            selectAt = 0L;

            int idx = d.m;
            bj ch = null;
            if (idx >= 0 && idx < d.b.a()) {
                Object o = d.b.a(idx);
                if (o instanceof bj) {
                    ch = (bj)o;
                }
            }
            if (ch == null || ch.bS == -1 || ch.cX == null || ch.cX.length() == 0) {
                ch = null;
                idx = -1;
                for (int i = 0; i < d.b.a(); ++i) {
                    Object o = d.b.a(i);
                    if (!(o instanceof bj)) {
                        continue;
                    }
                    bj b = (bj)o;
                    if (b.bS != -1 && b.cX != null && b.cX.length() > 0) {
                        ch = b;
                        idx = i;
                        break;
                    }
                }
            }
            if (ch == null || idx < 0) {
                HsoLog.e("AUTO LOGIN: khong co nhan vat hop le de chon");
                return;
            }

            d.m = idx;
            HsoLog.i("AUTO LOGIN: tu chon nhan vat \"" + ch.cX + "\" (index " + idx + ")");
            d.a(4, 0); // giong bam vao nhan vat de vao game
            selectAt = now + 8000L; // neu 8s van con o day thi chon lai
        } catch (Throwable t) {
            HsoLog.e("AUTO LOGIN: chon nhan vat: " + t);
        }
    }

    private static void attempt(long now) {
        lastAttemptAt = now;
        ++attempts;
        advancing = true;
        selectAt = 0L;
        lastDbLog = 0L;
        HsoLog.i("AUTO LOGIN: lan " + attempts + " - dong ket noi cu, dang nhap lai");
        try {
            // Xoa trang thai mat ket noi + dong hop thoai.
            gp.b = false;
            gp.c = 0L;
            gp.d = false;
            er.l();

            // Dong socket cu.
            try {
                e.a().c();
            } catch (Throwable t) {
                // ignore
            }

            // Ve man hinh dang nhap (dd) va nap tai khoan da luu.
            er.d.a();
            try {
                dd.m();
            } catch (Throwable t) {
                HsoLog.e("AUTO LOGIN: doc user_pass: " + t);
            }

            String user = dd.m == null ? "" : dd.m.l();
            String pass = dd.n == null ? "" : dd.n.l();
            if (user.length() == 0 && dd.o != null && dd.o.length() > 0) {
                user = dd.o;
                pass = dd.p == null ? "" : dd.p;
            }
            if (user.length() == 0 || pass.length() == 0) {
                HsoLog.e("AUTO LOGIN: khong co tai khoan da luu (user_pass RMS)");
                armed = false;
                return;
            }

            // Giong dd.a(user, pass): ket noi + gui goi tin dang nhap.
            er.r();
            gr.a().a(user, pass, es.a, "0", "0", "0", -1, (byte)-1);
            if (dn.l == null || ek.bg == null) {
                gr.a().i((byte)61);
            }
            HsoAutoFarm.onReconnected();
            HsoLog.i("AUTO LOGIN: da gui dang nhap user=" + user);
        } catch (Throwable t) {
            HsoLog.e("AUTO LOGIN: loi khi dang nhap lai: " + t);
        }
    }
}
