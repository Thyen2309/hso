# HSO auto farm + Goback â€” ghi chÃº ká»¹ thuáº­t

Báº£n game: `KnightOnline_v404.jar` (MIDlet `com.silverknight.TemMidlet`, MIDP-2.0/CLDC-1.0).
Mod Ä‘Æ°á»£c **patch tháº³ng vÃ o jar**, khÃ´ng cáº§n tool ngoÃ i khi chÆ¡i.

## Kiáº¿n trÃºc

| Lá»›p | File | Viá»‡c |
|---|---|---|
| Adapter | `src/mod/HsoAdapter.java` | Äá»c state, portal, gá»­i lá»‡nh Ä‘i bá»™ |
| State | `src/mod/HsoState.java` | áº¢nh chá»¥p map/vá»‹ trÃ­/HP/portal |
| Bá»™ nÃ£o | `src/mod/HsoBrain.java` | WAIT â†’ REVIVE â†’ GO_MAP â†’ GO_SPOT â†’ HEAL â†’ FARM |
| Äá»“ thá»‹ map | `src/mod/HsoMapGraph.java` | BFS map + cáº¡nh há»c Ä‘Æ°á»£c + lÆ°u RMS |
| Config | `src/mod/HsoConfig.java` | BÃ¡n kÃ­nh farm, delay há»“i sinh, giá»›i háº¡n cháº¿tâ€¦ |
| Entry | `src/mod/HsoAutoFarm.java` | VÃ²ng láº·p, goback, chá»‘ng cháº¿t láº·p |
| Combat | `src/mod/HsoCombat.java` | Tá»± Ä‘Ã¡nh + dÃ¹ng toÃ n bá»™ skill khi Ä‘á»©ng yÃªn |
| Pet feed | `src/mod/HsoFeed.java` | Tá»± cho pet Äƒn Ä‘á»“ lá»c theo mÃ u |
| Auto login | `src/mod/HsoReconnect.java` | Tá»± Ä‘Äƒng nháº­p láº¡i khi máº¥t káº¿t ná»‘i (12s/láº§n) |
| Menu | `src/mod/HsoMenu.java` | Goback / LÆ°u Ä‘iá»ƒm / Tá»± Ä‘Ã¡nh / Auto login / Pet Äƒn / Xem log |
| Log | `src/mod/HsoLog.java` | Log tiá»n tá»‘ `HSO` |

Hook (ASM, `tools/src/Inject.java`, idempotent):
- `com.silverknight.a.b()` â†’ `HsoAutoFarm.tick()` má»—i frame (~40ms).
- `cy.q()` â†’ `HsoMenu.add(t2)` sau dÃ²ng "Tá»± Ä‘á»™ng Ä‘Ã¡nh".

## Field mapping

| Ã nghÄ©a | Truy cáº­p |
|---|---|
| Map id | `er.u.m` |
| KÃ­ch thÆ°á»›c map (tile) | `er.u.o`, `er.u.p` |
| Tile size | `ge.C` (=24 px) |
| NhÃ¢n váº­t mÃ¬nh | `cy.g` |
| Toáº¡ Ä‘á»™ | `cy.g.bg`, `cy.g.bh` (pixel) |
| MÃ¡u / max | `cy.g.bD`, `cy.g.bE` |
| Cháº¿t | `cy.g.db == 4` hoáº·c `bD <= 0` |
| NÃºt Auto cá»§a game | `cm.p` (`-1` = táº¯t) |
| Cá»­a chuyá»ƒn map | `ge.j` (vector `fo`) |
| TÃªn map | `fr.hK[mapId]` |
| Toáº¡ Ä‘á»™ map trÃªn báº£n Ä‘á»“ tháº¿ giá»›i | `dg.C[mapId]`, `dg.D[mapId]` |
| áº¢nh báº£n Ä‘á»“ tháº¿ giá»›i | `x1/wm.png` |
| Má»¥c tiÃªu Ä‘ang chá»n | `cy.i` |
| Skill bar | `cm.z[tab][slot]` (3Ã—5), `cm.d` = tab, `fx.c==fx.f` = skill |
| DÃ¹ng skill | `cy.g.a(slot, true)` |
| HÃ nh trang | `ax.ai` (vector `ax`) |
| TÃºi pet | `ax.ak` (vector `ax`) |
| Pet Ä‘ang dÃ¹ng | `ax.ah` (Hashtable `o`, value `ax` u==9) |
| Pet (thÃº) | váº­t pháº©m `ax.u == 9` |
| Trang bá»‹ trong hÃ nh trang | `ax.u == 3`, `ax.ab < 12` (ab 14 = má» Ä‘ay, loáº¡i) |
| MÃ u trang bá»‹ | `ax.U` (1 xanh, 2 vÃ ng, 3 tÃ­m, 4 cam; >=20 = nÃ¢ng cáº¥p) |
| CÆ°á»ng hÃ³a | `ax.p` (+) â€” pet chá»‰ Äƒn `p <= 5` |
| Cho pet Äƒn | `gr.a().a((short)pet.V, (short)item.V, (byte)item.u, src)` (cmd 45) |
| `src` khi cho Äƒn | 0 = pet á»Ÿ tÃºi pet / hÃ nh trang, 1 = pet Ä‘ang dÃ¹ng (`ax.ah`) |

LÆ°u Ã½: map id **0** (NgÃ´i LÃ ng Nhá») lÃ  map tháº­t. Adapter nháº­n biáº¿t loading báº±ng
`er.u.o <= 0 || er.u.p <= 0`, khÃ´ng dÃ¹ng `mapId <= 0`.

## Goback hoáº¡t Ä‘á»™ng tháº¿ nÃ o

1. **Báº­t Goback** (menu) â†’ mod má»›i cháº¡y. Khi Auto cá»§a game báº­t mÃ  Goback chÆ°a báº­t,
   mod **khÃ´ng** lÃ m gÃ¬ (khÃ´ng tá»± há»“i sinh / khÃ´ng tá»± quay vá» Ä‘iá»ƒm cÅ©).
2. **Tá»± nhá»› Ä‘iá»ƒm**: vá»«a báº­t Goback (khi chÆ°a khoÃ¡ Ä‘iá»ƒm), mod tá»± lÆ°u **map + toáº¡ Ä‘á»™ + khu**
   Ä‘ang Ä‘á»©ng lÃ m Ä‘iá»ƒm quay vá» vÃ  Ä‘iá»ƒm Ä‘á»•i khu.
3. **LÆ°u Ä‘iá»ƒm: Báº­t/Táº¯t** (menu) â€” báº­t thÃ¬ **khoÃ¡** Ä‘iá»ƒm hiá»‡n táº¡i (map + toáº¡ Ä‘á»™ + khu);
   táº¯t thÃ¬ bá» khoÃ¡, mod sáº½ tá»± lÆ°u láº¡i Ä‘iá»ƒm Ä‘ang Ä‘á»©ng.
4. **Khi cháº¿t** (HP <= 0) vÃ  Ä‘ang báº­t Goback:
   - CÃ³ Ä‘iá»ƒm â†’ sau ~1.5s gá»i action "Vá» lÃ ng" (`cy.g.a(3,0)`), rá»“i Ä‘i bá»™ vá» Ä‘iá»ƒm.
   - Thá»­ tá»‘i Ä‘a 4 láº§n, cÃ¡ch nhau 5s. Cháº¿t quÃ¡ 5 láº§n/10 phÃºt thÃ¬ tá»± táº¯t mod.
5. **Äi bá»™ vá» map farm**:
   - BFS trÃªn Ä‘á»“ thá»‹ map (`HsoMapGraph`).
   - Táº¡i má»—i map, tÃ¬m Ä‘Ãºng cá»­a chuyá»ƒn báº±ng tÃªn cá»­a (`fo.v`) so vá»›i `fr.hK`,
     hoáº·c dÃ¹ng toáº¡ Ä‘á»™ cá»­a Ä‘Ã£ há»c trÆ°á»›c Ä‘Ã³.
   - DÃ¹ng A* cá»§a game (`er.e.a(...)`) Ä‘á»ƒ Ä‘i tá»›i cá»­a.
   - **Map rá»™ng / cá»­a á»Ÿ xa**: `moveTo` thá»­ A* full trÆ°á»›c; náº¿u tháº¥t báº¡i thÃ¬
     chia thÃ nh tá»«ng Ä‘oáº¡n `PATH_STEP_PX` (máº·c Ä‘á»‹nh 8 Ã´ = 192px, thá»­ thÃªm cÃ¡c
     hÆ°á»›ng lá»‡ch), Ä‘i háº¿t Ä‘oáº¡n mod gá»i láº¡i. Náº¿u váº«n bÃ­ thÃ¬ **BFS fallback**
     trÃªn toÃ n bá»™ collision `er.u.E` cá»§a map (4 hÆ°á»›ng, cáº¯t 100 bÆ°á»›c).
   - Khi qua cá»­a, server Ä‘á»•i map â†’ mod ghi láº¡i cáº¡nh `map cÅ© â†’ map má»›i`
     kÃ¨m toáº¡ Ä‘á»™ cá»­a, lÆ°u vÃ o RMS.
6. **Vá» Ä‘Ãºng khu Ä‘Ã£ lÆ°u**: khi Ä‘Ã£ tá»›i Ä‘Ãºng map farm nhÆ°ng khu (`ge.L`) khÃ¡c khu Ä‘Ã£ lÆ°u,
   mod tá»± tÃ¬m **báº£ng "khu"** trong map, Ä‘i tá»›i gáº§n rá»“i báº¥m; server tráº£ danh sÃ¡ch khu â†’
   chá»n láº¡i Ä‘Ãºng khu Ä‘Ã£ lÆ°u. `ge.L` lÃ  **chá»‰ sá»‘ khu**, dÃ¹ng trá»±c tiáº¿p lÃ m index.
   - CÃ³ ESP (mÅ©i tÃªn + khung cyan) chá»‰ tá»« nhÃ¢n váº­t tá»›i báº£ng "khu" (`HsoOverlay`).
   - So sÃ¡nh khu hiá»‡n táº¡i vá»›i khu Ä‘Ã£ lÆ°u: trÃ¹ng thÃ¬ khÃ´ng Ä‘á»•i, khÃ¡c má»›i Ä‘á»•i.
   - Äá»•i xong (khu thá»±c sá»± thay Ä‘á»•i) lÃ  **cháº¥p nháº­n ngay**, khÃ´ng láº·p láº¡i á»Ÿ báº£ng.
7. **Vá» sÃ¡t toáº¡ Ä‘á»™ farm**: khi goback, bÃ¡n kÃ­nh "tá»›i Ä‘Ã­ch" lÃ  40px
   (`HsoConfig.ARRIVE_RADIUS_PX`), khÃ´ng dÃ¹ng bÃ¡n kÃ­nh farm 144px â€” trÃ¡nh Ä‘á»©ng láº¡i
   á»Ÿ báº£ng khu (báº£ng thÆ°á»ng náº±m trong bÃ¡n kÃ­nh 6 Ã´). VÃ o sÃ¡t 40px má»›i tráº£ quyá»n cho Auto.
   LÃºc farm bÃ¬nh thÆ°á»ng váº«n giá»¯ bÃ¡n kÃ­nh 144px.

> Qua map: hiá»‡n **bong bÃ³ng tin nháº¯n** trÃªn Ä‘áº§u nhÃ¢n váº­t (`cy.g.a(msg,true)`),
> khÃ´ng cÃ²n má»Ÿ há»™p thÃ´ng bÃ¡o Ok má»—i láº§n Ä‘á»•i map.

### Äá»“ thá»‹ map láº¥y tá»« Ä‘Ã¢u?

Client cÃ³ sáºµn dá»¯ liá»‡u báº£n Ä‘á»“ tháº¿ giá»›i:
- `dg.C[]`, `dg.D[]`: toáº¡ Ä‘á»™ tá»«ng map trÃªn áº£nh `x1/wm.png`.
- CÃ¡c Ä‘Æ°á»ng cháº¥m trÃªn `wm.png` chÃ­nh lÃ  liÃªn káº¿t giá»¯a cÃ¡c map.

`HsoMapGraph` Ä‘Ã£ náº¡p sáºµn cÃ¡c cáº¡nh chÃ­nh (0..79 + má»™t sá»‘ cá»¥m). Cáº¡nh nÃ o sai sáº½ bá»‹
Ä‘Ã¡nh dáº¥u `BAD` khi khÃ´ng tÃ¬m tháº¥y cá»­a tÆ°Æ¡ng á»©ng; cáº¡nh Ä‘i tháº­t sáº½ Ä‘Æ°á»£c **há»c** vÃ 
Æ°u tiÃªn dÃ¹ng láº¡i.

### LÆ°u cáº¡nh Ä‘Ã£ há»c

DÃ¹ng `RecordStore` tÃªn `hso_graph` (RMS cá»§a emulator). Má»—i báº£n ghi:
`from, to, portalX, portalY`. Láº§n chÆ¡i sau tá»± náº¡p láº¡i.
Náº¿u emulator khÃ´ng há»— trá»£ RMS, mod váº«n cháº¡y vá»›i Ä‘á»“ thá»‹ máº·c Ä‘á»‹nh (chá»‰ máº¥t pháº§n há»c).

## Menu trong game

Menu **Tá»± Ä‘á»™ng** (nÃºt A) cÃ³ thÃªm:
- `Goback: Báº­t/Táº¯t` â€” báº­t/táº¯t mod. Báº­t lÃ  tá»± nhá»› Ä‘iá»ƒm hiá»‡n táº¡i (map + toáº¡ Ä‘á»™ + khu)
  vÃ  há»“i sinh/quay vá» Ä‘iá»ƒm Ä‘Ã³ khi cháº¿t.
- `LÆ°u Ä‘iá»ƒm: Báº­t/Táº¯t` â€” báº­t thÃ¬ **khoÃ¡** Ä‘iá»ƒm hiá»‡n táº¡i (map + toáº¡ Ä‘á»™ + khu);
  táº¯t thÃ¬ bá» khoÃ¡ (mod tá»± nhá»› láº¡i Ä‘iá»ƒm Ä‘ang Ä‘á»©ng).
- `Tá»± Ä‘Ã¡nh: Báº­t/Táº¯t` (máº·c Ä‘á»‹nh **Táº¯t**) â€” báº­t thÃ¬ khi Ä‘á»©ng yÃªn á»Ÿ bÃ£i farm tá»± chá»n quÃ¡i
  gáº§n nháº¥t vÃ  dÃ¹ng láº§n lÆ°á»£t **táº¥t cáº£ skill** trÃªn 3 tab thanh ká»¹ nÄƒng (ká»ƒ cáº£ Ä‘Ã¡nh thÆ°á»ng).
  Chá»‰ cháº¡y khi `Goback` Ä‘ang báº­t.
- `Auto login: Báº­t/Táº¯t` (máº·c Ä‘á»‹nh **Báº­t**) â€” tá»± Ä‘Äƒng nháº­p láº¡i khi bá»‹ vÄƒng server,
  má»—i láº§n cÃ¡ch nhau **12s**.
- `Pet Äƒn: Táº¯t/Xanh/VÃ ng/TÃ­m/Cam` â€” tá»± cho pet Äƒn **trang bá»‹** trong hÃ nh trang
  (`ax.ai`, `ax.u == 3`, `ax.ab < 12`), lá»c theo mÃ u `ax.U` (1 xanh, 2 vÃ ng,
  3 tÃ­m, 4 cam). Chá»‰ Äƒn Ä‘á»“ cÆ°á»ng hÃ³a `ax.p <= 5`; bá» qua Ä‘á»“ khÃ³a `ax.K` vÃ 
  má» Ä‘ay (`ab == 14`).
  Pet tÃ¬m theo thá»© tá»±: tÃºi pet `ax.ak` (src=0), pet Ä‘ang dÃ¹ng `ax.ah` (src=1),
  pet vá»«a má»Ÿ `dz.aL` (src=`dz.aM`), rá»“i hÃ nh trang `ax.ai` (src=0).
  Lá»‡nh: `gr.a().a(pet.V, item.V, item.u, src)`.
  Lá»c **"tá»« mÃ u Ä‘Ã³ trá»Ÿ xuá»‘ng"**: Xanh = chá»‰ xanh; VÃ ng = xanh+vÃ ng;
  TÃ­m = xanh+vÃ ng+tÃ­m; Cam = táº¥t cáº£ trang bá»‹. Báº¥m Ä‘á»ƒ xoay vÃ²ng.
  Cháº¡y Ä‘á»™c láº­p vá»›i Goback (chá»‰ cáº§n báº­t má»¥c nÃ y).
- `Xem log HSO` â€” xem log gáº§n Ä‘Ã¢y.
- Sau khi báº¥m má»™t má»¥c rá»“i báº¥m **Ok**, menu **tá»± má»Ÿ láº¡i** (`cy.b().q()`), khÃ´ng pháº£i
  má»Ÿ láº¡i tá»« Ä‘áº§u.

Báº­t Auto cá»§a game **khÃ´ng** cÃ²n tá»± cháº¡y mod; pháº£i báº­t `Goback`.

## Tá»± Ä‘á»™ng Ä‘Äƒng nháº­p láº¡i (Auto login)

- **MÃ n hÃ¬nh Ä‘Äƒng nháº­p `dd`** (cÃ³ nÃºt "ChÆ¡i Tiáº¿p: tÃªn_tÃ i_khoáº£n", "MÃ¡y chá»§: ..."):
  náº¿u Ä‘Ã£ cÃ³ tÃ i khoáº£n lÆ°u trong RMS `user_pass`, mod **tá»± báº¥m "ChÆ¡i Tiáº¿p" sau 12s**
  â€” Ã¡p dá»¥ng cáº£ khi má»›i má»Ÿ game hoáº·c bá»‹ thoÃ¡t ra mÃ n hÃ¬nh nÃ y, khÃ´ng cáº§n trÆ°á»›c Ä‘Ã³
  Ä‘Ã£ vÃ o game.
- **Máº¥t káº¿t ná»‘i trong game**: phÃ¡t hiá»‡n qua `gp.b` (cá» máº¥t káº¿t ná»‘i cá»§a game) hoáº·c
  socket `e.a().b() == false`.
- Má»—i láº§n thá»­ cÃ¡ch nhau **12s** (`HsoConfig.AUTO_LOGIN_DELAY_MS`):
  1. ÄÃ³ng socket cÅ© (`e.a().c()`), xoÃ¡ `gp.b/c/d`, Ä‘Ã³ng há»™p thoáº¡i.
  2. Vá» mÃ n hÃ¬nh Ä‘Äƒng nháº­p (`er.d.a()`), náº¡p tÃ i khoáº£n Ä‘Ã£ lÆ°u trong RMS
     `user_pass` (`dd.m()`).
  3. Káº¿t ná»‘i láº¡i (`er.r()`) vÃ  gá»­i Ä‘Ãºng gÃ³i Ä‘Äƒng nháº­p nhÆ° lÃºc báº¥m tay
     (`gr.a().a(user, pass, ...)`), kÃ¨m xin danh sÃ¡ch nhÃ¢n váº­t náº¿u cáº§n.
  4. Náº¿u Ä‘ang á»Ÿ mÃ n hÃ¬nh giá»›i thiá»‡u (`dk`, `er.h`) thÃ¬ tá»± báº¥m Next Ä‘á»ƒ vÃ o game.
  5. Náº¿u dá»«ng á»Ÿ **mÃ n hÃ¬nh chá»n nhÃ¢n váº­t** (`di` = `er.k`, cÃ¡c Ä‘áº£o nhÃ¢n váº­t +
     "Táº¡o má»›i" + "ThoÃ¡t"): Ä‘á»£i **3s** (`HsoConfig.AUTO_SELECT_DELAY_MS`) rá»“i
     gá»i `er.k.i()` â€” giá»‘ng báº¥m vÃ o Ä‘áº£o nhÃ¢n váº­t Ä‘ang chá»n (index 0 náº¿u index
     hiá»‡n táº¡i khÃ´ng há»£p lá»‡). Náº¿u chÆ°a cÃ³ nhÃ¢n vat nÃ o thÃ¬ bÃ¡o log, khÃ´ng tá»± táº¡o.
     - Náº¿u chá»n xong mÃ  máº¥t káº¿t ná»‘i / bá»‹ Ä‘áº©y vá» mÃ n hÃ¬nh Ä‘Äƒng nháº­p: tá»± Ä‘Äƒng nháº­p
       láº¡i sau 12s nhÆ° trÃªn.
     - Náº¿u sau 10s váº«n káº¹t á»Ÿ mÃ n hÃ¬nh nÃ y: reset animation vÃ  chá»n láº¡i.
  6. Dá»± phÃ²ng thÃªm cho **danh sÃ¡ch nhÃ¢n vat dáº¡ng `db`** (`P == 0`): Ä‘á»£i 3s rá»“i
     chá»n nhÃ¢n vat há»£p lá»‡ vÃ  gá»i `db.b().a(4,0)`.
- Sau khi login láº¡i: reset state mod (`HsoAutoFarm.onReconnected`), náº¿u Goback Ä‘ang
  báº­t vÃ  cÃ³ Ä‘iá»ƒm farm thÃ¬ tiáº¿p tá»¥c goback/farm.
- Cáº§n tÃ i khoáº£n Ä‘Ã£ Ä‘Æ°á»£c game lÆ°u (`user_pass` RMS). Náº¿u chÆ°a tá»«ng Ä‘Äƒng nháº­p báº±ng
  tay trÃªn mÃ¡y Ä‘Ã³ thÃ¬ khÃ´ng cÃ³ gÃ¬ Ä‘á»ƒ auto login.
- Náº¿u sau auto login game dá»«ng á»Ÿ **danh sÃ¡ch nhÃ¢n váº­t** (`db`), mod táº¡m dá»«ng Ä‘á»ƒ
  trÃ¡nh Ä‘iá»u khiá»ƒn sai; báº¥m chá»n nhÃ¢n váº­t. Náº¿u muá»‘n mod tá»± chá»n luÃ´n, gá»­i log
  `AUTO LOGIN ...` + cho biáº¿t mÃ n hÃ¬nh Ä‘ang Ä‘á»©ng.

## Log Ä‘á»ƒ kiá»ƒm tra

Log cÃ³ tiá»n tá»‘ `HSO` (console emulator):
- `LUU DIEM: BAT map=... pos=... khu=...` â€” khoÃ¡ Ä‘iá»ƒm farm.
- `LUU DIEM: TAT` â€” bá» khoÃ¡ Ä‘iá»ƒm.
- `GOBACK: tu luu diem hien tai map=... pos=... khu=...` â€” tá»± nhá»› Ä‘iá»ƒm khi báº­t Goback.
- `portals map X: [0](x,y)=TÃªnMap ...` â€” tÃªn cÃ¡c cá»­a map Ä‘ang Ä‘á»©ng.
- `MAP A -> B` â€” vá»«a qua map (kÃ¨m bong bÃ³ng tin nháº¯n trong game).
- `graph: hoc canh A -> B qua cong (x,y)` â€” Ä‘Ã£ há»c Ä‘Æ°á»ng.
- `REVIVE try=... ve lang (0)` / `REVIVE try=... hoi sinh tai cho (1)`.
- `GO_MAP: map A -> B qua cong (x,y)` â€” Ä‘ang Ä‘i qua cá»­a.
- `khu X -> khu da luu Y (index i)` â€” Ä‘Ã£ Ä‘á»•i láº¡i khu.
- `chua thay bang khu. objects map X: [cq=..]"<tÃªn>"(x,y) ...` â€” liá»‡t kÃª má»i NPC/object á»Ÿ map
  Ä‘á»ƒ chá»‰ ra "báº£ng khu". Gá»­i dÃ²ng nÃ y náº¿u mod khÃ´ng tÃ¬m Ä‘Æ°á»£c báº£ng.
- `AUTO LOGIN: mat ket noi -> thu dang nhap lai sau 12s`.
- `AUTO LOGIN: lan N - dong ket noi cu, dang nhap lai`.
- `AUTO LOGIN: da gui dang nhap user=...` â€” Ä‘Ã£ gá»­i gÃ³i Ä‘Äƒng nháº­p.
- `AUTO LOGIN: da ket noi lai / dang o man hinh game`.
- `AUTO LOGIN: khong co tai khoan da luu (user_pass RMS)` â€” chÆ°a cÃ³ tÃ i khoáº£n lÆ°u.
- `AUTO LOGIN: dang o man hinh dang nhap, tu bam Choi Tiep sau 12s`.
- `AUTO LOGIN: bam Choi Tiep o man hinh dang nhap (lan N)`.
- `AUTO LOGIN: man hinh db P=.. so nhan vat=..` â€” Ä‘ang á»Ÿ danh sÃ¡ch nhÃ¢n váº­t.
- `AUTO LOGIN: dang o danh sach nhan vat, cho 3s roi tu chon`.
- `AUTO LOGIN: tu chon nhan vat "<tÃªn>" (index N)`.
- `pet an: cho an "<tÃªn>" V=... mau=...` â€” vá»«a cho pet Äƒn 1 mÃ³n.
- `pet an: khong co do phu hop (muc N)` â€” khÃ´ng tÃ¬m tháº¥y mÃ³n há»£p mÃ u Ä‘ang chá»n.
- `goback: da ve toi diem farm...` â€” xong.

Náº¿u tháº¥y `GO_MAP: map A khong co cong sang map B`, nghÄ©a lÃ  tÃªn cá»­a (`fo.v`)
khÃ´ng khá»›p `fr.hK` hoáº·c Ä‘á»“ thá»‹ sai. Gá»­i log `portals map ...` Ä‘á»ƒ chá»‰nh báº£ng cáº¡nh.

### Náº¿u cháº¿t mÃ  khÃ´ng tháº¥y há»“i sinh

Xem log ngay lÃºc cháº¿t:
- `DEAD lan ... | hp=... db=... started=... manual=... auto=...`
  - `manual=false`: mod chÆ°a báº­t (báº¥m `Goback: Báº­t` trÆ°á»›c khi cháº¿t).
  - `spot=-`: chÆ°a tá»± nhá»› Ä‘iá»ƒm (chá»‰ khi báº­t Goback lÃºc cÃ²n sá»‘ng).
  - `hp` váº«n > 0: adapter chÆ°a coi lÃ  cháº¿t.
- Sau Ä‘Ã³ pháº£i tháº¥y `REVIVE try=... ve lang (0)` hoáº·c `hoi sinh tai cho (1)`.
- Náº¿u tháº¥y `revive: ...` lÃ  lá»—i khi gá»­i lá»‡nh, gá»­i nguyÃªn dÃ²ng log Ä‘Ã³.

## Tráº¡ng thÃ¡i

- [x] Adapter read-only + log state.
- [x] GO_SPOT: lá»‡ch quÃ¡ bÃ¡n kÃ­nh R (6 Ã´) thÃ¬ tá»± Ä‘i bá»™ vá» FARM_SPOT báº±ng A* cá»§a game.
- [x] REVIVE: vá» lÃ ng / há»“i sinh táº¡i chá»—, chá»‘ng cháº¿t láº·p.
- [x] GO_MAP: Ä‘á»“ thá»‹ map + BFS + xÃ¡c nháº­n qua cá»•ng + há»c Ä‘Æ°á»ng + RMS.
- [x] Menu Goback + `Luu diem: Bat/Tat`.
- [x] Goback báº­t lÃ  tá»± nhá»› Ä‘iá»ƒm + khu; há»“i sinh vÃ  quay vá».
- [x] Tá»± Ä‘á»•i láº¡i khu Ä‘Ã£ lÆ°u khi vá» tá»›i map (dÃ¹ng `ge.L` lÃ m index).
- [x] ESP chá»‰ tá»›i báº£ng "khu" (chá»‰ khi cáº§n Ä‘á»•i khu, á»Ÿ Ä‘Ãºng map farm).
- [x] Qua map hiá»‡n bong bÃ³ng tin nháº¯n.
- [x] Tá»± Ä‘Ã¡nh + dÃ¹ng toÃ n bá»™ skill khi Ä‘á»©ng yÃªn (`HsoCombat`, toggle `Tu danh`).
- [x] Báº¥m menu + Ok tá»± má»Ÿ láº¡i menu Tá»± Ä‘á»™ng.
- [x] Tá»± Ä‘Äƒng nháº­p láº¡i khi bá»‹ vÄƒng (12s/láº§n, menu `Auto login`).
- [x] Tá»± cho pet Äƒn Ä‘á»“ theo mÃ u (`HsoFeed`, menu `Pet Äƒn`).
- [ ] HEAL (dÃ¹ng thuá»‘c khi HP tháº¥p).

## Lá»‡nh build

```powershell
powershell -ExecutionPolicy Bypass -File build.ps1
```

Má»—i láº§n build xong sáº½ tá»± cáº­p nháº­t **1 file phÃ¡t hÃ nh duy nháº¥t**:
`release\KnightOnline_v404.jar` â€” chá»‰ cáº§n copy file nÃ y sang mÃ¡y khÃ¡c lÃ  cháº¡y
Ä‘Æ°á»£c full game + mod (mod Ä‘Ã£ patch tháº³ng trong jar). KhÃ´ng cáº§n file nÃ o khÃ¡c.

ChÆ¡i: má»Ÿ `KnightOnline_v404.jar` (hoáº·c `release\KnightOnline_v404.jar`) báº±ng
HERO Emulator V2 hoáº·c FreeJ2ME.
Log mod cÃ³ tiá»n tá»‘ `HSO` (console cá»§a emulator).

## Backup

Snapshot má»›i nháº¥t: `backup\snapshot_20261205_044435\`
(gá»“m source mod, tools source/stub, build.ps1, docs, jar gá»‘c vÃ  jar release).
KhÃ´i phá»¥c: copy `backup\snapshot_...\mod\*.java` Ä‘Ã¨ `src\mod\`, rá»“i build láº¡i.

HÆ°á»›ng dáº«n chuyá»ƒn mÃ¡y: xem `README.md`. Chá»‰ chuyá»ƒn `release\KnightOnline_v404.jar`.

