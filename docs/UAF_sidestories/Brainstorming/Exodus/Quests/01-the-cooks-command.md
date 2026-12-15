# 01 · The Cook's Command

> Source: story hook 1 (your version). Lore basis: [04-UAF-society.md](../04-UAF-society.md) §1 "Legal status" (crews electing a Neuko captain) and "Memory, resale and inheritance". Status: draft event text. Names are placeholders.

## Summary

A UAF destroyer limps out of a battle with its captain and first officer dead. The crew has elected the captain's Neuko to command. She was his cook, his property and his beloved, and she has no idea how to run a warship. The player escorts the ship home, helps her through one more fight, and then speaks at the naval hearing that decides whether she keeps the command or goes back to the captain's family.

## Characters

| Name | Role |
|---|---|
| **Sumire** (Courtesan-class Neuko, cook) | Acting captain. Cheerful, apologetic, grieving underneath. Still cooks for the bridge crew between orders. |
| **Captain Aldous Merrow** (dead) | Her owner. Middle-aged, career officer, loved her openly. |
| **Chief Petty Officer Dagny Holt** | Senior surviving NCO. Proposed the vote. Backs Sumire fiercely, but does the real tactical work. |
| **Ilse Merrow** | The captain's adult daughter and heir. Sumire is now legally hers. |
| **Commodore Lyora** (mod character) | Presides over the hearing at New Aurora. Can be swapped for any UAF flag officer. |

## Trigger

- Player is in Aoi or Caeli, or in hyperspace within a few light-years of them.
- Player is not hostile to the UAF.
- Spawns a damaged UAF destroyer (UAFS *Kestrela*, any Auroran destroyer hull) with a distress beacon and 2-3 escorting frigates, all at low CR.
- One-time event. Sets `$global.uaf_cookCommand_started`.

## Stage 1 · The hail

> The distress beacon resolves into an Auroran destroyer bleeding atmosphere from three hull breaches, her escort frigates holding a ragged screen around her. The comm channel opens before you can hail.
>
> The face on the screen is not an officer's. It belongs to a Neuko in a white apron over a naval jacket two sizes too large, captain's insignia pinned crookedly to the collar. Flour still dusts one sleeve.
>
> "Oh! A real captain! Thank goodness. This is the UAFS *Kestrela*, acting captain... Sumire. I'm very sorry, I don't know the proper greeting. Captain Merrow always did the talking." She glances off-screen, and a gruff voice mutters something. "Right, yes. We were ambushed by Remnants near the Abyss shore. The captain and the first officer are... they're gone. The crew voted. I didn't ask them to."

Options:
- *"You're in command? A cook?"* → Holt cuts in: "She's the captain's Neuko, she has his access codes and the crew trusts her. That's more than anyone else left aboard." Continue.
- *"I'll escort you home."* → Stage 2.
- *"Transfer supplies and repair crews."* (costs supplies) → CR boost, then Stage 2.
- *"Not my problem."* → End. Small UAF rep loss if the player later hears the ship was lost (news entry).

## Stage 2 · The road home

The player's fleet escorts *Kestrela* toward New Aurora. Halfway there, a Los Scrappers salvage fleet (or Kanta's pirates) moves in on the wounded ship.

> "Captain, there are ships approaching, and they aren't answering politely." Sumire's voice wobbles, then steadies. "Chief Holt says I need to choose how we fight. I've only ever chosen dinner menus. What would you do?"

This mirrors the mod's **Neuko Mode** hullmods: the player picks her combat personality for the battle.

| Option | Her personality | Note |
|---|---|---|
| *"Stay behind me and keep your shields up."* | Cautious | Safest. *Kestrela* survives the fight. |
| *"Hold the line with your escorts."* | Steady | Normal. |
| *"Hit them hard before they hit you."* | Aggressive | Risk of losing *Kestrela*. |
| *"Do whatever the Captain would have done."* | Reckless | She charges in, as Merrow always did. High risk; if she survives, Holt calls it "the bravest stupid thing I've ever seen". |

Battle with *Kestrela* and escorts as allies.

- If *Kestrela* is destroyed → **Ending C**.
- Otherwise, after the battle:

> Sumire comes back on the channel holding a tray. "Everyone on the bridge hasn't eaten since the ambush. I made rice balls. I'm sorry they're shaped badly, my hands were shaking." She sets the tray down out of frame. "The Captain liked them shaped badly. He said it meant I was in a hurry for him."

## Stage 3 · The hearing at New Aurora

On arrival, the Navy convenes an inquiry. Two questions: does Sumire keep acting command, and does she go to Ilse Merrow as part of the estate?

> The hearing room is small and plain. Sumire sits on the witness bench with her hands folded on her apron, captain's insignia removed and laid on the table in front of her. Across the room, a young woman in mourning grey keeps her eyes on the Neuko, not on the officers.
>
> "Captain," Commodore Lyora says to you, "you escorted the *Kestrela* in. The crew's vote was unusual but lawful. The Neuko is property of the Merrow estate. I want your assessment before I rule."

Options:
- *"She fought well. Let her keep the ship until a replacement is assigned."* (requires Stage 2 won without *Kestrela* falling below a damage threshold, or the player has rep ≥ Welcoming) → Lyora agrees, with Holt as acting XO.
- *"She belongs with the Merrow family."* → Ilse inherits her.
- *"Ask Sumire what she wants."* → She looks at Ilse for a long moment.

  > "I was the Captain's. Now I am Miss Ilse's. If Miss Ilse wants me home, I'll come home and cook for her the way I cooked for him." A pause. "But the crew cast a vote for me, and some of them still haven't eaten properly. May I stay until they have a real captain?"

  → Ilse decides. If the player spent supplies in Stage 1 or chose Cautious/Steady, Ilse lets her stay (Ending A); otherwise she takes her home (Ending B).

## Endings

| Ending | Result | Rewards |
|---|---|---|
| **A · The cook's command** | Sumire keeps *Kestrela* until a new captain is appointed, then returns to Ilse. | UAF rep +; Sumire becomes a Low military contact for a while ("the *Kestrela* is in the area, would you like dinner?"). |
| **B · Home** | Sumire goes back to the Merrow household. | UAF rep +; Ilse sends a box of pastries and a hand-written recipe card (UAF confection item). |
| **C · Lost** | *Kestrela* is destroyed in Stage 2. | Small UAF rep loss. Later bar rumour: "a cook captained a destroyer for six days". |

## Flags

`$global.uaf_cookCommand_started`, `$global.uaf_cookCommand_personality` (cautious/steady/aggressive/reckless), `$global.uaf_cookCommand_ending` (A/B/C).

## Open questions

- Should Sumire be offered to the player later (e.g. if Ilse can't afford the estate's debts), or is that too close to hook 2?
- Is a Courtesan-class Neuko right, or should a cook be a delta-core Neuko? A delta can't plausibly command a destroyer, so a Courtesan felt better.
