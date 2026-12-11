# Inari "Masoko" LaFayette: quest lines (draft)

This folder splits the Gemini brainstorming session into one file per quest or event and drafts each one in a common format. The source is [Gemini Conversation Nr. 1](../Gemini%20Conversation%20Nr.%201.md), which stays untouched. A [working copy](../Gemini%20Conversation%20Nr.%201%20-%20working%20copy.md) sits next to it for notes and edits.

- Flowchart: [Inari-questlines.canvas](../Inari-questlines.canvas) (open in Obsidian)
- Gaps and ideas: [Missing quests and player choices](../Missing-quests-and-player-choices.md)

Where the Gemini session revised itself (for example the station backstory went through three versions), the files use the **latest** version and say so.

## Files

| # | File | What it covers | Gemini lines |
|---|---|---|---|
| 00 | [Backstory: the ghost of Hem Fayette](00-backstory-hem-fayette.md) | Canon backstory, why she drinks, why she gets Entiaris | 24–213 |
| 01 | [Exploring the abandoned station](01-exploration-abandoned-station.md) | Four-part first visit to the station above New Aurora | 220–292 |
| 02 | [Bar Event 1: the first contract](02-bar-event-1-first-contract.md) | First meeting, trade or smuggling contract, emblem reveal, shuttle confrontation | 298–397 |
| 03 | [The ruin spiral](03-ruin-spiral.md) | Second-chance contract, final spiral, Final Mercy | 314–321, 399–409 |
| 04 | [Contact importance track](04-contact-importance-track.md) | Very Low to High tiers, bar loop, how each tier is reached or lost | 324–328, 411–421, 503–508 |
| 05 | [Upgrade Chain 1: Black-market gamble](05-upgrade-chain-1-black-market.md) | Missions 1A–1C and the Chain 1 failure | 432–472, 533–555 |
| 06 | [Upgrade Chain 2: Back into Auroran politics](06-upgrade-chain-2-auroran-politics.md) | Missions 2A–2C, first and second failure, breakdown recruitment | 474–501, 557–614 |
| 07 | [Upgrade Chain 3: Entiaris governorship](07-upgrade-chain-3-entiaris-governorship.md) | Conquest, poisoned-chalice appointment, governing, conquest failure | 33–52, 84–108, 631–635, 704–713 |
| 08 | [Entiaris falls to pirates](08-entiaris-falls-to-pirates.md) | Inari imprisoned, raid / bribe / reconquest rescue | 640–656, 715–731 |
| 09 | [The player takes Entiaris](09-player-takes-entiaris.md) | Buying Entiaris, or conquering it and deciding Inari's fate | 659–685, 733–762 |
| 10 | [Recruiting Inari as administrator or officer](10-recruitment-administrator-and-officer.md) | Every way she can join the player, and the officer overlap with Entiaris | 3–17, 622–628, 693–702 |
| 11 | [Charter of the Outer Veil (buying Limen Abyssi)](11-limen-abyssi-charter.md) | Discovery hooks, purchase, Asteroid Field Cleanup | 770–851, 911–984 |
| 12 | [Finishing Hem Fayette](12-hem-fayette-reconstruction.md) | Inari's construction charter, debt, rebuild phases, three lore quests | 803–904 |

## Inari's states at a glance

| State | Where she is | Contact | How she gets there |
|---|---|---|---|
| Unmet | Any UAF bar (mostly New Aurora, Aoi) | none | Start |
| Contact, Very Low | UAF bars | trade, smuggling | Second-chance contract succeeded, or Chain 2 failed once |
| Contact, Low | UAF bars | trade, smuggling | Bar Event 1 succeeded, or Chain 1 done from Very Low |
| Contact, Medium | UAF bars, later New Aurora | trade, smuggling, military | Chains 1 and 2 done, or rescued from pirate-held Entiaris while it was UAF |
| Governor of Entiaris, High | Entiaris | high-value supply and stabilisation | UAF conquers Entiaris while she is Medium |
| Player administrator | Player colony | — | 50+ (never governed) or 80+ (governed Entiaris), plus a free colony; or other routes in file 10 |
| Player officer | Player fleet | — | Chain 2 failed twice; level 1 officer or "Become yours" |
| Player crew | Player fleet (+1 crew) | — | Final Mercy, or the crew-berth offer |
| Prisoner | Entiaris prison, or a UAF stockade | — | Entiaris falls, the player conquers it, or Chain 1 collapses |
| Dead | — | — | Released or ransomed after the player conquers Entiaris (treason execution), or the Fox Pelt branch |

## Suggested global flags

These are naming suggestions for `rules.csv` / scripts, not code that exists. They make the flowchart easier to implement.

| Flag | Values |
|---|---|
| `$global.uaf_inari_state` | `unmet`, `contact`, `downtrodden`, `ruined`, `prisoner`, `governor`, `admin`, `officer`, `crew`, `partner`, `dead` |
| `$global.uaf_inari_importance` | `VERY_LOW`, `LOW`, `MEDIUM`, `HIGH` (vanilla `PersonImportance`) |
| `$global.uaf_inari_fail_bar1`, `$global.uaf_inari_fail_chain2` | count of failures |
| `$global.uaf_inari_shuttle` | `untouched`, `taken_payment`, `taken_salvage`, `returned` |
| `$global.uaf_inari_repPenalty` | `0.7` after the salvage claim (−30 % on future gains) |
| `$global.uaf_inari_governedEntiaris` | true once she has held Entiaris (unlocks the Stability +1 admin skill) |
| `$global.uaf_hemFayette_explored` | true after part 2 of the station event |

## Continuity notes (check before writing final text)

1. **Spelling.** The game spells the planet **Entiaris** (`uaf_ryoko`). Gemini wrote "Entaris". These drafts use Entiaris.
2. **The in-game station description contradicts the new lore.** The entity `uaf_abandoned_decom_space_habitat` (the Decommissioned Space Habitat in Aoi) is described as "a Domain-era space station loosely resembling a centuries-outdated O'Neill cylinder, abandoned long before the UAF's arrival". The Hem Fayette retcon needs that text rewritten, and probably a new name for the entity.
3. **Old Inari dialogue is still in rules.csv.** `UAFDefaultInariFirstGreeting` and the rows after it present Hem Fayette as a finished station city in Stjarna, with Inari as "leading administrator and the main ruling house of the Stjarna Sector" and "House LaFayette Genetics". Stjarna was removed in UAF 0.8. Those rows need to go or be rewritten. Her gift option (350 pretzels and croissants) can stay and fits her "bar" era.
4. **Entiaris canon fits this story well.** Per descriptions.csv, Entiaris was one of the first UAF colonies; refugees were governed by Federation officers only, miners revolted with backing from Kanta's pirates, and the UAF abandoned it. Inari being sent to hold it is a natural "repeat of the old mistake" test (see file 07).
5. **Nur hires mercenaries.** Canon says the UAF polices Nur with hired mercenaries. That is a ready source for the "hired Auroran mercenaries" in Chain 2 and Hem Fayette.
6. **Which Queen?** Gemini wrote "The Queen (AER-1A / Robo Queen)". In the mod these are two characters: Queen Aeria Charlotte Yuki (the Permaisuri, New Aurora) and AER-1A (the Roboqueen). The Limen Abyssi sale should go through Aeria. Gemini also wrote "Lunamen"; the moon is **Lunamun**.
7. **Shuttle.** The UAF shuttle in the station's hangar is part of the mod. If it is a Perwira, its description ("popular among older Auroran naval officers") suits Inari. Confirm the hull id.
8. **Officer level 6.** Vanilla officers cap at level 5 unless the player has the Officer Training skill. File 10 needs a different threshold or a note.
9. **Stable points of Limen Abyssi.** `Starsystem South of UAF.md` says 1 base stable point (+2 from the quest); Gemini says 0 (+2).
10. **Player gender.** Gemini writes "his crew", "he". Starsector lets the player pick; final text should use "Captain" / "you".
