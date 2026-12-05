# HSO AI — mod KnightOnline v404 (bản riêng)

Đây là **project riêng** cho mod HSO + API "não AI". Không sửa/gần như không đụng
tới mod HSO ở thư mục cha `D:\hso`.

## File phát hành

Chỉ cần chuyển **1 file** sang máy khác:

```text
hsoAI/release/KnightOnline_hsoAI.jar
```

File này là bản copy đã patch, mở bằng HERO Emulator V2 hoặc FreeJ2ME là chạy.
Mod HSO gốc (`D:\hso\KnightOnline_v404.jar`, `D:\hso\release\...`) **không bị sửa**.

## Có gì

Giống mod HSO gốc:

- Goback / Lưu điểm / Tự đánh / Auto login / Pet ăn / ESP.

Thêm phần AI:

- **AI API**: event bus + snapshot JSON + command API cho "não AI" nội bộ.
- Bắt sự kiện **chọn menu** và **thay đổi trạng thái** (map, khu, chết, HP thấp,
  auto, goback, flags...).
- Menu mới: `AI API: Bật/Tắt`.
- Log sự kiện: `HSO API {...}` (xem ở `Xem log HSO`).
- Rule mẫu: `src/mod/HsoRuleAgent.java` — sửa trực tiếp file này rồi build lại.

Chi tiết API: xem [API.md](API.md).

## Cấu trúc

```text
hsoAI/
  src/mod/                 # toàn bộ source mod (HSO + AI)
  base/KnightOnline_v404.jar  # bản gốc dùng làm nền (copy, không phải file gốc)
  build.ps1                # build ra dist/ + release/
  build/                   # class tạm
  work/                    # jar tạm
  dist/                    # KnightOnline_hsoAI.jar
  release/                 # bản phát hành 1 file
  API.md
```

## Build lại

Yêu cầu: Windows + PowerShell + thư mục `D:\hso\tools` (JDK 8, ASM, stub, FreeJ2ME).

```powershell
powershell -ExecutionPolicy Bypass -File .\build.ps1
```

Build sẽ:

1. copy `base/KnightOnline_v404.jar` ra `work/` (không đụng `base`),
2. compile `src/mod/*.java`,
3. patch bản copy,
4. ghi `dist/KnightOnline_hsoAI.jar` + `release/KnightOnline_hsoAI.jar`.

> `base/KnightOnline_v404.jar` là bản chụp mod HSO lúc tạo project. Muốn cập nhật
> nền mới thì copy đè file này rồi build lại. Project không ghi ngược ra `D:\hso`.

## Cách dùng nhanh

1. Mở `release/KnightOnline_hsoAI.jar`.
2. Vào game → menu **Tự động** (nút A).
3. Bật `Luu diem`, `Goback`, `Tu danh`, `Pet an` như mod gốc.
4. `AI API` mặc định Bật; xem `Xem log HSO` để thấy dòng `HSO API ...`.
