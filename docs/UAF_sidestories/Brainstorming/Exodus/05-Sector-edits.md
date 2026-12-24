# Sector edits for a new game

An organized version of your [Sector_Edits.md](Sector_Edits.md), which stays as you wrote it. Your points are marked **[You]**. My suggestions are marked **[Suggestion]**; take or drop them freely. Lore references point to the [timeline](01-Exodus-timeline.md).

**Goal:** when a new game starts, the Sector should already show the UAF's history. The player should find where the Aurorans came in, why they skipped every habitable world, and the wreckage they left behind on the way to Aoi.

```mermaid
flowchart LR
  R["1 · Rift system<br/>(northern rim)"] -->|"clockwise along the Abyss border"| T["3 · Trail of the Long March<br/>(derelicts, crates, cryo-ships)"]
  T --- N["2 · Remnant Nexuses<br/>on every habitable fringe world"]
  T --> L["Limen Abyssi"]
  L -->|"4 · clear lane"| C["Caeli"]
  C -->|"4 · clear lane"| A["Aoi"]
```

## What the mod built

*UAF Sidestories 0.7.0, 2026-12-24. The plan and your answers below are unchanged.*

| Section | In the game |
|---|---|
| 1 · Rift system | **Columba** (placeholder name), on the north-eastern rim: the Rift, the Automata fleet "Rift Watch" (back 90 days after it is destroyed), the Black Site Ruins in heavy picked-over debris, the Crossing Memorial, and a warning buoy in hyperspace |
| 1 · Hidden market | **Changed:** there is no market. The ruins are an abandoned station where a few Observers live and talk to you |
| 1 · AER-1A mission | "Echoes at the Edge", see [Quests](Quests/README.md) |
| 2 · Nexuses | Every rim system along the march with a habitable food world, no faction market and no Remnant station: 60 % intact, 40 % damaged. Rim systems without farmland can get one over any habitable world |
| 2 · Rim distance | **Changed:** measured from the outermost systems, because the generator leaves about 10,000 empty units before the Abyss, so "within 5,000 units" matched almost nothing |
| 2 · Buoys and battle sites | Some Nexus systems have a navigation buoy with a short log, some a UAF and Remnant wreck site by a jump point or asteroid field |
| 3 · The trail | Wrecks in gravity wells and in hyperspace, crates, sealed ships, mining outposts, denser toward the southern rim |
| 3 · Logs | 13 short march logs in order along the route, collected in the "Long March" intel. The lost scout is **Kite-3** |
| 3 · Sealed ships | Vanilla sleeper-pod salvage. Pirate-commissioned captains and anyone who saturation-bombed a world can take organs instead |
| 3 · Survivors | Forty people on one Nexus world, see [Quests](Quests/README.md) |
| 4 · Clear lanes | One narrow lane through added cloud banks, Limen Abyssi to Caeli to Aoi |

**Colony sizes:** a new game sets every UAF market to size 4 and New Aurora to size 5, and they can't grow past that.

**Finding it all when testing:** `ss_exodus_sites` puts every site in the Fleet log, `ss_exodus_list` prints them with coordinates, `ss_where` shows where you are on the march.

---

## 1. The Rift system (where the UAF arrived)

**Where:** on the northern rim, beside the Abyss. In the timeline (step 18) the fleet left the Abyss heading south, turned back north, then went clockwise: east along the northern rim, south down the eastern rim, west along the southern rim. Since the march covers only "a bit of the northern rim eastward" before turning south, the rift should sit on the northern rim toward the north-east, which also matches your first draft in Exodus.md ("the abyss in the north east").

| Content | Source | Notes |
|---|---|---|
| **The rift.** Once as large as on the Auroran side, now partly collapsed by the UAF fleets' drives (timeline step 15). Small and fragile; another UAF passage could close it for good. | [You], Q3, issue #21 | Custom entity. Interacting shows the opening and explains why it can't be used. |
| **Automata guard fleet.** Neuko-only, `uaf_automata` faction, stationed at the rift. It monitors the rift and protects it from collapsing further. | [You], Q3, issue #21 | Stationary patrol. Hostile to anyone who attacks the rift area; otherwise it hails politely and warns visitors off. |
| **Ruins of the Tri-Tachyon black site.** The research station that watched the rift and was destroyed in the first battle (timeline step 12). | [You] | Contains a **hidden market run by Observer-type Neukos**. |
| **Debris of the UAF vs TT battle.** Already salvaged. | [You] | Debris fields marked as already scavenged, so there is little left to loot. |
| **AER-1A mission.** Unlocks when the player's relationship with AER-1A is good enough: investigate the rift and its surroundings. The Observer Neukos report that the **Shrouded Dwellers** are reacting to the rift. | [You] | Mission hook. |

**[Suggestion] More for the Rift system**
- **What the hidden market trades.** The Observer Neukos buy AI cores (AER-1A "saving" them, Q13) and sell salvaged TT research data. It should only appear after the player knows the station is there.
- **Tri-Tachyon research logs.** One salvage event in the black-site ruins with half-erased TT logs: "the anomaly predates our arrival", "origin unknown". This supports Q4: UAF command knows TT didn't open the rift. It must never point at AER-1A (Q11).
- **A Crossing memorial.** A small beacon or plaque left by Queen Yuki's fleet: "Here the Dove's Wings carried us through." This uses the "Queen's Crossing Speech" wording from the mod.
- **Hyperspace warning beacon.** An Automata buoy outside the system, like the vanilla Remnant warning beacons: "Restricted. Auroran Federation. Turn back."
- **Time dilation hint.** Q3 says time passes faster on the Old Aurora side. The Observers could mention that messages through the rift arrive "older than they should be". A seed for later stories.

---

## 2. Why the UAF skipped every habitable world

**[You]** Add a **Remnant Nexus** to every system with a habitable world able to produce food, along the route of the Long March.

**[You] Selection rule:** start at the Rift system. Follow the rim clockwise along the march route, and check every system within **5,000 units of the Abyss border**.

**[Suggestion] Rules to keep it safe and believable**
- **Skip systems that already have markets** (core worlds, faction colonies, other mods' systems). The UAF would have found inhabited worlds there instead.  --> add a check if the system already has a not hidden market belonging to a faction.
- **Skip systems that already have a Remnant or other mod theme**, so other mods don't get broken or doubled up. --> check for already existing Remnant nexus, but dont bother about other mods since there are to many to account for.
- **Mix intact and damaged Nexuses.** Damaged ones are where the UAF won a fight but still couldn't stay. Intact ones are where they fled. --> Mixing intact and damaged Nexuses is fine, but the UAF at that point would not be capable or willing to fight a Remnant nexus. So instead add some notes with worries of the UAF of what the scale of the war it must have been for those powerful station to be damaged.
- **Let the evidence show.** Near some Nexuses, place a UAF wreck or two and a Remnant wreck, so the player sees the fight happened (this also covers part of section 3). --> it doesnt have to be besides a Nexus, it can also be besides a jump point or asteroid field
- **"Unsuitable" survey buoys.** In some systems, an Auroran navigation buoy with a short log: "Habitable. Hostile automated defences. Lost two scouts. Continuing." These tell the story without any quest.--> Good idea.
- **Watch the balance.** This puts many more Remnants on the rim. Consider a cap, or a setting in `modSettings`, for players who want fewer. --> Not needed. 
- **Random sectors.** If the sector isn't the standard map (Nexerelin random sector, etc.), skip the edit or trace the rim from wherever the rift was placed.  --> Not needed since the UAF mod already crashes the game if the player tries to use the Random Sector option.

---

## 3. Remains along the trail

**[You]** Along the whole route, the UAF's hardship should be visible:

| Remains | How it might look in game |
|---|---|
| Ships damaged and swept away by hyperspace, now drifting | Derelict ships in hyperspace near the route |
| Ships with damaged engines, pulled into a gravity well | Derelicts in close orbit around stars and planets |
| Ships that ran out of fuel and were pulled into a gravity well. The main fleet couldn't rescue them, so they searched the system for resources or gave up. | Derelicts in system, sometimes with a small salvage event telling which choice they made |
| Remains of fights with Remnants | Debris fields with UAF and Remnant wrecks (see section 2) |
| Auroran Crates and other abandoned loot | The UAF mod's existing `uaf_crate` entity, plus caches |
| Cryo-sleeper ships, and cryopods in debris fields | New derelict entity plus debris fields |
| A few ships drifting at the edge of the Abyss | Derelicts in hyperspace right at the Abyss border |
| **Survivors** from a cryo-sleeper ship that crash-landed on a habitable planet guarded by a Remnant Nexus, hiding from the Remnants in orbit | Planet-side interaction, rescue mission |

**[Suggestion] More for the trail**
- **Abandoned resource outposts.** Your first lines in Exodus.md mention "a few abandoned outposts for resource gathering, maybe even survivors in the ruins", but this list doesn't include them yet. Small derelict mining stations on asteroids or moons, stripped and empty. --> Yes, good idea.
- **Logbooks.** Some derelicts carry a short log entry from the march. Spread along the route, they tell the story in order: the first storm, the first Remnant, the first cryo-ark lost, the Queen refusing to wait any longer for a missing scout (Q10). --> Yes, but but the logs should be partially damaged and not long, else it becomes too much text and the player wont read them.
- **The scout that never came back.** A single scout frigate deep in a system off the route, its log ending mid-report. A small payoff for Q10. --> The log diesnt have to end mid report. It can end with a statement that the scout pushed too deep and cant return to the main fleet. Hoping that his failure tp return will provide the main fleet with the information they need and that they dont waste time and resources waiting for him.
- **More debris toward the end.** Sparse near the rift, denser on the southern rim, where the fleet was most worn down. --> Yes, sounds good.
- **Cryo-ark salvage choices.** Opening a cryo-ark could raise the organ-ban theme (S15): some pods are intact, some failed, some were already opened by fleet medics. Rescue the intact pods and return them to the UAF for rep, or sell them to a buyer who asks no questions (UAF rep loss if found out). -->  UAF technology isnt remotely good enough to make as long lasting cryo-pods like the domain did, so the salvage would use the base game option of salvage with crew in cryopods from ship wrecks, just with some UAF flavor added to the text. Only a player who satbombed a world or is commissioned by the pirates gets the choice to salvage the organs instead of the crew in the case the crew could be salvaged.
- **Survivor colony as a mission.** The crash survivors could be a full mission: draw the Remnants off or destroy the Nexus, then evacuate the survivors to Aoi. Reward: crew, UAF rep, and a scene where the woken survivors learn what happened to the rest of the fleet. --> Due to how the game mechanics work, the player would get and "Answer the hail" option when interacting with the planet (There are examples of this k8nd of interaction in the base game). Then he could choose between taking them into his crew, transporting them to the UAF or his own colony or lie and do something else with them.
- **A datapad in Limen Abyssi.** Your original text says the UAF learned the name "Limen Abyssi" from a scavenged datapad. The mod already generates Limen Abyssi, so a derelict survey probe there with that datapad would close the loop. --> The data wouldnt be from a probe with a dat pad, but from the TT data pads every Persean Sector captain uses and contains a map of the position of the starsystems in the Persean sector and their names. Those datapad would have been found already either at the TT blacksite or later in some derelict ships in the persean sector. The problem is it doesnt show what is in the systems besides the core world systems. So the UAF is aware of the core worlds existance on paper, knows where the Stars are supposed to be, but not what is in the outer star systems. The TT datapad also doesnt contain data on the hyperspace terrain since it keeps changing and the UAF sensors arent advanced enough yet to detect the slipstreams. So its a like a sailor that has a ship that can sail on the ocean and has a map of the world, yet its his first voyage on the ocean, he doesnt have a map of the winds/currents/dangers/storms and he has to find a safe harbor somewhere on the world before his supplies are exchausted. Also every time the sailor dares to approach an island there is a risk of hostile entities that he can bargain with. Also there seems to be at the center of the map many inhabited places, but the only one faction he knows tried to conquer or exterminate his home without even an attempts at reasonable negotiations.
---

## 4. A clear lane from Limen Abyssi to Caeli to Aoi

**[You]** Clear at least a small path through the hyperspace clouds, nebula and storms between **Limen Abyssi and Caeli**, and between **Caeli and Aoi**.

**[Suggestion]**
- Keep the lane **narrow**, with storms on both sides. In the timeline (step 23) the fleet "moved further into the storm region" to find Caeli; it should feel like a gamble that paid off, not a highway. --> Yes, its likely that there will be a need to spawn in the hyperspace terrain and then delete part of it again.
- If the procedurally generated map has no storms there, **add some** around the lane, so the reason the Aurorans needed luck is visible. --> Yes.
- The mod already clears hyperspace around Limen Abyssi in `world/LimenAbyssi.java` using `NebulaEditor`, so the same tool can clear the lanes. --> Yes.

---

## 5. Notes for implementation

- **When to run:** after procedural generation, so the Remnant check sees the final map. The mod's setup currently runs in `onNewGameAfterEconomyLoad` (`UAFSS_ModPlugin`). Section 2 must run after Remnant themes exist.
- **New-game only.** You start a new game to test, so save compatibility isn't needed. Still guard it with a flag, like `uafss_setupDone`.
- **Depends on UAF.** UAF hull ids (for derelicts) and the `uaf_crate` entity come from the UAF mod. Check they exist before using them.
- **Shrouded Dwellers** are vanilla 0.98 content. The mission should react to them, not spawn new ones near the rift by default.

---

## 6. Assets needed

Paths follow the convention in the project's asset list: `graphics/uafss/...`, illustrations registered as `illustrations/uafss_<name>`, portraits as `characters/uafss_<name>`. **Reuse** means an existing vanilla or UAF graphic would do, so a new asset is optional.

### Illustrations (interaction images)

| # | Asset | Used for | Need |
|---|---|---|---|
| 1 | The rift, seen from space: a small, unstable-looking opening | Rift interaction, AER-1A mission | **New** |
| 2 | The Automata guard fleet holding position at the rift | Rift system arrival, guard hail | **New** |
| 3 | Ruins of the TT black-site station, exterior | Black-site interaction | **New** (or reuse a vanilla derelict station image) |
| 4 | Hidden market inside the ruins, Observer Neukos at work | Hidden market | **New** |
| 5 | Shrouded Dweller activity near the rift | AER-1A mission climax | **New** |
| 6 | Crossing memorial beacon | Memorial interaction | Optional |
| 7 | Derelict cryo-ark, exterior | Cryo-ark salvage | **New** |
| 8 | Cryopod bay inside an ark (intact and failed pods) | Cryo-ark salvage choice | **New** |
| 9 | Crash site with hidden survivor camp, Nexus visible in the sky | Survivor planet interaction | **New** |
| 10 | Survivors evacuated / reunion on Aoi | Survivor mission ending | Optional |
| 11 | Abandoned UAF mining outpost | Outpost salvage | Reuse vanilla abandoned-station image, or new |
| 12 | UAF and Remnant battle debris near a Nexus | Battle-site salvage | Reuse vanilla debris image |

### Portraits

| # | Asset | Used for | Need |
|---|---|---|---|
| 13 | Observer-type Neuko (1-2 variants) | Hidden market, mission reports | **New** (a new Neuko class) |
| 14 | Automata guard commander (Neuko) | Rift guard hail | **New**, or reuse an Automata Neuko portrait from UAF |
| 15 | Leader of the crash survivors (woken cryo-sleeper) | Survivor mission | **New** |
| 16 | 1-2 survivor portraits (one animal-eared, to match S11/S15) | Survivor mission | Optional |

### Map entity sprites

| # | Asset | Used for | Need |
|---|---|---|---|
| 17 | Rift entity sprite (+ glow layer) | The rift on the system map | **New** |
| 18 | Ruined TT black-site station sprite | System map | Reuse vanilla station sprite with a damaged overlay, or new |
| 19 | Derelict cryo-ark sprite | System map and hyperspace | **New**, or a derelict of an existing UAF freighter hull |
| 20 | Auroran navigation / survey buoy sprite | "Unsuitable" buoys, Automata warning beacon | Reuse vanilla beacon sprite, recoloured |
| 21 | Auroran Crate | Abandoned loot | **Reuse** `uaf_crate` from the UAF mod |
| 22 | Crossing memorial | Memorial | Optional; reuse a small beacon sprite |

### Icons

| # | Asset | Used for | Need |
|---|---|---|---|
| 23 | Rift mission intel icon | AER-1A mission intel | **New** (small, 64 px) |
| 24 | Long March intel icon (for logbook entries) | Trail story intel | **New** (small, 64 px) |
| 25 | Survivor mission intel icon | Survivor rescue intel | Optional, could share 24 |

**Minimum set to make it all work:** items 1, 4, 7, 8, 9, 13, 17, 19, 23. Everything else can reuse existing art at first.
