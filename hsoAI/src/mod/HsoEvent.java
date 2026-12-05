/**
 * Mot su kien ma HsoApi phat ra cho "nao AI" (HsoAgent) xu ly.
 *
 * Vi du JSON:
 *   {"type":"menu","t":123456,"kind":"select","detail":"id=82 label=Pet an: Cam",
 *    "map":7,"mapName":"...","x":1200,"y":840,"hp":900,"hpMax":1000,"dead":false,"channel":2}
 *
 * Chi dung Java 1.4 (khong generic, khong StringBuilder).
 */
public final class HsoEvent {
    /** Nguoi choi bam mot muc menu. */
    public static final int MENU = 1;
    /** Trang thai game thay doi (map/khu/HP/chet/auto/goback...). */
    public static final int STATE = 2;
    /** HsoBrain doi quyet dinh (WAIT / GO_MAP / FARM...). */
    public static final int ACTION = 3;

    public final int type;
    public final long at;
    public final String kind;
    public final String detail;
    public final HsoState state;

    public HsoEvent(int type, long at, String kind, String detail, HsoState state) {
        this.type = type;
        this.at = at;
        this.kind = kind == null ? "" : kind;
        this.detail = detail == null ? "" : detail;
        this.state = state;
    }

    public String typeName() {
        switch (this.type) {
            case MENU: return "menu";
            case STATE: return "state";
            case ACTION: return "action";
            default: return "?";
        }
    }

    /** JSON 1 dong, de AI/doc log de parse. */
    public String toJson() {
        StringBuffer b = new StringBuffer(192);
        b.append('{');
        b.append("\"type\":\"").append(typeName()).append('"');
        b.append(",\"t\":").append(this.at);
        b.append(",\"kind\":\"").append(esc(this.kind)).append('"');
        if (this.detail.length() > 0) {
            b.append(",\"detail\":\"").append(esc(this.detail)).append('"');
        }
        HsoState s = this.state;
        if (s != null) {
            b.append(",\"map\":").append(s.mapId);
            b.append(",\"mapName\":\"").append(esc(HsoMapGraph.name(s.mapId))).append('"');
            b.append(",\"x\":").append(s.x).append(",\"y\":").append(s.y);
            b.append(",\"hp\":").append(s.hp).append(",\"hpMax\":").append(s.hpMax);
            b.append(",\"dead\":").append(s.isDead ? "true" : "false");
            b.append(",\"channel\":").append(s.channel);
            b.append(",\"mobs\":").append(s.mobCount);
        }
        b.append('}');
        return b.toString();
    }

    /** Escape toi thieu cho JSON. */
    public static String esc(String v) {
        if (v == null) {
            return "";
        }
        StringBuffer b = new StringBuffer(v.length() + 8);
        for (int i = 0; i < v.length(); ++i) {
            char c = v.charAt(i);
            switch (c) {
                case '"': b.append("\\\""); break;
                case '\\': b.append("\\\\"); break;
                case '\n': b.append("\\n"); break;
                case '\r': b.append("\\r"); break;
                case '\t': b.append("\\t"); break;
                default:
                    if (c < 0x20) {
                        b.append("\\u");
                        String h = Integer.toHexString(c);
                        for (int k = h.length(); k < 4; ++k) {
                            b.append('0');
                        }
                        b.append(h);
                    } else {
                        b.append(c);
                    }
            }
        }
        return b.toString();
    }
}
