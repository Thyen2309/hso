/**
 * Vi du "nao AI" bang rule don gian, khong can LLM.
 *
 * HsoApi tu dang ky class nay luc khoi dong (mac dinh).
 * Sua truc tiep phan onEvent() ben duoi de doi rules.
 * Muon thay bang agent khac: HsoApi.setAgent(new MyAgent());
 */
public final class HsoRuleAgent implements HsoAgent {
    private static final long SAY_GAP_MS = 10000L;
    private long lastSay;

    public String onEvent(HsoEvent e) {
        if (e == null) {
            return null;
        }

        // Vi du 1: HP thap -> nhac tren dau nhan vat (khong spam).
        if (e.type == HsoEvent.STATE && "low_hp".equals(e.kind)) {
            long now = System.currentTimeMillis();
            if (now - this.lastSay >= SAY_GAP_MS) {
                this.lastSay = now;
                return "say HP thap";
            }
        }

        // Vi du 2: chon menu "Tu danh: Bat" -> bao da bat.
        if (e.type == HsoEvent.MENU && "select".equals(e.kind)
                && e.detail.indexOf("id=80") >= 0
                && fr.db != null && e.detail.indexOf(fr.db) >= 0) {
            return "say Bat tu danh";
        }

        // Vi du 3: vua ve toi diem farm -> thong bao.
        if (e.type == HsoEvent.STATE && "arrived".equals(e.kind)) {
            return "say Da ve diem farm";
        }

        return null;
    }
}
