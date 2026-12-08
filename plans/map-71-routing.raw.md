Claude responded: Planning brief: HSO daily-quest routing to map 71
Outlining exploration fallback and budget limits

Outlining exploration fallback and budget limits
Planning brief: HSO daily-quest routing to map 71

I haven’t seen the repo, only your description. Where I name a symbol I’m not sure of, I say “grep for X”.

Goal

Make daily collect-quest routing self-correcting. The bot reads the real portal list of each map it enters, drops wrong guessed edges, and explores in a bounded way until it finds the real entrance to map 71.

Approach (why this one)

The root problem is that LINK is a static guess, and markBad only deletes edges in memory without learning real ones. The game already exposes the true portal list of the current map (your log prints [0]=Đồi Cát (21) [1]=Con Đường hiểm trở (38)). So:

Treat the portal list of a visited map as authoritative (harvest it).
Route optimistically over guesses, then correct them on arrival. This is exploration with a bounded number of steps, because each visited map becomes final.
Only when no path exists even with guesses, run a frontier explorer over real edges.

This is data-driven, has no per-server hardcoding, and fixes 37-68 and 19-67 without editing the table.

Steps
1. src/mod/HsoMapGraph.java: authoritative real-edge layer
Add fields:
static boolean[] SEEN = new boolean[92] (map’s portal list harvested).
static boolean[][] REAL = new boolean[92][92] (directed, from harvest or learn).
static int[][] FAIL = new int[92][92] (walk-failure counter, separate from BAD).
Add static void harvest(int map, int[] targets, int n):
Set SEEN[map]=true, clear REAL[map][*], then set REAL[map][t]=true for each t in the list.
For every t where LINK[map][t] was a guess and is not in the list, set LINK[map][t]=false and log HSO graph: drop guess <map>-<t>.
Log HSO graph: harvest <map> -> [a,b,..].
Persist (step 2).
Skip target ids ≥ 92 or with name(id)==null, and log them as graph: unknown target <id>.
Change the edge-usable test used by nextHop/bfsOrder: usable(a,b) = (SEEN[a] ? REAL[a][b] : LINK[a][b]) && BAD[a][b]==0.
Do not auto-add the reverse edge as real. If b is unseen, the existing undirected guess in LINK covers it until b is harvested.
Replace BFS in nextHop with Dijkstra-lite.
92 nodes means an O(V²) array version is fine and has no generics. Cost is 1 for a real edge (SEEN[a] && REAL[a][b]) and 3 for a guess.
This prefers proven routes but still allows guessed ones.
Add static boolean isSeen(int id) and static int[] frontier(int from).
frontier is BFS over REAL edges only, returning unseen target maps ordered by distance. It ignores LINK guesses and isHuntingMap.
learn(...) must also set REAL[from][to]=true.
Change markBad(a,b):
If SEEN[a] and REAL[a][b], don’t mark it bad. Increment FAIL[a][b] and mark bad only after 3 failures (the portal exists, so the walk is what failed).
If SEEN[a] and !REAL[a][b], it’s already excluded, so do nothing.
If !SEEN[a], keep the current behaviour (mark bad).
Verify: compile only at this stage. The unit-like check is step 7.
2. src/mod/HsoMapGraph.java: persistence
Add a new RMS store, hso_graph2 (don’t touch the format of hso_graph, to avoid migration bugs). It holds one record per seen map: [mapId byte][n byte][targets bytes...].
Load on class init and rebuild SEEN/REAL/LINK-drop from it. Wrap everything in try/catch and ignore corrupt records.
Add static void resetLearned() (clears the store and arrays), callable from a debug path or a one-off call. This is needed to test from a clean state.
Verify: restart HERO and confirm the log shows graph: loaded N seen maps.
3. src/mod/HsoAutoFarm.java: harvest hook
Grep for the code that logs khong co cong sang map and for how it reads the current map’s portal array. Reuse that accessor to build int[] targets (portal → map id, resolved via HsoMapGraph.idByName(portalName) or the portal’s own target field if it has one).
Call HsoMapGraph.harvest(curMap, targets, n) once per map entry. The condition is: map id changed or map reloaded, and the portal array is non-null and non-empty. If the array isn’t ready on the first tick, retry for up to about 3 seconds, then give up and log graph: harvest timeout <map>.
In the GO_MAP failure path, replace the unconditional markBad with the new policy (step 1). Also distinguish “no portal for the next hop” (a real edge error, which harvest now makes impossible for seen maps) from “walk blocked / didn’t transition”.
Verify: log shows HSO graph: harvest 37 -> [21,38] and HSO graph: drop guess 37-68.
4. src/mod/HsoMapGraph.java: static block cleanup (data hygiene only)
Delete add(68,37) and any 37-19 guess; 37’s true portals are 21 and 38. Leave 19-67 but add a // UNVERIFIED guess; harvest overrides when map 19 is visited comment. If it’s wrong, harvest of 19 removes it at runtime.
Add a comment above the static block saying edges are guesses and the runtime layer is authoritative.
Verify: build.ps1 is OK, and the cluster is now reachable only via whatever real entrance is found.
5. Explorer fallback (new small logic in HsoQuest.java, using HsoMapGraph.frontier)
Fields: int exploreHops, long exploreStart, int exploreTarget, boolean exploreExhausted.
In WORK, quest.m==0:
t = targetMap(quest).
If cur==t, go to step 6 (in-map hunt).
hop = HsoMapGraph.nextHop(cur,t).
If hop >= 0, call questRouteToMap(t) as today. The optimistic route plus harvest self-corrects. Each arrival changes the graph, and the next tick re-plans.
If hop < 0 (no path even with guesses), run the explorer. Pick f = frontier(cur)[0] (nearest unseen map via real edges) and route to it with questRouteToMap(f). Increment exploreHops when a new map is entered.
Bounds: at most 30 explore hops and 10 minutes total (exploreStart). On exceeding either, set exploreExhausted=true and log HSO quest: explore exhausted, target <t> unreachable; seen=<count>. Stop roaming and keep the current behaviour only as a last resort, with a 5-minute cooldown before retrying so it doesn’t spin.
Never roam via roamPick(0,...) while a frontier exists.
Reset explore counters when the quest changes, when it is turned in, or when the target is reached.
Verify: log shows HSO quest: explore -> <map> lines, then HSO graph: harvest <map> for each.
6. In-map hunt for collect quests (HsoQuest.java)
When cur == targetMap(quest) and quest.m==0, hunt monsters that match the creature name in the quest text (“Chuột xanh”). Check whether the existing m==1 hunt routine can accept a name-match instead of template ids; if not, add a small monsterNameFromText(quest) using the same nameMatches approach as targetMap.
If the code already hunts for m==0, leave it alone.
Verify: obj=19:x/50 increases in the log.
7. Debug/diagnostic (cheap, high value)
When harvesting, also log NPC ids and names on that map once (HSO graph: npcs <map> ...) if an NPC accessor is easy to find. This helps if the cluster entrance is a ferry or teleport NPC, not a portal (see risks).
Verify procedure: powershell -ExecutionPolicy Bypass -File D:\hso\build.ps1. Then in HERO, clear hso_graph2 (use resetLearned or delete the RMS file), start the daily quest, and watch %TEMP%\hso_run.log for HSO.
Risks / open questions
Entrance may not be a portal. “Thành phố cảng” (67) and “Vịnh Caribe” (73) suggest the cluster may be entered by boat or NPC teleport. If harvest across all reachable maps never finds a portal into 63..73, the explorer will exhaust and log it. The NPC dump in step 7 is how you’d find the real mechanism. That would be a separate change (an NPC-travel edge type).
Portal gating (level or quest requirements). A real portal may exist but refuse entry. I assume the game gives a failure message or no map change. Treat that as FAIL and don’t mark it bad until 3 failures.
Portal target resolution. I don’t know whether the portal object carries the target map id or only a name. If only a name, idByName may be ambiguous; log unresolved names.
Directed edges vs undirected guesses. A real portal list is directed, and the reverse edge may not exist in reality. Harvest of the other end fixes it once that map is visited.
Dangerous or instance maps (dungeons, PvP) among frontier candidates. If isHuntingMap or name can identify them, skip them in frontier; otherwise accept the risk and cap hops.
RMS schema change could corrupt on partial writes; the separate hso_graph2 store plus try/catch contains this.
Done when
build.ps1 completes with no errors under -source 1.4, and HsoMaxStat.java is still compiled separately with UTF-8.
On a clean hso_graph2, the log shows graph: harvest 37 -> [21,38] and graph: drop guess 37-68 (or equivalent for whichever map is visited first), with no ERROR GO_MAP: map 37 khong co cong sang map 68.
Either the bot enters map 71 (cur=71 appears in the log) and obj=19: increases above 0/50, or the log shows explore exhausted, target 71 unreachable with a count of seen maps and the harvested portal lists, which is enough to identify the missing entrance.
No infinite roaming. There is never more than 30 explore hops or 10 minutes without either progress or the exhausted log.
Guild quest flow and daily accept/turn-in with Zulu on map 35 still work unchanged, with no change in behaviour or log lines for m==1 kill quests.

Create a doc





1 minute ago