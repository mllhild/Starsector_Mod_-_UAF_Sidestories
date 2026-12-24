# 06 · Upgrade Chain 2: back into Auroran politics

> Source: Gemini lines 474–501 (missions), 557–614 (failures and breakdown; user rules at 520–526). Status: **in the game** (UAF Sidestories 0.7.0, 2026-12-24). The section "In the mod" says what the game does; the event text below it is the design draft, and the game uses shorter versions of it.

## Summary

Calculated, political and combative. Inari uses military supply contracts to rebuild leverage in the UAF while her rivals hire Auroran mercenaries to keep her down. Completing the chain raises her to **Medium**, which positions her for the Entiaris governorship.

Failing once drops her to **Very Low**. Failing a second time breaks her; she begs to leave UAF space with the player.

## In the mod

- **Opens** at 45 Connections for a Low contact. Chain 1 is not required.

| Mission | Task | Time | Pay |
|---|---|---|---|
| **2A** · Quiet Requisition | Bring 80 heavy armaments and 300 supplies to Commander Tamsin Rhee on Nur | 60 days | 110,000 |
| **2B** · Contracted Deniability | Destroy Noa Kestrel's mercenary wing near Nur. The wreck holds manifest logs | 60 days | 120,000 |
| **2C** · Ledger of Rivals | Priority freight to Nova Drive Yards. Hired Ambushers wait on the way | 45 days | 220,000 |
| Optional · The Jac-Kal Convoy | Opens when you give Inari the logs: destroy a convoy with 120 heavy armaments and 120 drugs | 60 days | 60,000 |

- **Done:** +15 relationship, **Medium** importance.
- **The bribe:** at the 2C destination Count Zor Jac-Kal offers 300,000 credits to dump the cargo. Taking it is the ending **"Betrayer"** (−50 Inari, −20 UAF, −5 Independents, −50 Nia, −50 Alexandra, all three lost as contacts).
- **First failure:** Very Low importance and Chain 2 locked. Finish Chain 1 again to unlock it.
- **Second failure:** the breakdown below. You can also answer "Not now"; she waits.

## Requirements

- Inari is a Low contact with 45 Connections or more.
- Not currently locked by a first failure (see below).

## Mission 2A · "Quiet Requisition"

*Military trade contract.*

> Her rivals blocked her command billets, but sympathetic quartermasters and outer-garrison officers still need munitions and naval provisions delivered quietly, without drawing heat from her enemies in High Command.

1. Acquire the requested military goods (UAF markets, industrial worlds, named supplier).
2. Deliver them to the UAF garrison drop point within the time window.

**Reward:** reliable pay, +relationship. Inari: every requisition filled reminds the navy she still knows how to keep fleets running.

## Mission 2B · "Contracted Deniability"

*Fight hired Auroran mercenaries.*

> Someone in the rival cliques has hired Auroran mercenaries to harass her shipping, intercept her couriers, or ambush a meeting tied to her network.

1. Go to the ambush site or intercept the mercenary fleet.
2. Defeat it. **Optional:** recover the manifest logs that show who paid them.

**Reward:** bounty, salvage, +relationship. Her teasing hardens into resolve as she realises her rivals are spending real money to keep her down.

Lore tie-in: canon says the UAF polices **Nur** with hired mercenaries. These can be Nur contract fleets.

## Mission 2C · "Ledger of Rivals"

*High-stakes supply run with a mercenary ambush.*

> A high-value delivery meant to cement her standing with mid-tier UAF commanders, except her enemies have tipped off mercenaries to hit the convoy.

1. Carry the priority cargo to the target UAF destination.
2. Survive or defeat the ambush on the way, and deliver.

**Reward:** high pay, large +relationship. **Contact importance → Medium.**

## Failure: first time

- Trigger: any Chain 2 mission failed or abandoned, first time.
- Her rivals use the botched job to mock her competence and freeze out her sympathisers.
- **Importance → Very Low**, state `downtrodden`, Chain 2 locked.

> Slumped over cheap liquor: "I actually thought I had them on the ropes, Captain... Now the admirals are laughing over their tea, and I'm back to counting pocket change. Looks like polite military channels are dead to me again."

**Recovery:** do Very Low bar tasks, then complete **Chain 1** again (Very Low → Low). Then Chain 2 unlocks once more. Failing Chain 1 during recovery follows the Chain 1 failure in file 05.

## Failure: second time (breakdown)

- Trigger: Chain 2 failed or abandoned again after recovery.
- Rivals blacklist her from every naval bureau, dockyard and officer billet. She **permanently gives up** being a contact.

> Her datapad lies cracked beside an empty bottle, ears drooping. "It's over, Captain. All of it. They blacklisted my name from New Aurora to the outer rim. Not even a dockmaster will take my calls. If I stay in UAF space another week, my enemies will pick my bones clean. Please... put me on your ship, anywhere, as anything. Just don't leave me here to rot."

| Option | Line | Reaction | Effect |
|---|---|---|---|
| **1 · Officer** | "You're still an officer, Inari, even if the UAF is too blind to see it. Take a bridge commission in my fleet and we'll start fresh." | Ears perk up, a radiant smile through tears, a crisp salute: "You won't regret giving me a second chance." | Level 1 officer, normal salary. `state = officer` |
| **2 · Crew berth** | "I don't have an officer billet open, but if you just need a berth off-world, you can sign on with the crew." | Shoulders slump; she'd hoped for more. "A bunk on a flying ship beats a gutter on New Aurora. Thank you, Captain." | +1 crew. `state = crew` |
| **3 · "Become mine"** (relationship 80+) | "Forget the UAF, forget contracts, forget rank. Stay with me, belong to me, and I'll never let anyone touch you again." | A deep blush, then her old sultry smile, softer and more genuine: "Possessive, aren't you, Captain? Very well. My name, my ledger, and my tail are all yours now." | Level 1 officer, **no salary**, unique skill **Sultry Fox** (+15 % maximum combat readiness on her ship). `state = partner` |

What each choice means for Entiaris and for Hem Fayette is in files 10 and 12.

## Settled questions

- The rivals are Count Zor Jac-Kal and Countess Seraphine Jac-Kal. The logs open the convoy job; their payment orders come back in [file 12](12-hem-fayette-reconstruction.md).
- Sultry Fox is +15 % maximum combat readiness **on her own ship only**.
- "Not now" leaves her in the bar, so no choice is forced.
