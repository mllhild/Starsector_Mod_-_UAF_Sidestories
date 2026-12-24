# 06 · The wreck quests

> Lore basis: the [timeline](../01-Exodus-timeline.md) (the rift battle, the Long March, the sealed ships) and the audit of [the March](../../../Lore-Audit/04-the-long-march.md) and [the Ark ships](../../../Lore-Audit/05-the-ark-ships-the-cryo-reveal-and-the-organ-ban.md). Status: **in the game** (UAF Sidestories 0.8.0), not yet tested in play. All names are placeholders.

Five people want something back from the ships the fleet left behind. Each quest runs the same way: a bar scene, a named wreck on the march with a hostile fleet beside it, a boarding scene, a choice, and a follow-up 30 days later. They are offered some days into the game, or as soon as the player has read any march log.

| Quest | Who asks | Event it comes from | Bar, from day | Fight |
|---|---|---|---|---|
| **No Scout Left Behind** | Kotone Hayashi, mother of a lost scout | The fleet leaves without Scout Group Lark (logs m08, m09) | New Aurora, 30, UAF −10+ | Remnants |
| **Row Nine** | Tomas Ardell, a woken sleeper looking for his wife | The sealed ships and the organ harvests (log m07) | Nur, 45, UAF −10+ | Organ traders |
| **The Quartermaster's Hoard** | Yara Quill, a looter | The rationing (log m06) | Los Scrapyard, 15 | Rival looters |
| **The Singing Ship** | Lt. Mio Tachibana, a captain's daughter | The Neukos take the watch (log m10) | Vermilion, 60, UAF −25+ | Pirates besieging the wreck |
| **The Long Way Back** | Cmdr. Isolde Farrow of the Return | The first battle at the rift | Lunamun, 90, UAF 10+ | Tri-Tachyon |

## No Scout Left Behind (`lark`)

The recorder of the UAFS *Lark* holds Ren Hayashi's last message, and the flagship's answer: RECEIVED. STAND BY. HALDEN, DUTY OFFICER. The Queen was never told. Halden is an admiral now.

| Ending | Result | 30 days later |
|---|---|---|
| **A** · Kotone gets everything | −2 UAF | Halden resigns, eleven names join the Crossing roll, +5 UAF |
| **B** · Only her son's message | 30,000 credits, +3 UAF | She sends her finished chart: two wrecks marked |
| **C** · Halden buys the recorder | 100,000 credits | She finds out, −3 UAF |

## Row Nine (`sealed`)

Vess's organ traders can be fought or bought off (40,000). Aboard the UAFS *Nemuri* 31 sleepers are alive. Selka Ardell's pod was opened during the march by order of the fleet surgeon, while she was viable.

| Ending | Result | 30 days later |
|---|---|---|
| **A** · The truth | +3 UAF | "Ardell v. the Navy" opens the medical records, +3 UAF, two sealed ships marked |
| **B** · "She never woke" | +5 UAF | He puts up a stone for her |
| **C** · Say nothing, sell the tag to the Navy | 60,000 credits, +5 UAF | He writes to every ship that docked at Nur |
| **D** · Share the organs (pirate-commissioned or satbombers only) | 40 organs | The traders are caught and talk, −5 UAF |

## The Quartermaster's Hoard (`hoard`)

Go halves with Quill, or buy her page for 40,000 and keep it all. She sells the page twice, so the bought route has a bigger rival fleet. A strong fleet (200 fleet points) can scare the rivals off. Full haul: 200 supplies, 60 heavy machinery, 120 heavy armaments, 200 food.

| Ending | Result | 30 days later |
|---|---|---|
| **A** · The 212 identity discs go home | +6 UAF | Letters from three families, 10 pastries |
| **B** · Sold to Quill's collector | 25,000 credits | Auctioned in the Core as relics, −4 UAF |

## The Singing Ship (`song`)

Captain Tachibana died of the fever. His five Neukos still hold the watch, because he ordered them to hold until relieved. Mio gives the player the phrase that relieves them.

| Ending | Result | 30 days later |
|---|---|---|
| **A** · Finder's fee | 60,000 credits, +5 UAF | A recording of the watch song, with Mio in it |
| **B** · Take the *Utagoe* | An Inazuma cruiser with two d-mods, +5 UAF | Your night crew hums the song |
| **C** · Pull the cores (40 marines) | 1 beta and 2 gamma cores, −10 UAF, −15 AER-1A | The channel is silent |

## The Long Way Back (`return`)

The TTS *Halcyon* fled the first battle at the rift and died where the Abyss begins, near Columba. Tri-Tachyon drives don't hurt the rift, so the Return wants her core.

| Ending | Result | 30 days later |
|---|---|---|
| **A** · To the Return | 100,000 credits, +3 UAF, −5 Automata | Their courier reaches the rift. The Rift Watch turns her back without a shot, and the rift doesn't react |
| **B** · To the Observers | 60,000 credits, +8 Automata, +5 AER-1A | A note from AER-1A about doors |
| **C** · To Tri-Tachyon | 60,000 to stand aside, or 150,000 for the core. +5 Tri-Tachyon, −4 UAF | A "routine survey" of the northern rim |

## Flags

`$global.uafss_ex_<quest>` (`none`, `site`, then `report`, `tags` or `core`, then `done`), `_end` (the letter above), `_site` (the wreck's entity id), `$global.uafss_ex_hoard_paid`. Console: `ss_exodus_start <quest>` starts one at once and marks its wreck.

## Open questions

New lore these quests add. Change anything that doesn't fit.

1. Is it all right that a duty officer, not the Queen, hid Lark's message? **Answer:**
2. Is a fleet surgeon opening a viable pod on purpose too dark, or right for the organ ban's history? **Answer:**
3. May the Return's courier prove that a high-tech drive leaves the rift untouched, or should that stay unproven? **Answer:**
