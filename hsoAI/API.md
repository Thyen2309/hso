# HSO API — cho "não AI" xử lý sự kiện

API nội bộ chạy **trong mod** (không cần mạng). Gồm 3 phần:

| Class | Vai trò |
|---|---|
| `HsoEvent` | 1 sự kiện (JSON 1 dòng) |
| `HsoAgent` | Interface "não AI": nhận sự kiện, trả về lệnh (hoặc `null`) |
| `HsoApi` | Event bus + snapshot JSON + command API + lịch sử |

Mặc định API **BẬT**, in sự kiện ra log (`HSO API {...}`, xem ở menu `Xem log HSO`).
Tắt/mở bằng menu **`AI API: Bật/Tắt`** (id 83) hoặc `HsoApi.enabled = false`.

---

## 1. Sự kiện

`HsoApi` tự phát sự kiện mỗi khi state đổi (so sánh trong `tick`), và `HsoMenu` phát
sự kiện khi người chơi bấm menu.

### Loại sự kiện

| `type` | Khi nào |
|---|---|
| `menu` | Người chơi chọn 1 mục menu (sau khi mod đã xử lý) |
| `state` | Map / khu / chết / HP / auto / goback / flags / kết nối lại thay đổi |
| `action` | `HsoBrain` đổi quyết định (WAIT, GO_MAP, GO_SPOT, HEAL, FARM) |

### Các `kind` thường gặp

| kind | Ý nghĩa |
|---|---|
| `select` | Chọn menu; `detail = "id=82 label=Pet an: Cam"` |
| `ready` | State đầu tiên sau khi vào game |
| `map` | Đổi map; `detail = "7->9 (Tên map)"` |
| `zone` | Đổi khu; `detail = "2->5"` |
| `dead` / `alive` | Chết / hồi sinh |
| `low_hp` / `hp_ok` | HP tụt dưới `HP_MIN_PCT` (45%) / hồi lên |
| `auto` | Auto của game bật/tắt |
| `goback` / `arrived` / `goback_off` | Bắt đầu về điểm farm / về tới / tắt |
| `flags` | Bất kỳ công tắc nào đổi; `detail` là JSON flags |
| `reconnect` | Auto login reset state |
| `decide` | `detail` = tên quyết định mới của `HsoBrain` |

### Ví dụ JSON

```json
{"type":"menu","t":1733366400123,"kind":"select","detail":"id=82 label=Pet an: Cam","map":7,"mapName":"...","x":1200,"y":840,"hp":900,"hpMax":1000,"dead":false,"channel":2,"mobs":3}
```

---

## 2. Snapshot state

`HsoApi.snapshotJson()` trả về JSON đầy đủ của state gần nhất:

```json
{
  "type":"state","loading":false,
  "map":7,"mapName":"...","x":1200,"y":840,
  "hp":900,"hpMax":1000,"hpPct":90,
  "dead":false,"moving":false,"auto":true,
  "channel":2,"tile":24,
  "zones":[1,2,3],
  "mobs":[{"id":123,"tpl":45,"x":1210,"y":850,"hp":300}],
  "npcs":[{"id":88,"cq":2,"x":1100,"y":800,"name":"..."}],
  "portals":[{"x":1000,"y":700,"name":"..."}],
  "flags":{
    "goback":true,"spot":true,
    "spotPos":{"map":7,"x":1200,"y":840,"channel":2},
    "combat":true,"pet":4,"login":true,"api":true,"agents":0
  }
}
```

Ngoài ra:

- `HsoApi.flagsJson()` — chỉ phần `flags`.
- `HsoApi.historyJson(maxChars)` — các sự kiện gần nhất (mỗi dòng 1 JSON).

---

## 3. Viết "não AI"

Tạo class implements `HsoAgent`. Trả về **chuỗi lệnh** nếu muốn điều khiển mod,
hoặc `null` nếu chỉ quan sát.

```java
public final class MyAgent implements HsoAgent {
    private long lastSay;

    public String onEvent(HsoEvent e) {
        // HP thấp -> nhắc (không spam)
        if (e.type == HsoEvent.STATE && "low_hp".equals(e.kind)) {
            long now = System.currentTimeMillis();
            if (now - lastSay > 10000L) {
                lastSay = now;
                return "say HP thap";
            }
        }
        // Vừa chọn "Tu danh" -> bật luôn pet ăn cam
        if (e.type == HsoEvent.MENU && "select".equals(e.kind)
                && e.detail.indexOf("id=80") >= 0) {
            return "pet 4";
        }
        return null;
    }
}
```

Đăng ký (1 dòng):

```java
HsoApi.setAgent(new MyAgent());
```

Có thể thêm nhiều agent: `HsoApi.addAgent(...)`, bỏ hết: `HsoApi.clearAgents()`.

> **Mặc định** `HsoApi` tự đăng ký `HsoRuleAgent` (rule mẫu). Sửa trực tiếp
> `HsoRuleAgent.onEvent()` để đổi hành vi, hoặc gọi `setAgent` để thay bằng agent
> của bạn. `HsoApi.flagsJson()` có `agents` để biết đang có bao nhiêu agent.

---

## 4. Command API

Agent trả về lệnh, hoặc gọi trực tiếp `HsoApi.command("...")`.
Kết quả trả về là chuỗi ASCII (để log/cho AI đọc).

| Lệnh | Việc |
|---|---|
| `goback on\|off\|toggle` | Bật/tắt Goback (= `HsoAutoFarm.setManual`) |
| `spot on\|off\|save\|clear` | Lưu / bỏ điểm farm |
| `combat on\|off\|toggle` | Bật/tắt tự đánh |
| `pet 0..4` / `pet off\|xanh\|vang\|tim\|cam` | Mức pet ăn |
| `login on\|off` | Auto login |
| `api on\|off` | Bật/tắt chính API |
| `verbose on\|off` | In JSON sự kiện ra log |
| `say <text>` | Bong bóng chat trên đầu nhân vật |
| `stop` | Dừng di chuyển |
| `revive [inplace]` | Hồi sinh (mặc định về làng) |
| `state` / `where` | Trả snapshot JSON |
| `flags` | Trả flags JSON |
| `events` | Trả lịch sử sự kiện JSON |
| `emit <kind> [detail]` | Tự phát 1 sự kiện state |
| `help` | Danh sách lệnh |

Ví dụ:

```java
HsoApi.command("goback on");
HsoApi.command("pet cam");
String s = HsoApi.command("state"); // JSON
```

---

## 5. Ghi chú kỹ thuật

- Mod compile bằng `-source 1.4`: **không** dùng generic, `StringBuilder`,
  enhanced-for, autoboxing.
- Chuỗi trong code nên để ASCII (tránh lỗi encoding khi javac); tên map/NPC lấy
  từ game thì vẫn giữ nguyên.
- `HsoApi.emit` chống gọi đệ quy agent (`busy`); lệnh do agent trả về không
  phát lại event.
- `tick()` chỉ phát khi giá trị **đổi**, không spam mỗi frame.
- Build lại: `powershell -ExecutionPolicy Bypass -File .\build.ps1`
  (file phát hành: `release/KnightOnline_v404.jar`).
