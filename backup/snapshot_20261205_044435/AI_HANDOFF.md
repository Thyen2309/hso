# AI HANDOFF â€” HSO mod (KnightOnline v404)

> File nÃ y ghi láº¡i **toÃ n bá»™ quÃ¡ trÃ¬nh** Ä‘Ã£ lÃ m Ä‘á»ƒ AI/ngÆ°á»i khÃ¡c Ä‘á»c lÃ  tiáº¿p tá»¥c Ä‘Æ°á»£c ngay.
> Äá»c kÃ¨m `NOTES.md` (kiáº¿n trÃºc + field mapping cá»§a game).

## 0. Vá»‹ trÃ­ & mÃ´i trÆ°á»ng

- ThÆ° má»¥c dá»± Ã¡n: `C:\Users\PC\Desktop\mod\New folder\hso`
  (báº£n gá»‘c trÆ°á»›c Ä‘Ã¢y tá»«ng náº±m á»Ÿ `E:\hso`; `build.ps1` giá» tá»± láº¥y thÆ° má»¥c chá»©a script nÃªn cháº¡y á»Ÿ Ä‘Ã¢u cÅ©ng Ä‘Æ°á»£c).
- JDK: `tools\jdk8\jdk8u514-b01\bin` (Java 8, compile `-source 1.4 -target 1.4`).
- ASM: `tools\asm.jar`; injector: `tools\src\Inject.java`.
- Game: `KnightOnline_v404.jar` (bá»‹ patch trá»±c tiáº¿p). Báº£n phÃ¡t hÃ nh copy á»Ÿ `dist\KnightOnline_mod.jar`.

### Build
```powershell
powershell -ExecutionPolicy Bypass -File "C:\Users\PC\Desktop\mod\New folder\hso\build.ps1"
```
Build sáº½: compile stub â†’ compile `src\mod\*.java` â†’ compile injector â†’ cháº¡y `Inject`
(patch `com/silverknight/a.class` + `cy.class`, replace cÃ¡c class mod) â†’ ghi Ä‘Ã¨ `KnightOnline_v404.jar` vÃ  copy ra `dist` + `release`.

> **Báº£n phÃ¡t hÃ nh:** `release\KnightOnline_v404.jar` â€” chá»‰ 1 file duy nháº¥t, mod Ä‘Ã£ patch
> bÃªn trong, copy sang mÃ¡y khÃ¡c lÃ  cháº¡y. `build.ps1` tá»± cáº­p nháº­t file nÃ y má»—i láº§n build.

> Injector **idempotent**: cháº¡y láº¡i thÃ¬ bÃ¡o `tick hook da co` / `menu hook da co` vÃ  bá» qua.
> VÃ¬ váº­y thÃªm/bá»›t item trong `HsoMenu.add` **khÃ´ng cáº§n** re-inject â€” chá»‰ cáº§n build láº¡i (class mod Ä‘Æ°á»£c replace).

## 1. Hook Ä‘ang cÃ³ trong game (quan trá»ng)

- `com.silverknight.a.b()` â†’ `HsoAutoFarm.tick()` má»—i frame.
- `com.silverknight.a.paint(Graphics)` â†’ cuá»‘i hÃ m gá»i `HsoOverlay.paint(g)` (ESP).
  Injector **xÃ³a call cÅ©** rá»“i thÃªm láº¡i â†’ trÃ¡nh chÃ¨n láº·p.
- Menu: injector chÃ¨n `HsoMenu.add(t2)` vÃ o **2 chá»—** trong `cy.class`:
  - `cy.i()` (menu "Chá»©c nÄƒng", title `fr.dG`): item Ä‘áº§u lÃ  `this.I` cÃ³ `f == 15`.
  - `cy.q()` (menu "Tá»± Ä‘á»™ng", title `fr.dq`): item Ä‘áº§u lÃ  `cy.b().J` (id 16).
  - `HsoMenu.add` tá»± bá» qua menu "Chá»©c nÄƒng" báº±ng `isFunctionMenu()` (item Ä‘áº§u `f == 15`).
    **â‡’ CÃ¡c item mod thá»±c táº¿ náº±m á»Ÿ menu `cy.q()` ("Tá»± Ä‘á»™ng").**
  - Muá»‘n má»Ÿ láº¡i menu nÃ y tá»« code: `cy.b().q()`.

## 2. Field mapping game Ä‘Ã£ xÃ¡c nháº­n

| Ã nghÄ©a | Truy cáº­p |
|---|---|
| Map id / kÃ­ch thÆ°á»›c | `er.u.m`, `er.u.o`, `er.u.p` |
| Tile size | `ge.C` (=24) |
| NhÃ¢n váº­t mÃ¬nh / vá»‹ trÃ­ | `cy.g`, `cy.g.bg`, `cy.g.bh` |
| HP / max | `cy.g.bD`, `cy.g.bE` |
| Cháº¿t | `cy.g.db == 4` hoáº·c `bD <= 0` |
| Má»¥c tiÃªu Ä‘ang chá»n | `cy.i` (public static `bj`) |
| Auto cá»§a game | `cm.p > -1` |
| Danh sÃ¡ch object map | `cy.k` (vector `t`) |
| Cá»­a map / tÃªn map | `ge.j` (`fo.v` tÃªn), `fr.hK[mapId]` |
| Khu hiá»‡n táº¡i (chá»‰ sá»‘) | `ge.L` |
| Danh sÃ¡ch khu | `ge.M` (sá»‘ khu), `ge.F[]` (id/icon), má»Ÿ báº±ng packet `V` (cmd 54) |
| Äá»•i khu | `gr.a().e((byte)index)` = cmd 51 (giá»‘ng menu id 13) |
| XÃ¡c nháº­n Ä‘á»•i khu | packet `U` set `ge.L`, teleport nhÃ¢n váº­t |
| NPC | `bj` vá»›i `cQ == 2`, tÃªn á»Ÿ `cX`; biá»ƒn "khu" lÃ  NPC nÃ y |
| Báº£ng khu (theo áº£nh user) | biá»ƒn gá»— ghi chá»¯ **"khu"**; pháº£i Ä‘á»©ng gáº§n má»›i báº¥m Ä‘á»•i Ä‘Æ°á»£c |
| Skill bar | `cm.z[tab][slot]`, `tab` 0..2, `slot` 0..4 |
| Slot loáº¡i | `fx.c`: `fx.f`(=0)=skill, `fx.g`(=1)=bÃ¬nh, `fx.e`(=-1)=trá»‘ng |
| Tab Ä‘ang chá»n | `cm.d` |
| DÃ¹ng skill/Ä‘Ã¡nh | `cy.g.a(slot, true)` (giá»‘ng báº¥m phÃ­m nÃ³ng; tá»± kiá»ƒm CD/MP/táº§m) |
| ÄÃ¡nh thÆ°á»ng (slot 2 máº·c Ä‘á»‹nh) | skill id 0 |
| Há»“i sinh | `cy.g.a(3,0)` vá» lÃ ng, `cy.g.a(1,0)` táº¡i chá»— |

## 3. Lá»‹ch sá»­ nhá»¯ng gÃ¬ Ä‘Ã£ lÃ m (theo thá»© tá»±)

1. **Sá»­a bug "chÆ°a báº­t Goback Ä‘Ã£ tá»± quay vá» Ä‘iá»ƒm cÅ©"**
   - NguyÃªn nhÃ¢n: mod cháº¡y kÃ© theo Auto game (`manualOn || autoOn`), vÃ  `handleDeath` tá»± táº¡o
     `spot` tá»« vá»‹ trÃ­ sá»‘ng cuá»‘i nÃªn há»“i sinh + goback dÃ¹ chÆ°a báº­t Goback.
   - Fix: chá»‰ cháº¡y khi `manualOn` (Goback). `handleDeath` chá»‰ há»“i sinh khi `manualOn`.
   - `src\mod\HsoAutoFarm.java`.

2. **Chuyá»ƒn "LÆ°u Ä‘iá»ƒm farm" â†’ cÃ´ng táº¯c `Luu diem: Bat/Tat`**, lÆ°u `map + x + y + khu`.
   - `HsoAutoFarm.toggleSpot()`, `spotEnabled`.

3. **Tá»± Ä‘á»•i láº¡i khu khi vá» map**
   - `ge.L` lÃ  chá»‰ sá»‘ khu â‡’ dÃ¹ng trá»±c tiáº¿p lÃ m index, fallback tÃ¬m theo `zoneIds`.
   - TÃ¬m "báº£ng khu": NPC tÃªn chá»©a `khu`/`vuc`/`zone`/`area`/`chuy` (tá»«ng bá»‹ há»¥t vÃ¬ biá»ƒn "khu"
     vÃ  tá»« "chuyá»ƒn" cÃ³ dáº¥u; Ä‘Ã£ thÃªm `chuy`).
   - **LuÃ´n Æ°u tiÃªn Ä‘i tá»›i báº£ng trÆ°á»›c** rá»“i má»›i báº¥m Ä‘á»•i (trÆ°á»›c Ä‘Ã¢y náº¿u Ä‘Ã£ cÃ³ danh sÃ¡ch khu thÃ¬
     gá»­i lá»‡nh luÃ´n nÃªn Ä‘á»©ng á»Ÿ Ä‘áº§u map).
   - ESP cyan chá»‰ tá»›i báº£ng (`HsoOverlay`).

4. **Chá»‘ng láº·p/ káº¹t á»Ÿ báº£ng khu**
   - Sau khi gá»­i Ä‘á»•i khu, chá»‰ cáº§n `ge.L` **thá»±c sá»± thay Ä‘á»•i** lÃ  cháº¥p nháº­n (vÃ¬ giÃ¡ trá»‹ tráº£ vá» cÃ³
     thá»ƒ khÃ´ng khá»›p `spot.channel`) â‡’ `zoneSwitching` trong `HsoAutoFarm`.
   - Báº¥m báº£ng > 6 láº§n khÃ´ng ra danh sÃ¡ch â†’ bá» khu, Ä‘i farm.
   - KhÃ´ng tháº¥y báº£ng > 30s â†’ bá» khu, Ä‘i farm.

5. **Sá»­a "Ä‘á»•i khu xong Ä‘á»©ng á»Ÿ báº£ng, khÃ´ng Ä‘i tá»›i chá»— farm"**
   - BÃ¡n kÃ­nh farm 144px (6 Ã´) nÃªn báº£ng khu náº±m trong bÃ¡n kÃ­nh â†’ mod tÆ°á»Ÿng Ä‘Ã£ tá»›i.
   - ThÃªm `HsoConfig.ARRIVE_RADIUS_PX = 40`; khi `gobackActive` thÃ¬ pháº£i vá» sÃ¡t 40px má»›i nháº£
     quyá»n cho Auto. (`HsoBrain.decide` + check trong `tick`).

6. **Qua map hiá»‡n bong bÃ³ng tin nháº¯n** thay vÃ¬ há»™p "Ok" (`ADAPTER.say`) â€” chá»‰ khi mod báº­t.

7. **ThÃªm `HsoCombat` â€” tá»± Ä‘Ã¡nh + dÃ¹ng toÃ n bá»™ skill khi Ä‘á»©ng yÃªn** (má»›i nháº¥t)
   - Khi á»Ÿ bÃ£i farm, khÃ´ng di chuyá»ƒn, cÃ³ Goback báº­t: chá»n quÃ¡i gáº§n nháº¥t (â‰¤280px), gÃ¡n `cy.i`,
     rá»“i láº§n lÆ°á»£t `cy.g.a(slot, true)` qua cáº£ 3 tab Ã— 5 slot (chá»‰ slot `fx.c == fx.f`),
     giÃ£n cÃ¡ch ~250ms. Toggle menu `Tu danh: Bat/Tat`
     (`HsoAutoFarm.combatOn`, **máº·c Ä‘á»‹nh Táº®T** â€” báº¥m 1 láº§n Ä‘á»ƒ báº­t).
   - Combat náº±m trong nhÃ¡nh FARM nÃªn **chá»‰ cháº¡y khi Goback báº­t vÃ  Ä‘Ã£ cÃ³ Ä‘iá»ƒm farm**.
   - CÃ³ log `combat: dung skill tab=.. slot=.. target=..` vÃ  `combat: khong co quai trong tam`.

8. **Sau khi báº¥m má»¥c menu + Ok â†’ tá»± má»Ÿ láº¡i menu Tá»± Ä‘á»™ng**
   - `HsoMenu.requestReopen()` khi click; `HsoMenu.tick(now)` (gá»i tá»« `HsoAutoFarm.tick`) chá»
     `er.x == null` (há»™p thoáº¡i Ä‘Ã³ng) + 250ms rá»“i gá»i `cy.b().q()`.

9. **Auto login** (user lÃ m): `HsoReconnect.java`, menu `Auto login` (id 81).
   - Tá»± Ä‘Äƒng nháº­p láº¡i khi máº¥t káº¿t ná»‘i (12s/láº§n), dÃ¹ng tÃ i khoáº£n lÆ°u RMS `user_pass`.

10. **Auto cho pet Äƒn theo mÃ u** (Ä‘Ã£ sá»­a lá»c trang bá»‹): `HsoFeed.java`, menu `Pet Äƒn` (id 82).
   - Pet = váº­t pháº©m `ax.u == 9`, tÃ¬m theo thá»© tá»±:
     `ax.ak` tÃºi pet (src=0) â†’ `ax.ah` pet Ä‘ang dÃ¹ng (Hashtable, src=1) â†’
     `dz.aL` pet vá»«a má»Ÿ (src=`dz.aM`) â†’ `ax.ai` hÃ nh trang (src=0).
   - Äá»“ cho Äƒn = **trang bá»‹** trong hÃ nh trang `ax.ai`:
     `ax.u == 3` vÃ  `ax.ab < 12` (giá»‘ng bá»™ lá»c trang bá»‹ cá»§a game; `ab==14` = má» Ä‘ay â†’ loáº¡i).
   - Chá»‰ Äƒn Ä‘á»“ cÆ°á»ng hÃ³a `ax.p <= 5` (theo hÆ°á»›ng dáº«n pet HSO); bá» qua `ax.K` (khÃ³a).
   - MÃ u mÃ³n = `ax.U` (1 xanh, 2 vÃ ng, 3 tÃ­m, 4 cam; >=20 lÃ  nÃ¢ng cáº¥p).
   - Lá»c **"tá»« mÃ u Ä‘Ã³ trá»Ÿ xuá»‘ng"**: xanh=chá»‰ xanh; vÃ ng=1..2; tÃ­m=1..3; cam=táº¥t cáº£ trang bá»‹.
   - Lá»‡nh Ä‘Ãºng nhÆ° dialog "Cho Äƒn" cá»§a game (cmd 45):
     `gr.a().a((short)pet.V, (short)item.V, (byte)item.u, src)`.
   - Xoay vÃ²ng menu: Táº¯tâ†’Xanhâ†’VÃ ngâ†’TÃ­mâ†’Camâ†’Táº¯t. Cháº¡y Ä‘á»™c láº­p Goback (chá»‰ cáº§n báº­t má»¥c nÃ y).
   - Chá»‘ng spam: sau khi cho Äƒn 1 mÃ³n, bá» qua mÃ³n Ä‘Ã³ 5s cho server cáº­p nháº­t hÃ nh trang.
   - Log cháº©n Ä‘oÃ¡n khi khÃ´ng Äƒn: `pet an: khong co trang bi phu hop (muc N) pet=.. items=[u=..,mau=..,U=..,p=..,ab=..,K=..]"tÃªn"...`

9. **ThÃªm Auto login láº¡i khi bá»‹ vÄƒng (má»›i nháº¥t, Ä‘Ã£ bá»• sung login screen)**
   - `HsoReconnect.java`, gá»i á»Ÿ Ä‘áº§u `HsoAutoFarm.tick`.
   - **MÃ n hÃ¬nh Ä‘Äƒng nháº­p `dd`** (`er.b == er.d`) cÃ³ tÃ i khoáº£n Ä‘Ã£ lÆ°u
     (`user_pass`/`dd.m`) â†’ sau 12s tá»± gá»i `er.d.b(0,0)` = nÃºt "ChÆ¡i Tiáº¿p"
     (`o/p` Ä‘áº·c biá»‡t thÃ¬ `er.d.b(4,0)`). Ãp dá»¥ng cáº£ khi má»›i má»Ÿ game.
   - Máº¥t káº¿t ná»‘i: `gp.b` hoáº·c `e.a().b()==false` â†’ háº¹n 12s
     (`HsoConfig.AUTO_LOGIN_DELAY_MS`).
   - Má»—i láº§n thá»­: `gp.b=false; er.l(); e.a().c(); er.d.a(); dd.m();`
     rá»“i `er.r(); gr.a().a(user,pass,es.a,"0","0","0",-1,(byte)-1);`
     vÃ  `gr.a().i((byte)61)` náº¿u cáº§n danh sÃ¡ch nhÃ¢n váº­t.
   - Äang á»Ÿ mÃ n hÃ¬nh giá»›i thiá»‡u `dk` (`er.h`) â†’ tá»± `er.h.g()` Ä‘á»ƒ vÃ o game.
   - **MÃ n hÃ¬nh chá»n nhÃ¢n váº­t `di` (`er.k`, cÃ¡c Ä‘áº£o + "Táº¡o má»›i" + "ThoÃ¡t")**:
     Ä‘á»£i 3s (`AUTO_SELECT_DELAY_MS`) rá»“i gá»i `er.k.i()` giá»‘ng báº¥m vÃ o Ä‘áº£o
     nhÃ¢n váº­t Ä‘ang chá»n (`di.c`; náº¿u sai thÃ¬ `c=0`). Náº¿u `di.f.a()==0` thÃ¬
     khÃ´ng tá»± táº¡o, chá»‰ log. Káº¹t >10s thÃ¬ reset `di.h/di.i` vÃ  chá»n láº¡i.
     Náº¿u chá»n xong máº¥t káº¿t ná»‘i â†’ relogin 12s.
   - Dá»± phÃ²ng danh sÃ¡ch nhÃ¢n váº­t `db` (`P == 0`): Ä‘á»£i 3s rá»“i chá»n nhÃ¢n váº­t há»£p lá»‡
     (`db.b().b`; Æ°u tiÃªn `db.b().m`, khÃ´ng thÃ¬ index Ä‘áº§u `bS != -1`) vÃ  gá»i
     `db.b().a(4,0)`. Náº¿u váº«n á»Ÿ `db` sau 8s â†’ chá»n láº¡i.
   - Menu thÃªm `Auto login: Bat/Tat` (id 81, máº·c Ä‘á»‹nh Báº­t). `HsoCombat.reset()`;
     `HsoAutoFarm.onReconnected()` reset state Ä‘á»ƒ khÃ´ng Ä‘i loan sau relogin.
   - **Cáº§n test tháº­t:** bá»‹ vÄƒng cÃ³ tá»± vá» login + gá»­i login khÃ´ng; sau login cÃ³ vÃ o
     tháº³ng game hay káº¹t á»Ÿ mÃ n hÃ¬nh giá»›i thiá»‡u / danh sÃ¡ch nhÃ¢n váº­t; náº¿u káº¹t gá»­i log
     `AUTO LOGIN ...` + cho biáº¿t Ä‘ang á»Ÿ mÃ n hÃ¬nh nÃ o.

## 4. File mod hiá»‡n táº¡i (`src\mod`)

- `HsoAdapter.java` â€” Ä‘á»c state (map, vá»‹ trÃ­, HP, portal, NPC cQ>=2, khu), di chuyá»ƒn A*, nÃ³i (`say`), Ä‘á»•i khu, xin danh sÃ¡ch khu, Ä‘Ã³ng menu.
- `HsoState.java` â€” snapshot. `HsoSpot.java` â€” Ä‘iá»ƒm farm (map,x,y,channel).
- `HsoBrain.java` â€” quyáº¿t Ä‘á»‹nh; bÃ¡n kÃ­nh 40px khi goback.
- `HsoMapGraph.java` â€” Ä‘á»“ thá»‹ map + RMS `hso_graph`.
- `HsoConfig.java` â€” háº±ng sá»‘ (FARM_RADIUS_PX=144, ARRIVE_RADIUS_PX=40, ...).
- `HsoAutoFarm.java` â€” vÃ²ng láº·p chÃ­nh, goback, Ä‘á»•i khu, gá»i combat/menu; Ä‘iá»ƒm vÃ o `tick()`.
- `HsoCombat.java` â€” tá»± Ä‘Ã¡nh/skill.
- `HsoFeed.java` â€” tá»± cho pet Äƒn Ä‘á»“ theo mÃ u (menu `Pet Äƒn`).
- `HsoOverlay.java` â€” ESP path + Ä‘iá»ƒm farm + mÅ©i tÃªn/khung tá»›i báº£ng khu.
- `HsoMenu.java` â€” 6 má»¥c menu + tá»± má»Ÿ láº¡i.
- `HsoReconnect.java` â€” tá»± Ä‘Äƒng nháº­p láº¡i khi máº¥t káº¿t ná»‘i (12s/láº§n).
- `HsoLog.java` â€” log `[HSO]`, xem trong game.

11. **Goback khÃ´ng káº¹t map rá»™ng** (má»›i nháº¥t, sau pet):
   - `HsoAdapter.moveTo` khÃ´ng cÃ²n chá»‰ gá»i A* 1 láº§n tá»›i cá»­a xa.
   - Thá»© tá»±: A* full (`PATH_MAX_LEN=126`) â†’ náº¿u fail thÃ¬ chia Ä‘oáº¡n
     `PATH_STEP_PX=8*24` (thá»­ 100/75/50/33/25% vÃ  cÃ¡c gÃ³c Â±0.55/Â±1.0 rad)
     â†’ náº¿u váº«n fail thÃ¬ **BFS fallback** trÃªn toÃ n bá»™ collision `er.u.E`
     (4 hÆ°á»›ng, cáº¯t path 100 bÆ°á»›c, cho phÃ©p bÆ°á»›c cuá»‘i vÃ o Ã´ cá»­a).
   - NhÃ¢n váº­t Ä‘i tá»«ng Ä‘oáº¡n; háº¿t Ä‘oáº¡n mod gá»i láº¡i `moveTo`, nÃªn map rá»™ng
     khÃ´ng cÃ²n Ä‘á»©ng yÃªn. Log: `moveTo chunk ...` / `moveTo BFS ...`.

## 5. Tráº¡ng thÃ¡i & viá»‡c cáº§n test

**ÄÃ£ hoáº¡t Ä‘á»™ng (user xÃ¡c nháº­n):** goback vá» map, tÃ¬m báº£ng khu, Ä‘á»•i khu.
**Má»›i thÃªm, CHÆ¯A Ä‘Æ°á»£c user test:**
- Tá»± Ä‘Ã¡nh + dÃ¹ng toÃ n bá»™ skill (`HsoCombat`) â€” cáº§n test: cÃ³ ra skill khÃ´ng, cÃ³ bá»‹ Ä‘Ã¡nh
  lÃºc Ä‘ang Ä‘i khÃ´ng (Ä‘Ã£ cháº·n `s.moving`), cÃ³ káº¹t khi khÃ´ng cÃ³ target khÃ´ng.
- Menu tá»± má»Ÿ láº¡i sau Ok â€” cáº§n test xem cÃ³ bá»‹ double-input (Ok vá»«a Ä‘Ã³ng vá»«a kÃ­ch menu) khÃ´ng.
  Náº¿u bá»‹, tÄƒng delay `reopenAt = now + 400L` trong `HsoMenu.tick`.
- Pet Äƒn theo mÃ u (`HsoFeed`) â€” Ä‘Ã£ sá»­a:
  - chá»‰ Äƒn **trang bá»‹** `ax.u == 3`, `ax.ab < 12`; bá» má» Ä‘ay `ab == 14`;
  - chá»‰ Äƒn Ä‘á»“ `ax.p <= 5`; bá» Ä‘á»“ khoÃ¡ `ax.K`;
  - tÃ¬m pet thÃªm `ax.ah` (pet Ä‘ang dÃ¹ng, src=1);
  - lá»‡nh cmd 45 `gr.a().a(pet.V,item.V,item.u,src)`.
  Cáº§n test: cÃ³ tÃ¬m Ä‘Æ°á»£c pet khÃ´ng, cÃ³ cho Äƒn khÃ´ng, mÃ u `ax.U` cÃ³ Ä‘Ãºng
  xanh/vÃ ng/tÃ­m/cam khÃ´ng, cÃ³ Äƒn nháº§m Ä‘á»“ khÃ´ng. Log `pet an: cho an ...` /
  `pet an: khong co trang bi phu hop ... items=[u=..,mau=..,U=..,p=..,ab=..,K=..]"tÃªn"`.
  Náº¿u khÃ´ng Äƒn, gá»­i log dÃ²ng nÃ y Ä‘á»ƒ kiá»ƒm `u`/`U`/`p`/`ab` thá»±c táº¿.

## 6. Backup, release & khÃ´i phá»¥c

- File phÃ¡t hÃ nh duy nháº¥t Ä‘á»ƒ chuyá»ƒn mÃ¡y: `release\KnightOnline_v404.jar`
  (build tá»± copy tá»« jar gá»‘c; chá»‰ cáº§n file nÃ y, khÃ´ng cáº§n thÆ° má»¥c nÃ o khÃ¡c).
- Snapshot má»›i nháº¥t: `backup\snapshot_20261205_044435\`
  (gá»“m `mod\`, `tools_src\`, `tools_stub\`, `build.ps1`, `NOTES.md`, `AI_HANDOFF.md`,
  `README.md`, `KnightOnline_v404.jar`, `release\KnightOnline_v404.jar`).
- Muá»‘n back: copy `backup\snapshot_...\mod\*.java` Ä‘Ã¨ `src\mod\`, rá»“i build láº¡i.
- NÃªn táº¡o snapshot má»›i trÆ°á»›c má»—i thay Ä‘á»•i lá»›n.
- README: `README.md` (hÆ°á»›ng dáº«n chá»‰ chuyá»ƒn file release).

## 7. CÃ¡ch xem log / debug

- Log ra console emulator, tiá»n tá»‘ `HSO`; xem trong game á»Ÿ menu `Xem log HSO`.
- DÃ²ng há»¯u Ã­ch: `GOBACK: tu luu diem...`, `START (goback) spot=...`, `doi khu...`/`da doi khu xong`,
  `observe <STATE>`, `GO_SPOT: khong tim duoc duong`, `chua thay bang khu. objects map ...`.
- Náº¿u mod khÃ´ng Ä‘á»•i khu: gá»­i dÃ²ng `objects map X: [cq=..]"<tÃªn>"(x,y)` Ä‘á»ƒ biáº¿t tÃªn/cq biá»ƒn "khu".

## 8. Ghi chÃº ká»¹ thuáº­t dá»… sai

- File nguá»“n `src\decompiled\*.java` lÃ  **game Ä‘Ã£ patch** (Ä‘á»c tham kháº£o, KHÃ”NG compile láº¡i).
- Compile `-source 1.4`: khÃ´ng dÃ¹ng generic/enhanced-for; Ã©p kiá»ƒu byte thá»§ cÃ´ng khi cáº§n.
- Chuá»—i trong code mod nÃªn Ä‘á»ƒ ASCII (trÃ¡nh lá»—i encoding khi javac máº·c Ä‘á»‹nh); muá»‘n tiáº¿ng Viá»‡t
  dÃ¹ng cÃ¡c háº±ng `fr.*` cá»§a game.
- `HsoMenu.add` Ä‘Æ°á»£c gá»i tá»« cáº£ `cy.q()` vÃ  `cy.i()`; chá»‰ `cy.q()` thá»±c sá»± nháº­n item.
- Äá»•i tab skill (`cm.d`) pháº£i nhá»› khÃ´i phá»¥c láº¡i nhÆ° cÅ© (Ä‘Ã£ lÃ m trong `HsoCombat.castNext`).

