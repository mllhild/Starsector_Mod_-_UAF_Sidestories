# 03 · The ruin spiral

> Source: Gemini lines 314–321 (user rules) and 399–409. Also reached from Upgrade Chain 1 failure (file 05). Status: **in the game** (UAF Sidestories 0.7.0, 2026-12-24). The section "In the mod" says what the game does; the event text below it is the design draft, and the game uses shorter versions of it.

## Summary

If Bar Event 1 fails, Inari gets one more, worse contract. Success makes her a **Very Low** contact. A second failure ends her career: each later bar visit shows her further down, until the player can take her aboard as plain crew.

Content note for final writing: the user's design implies she ends up selling her body to pay debts. Keep it implied, as the user wrote it.

## In the mod

- **Start:** the first contract failed or was abandoned, or you declined twice. She vanishes for 30 to 60 days.
- **Second chance:** a smuggling run, 35 days, 12,000 credits. Success makes her a **Very Low** contact; failure starts the glimpses.
- **Glimpses:** three bar scenes, at least 20 days apart. Between them she drifts from one UAF bar to another. After a failed Upgrade Chain 1 she is pinned in one bar and already at the third glimpse.

At the third glimpse you choose:

| Choice | Result |
|---|---|
| **Final Mercy** | She joins as +1 crew. Talk to her on the Fleet tab, Ship Crew channel ([Fleet Conversations](../../../Fleet-Conversations.md)). |
| **Pay her debts** (500,000 credits + 5 story points) | Back to a **Very Low** contact. If you carry the brass nameplate you can give it back (+10). Nia thanks you later (+10 Nia). |
| **Walk away** | After 60 days Nia mentions a missing friend. After 365 days the ending **"Fox 177013"**. |

## Stage 1 · Cooldown

- Trigger: Bar Event 1 failed or abandoned.
- Inari disappears from UAF bars for **30–60 days** while she covers the loss from her stipend.
- `$global.uafss_inari_state = downtrodden`, `$global.uafss_inari_failBar1 = 1`.

## Stage 2 · Second-chance contract

> The confident, teasing veneer is frayed. Her coat is rumpled, her drink is the cheapest rotgut on the menu, and the contract she slides over is a desperate, low-margin recovery or smuggling run to plug a hole in her ledgers.

| Result | Effect |
|---|---|
| Success | She quietly thanks you for pulling her back from the brink. **Very Low contact** (trade, smuggling). Can climb via Chain 1. |
| Fail or abandon | Stage 3. She is only a contact again if you pay her debts. |

## Stage 3 · Final spiral (repeating bar glimpses)

Each visit to a UAF bar shows one step, in order:

1. Out of uniform, worn civilian clothes, debt collectors hounding her.
2. Hollow-eyed in the darkest corner, having sold her family heirlooms and her commission.
3. Bruised and exhausted; the implication is that she has sold her dignity and her body to clear the last debts.

`$global.uafss_inari_state = ruined`, `$global.uafss_inari_glimpse` = 0 to 3.

## Stage 4 · Final Mercy

After the last glimpse, a new option appears:

> "You don't belong in this gutter. Come aboard my ship. I always have room for another set of hands."

**Effect:** Inari joins as **+1 crew**. Her officer career and contact role are over. `$global.uafss_inari_state = crew`.

## Also reached from

- **Upgrade Chain 1 failure** (file 05): she ends up in a UAF stockade or stranded on Entiaris, and the Final Mercy scene happens in that location's bar.

## Settled questions

- Crew Inari has her own conversations with the bosun on the Ship Crew channel, and Nia and Alexandra react to what happened to her.
- Refusing the Final Mercy is the "walk away" row above.
- Paying her debts is the other way out.
