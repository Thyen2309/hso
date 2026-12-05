/*
 * Decompiled with CFR 0.152.
 */
public final class HsoConfig {
    public static final int TICK_MS = 150;
    public static final int FARM_RADIUS_PX = 144;
    /** Khi goback: phai ve sat diem farm (khong dung o bang khu trong ban kinh farm). */
    public static final int ARRIVE_RADIUS_PX = 40;
    public static final int HP_MIN_PCT = 45;
    public static final int CMD_RETRIES = 3;
    public static final int CMD_CONFIRM_MS = 1500;
    public static final int STUCK_MS = 2500;
    public static final int DEATH_LIMIT = 5;
    public static final int DEATH_WINDOW_MS = 600000;
    public static final int GOLD_MIN_KEEP = 100000;
    public static final int GEM_MIN_KEEP = 0;
    public static final int REPEAT_DEATH_MS = 60000;
    public static final int LOG_EVERY_MS = 3000;
    public static final int VILLAGE_MAP = 0;
    public static final int REVIVE_DELAY_MS = 1500;
    public static final int REVIVE_RETRY_MS = 5000;
    public static final int REVIVE_MAX_TRIES = 4;
    public static final boolean SPOT_REVIVE_IF_NO_ROUTE = true;
    public static final int PORTAL_WAIT_MS = 2500;
    public static final int PORTAL_RETRY_MS = 8000;

    /** Hoi sinh: ve lang (mac dinh) hoac tai cho. */
    public static final boolean ALLOW_VILLAGE_REVIVE = true;
    public static final boolean ALLOW_INPLACE_REVIVE = true;
    public static final int REVIVE_FIRST_WAIT_MS = 1500;

    /** Map rong: A* chi di tung doan ngan de khong bi ket vi duong qua dai. */
    public static final int PATH_STEP_PX = 8 * 24;
    public static final int PATH_MAX_LEN = 126;

    /** Tu dong dang nhap lai khi bi vang: moi lan cach nhau 12s. */
    public static final long AUTO_LOGIN_DELAY_MS = 12000L;
    /** Sau khi login, doi 3s o danh sach nhan vat roi tu chon nhan vat. */
    public static final long AUTO_SELECT_DELAY_MS = 3000L;

    private HsoConfig() {
    }
}

