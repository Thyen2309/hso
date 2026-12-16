# Plan: general map-navigation self-healing + return-to-spot after death

Source: Claude (web chat), same thread as "HSO mod map routing for daily quest".
Executed by OpenCode. Reconciled against the repo before implementing.

## Goal
Every navigation request (GoMap AND return-to-spot) either arrives, or runs a bounded,
logged exploration that learns the missing edges. After death, the mod re-arms itself and
walks from the revive map back to `spot.mapId`.

## Diagnosis (problem 2)
Log shows `started=false ... spot=38 ...` at the DEAD line, then `observe GO_MAP` with no
movement. Two independent bugs:
- A. nothing re-arms the bot after revive (started cleared / observe-only mode);
- B. even when armed, `nextHop(8 -> 38) == -1` just stands (no exploration).

## Steps

### 1. `src/mod/HsoMapGraph.java` — frontier for general navigation
- Add `static boolean[] COMPLETE = new boolean[92]`; set `COMPLETE[map]=complete` in
  `harvest(map,targets,n,complete)`. On RMS load, treat loaded maps as COMPLETE (format unchanged).
- Add `static int pickFrontier(int from, int dst, boolean[] tried)`:
  BFS from `from` over proven edges (`SEEN[a] && REAL[a][b]`, plus `BOAT`), skip `BAD`.
  Candidate `m`: `!tried[m] && valid(m) && name(m)!=null && (!SEEN[m] || !COMPLETE[m])`.
  (Do NOT require `isHuntingMap` — gateways can be villages/ports.)
  Order by BFS distance, tie-break `abs(m-dst)`. Return -1 if none.
- Add `static String describe(int cur, int dst, boolean[] tried)` ->
  `seen=<n> frontier=[a,b,c(max12)] tried=[..]`.
- Add `static void dump()`: one line per SEEN-or-edged map
  `HSO graph dump: m=37(Rung cao nguyen) seen=1 complete=1 real=[21(x,y),..] guess=[..] bad=[..] fail=[..]`
  then `HSO graph dump: end seen=<n> real_edges=<k> guess_edges=<g> bad=<b>`.
  ASCII only (char < 128 ? char : '?').

### 2. New `src/mod/HsoNav.java` — bounded exploration episode (static state machine)
Constants: `MAX_HOPS=25`, `HOP_MS=40000`, `TOTAL_MS=480000`, `COOLDOWN_MS=300000`,
`MAX_ROUNDS=3`, `ENTER_WAIT_MS=4000`.
Fields: `dst=-1, hops, round, fMap=-1; long t0, hopT0, coolUntil; boolean active; boolean[] tried`.
Return codes: `R_NONE=0`, `R_MOVING=1`, `R_WAIT=2`, `R_EXHAUSTED=3`.
`static int step(int cur, int dst, long now, long enterMs)`:
- `dst != this.dst` -> `reset(dst)`.
- `nextHop(cur,dst) >= 0` -> if active log `HSO nav: explore resolved ...`; return `R_NONE`.
- `now < coolUntil` -> `R_EXHAUSTED`.
- `!isSeen(cur) && now-enterMs < ENTER_WAIT_MS` -> `R_WAIT`.
- `!active` -> start episode, log `HSO nav: explore start dst=... cur=... <describe>`.
- drop `fMap` when: `cur==fMap` (log arrived), `isSeen(fMap)&&COMPLETE[fMap]`,
  `now-hopT0>HOP_MS` (log hop timeout), or `nextHop(cur,fMap)<0`. Mark `tried[fMap]`.
- if `fMap<0`: budget check (`hops>=MAX_HOPS` / `now-t0>TOTAL_MS`) -> `exhaust(...)`;
  else `fMap=pickFrontier(cur,dst,tried)`; if -1 -> `exhaust("frontier")`;
  else `hops++; hopT0=now;` log `HSO nav: explore hop <n>/25 -> <F>(<name>)`; return `R_MOVING`.
- `exhaust(reason)`: log `HSO nav: explore exhausted ...`, call `HsoMapGraph.dump()` once,
  `active=false; coolUntil=now+COOLDOWN_MS; ++round`; if `round>=MAX_ROUNDS` log
  `HSO nav: giving up dst=...` and keep returning `R_EXHAUSTED`. Reset `tried` on cooldown expiry.
- `static void reset(int newDst)` also called on user start/stop and on arrival.

### 3. `src/mod/HsoAutoFarm.java` — wire into `doGoTo`
Keep the existing `cur==0 && portals>0` "walk to nearest portal to learn" first. Then:
```
int hop = nextHop(cur, target);
int dest = target;
if (hop < 0 && cur != 0 && !questOwnsNav()) {
    int r = HsoNav.step(cur, target, now, mapEnterMs);
    if (r == HsoNav.R_MOVING) { dest = HsoNav.fMap; hop = nextHop(cur, dest); }
    else if (r == HsoNav.R_WAIT) return;
    else { logNoRoute(cur, target, now); return; }
}
```
- `mapEnterMs`: timestamp of last map-entry (add if missing, near `harvestedMap`).
- `questOwnsNav()`: `HsoQuest.isWorking()` (phase == PHASE_WORK). Keep quest behaviour.
- The rest of `doGoTo` (portal lookup, `learn`, `markBad`) must use `hop` (next map), not `target`.
- Replace `GO_MAP: khong co duong` with rate-limited `logNoRoute` (once/5s per cur->target).

### 4. Return-to-spot uses the same path
`HsoBrain.decide()` already returns GO_MAP when `mapId != spot.mapId` -> `doGoTo(spot.mapId)`.
Confirm no other `nextHop(` caller; GO_SPOT unchanged.

### 5. Death / revive (`handleDeath` + tick)
- Add `static boolean userStopped` (true only in explicit user stop; false on start).
  Audit every `started=false` (lines 94/108/551/788) so system stops don't clear user intent.
- Add `resumeAfterDeath`, `resumeSince`.
- In `handleDeath`, when dead && `spot != null`, set `resumeAfterDeath=true; resumeSince=now;`
  log `HSO goback: resume pending deaths=<n> spot=<m>(<x>,<y>)`.
- In tick after `da hoi sinh` (not dead, map>0): consume -> `started=true; gobackActive=true;
  HsoNav.reset(spot.mapId);` log `goback: resume armed cur=<c> spot=<m>`.
  Timeout > 60s -> drop flag.
- On arrival at spot: `gobackActive=false; HsoNav.reset(-1);` log `HSO goback: arrived map=<m>`.
- If nav gives up (`R_EXHAUSTED` after MAX_ROUNDS): log `HSO goback: cannot reach spot ...`,
  `gobackActive=false`.
- Optional death-loop guard: >=5 deaths / 10 min -> don't arm.

### 6. `HsoBrain.decide()` guard
Return WAIT when `mapId <= 0` or loading, to avoid spurious GO_MAP/markBad during revive.

### 7. `HsoMapGraph.dump()` on demand
Auto: on each `exhaust(...)` and on `goback: cannot reach spot`. Manual: menu item
"Dump do thi" in the HSO menu -> `HsoMapGraph.dump()` + log `HSO graph dump: requested`.

### 8. Verify in HERO (behavioural)
- Build with `build.ps1` (no `-source 1.4` errors; HsoMaxStat still separate UTF-8).
- Scenario A: clear `hso_graph2`, set a far spot, GoMap -> expect `HSO nav: explore start/hop/arrived/resolved`.
- Scenario B: spot on map 38, die -> expect `DEAD ...`, `goback: resume pending`, `da hoi sinh`,
  `goback: resume armed`, movement, `goback: arrived map=38`. User stop then die -> no resume.
- Regression: one daily-quest cycle (Zulu on map 35) unchanged.

## Risks
- `started` semantics: distinguish user stop vs system stop (audit all writes).
- Missing link may be an NPC/boat the graph doesn't model -> explorer exhausts (logged).
- Quest RETURN/ACCEPT left without the general fallback (behaviour-preserving choice).
- Dangerous high-level maps in frontier (death loop) -> mitigated by death-loop guard.

## Done when
- Build ok under `-source 1.4 -target 1.4`.
- Scenario A shows explore start/hop/arrived/resolved (or exhausted + dump), never "stand forever".
- Scenario B shows `goback: resume armed` -> movement -> `goback: arrived`.
- No nav loop >25 hops / 8 min / 3 rounds without arriving or logging.
- Quest flows unchanged.
