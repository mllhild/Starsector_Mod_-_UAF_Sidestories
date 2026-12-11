# 07 · Upgrade Chain 3: the Entiaris governorship

> Source: Gemini lines 33–52, 84–108, 140–160, 631–635 (user rules), 704–713. Status: draft. The conquest itself is the least designed part; see open questions.

## Summary

When the UAF takes **Entiaris** from the pirates, Inari's rivals push her into the governorship expecting her to fail. She sobers up and sets out to make sure Entiaris does not become another abandoned hulk. Governing it makes her a **High** importance contact and earns the **Stability +1** bonus she brings if she later becomes the player's administrator.

## Lore anchor

Canon (descriptions.csv): Entiaris was one of the UAF's first colonies, a mining outpost. Too few personnel to vet refugees; only Federation officers in charge, refugees kept in poor conditions; miners revolted with backing from Kanta's pirates and the UAF abandoned it. Pirates use it as their headquarters in Federation space. The Federation moved mining to Nur.

This makes the governorship a direct test of whether she repeats the old mistake.

## Requirements

- Inari is a **Medium** contact (Chains 1 and 2 done) and still `contact`.
- Entiaris changes owner to the UAF, by the player's invasion, a UAF Nexerelin invasion, or (if added) a dedicated quest (see open questions).
- If Inari was already recruited, use file 10 instead.

## Sequence

1. **Conquest.** Entiaris falls to the UAF. Post-conquest it is unstable, shipping is disrupted, infrastructure damaged.
2. **The exile appointment.** Within a few days she vanishes from UAF bars. Bar rumour or comm message: her rivals have "promoted" her straight into the fire. Her recall order: *"Report to Entiaris immediately; bring your own ledger."*
3. **Instatement.** She becomes acting governor. She trades her barstool for a fortified administrative bunker, rations imports, reopens shipping lanes and forces local industry back to work (in game: Accessibility +10, Production +1 on Entiaris). Importance → **High**. `$global.uaf_inari_governedEntiaris = true`.
4. **Visiting her office.** Sober, sharp-eyed, still teasing, buried in occupation paperwork, missing her off-duty drinks.
5. **Building trust.** She leans on the player for relief convoys, clearing pirate and insurgent raids, and morale gifts (Choco Lava Cakes, fine spirits). These are her High-tier contracts.
6. **Resignation offer (80+).** With relationship 80+ and a player colony without an administrator, she says Entiaris runs well enough for a deputy, and offers to resign and run the player's colony. See file 10.

## Failure: the conquest fails

Applies when Inari is a Medium contact and the UAF operation against Entiaris fails.

| Case | Narrative | Effect |
|---|---|---|
| **A · Player fought and lost** | Her rivals blame her logistics projections and mock the setback. Having been given a second chance herself, she stands by the player. | −UAF standing (her enemies' spin), +Inari relationship |
| **B · Player took part (accepted or triggered it) but did not fight** | Both the UAF and Inari look foolish for backing an unreliable spacer. | −UAF standing, −Inari relationship |

## Open questions

- **How does the conquest start?** The brainstorm only covers its failure. Suggest an actual Chain 3 quest: Inari lobbies the Admiralty for a strike on Entiaris and asks the player to scout, raid the defences, or lead the invasion.
- If Entiaris is never conquered, she stays a Medium contact and the 50+ admin path applies (file 10).
- The "governing Entiaris" phase has no concrete missions yet. Ideas are in the missing-quests list (miners' grievances, Kanta's response, refugee policy).
- Does she keep her High importance when the player later hires her away? Presumably the contact ends.
