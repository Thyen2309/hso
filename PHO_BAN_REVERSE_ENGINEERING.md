# DAO HSO tool: Auto Phó Bản (reverse engineering)

Input JAR: `D:\chatf\DAO_HSO_COMPAT_x1_standalone.jar`  
Decompiled with CFR 0.152. The JAR is a full game build with obfuscated runtime classes; tool classes were decompiled separately.

## Identify the feature

The main menu item is `AUTO PHO BAN`, action group `1`, action id `34` in `a.AMenu.open()`. It opens `AMenu.menuPhoBan()` and is handled by `AMenu.selectMenuPhoBan()`.

This feature is the **Ngã Tư Tử Thần** dungeon, implemented in `a.aS`. It is separate from `a.MECUNG`, which routes through maze maps 105–115 and looks for map 108.

## Three entry modes

The submenu has three mutually exclusive toggles:

| Option | State fields | Entry confirmation |
|---|---|---|
| Free turn + Horae | `aS.isFree`, `aS.isPhoBan` | confirm when dialog text ends `Ngã Tư Tử Thần một mình?` |
| Gem entry | `aS.isNgoc`, `aS.isPhoBan` | confirm when dialog text ends `Phí: 5 ngọc` |
| Free + Horae + gem | `aS.isFreeNgoc`, `aS.isPhoBan` | confirm either of the above prompts |

`AMenu.selectMenuPhoBan()` toggles the selected mode and clears the other two. All three set `isPhoBan` equal to the selected mode.

## NPC/dialog confirmation

`AUTO.GetTabChoose(String)` is invoked by `cT.a(String, mVector)` when the game opens a text-choice dialog. It checks the ending of the dialog text, then calls:

```java
cE.gI().dialog_Server((short)0, (byte)5, (byte)1);
```

That writes packet command `-32`, followed by dialog id, dialog type and selected index. The tool selects index `1` for the supported entry prompts.

For Free mode, if the game instead presents `Phí: 5 ngọc`, the code turns Free mode and `isPhoBan` off and displays an exhausted-free-entry/ticket warning. The check is specific to `isFree`; the combined Free+gem mode keeps the generic confirmation behavior.

## Navigation to the commander / instance entrance

`aS.update()` calls `timPhochihuy()` every 30 game ticks while the feature is enabled and a mode is selected. The supported outdoor maps are `1, 33, 34, 67, 69, 93`; map `48` is treated as the instance.

On supported outdoor maps it walks to a hard-coded coordinate, tolerance 50 pixels:

| Map | Coordinate | Extra command |
|---:|---:|---|
| 1 | (615, 528) | `cE.gI().b((short)-37, (byte)0, (byte)0)` |
| 33 | (0, 608) | — |
| 34 | (584, 456) | command `-37,0,0` |
| 67 | (0, 312) | — |
| 69 | (396, 306) | command `-37,0,0` |
| 93 | (554, 528) | command `-37,0,0` |

The command overload sends packet `-30` with NPC id `-37`, menu id `0`, index `0`. The class calls this after reaching the listed coordinates; the reverse-engineered code alone does not prove the server-side meaning of that menu index.

On any other map outside the allowed list and map 48, it displays a warning that the commander NPC was not found, waits five seconds, then uses item `142` (the message identifies it as a return-to-village scroll). It repeats the search cycle.

## Combat while inside

On map `48`, `aS.update()` displays an entered-instance notice once, then calls `targetPhoBan()` every 30 ticks. That method:

1. Enables `ManagerAttack.isAutoFirePro` and ordinary-monster targeting; disables multi-target and single-target modes.
2. Finds the object named `Thiên thạch` once and stores its coordinates as the reference point.
3. Picks the nearest live object satisfying `cu == 1` and `cF != 4`, measured from the meteorite coordinates.
4. If the player is more than 150 pixels from that target, calls `MapNe.goTo(target.x, target.y, 200)` and displays the target name.

This class does not show a clear boss-complete/instance-exit condition or reset the saved meteorite coordinates after a run. Combat state is not explicitly disabled by `aS.update()` on leaving map 48; the menu toggle or other combat logic may be responsible.

## Integration notes for HSO

- Treat it as a separate state machine: entry mode → commander route → confirmation dialog → map 48 combat.
- Port the map/objective logic only after confirming the corresponding HSO class fields and packet wrapper; DAO class names and packet ids are not automatically compatible with the current mod’s game build.
- The three entry options are account/resource policies, not three different combat algorithms.
- `aS.isPhoBan` is also shown in the overlay (`a.Da`), so the visible “Auto Phó Bản: Bật/Tắt” reflects the same flag.

## HSO port status (2026-12-07)

Implementation is in `src/mod/HsoDungeon.java`; menu wiring is in `HsoMenu`, main tick in
`HsoAutoFarm`, and instance target restriction in `HsoCombat`. The current HSO build uses
native NPC objects/dialog actions and its own packet wrapper. The three entry modes and the
map 48 target-around-meteor behavior have been carried over. Unsupported maps wait safely;
item 142 is deliberately not auto-used. `build.ps1` and `tools/verify-midlet.ps1` pass, but
the HSO/HERO game flow is not yet verified in a live session. See README's Auto Phó Bản section
for the exact remaining in-game checks.
