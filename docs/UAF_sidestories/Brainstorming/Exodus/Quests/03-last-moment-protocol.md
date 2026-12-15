# 03 · Last Moment Protocol

> Source: story hook 3 (your version). Lore basis: [04-UAF-society.md](../04-UAF-society.md) §4 "Captured Neukos" (military Neukos wipe themselves, but may wait if they expect rescue; TT tears them apart to study). Status: draft event text. Names are placeholders.

## Summary

A military Neuko officer was captured when her frigate was disabled. Pirates are taking her to sell to Tri-Tachyon researchers. Her protocol says to wipe herself; she is holding it off because she believes someone is coming. The player has a few days to find her. The longer it takes, the closer she comes to the wipe, and the more Tri-Tachyon learns.

## Characters

| Name | Role |
|---|---|
| **Lieutenant Commander Rin** (Princess-class military Neuko, call sign "Bellflower") | Captured officer. Calm, dry, counts everything. |
| **Captain Oswin Tarr** | Her owner and squadron commander. Asks the player for help. |
| **Varga** | Pirate captain transporting her. Pragmatic, greedy. |
| **Dr. Imre Solace** | Tri-Tachyon researcher, the buyer. Polite and curious, not cruel, which is somehow worse. |

## Trigger

- Military bar event on New Aurora or Lunamun, or a UAF military contact mission.
- Requires UAF rep ≥ Welcoming (they wouldn't trust an outsider otherwise).
- Starts a **timer of 30 days** (tune for balance). Sets `$global.uaf_lastMoment_started` and `$global.uaf_lastMoment_daysLeft`.

## Stage 1 · The request

> Captain Tarr doesn't sit down. "My frigate *Bellflower* was boarded near the Caeli fringe four days ago. My crew got off in the escape pods. My Neuko stayed aboard to scuttle the ship, and the pirates took her before she finished."
>
> He slides a data slate across. A single short-range burst packet, repeating: three seconds of carrier signal, then silence, then three seconds again. "That's her. Military Neukos are supposed to wipe themselves the moment they're captured. She hasn't. That pulse means she's still holding, because she thinks we're coming. She will keep holding until she can't."

Options:
- *"Why can't the Navy go?"* → "Because the trail leads toward Ganchab. If a UAF fleet hits a Tri-Tachyon station, that's a war. You're not the Navy."
- *"I'll find her."* → Stage 2. Reward offered: credits, plus Tarr's personal gratitude.
- *"If she's going to wipe anyway, why risk it?"* → Tarr, very quietly: "Because she has three years of me in that memory. And because if she wipes too late, Tri-Tachyon gets everything." → Options repeat.

## Stage 2 · The trail

The burst packet acts as a rough beacon. The player tracks Varga's fleet through Caeli and the fringe. Possible steps (pick two):

- Questioning Los Scrappers at Los Scrapyard (credits or a fight).
- A derelict ship where Varga's crew dumped *Bellflower*'s stripped weapons.
- Intercepting Varga's resupply tanker.

Each step costs days. Every 10 days, the burst packet changes:

| Days left | Packet | Meaning |
|---|---|---|
| 30-21 | 3-second pulses | Holding steady. |
| 20-11 | 2-second pulses, irregular | Under diagnostics; resisting. |
| 10-1 | 1-second pulses | Wipe is close. |
| 0 | Silence | She wiped herself. → **Ending B** |

## Stage 3 · The handover

The player catches up with Varga at a rendezvous with Tri-Tachyon in the Caeli outer ring, near Ganchab Listening Post. Dr. Solace's ship is already alongside.

Options:
- *Attack both fleets* → TT rep loss, battle. Win → Stage 4.
- *Attack only Varga before TT arrives* (only if days left ≥ 15, i.e. the player was fast) → Stage 4, no TT rep loss.
- *Outbid Tri-Tachyon* (lots of credits) → Varga sells her to you. → Stage 4.
- *Board quietly with marines while they negotiate* (marine check) → Stage 4; on failure, battle with both.

## Stage 4 · The diagnostic rig

> They have her strapped into a portable diagnostic frame in the pirate ship's cargo bay, cables running from the port behind her ear to a Tri-Tachyon terminal. Her uniform jacket is gone, and one forearm is open to the frame, but her face is perfectly composed.
>
> Her eyes track to your boarding party, then to your insignia. Her voice comes out flat and precise.
>
> "Identify."

Options:
- *"Captain Tarr sent me. You're going home."* → she relaxes by one millimetre.

  > "Acknowledged. Diagnostics probe at forty-one percent of my secure partition. I estimate four minutes before they reach squadron codes." A pause. "I was going to wipe at ninety. Please disconnect me. Carefully. Then tell him I held."

  → **Ending A**.
- *"You can let go now. It's over."* → Rin, after a second: "Is that an order from my owner, or permission from you?" Player can clarify; if the player insists she wipe, she does, and thanks the player for the permission. → **Ending B**.
- *(If days left ≤ 5)* the rig has already gone further:

  > "Ninety-three percent. I'm sorry. I waited too long." Her eyes stay on you. "Please tell him I'm sorry."

  → The player can try to pull the cables fast (engineering/story point check): success = **Ending A** with damaged memory; failure = **Ending B**.

## Endings

| Ending | Result | Rewards |
|---|---|---|
| **A · Held** | Rin returns to Tarr with her memory intact. | Credits; UAF rep +; AER-1A rep + (if the player has met her). Tarr becomes a military contact. Rin may later ask for the player by name on a hard mission. |
| **B · Wiped** | Rin is returned blank. Tarr takes her home anyway. | Smaller reward. Later bar scene: Tarr teaching Rin how he takes his coffee, again. |
| **C · Lost to Tri-Tachyon** | Player was too slow, or lost the battle; Solace takes her. | UAF rep loss. Seeds a later TT plot: Tri-Tachyon has partial Neuko schematics. |

## Flags

`$global.uaf_lastMoment_started`, `$global.uaf_lastMoment_daysLeft`, `$global.uaf_lastMoment_ending` (A/B/C), `$global.uaf_lastMoment_ttHostile`.

## Open questions

- Should Ending C feed the "Operation Glass Mirror" idea from the Gemini brainstorm, or a separate TT Neuko-research storyline?
- Is the 30-day timer the right pace for this mod, or should it be shorter?
