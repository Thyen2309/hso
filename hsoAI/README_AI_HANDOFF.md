# HSO AI — Handoff Document (cho AI/người kế tiếp đọc hiểu ngay)

> **Mục đích**: Ghi lại toàn bộ tiến trình, kiến trúc, và kế hoạch tiếp theo để AI hoặc dev mới có thể tiếp tục lập tức mà không cần hỏi han.

---

## 1. Tóm tắt dự án

| Thư mục | Vai trò |
|---|---|
| `D:\hso` | **Mod HSO gốc** (KnightOnline v404) — **KHÔNG CÓ AI**. Chỉ có Goback, Lưu điểm, Tự đánh, Auto login, Pet ăn, ESP. File phát hành: `release/KnightOnline_v404.jar`. |
| `D:\hso\hsoAI` | **Project AI riêng** — chứa toàn bộ code AI (HsoApi, HsoEvent, HsoAgent, HsoRuleAgent) + build script riêng. File phát hành: `release/KnightOnline_hsoAI.jar`. **Không ghi đè lên mod gốc**. |

**Build AI**:
```powershell
powershell -ExecutionPolicy Bypass -File D:\hso\hsoAI\build.ps1
```
→ Đọc `base/KnightOnline_v404.jar` (copy từ mod gốc), patch, xuất `dist/` + `release/`.

---

## 2. AI API hiện có (đã build sẵn trong hsoAI)

### Files chính
```
hsoAI/src/mod/
├── HsoEvent.java      # Sự kiện: menu/select, state/*, action/decide, (sẽ thêm CHAT)
├── HsoAgent.java      # Interface: String onEvent(HsoEvent e) — trả lệnh hoặc null
├── HsoApi.java        # Event bus, snapshot JSON, command API, history, auto-register HsoRuleAgent
├── HsoRuleAgent.java  # Rule mẫu (đang có: low_hp → say, arrived → say, menu 80 → say)
└── ... (các file HSO gốc: HsoAutoFarm, HsoAdapter, HsoMenu, ...)
```

### Sự kiện hiện có (HsoApi tự phát khi state đổi)
| Type | Kind | Khi nào |
|---|---|---|
| `menu` | `select` | User bấm menu (id + label) |
| `state` | `ready/map/zone/dead/alive/low_hp/hp_ok/auto/goback/arrived/goback_off/flags/reconnect` | Map/khu/HP/chet/goback/flags đổi |
| `action` | `decide` | HsoBrain đổi WAIT/GO_MAP/GO_SPOT/HEAL/FARM |

### Command API (HsoAgent trả về hoặc gọi HsoApi.command())
```
goback on|off|toggle
spot on|off|save|clear
combat on|off|toggle
pet 0..4 | off|xanh|vang|tim|cam
login on|off
api on|off
verbose on|off
say "text"
stop
revive [inplace]
state | flags | events
emit <kind> [detail]
help
```

### Xem log trong game
- Menu **Tự động** → `Xem log HSO`
- Dòng AI: `HSO API {"type":"state","kind":"map",...}`

---

## 3. Yêu cầu mới: **Chat Command `/dibuon`** (User gõ chat → AI hỏi đáp → thực hiện)

### User story
1. User gõ `/dibuon` trong ô chat game
2. Mod bắt lệnh → AI trả lời: `"Buôn gì? 1=Gạo 2=Thủy_tinh 3=Đỏ_đen (gõ /1 /2 /3)"`
3. User gõ `/1` → AI hỏi: `"Mua hay bán? /mua /ban"`
4. User gõ `/mua` → AI:
   - Tìm NPC buôn gần nhất (cQ=2, tên chứa "buôn")
   - `moveTo` tới NPC
   - `talkTo` mở menu giao dịch
   - Chọn mua Gạo (logic parse menu trade)
   - `say "Đã mua xong"`

### Tại sao dùng AI thay vì tool mod cứng?
- AI **xử lý tùy trường hợp**: NPC buôn ở map khác, đổi kênh, tránh PK, túi đầy tự bán rác, giá biến động...
- Tool mod cứng chỉ làm theo script cố định, không thích ứng được.

---

## 4. 2 Kiến trúc triển khai (chọn 1)

### A. Local AI (Khuyên làm trước — **0 token**, realtime, chạy trong mod)
| Thành phần | Việc làm |
|---|---|
| `HsoEvent.java` | Thêm `public static final int CHAT = 4;` |
| `HsoApi.java` | Thêm `emitChat(String rawText)` + parse `/cmd` → phát event `chat` |
| `HsoAdapter.java` | Thêm helper: `findNearestBuonNpc()`, `tradeBuy(itemName)`, `tradeSell(itemName)`, `parseTradeMenu()` |
| `HsoRuleAgent.java` (hoặc class mới `HsoTradeAgent`) | State machine hội thoại: `IDLE → WAIT_BUON_TYPE → WAIT_ACTION → EXECUTING` |
| Hook chat input | Tìm nơi game xử lý chat (`er.d` hoặc `cy.g.a()`) → inject gọi `HsoApi.emitChat()` |

**Ưu**: Free, nhanh, không cần network, dễ debug.
**Nhược**: Logic viết cứng bằng Java, thêm case mới phải compile lại.

### B. External LLM (HTTP → Python/OpenAI — **tốn token**, linh hoạt)
```
[Mod Java ME] --HTTP POST--> [Python Flask] --OpenAI API--> [GPT-4o-mini] --JSON cmd--> [Mod]
```
| Thành phần | Việc làm |
|---|---|
| Mod | Thêm `HttpClient` (Java ME `HttpConnection`), async thread, timeout/retry |
| Python server | `server.py` Flask nhận JSON `{state, chat, history}` → prompt LLM → trả `{"cmd":"...", "speak":"..."}` |
| Prompt engineering | System prompt: "Bạn điều khiển KnightOnline. Trả về JSON lệnh hợp lệ." |

**Ưu**: AI "nghĩ" được, xử lý case chưa từng thấy, ngôn ngữ tự nhiên.
**Nhược**: Tốn tiền token (~$0.5-2/ngày), latency mạng, phức tạp hơn.

---

## 5. Kế hoạch chi tiết (Next Steps)

### Phase 1: Local AI Chat Command (1-2 ngày)
- [ ] Thêm `CHAT` event type vào `HsoEvent.java`
- [ ] Thêm `emitChat(String)` vào `HsoApi.java`
- [ ] Hook chat input trong game (tìm `er.d` hoặc `cy.g.a(String,boolean)`)
- [ ] Thêm helper trade trong `HsoAdapter.java`: `findNpcByNameKeyword()`, `tradeExecute(type, item)`
- [ ] Viết `HsoTradeAgent.java` implements `HsoAgent` (state machine hội thoại)
- [ ] Đăng ký agent: `HsoApi.setAgent(new HsoTradeAgent())` (hoặc `addAgent`)
- [ ] Test: gõ `/dibuon` → hỏi đáp → đi NPC → mua/bán → báo xong

### Phase 2: Mở rộng command set (tuần sau)
- [ ] `/didao` — tự đi đào mỏ (tìm NPC đào, move, khai thác)
- [ ] `/neboss` — né boss/PK (chạy về làng hoặc đổi kênh)
- [ ] `/cauhinh` — xem/sửa config qua chat (`/set FARM_RADIUS 200`)
- [ ] `/trangthai` — trả `state` JSON gọn

### Phase 3: External LLM (nếu Phase 1 chưa đủ)
- [ ] Thêm `HttpClient` class trong mod (Java ME)
- [ ] Viết `server.py` Flask + OpenAI integration
- [ ] Prompt engineering cho KnightOnline context
- [ ] Fallback: LLM fail → dùng Local AI rule

---

## 6. File quan trọng cần đọc/hiểu trước khi code

| File | Nội dung |
|---|---|
| `hsoAI/API.md` | Full spec API (event, command, snapshot, viết agent) |
| `hsoAI/src/mod/HsoApi.java` | Event bus, command parser, tick loop |
| `hsoAI/src/mod/HsoAdapter.java` | `moveTo`, `talkTo`, `findNpc`, `readState` — helper game |
| `hsoAI/src/mod/HsoAutoFarm.java` | Vòng lặp chính, gọi `HsoApi.tick()` mỗi ~150ms |
| `hsoAI/src/mod/HsoMenu.java` | Menu inject, `menuSelected` emit event |
| `hsoAI/src/mod/HsoRuleAgent.java` | Template rule — copy sửa thành `HsoTradeAgent` |
| `hsoAI/build.ps1` | Build script — chỉ đọc `../tools`, ghi trong `hsoAI/` |

---

## 7. Lưu ý kỹ thuật (Java ME 1.4)

- **KHÔNG** dùng: generic (`List<String>`), `StringBuilder`, enhanced-for (`for x: list`), autoboxing, lambda, try-with-resources.
- Dùng: `Vector`, `StringBuffer`, `for (int i=0; i<n; i++)`, ép kiểu thủ công `(short)val`, `catch (Throwable t)`.
- Chuỗi trong code nên ASCII; text tiếng Việt dùng `fr.*` của game.
- Compile: `-source 1.4 -target 1.4` (JDK 8 u514 trong `tools/jdk8/`).

---

## 8. Cách test nhanh

```powershell
# 1. Build AI
powershell -ExecutionPolicy Bypass -File D:\hso\hsoAI\build.ps1

# 2. Mở emulator (Hero V2 / FreeJ2ME) với file:
D:\hso\hsoAI\release\KnightOnline_hsoAI.jar

# 3. Vào game → Menu Tự động → bật "AI API: Bật" (mặc định bật)
# 4. Mở "Xem log HSO" → thấy dòng: HSO API {"type":"state","kind":"ready",...}
# 5. Gõ chat: /dibuon  (sau khi Phase 1 xong)
```

---

## 9. Câu hỏi thường gặp (FAQ)

**Q: Mod gốc `D:\hso` bị ảnh hưởng không?**
A: **Không**. `hsoAI` copy base jar, build riêng, không ghi ra `D:\hso`.

**Q: Muốn cập nhật mod gốc mới vào AI thì làm sao?**
A: Copy `D:\hso\KnightOnline_v404.jar` → `D:\hso\hsoAI\base\KnightOnline_v404.jar` → build lại `hsoAI`.

**Q: Token OpenAI tốn bao nhiêu?**
A: ~500-2000 token/lệnh. 100 lệnh/ngày ≈ $0.5-2 (gpt-4o-mini). Local AI = $0.

**Q: Có thể chạy song song Local AI + External LLM?**
A: Có. `HsoApi.addAgent(localAgent); addAgent(llmAgent);` — agent nào trả lệnh trước thì chạy (hoặc ưu tiên config).

---

## 10. Liên hệ / Context cho AI tiếp theo

- **Người khởi tạo**: User muốn "AI điều khiển bằng chat command `/dibuon`..."
- **Mục tiêu cuối**: Bot tự chơiKnightOnline hoàn toàn tự động, thích ứng mọi tình huống.
- **Trạng thái**: Phase 0 (API xong) → **Đang chờ bắt đầu Phase 1**.
- **File này**: `hsoAI/README_AI_HANDOFF.md` — đọc xong là biết làm gì tiếp.

---

> **Hành động tiếp theo**: Bắt đầu **Phase 1** — thêm `CHAT` event + hook chat + `HsoTradeAgent`.  
> Ước lượng: 4-6h code + test.  
> File bắt đầu sửa: `HsoEvent.java` → `HsoApi.java` → `HsoAdapter.java` → `HsoTradeAgent.java` (mới).