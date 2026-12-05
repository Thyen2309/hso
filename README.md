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
- **ESP / overlay**: chỉ đường tới điểm farm / bảng khu.

## Menu trong game

Trong game, góc **trên-phải HUD** có nút **`dt`** — bấm vào để mở **menu mod HSO**
(không cần mở menu "Tự động" của game nữa, tránh lẫn với Auto của game).

| Mục | Việc |
|---|---|
| `Goback: Bật/Tắt` | Bật mod goback + tự farm |
| `Luu diem: Bật/Tắt` | Khoá / bỏ khoá điểm farm hiện tại |
| `Tu danh: Bật/Tắt` | Tự đánh + dùng skill |
| `Auto login: Bật/Tắt` | Tự đăng nhập lại khi văng |
| `Pet an: Tắt/Xanh/Vàng/Tím/Cam` | Tự cho pet ăn trang bị theo màu |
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

## Ghi chú

- Chi tiết kỹ thuật: xem `NOTES.md` và `AI_HANDOFF.md`.
- Log mod có tiền tố `HSO`.
- Nếu auto login dừng ở màn hình lạ, gửi log `HSO ... AUTO LOGIN ...` để chỉnh.
- Nếu pet không ăn, gửi log `pet an: khong co trang bi phu hop ...` kèm các field
  `u`, `mau`, `p`, `ab`.
