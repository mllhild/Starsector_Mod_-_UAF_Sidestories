# 06 · The missing Neukos

> Source: your task list of 2026-12-24 (items 3 and 4). Lore basis: [04-UAF-society.md](../04-UAF-society.md) §4 "Captured Neukos" and [02-AER-1A-personality.md](../02-AER-1A-personality.md). Status: **in the game** (UAF Sidestories 0.8.0, 2026-12-24), not yet tested in game. Names, prices and numbers are placeholders.

## Summary

AER-1A sends you after Neukos captured by the Hegemony, Tri-Tachyon and the Luddic Church, two quests each. If you fail, the UAF and the captors fall out badly.

## The six rescues

In the order she offers them:

| # | Quest | Captors | Captives | Time | Without a fight | Marines | Pay |
|---|---|---|---|---|---|---|---|
| 1 | **Chain of Custody** | Hegemony | 6, "delta-class" on paper | 45 days | 1 story point, forged orders | 40 | 120,000 |
| 2 | **Finders, Keepers** | Tri-Tachyon | 5, claimed as salvage | 45 days | 150,000 credits | 40 | 120,000 |
| 3 | **The Pyre Ship** | Luddic Church | 8, to be burned | 45 days | 500 food | 40 | 120,000 |
| 4 | **Exhibit A** | Hegemony | 4, for a show trial | 60 days | 1 gamma core | 80 | 180,000 |
| 5 | **Reverse Engineering** | Tri-Tachyon (Dr. Solace) | 4, military | 60 days | 1 beta core | 80 | 180,000 |
| 6 | **The Drowned Choir** | Luddic Church | 3, nurses | 60 days | 1 story point | 80 | 180,000 |

## In the mod

```mermaid
flowchart TB
  A["AER-1A on Lunamun<br/>relationship 25+ (later 10+)"] --> C["Quests 1-3: a prison convoy<br/>leaves after 12 days"]
  A --> S["Quests 4-6: a guarded<br/>holding station"]
  C -->|"caught on the way:<br/>beat it, threaten it or make a deal"| N["Neukos aboard"]
  C -->|"arrives: at least 20 days left"| S
  S -->|"threat or deal"| N
  S -->|"beat the guards,<br/>then send marines"| N
  N --> H["Home to Lunamun:<br/>A all, B some"]
  C -->|"time runs out, or you give up"| F["C · lost"]
  S -->|"time runs out, or you give up"| F
  F --> W["UAF and captors: −50, at −75 or worse<br/>A punitive expedition sails on New Aurora"]
```

- **Start:** a message from Lunamun about ten days after AER-1A likes you at 25+, then 20 days between rescues. One at a time.
- **The captors aren't hostile until you act.** Hail them to talk. The Hegemony and Tri-Tachyon give in to a fleet half again as strong as theirs. The Church never does.
- **Transponder:** with it on, a rescue by force or threat costs −8 with the captors, and the UAF loses 5 points with them (never enough to start a war). With it off, nobody can prove anything. A deal never costs reputation.
- **Late:** Neukos wipe themselves when they stop expecting rescue. With less than about a third of the time left, only half can be saved.

| Ending | Result |
|---|---|
| **A** · all home | Full pay, +6 AER-1A, +3 UAF |
| **B** · some home | Pay for those you saved, +3 AER-1A, +3 UAF |
| **C** · lost | −12 AER-1A, −5 UAF, and the crisis below |

**The crisis (C):**

- The UAF and the captors lose 50 points and end at −75 or worse, which is open war. A second loss with the same faction takes them to −100.
- A punitive expedition (180 fleet points) sails from the captors' largest world and raids Aoi for 45 days. Helping to beat it pays 60,000 credits and +5 UAF, but doesn't mend relations.
- A news item says what became of the captives. AER-1A has something to say about it.

**If none of the six is lost,** a Princess-class Neuko core asks to serve with you.

## Flags

`$global.uafss_ex_<quest>` (`none`, `convoy`, `site`, `aboard`, `done`), `$global.uafss_ex_<quest>_end` (`A`, `B`, `C`), `$global.uafss_ex_<quest>_saved`. Quests: `rescueHeg1`, `rescueTT1`, `rescueLud1`, `rescueHeg2`, `rescueTT2`, `rescueLud2`.

Console: `ss_rescue <quest>` starts one at once, `ss_rescue recover` takes the captives aboard, `ss_rescue fail` loses them.

## Open questions

- Should a crisis be repairable, for example by a peace mission for the Queen?
- Quest 5 uses Dr. Solace from the draft of [Last Moment Protocol](03-last-moment-protocol.md). Should losing Rin there make his quest harder?
