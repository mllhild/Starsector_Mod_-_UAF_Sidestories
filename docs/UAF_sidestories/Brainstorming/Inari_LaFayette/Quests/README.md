# Inari "Masoko" LaFayette: quest lines

**Current with UAF Sidestories 0.7.0 (2026-12-24).** All thirteen files are in the game. Each has a section "In the mod" with the numbers and rules the game uses; the event text below it is the design draft. Not every branch has been played through yet.

This folder splits the Gemini brainstorming session into one file per quest or event. The source is [Gemini Conversation Nr. 1](../Gemini%20Conversation%20Nr.%201.md), which stays untouched. A [working copy](../Gemini%20Conversation%20Nr.%201%20-%20working%20copy.md) sits next to it for notes and edits.

- Flowchart: [Inari-questlines.canvas](../Inari-questlines.canvas) (open in Obsidian)
- Gaps, your answers and what became of them: [Missing quests and player choices](../Missing-quests-and-player-choices.md)
- Talking to Inari aboard your ships: [Fleet Conversations](../../../Fleet-Conversations.md)

Where the Gemini session revised itself (for example the station backstory went through three versions), the files use the **latest** version and say so.

## Files

| # | File | What it covers | Gemini lines |
|---|---|---|---|
| 00 | [Backstory: the ghost of Hem Fayette](00-backstory-hem-fayette.md) | Canon backstory, why she drinks, why she gets Entiaris | 24–213 |
| 01 | [Exploring the abandoned station](01-exploration-abandoned-station.md) | Four-part first visit to the station above New Aurora | 220–292 |
| 02 | [Bar Event 1: the first contract](02-bar-event-1-first-contract.md) | First meeting, trade or smuggling contract, emblem reveal, shuttle confrontation | 298–397 |
| 03 | [The ruin spiral](03-ruin-spiral.md) | Second-chance contract, final spiral, Final Mercy | 314–321, 399–409 |
| 04 | [Contact importance track](04-contact-importance-track.md) | Importance tiers, greetings, jobs, **Connections**, contract negotiations, trips with Inari, the mansion | 324–328, 411–421, 503–508 |
| 05 | [Upgrade Chain 1: Black-market gamble](05-upgrade-chain-1-black-market.md) | Missions 1A–1C and the Chain 1 failure | 432–472, 533–555 |
| 06 | [Upgrade Chain 2: Back into Auroran politics](06-upgrade-chain-2-auroran-politics.md) | Missions 2A–2C, first and second failure, breakdown recruitment | 474–501, 557–614 |
| 07 | [Upgrade Chain 3: Entiaris governorship](07-upgrade-chain-3-entiaris-governorship.md) | Conquest, poisoned-chalice appointment, governing, conquest failure | 33–52, 84–108, 631–635, 704–713 |
| 08 | [Entiaris falls to pirates](08-entiaris-falls-to-pirates.md) | Inari imprisoned, raid / bribe / reconquest rescue | 640–656, 715–731 |
| 09 | [The player takes Entiaris](09-player-takes-entiaris.md) | Buying Entiaris, or conquering it and deciding Inari's fate | 659–685, 733–762 |
| 10 | [Recruiting Inari as administrator or officer](10-recruitment-administrator-and-officer.md) | Every way she can join the player, and the officer overlap with Entiaris | 3–17, 622–628, 693–702 |
| 11 | [Charter of the Outer Veil (buying Limen Abyssi)](11-limen-abyssi-charter.md) | Discovery hooks, purchase, Asteroid Field Cleanup | 770–851, 911–984 |
| 12 | [Finishing Hem Fayette](12-hem-fayette-reconstruction.md) | Inari's construction charter, debt, rebuild phases, three lore quests | 803–904 |

## Inari's states at a glance

| State | Where she is | How she gets there |
|---|---|---|
| Unmet | New Aurora bar | Start |
| Contact, Very Low | New Aurora | Second-chance contract, debts paid, or Chain 2 failed once |
| Contact, Low | New Aurora | Bar Event 1, or Chain 1 done from Very Low |
| Contact, Medium | New Aurora | Chain 2 done, or rescued from a UAF-held Entiaris that fell |
| Governor of Entiaris, High | Entiaris | The UAF takes Entiaris while she is Medium |
| Player administrator | Your colony, still a contact there | 50+, or 80+ as governor, or the other routes in file 10 |
| Officer or partner | Your fleet | Chain 2 failed twice |
| Crew | Your fleet | Final Mercy, or the crew berth |
| Dismissed | Nia's place on Vermilion, Medium, no jobs | You let her go (−50) |
| Prisoner / captive | Entiaris prison | Entiaris falls / you conquer it |
| Stockade or stranded | New Aurora or Entiaris | Chain 1 failed |
| Dead or gone | | A named ending |

## Named endings

"Betraying Snitch" (05), "Betrayer" (06), "Fox 177013" (03), "Fox between feral dogs", "Defeated Fox", "Independent Fox" and "Fox Pelt Mantle" (09).

## Global flags

Read them in game with the console command `ss_flags`.

| Flag | Values |
|---|---|
| `$global.uafss_inari_state` | `unmet`, `bar1`, `downtrodden`, `second_chance`, `second_chance_job`, `contact`, `ruined`, `vanished`, `stockade`, `stranded`, `breakdown`, `governor`, `prisoner`, `captive`, `admin`, `officer`, `partner`, `crew`, `dead`, `gone` |
| `$global.uafss_inari_imp` | `VERY_LOW`, `LOW`, `MEDIUM`, `HIGH` |
| `$global.uafss_inari_conn` | Connections, 0 to 500 |
| `$global.uafss_inari_chain` | active upgrade chain, 0 to 3 |
| `$global.uafss_inari_failBar1`, `$global.uafss_inari_failChain2` | count of failures |
| `$global.uafss_inari_shuttle` | `player`, `kept`, `returned` |
| `$global.uafss_inari_repPenalty` | true after the salvage claim (−30 % on later gains) |
| `$global.uafss_inari_governedEntiaris` | true once she has held Entiaris |
| `$global.uafss_inari_aboard` | true while she travels as your passenger |
| `$global.uafss_inari_ending` | name of the ending, if any |
| `$global.uafss_q_<quest>` | `active`, `done`, `complete`, `failed` |
| `$global.uaf_hemFayette_explored` | true after stage 2 of the station visit |

Test commands: `ss_setrelation inari 80`, `ss_setconnections 70`, `ss_flags`, `ss_where`.

## Continuity notes

1. **Spelling.** The game spells the planet **Entiaris** (`uaf_ryoko`) and the moon **Lunamun**. Gemini wrote "Entaris" and "Lunamen".
2. **The old Inari rows in the UAF mod's rules.csv** still show Hem Fayette as a finished city in Stjarna. They stay, because that mod isn't yours to change. This Inari is a separate character with her own id and assets.
3. **Entiaris canon fits.** It was one of the first UAF colonies; miners revolted with backing from Kanta's pirates and the UAF abandoned it. Inari's appointment repeats that test.
4. **Nur hires mercenaries** in canon, which is where the Chain 2 fleets come from.
5. **The Queen** who sells Limen Abyssi is Aeria Charlotte Yuki (the Permaisuri), not AER-1A (the Roboqueen).
6. **Player gender.** The text assumes a male captain for now. A portrait table with gender and race comes later.
