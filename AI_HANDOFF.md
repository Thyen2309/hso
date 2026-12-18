# AI HANDOFF — HSO mod (KnightOnline v404)

> File này ghi lại **toàn bộ quá trình** đã làm để AI/người khác đọc là tiếp tục được ngay.
> Đọc kèm `NOTES.md` (kiến trúc + field mapping của game).

## 0. Vị trí & môi trường

- Thư mục dự án hiện tại: `D:\hso`
  (trước đây từng nằm ở `E:\hso` / `C:\Users\PC\...`; `build.ps1` tự lấy thư mục chứa script).
- JDK: `tools\jdk8\jdk8u514-b01\bin` (Java 8, compile `-source 1.4 -target 1.4`).
- ASM: `tools\asm.jar`; injector: `tools\src\Inject.java`.
- Game: `KnightOnline_v404.jar` (bị patch trực tiếp). Bản phát hành copy ở `dist\KnightOnline_mod.jar`.

### Build
```powershell
powershell -ExecutionPolicy Bypass -File "C:\Users\PC\Desktop\mod\New folder\hso\build.ps1"
```
Build sẽ: compile stub → compile `src\mod\*.java` → compile injector → chạy `Inject`
(patch `com/silverknight/a.class` + `cy.class`, replace các class mod) → ghi đè `KnightOnline_v404.jar` và copy ra `dist` + `release`.

> **Bản phát hành:** `release\KnightOnline_v404.jar` — chỉ 1 file duy nhất, mod đã patch
> bên trong, copy sang máy khác là chạy. `build.ps1` tự cập nhật file này mỗi lần build.

> Injector **idempotent**: chạy lại thì báo `tick hook da co` / `menu hook da co` và bỏ qua.
> Vì vậy thêm/bớt item trong `HsoMenu.add` **không cần** re-inject — chỉ cần build lại (class mod được replace).

## 1. Hook đang có trong game (quan trọng)

- `com.silverknight.a.b()` → `HsoAutoFarm.tick()` mỗi frame.
- `com.silverknight.a.paint(Graphics)` → cuối hàm gọi `HsoOverlay.paint(g)` (ESP).
  Injector **xóa call cũ** rồi thêm lại → tránh chèn lặp.
- Menu: injector chèn `HsoMenu.add(t2)` vào **2 chỗ** trong `cy.class`:
  - `cy.i()` (menu "Chức năng", title `fr.dG`): item đầu là `this.I` có `f == 15`.
  - `cy.q()` (menu "Tự động", title `fr.dq`): item đầu là `cy.b().J` (id 16).
  - `HsoMenu.add` tự bỏ qua menu "Chức năng" bằng `isFunctionMenu()` (item đầu `f == 15`).
    **⇒ Các item mod thực tế nằm ở menu `cy.q()` ("Tự động").**
  - Muốn mở lại menu này từ code: `cy.b().q()`.

## 2. Field mapping game đã xác nhận

| Ý nghĩa | Truy cập |
|---|---|
| Map id / kích thước | `er.u.m`, `er.u.o`, `er.u.p` |
| Tile size | `ge.C` (=24) |
| Nhân vật mình / vị trí | `cy.g`, `cy.g.bg`, `cy.g.bh` |
| HP / max | `cy.g.bD`, `cy.g.bE` |
| Chết | `cy.g.db == 4` hoặc `bD <= 0` |
| Mục tiêu đang chọn | `cy.i` (public static `bj`) |
| Auto của game | `cm.p > -1` |
| Danh sách object map | `cy.k` (vector `t`) |
| Cửa map / tên map | `ge.j` (`fo.v` tên), `fr.hK[mapId]` |
| Khu hiện tại (chỉ số) | `ge.L` |
| Danh sách khu | `ge.M` (số khu), `ge.F[]` (id/icon), mở bằng packet `V` (cmd 54) |
| Đổi khu | `gr.a().e((byte)index)` = cmd 51 (giống menu id 13) |
| Xác nhận đổi khu | packet `U` set `ge.L`, teleport nhân vật |
| NPC | `bj` với `cQ == 2`, tên ở `cX`; biển "khu" là NPC này |
| Bảng khu (theo ảnh user) | biển gỗ ghi chữ **"khu"**; phải đứng gần mới bấm đổi được |
| Skill bar | `cm.z[tab][slot]`, `tab` 0..2, `slot` 0..5 (6 slots after `HsoSkillSlots.ensure()`) |
| Slot loại | `fx.c`: `fx.f`(=0)=skill, `fx.g`(=1)=bình, `fx.e`(=-1)=trống |
| Tab đang chọn | `cm.d` |
| Dùng skill/đánh | `cy.g.a(slot, true)` (giống bấm phím nóng; tự kiểm CD/MP/tầm) |
| Đánh thường (slot 2 mặc định) | skill id 0 |
| Hồi sinh | `cy.g.a(3,0)` về làng, `cy.g.a(1,0)` tại chỗ |

## 3. Lịch sử những gì đã làm (theo thứ tự)

### Cập nhật 2026-12-15 — Tách "Tấn công người" (PK) khỏi "Tấn công DB"; quy tắc backup
- **Quy tắc mới (theo yêu cầu)**: trước mỗi lần sửa **luôn tạo backup** (`backup/snapshot_<ts>/`);
  **không đụng chức năng cũ** nếu user không yêu cầu. Backup gần nhất: `snapshot_20261215_023452`.
- **Tách chức năng** (trước đây DB đánh cả quái lẫn người, PK lỗi khi khác màu cờ):
  - `HsoCombat.specialOn` ("Tấn công DB") → **CHỈ quái** (`cQ==1`).
  - `HsoCombat.attackPlayers` ("Tấn công người") → **CHỈ người chơi** (`cm`/`cQ==0`), mặc định **TẮT**,
    gửi packet skill trực tiếp lên server, nhịp nhanh (`PK_CAST_MS=120`).
  - `combatOn` ("Tự đánh") → skill theo ô của game, chỉ quái.
  - Menu: 87 = `Tan cong DB (quai)`, 98 = `Tan cong nguoi (PK)`.
- **Sửa lỗi PK khi khác màu cờ**: `findPlayerTarget` dùng `canHurtPlayer` = `cy.g.e(b)` HOẶC dự phòng
  "cả hai bật cờ 1..9 nhưng khác màu" → kẻ thù (nên đánh được khi 2 bên khác cờ).
- **Gửi skill trực tiếp**: `specialCast` ưu tiên `me.a(skill, target)`; nếu rỗng thì tự dựng vector
  `new cd(cP, cQ)` (như DAO `fire_monster`) → vẫn đánh được người chơi.
- **Tốc độ**: nhịp PK 120ms (nhanh hơn DB 250ms). Lưu ý: cooldown skill là **server-side**; client chỉ
  bỏ qua animation/kiem tra CD nội bộ nên ra đòn nhanh hơn, nhưng server vẫn giới hạn.
- **Đã kiểm tra live**: DB vẫn đánh quái bình thường (`combat special ... screen=cy`), không lỗi.
  PK cần test với người chơi khác cờ (user tự test).

### Cập nhật 2026-12-11 — Lưu điểm farm (map+x+y+khu) để vào lại game về đúng khu
- **Nguyên nhân**: `spot` (điểm farm gồm map+x+y+**khu**) chỉ nằm trong RAM, không lưu RMS. Vào lại game
  → `spot=null` → mod tự lưu điểm tại chỗ spawn → farm tại chỗ, **không về khu**.
- **Fix**: thêm `saveSpot()`/`loadSpot()` lưu RMS `hso_spot` (map,x,y,khu + cờ `spotEnabled`). Lưu khi
  bấm `Luu diem`, khi tự lưu điểm, và khi đổi khu xong; nạp khi vào game. Vào lại → nạp spot → goback
  về đúng map/vị trí + `needZone` chuyển về đúng khu.
- Log: `LUU DIEM: nap map=... khu=...`; `observe ... spot=...khu=X curKhu=Y`.
- Thêm log ví `[gold=... ngoc=...]` ở mỗi lần đổi trạng thái quest (để soi thưởng; lưu ý "ngọc bang"
  nằm ở **quỹ bang**, không phải ngọc cá nhân `er.S`).

### Cập nhật 2026-12-09 — Fix gốc: mở Hành trang/shop là mod ngừng đánh
- **Nguyên nhân thật (2 lớp)**:
  1. `HsoReconnect.isAliveScreen()` chỉ coi game (`er.b == er.e`), intro, chọn nhân vật, danh sách nhân vật
     là "đang chơi". Mở **bất kỳ màn hình phụ nào** (Hành trang thật, Giao dịch, Shop…) → `alive = false`
     → `HsoReconnect.tick` dòng `if (everOnline && !alive) return true;` → `HsoAutoFarm.tick` return sớm
     → **toàn bộ mod dừng** (không combat, không dump, không farm).
  2. Nhánh `alive` còn `return !inGame;` → cũng pause ở mọi màn phụ; đã đổi thành chỉ pause ở intro.
- **Fix**:
  - `isAliveScreen()`: thêm `if (cy.g != null && er.u != null && er.u.m > 0) return true;` — có nhân vật + map
    = đang trong game (kể cả màn phụ) → mod tiếp tục chạy.
  - `alive` nhánh: `return (er.h != null && er.b == er.h);` (chỉ intro mới tạm dừng).
- **Đã xác minh live** (mở `er.F` = màn Giao dịch để test): `combat special ... target=9 screen=cu`,
  `observe WAIT` chạy, `pos` đổi (nhân vật chạy) → mod vẫn đánh + chạy khi có màn hình phụ mở.
  Lưu ý: `cu`/`er.F` là màn **Giao dịch** (không phải Hành trang); Hành trang thật do người chơi mở
  cũng đi qua cùng nhánh `isAliveScreen` nên được fix chung.
- Kèm theo (đã có): `HsoCombat` tự tìm lại mục tiêu mỗi tick + truyền thẳng mục tiêu; khi có màn hình mở
  mà mục tiêu xa thì tự chạy tới (chase). NV ngày đi thẳng map (không tìm map) nhờ tên map + tên quái.

### Cập nhật 2026-12-09 — Auto Phó Bản: về Khu Tây, giữ cục đá, quay lại farm; fix Tấn công đặc biệt
- **Về Khu Tây (map 34)**: khi bật Phó Bản mà không ở map cổng, `HsoDungeon` đặt `HsoAutoFarm.goMapTarget=34`
  và trả `false` để `HsoAutoFarm` tự đi; tới 34 thì hủy route và vào cổng.
- **Quái phó bản là class `bt`** (không phải `bi`): `nearestInstanceTarget` giờ nhận mọi `bj` với `cQ==1`
  (bỏ lọc `instanceof bi`) — trước đây lọc `bi` nên **không đánh quái** trong phó bản.
- **Giữ cục đá**: nhắm quái **gần "Thiên thạch" nhất** trong `GUARD_R=560`; điểm đến bị **kẹp trong
  `STAY_MAX=400`** quanh cục đá (đuổi quái nhưng không đi quá xa); rảnh thì về sát `STAY_MIN=100`.
- **Xong → về farm**: nhớ `spot` farm lúc bật (`captureFarm`); khi rời map 48 (`finishRun`) khôi phục spot,
  xóa goMapHold, tắt Phó Bản (1 lần) để Goback farm tiếp.
- **Chống spam ngọc**: đứng ở cổng 12s không vào được (vd thiếu ngọc) thì tự tắt, không gửi lại liên tục.
- **Tấn công đặc biệt khi mở Hành trang**: `HsoCombat.tick` mỗi tick **tự tìm lại mục tiêu** (game xóa `cy.i`
  khi mở màn hình) và `specialCast` nhận **mục tiêu truyền thẳng** (không dựa `cy.i`); log thêm `screen=<class er.b>`.
- **Chưa verify live end-to-end** phần đánh quái trong phó bản (lượt free đã dùng, lần 2 tốn 5 ngọc; cần user test).
  Lưu ý: `entryForMap` map 34 gửi packet -37 → dialog; nếu dialog là "cần 5 ngọc" thì cần mode Ngọc/Free+Ngọc.

### Cập nhật 2026-12-09 — Quest bang tra tên quái → map (hết roaming)
- Nhúng bảng **tên quái → map id** (`MONSTER_KEY`/`MONSTER_MAP`) vào `HsoQuest`, sinh từ
  `Danh_Sach_Quai_Level_Map.xlsx` (103 quái). Khoá đã **bỏ dấu** và viết dạng `\u`-escape để source
  ASCII-safe (compile `-source 1.4` mặc định không lỗi encoding). Bảng tra người đọc: `plans/quai-theo-map.md`.
- `targetMap(quest)` giờ: (1) khớp **tên map** trong text như cũ; (2) nếu không có, gọi `mapForMonster()`
  — chuẩn hoá text (chữ thường, gộp khoảng trắng) rồi khớp **tên quái** dài nhất, ra map id. Nhờ đó quest
  bang (text chỉ ghi tên quái, vd "Quỷ mọc cánh") biết map ngay, **không cần roam 60+ map**.
- `mapForMonster` log `Auto NV: ten quai -> map <id> (<tên>)` một lần (`lastMonsterMap`).
- **Đã xác minh live**: quest 1000 → `targetMap=45` (Cổng vào Hệ giới) từ "Quỷ mọc cánh", `BFS route map=45`,
  không còn `do map san`.
- Lưu ý độ tin cậy: tên map trong xlsx lệch nhẹ so với `fr.hK` (vd "Cổng vào ma giới"/"Cổng vào Hệ giới",
  "Núi sâu vùng"/"Nơi Cầu Vồng", "Bến đỗ"/"Đền Cổ"…) — đã quy đổi tay sang id; nếu gặp quái map lạ thì bổ
  sung vào bảng.

### Cập nhật 2026-12-08 — Auto NV bang (NPC Benjamin) chạy được trên acc có bang
- **Chọn đúng nhân vật**: `HsoReconnect.preferCharName` + marker `%TEMP%\hso_char.txt` (nội dung = tên);
  `autoSelectIsland` dò `di.f` (danh sách `ce`, tên ở `ce.cX`) chọn nhân vật khớp tên (vd "bongtoi").
  `HsoState.playerName` (từ `cy.g.cX`) in ra dump để xác nhận đang ở đúng char.
- **Guild quest = tên chứa "bang hội"**: `findTargetQuest`/`findTargetOffered` chỉ nhận quest có tên
  "bang hội" (tránh nhận nhầm quest main khác cũng do Benjamin giao, vd "Hành trình săn tìm Quái Vật
  trong sa mạc" id 21). `isGuildQuestName()`.
- **Benjamin cố định ở map 34**: `rememberTarget` chỉ học `benjaminNpcId` khi ở `BENJAMIN_MAP_ID=34`
  (trước đây gặp "Benjamin" khác, id -79, ở map cao làm lệch NPC mục tiêu → không track được).
- **Menu Benjamin**: khi không có mục "Nhiệm vụ" (action 5), mod bấm nút chính "Bang Hội" (action 4)
  để mở menu bang (`eo a=4, e=by`). `HsoBoat.clickDestination` bỏ qua menu của chính mod
  (Goback/GoMap/Xem log/Auto…) để không bấm nhầm.
- **Tìm map săn cho quest bang (text chỉ ghi TÊN quái, không ghi map)**:
  - Roam ưu tiên **map cao (id lớn)**, lượt 1 bỏ cụm đi thuyền 63–73, lượt 2 mới tới cụm đó;
    loại map mê cung/phó bản/đấu trường/làng "Chuẩn bị" (`isRoamExcluded`).
  - Thêm **timeout 45s bỏ qua map không tới được** (`roamMoveTarget/roamMoveStart`) — tránh kẹt ở cổng.
  - `nearestRequiredMob` khớp cả **tên quái xuất hiện trong text quest** (phòng khi template lệch),
    qua `questTextLower`.
  - Học được thì lưu `template -> map` (`hoc map san template=70 -> map 45`), RMS `hso_hunt`.
- **Đã xác minh live (HERO)**: char **bongtoi** (có bang) → nhận quest **1000 "NV bang hội: đi săn quái
  vật"** (cần 200 **"Quỷ mọc cánh"**, template 70) → route **34→20→23→24→22→42→43→44→45 "Cổng vào Hệ giới"**
  → farm đúng `70"Quỷ mọc cánh"`, tiến độ tăng (…→18/200…), mod học `template 70 -> map 45`.
- Bảng tra **quái → level → map** (người dùng gửi) lưu ở `plans/quai-theo-map.md` — quest bang chỉ ghi
  tên quái nên bảng này để tra map. (vd Quỷ mọc cánh → "Cổng vào Hạ giới" = id 45).
- Lưu ý: tắt marker `hso_questmap_<id>` khi không cần ép map; map săn đã học tự lưu.

### Cập nhật 2026-12-08 — Auto NV thường chạy hết vòng (đi thuyền 2 chiều + trả thưởng)
- **Đồ thị map — lớp "cạnh thật" (`HsoMapGraph.java`)**: thêm `SEEN/REAL/FAIL[92][92]`, `usable(a,b)`,
  `harvest(map, targets, n, complete)`, `frontier(from)`, `isSeen`, `resetLearned()`; lưu RMS `hso_graph2`.
  Vào map nào thì đọc cổng thật của map đó (`HsoAutoFarm.tryHarvest`) để ghi cạnh thật và **bỏ cạnh đoán sai**
  (`graph: harvest M -> [...]`, `graph: drop guess A-B`). `markBad` chỉ bỏ cạnh thật sau 3 lần fail; map chưa
  thu hoạch vẫn dùng cạnh đoán (`LINK`). Đã gỡ 2 cạnh đoán sai `37-68`, `19-37`. `nextHop`/`bfsOrder` dùng `usable`.
- **Đi thuyền (`HsoBoat.java`)**: tự đi tới NPC **"Mr Haku"** rồi bấm "Đồng ý" để đi **Cửa Biển (19) ↔ Thành phố cảng (67)**
  (id -54 ở map 19, -71 ở map 67). `HsoMapGraph.BOAT[19][67]` + `BOAT[67][19]` (2 chiều) nên `nextHop` biết cả đi lẫn về.
  Hook trong `HsoAutoFarm.doGoTo`: nếu `HsoBoat.needed(s, nextHop)` thì giao cho `HsoBoat.tick`.
- **Explorer quest thu thập (`HsoQuest.java`)**: quest `m==0` nếu chưa có đường tới map đích thì đi tới map CHƯA
  thu hoạch gần nhất (`HsoMapGraph.frontier`), ngân sách `exploreHops<40` / 10 phút; tới map đích thì dừng farm
  và bật Auto game (`HsoAutoFarm.gameAuto()`); nhả route (`cancelQuestRoute`).
- **Sửa 3 lỗi trả thưởng** (khi quest vào `bl.j` FINISH, không còn bộ đếm):
  1. mở menu "Nhiệm vụ" (action `eo.f==5`) khi `finishedGuildQuest()!=null` chứ không chỉ `objectivesComplete`;
  2. `findTargetQuestPage` chấp nhận trang `bl.r==1` (bỏ điều kiện `r==0`);
  3. `updatePhase` **không** xoá `pendingConfirmQuestId` mỗi tick khi đang có quest (chỉ xoá khi quá hạn 8s),
     nhờ đó `handleAcceptConfirm` bấm được dialog xác nhận (`dz`, gửi packet 52).
- **Đã xác minh live (HERO)**: nhận NV 1200 "tìm dược thảo" (NPC Zulu -8, map 35) → boat 19→67 → 70→64→
  **Rừng chuột 71** → farm **Chuột xanh (template 115)**, tiến độ lên đủ 50/50 → phase RETURN → boat 67→19 →
  24→23→20→34→33→35 → bấm "Nhiệm vụ" → "Hoàn thành".
- **Chặn còn lại (không phải lỗi mod)**: server yêu cầu **túi ≥2 ô trống** mới trả thưởng — dialog
  "Hành trang trống ít nhất 2 ô". Theo quyết định của user: **không** làm auto bán/vứt đồ; user tự dọn túi.
- `HsoState` thêm `mobName[]` (tên quái) và `item*` (vật phẩm rơi, `cQ==3`); `HsoAdapter.readItems`; debug dump in
  tên quái + item để dò map/nguyên liệu. Thêm probe `NV bang menu detail` (f/e/r của từng mục menu quest).

### Cập nhật 2026-12-08 — Check max chỉ số + tách NV bang / NV thường
- **Check max chỉ số** (`HsoMaxStat.java` + `HsoItemInfo.java`):
  - Port bảng max + thuật toán DP từ `D:\LogicMaxChiSo\MaxChiSo.java` (giữ nguyên `check`, `rowsFor`,
    `weaponGroup`, `elementOf`; thêm `Res`, `Row`, `checkBest`, `elementOf` public).
  - `HsoMaxStat.java` compile riêng bằng `-encoding UTF-8` (không `-source 1.4`) vì dùng varargs/enhanced-for.
  - Injector thêm hook ở **đầu `dx.b(n, boolean)`** → `HsoItemInfo.onPaint(dx)` (`tools/src/Inject.java`,
    `patchDxInfoPanel`). Bảng `dx` field mapping đã xác nhận: `aD`=mContent, `aG`=mcolor, `aE`=mSubContent,
    `aH`=mSubColor, `aJ`=name, `aM/aN`=x/y, `aK`=wContent.
  - `HsoItemInfo.onPaint` dò ngược ra item bằng địa chỉ mảng (`item.k == panel.aD`, quét `ax.ai` + `ax.ah`),
    chèn chữ vàng `(+x)` vào `aE/aH`, dòng `Thiếu...` vào `aD`, kéo panel lên `aN -= added*er.aj`.
    Cache `lastPanel/lastSrcK/lastOutD` để idempotent (game vẽ lại mỗi frame).
  - **Đã xác minh live trong HERO**: "Mũ áo ảnh [Sát thủ] Lv72" hiện `+ Máu: 17% (+3.4%)`.
- **Tách nhiệm vụ**: `HsoQuest` chạy 2 chế độ qua `daily()`. Thêm `HsoAutoFarm.dailyQuestOn`, menu id 99
  `Auto nhiệm vụ thường`; `guildQuestOn` (id 86). Bật cái này tự tắt cái kia. Cả 2 đều `enableGameAuto()`
  và auto hồi sinh. `isRequiredMonster` tính cả 2 chế độ.
  - NPC NV thường = **"Zulu" (id -8) ở map 35 "Khu phía Đông"** (`DAILY_NPC_MAP_ID=35`); học id từ quest
    tên chứa "hàng ngày" (`isDailyName`), fallback tên "zulu".
  - **Đã xác minh logic**: tự nhận quest 1202, route map 39 "Vách đá cheo leo", thấy quái template 63,
    học map săn. Tiến độ 0/100 do acc test yếu chết ngay ở map 39.
  - Loại `bl.m`: 1 = săn quái (gating theo template), 0 = thu thập (route tới map mô tả rồi để Auto farm),
    3 = nhánh client dùng packet trực tiếp.
- Marker test: `hso_nvthuong.txt`, `hso_npcdump.txt`, `hso_openbag.txt`, `hso_resume.txt`,
  `hso_itemtest.txt`, `hso_auto_nv.txt`, `hso_gomap_<id>.txt`, `hso_questmap_<id>.txt`.
- Công cụ điều khiển máy tính: `tools/desk/fgclick.ps1` (ALT + SetForegroundWindow + Robot click) và
  `tools/desk/herocap.ps1` (PrintWindow + topmost) — cần khi phần mềm quản lý net (FuBill/FNet) giữ
  foreground, chặn click/capture thường.

### Cập nhật 2026-12-06 — đang xử lý thanh 6 ô / HERO báo lỗi MIDlet
- Nguồn build chính: `D:\hso\src\mod`, `D:\hso\tools\src\Inject.java`.
- `HsoSkillSlots.ensure()` copy 5 ô cũ sang mảng 6 ô cho cả 3 tab; ô thứ sáu khởi tạo trống.
- `HsoCombat` duyệt tối đa 6 slot. Injector đồng bộ hai menu gán phím (em/en) còn 6; đã bổ sung
  trường hợp hạ hằng `BIPUSH 10` từ JAR đã patch trước đó về 6.
- Build hiện tại thành công. `tools\verify-midlet.ps1` chạy với `-Xverify:all` và nạp được
  `com.silverknight.TemMidlet`; kiểm tra này **không** thay thế kiểm thử trên HERO.
- HERO hiển thị `Lỗi nạp game: com.silverknight.TemMidlet`; chưa có stack trace chi tiết và chưa
  xác nhận vào được game / thấy đủ 6 ô. Harness constructor độc lập báo NPE tại MIDP `Displayable`
  do chưa khởi tạo UI, nên không dùng lỗi harness này kết luận lỗi JAR.
- Việc tiếp theo: đối chiếu JAR gốc với bản release trong cùng HERO, lấy log/stack lỗi khởi chạy,
  sửa nguyên nhân thật; sau khi vào game xác nhận hiển thị và chạm được ô 6. Không tuyên bố xong
  khi mới build hoặc verify lớp MIDlet.

### Cập nhật 2026-12-06 — tách Auto nhiệm vụ bang
- Menu item id 86 đổi tên thành `Auto nhiệm vụ bang: Bật/Tắt`; toggle gọi `HsoQuest.reset()`.
- `guildQuestOn` không còn tham gia cờ `started` của Goback/farm chung.
- `HsoQuest` lọc quest đang làm/đã xong theo `bl.o == Benjamin ID`, quest chờ nhận theo `bl.p == Benjamin ID`; menu phải gắn với NPC/quest Benjamin.
- `fr.hK[34]` là Khu phía Tây; dùng map 34 làm đích tìm Benjamin rồi lấy ID NPC từ entity.
- Khi HsoQuest đặt GoMap route, phải trả quyền để `HsoAutoFarm.tick()` tiếp tục điều hướng.
- Sau khi chọn quest, `bl.c()` tạo action `eo.f=0` (trang kế) và `eo.f=1` (nhận). Bấm theo action
  ID chỉ khi quest `bl.p` trỏ Benjamin và `bl.r==0` (đang chờ nhận).
- Hộp thoại mở đầu nhận dạng thêm bằng `fn.G == Benjamin ID && fn.I == 2`; gọi item `eo.f=5` để mở
  danh sách Nhiệm vụ, kèm log `Benjamin menu action=5`.
- Build thành công và cập nhật `release\KnightOnline_v404.jar`. Chưa xác minh route/nhận quest end-to-end trong HERO; objective vật phẩm, túi đầy/hết lượt và mất kết nối chưa xử lý.
1. **Sửa bug "chưa bật Goback đã tự quay về điểm cũ"**
   - Nguyên nhân: mod chạy ké theo Auto game (`manualOn || autoOn`), và `handleDeath` tự tạo
     `spot` từ vị trí sống cuối nên hồi sinh + goback dù chưa bật Goback.
   - Fix: chỉ chạy khi `manualOn` (Goback). `handleDeath` chỉ hồi sinh khi `manualOn`.
   - `src\mod\HsoAutoFarm.java`.

2. **Chuyển "Lưu điểm farm" → công tắc `Luu diem: Bat/Tat`**, lưu `map + x + y + khu`.
   - `HsoAutoFarm.toggleSpot()`, `spotEnabled`.

3. **Tự đổi lại khu khi về map**
   - `ge.L` là chỉ số khu ⇒ dùng trực tiếp làm index, fallback tìm theo `zoneIds`.
   - Tìm "bảng khu": NPC tên chứa `khu`/`vuc`/`zone`/`area`/`chuy` (từng bị hụt vì biển "khu"
     và từ "chuyển" có dấu; đã thêm `chuy`).
   - **Luôn ưu tiên đi tới bảng trước** rồi mới bấm đổi (trước đây nếu đã có danh sách khu thì
     gửi lệnh luôn nên đứng ở đầu map).
   - ESP cyan chỉ tới bảng (`HsoOverlay`).

4. **Chống lặp/ kẹt ở bảng khu**
   - Sau khi gửi đổi khu, chỉ cần `ge.L` **thực sự thay đổi** là chấp nhận (vì giá trị trả về có
     thể không khớp `spot.channel`) ⇒ `zoneSwitching` trong `HsoAutoFarm`.
   - Bấm bảng > 6 lần không ra danh sách → bỏ khu, đi farm.
   - Không thấy bảng > 30s → bỏ khu, đi farm.

5. **Sửa "đổi khu xong đứng ở bảng, không đi tới chỗ farm"**
   - Bán kính farm 144px (6 ô) nên bảng khu nằm trong bán kính → mod tưởng đã tới.
   - Thêm `HsoConfig.ARRIVE_RADIUS_PX = 40`; khi `gobackActive` thì phải về sát 40px mới nhả
     quyền cho Auto. (`HsoBrain.decide` + check trong `tick`).

6. **Qua map hiện bong bóng tin nhắn** thay vì hộp "Ok" (`ADAPTER.say`) — chỉ khi mod bật.

7. **Thêm `HsoCombat` — tự đánh + dùng toàn bộ skill khi đứng yên** (mới nhất)
   - Khi ở bãi farm, không di chuyển, có Goback bật: chọn quái gần nhất (≤280px), gán `cy.i`,
     rồi lần lượt `cy.g.a(slot, true)` qua cả 3 tab × 5 slot (chỉ slot `fx.c == fx.f`),
     giãn cách ~250ms. Toggle menu `Tu danh: Bat/Tat`
     (`HsoAutoFarm.combatOn`, **mặc định TẮT** — bấm 1 lần để bật).
   - Combat nằm trong nhánh FARM nên **chỉ chạy khi Goback bật và đã có điểm farm**.
   - Có log `combat: dung skill tab=.. slot=.. target=..` và `combat: khong co quai trong tam`.

8. **Sau khi bấm mục menu + Ok → tự mở lại menu Tự động**
   - `HsoMenu.requestReopen()` khi click; `HsoMenu.tick(now)` (gọi từ `HsoAutoFarm.tick`) chờ
     `er.x == null` (hộp thoại đóng) + 250ms rồi gọi `cy.b().q()`.

9. **Auto login** (user làm): `HsoReconnect.java`, menu `Auto login` (id 81).
   - Tự đăng nhập lại khi mất kết nối (12s/lần), dùng tài khoản lưu RMS `user_pass`.

10. **Auto cho pet ăn theo màu** (đã sửa lọc trang bị): `HsoFeed.java`, menu `Pet ăn` (id 82).
   - Pet = vật phẩm `ax.u == 9`, tìm theo thứ tự:
     `ax.ak` túi pet (src=0) → `ax.ah` pet đang dùng (Hashtable, src=1) →
     `dz.aL` pet vừa mở (src=`dz.aM`) → `ax.ai` hành trang (src=0).
   - Đồ cho ăn = **trang bị** trong hành trang `ax.ai`:
     `ax.u == 3` và `ax.ab < 12` (giống bộ lọc trang bị của game; `ab==14` = mề đay → loại).
   - Chỉ ăn đồ cường hóa `ax.p <= 5` (theo hướng dẫn pet HSO); bỏ qua `ax.K` (khóa).
   - Màu món = `ax.U` (1 xanh, 2 vàng, 3 tím, 4 cam; >=20 là nâng cấp).
   - Lọc **"từ màu đó trở xuống"**: xanh=chỉ xanh; vàng=1..2; tím=1..3; cam=tất cả trang bị.
   - Lệnh đúng như dialog "Cho ăn" của game (cmd 45):
     `gr.a().a((short)pet.V, (short)item.V, (byte)item.u, src)`.
   - Xoay vòng menu: Tắt→Xanh→Vàng→Tím→Cam→Tắt. Chạy độc lập Goback (chỉ cần bật mục này).
   - Chống spam: sau khi cho ăn 1 món, bỏ qua món đó 5s cho server cập nhật hành trang.
   - Log chẩn đoán khi không ăn: `pet an: khong co trang bi phu hop (muc N) pet=.. items=[u=..,mau=..,U=..,p=..,ab=..,K=..]"tên"...`

9. **Thêm Auto login lại khi bị văng (mới nhất, đã bổ sung login screen)**
   - `HsoReconnect.java`, gọi ở đầu `HsoAutoFarm.tick`.
   - **Màn hình đăng nhập `dd`** (`er.b == er.d`) có tài khoản đã lưu
     (`user_pass`/`dd.m`) → sau 12s tự gọi `er.d.b(0,0)` = nút "Chơi Tiếp"
     (`o/p` đặc biệt thì `er.d.b(4,0)`). Áp dụng cả khi mới mở game.
   - Mất kết nối: `gp.b` hoặc `e.a().b()==false` → hẹn 12s
     (`HsoConfig.AUTO_LOGIN_DELAY_MS`).
   - Mỗi lần thử: `gp.b=false; er.l(); e.a().c(); er.d.a(); dd.m();`
     rồi `er.r(); gr.a().a(user,pass,es.a,"0","0","0",-1,(byte)-1);`
     và `gr.a().i((byte)61)` nếu cần danh sách nhân vật.
   - Đang ở màn hình giới thiệu `dk` (`er.h`) → tự `er.h.g()` để vào game.
   - **Màn hình chọn nhân vật `di` (`er.k`, các đảo + "Tạo mới" + "Thoát")**:
     đợi 3s (`AUTO_SELECT_DELAY_MS`) rồi gọi `er.k.i()` giống bấm vào đảo
     nhân vật đang chọn (`di.c`; nếu sai thì `c=0`). Nếu `di.f.a()==0` thì
     không tự tạo, chỉ log. Kẹt >10s thì reset `di.h/di.i` và chọn lại.
     Nếu chọn xong mất kết nối → relogin 12s.
   - Dự phòng danh sách nhân vật `db` (`P == 0`): đợi 3s rồi chọn nhân vật hợp lệ
     (`db.b().b`; ưu tiên `db.b().m`, không thì index đầu `bS != -1`) và gọi
     `db.b().a(4,0)`. Nếu vẫn ở `db` sau 8s → chọn lại.
   - Menu thêm `Auto login: Bat/Tat` (id 81, mặc định Bật). `HsoCombat.reset()`;
     `HsoAutoFarm.onReconnected()` reset state để không đi loan sau relogin.
   - **Cần test thật:** bị văng có tự về login + gửi login không; sau login có vào
     thẳng game hay kẹt ở màn hình giới thiệu / danh sách nhân vật; nếu kẹt gửi log
     `AUTO LOGIN ...` + cho biết đang ở màn hình nào.

## 4. File mod hiện tại (`src\mod`)

- `HsoAdapter.java` — đọc state (map, vị trí, HP, portal, NPC cQ>=2, khu), di chuyển A*, nói (`say`), đổi khu, xin danh sách khu, đóng menu.
- `HsoState.java` — snapshot. `HsoSpot.java` — điểm farm (map,x,y,channel).
- `HsoBrain.java` — quyết định; bán kính 40px khi goback.
- `HsoMapGraph.java` — đồ thị map + RMS `hso_graph`; lớp "cạnh thật" `SEEN/REAL/FAIL` + `harvest/frontier` (RMS `hso_graph2`); cạnh đi thuyền `BOAT`.
- `HsoBoat.java` — đi thuyền NPC "Mr Haku": Cửa Biển (19) ↔ Thành phố cảng (67), 2 chiều.
- `HsoConfig.java` — hằng số (FARM_RADIUS_PX=144, ARRIVE_RADIUS_PX=40, ...).
- `HsoAutoFarm.java` — vòng lặp chính, goback, GoMap, đổi khu, gọi combat/menu; điểm vào `tick()`.
- `HsoCombat.java` — tự đánh/skill.
- `HsoFeed.java` — tự cho pet ăn đồ theo màu (menu `Pet ăn`).
- `HsoOverlay.java` — nút `dt` trên HUD + touch + ESP path/điểm farm/bảng khu.
- `HsoMenu.java` — menu mod riêng (6 mục), mở bằng nút `dt`, tự mở lại.
- `HsoReconnect.java` — tự đăng nhập lại khi mất kết nối (12s/lần).
- `HsoQuest.java` — auto NV bang (Benjamin) + NV thường (Zulu) trong 1 máy trạng thái 2 chế độ; có explorer cho quest thu thập.
- `HsoMaxStat.java` — bảng max chỉ số + DP khớp khuôn (port từ `D:\LogicMaxChiSo`).
- `HsoItemInfo.java` — chèn chú thích max chỉ số vào panel `dx` (Hành Trang), luôn bật.
- `HsoDungeon.java`, `HsoMecung.java`, `HsoSkillSlots.java` — Auto Phó Bản / Auto Mê Cung / 6 ô skill.
- `HsoLog.java` — log `[HSO]`, xem trong game.

11. **Goback không kẹt map rộng** (mới nhất, sau pet):
   - `HsoAdapter.moveTo` không còn chỉ gọi A* 1 lần tới cửa xa.
   - Thứ tự: A* full (`PATH_MAX_LEN=126`) → nếu fail thì chia đoạn
     `PATH_STEP_PX=8*24` (thử 100/75/50/33/25% và các góc ±0.55/±1.0 rad)
     → nếu vẫn fail thì **BFS fallback** trên toàn bộ collision `er.u.E`
     (4 hướng, cắt path 100 bước, cho phép bước cuối vào ô cửa).
   - Nhân vật đi từng đoạn; hết đoạn mod gọi lại `moveTo`, nên map rộng
     không còn đứng yên. Log: `moveTo chunk ...` / `moveTo BFS ...`.

12. **Nút `dt` trên HUD + menu mod riêng** (mới nhất):
   - `HsoOverlay` vẽ nút `dt` ở góc trên-phải game (chỉ khi `er.b == er.e`),
     đồng thời vẽ ESP như cũ.
   - Injector thêm touch hook vào `com/silverknight/a`:
     `pointerPressed → HsoOverlay.touchDown`, `pointerReleased → touchUp`,
     `pointerDragged → touchDrag`. Bấm `dt` mở `HsoMenu.show()`.
   - `HsoMenu` không còn chèn item vào menu Auto của game (`add` = no-op).
     `HsoMenu.show()` mở menu riêng title `HSO Mod` bằng `er.t.a(...)`.
   - Sau khi bấm item + Ok, `HsoMenu.tick` mở lại menu mod (không gọi `cy.b().q()`).
   - Menu game Auto (nút A) giờ sạch, chỉ còn chức năng của game.

13. **GoMap — chọn map để tự đi bộ tới** (mới nhất):
   - Menu mod thêm `GoMap` (id 83). Bấm vào mở danh sách map 12 map/trang
     (`HsoMenu.showMapList`, item id `300+mapId`), có `Trang truoc/sau`, `Dong`.
   - `HsoAutoFarm.setGoMapTarget(mapId)`; tick ưu tiên GoMap trước Goback/zone.
   - Dùng `HsoMapGraph.nextHop` (BFS đồ thị map) + `doGoTo` (A* + chia đoạn + BFS
     fallback của `HsoAdapter.moveTo`); qua cửa tự học cạnh, lưu RMS.
   - Tới map: nếu Goback bật và chưa khoá điểm → lấy vị trí mới làm farm; nếu đang
     khoá điểm cũ → `goMapHold=true` tạm dừng Goback (bấm Goback/Lưu điểm để tiếp tục).
   - Dữ liệu map: `fr.hK[0..91]` + `dg.C/D[]`/`x1/wm.png`; không cần dò thủ công.
     Map thiếu cạnh sẽ báo `khong co duong`; đi tay 1 lần để học.

## 5. Trạng thái & việc cần test

**Đã hoạt động (user xác nhận):** goback về map, tìm bảng khu, đổi khu.
**Mới thêm GoMap — cần test:** mở `dt` → `GoMap`, chọn map; log `GOMAP: chon map ...`,
`GO_MAP: map A -> B ...`, `GOMAP: da toi map ...`. Nếu báo `khong co duong`, gửi log
map hiện tại + map đích.
**Mới thêm, CHƯA được user test:**
- Tự đánh + dùng toàn bộ skill (`HsoCombat`) — cần test: có ra skill không, có bị đánh
  lúc đang đi không (đã chặn `s.moving`), có kẹt khi không có target không.
- Menu tự mở lại sau Ok — cần test xem có bị double-input (Ok vừa đóng vừa kích menu) không.
  Nếu bị, tăng delay `reopenAt = now + 400L` trong `HsoMenu.tick`.
- Pet ăn theo màu (`HsoFeed`) — đã sửa:
  - chỉ ăn **trang bị** `ax.u == 3`, `ax.ab < 12`; bỏ mề đay `ab == 14`;
  - chỉ ăn đồ `ax.p <= 5`; bỏ đồ khoá `ax.K`;
  - tìm pet thêm `ax.ah` (pet đang dùng, src=1);
  - lệnh cmd 45 `gr.a().a(pet.V,item.V,item.u,src)`.
  Cần test: có tìm được pet không, có cho ăn không, màu `ax.U` có đúng
  xanh/vàng/tím/cam không, có ăn nhầm đồ không. Log `pet an: cho an ...` /
  `pet an: khong co trang bi phu hop ... items=[u=..,mau=..,U=..,p=..,ab=..,K=..]"tên"`.
  Nếu không ăn, gửi log dòng này để kiểm `u`/`U`/`p`/`ab` thực tế.

## 6. Backup, release & khôi phục

- File phát hành duy nhất để chuyển máy: `release\KnightOnline_v404.jar`
  (build tự copy từ jar gốc; chỉ cần file này, không cần thư mục nào khác).
- Snapshot mới nhất: `backup\snapshot_20261205_070503\`
  (gồm `mod\`, `tools_src\`, `tools_stub\`, `build.ps1`, `NOTES.md`, `AI_HANDOFF.md`,
  `README.md`, `KnightOnline_v404.jar`, `release\KnightOnline_v404.jar`).
- Muốn back: copy `backup\snapshot_...\mod\*.java` đè `src\mod\`, rồi build lại.
- Nên tạo snapshot mới trước mỗi thay đổi lớn.
- README: `README.md` (hướng dẫn chỉ chuyển file release).

## 7. Cách xem log / debug

- Log ra console emulator, tiền tố `HSO`; xem trong game ở menu `Xem log HSO`.
- Dòng hữu ích: `GOBACK: tu luu diem...`, `START (goback) spot=...`, `doi khu...`/`da doi khu xong`,
  `observe <STATE>`, `GO_SPOT: khong tim duoc duong`, `chua thay bang khu. objects map ...`.
- Nếu mod không đổi khu: gửi dòng `objects map X: [cq=..]"<tên>"(x,y)` để biết tên/cq biển "khu".

## 8. Ghi chú kỹ thuật dễ sai

- File nguồn `src\decompiled\*.java` là **game đã patch** (đọc tham khảo, KHÔNG compile lại).
- Compile `-source 1.4`: không dùng generic/enhanced-for; ép kiểu byte thủ công khi cần.
- Chuỗi trong code mod nên để ASCII (tránh lỗi encoding khi javac mặc định); muốn tiếng Việt
  dùng các hằng `fr.*` của game.
- `HsoMenu.add` được gọi từ cả `cy.q()` và `cy.i()`; chỉ `cy.q()` thực sự nhận item.
- Đổi tab skill (`cm.d`) phải nhớ khôi phục lại như cũ (đã làm trong `HsoCombat.castNext`).

## 9. Cap nhat 2026-12-17 - "Auto chiem mo"

- Them che do **Auto chiem mo** (`HsoCombat.autoMine`): khi BAT -> **tat toan bo danh quai**
  (ca `specialOn` DB lan `combatOn` Tu danh deu khong chay vi `HsoCombat.tick` return som).
- Ben trong co 2 muc con (menu phu "Auto chiem mo", mo tu muc cung ten tren menu HSO):
  - **Danh nguoi (khac co)** = `HsoCombat.attackPlayers`: CHI nham nguoi choi (cm/cQ==0),
    bo qua mo; dieu kien: game cho phep (`cm.e`) HOAC hai ben dang co co (`cR >= 0`) va khac mau co.
  - **Danh mo** = `HsoCombat.mineAttack`: nham doi tuong cQ==1 co ten chua "mo"/"mine"/"quang"
    (lay ten `bi.aa` neu co, khong thi `bj.cX`). Neu chua thay mo va danh mo dang bat, log 5s/lan:
    `combat mo: chua thay mo. "<ten>"(cP= y= dG= hp= cR= d=) ...` -> gui dong nay de biet ten mo that.
- Menu: muc chinh id **89 "Auto chiem mo: ..."** mo menu phu (id 60 bat/tat autoMine,
  62 bat/tat danh nguoi, 61 bat/tat danh mo, 63 quay lai). Muc PK cu (id 98) da gop vao day.
- Marker test: `%TEMP%\hso_mo.txt` -> autoMine + danh mo; `%TEMP%\hso_pk.txt` -> autoMine + danh nguoi.
- Sua `HsoAutoFarm`: goi `HsoCombat.tick` khi `specialOn || autoMine`.
- Can test trong HERO: (1) bat Auto chiem mo -> quai khong bi danh nua;
  (2) danh mo: dung canh mo, xem log ten mo; (3) danh nguoi: hai tai khoan khac co.
## 10. Fix 2026-12-17 - PK "khac co" khong danh duoc (ROOT CAUSE)

- Nguyen nhan: game dung **2 lenh khac nhau** khi danh:
  - danh QUAI/MO (`bj.cQ != 0`): `gr.a().a(vec, skill)` -> cmd 9
  - danh NGUOI choi (`bj.cQ == 0`): `gr.a().b(vec, skill)` -> cmd 6
  Truoc day `HsoCombat.specialCast` luon gui cmd 9 -> voi dich la nguoi choi server **bo qua**.
  (Tham chieu game: `fy.h()` - cQ==1 thi `gr.a().a(t2,skill)`, cQ==0 thi `gr.a().b(t2,skill)`.)
- Da sua: trong `specialCast`, `target.cQ == 0` -> `gr.a().b(...)`, nguoc lai `gr.a().a(...)`.
- Them `chaseAny`: Auto chiem mo tu di toi muc tieu khi con xa (>100px, bat ke man hinh)
  de vao tam danh (truoc chi di khi co man hinh mo -> dung yen -> skill ngoai tam bi bo qua).
- Log `combat special: ... target= cQ= ... PK` da them `cQ=` de biet dich la nguoi(0)/quai(1).
## 11. Fix 2026-12-17 (2) - danh phai CO HIEU UNG + dung lenh cua game

- Yeu cau nguoi dung: danh KHONG duoc bo hieu ung (co hieu ung moi biet dang ra chieu).
- `specialCast` gio KHONG gui packet tho nua, ma dung chinh skill cua game:
  `me.a(slot, true)` (sau khi dat `cm.d = tab`). Game se:
  - ve/ra hieu ung chieu,
  - tu gui dung lenh (nguoi cmd 6 / quai-mo cmd 9),
  - tu kiem CD/MP/tam.
  => DB, PK, danh mo deu co hieu ung va an toan hon (truong hop truoc gui cmd tho bi lech CD/nghi ngo).
- Bo phan tu tao vector `cd` + `gr.a().a/b` (khong con dung).
- Ghi chu: "lag thi ngung danh / bam danh khong -hp" co the do lech phia server; dung duong cua game
  se dong bo CD tot hon. Neu van con, can log them.
## 12. Fix 2026-12-17 (3) - bo di toi muc tieu khi danh nguoi/mo

- Yeu cau nguoi dung: KHONG can di toi muc tieu, danh xa giong "Tan cong DB" voi quai.
- Da bo `chaseAny` (va bo goi no trong nhanh PK / danh mo). Gio Auto chiem mo chi:
  chon muc tieu trong tam (PK_RANGE=380, MINE_RANGE=400) -> `cy.i = target` -> dung skill;
  KHONG di chuyen.
## 13. 2026-12-17 (4) - Auto NV mac dinh TAT

- `guildQuestOn` / `dailyQuestOn` da mac dinh `false` tu truoc, nhung marker test
  `%TEMP%\hso_nvthuong.txt` / `hso_auto_nv.txt` tu bat len moi lan chay -> gay hieu nham "tu bat".
- Da BO 2 marker NV (khong file nao tu bat Auto NV nua); marker `hso_resume.txt` cung khong bat NV nua.
- Da xoa file marker cu trong %TEMP%.
- Bat Auto NV gio chi bang menu (Auto nhiem vu bang / Auto nhiem vu thuong).
## 14. 2026-12-17 (5) - Goback trong Auto chiem mo (giu mo / bao ve mo)

- Them muc con "Giu mo (goback)" vao menu "Auto chiem mo" (id 64).
- Bat -> `HsoAutoFarm.setMineGoback(true)`: gim map + khu + vi tri HIEN TAI vao `spot` (luu RMS),
  bat co che goback nhu Goback thuong.
- `HsoAutoFarm.mineGoback` duoc them vao:
  - `boolean bl2 = manualOn || mineGoback;` (dieu khien started/luu diem/stop),
  - dieu kien hoi sinh trong `handleDeath` (`!manualOn && !mineGoback && !guild...`).
  => chet -> hoi sinh ve lang -> tu di ve dung map/khu/vi tri da gim; o lai do (om mo).
- Tat: bam lai "Giu mo" => bo gim (neu Goback thuong dang tat thi xoa spot); hoac tat Auto chiem mo
  (id 60) cung tu tat Giu mo.
- Luu y: dung chung `spot` voi Goback/Luu diem; khong bat dong thoi 2 che do cho cung cho.
## 15. 2026-12-17 (6) - Tu dong do duong + quay lai diem sau khi chet (theo plan Claude)

Nguon plan: plans/map-graph-auto-explore.md (Claude web, cung thread HSO map routing).
Da reconcile: Inject.java tu them class moi; started=false tai dong 94/108/551/788; HsoQuest.phase.

- HsoMapGraph: them COMPLETE[92] (set trong harvest/load), isComplete(int),
  proven(a,b) = BAD==0 && (BOAT || REAL) [dung ca canh thu hoach 1 phan],
  pickFrontier(from,dst,tried) (BFS tren canh THAT, uu tien map chua thu hoach),
  describe(cur,dst,tried), dump() (1 dong/map + dong ket, ASCII).
- New HsoNav.java: may trang thai "do duong" co gioi han (MAX_HOPS=25, TOTAL_MS=8', cooldown=5',
  MAX_ROUNDS=3). step() tra R_NONE/R_MOVING(fMap)/R_WAIT/R_EXHAUSTED.
- HsoAutoFarm.doGoTo: khi nextHop<0 (khong phai luc Auto NV pha WORK) -> HsoNav.step; R_MOVING thi
  di toi fMap (muc tieu tam), het ngan sach thi logNoRoute (5s/lan). Them mapEnterMs, logNoRoute.
- Chet -> quay lai: handleDeath dat resumeAfterDeath khi (manualOn||mineGoback)&&spot!=null;
  sau "da hoi sinh" thi started=true, gobackActive=true, HsoNav.reset(spot.mapId) ->
  log "goback: resume armed". Ve toi spot -> "HSO goback: arrived" + HsoNav.reset(-1).
- GO/CHE: "Giu mo" KHONG con tu dung sau 5 lan chet (truoc: started=false, manualOn=false ->
  dung ngoi tai nha). Che do khac giu nguyen nguong 5.
- Menu: them "Dump do thi duong di" (id 65) -> HsoMapGraph.dump().
- Marker test: hso_dump.txt -> dump; hso_gomap_<id>.txt -> GoMap (de test do duong).

Da verify trong HERO:
- Mod load OK (menu selfTest items=14), khong loi.
- hso_dump.txt: in day du do thi (seen=40, real_edges=111) + "HSO graph dump: end ...".
- hso_gomap_82.txt: "HSO nav: explore start/hop/arrived", "GO_MAP: map 1 -> 50 qua cong",
  "HSO nav: explore exhausted ... reason=frontier", "GO_MAP: khong co duong ... nav=cooldown/gaveup".
- Sua proven() de di xuyen map thu hoach 1 phan -> explorer di tiep (hop 2, hop 3) thay vi ket.
- CAN TEST: chet that -> "goback: resume armed" -> di ve -> "HSO goback: arrived".
## 16. 2026-12-18 - Toc do danh / hoi chieu (2 che do)

Co che (da doc code): HSO tinh cooldown + nhip ra don o CLIENT.
- cm.u[skillId].c (ms) = cooldown; dat = fz.a() (fz.g tu server; cm.I override, mac dinh -1) khi trung don
  (fy.d -> cy.g.i, fy.java:206 -> cm.java:1122); tru dan theo thoi gian thuc trong cm.k().
- cm.h(skillId,slot) chan khi u[].c>0 / thieu MP / cV==skillId.
- Nhip gui packet: fy.c() chi gui khi er.au-k > gc.k va da toi khung danh ga.aq[effect].
- Packet: quai cmd 9 (gr.a), nguoi cmd 6 (gr.b), dac biet cmd 40; payload [cmd][skill][count][targetId..].
- Server khong gui lenh set cooldown => cooldown/toc do la client-side (server chi nhan lenh danh).

Mod (HsoSpeed.java): mode OFF / EFFECT / DIRECT.
- EFFECT: moi tick truoc me.a(slot,true): cm.u[skill].c=0, cV=-1, db=0; ha gc.k=0 va ga.aq[effect]=1
  (cache + restore). Van co hieu ung chieu.
- DIRECT: gui thang packet (cmd 9/6) qua directCast, khong hieu ung, nhanh nhat.
- HsoCombat: nhip danh dung HsoSpeed.castMs() (90ms khi bat); specialCast re nhanh theo mode; log them speed=.
- Menu: "Toc do danh: Tat / Nhanh + hieu ung / Ban thang (nhanh nhat)" (id 66, bam de doi).
- Marker test: hso_speed1.txt -> EFFECT; hso_speed2.txt -> DIRECT.
- onReconnected: HsoSpeed.restore()+resetCaches().

Da verify HERO: menu items=15, doi mode duoc, log "combat special ... speed=1" khi danh quai, khong loi.
CAN TEST: so sanh toc do + dam that (EFFECT vs DIRECT) va xem server co chan khong.
## 17. 2026-12-18 (2) - Sua "dame luc co luc khong" + DIRECT co hien cooldown

- Nguyen nhan "dame luc co luc khong":
  1. Vong chon o ky nang xoay qua CA buff/ho tro (gc.e != 0 && != 1 -> cm.a khong danh) => luc danh luc khong.
     Fix: specialCast + castNext chi dung skill danh: gc.e == 0 || gc.e == 1.
  2. Mode EFFECT reset db=0 moi tick lam cat ngang animation truoc khung danh -> co lan khong gui packet.
- DIRECT ("Nhanh, khong hieu ung"): ban thang packet (khong hieu ung), SAU DO dat cooldown hien thi
  cm.u[skillId].c = d = CD_SHOW_MS (500ms), b = s.a(), a = fx.f -> o chieu van hien dong ho hoi chieu
  va tru dan (cm.k) de biet dang dung chieu nao; hoi chieu nhanh (500ms). (HsoSpeed.applyCooldown)
- Vong bam menu doi: OFF -> DIRECT (nhanh, khong hieu ung) -> EFFECT (co hieu ung) -> OFF.
- Marker: hso_speed2.txt -> DIRECT; hso_speed1.txt -> EFFECT.
- Verify HERO: log "combat special: ... speed=2" sau marker, loc skill hoat dong, khong loi.
## 18. 2026-12-18 (3) - Khong xoay chieu + speed tu danh quai + DB mac dinh tat

- specialOn (Tan cong DB) mac dinh = false.
- Chuc nang toc do (HsoSpeed) bat len => tu danh quai: HsoCombat.tick duoc goi khi
  specialOn || autoMine || HsoSpeed.on(); nhanh quai chay khi specialOn || combatOn || HsoSpeed.on().
- specialCast KHONG con xoay vong o chieu: luon dung findAttackSkill() -> CO DINH 1 chieu,
  uu tien skill that gc.e==1 truoc, roi moi e==0 (danh thuong/melee). Bo qua buff (e khac 0/1).
- HsoSpeed.prepare: bo me.db=0 (truoc day cat ngang animation -> mat dame). Giu u.c=0, gc.k=0, ga.aq=1.
  => dame deu + giu hieu ung; cooldown van tru (u.c dat khi trung don / applyCooldown o DIRECT).
- cycle: OFF -> EFFECT (giu hieu ung) -> DIRECT -> OFF.
- Verify HERO: menu items=15, marker hso_speed1 -> combat special speed=1, slot co dinh 0/0 (khong xoay).
## 19. 2026-12-18 (4) - Xoay lai tat ca chieu danh + do gioi han server

- specialCast: neu nguoi dung chon 1 chieu (pickTab>=0) -> dung chieu do; nguoc lai XOAY qua
  TAT CA skill danh (skillAt: gc.e==0/1, bo buff) -> dung nhieu chieu. castSkill() tach rieng.
- HsoSpeed.prepare: chi ngat animation khi da QUA khung danh (me.db==2 && me.dn>=2) roi moi cho
  ra don moi -> ra don lien tuc ma khong mat packet (truoc day reset db=0 moi tick -> mat dame).
- Log combat special co them hp= de do sat thuong.
- Do trong HERO (dang di chuyen GO_MAP): mot so quai mat mau (1278/52466/64656/71239),
  nhieu con full HP -> nhieu kha nang do NGOAI TAM (server bo qua), khong han la gioi han nhip.
  => yeu to chinh la TAM danh; client da gui nhanh (90ms). Neu dung yen trong bai quai, dame se deu.
- Menu items=16 (them "Chon chieu danh").
- Neu can dame deu khi farm: them chase ngan (~90px) de vao tam; hien tai KHONG di toi muc tieu (theo yeu cau truoc).
## 20. 2026-12-18 (5) - Chase ngan + do DPS that (server khong chan nhip)

- Them chaseShort (~90px): khi danh ma muc tieu xa hon 90px va khong dang GoMap/Goback
  (HsoAutoFarm.isNavigating) thi tu buoc toi; toi tam moi danh.
- AP dung cho quai / PK / danh mo.
- Log combat special them skill=<ten chieu>.
- DO THAT (map 38, dung yen + speed EFFECT + goback):
  target 6: hp 70733 -> 44428 -> 25944 (~26k/2s)
  target 37: 62961 -> 34567 -> 18913 (~15-28k/2s)
  Chieu: Mua dao / Bay guom / Xac tu gai doc / Doc kiem / Doan kiem...
  => Xoay tat ca chieu danh OK; SERVER KHONG gioi han nhip (dame ra deu khi trong tam).
  Truoc day "cham" la do di chuyen ngoai tam -> nay chase vao tam nen deu.
## 21. 2026-12-18 (6) - Fix auto pet an (pet no / khong an duoc) + hoi chieu nhanh

- HsoFeed:
  - Doc do no pet: cj.aH (hien tai) / cj.aI (toi da) - chinh la thanh "Cho an" trong
    bang pet (dz.a(n, aH, .., aI)). aH >= aI -> KHONG cho an, log "pet da NO".
  - Khong cho an khi er.x != null (dang co hop thoai thong bao): truoc day feed spam
    lam mo lien tuc hop thoai -> khoa nut bam ("ko bam duoc cai gi").
  - Theo doi mon vua cho an (fedV): chi cho an mon ke khi server da tieu thu mon cu
    (bien mat khoi ax.ai). Con nguyen sau 3s = khong an duoc; 3 lan lien tiep ->
    tam dung 300s, log ro. Het gio tu thu lai.
  - Log them no=<aH>/<aI>.
- Marker test: hso_pet.txt -> auto pet ON (mau cam = tat ca).
- Menu: them item "Hoi chieu" (id 68) va dua vao danh sach (truoc do quen vector.a),
  cdMenuLabel() -> HsoSpeed.cdLabel(); HsoSpeed.cycleCd() doi 80..800ms.
- Da verified: log pet an no=274/300 (doc do no OK), khong co exception.