# 07 · Upgrade Chain 3: the Entiaris governorship

> Source: Gemini lines 33–52, 84–108, 140–160, 631–635 (user rules), 704–713. Status: **in the game** (UAF Sidestories 0.7.0, 2026-12-24). The section "In the mod" says what the game does; the event text below it is the design draft, and the game uses shorter versions of it.

## Summary

When the UAF takes **Entiaris** from the pirates, Inari's rivals push her into the governorship expecting her to fail. She sobers up and sets out to make sure Entiaris does not become another abandoned hulk. Governing it makes her a **High** importance contact and earns the **Stability +1** bonus she brings if she later becomes the player's administrator.

## In the mod

- **Opens** at 70 Connections for a Medium contact while Entiaris is not UAF-owned. If the UAF takes Entiaris without you, the appointment happens as well.
- **The Entiaris Strike**, 150 days, backed by Commodore Reika Vesna:
  - with **Nexerelin:** invade Entiaris and hand it to the UAF;
  - without it: destroy the orbital station and raid the spaceport, and the colony surrenders to the UAF task force.
- **Failed:** −10 UAF. Inari gains +10 if you fought and lost, −10 if you never fought. She asks again after 90 days.
- **Won:** the appointment scene, then she is governor and a **High** contact.

| Governing mission | Task | Reward |
|---|---|---|
| Relief convoy | 150 units of what Entiaris lacks most | 70,000, +1 stability, +5 % accessibility |
| Remnants of the garrison | Destroy the Entiaris Holdouts | 90,000, +1 stability, +5 % accessibility |
| Holding Entiaris | 500 marines and 500 heavy armaments, 120 days | 150,000, and Inari learns **Steady Hand** (+1 stability where she governs) |

- The bonuses are capped at +2 stability and +20 % accessibility. Every mission also lowers recent unrest and strengthens the government against a Nexerelin rebellion.
- After a month or more without unrest or rebellion she tells you Entiaris is quiet. The bonus and the governing missions end there.
- At relationship **80+** with a free colony she resigns and runs yours.

## Lore anchor

Canon (descriptions.csv): Entiaris was one of the UAF's first colonies, a mining outpost. Too few personnel to vet refugees; only Federation officers in charge, refugees kept in poor conditions; miners revolted with backing from Kanta's pirates and the UAF abandoned it. Pirates use it as their headquarters in Federation space. The Federation moved mining to Nur.

This makes the governorship a direct test of whether she repeats the old mistake.

## Requirements

- Inari is a **Medium** contact with 70 Connections or more.
- Entiaris changes owner to the UAF, by the strike quest or by a Nexerelin invasion.
- If Inari was already recruited, use file 10 instead.

## Sequence (design)

1. **Conquest.** Entiaris falls to the UAF. Post-conquest it is unstable, shipping is disrupted, infrastructure damaged.
2. **The exile appointment.** Within a few days she vanishes from UAF bars. Bar rumour or comm message: her rivals have "promoted" her straight into the fire. Her recall order: *"Report to Entiaris immediately; bring your own ledger."*
3. **Instatement.** She becomes acting governor. She trades her barstool for a fortified administrative bunker, rations imports, reopens shipping lanes and forces local industry back to work (in game: her Logistics Savant skill, see [file 10](10-recruitment-administrator-and-officer.md)). Importance → **High**. `$global.uafss_inari_governedEntiaris = true`.
4. **Visiting her office.** Sober, sharp-eyed, still teasing, buried in occupation paperwork, missing her off-duty drinks.
5. **Building trust.** She leans on the player for relief convoys, clearing pirate and insurgent raids, and morale gifts (Choco Lava Cakes, fine spirits). These are her High-tier contracts.
6. **Resignation offer (80+).** With relationship 80+ and a player colony without an administrator, she says Entiaris runs well enough for a deputy, and offers to resign and run the player's colony. See file 10.

## Failure: the conquest fails

Applies when Inari is a Medium contact and the UAF operation against Entiaris fails.

| Case | Narrative | Effect |
|---|---|---|
| **A · Player fought and lost** | Her rivals blame her logistics projections and mock the setback. Having been given a second chance herself, she stands by the player. | −UAF standing (her enemies' spin), +Inari relationship |
| **B · Player took part (accepted or triggered it) but did not fight** | Both the UAF and Inari look foolish for backing an unreliable spacer. | −UAF standing, −Inari relationship |

## Settled questions

- The conquest starts from her dialogue; see above.
- Never conquered: she stays Medium and the 50+ administrator route stays open.
- She keeps High only as governor. As your administrator she stays a contact at your colony.
- Ideas that are not in the game: miners' grievances, Kanta's response, refugee policy.
