# Exodus side quests

**Current with UAF Sidestories 0.8.0 (2026-12-24).** All of them are in the game, with one more ending for the cook and small follow-ups weeks after each quest. Flowchart: [Exodus-quests.canvas](../Exodus-quests.canvas).

Built on the story hooks from [04-UAF-society.md](../04-UAF-society.md), using the hook versions you rewrote. Format follows the [Inari quest drafts](../../Inari_LaFayette/Quests/README.md): summary, what the mod does, characters, trigger, stages with event text and options, endings, flags, settled questions. All names are placeholders.

| # | File | Hook | Where |
|---|---|---|---|
| 01 | [The Cook's Command](01-the-cooks-command.md) | A Neuko cook, her captain's beloved, is elected captain of a damaged warship after he dies | Aoi/Caeli space, hearing at New Aurora |
| 02 | [Only the Clothes on His Back](02-only-the-clothes-on-his-back.md) | A debtor and his Neuko flee the collectors off-planet | New Aurora bar, then Vermilion, the Core or the player's fleet |
| 03 | [Last Moment Protocol](03-last-moment-protocol.md) | A captured military Neuko holds off her wipe, waiting for rescue | Caeli fringe, near Ganchab |
| 04 | [The Auditor's Assistant](04-the-auditors-assistant.md) | An Iron Shell auditor's export Neuko faces a Hegemony inspection | Vermilion, then an Iron Shell station |
| 05 | [Ears, Tails and Bounties](05-ears-tails-and-bounties.md) | Pirates hunting animal-eared and futanari Aurorans; rescue mission | Favonius, Los Scrapyard, Nur, the Aoi fringe |
| 06 | [The wreck quests](06-the-wreck-quests.md) | Five quests about people who want something back from the march's wrecks: relatives, looters and the Return | New Aurora, Nur, Los Scrapyard, Vermilion, Lunamun, then the march |
| 07 | [The missing Neukos](07-the-missing-neukos.md) | Six rescues for AER-1A: Neukos captured by the Hegemony, Tri-Tachyon and the Luddic Church (0.9.0) | Lunamun, then the captors' space |

Flags follow `$global.uafss_ex_<quest>` for the stage and `$global.uafss_ex_<quest>_end` for the ending. `ss_exodus_start <quest>` in the console starts one over.

## Two more quests in the mod

**Echoes at the Edge** (AER-1A)

- With AER-1A at 25+ a message invites you to Lunamun. She sends you to her Observers at the Black Site Ruins in Columba, the rift system.
- Check three listening posts just past the rim. A Tri-Tachyon recovery team waits at the second.
- The readings show Shrouded Dwellers turning toward the rift whenever it pulses.
- Reward: 150,000 credits, +10 AER-1A, +10 Automata.

**The Sleepers Under the Nexus** (crash survivors)

- Forty woken sleepers hide on a habitable world under a Remnant Nexus. Answer their hail.

| Choice | Result | Weeks later |
|---|---|---|
| Take them to the UAF | +8 UAF, 20,000 credits | They mark two sealed ships of the march |
| Settle them on your colony | | A farm co-op named after their ship |
| Into your crew | +40 crew | Talk to them on the [Fleet tab](../../../Fleet-Conversations.md), Ship Crew |
| Sell them at a pirate market | 40,000 credits, −10 UAF | Your name comes up in UAF bars |
