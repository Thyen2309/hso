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
- `HsoMapGraph.java` — đồ thị map + RMS `hso_graph`.
- `HsoConfig.java` — hằng số (FARM_RADIUS_PX=144, ARRIVE_RADIUS_PX=40, ...).
- `HsoAutoFarm.java` — vòng lặp chính, goback, GoMap, đổi khu, gọi combat/menu; điểm vào `tick()`.
- `HsoCombat.java` — tự đánh/skill.
- `HsoFeed.java` — tự cho pet ăn đồ theo màu (menu `Pet ăn`).
- `HsoOverlay.java` — nút `dt` trên HUD + touch + ESP path/điểm farm/bảng khu.
- `HsoMenu.java` — menu mod riêng (6 mục), mở bằng nút `dt`, tự mở lại.
- `HsoReconnect.java` — tự đăng nhập lại khi mất kết nối (12s/lần).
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
