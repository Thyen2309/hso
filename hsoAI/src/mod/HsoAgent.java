/**
 * "Nao AI" cua mod: nhan su kien tu HsoApi va co the tra ve mot lenh.
 *
 * Dang ky:
 *   HsoApi.setAgent(new MyAgent());
 *
 * Vi du:
 *   public String onEvent(HsoEvent e) {
 *       if (e.type == HsoEvent.STATE && "low_hp".equals(e.kind)) {
 *           return "say HP thap";
 *       }
 *       return null; // khong lam gi
 *   }
 *
 * Lenh tra ve duoc HsoApi.command() thuc thi ngay (xem API.md).
 * Tra ve null hoac "" neu khong can dieu khien mod.
 */
public interface HsoAgent {
    String onEvent(HsoEvent e);
}
