# 03 · The ruin spiral

> Source: Gemini lines 314–321 (user rules) and 399–409. Also reached from Upgrade Chain 1 failure (file 05). Status: draft.

## Summary

If Bar Event 1 fails, Inari gets one more, worse contract. Success makes her a **Very Low** contact. A second failure ends her career: each later bar visit shows her further down, until the player can take her aboard as plain crew.

Content note for final writing: the user's design implies she ends up selling her body to pay debts. Keep it implied, as the user wrote it.

## Stage 1 · Cooldown

- Trigger: Bar Event 1 failed or abandoned.
- Inari disappears from UAF bars for **30–60 days** while she covers the loss from her stipend.
- `$global.uaf_inari_state = downtrodden`, `$global.uaf_inari_fail_bar1 = 1`.

## Stage 2 · Second-chance contract

> The confident, teasing veneer is frayed. Her coat is rumpled, her drink is the cheapest rotgut on the menu, and the contract she slides over is a desperate, low-margin recovery or smuggling run to plug a hole in her ledgers.

| Result | Effect |
|---|---|
| Success | She quietly thanks you for pulling her back from the brink. **Very Low contact** (trade, smuggling). Can climb via Chain 1. |
| Fail or abandon | Stage 3. Contact permanently impossible. |

## Stage 3 · Final spiral (repeating bar glimpses)

Each visit to a UAF bar shows one step, in order:

1. Out of uniform, worn civilian clothes, debt collectors hounding her.
2. Hollow-eyed in the darkest corner, having sold her family heirlooms and her commission.
3. Bruised and exhausted; the implication is that she has sold her dignity and her body to clear the last debts.

`$global.uaf_inari_state = ruined`.

## Stage 4 · Final Mercy

After the last glimpse, a new option appears:

> "You don't belong in this gutter. Come aboard my ship. I always have room for another set of hands."

**Effect:** Inari joins as **+1 crew**. Her officer career and contact role are over. `$global.uaf_inari_state = crew`.

## Also reached from

- **Upgrade Chain 1 failure** (file 05): she ends up in a UAF stockade or stranded on Entiaris, and the Final Mercy scene happens in that location's bar.

## Open questions

- +1 crew is a token reward. Is she a named crew member anywhere afterward (a later line, an event)? See missing-quests list.
- Can the player refuse or ignore the Final Mercy? If so, what is her end state?
- Is there a way out of the spiral other than crew (for example, the player paying her debts at Stage 3)?
