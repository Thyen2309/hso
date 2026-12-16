# HSO Mod — KnightOnline v4.0.4

Mod cho game **Hiệp Sĩ Online / KnightOnline v404** (Java ME), patch thẳng vào file jar.
Chơi bằng **HERO Emulator V2** hoặc **FreeJ2ME**.

## File phát hành (quan trọng)

Chỉ cần chuyển **1 file duy nhất** sang máy khác:

```text
release/KnightOnline_v404.jar
```

File này đã chứa đầy đủ mod + tài nguyên game. Không cần copy thư mục `src`, `tools`,
`build`, hay bất kỳ file nào khác. Mở trực tiếp bằng emulator là chạy.

`build.ps1` tự động cập nhật file release sau mỗi lần build.

## Chức năng

- **Goback**: chết thì về làng → tự đi qua map → về đúng điểm farm (map + toạ độ + khu).
  Map rộng / cửa ở xa: tự chia đoạn đường và có BFS dự phòng nên không bị đứng yên.
- **GoMap**: mở danh sách map, chọn map → tự tìm đường ngắn nhất và đi bộ tới map đó.
  Có sẵn tên map + đồ thị map của HSO, không cần dò thủ công toàn bộ.
- **Lưu điểm**: khoá điểm farm hiện tại (map + toạ độ + khu).
- **Tự đánh**: tự chọn quái gần nhất và dùng lần lượt skill trên 3 tab.
- **Auto login**: bị văng / thoát ra màn hình đăng nhập → tự bấm "Chơi Tiếp" sau 12s;
  ở màn hình chọn nhân vật → tự chọn sau 3s; mất kết nối thì đăng nhập lại 12s/lần.
- **Pet ăn**: tự cho pet ăn **trang bị** trong hành trang theo màu
  (Tắt / Xanh / Vàng / Tím / Cam). Chỉ ăn trang bị `+5` trở xuống, bỏ qua mề đay/đồ khoá.
- **Auto nhiệm vụ bang**: công tắc riêng, route về Khu phía Tây (map 34) tìm Benjamin rồi chỉ xử lý
  quest **tên "bang hội"** (không lẫn quest main khác của Benjamin). Kill objective dùng template +
  **tra tên quái → map** (bảng nhúng từ `Danh_Sach_Quai_Level_Map.xlsx`, xem `plans/quai-theo-map.md`)
  nên quest bang biết map ngay, **không phải roaming dò**. Học thêm `template → map` để lần sau đi thẳng.
  **Đã xác minh**: quest 1000 → `targetMap=45` (Cổng vào Hệ giới) từ "Quỷ mọc cánh". (Túi ≥2 ô khi trả thưởng.)
- **Auto nhiệm vụ thường**: công tắc riêng cho nhiệm vụ hàng ngày — NPC **"Zulu" (ID -8) ở map 35
  "Khu phía Đông"**. Tự nhận/làm/trả các nhiệm vụ hàng ngày (1200/1201/1202), nhận diện theo tên
  chứa "hàng ngày", hoàn toàn tách khỏi nhiệm vụ bang (bật cái này tự tắt cái kia). Quest săn quái
  route theo template → map học được; quest thu thập route tới map ghi trong mô tả (vd **Rừng chuột 71**),
  farm nhặt nguyên liệu tới đủ số, rồi **quay về Zulu trả thưởng**. Đường đi dùng lớp "cạnh thật" tự
  thu hoạch từ cổng mỗi map; riêng cụm 63–73 (Thành phố cảng…) vào bằng **đi thuyền NPC "Mr Haku"**
  (Cửa Biển 19 ↔ Thành phố cảng 67, 2 chiều). *Lưu ý: server yêu cầu **túi còn ≥2 ô trống** mới trả
  được thưởng — tự dọn túi khi đầy.*
- **Check max chỉ số** (luôn bật, không có nút tắt): mở bảng thông tin 1 trang bị trong Hành Trang →
  tự so các dòng chỉ số phụ với bảng max theo vị trí/Lv/phái, chèn chữ vàng `(+x)` cạnh dòng chưa max,
  thêm dòng `Thiếu <tên>: +<max>` và 2 dòng chú thích; món đủ max gắn chữ đỏ `Max chỉ số`. Có bảng max
  riêng cho vũ khí (theo phái + nguyên tố). Port từ `D:\LogicMaxChiSo`, đã xác minh hiển thị live trong HERO.
- **ESP / overlay**: chỉ đường tới điểm farm / bảng khu.

## Menu trong game

Trong game, góc **trên-phải HUD** có nút **`dt`** — bấm vào để mở **menu mod HSO**
(không cần mở menu "Tự động" của game nữa, tránh lẫn với Auto của game).

| Mục | Việc |
|---|---|
| `Goback: Bật/Tắt` | Bật mod goback + tự farm |
| `Luu diem: Bật/Tắt` | Khoá / bỏ khoá điểm farm hiện tại |
| `Tu danh: Bật/Tắt` | Tự đánh + dùng skill |
| `Tan cong DB: Bật/Tắt` | Tấn công đặc biệt (gửi packet skill trực tiếp) |
| `Danh nguoi choi: Bật/Tắt` | Cho Tấn công DB đánh cả người chơi (PK) khi mục tiêu gây sát thương được (mặc định Bật) |
| `Auto login: Bật/Tắt` | Tự đăng nhập lại khi văng |
| `Pet an: Tắt/Xanh/Vàng/Tím/Cam` | Tự cho pet ăn trang bị theo màu |
| `Auto nhiệm vụ bang: Bật/Tắt` | Tự nhận/làm/trả quest gắn với NPC Benjamin |
| `Auto nhiệm vụ thường: Bật/Tắt` | Tự nhận/làm/trả nhiệm vụ hàng ngày gắn với NPC Zulu (map 35) |
| `Auto Pho Ban` | Phó bản Ngã Tư Tử Thần: Free / Ngọc(5) / Free+Ngọc |
| `Auto Me Cung: Bật/Tắt` | Tự chạy mê cung (map 105..115), dùng sao thành 241 |
| `GoMap` | Chọn map → tự đi bộ tới map đó |
| `Xem log HSO` | Xem log gần đây |

Menu **Tự động** (nút A) giờ chỉ còn chức năng của game, không còn item mod.

## Cách dùng nhanh

1. Mở `release/KnightOnline_v404.jar` bằng emulator.
2. Đăng nhập, vào game, đi tới bãi farm.
3. Bấm nút **`dt`** trên HUD (góc trên-phải):
   - bấm `Luu diem` để khoá điểm farm,
   - bấm `Goback` để bật,
   - muốn tự đánh thì bật `Tu danh`,
   - muốn pet ăn đồ thì bấm `Pet an` chọn màu,
   - muốn đi map khác thì bấm `GoMap`, chọn trang/map rồi bấm tên map.
4. Xem log trong game ở `Xem log HSO` hoặc console emulator (tiền tố `HSO`).

## Build lại (chỉ khi sửa code)

Yêu cầu: Windows + PowerShell + JDK 8 trong `tools/jdk8/...` (đã có sẵn trong repo).

```powershell
powershell -ExecutionPolicy Bypass -File .\build.ps1
```

Build sẽ:
1. compile mod trong `src/mod`,
2. patch `KnightOnline_v404.jar`,
3. cập nhật `dist/KnightOnline_mod.jar`,
4. cập nhật file phát hành `release/KnightOnline_v404.jar`.

> Chỉ cần file trong `release/` để chuyển máy. Các thư mục `src`, `tools`, `build`
> phục vụ việc phát triển, không cần mang theo khi chơi.

## Backup

Các bản snapshot nằm trong `backup/snapshot_<ngày_giờ>/`.
Mỗi snapshot gồm source mod, tools source, build script, NOTES, jar đã patch.

Khôi phục: copy `backup/snapshot_.../mod/*.java` đè `src/mod/` rồi build lại.

## Tiến trình phát triển (nhật ký)

Cập nhật gần nhất: **2026-12-08**.

### Quest bang tra tên quái → map (bỏ roaming) (2026-12-09)
- Nhúng **bảng tên quái → map id** vào `HsoQuest` (`MONSTER_KEY`/`MONSTER_MAP`, khoá đã bỏ dấu bằng
  `\u`-escape, ASCII-safe) từ `Danh_Sach_Quai_Level_Map.xlsx` (103 quái; bảng tra ở `plans/quai-theo-map.md`).
- `targetMap(quest)`: ưu tiên **tên map** trong text; nếu không có thì tra **tên quái** (`mapForMonster`,
  chuẩn hoá chữ thường/gộp khoảng trắng) → ra map id. Nhờ vậy quest bang (text chỉ ghi tên quái) route
  thẳng. Log `Auto NV: ten quai -> map <id>` (chỉ 1 lần).
- **Đã xác minh**: quest 1000 → `targetMap=45`, `BFS route map=45`, không còn `do map san`/roaming.

### Auto nhiệm vụ bang chạy được trên acc có bang (2026-12-08)
- Chọn đúng nhân vật khi auto-login (`hso_char.txt` / `preferCharName`, ưu tiên tên "bongtoi").
- Chỉ nhận quest **tên "bang hội"**; cố định Benjamin ở map 34; bấm nút "Bang Hội" khi không có "Nhiệm vụ".
- Tìm map săn cho quest bang: roam ưu tiên map cao (bỏ cụm thuyền 63–73 lượt đầu), timeout bỏ qua map
  không tới được, khớp cả tên quái trong text; học `template → map` (RMS `hso_hunt`).
- **Đã xác minh live**: quest 1000 "NV bang hội: đi săn quái vật" (200 "Quỷ mọc cánh", template 70) →
  route 34→…→45 "Cổng vào Hệ giới" → farm đúng, tiến độ tăng, học `template 70 -> map 45`.
- Bảng tra quái→map: `plans/quai-theo-map.md`.

### Auto nhiệm vụ thường chạy hết vòng + đi thuyền 2 chiều (2026-12-08)
- **Đồ thị map — lớp "cạnh thật"**: `HsoMapGraph` thêm `SEEN/REAL/FAIL[92][92]`, `harvest()`,
  `frontier()`, `usable()`; lưu RMS `hso_graph2`. Mỗi map khi vào sẽ đọc danh sách cổng thật để ghi
  cạnh thật và bỏ cạnh đoán sai (`graph: harvest ...`, `graph: drop guess ...`). `markBad` chỉ bỏ
  cạnh thật sau 3 lần thất bại. Đã gỡ 2 cạnh đoán sai `37-68`, `19-37`.
- **Đi thuyền (cạnh NPC)**: `HsoBoat` tự tới NPC "Mr Haku" và bấm "Đồng ý" để đi
  **Cửa Biển (19) ↔ Thành phố cảng (67)** (NPC -54 ở map 19, -71 ở map 67). `HsoMapGraph.BOAT` giữ
  cạnh 2 chiều nên `nextHop` biết đường cả đi lẫn về.
- **Explorer cho quest thu thập**: khi mục tiêu chưa có đường, `HsoQuest` đi tới map chưa thu hoạch
  gần nhất (`frontier`) để mở dần đường; có ngân sách hop/phút.
- **Trả thưởng**: sửa 3 lỗi khiến không trả được — (a) mở menu "Nhiệm vụ" (action 5) khi quest đã
  FINISH (trước đây `objectivesComplete` = false vì hết bộ đếm); (b) chấp nhận trang mô tả `bl.r == 1`
  khi trả; (c) không xoá `pendingConfirmQuestId` mỗi tick khi đang có quest (khiến dialog xác nhận
  không bao giờ được bấm).
- **Đã xác minh live (HERO)**: nhận NV 1200 "tìm dược thảo" → đi thuyền 19→67 → 70→64→**Rừng chuột 71**
  → farm **Chuột xanh (template 115)** tới đủ 50/50 → đi thuyền về 67→19 → 24→23→20→34→33→**Zulu (map 35)**
  → mở "Nhiệm vụ" → "Hoàn thành". Bước trả thưởng chỉ vướng **server yêu cầu túi ≥2 ô trống** (dialog
  "Hành trang trống ít nhất 2 ô"); dọn túi là xong. **Không** làm auto bán/vứt đồ (theo quyết định).
- Marker test: `hso_nvthuong.txt`, `hso_npcdump.txt`; `HsoState` thêm `mobName`/`item*` và debug dump
  in cả tên quái + vật phẩm rơi để dò map/nguyên liệu.

### Tách 2 chức năng nhiệm vụ + Check max chỉ số (2026-12-08)
- **Check max chỉ số**: `HsoMaxStat.java` port từ `D:\LogicMaxChiSo` (bảng max theo vị trí/Lv/phái +
  DP khớp mềm + bảng vũ khí), `HsoItemInfo.java` chèn chú thích vào panel `dx` (hook
  `dx.b(n,boolean)` qua injector). Chữ vàng `(+x)` ghi vào `aE/aH`, dòng thiếu ghi vào `aD`, panel
  tự kéo lên bằng `aN -= added*er.aj` để không bị nút Menu/Hủy đè. **Đã xác minh live trong HERO**:
  "Mũ áo ảnh [Sát thủ] Lv72" hiện `+ Máu: 17% (+3.4%)` + dòng `Thiếu Tự phục hồi máu`.
- **Tách nhiệm vụ**: `HsoQuest` giờ chạy 2 chế độ qua `daily()` — bang (Benjamin, map 34) và thường
  (hàng ngày, NPC "Zulu" ID -8, map 35). Menu có 2 mục riêng, loại trừ nhau; cờ `guildQuestOn` và
  `dailyQuestOn`. `HsoAutoFarm.enableGameAuto()` và hồi sinh áp dụng cho cả 2.
- NPC Zulu = `-8` ở map 35 "Khu phía Đông" (tra bằng marker `hso_npcdump.txt`).
- **Đã xác minh logic NV thường**: engine tự nhận nhiệm vụ 1202 "NV hàng ngày: đi săn quái vật",
  route tới map 39 "Vách đá cheo leo", thấy đúng quái template 63, học map săn. Tiến độ chưa tăng do
  acc test yếu chết ngay ở map 39 — cần acc khoẻ hơn để xác minh đủ 100/100 + trả quest.
- Marker test thêm: `hso_nvthuong.txt` (bật NV thường), `hso_npcdump.txt` (dump NPC map),
  `hso_openbag.txt` (mở Hành Trang + chọn trang bị), `hso_resume.txt`.
- Công cụ test: `tools/desk/fgclick.ps1` (focus HERO bằng ALT + click) và `tools/desk/herocap.ps1`
  (PrintWindow + topmost) — dùng khi phần mềm net bị chiếm foreground.

### Auto Phó Bản — vừa tích hợp, cần kiểm thử trong game
- Đã reverse engineer `DAO_HSO_COMPAT_x1_standalone.jar`, class `a.aS` và `a.AUTO`,
  rồi thêm `src/mod/HsoDungeon.java` vào bản HSO hiện tại.
- Menu HSO có mục `Auto Pho Ban`; các lựa chọn loại trừ nhau: Free, vào bằng 5 ngọc,
  Free hoặc ngọc, và Tắt. Chế độ Free tự tắt nếu prompt báo phí ngọc để tránh tiêu ngọc ngoài ý muốn.
- Trên map 1/33/34/67/69, mod đi tới tọa độ entry đã reverse engineer; nếu thấy NPC có tên
  Phó chỉ huy thì tương tác qua object NPC. Tại entry map 1/34/69 dùng action packet của client HSO
  `gr.a().a((short)-37, (byte)0, (byte)0)`, chỉ gọi khi ở gần tọa độ và đã hết cooldown.
- Khi prompt vào phó bản hiện trong hộp thoại HSO, chỉ chọn nút xác nhận nếu nội dung khớp
  Ngã Tư Tử Thần / Phí 5 ngọc. Không dùng bùa về làng khi map không nhận diện được.
- Trong map 48 chọn quái sống gần mốc Thiên thạch và dùng luồng đánh đặc biệt hiện có;
  nếu chưa thấy mốc thì tạm so khoảng cách từ vị trí người chơi và tiếp tục dò mốc ở các tick sau. Auto nhiệm vụ bang được nhường
  quyền điều khiển khi Auto Phó Bản đang di chuyển.
- Đã build `KnightOnline_v404.jar`, `dist/KnightOnline_mod.jar` và
  `release/KnightOnline_v404.jar`; `tools/verify-midlet.ps1` xác nhận MIDlet load/verify thành công.
- **Chưa kiểm thử end-to-end trong HERO/game.** Cần xác nhận NPC/action -37 mở đúng cổng ở từng map,
  lựa chọn dialog có vào đúng phó bản, và target/combat map 48 hoạt động. DAO map 93 không được port
  vì HSO build này chỉ có map graph 0..91. Nếu cổng map nào dùng tương tác khác, lấy log và map/NPC
  thực tế để sửa; không đánh dấu hoàn tất chỉ dựa trên build.
- Sửa ngày 2026-12-07 sau báo lỗi: packet mở cổng đã đổi từ nhầm `gr.a(-37,0,0)` (packet 52)
  sang `gr.b(-37,0,0)` (packet -30, đúng với DAO). Khi Auto Phó Bản bật, Auto NV bang không còn
  được chạy hay bấm Benjamin; NPC Phó chỉ huy cũng được tìm trực tiếp từ object `by`, không phụ thuộc
  bộ lọc NPC chung.

### Tiến trình hiện tại: thanh kỹ năng 6 ô và lỗi nạp HERO
- Nguồn chính đang build nằm ở `D:\hso\src\mod` và `D:\hso\tools\src\Inject.java`.
  Thư mục `hsoAI\` là nhánh/thử nghiệm riêng; đừng sửa nhầm rồi build bằng `build.ps1` ở root.
- `HsoSkillSlots.ensure()` mở rộng 3 thanh `cm.z` thành **6 slot**; `HsoCombat` duyệt 6 slot.
- Injector đã đồng bộ menu gán phím trong `em.class` và `en.class` xuống 6 slot. Với JAR cũ
  đã bị patch thành 10, injector nhận diện hằng `BIPUSH 10` sau marker menu và đổi về 6.
- Chạy `powershell -ExecutionPolicy Bypass -File .\tools\verify-midlet.ps1` để kiểm tra lớp MIDlet
  có trong JAR và JVM 8 verify/load được. Hiện script chạy thành công.
- Đã build bằng `powershell -ExecutionPolicy Bypass -File .\build.ps1`.
  `release\KnightOnline_v404.jar` tồn tại, ZIP đọc được, có `com/silverknight/TemMidlet.class`
  (class version 45), `HsoSkillSlots.class` và `HsoCombat.class`.
- **Chưa xác nhận chạy được trong HERO:** emulator hiển thị `Lỗi nạp game: com.silverknight.TemMidlet`.
  Một harness Java với `-Xverify:all` nạp/verify được lớp MIDlet; gọi constructor ngoài emulator
  dừng ở NPE của `Displayable` vì harness không khởi tạo giao diện MIDP. Đây chưa phải bằng chứng
  game chạy được hoặc lỗi HERO đã được sửa. Cần thu stack/log thật từ HERO hoặc đối chiếu một JAR
  gốc đã biết chạy được; sau đó nạp lại và xác nhận thấy **đúng 6 ô** trong game.
- Không đánh dấu hoàn tất cho tới khi vào được game, chụp được 6 ô và xác nhận ô thứ 6 nhận chạm.

### Auto nhiệm vụ bang — trạng thái hiện tại
- Công tắc riêng `Auto nhiệm vụ bang: Bật/Tắt`; bật không bật Goback/farm chung.
- Quest đang làm/đã hoàn thành chỉ được nhận diện khi `bl.o` khớp ID Benjamin; quest chờ nhận dùng
  `bl.p`. Không đọc `cy.g.R` hay quest list chung làm bằng chứng là nhiệm vụ bang.
- Menu chỉ được tự xử lý khi item do NPC object `by` của Benjamin tạo ra hoặc là quest `bl` gắn
  với Benjamin. Menu thường/dialog không liên quan bị bỏ qua.
- Trang mô tả quest dùng action `eo.f == 0` để sang trang và `eo.f == 1` để nhận. Mod bấm theo
  action ID và chỉ khi quest đang chờ nhận được gắn với Benjamin.
- Hộp thoại mở đầu được nhận diện thêm qua context `fn.G` (NPC ID), `fn.I == 2`; nút Nhiệm vụ
  được kích hoạt theo action ID `5`, có log xác nhận.
- Khu phía Tây có map ID `34` trong bảng `fr.hK`, dùng làm đích đầu tiên để tìm Benjamin. Kill
  objective (`m == 1`) lọc theo `bl.D/E/F`, dùng map graph nếu nội dung quest nêu duy nhất map.
- **Chưa hoàn tất end-to-end:** chưa hỗ trợ objective vật phẩm, đầy túi/hết lượt hay mất kết nối. Chưa test
  được trong HERO do lỗi nạp MIDlet đã ghi ở trên.
  luồng nhận/trả thưởng trên HERO. Mất kết nối đang do `HsoReconnect` quản lý chung, chưa test cùng quest.
- Tài liệu người dùng gửi là gợi ý thiết kế. Chưa lấy các giá trị giả định như ID NPC/map hay cú pháp
  menu trong ví dụ làm hằng số của game; cần log thực tế để hoàn thiện các nhánh còn thiếu.

### Cách tiếp tục
1. Đọc mục này, `AI_HANDOFF.md`, và `NOTES.md` trước khi sửa.
2. Kiểm tra lỗi khởi chạy từ HERO bằng log/stack trace; ảnh hiện có chỉ cho biết tên MIDlet.
   Xác minh JAR gốc với cùng emulator để tách lỗi emulator/đường dẫn khỏi lỗi patch.
3. Sửa và build từ root (`D:\hso`). Sau build, kiểm tra ZIP/class; nạp đúng
   `D:\hso\release\KnightOnline_v404.jar` vào tab game mới trong HERO.
4. Kiểm tra màn hình game: 6 ô nhìn thấy, không bị nút đổi thanh che, chạm ô 6 dùng đúng skill.
   Nếu lỗi lại, ghi log/stack và ảnh mới vào đây; không tuyên bố fix chỉ từ build thành công.

### Đã xong
- Goback, GoMap (đồ thị map + RMS), Lưu điểm, Tự đánh + skill, Auto login, Pet ăn theo màu.
- **Auto Phó Bản (Ngã Tư Tử Thần)**: menu `Auto Pho Ban` với 3 chế độ (Free / Ngọc(5) / Free+Ngọc).
  `HsoDungeon` tự đi tới "Phó chỉ huy", tự xác nhận cửa vào (packet -30/-32), vào map 48 thì
  tự đánh quái quanh mốc "Thiên thạch". (Đã port từ DAO_HSO_COMPAT, chưa xác nhận end-to-end HERO.)
- **Auto Mê Cung**: menu `Auto Me Cung` (`HsoMecung`). Tự dùng "sao thành" (item 241) ở map 1/33/67/93,
  tự đi các map 105..115, tự thử cửa map 109/112, ra map 108 thì gửi lệnh NPC -87. Port từ DAO_HSO_COMPAT.
- **Auto NV**: state machine `ACCEPT/WORK/RETURN/RECOVER`; dùng `bl.D/E/F` theo dõi objective,
  target quái theo template, parse map từ mô tả và route BFS + "cạnh thật"/đi thuyền. **Đã xác nhận
  live** vòng NV thường (nhận → đi thuyền → farm → đủ → đi thuyền về → tới NPC → "Hoàn thành"),
  chỉ còn bước trả thưởng vướng quy tắc túi ≥2 ô trống của server.
- Sửa lỗi bấm nhầm **"Kho bang"**: chỉ bấm mục có "NV bang"/"săn quái"/"nguyên liệu"/"tìm kiếm",
  bỏ qua mục có chữ "kho".
- Build 1 file: `release/KnightOnline_v404.jar` (tự cập nhật sau mỗi lần build).

### Đang kiểm thử
- Thêm công cụ điều khiển máy tính để tự test: `tools/desk/Desk.java`
  (capture / click / key / paste / ctrlv / size / probe) và `tools/desk/win.ps1` (liệt kê/focus cửa sổ).
- Thêm **instrument tạm** (dùng để debug, có thể gỡ sau):
  - `HsoLog` ghi thêm ra file: `-Dhso.log=<đường dẫn>` hoặc mặc định `%TEMP%/hso_run.log`.
  - `HsoOverlay.touchDown` log toạ độ touch + hộp nút `dt` + `hit`.
  - `HsoAutoFarm` đọc marker `%TEMP%/hso_auto_nv.txt` → **tự bật Auto NV** khi test (không cần menu).
- **Vướng mắc hiện tại**: bấm nút `dt` trên bản đang chạy bị "xuyên" xuống game (nhân vật di chuyển),
  menu mod không mở → chưa xác nhận end-to-end Auto NV. Cần nạp bản build mới (có log) vào HERO
  rồi xem `hso_run.log`; nếu vẫn trượt, sửa hit-test `dt` cho khớp toạ độ touch của emulator.

### Môi trường test
- Game/mod chạy trên **máy local** (hostname `NgDuyThien`), mở bằng **HERO Emulator V2**
  (`C:\Users\PC\Desktop\mod\modhr\HERO-Emulator-V2.jar`). Đây là **MicroEmulator**.
- Có thêm một phiên **Remote Desktop tới `180.93.111.127`** (máy khác) — không liên quan,
  đừng nhầm jar local với jar trên máy remote.
- HERO là 1 instance (có `~/.microemulator/microemulator.lock`). Build patch trực tiếp vào jar
  (file không bị khoá khi HERO đang chạy), nhưng phải **nạp lại jar** thì code mới mới có hiệu lực.

## Ghi chú

- Chi tiết kỹ thuật: xem `NOTES.md` và `AI_HANDOFF.md`.
- Log mod có tiền tố `HSO`.
- Nếu auto login dừng ở màn hình lạ, gửi log `HSO ... AUTO LOGIN ...` để chỉnh.
- Nếu pet không ăn, gửi log `pet an: khong co trang bi phu hop ...` kèm các field
  `u`, `mau`, `p`, `ab`.
