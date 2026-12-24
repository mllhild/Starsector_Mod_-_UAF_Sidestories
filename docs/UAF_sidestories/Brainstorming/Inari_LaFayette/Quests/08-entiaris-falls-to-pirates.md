# 08 · Entiaris falls to pirates

> Source: Gemini lines 640–656 (user rules) and 715–731. Status: **in the game** (UAF Sidestories 0.7.0, 2026-12-24). The section "In the mod" says what the game does; the event text below it is the design draft, and the game uses shorter versions of it.

## Summary

In vanilla plus Nexerelin, Entiaris easily flips back to pirates. When it does while Inari is governing it, she ends up in the **Entiaris colony prison**. If she was the player's administrator there, she disappears from the administrator list until rescued. The player can raid, bribe, or retake the planet. The result depends on who owned Entiaris before.

## In the mod

- It applies to **any** faction that takes Entiaris while Inari runs it, not only pirates. She goes to the colony prison and leaves your administrator list.

| Rescue | Cost |
|---|---|
| Bribe the warden | 100,000 credits + 1 story point |
| Raid the prison | 200 marines, about 40 are lost; −10 with the pirates |
| Take Entiaris back | An invasion |

- **She was your administrator:** she is your administrator again, and back at her desk on Entiaris if you retook it.
- **She was the UAF's governor:** a Medium contact on New Aurora, or governor again if the UAF retakes the planet.

## Trigger

- Entiaris changes owner to pirates (or anyone else who is neither you nor the UAF).
- Inari is its governor (UAF) or its administrator (player).
- `$global.uafss_inari_state = prisoner`; remove her from the player's admin roster if needed.
- Notify the player (intel entry): "Former governor of Entiaris taken prisoner."

## Rescue options

| Route | If Entiaris was the **player's** | If Entiaris was the **UAF's** |
|---|---|---|
| **1 · Ground raid on the prison** | Inari back as player administrator | Inari returns to New Aurora as a **Medium** contact |
| **2 · Story point + bribes** (corrupt the pirate wardens) | Inari back as player administrator | Inari returns to New Aurora as a **Medium** contact |
| **3 · Re-conquer Entiaris** | Inari back as administrator and **automatically reassigned to Entiaris** | Retaken for the UAF: she is **reinstated as governor** (High) |

## Draft beats

- **Raid:** the raid menu on Entiaris gets a special target, "Colony prison". Success shows Inari in a cell, thinner, uniform torn, still managing a joke about the food service.
- **Bribe:** at the bar or through a market option, a warden names a price. Costs credits plus one story point. Inari is smuggled out in a cargo crate.
- **Re-conquest:** on invasion success she is found in the cells, and the appointment happens automatically.

## Settled questions

- Your administrator on another colony is not affected.
- There is no time limit; she waits in the cell.
- The same rules apply to every conqueror.
- If you take a formerly UAF-held Entiaris yourself while she is a prisoner, use the bribe or the raid to get her out.
