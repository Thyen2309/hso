import java.util.Enumeration;
import java.util.Vector;

/**
 * API noi bo cho "nao AI" trong mod.
 *
 * Chuc nang:
 *   1. Phat su kien (menu / state / action) cho cac HsoAgent dang ky.
 *   2. Snapshot state + flags thanh JSON de AI doc nhanh.
 *   3. Command API: AI tra ve chuoi lenh ("goback on", "pet 3", ...)
 *      hoac goi truc tiep HsoApi.command("...").
 *   4. Luu lich su su kien de xem trong game.
 *
 * Tat/mo bang menu "AI API: Bat/Tat" (id 83) hoac HsoApi.enabled.
 * Chi dung Java 1.4.
 */
public final class HsoApi {
    private static final int HISTORY_MAX = 300;
    private static final Vector AGENTS = new Vector();
    private static final Vector HISTORY = new Vector();

    /** Cong tac tong: tat = khong phat su kien, khong goi agent. */
    public static boolean enabled = true;
    /** In JSON su kien ra HsoLog (xem trong menu "Xem log HSO"). */
    public static boolean verbose = true;

    private static HsoState last;
    private static long t0 = System.currentTimeMillis();
    private static int seq;
    private static boolean primed;
    private static boolean busy;
    private static int prevMap = -1;
    private static int prevChannel = -999;
    private static boolean prevDead;
    private static boolean prevLow;
    private static boolean prevAuto;
    private static boolean prevGoback;
    private static String prevFlags = "";

    static {
        // "Nao AI" mac dinh: rule mau trong HsoRuleAgent (sua truc tiep file do).
        // Muon tu quan ly: HsoApi.setAgent(...) / clearAgents().
        setAgent(new HsoRuleAgent());
    }

    private HsoApi() {
    }

    // ---------------------------------------------------------------- agents

    /** Thay toan bo agent bang 1 agent duy nhat. */
    public static void setAgent(HsoAgent a) {
        AGENTS.removeAllElements();
        if (a != null) {
            AGENTS.addElement(a);
        }
    }

    public static void addAgent(HsoAgent a) {
        if (a != null) {
            AGENTS.addElement(a);
        }
    }

    public static void clearAgents() {
        AGENTS.removeAllElements();
    }

    public static int agentCount() {
        return AGENTS.size();
    }

    // ---------------------------------------------------------------- events

    /**
     * Phat 1 su kien. Tra ve su kien vua tao (hoac null neu API dang tat).
     * Agent tra ve lenh nao thi lenh do duoc thuc thi ngay.
     */
    public static HsoEvent emit(int type, String kind, String detail) {
        if (!enabled) {
            return null;
        }
        HsoEvent e = new HsoEvent(type, System.currentTimeMillis(), kind, detail, last);
        if (HISTORY.size() >= HISTORY_MAX) {
            HISTORY.removeElementAt(0);
        }
        HISTORY.addElement(e);
        ++seq;
        if (verbose) {
            HsoLog.i("API " + e.toJson());
        }
        if (busy) {
            // Dang trong 1 lan goi agent -> khong long nhau (tranh de quy).
            return e;
        }
        busy = true;
        try {
            Enumeration en = AGENTS.elements();
            while (en.hasMoreElements()) {
                HsoAgent agent = (HsoAgent)en.nextElement();
                try {
                    String cmd = agent.onEvent(e);
                    if (cmd != null && cmd.trim().length() > 0) {
                        command(cmd);
                    }
                } catch (Throwable t) {
                    HsoLog.e("API agent: " + t);
                }
            }
        } finally {
            busy = false;
        }
        return e;
    }

    /** Goi moi frame tu HsoAutoFarm.tick() sau khi da doc state. */
    public static void tick(HsoState s, long now) {
        last = s;
        if (s == null) {
            return;
        }
        if (!primed) {
            primed = true;
            seed(s);
            emit(HsoEvent.STATE, "ready", "first state (dung HsoApi.snapshotJson())");
            return;
        }
        if (!enabled) {
            // Giu prev dong bo de luc bat lai khong phat mot loat su kien cu.
            seed(s);
            return;
        }

        if (s.mapId != prevMap) {
            emit(HsoEvent.STATE, "map", prevMap + "->" + s.mapId
                    + " (" + HsoMapGraph.name(s.mapId) + ")");
        }
        if (s.channel != prevChannel) {
            emit(HsoEvent.STATE, "zone", prevChannel + "->" + s.channel);
        }
        if (s.isDead != prevDead) {
            emit(HsoEvent.STATE, s.isDead ? "dead" : "alive",
                    "hp=" + s.hp + "/" + s.hpMax);
        }
        boolean low = s.hpMax > 0 && s.hp * 100 < s.hpMax * HsoConfig.HP_MIN_PCT;
        if (low != prevLow) {
            emit(HsoEvent.STATE, low ? "low_hp" : "hp_ok",
                    "hp=" + s.hpPct() + "%");
        }
        if (s.autoOn != prevAuto) {
            emit(HsoEvent.STATE, "auto", s.autoOn ? "on" : "off");
        }
        boolean goback = HsoAutoFarm.gobackActive;
        if (goback != prevGoback) {
            if (goback) {
                emit(HsoEvent.STATE, "goback", "bat dau quay ve diem farm");
            } else {
                boolean arrived = false;
                HsoSpot sp = HsoAutoFarm.spot;
                if (sp != null && s.mapId == sp.mapId
                        && HsoAdapter.dist(s.x, s.y, sp.x, sp.y) <= HsoConfig.ARRIVE_RADIUS_PX) {
                    arrived = true;
                }
                emit(HsoEvent.STATE, arrived ? "arrived" : "goback_off",
                        arrived ? "da ve toi diem farm" : "da tat goback");
            }
        }
        String f = flagsJson();
        if (!f.equals(prevFlags)) {
            emit(HsoEvent.STATE, "flags", f);
            prevFlags = f;
        }

        prevMap = s.mapId;
        prevChannel = s.channel;
        prevDead = s.isDead;
        prevLow = low;
        prevAuto = s.autoOn;
        prevGoback = goback;
    }

    private static void seed(HsoState s) {
        prevMap = s.mapId;
        prevChannel = s.channel;
        prevDead = s.isDead;
        prevLow = s.hpMax > 0 && s.hp * 100 < s.hpMax * HsoConfig.HP_MIN_PCT;
        prevAuto = s.autoOn;
        prevGoback = HsoAutoFarm.gobackActive;
        prevFlags = flagsJson();
    }

    /** Su kien khi nguoi choi bam 1 muc menu (goi tu HsoMenu sau khi xu ly). */
    public static void menuSelected(int id, String label) {
        emit(HsoEvent.MENU, "select", "id=" + id + " label=" + label);
    }

    /** Su kien khi HsoBrain doi quyet dinh. */
    public static void actionChanged(String actionName) {
        emit(HsoEvent.ACTION, "decide", actionName);
    }

    // ---------------------------------------------------------------- state

    /** Snapshot day du cua state gan nhat + flags, dang JSON. */
    public static String snapshotJson() {
        HsoState s = last;
        StringBuffer b = new StringBuffer(512);
        b.append("{\"type\":\"state\",\"t\":").append(System.currentTimeMillis());
        b.append(",\"seq\":").append(seq);
        if (s == null) {
            b.append(",\"loading\":true}");
            return b.toString();
        }
        b.append(",\"loading\":").append(s.loading ? "true" : "false");
        b.append(",\"map\":").append(s.mapId);
        b.append(",\"mapName\":\"").append(HsoEvent.esc(HsoMapGraph.name(s.mapId))).append('"');
        b.append(",\"x\":").append(s.x).append(",\"y\":").append(s.y);
        b.append(",\"hp\":").append(s.hp).append(",\"hpMax\":").append(s.hpMax);
        b.append(",\"hpPct\":").append(s.hpPct());
        b.append(",\"dead\":").append(s.isDead ? "true" : "false");
        b.append(",\"moving\":").append(s.moving ? "true" : "false");
        b.append(",\"auto\":").append(s.autoOn ? "true" : "false");
        b.append(",\"channel\":").append(s.channel);
        b.append(",\"tile\":").append(s.tileSize);

        b.append(",\"zones\":[");
        for (int i = 0; i < s.zoneCount; ++i) {
            if (i > 0) {
                b.append(',');
            }
            b.append(s.zoneIds[i]);
        }
        b.append(']');

        b.append(",\"mobs\":[");
        int mobs = s.mobCount > 16 ? 16 : s.mobCount;
        for (int i = 0; i < mobs; ++i) {
            if (i > 0) {
                b.append(',');
            }
            b.append("{\"id\":").append(s.mobId[i])
                    .append(",\"tpl\":").append(s.mobTemplate[i])
                    .append(",\"x\":").append(s.mobX[i])
                    .append(",\"y\":").append(s.mobY[i])
                    .append(",\"hp\":").append(s.mobHp[i]).append('}');
        }
        b.append(']');

        b.append(",\"npcs\":[");
        int npcs = s.npcCount > 16 ? 16 : s.npcCount;
        for (int i = 0; i < npcs; ++i) {
            if (i > 0) {
                b.append(',');
            }
            b.append("{\"id\":").append(s.npcId[i])
                    .append(",\"cq\":").append(s.npcCq[i])
                    .append(",\"x\":").append(s.npcX[i])
                    .append(",\"y\":").append(s.npcY[i])
                    .append(",\"name\":\"").append(HsoEvent.esc(s.npcName[i])).append("\"}");
        }
        b.append(']');

        b.append(",\"portals\":[");
        int p = s.portalCount > 16 ? 16 : s.portalCount;
        for (int i = 0; i < p; ++i) {
            if (i > 0) {
                b.append(',');
            }
            b.append("{\"x\":").append(s.portalX[i])
                    .append(",\"y\":").append(s.portalY[i])
                    .append(",\"name\":\"").append(HsoEvent.esc(s.portalName[i])).append("\"}");
        }
        b.append(']');

        b.append(",\"flags\":").append(flagsJson());
        b.append('}');
        return b.toString();
    }

    /** Cac cong tac cua mod, dang JSON. */
    public static String flagsJson() {
        StringBuffer b = new StringBuffer(160);
        HsoSpot sp = HsoAutoFarm.spot;
        b.append("{\"goback\":").append(HsoAutoFarm.manualOn ? "true" : "false");
        b.append(",\"spot\":").append(HsoAutoFarm.spotEnabled ? "true" : "false");
        if (sp == null) {
            b.append(",\"spotPos\":null");
        } else {
            b.append(",\"spotPos\":{\"map\":").append(sp.mapId)
                    .append(",\"x\":").append(sp.x)
                    .append(",\"y\":").append(sp.y)
                    .append(",\"channel\":").append(sp.channel).append('}');
        }
        b.append(",\"combat\":").append(HsoAutoFarm.combatOn ? "true" : "false");
        b.append(",\"pet\":").append(HsoAutoFarm.petFeedState);
        b.append(",\"login\":").append(HsoReconnect.enabled ? "true" : "false");
        b.append(",\"api\":").append(enabled ? "true" : "false");
        b.append(",\"agents\":").append(AGENTS.size());
        b.append('}');
        return b.toString();
    }

    /** JSON cua n su kien gan nhat (gioi han maxChars ky tu cuoi). */
    public static String historyJson(int maxChars) {
        StringBuffer b = new StringBuffer(maxChars + 256);
        for (int i = 0; i < HISTORY.size(); ++i) {
            HsoEvent e = (HsoEvent)HISTORY.elementAt(i);
            String line = e.toJson();
            if (b.length() + line.length() + 1 > maxChars) {
                b.setLength(0);
            }
            b.append(line).append('\n');
        }
        return b.toString();
    }

    // ---------------------------------------------------------------- commands

    /**
     * Thuc thi 1 lenh dieu khien mod.
     * Tra ve chuoi ket qua (ASCII) de log/cho AI doc.
     */
    public static String command(String raw) {
        if (raw == null) {
            return "empty";
        }
        String cmd = raw.trim();
        if (cmd.length() == 0) {
            return "empty";
        }
        int sp = cmd.indexOf(' ');
        String op = (sp < 0 ? cmd : cmd.substring(0, sp)).toLowerCase();
        String arg = sp < 0 ? "" : cmd.substring(sp + 1).trim();
        String res;

        try {
            if ("help".equals(op)) {
                res = helpText();
            } else if ("state".equals(op) || "where".equals(op)) {
                res = snapshotJson();
            } else if ("flags".equals(op)) {
                res = flagsJson();
            } else if ("events".equals(op)) {
                res = historyJson(4000);
            } else if ("goback".equals(op)) {
                boolean v = want(arg, HsoAutoFarm.manualOn);
                HsoAutoFarm.setManual(v);
                res = "goback=" + v;
            } else if ("spot".equals(op)) {
                if ("save".equals(arg)) {
                    if (!HsoAutoFarm.spotEnabled) {
                        HsoAutoFarm.toggleSpot();
                    }
                    res = "spot=" + HsoAutoFarm.spotEnabled;
                } else if ("clear".equals(arg)) {
                    if (HsoAutoFarm.spotEnabled) {
                        HsoAutoFarm.toggleSpot();
                    }
                    res = "spot=" + HsoAutoFarm.spotEnabled;
                } else {
                    boolean wantSpot = want(arg, HsoAutoFarm.spotEnabled);
                    if (wantSpot != HsoAutoFarm.spotEnabled) {
                        HsoAutoFarm.toggleSpot();
                    }
                    res = "spot=" + HsoAutoFarm.spotEnabled;
                }
            } else if ("combat".equals(op)) {
                HsoAutoFarm.combatOn = want(arg, HsoAutoFarm.combatOn);
                res = "combat=" + HsoAutoFarm.combatOn;
            } else if ("pet".equals(op)) {
                HsoAutoFarm.petFeedState = petState(arg, HsoAutoFarm.petFeedState);
                res = "pet=" + HsoAutoFarm.petFeedState;
            } else if ("login".equals(op)) {
                HsoReconnect.enabled = want(arg, HsoReconnect.enabled);
                res = "login=" + HsoReconnect.enabled;
            } else if ("api".equals(op)) {
                enabled = want(arg, enabled);
                if (!enabled) {
                    res = "api=off";
                } else {
                    seed(last);
                    res = "api=on";
                }
            } else if ("verbose".equals(op)) {
                verbose = want(arg, verbose);
                res = "verbose=" + verbose;
            } else if ("say".equals(op)) {
                if (arg.length() == 0) {
                    res = "say: thieu noi dung";
                } else {
                    new HsoAdapter().say(arg);
                    res = "say ok";
                }
            } else if ("stop".equals(op)) {
                new HsoAdapter().stopMoving();
                res = "stop ok";
            } else if ("revive".equals(op)) {
                if (cy.g == null) {
                    res = "revive: chua vao game";
                } else {
                    int how = ("inplace".equals(arg) || "1".equals(arg)) ? 1 : 3;
                    cy.g.a(how, 0);
                    res = "revive=" + how;
                }
            } else if ("emit".equals(op)) {
                int dsp = arg.indexOf(' ');
                String kind = dsp < 0 ? arg : arg.substring(0, dsp);
                String detail = dsp < 0 ? "" : arg.substring(dsp + 1);
                emit(HsoEvent.STATE, kind, detail);
                res = "emit " + kind;
            } else {
                res = "unknown: " + op;
            }
        } catch (Throwable t) {
            res = "error: " + t;
            HsoLog.e("API cmd \"" + cmd + "\": " + t);
        }

        HsoLog.i("API cmd \"" + cmd + "\" -> " + res);
        return res;
    }

    private static boolean want(String arg, boolean current) {
        if (arg == null || arg.length() == 0 || "toggle".equals(arg)) {
            return !current;
        }
        String a = arg.toLowerCase();
        if ("on".equals(a) || "1".equals(a) || "true".equals(a) || "bat".equals(a)) {
            return true;
        }
        if ("off".equals(a) || "0".equals(a) || "false".equals(a) || "tat".equals(a)) {
            return false;
        }
        return !current;
    }

    private static int petState(String arg, int current) {
        String a = arg.toLowerCase();
        if ("off".equals(a) || "tat".equals(a)) {
            return 0;
        }
        if ("xanh".equals(a) || "blue".equals(a) || "green".equals(a)) {
            return 1;
        }
        if ("vang".equals(a) || "yellow".equals(a)) {
            return 2;
        }
        if ("tim".equals(a) || "purple".equals(a)) {
            return 3;
        }
        if ("cam".equals(a) || "orange".equals(a)) {
            return 4;
        }
        try {
            int n = Integer.parseInt(a);
            if (n < 0) {
                n = 0;
            }
            if (n > 4) {
                n = 4;
            }
            return n;
        } catch (Throwable t) {
            return current;
        }
    }

    private static String helpText() {
        return "lenh: goback on|off | spot on|off|save|clear | combat on|off"
                + " | pet 0..4|off|xanh|vang|tim|cam | login on|off"
                + " | api on|off | verbose on|off | say <text> | stop | revive [inplace]"
                + " | state | flags | events | emit <kind> [detail] | help";
    }

    /** Thoi diem bat dau (de tinh tuong doi neu can). */
    public static long uptimeMs() {
        return System.currentTimeMillis() - t0;
    }
}
