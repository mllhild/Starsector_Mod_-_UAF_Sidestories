# UAF Sidestories: Inari LaFayette

A Starsector 0.98.5a mod that adds side stories to the United Aurora Federation (UAF) mod. The first story follows **Inari LaFayette**, a fox-eared UAF logistics officer of a fallen noble house, and **Hem Fayette**, her family's half-built station above New Aurora.

Requires the UAF mod (and its own requirements) and the Fleet Conversations mod (`Fleet_Conversations` in this repository). Nexerelin is optional: with it, the Entiaris strike asks you to invade; without it, you break the station and raid the spaceport and Entiaris surrenders to the UAF.

## Install

Copy the `UAF_Sidestories` and `Fleet_Conversations` folders into `Starsector/mods/` and enable both, along with UAF. Works on a new game; on an existing save it sets itself up the first time the save loads (anything you stored in the old UAF habitat above New Aurora is moved to New Aurora's storage).

## What's in it

| Questline (design file) | In game |
|---|---|
| 01 Exploring the station | Hem Fayette replaces UAF's decommissioned habitat. Four-stage first visit. Anything left inside when you leave drifts out as cargo pods, and the shuttle as a derelict. |
| 02 Bar Event 1 | Trade pitch if you have freighters, smuggling pitch for small fleets, a pointer to Nia and Alexandra otherwise. Emblem reveal, shuttle confrontation (1A/1B/1C), early return for UAF-commissioned captains, declines with a 60-day cooldown. |
| 03 Ruin spiral | Cooldown, second-chance contract, three glimpses, Final Mercy, paying her debts (500,000 + 5 SP, with the nameplate scene), walking away ("Fox 177013"). |
| 04 Contact track | Very Low to High importance. Job board (trade, smuggling, pick-up smuggling, bounty by fleet, contract negotiations; offers last 30 days) scaled by her Connections. Greetings by relationship (Vengeful to Adoring), gifts, small talk, the LaFayette mansion. |
| Connections | Inari's network, from 0 up (no cap at 100). More Connections: more jobs at once (1 to 5), bigger and more valuable cargo, more and stronger raiders. Upgrade chains open at 20, 45 and 70. Sources: contract negotiations (+5/+6), trips with Inari to Nia (15+), Alexandra (30+) and Miss Choco Lava (50+) for +12 each, normal jobs (+1), one-time introductions through your trade contacts (+2 to +12), Hem Fayette (+10 Phase 1, +25 restored), buying back the mansion (+10). |
| 05, 06, 07 Upgrade chains | Chain 1 (1A to 1C, thief negotiation), Chain 2 (2A to 2C, logs and the convoy, the Jac-Kal bribe), Chain 3 (the Entiaris strike), with every failure branch from the design and the answers file. |
| 08, 09 Entiaris | Governor missions (relief convoy, bounty, garrison for Steady Hand), capture by pirates and rescue (bribe, raid, reconquest), player conquest (swap sides, three release choices, ransom, the mantle and its consequences). |
| 10 Recruitment | Administrator (50+, 80+ resignation, "Owner", rescued), officer, partner (Sultry Fox, no salary), crew; officer level 6+ can become an administrator. |
| 11 Limen Abyssi | New system south of Aoi (brown dwarf, airless rock, gas giant with L4/L5 belts, 0 stable points), bar rumour, the charter through Inari, Nia and the Permaisuri, the cleanup project (+2 stable points). |
| 12 Hem Fayette | Charter (buy for 2M or inherit as partner with debt collectors), Phase 1 stockpile in the station's vaults, Phase 2 construction, colony starts at size 2 and is capped at size 4, Blueprints in the Dust, Ghosts of the Ledger, Sanctions & Sabotage, the plaque, Inari as its administrator at half pay. |
| New mechanics | Inari and people from the Exodus quests can be talked to on the intel screen's Fleet tab (Fleet Conversations mod). Nia and Alexandra react to what happens to Inari. |

## Exodus (0.4.0)

The Sector now shows how the UAF got from the rift to Aoi (design: `docs/UAF_sidestories/Brainstorming/Exodus`).

| Part | In game |
|---|---|
| Rift system (Columba) | New system on the north-eastern rim. The Rift (partly collapsed by Auroran drives), the Automata "Rift Watch" fleet that guards it (respawns 90 days after it is destroyed), the Black Site Ruins (an abandoned station with a few Observers inside) in heavy, picked-over debris clouds, the Crossing Memorial, an Automata warning buoy in hyperspace. |
| Remnant Nexuses | Every rim system (within 5,000 units of the Abyss) along the march, clockwise from the rift to Aoi, that has a habitable food world and no faction market or Remnant station gets a Nexus over that world (60% intact, 40% damaged). Some get an Auroran navigation buoy with a short log, some a UAF and Remnant battle site by a jump point or asteroid field. |
| The trail | Wrecks in gravity wells, out-of-fuel wrecks, Auroran crates (`uaf_crate_base`), sealed ships with cryopods (vanilla sleeper-pod salvage), abandoned mining outposts, wrecks drifting in hyperspace and at the edge of the Abyss, denser towards the southern rim. The lost scout Kite-3 sits off the route. 13 march logs are spread along the route in order; found logs collect in the "Long March" story intel. Pirate-commissioned captains and anyone who has saturation-bombed a world may harvest sealed ships for organs instead. |
| Survivors | Forty woken sleepers hide on one Nexus world. Answer the hail: take them to the UAF, to your colony, into your crew, or sell them at a pirate market. |
| Clear lanes | A narrow lane through cloud banks from Limen Abyssi to Caeli and from Caeli to Aoi. |
| Echoes at the Edge | AER-1A (relationship 25+) asks you to visit her Observers. Check three listening posts past the rim (a Tri-Tachyon recovery team waits at the second) and bring back what they heard: Shrouded Dwellers turning toward the rift. |
| The Cook's Command | Random distress call in Aoi or Caeli. Escort the UAFS Kestrela and her Neuko cook-captain home through a raider attack (you pick her combat personality), then speak at her hearing. |
| Only the Clothes on His Back | New Aurora bar. Pay a clerk's debt, bargain with Corvine & Daughters, or smuggle him and his Neuko to Vermilion, a Core World or your crew past a licensed repo fleet. |
| Last Moment Protocol | New Aurora or Lunamun bar, UAF Welcoming. 30 days to catch Varga's pirates near Ganchab before Rin wipes herself; a Tri-Tachyon escort joins at day 15. |
| The Auditor's Assistant | Vermilion bar, UAF Favorable. Courier a Neuko maintenance kit to Iron Shell (or the largest Hegemony military world) past Luddic zealots, then sit through a COMSEC inspection. |
| Ears, Tails and Bounties | Favonius bar. Follow a lead at Los Scrapyard or Nur, then raid Halloran's holding station in Aoi: assault, pose as a buyer or sneak in. |
| No Scout Left Behind | New Aurora bar. Find the lead ship of Scout Group Lark past a Remnant ordo, then decide who hears that the flagship did get her last message. |
| Row Nine | Nur bar. Reach a sealed ship before organ traders empty her, bring 31 sleepers home, and tell a miner what happened to his wife. |
| The Quartermaster's Hoard | Los Scrapyard bar. Loot a supply ship the starving fleet had to leave behind, for half the haul or a bought map that was sold twice. |
| The Singing Ship | Vermilion bar. Break a pirate siege around a wreck whose Neuko watch is still holding until relieved. The cruiser can be yours. |
| The Long Way Back | Lunamun bar, UAF Favorable. Take a Tri-Tachyon drive core from a wreck at the Abyss for the Return, the Observers or Tri-Tachyon. |
| The missing Neukos | Six rescues for AER-1A (relationship 25+), offered one at a time: Neukos captured by the Hegemony, Tri-Tachyon and the Luddic Church, two quests each. Catch the prison convoy or break into the holding station; threaten the captors, make a deal, or fight. Lose them and the UAF's relationship with that faction drops by 50, to -75 or worse, and a punitive expedition sails on New Aurora. |
| Lore audit | Kana's description is now the rumour version (issue 21). |

Console Commands: `ss_exodus_sites [all|kind|logs|clear]` puts every Exodus site in the Fleet log tab; `ss_exodus_list [all|kind|hyper]` lists them with coordinates; `ss_where` shows where you are; `ss_flags [filter]` prints every questline flag; `ss_exodus_start [quest]` resets a quest (cook spawns the Kestrela next to you, aer starts the AER-1A mission, and lark, sealed, hoard, song and return start at once and mark their wreck); `ss_rescue [quest|recover|fail]` starts or ends one of the Neuko rescues.

## Balance tweaks (0.5.0)

Merged from the standalone "Custumization" mod. They apply when a new game is created; existing saves are not changed.

- Every UAF market is set to size 4 and cannot grow past it. New Aurora (`uaf_eva_station_market`) is set to size 5 and capped there.
- Every market in the sector, of any faction, with more industries than allowed gets +2/+1 industry conditions until the limit fits (checked again after the initial time pass).

| Market condition | Effect |
|---|---|
| `cstm_industries_plus2` / `plus1` / `minus1` / `minus2` | +2 / +1 / -1 / -2 maximum industries |
| `cstm_max_size_5` / `4` / `3` / `2` | The colony cannot grow beyond that size |

`balance/MarketTweaks` has helpers for other code: `setMarketSize`, `setMaxSizeCondition`, `raiseIndustryLimitToFit`.

Disable the standalone Custumization mod (`mllhild_custumization`) when you use this version. Saves made with it still need it.

## Layout

```
data/campaign/rules.csv           generated by tools/gen_rules.py, do not edit by hand
data/campaign/commodities.csv     quest items
data/campaign/market_conditions.csv
data/characters/skills/           Inari's admin skills and Sultry Fox
data/config/settings.json         graphics and the rule command package
src/uafss/                        Java sources (see below)
tools/gen_rules.py                all dialogue (Exodus dialogue in tools/gen_exodus.py, gen_exodus_wrecks.py and gen_rescue.py)
tools/check_rules.py              static checks for rules.csv
```

| Java | Does |
|---|---|
| `UAFSS_ModPlugin` | Creates people, Hem Fayette and Limen Abyssi, registers scripts and listeners. |
| `inari/InariStory` | Inari's state machine, quest factory and all story transitions. |
| `inari/InariManager` | Daily tick: where she is, timers, Entiaris ownership, ambushes, debt collectors, vengeance fleets. |
| `inari/JobBoard`, `inari/InariContactIntel` | Contact jobs, contact intel. |
| `inari/Connections`, `inari/Negotiations` | Inari's Connections, relationship tiers, introductions; contract negotiations and the trips with Inari aboard. |
| `quests/InariQuestIntel` | One intel class for every quest (deliver, procure, destroy, visit). |
| `rulecmd/UAFSS` | The single rule command used by rules.csv (`UAFSS <action> ...`). |
| `world/HemFayette`, `world/LimenAbyssi` | The station and the system. |
| `exodus/RiftSystem`, `exodus/LongMarch`, `exodus/Rim` | The rift system; Nexuses, trail, logs and clear lanes along the march. |
| `exodus/ExodusQuests`, `exodus/ExodusManager` | Exodus quests, their fleets and daily tick. |
| `exodus/NeukoRescue`, `rulecmd/UAFSSRescue` | AER-1A's Neuko rescues and their rule command; dialogue in `tools/gen_rescue.py`. |
| `exodus/WreckQuests`, `rulecmd/UAFSSWreck` | The five wreck quests (lark, sealed, hoard, song, return) and their rule command. |
| `fleetcomms/SidestoryConversations` | Adds this mod's people to the Fleet tab of the Fleet Conversations mod. |
| `nex/NexBridge` | Direct calls into Nexerelin, loaded only when it is enabled (the game forbids reflection in mods). |
| `balance/SectorBalance`, `balance/MarketTweaks`, `balance/BalanceConditions` | New-game balance changes, market helpers and the `cstm_*` market conditions. |
| `rulecmd/UAFSSEx` | Rule command for the Exodus dialogue (`UAFSSEx <action> ...`), written by `tools/gen_exodus.py`. |

## Build

```
./build.sh "<path to the Starsector install>"
python tools/gen_rules.py
python tools/check_rules.py
```

`build.sh` needs a JDK 17 or newer and compiles against the game's own jars with `--release 17` (and against Nexerelin's jar if it is installed, otherwise the stand-ins in `stubs/`). It builds Fleet Conversations first.

## Changes

**0.10.0** (existing saves work)

- Fleet designs: `data/fleets` holds 1,776 hand-editable enemy fleets for 15 factions, by size, type and behaviour. Quest code picks one by the player's fleet size (`fleets/FleetLibrary`). See `data/fleets/README.md`. The existing quests do not use them yet.
- `tools/check_fleets.py` checks the fleet files against the installed game.
- Console Commands: `ss_fleet [faction], [type], [behaviour], [size]` spawns one to fight.

**0.9.0** (existing saves work)
- Six new quests from AER-1A: recover Neukos captured by the Hegemony (Chain of Custody, Exhibit A), Tri-Tachyon (Finders, Keepers; Reverse Engineering) and the Luddic Church (The Pyre Ship, The Drowned Choir). Failing one wrecks the relationship between the UAF and that faction and brings a punitive expedition to New Aurora.
- Console Commands: `ss_rescue [quest|recover|fail]`; `ss_flags` shows the rescues.

**0.8.1** (bug fixes)
- Governing missions on Entiaris now really weaken a Nexerelin rebellion. The game blocked the old code (a SecurityException in starsector.log), so nothing happened.
- Inari's fourth and fifth simultaneous jobs (Connections past 100) no longer replace the first one.
- Inari's returned salary (partner, or at Hem Fayette) is paid once a month instead of twice.
- The Cook's Command: losing the Kestrela in battle could crash the game. An unanswered distress call can come again after 20 days instead of blocking the quest, the quest ends if she disappears on the way, and the objective points back at her once the raiders are gone.
- Last Moment Protocol: buying Rin left the encounter with Varga's fleet unfinished.
- Exodus options such as "Bring the survivors ashore", and three from the new wreck quests, no longer show up while you talk to people at that market.
- Ships stored in Hem Fayette's vaults are kept when it becomes a colony.
- Entiaris: Inari is freed when you take the colony that holds her prisoner, or when the UAF does. If the colony falls while she governs it, she is taken prisoner whoever the game lists as its administrator by then.
- Limen Abyssi cleanup: with the credits but not the cargo, she tells you what is missing instead of a "no rule found" error.
- Passing patrols no longer hunt down quest targets, which finished your job (and paid you) while you were elsewhere.
- `ss_exodus_start` resets everything about a quest: flags, fleets, listening posts, intel. A restarted AER-1A mission could not be finished before.
- The report option no longer shows twice after the Jac-Kal convoy, and the portrait goes away after the Auditor's inspection.

**0.8.0** (existing saves work)
- Five new Exodus quests about people who want something back from the wrecks of the Long March: No Scout Left Behind, Row Nine, The Quartermaster's Hoard, The Singing Ship and The Long Way Back (see "Exodus" above). They are offered 15 to 90 days into the game, or as soon as you have found one march log. Each has a fight at the wreck, a choice that changes the ending, and a follow-up 30 days later.
- Console: `ss_exodus_start lark|sealed|hoard|song|return` starts one at once.

**0.7.0** (existing saves work)
- Fleet Comms is now a separate mod, Fleet Conversations, which this mod requires. It has its own "Fleet" tab in the intel screen and no longer shows under Contacts.

**0.6.0** (test feedback 3, issue 25; start a new game for the Exodus fixes)
- Debugging: `ss_flags [filter]` prints the questline state and every `$uafss` flag and variable; `ss_where` shows your system and local coordinates or hyperspace coordinates, the distance to the Abyss and your place on the Long March; `ss_exodus_list [all|kind|hyper]` lists every spawned derelict, wreck, debris field and other Exodus site with its coordinates. All three also write to starsector.log. Fleet log entries from `ss_exodus_sites` now show coordinates.
- Remnant Nexuses: the rim is now measured from the outermost systems in each direction (procgen leaves ~10,000 units of empty space before the Abyss, so almost no system was within 5,000 of it). Rim systems without farmland can get a Nexus over any habitable world. The route is written to starsector.log.
- Hyperspace wrecks now also drift along the whole march between the outer systems and the Abyss, show up on sensors from much further away and have the clouds around them cleared.
- Black Site Ruins: an abandoned station (no colony, no market) in a ring of heavy, picked-over debris clouds, with no intact ships. The Observers still live inside. Existing saves are converted on load.
- Inari's Connections keep rising past 100 (soft cap 500). Past 100 her jobs get harder: 4 jobs at once (5 past 200), shorter deadlines, more and stronger raiders, bounty targets with an escort fleet.
- Her administrator skill scales with Connections: +10% accessibility per 50 Connections, -1 stability per 50 Connections above 100.
- Dismissing Inari from any post (administrator, officer, partner) costs -50 relationship; she goes to Nia at Vermilion. She can be re-hired there with a new dialogue (as administrator or officer), but only while her relationship with you is above 0.
- Passenger trips: Inari has different lines on the way out and on the way home.
- The LaFayette mansion: Inari now asks you to save it (Connections 45, relationship 25). After you buy it she declines the deed and it stays yours; you can visit it on New Aurora and retire there (vanilla retirement end screen; it is also an option in the vanilla retirement dialogue). 20 days later she asks to visit or rent it, depending on where she is and what she is to you: on Aoi by importance (garden visit, a room, a wing, the whole house), elsewhere permission to visit, and in your fleet shore leave at the next Aoi docking (by her level).
- Limen Abyssi seen from Entiaris: Inari reacts when you buy it ("So you'll soon be a colony admin as well." / "So you'll be expanding your holdings.") and when you settle it ("Welcome, southern neighbour.").
- Exodus side quests leave a mark: the Kestrela patrols Aoi with Sumire in command, Ilse sends pastries, Teodor repays you or finds money in your books, Hana writes letters (the last one reveals march wrecks), Rin and the survivors share wreck positions, Pim audits your fees, Halloran comes back if you let him go, plus bar scenes for the sad endings.
- The Cook's Command: new ending where Sumire joins your fleet with the Kestrela, as a level 1 Neuko AI core (UAF Courtesan core; gamma core without it). She is bonded to her ship and can't be moved.
- Fleet Comms: Teodor and Hana, and the march survivors, can be visited on the Ship Crew channel; Sumire answers on the Officers channel.
- Fix: Inari stayed "officer" or "partner" after you dismissed her in the fleet screen.

**0.5.0** (Custumization merged in; start a new game)
- The Custumization mod is now part of this one: its eight market conditions, the UAF colony sizes and the industry limit fix (see "Balance tweaks" above).

**0.4.0** (Exodus and the lore audit, issues 21 and 22; start a new game)
- The Exodus sector edits, the AER-1A rift mission, five Exodus side quests and the crash survivors (see "Exodus" above).
- Kana's planet description now tells the drug rituals as a rumour.
- Console Commands: `ss_exodus_sites`, `ss_exodus_start`.

**0.3.0** (Connections; start a new game)
- Inari has Connections (0 to 100), shown on her contact page and when you ask how her network is doing. They replace her importance and your fleet size as the scale of her jobs: more offers and more jobs at once, larger or more valuable cargo, and more dangerous raiders that go after her deliveries.
- New missions: contract negotiations with a representative of another faction (a trade contract if the UAF is on good terms with them, otherwise a back-channel smuggling contract, met with the transponder off). They want a favour first (goods they lack, or raiders cleared) or a signing bonus.
- New missions: Inari travels as your passenger to negotiate with her old friends Nia Auroria (Vermilion), Alexandra (Nur) and Rena "Miss Choco Lava" Jac-Al (Favonius), then you take her home. Visit her in the guest cabin through Fleet Comms, Passengers.
- Upgrade Chains 1, 2 and 3 open at Connections 20, 45 and 70 (greyed out with a tooltip before that). Normal jobs give +1. Introduce her once through each of your trade contacts. Hem Fayette gives +10 and +25.
- Inari greets you by your relationship: Adoring, Enamored, Welcoming, Favorable, Neutral, Suspicious, Inhospitable, Hostile, Vengeful. From Inhospitable down she gives you no work.
- Inari lives on New Aurora: at the start of her story she is always found there. New small talk about her family's mansion, which will be demolished in cycle 212 unless you buy it back for her (Connections 60, 1,500,000 credits).
- Console Commands: `ss_setconnections [value]`; `ss_setrelation` knows `rena`.

**0.2.0** (test feedback 2, issue 9; start a new game)
- Story news (the Limen Abyssi rumour, recovered evidence, Inari's fate) stays in the intel screen's Story tab until you delete it.
- Hem Fayette, first visit: what the work crews left stays in the vaults until you take it (two-way transfer screen); anything left is blown out as cargo pods when you leave.
- Upgrade Chain 1: after you betray Inari, Nia and Alexandra no longer offer their Inari and Limen Abyssi topics. Mission texts and intel name the system where the enemy fleet waits. Defeating the hijackers in "Red Ledger Bargain" recovers Inari's shipment, which she takes at the report.
- Charter: can't be bought twice; "look at the old plans" only at the station when Inari serves in your fleet, otherwise she shows them in her own dialogue; the stockpile hand-over appears as soon as you close the vaults; Hem Fayette starts at size 2.
- Upgrade Chain 2: defeated fleets are counted once, so no doubled notifications.
- Entiaris: every governing mission lowers recent unrest (and strengthens the government against a Nexerelin rebellion). When Entiaris is calm, Inari tells you (and thanks you if you helped); Inari's Governance and the governing missions end.
- Limen Abyssi: the sale option now always shows after the talk with Inari; while requirements are missing it is greyed out and its tooltip lists them.
- Missions use ordinary cargo only. Freight is cheap bulk (food, organics, ore, metals, domestic goods or crates of light weapons) in larger amounts; smuggling is contraband (harvested organs, drugs, heavy armaments, gamma cores, Domain-grade parts, Semibreve launchers) and raises black-market suspicion where you receive it. New pick-up-and-deliver smuggling jobs. Mission fleets now circle their position instead of sitting still.
- Console Commands: `ss_setrelation [name] [value]` (no arguments lists the names).
- As your administrator Inari stays a contact at the colony she runs. Dismiss her and she goes to Nia at Vermilion: a medium-importance contact who no longer offers missions.
- Fleet Comms has an Administrators channel.

**0.1.1** (fixes from the first test, issue 7)
- Finishing a quest crashed (an update message called itself forever), so after the first job Inari never became a contact and was missing from the bar. Fixed; saves from 0.1.0 are repaired on load.
- Moving Inari between bars could crash the daily tick. Fixed.
- Inari now arrives as a potential contact that you develop in the Contacts tab, the first time.
- Hem Fayette shows on the map from anywhere in the system.
- The brass nameplate can't be sold (storage still works).
- Game version set to 0.98.5a-RC9.

## Assumptions to review

- **Missing quest 1.1** was cut off after "the colony automatically switches hands to"; it is implemented as switching to the UAF.
- Names for the new characters (Jac-Kal family, Commodore Reika Vesna, Commander Tamsin Rhee, Yue Shan, Kiri Aomine, Noa Kestrel, Brant Okonkwo, Grisk, Ilse Vantablack, Dace Morrow) are placeholders.
- Numbers not in the design: Phase 1 stockpile (3,000 metals, 400 heavy machinery, 1,500 supplies, 500 crew), Phase 2 cost 2,000,000, prison bribe 100,000 + 1 SP, prison raid 200 marines (40 lost), thief payoff 25,000, Jac-Kal bribe 300,000, gifts 10 units for +5, cleanup 500,000 + 200 heavy machinery + 300 supplies.
- The new plaque text ("HEM FAYETTE · AN OPEN PORT · FINISHED BY HOUSE LAFAYETTE AND ITS CAPTAIN") is a placeholder.
- Hem Fayette starts as a size 2 colony and can grow to size 4.
- The saturation bombardment of the Fox Pelt Mantle ending is simplified: a vengeance fleet that reaches a colony shrinks it by one size (or decivilises a size 3 colony).
- Not tested in game yet. The Java compiles against 0.98.5a and rules.csv passes the static checks; the first in-game run will need a pass for typos in conditions.
