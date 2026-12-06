# HSO auto farm + Goback — ghi chú kỹ thuật

Bản game: `KnightOnline_v404.jar` (MIDlet `com.silverknight.TemMidlet`, MIDP-2.0/CLDC-1.0).
Mod được **patch thẳng vào jar**, không cần tool ngoài khi chơi.

## Kiến trúc

| Lớp | File | Việc |
|---|---|---|
| Adapter | `src/mod/HsoAdapter.java` | Đọc state, portal, gửi lệnh đi bộ |
| State | `src/mod/HsoState.java` | Ảnh chụp map/vị trí/HP/portal |
| Bộ não | `src/mod/HsoBrain.java` | WAIT → REVIVE → GO_MAP → GO_SPOT → HEAL → FARM |
| Đồ thị map | `src/mod/HsoMapGraph.java` | BFS map + cạnh học được + lưu RMS |
| Config | `src/mod/HsoConfig.java` | Bán kính farm, delay hồi sinh, giới hạn chết… |
| Entry | `src/mod/HsoAutoFarm.java` | Vòng lặp, goback, chống chết lặp |
| Combat | `src/mod/HsoCombat.java` | Tự đánh + dùng toàn bộ skill khi đứng yên |
| Pet feed | `src/mod/HsoFeed.java` | Tự cho pet ăn đồ lọc theo màu |
| Auto login | `src/mod/HsoReconnect.java` | Tự đăng nhập lại khi mất kết nối (12s/lần) |
| Menu | `src/mod/HsoMenu.java` | Goback / Lưu điểm / Tự đánh / Auto login / Pet ăn / Xem log |
| Log | `src/mod/HsoLog.java` | Log tiền tố `HSO` |

Hook (ASM, `tools/src/Inject.java`, idempotent):
- `com.silverknight.a.b()` → `HsoAutoFarm.tick()` mỗi frame (~40ms).
- `cy.q()` → `HsoMenu.add(t2)` sau dòng "Tự động đánh".

## Field mapping

| Ý nghĩa | Truy cập |
|---|---|
| Map id | `er.u.m` |
| Kích thước map (tile) | `er.u.o`, `er.u.p` |
| Tile size | `ge.C` (=24 px) |
| Nhân vật mình | `cy.g` |
| Toạ độ | `cy.g.bg`, `cy.g.bh` (pixel) |
| Máu / max | `cy.g.bD`, `cy.g.bE` |
| Chết | `cy.g.db == 4` hoặc `bD <= 0` |
| Nút Auto của game | `cm.p` (`-1` = tắt) |
| Cửa chuyển map | `ge.j` (vector `fo`) |
| Tên map | `fr.hK[mapId]` |
| Toạ độ map trên bản đồ thế giới | `dg.C[mapId]`, `dg.D[mapId]` |
| Ảnh bản đồ thế giới | `x1/wm.png` |
| Mục tiêu đang chọn | `cy.i` |
| Skill bar | `cm.z[tab][slot]` (3×6 after `HsoSkillSlots.ensure()`), `cm.d` = tab, `fx.c==fx.f` = skill |
| Dùng skill | `cy.g.a(slot, true)` |
| Hành trang | `ax.ai` (vector `ax`) |
| Túi pet | `ax.ak` (vector `ax`) |
| Pet đang dùng | `ax.ah` (Hashtable `o`, value `ax` u==9) |
| Pet (thú) | vật phẩm `ax.u == 9` |
| Trang bị trong hành trang | `ax.u == 3`, `ax.ab < 12` (ab 14 = mề đay, loại) |
| Màu trang bị | `ax.U` (1 xanh, 2 vàng, 3 tím, 4 cam; >=20 = nâng cấp) |
| Cường hóa | `ax.p` (+) — pet chỉ ăn `p <= 5` |
| Cho pet ăn | `gr.a().a((short)pet.V, (short)item.V, (byte)item.u, src)` (cmd 45) |
| `src` khi cho ăn | 0 = pet ở túi pet / hành trang, 1 = pet đang dùng (`ax.ah`) |

Lưu ý: map id **0** (Ngôi Làng Nhỏ) là map thật. Adapter nhận biết loading bằng
`er.u.o <= 0 || er.u.p <= 0`, không dùng `mapId <= 0`.

## Goback hoạt động thế nào

1. **Bật Goback** (menu) → mod mới chạy. Khi Auto của game bật mà Goback chưa bật,
   mod **không** làm gì (không tự hồi sinh / không tự quay về điểm cũ).
2. **Tự nhớ điểm**: vừa bật Goback (khi chưa khoá điểm), mod tự lưu **map + toạ độ + khu**
   đang đứng làm điểm quay về và điểm đổi khu.
3. **Lưu điểm: Bật/Tắt** (menu) — bật thì **khoá** điểm hiện tại (map + toạ độ + khu);
   tắt thì bỏ khoá, mod sẽ tự lưu lại điểm đang đứng.
4. **Khi chết** (HP <= 0) và đang bật Goback:
   - Có điểm → sau ~1.5s gọi action "Về làng" (`cy.g.a(3,0)`), rồi đi bộ về điểm.
   - Thử tối đa 4 lần, cách nhau 5s. Chết quá 5 lần/10 phút thì tự tắt mod.
5. **Đi bộ về map farm**:
   - BFS trên đồ thị map (`HsoMapGraph`).
   - Tại mỗi map, tìm đúng cửa chuyển bằng tên cửa (`fo.v`) so với `fr.hK`,
     hoặc dùng toạ độ cửa đã học trước đó.
   - Dùng A* của game (`er.e.a(...)`) để đi tới cửa.
   - **Map rộng / cửa ở xa**: `moveTo` thử A* full trước; nếu thất bại thì
     chia thành từng đoạn `PATH_STEP_PX` (mặc định 8 ô = 192px, thử thêm các
     hướng lệch), đi hết đoạn mod gọi lại. Nếu vẫn bí thì **BFS fallback**
     trên toàn bộ collision `er.u.E` của map (4 hướng, cắt 100 bước).
   - Khi qua cửa, server đổi map → mod ghi lại cạnh `map cũ → map mới`
     kèm toạ độ cửa, lưu vào RMS.
6. **Về đúng khu đã lưu**: khi đã tới đúng map farm nhưng khu (`ge.L`) khác khu đã lưu,
   mod tự tìm **bảng "khu"** trong map, đi tới gần rồi bấm; server trả danh sách khu →
   chọn lại đúng khu đã lưu. `ge.L` là **chỉ số khu**, dùng trực tiếp làm index.
   - Có ESP (mũi tên + khung cyan) chỉ từ nhân vật tới bảng "khu" (`HsoOverlay`).
   - So sánh khu hiện tại với khu đã lưu: trùng thì không đổi, khác mới đổi.
   - Đổi xong (khu thực sự thay đổi) là **chấp nhận ngay**, không lặp lại ở bảng.
7. **Về sát toạ độ farm**: khi goback, bán kính "tới đích" là 40px
   (`HsoConfig.ARRIVE_RADIUS_PX`), không dùng bán kính farm 144px — tránh đứng lại
   ở bảng khu (bảng thường nằm trong bán kính 6 ô). Vào sát 40px mới trả quyền cho Auto.
   Lúc farm bình thường vẫn giữ bán kính 144px.
8. **Tắt Auto của game khi đang tự đi**: lúc mod điều khiển di chuyển (goback / GO_MAP /
   GO_SPOT / tới bảng khu) mod **tạm tắt Auto game** (`cm.p = -1`) để Auto không giành
   kéo nhân vật đi theo quái; tới nơi (FARM) mới bật lại (`resumeAuto`, nhớ trạng thái cũ
   qua `autoWasOn`/`navAutoOff`).

> Qua map: hiện **bong bóng tin nhắn** trên đầu nhân vật (`cy.g.a(msg,true)`),
> không còn mở hộp thông báo Ok mỗi lần đổi map.

### Đồ thị map lấy từ đâu?

Client có sẵn dữ liệu bản đồ thế giới:
- `dg.C[]`, `dg.D[]`: toạ độ từng map trên ảnh `x1/wm.png`.
- Các đường chấm trên `wm.png` chính là liên kết giữa các map.

`HsoMapGraph` đã nạp sẵn các cạnh chính (0..79 + một số cụm). Cạnh nào sai sẽ bị
đánh dấu `BAD` khi không tìm thấy cửa tương ứng; cạnh đi thật sẽ được **học** và
ưu tiên dùng lại.

**Dữ liệu map có sẵn:** tên toàn bộ map `fr.hK[0..91]` + toạ độ trên bản đồ thế giới
`dg.C/D[]` + ảnh `x1/wm.png`. GoMap dùng dữ liệu này, không cần dò thủ công từng map.
Map nào chưa có cạnh trong đồ thị sẽ báo `khong co duong`; đi tay qua cửa 1 lần là
mod tự học cạnh và lưu RMS `hso_graph`.

### Lưu cạnh đã học

Dùng `RecordStore` tên `hso_graph` (RMS của emulator). Mỗi bản ghi:
`from, to, portalX, portalY`. Lần chơi sau tự nạp lại.
Nếu emulator không hỗ trợ RMS, mod vẫn chạy với đồ thị mặc định (chỉ mất phần học).

## Menu trong game

Trong game, góc **trên-phải HUD** có nút **`dt`** (`HsoOverlay`) — bấm để mở
**menu mod HSO**. Menu "Tự động" (nút A) của game không còn item mod nữa,
tránh lẫn Auto của game với mod.

Menu mod gồm:
- `Goback: Bật/Tắt` — bật/tắt mod. Bật là tự nhớ điểm hiện tại (map + toạ độ + khu)
  và hồi sinh/quay về điểm đó khi chết.
- `Lưu điểm: Bật/Tắt` — bật thì **khoá** điểm hiện tại (map + toạ độ + khu);
  tắt thì bỏ khoá (mod tự nhớ lại điểm đang đứng).
- `Tự đánh: Bật/Tắt` (mặc định **Tắt**) — bật thì khi đứng yên ở bãi farm tự chọn quái
  gần nhất và dùng lần lượt **tất cả skill** trên 3 tab thanh kỹ năng (kể cả đánh thường; tối đa 6 ô mỗi tab).
  Chỉ chạy khi `Goback` đang bật.
- `Auto login: Bật/Tắt` (mặc định **Bật**) — tự đăng nhập lại khi bị văng server,
  mỗi lần cách nhau **12s**.
- `Auto pet` — mở menu con gồm 2 mục:
  - `Auto pet: Bật/Tắt` (mặc định **Tắt**) — bật mới cho ăn.
  - `Đồ: Xanh/Vàng/Tím/Cam` — chọn màu; **chọn màu không tự cho ăn** (tránh mất đồ
    khi chưa bật).
  Tự cho pet ăn **trang bị** trong hành trang (`ax.ai`, `ax.u == 3`, `ax.ab < 12`),
  lọc theo màu `ax.U` (1 xanh, 2 vàng, 3 tím, 4 cam). Chỉ ăn đồ cường hóa `ax.p <= 5`;
  bỏ qua đồ khóa `ax.K` và mề đay (`ab == 14`).
  Pet tìm theo thứ tự: túi pet `ax.ak` (src=0), pet đang dùng `ax.ah` (src=1),
  pet vừa mở `dz.aL` (src=`dz.aM`), rồi hành trang `ax.ai` (src=0).
  Lệnh: `gr.a().a(pet.V, item.V, item.u, src)`.
  Lọc **"từ màu đó trở xuống"**: Xanh = chỉ xanh; Vàng = xanh+vàng;
  Tím = xanh+vàng+tím; Cam = tất cả trang bị.
  Chạy độc lập với Goback.
- `GoMap` — mở danh sách map (12 map/trang). Bấm tên map → tự đi bộ tới map
  ngắn nhất theo đồ thị map (`HsoMapGraph.nextHop`). Chạy độc lập Goback.
  Tới nơi: nếu Goback bật và chưa khoá điểm thì lấy vị trí mới làm điểm farm;
  nếu đang khoá điểm cũ thì tạm dừng Goback để không quay lại.
- `Xem log HSO` — xem log gần đây.
- Sau khi bấm một mục rồi bấm **Ok**, menu mod **tự mở lại** (`HsoMenu.show()`),
  không phải bấm nút `dt` lại.
- Nút `dt` và touch được hook ở `com.silverknight.a.pointerPressed/Released/Dragged`
  → `HsoOverlay.touchDown/touchUp/touchDrag`.

Bật Auto của game **không** còn tự chạy mod; phải bật `Goback`.

## Tự động đăng nhập lại (Auto login)

- **Màn hình đăng nhập `dd`** (có nút "Chơi Tiếp: tên_tài_khoản", "Máy chủ: ..."):
  nếu đã có tài khoản lưu trong RMS `user_pass`, mod **tự bấm "Chơi Tiếp" sau 12s**
  — áp dụng cả khi mới mở game hoặc bị thoát ra màn hình này, không cần trước đó
  đã vào game.
- **Mất kết nối trong game**: phát hiện qua `gp.b` (cờ mất kết nối của game) hoặc
  socket `e.a().b() == false`.
- Mỗi lần thử cách nhau **12s** (`HsoConfig.AUTO_LOGIN_DELAY_MS`):
  1. Đóng socket cũ (`e.a().c()`), xoá `gp.b/c/d`, đóng hộp thoại.
  2. Về màn hình đăng nhập (`er.d.a()`), nạp tài khoản đã lưu trong RMS
     `user_pass` (`dd.m()`).
  3. Kết nối lại (`er.r()`) và gửi đúng gói đăng nhập như lúc bấm tay
     (`gr.a().a(user, pass, ...)`), kèm xin danh sách nhân vật nếu cần.
  4. Nếu đang ở màn hình giới thiệu (`dk`, `er.h`) thì tự bấm Next để vào game.
  5. Nếu dừng ở **màn hình chọn nhân vật** (`di` = `er.k`, các đảo nhân vật +
     "Tạo mới" + "Thoát"): đợi **3s** (`HsoConfig.AUTO_SELECT_DELAY_MS`) rồi
     gọi `er.k.i()` — giống bấm vào đảo nhân vật đang chọn (index 0 nếu index
     hiện tại không hợp lệ). Nếu chưa có nhân vat nào thì báo log, không tự tạo.
     - Nếu chọn xong mà mất kết nối / bị đẩy về màn hình đăng nhập: tự đăng nhập
       lại sau 12s như trên.
     - Nếu sau 10s vẫn kẹt ở màn hình này: reset animation và chọn lại.
  6. Dự phòng thêm cho **danh sách nhân vat dạng `db`** (`P == 0`): đợi 3s rồi
     chọn nhân vat hợp lệ và gọi `db.b().a(4,0)`.
- Sau khi login lại: reset state mod (`HsoAutoFarm.onReconnected`), nếu Goback đang
  bật và có điểm farm thì tiếp tục goback/farm.
- Cần tài khoản đã được game lưu (`user_pass` RMS). Nếu chưa từng đăng nhập bằng
  tay trên máy đó thì không có gì để auto login.
- Nếu sau auto login game dừng ở **danh sách nhân vật** (`db`), mod tạm dừng để
  tránh điều khiển sai; bấm chọn nhân vật. Nếu muốn mod tự chọn luôn, gửi log
  `AUTO LOGIN ...` + cho biết màn hình đang đứng.

## Log để kiểm tra

Log có tiền tố `HSO` (console emulator):
- `LUU DIEM: BAT map=... pos=... khu=...` — khoá điểm farm.
- `LUU DIEM: TAT` — bỏ khoá điểm.
- `GOBACK: tu luu diem hien tai map=... pos=... khu=...` — tự nhớ điểm khi bật Goback.
- `portals map X: [0](x,y)=TênMap ...` — tên các cửa map đang đứng.
- `MAP A -> B` — vừa qua map (kèm bong bóng tin nhắn trong game).
- `graph: hoc canh A -> B qua cong (x,y)` — đã học đường.
- `REVIVE try=... ve lang (0)` / `REVIVE try=... hoi sinh tai cho (1)`.
- `GO_MAP: map A -> B qua cong (x,y)` — đang đi qua cửa.
- `khu X -> khu da luu Y (index i)` — đã đổi lại khu.
- `chua thay bang khu. objects map X: [cq=..]"<tên>"(x,y) ...` — liệt kê mọi NPC/object ở map
  để chỉ ra "bảng khu". Gửi dòng này nếu mod không tìm được bảng.
- `AUTO LOGIN: mat ket noi -> thu dang nhap lai sau 12s`.
- `AUTO LOGIN: lan N - dong ket noi cu, dang nhap lai`.
- `AUTO LOGIN: da gui dang nhap user=...` — đã gửi gói đăng nhập.
- `AUTO LOGIN: da ket noi lai / dang o man hinh game`.
- `AUTO LOGIN: khong co tai khoan da luu (user_pass RMS)` — chưa có tài khoản lưu.
- `AUTO LOGIN: dang o man hinh dang nhap, tu bam Choi Tiep sau 12s`.
- `AUTO LOGIN: bam Choi Tiep o man hinh dang nhap (lan N)`.
- `AUTO LOGIN: man hinh db P=.. so nhan vat=..` — đang ở danh sách nhân vật.
- `AUTO LOGIN: dang o danh sach nhan vat, cho 3s roi tu chon`.
- `AUTO LOGIN: tu chon nhan vat "<tên>" (index N)`.
- `pet an: cho an "<tên>" V=... mau=...` — vừa cho pet ăn 1 món.
- `pet an: khong co do phu hop (muc N)` — không tìm thấy món hợp màu đang chọn.
- `goback: da ve toi diem farm...` — xong.

Nếu thấy `GO_MAP: map A khong co cong sang map B`, nghĩa là tên cửa (`fo.v`)
không khớp `fr.hK` hoặc đồ thị sai. Gửi log `portals map ...` để chỉnh bảng cạnh.

### Nếu chết mà không thấy hồi sinh

Xem log ngay lúc chết:
- `DEAD lan ... | hp=... db=... started=... manual=... auto=...`
  - `manual=false`: mod chưa bật (bấm `Goback: Bật` trước khi chết).
  - `spot=-`: chưa tự nhớ điểm (chỉ khi bật Goback lúc còn sống).
  - `hp` vẫn > 0: adapter chưa coi là chết.
- Sau đó phải thấy `REVIVE try=... ve lang (0)` hoặc `hoi sinh tai cho (1)`.
- Nếu thấy `revive: ...` là lỗi khi gửi lệnh, gửi nguyên dòng log đó.

## Trạng thái

- [x] Adapter read-only + log state.
- [x] GO_SPOT: lệch quá bán kính R (6 ô) thì tự đi bộ về FARM_SPOT bằng A* của game.
- [x] REVIVE: về làng / hồi sinh tại chỗ, chống chết lặp.
- [x] GO_MAP: đồ thị map + BFS + xác nhận qua cổng + học đường + RMS.
- [x] Menu Goback + `Luu diem: Bat/Tat`.
- [x] Goback bật là tự nhớ điểm + khu; hồi sinh và quay về.
- [x] Tự đổi lại khu đã lưu khi về tới map (dùng `ge.L` làm index).
- [x] ESP chỉ tới bảng "khu" (chỉ khi cần đổi khu, ở đúng map farm).
- [x] Qua map hiện bong bóng tin nhắn.
- [x] Tự đánh + dùng toàn bộ skill khi đứng yên (`HsoCombat`, toggle `Tu danh`).
- [x] Bấm menu + Ok tự mở lại menu Tự động.
- [x] Tự đăng nhập lại khi bị văng (12s/lần, menu `Auto login`).
- [x] Tự cho pet ăn đồ theo màu (`HsoFeed`, menu `Pet ăn`).
- [x] GoMap: chọn map trong menu, tự tìm đường đi bộ tới map đó.
- [x] Auto NV tổng quát: đọc NV đang theo dõi (`cy.g.R`) / đang làm (`bl.k`/`bl.l`) →
  tới đúng NPC, mở hội thoại bằng `bj.ac()` (NPC hội thoại là lớp `by`), bấm "Nhiệm vụ" →
  chọn mục trùng tên NV; nhận xong nghỉ 60s để farm.
- [ ] HEAL (dùng thuốc khi HP thấp).

## Lệnh build

```powershell
powershell -ExecutionPolicy Bypass -File build.ps1
```

Mỗi lần build xong sẽ tự cập nhật **1 file phát hành duy nhất**:
`release\KnightOnline_v404.jar` — chỉ cần copy file này sang máy khác là chạy
được full game + mod (mod đã patch thẳng trong jar). Không cần file nào khác.

Chơi: mở `KnightOnline_v404.jar` (hoặc `release\KnightOnline_v404.jar`) bằng
HERO Emulator V2 hoặc FreeJ2ME.
Log mod có tiền tố `HSO` (console của emulator).

## Backup

Snapshot mới nhất: `backup\snapshot_20261205_070503\`
(gồm source mod, tools source/stub, build.ps1, docs, jar gốc và jar release).
Khôi phục: copy `backup\snapshot_...\mod\*.java` đè `src\mod\`, rồi build lại.

Hướng dẫn chuyển máy: xem `README.md`. Chỉ chuyển `release\KnightOnline_v404.jar`.

## Tiến trình Auto nhiệm vụ bang (2026-12-06)
- Menu id 86 là công tắc riêng `Auto nhiệm vụ bang: Bật/Tắt`; bật nó không khởi chạy Goback/farm chung.
- Quest đang làm/đã xong đối chiếu `bl.o == Benjamin ID`; quest chờ nhận đối chiếu `bl.p == Benjamin ID`. Menu phải thuộc NPC/quest Benjamin.
- `fr.hK[34]` là Khu phía Tây, dùng làm đích route để tìm Benjamin rồi đọc ID NPC từ entity.
- HsoQuest trả quyền tick để `HsoAutoFarm.tick()` thực hiện GoMap; kill objective `m == 1` lọc template `D`, số lượng `E`, tiến độ `F`.
- Trang mô tả dùng `eo.f=0` để sang trang và `eo.f=1` để nhận; chỉ click quest có `p` trỏ Benjamin và `r==0` (đang chờ nhận).
- Hộp thoại Benjamin nhận dạng bằng `fn.G` (NPC ID) và `fn.I==2`; action `eo.f=5` mở danh sách nhiệm vụ.
- Build thành công, nhưng chưa chạy end-to-end trong HERO. Objective nhặt đồ, túi đầy/hết lượt và mất kết nối chưa xử lý. Lỗi MIDlet HERO vẫn đang mở ở README.
## Lịch sử trước đó (2026-12-05, Auto NV)

### Cơ chế hội thoại NPC
- NPC hội thoại (vd Benjamin) là lớp **`by`** (kế thừa `bj`). Menu "Bang Hội / Nhiệm vụ / Đóng"
  được **build ngay trong client** khi gọi **`ac()`** của chính object NPC, KHÔNG phải lệnh
  talk cmd 20. Vì vậy mod mở hội thoại bằng `bj.ac()` (tìm object NPC theo `cP == id` trong `cy.k`).
  - `HsoAdapter.talkNpcObj(int id)` / `HsoAutoFarm.talkNpcObj(int id)`.
- Menu/dialog hiện tại: `er.t.a` (menu) và `dz.Q` (nút dialog); `er.x`/`er.y` = dialog.

### Dữ liệu nhiệm vụ
- NV đang theo dõi: `cy.g.R` (`bl`), có `q` = id NPC giao/trả, `u` = tên NV.
- NV đang làm: `bl.k` (chính), `bl.l` (phụ); NV đã xong: `bl.j`; danh sách NV: `bl.i`.
- `HsoQuest.questNpcId()` lấy `cy.g.R.q` (fallback `bl.k/l`); `questName()` lấy `u`.
- Nhận/trả: `gr.a().a(questId, done?1:0, 1)`.
- Mod bấm mục "Nhiệm vụ" rồi chọn mục trùng tên NV (không hardcode); fallback các mục
  "NV bang"/"săn quái"/"nguyên liệu"/"tìm kiếm", và **bỏ qua mục có chữ "kho"** (Kho bang).

### Instrument để tự test (tạm, có thể gỡ)
- `HsoLog`: ghi thêm ra file qua `-Dhso.log=<path>`, mặc định `%TEMP%/hso_run.log`
  (dùng `java.io.FileWriter`; chạy được trên MicroEmulator/HERO vì là JVM desktop).
- `HsoOverlay.touchDown`: log `TOUCH down raw=(x,y) btn=(...) ingame=.. hit=.. scale=..`.
- `HsoAutoFarm`: nếu tồn tại `%TEMP%/hso_auto_nv.txt` → **tự bật `guildQuestOn`**
  (test không cần mở menu). Xoá file để tắt.

### Công cụ điều khiển desktop (test)
- `tools/desk/Desk.java`: `capture <png>`, `click x y`, `rclick`, `move`, `key <code>`,
  `type`, `wheel`, `size`, `probe x y`, `paste <text>` (set clipboard + Ctrl+V), `ctrlv`.
- `tools/desk/win.ps1`: liệt kê cửa sổ (`hwnd|left|top|right|bottom|title`) và
  `focus <hwnd>` đưa cửa sổ lên trước.
- Toạ độ: Java Robot dùng **pixel vật lý** (màn hình 1920x1080); Windows đang scale 125%
  nên `GetWindowRect` (PowerShell, DPI-unaware) trả toạ độ **logic** (1536x864) → nhân 1.25.

### Môi trường & vướng mắc
- Game/mod chạy trên **máy local** (`hostname NgDuyThien`, IP LAN 192.168.1.77), mở bằng
  HERO Emulator V2 = **MicroEmulator** (`C:\Users\PC\Desktop\mod\modhr\HERO-Emulator-V2.jar`,
  JVM `C:\Program Files\Java\jdk-24`). Có `~/.microemulator/microemulator.lock` (1 instance).
- Có thêm phiên **Remote Desktop tới `180.93.111.127`** (máy KHÁC, IP public). Đừng nhầm:
  jar build ở máy local **không** có tác dụng lên máy remote.
- Nút `dt` hiển thị đúng (paint hook chạy) nhưng **bấm bị xuyên xuống game** (nhân vật di chuyển)
  → nghi vấn 1 trong 2: (a) bản đang chạy là jar cũ chưa có touch hook; (b) lệch toạ độ touch
  do MicroEmulator scale canvas (~2.5x) — hit-test `dt` so toạ độ canvas nhưng touch có thể ở
  hệ khác. Cần: nạp jar mới, xem `hso_run.log` dòng `TOUCH down ...` để chốt rồi sửa.
- Script PowerShell `Get-Process`/`Get-CimInstance` cho thấy HERO chạy **local**; muốn nạp jar mới
  vào HERO: mở HERO → `+ Thêm Game` → chọn file jar (hoặc `File → Open MIDlet File`).


