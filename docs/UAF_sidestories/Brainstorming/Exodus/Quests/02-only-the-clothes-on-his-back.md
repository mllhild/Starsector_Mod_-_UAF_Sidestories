# 02 · Only the Clothes on His Back

> Source: story hook 2 (your version). Lore basis: [04-UAF-society.md](../04-UAF-society.md) §1 "Who owns them" (middle-class men going into debt for Neukos), "Legal status" (Neukos are property), §4 "Core Worlders" (Vermilion is Independent on paper). Status: draft event text. Names are placeholders.

## Summary

A clerk went into debt to buy the Neuko he fell in love with. The debt has been sold to collectors, and under UAF law the Neuko is his only asset worth seizing. With collectors at his door, he asks the player to get the two of them off-planet with nothing but the clothes on their backs. The player has to decide where they go, and whether to fight, pay or talk their way past the collectors.

## Characters

| Name | Role |
|---|---|
| **Teodor Lanning** | Middle-class port clerk on New Aurora. Gentle, desperate, ashamed. |
| **Hana** (Princess-class Neuko) | His Neuko. Calm, loyal, and quietly prepared to sacrifice herself. |
| **Madame Corvine** | Head of the collection agency, Corvine & Daughters. Polite, cold, entirely legal. |
| **Collector fleet** | Licensed repo ships (armed freighters and a couple of frigates). |

## Trigger

- Bar event on New Aurora (or Nur).
- Player not hostile to the UAF; player has at least one empty passenger berth (or any free crew space).
- Sets `$global.uaf_cloak_started`.

## Stage 1 · The bar

> A man in a rumpled clerk's uniform sits at the far end of the bar, untouched drink in front of him. Beside him, a Neuko in a plain grey dress keeps one hand resting on his arm, the way you'd steady someone on a moving deck.
>
> When you sit down, he flinches, then looks at your captain's insignia and leans in. "You have a ship. Do you have room for two? Tonight. We can't pay you. They took the account this morning."

Options:
- *"Who's 'they'?"* → Stage 2.
- *"I don't do charity."* → Hana speaks: "Captain, he isn't asking for charity. He's asking for time." (option to leave; event ends, see Ending E)

## Stage 2 · The story

> "Three years ago I met her in a tea house on the waterfront. She belonged to the owner. I visited every evening for eight months." He laughs without humour. "A clerk's salary doesn't buy a Princess-class Neuko. I took a loan. Then another loan to pay that loan. Last month the bank sold the debt to Corvine & Daughters."
>
> Hana says, very evenly, "I am the only thing he owns that is worth the debt. Under the law, they may take me and sell me to settle it. My memory would be cleared in the sale."
>
> "I won't let them," Teodor says. "We'll go somewhere they can't follow."

Options:
- *"Where do you want to go?"* → Stage 3.
- *"Could you just pay it off?"* → Shows the sum (scales with player level, e.g. 150k-300k credits). Option *Pay the debt* → **Ending A**.
- *"Let me talk to the collectors first."* → Stage 4 (negotiation) before departure.

## Stage 3 · Choosing a destination

> "Anywhere outside UAF law," Teodor says. Hana looks at you rather than at him. "Captain, please choose carefully. There are places in the Sector where they would burn me in the street."

| Destination | Notes |
|---|---|
| **Vermilion** | Independent on paper, so Corvine's UAF repossession warrant has no force there, yet still in the middle of UAF space. Safest. → Stage 5 then **Ending B**. |
| **A Core World** (e.g. a Hegemony or Luddic world) | Hana would be illegal and hated there. If chosen, Hana privately asks the player to reconsider. If insisted, → Stage 5 then **Ending D**. |
| **Join the player's fleet** | Teodor offers to work as crew, Hana as his helper. → Stage 5 then **Ending C**. |

## Stage 4 · The collectors (optional)

> Madame Corvine receives you in a spotless office overlooking the port. "Captain. I assume you're here about Mr. Lanning's asset. Everything is in order: the warrant, the valuation, the buyer. A noble house on Favonius has already made an offer for her."

Options:
- *Pay the debt* → **Ending A**.
- *Negotiate a payment plan* (requires rep ≥ Favorable with UAF or a persuasion/story point) → Corvine agrees to monthly payments. → **Ending A** (reduced cost, delivered over time).
- *"Call off your ships or lose them."* → Corvine smiles. "My ships are licensed, Captain. Firing on them is piracy." Go to Stage 5; fighting costs UAF rep.
- *Leave* → Stage 3.

*Optional AER-1A touch:* if the player has met AER-1A, Corvine adds, slightly puzzled, "Odd. The Favonius buyer withdrew an hour ago, and the bank has offered to restructure. I don't usually see this kind of luck." The player can then settle peacefully at half cost.

## Stage 5 · The getaway

The player leaves the system with Teodor and Hana aboard. A Corvine & Daughters repo fleet intercepts at the jump point.

> "Captain, you are carrying property subject to a lawful warrant. Hand over the Neuko and you may proceed."

Options:
- *Fight* → UAF rep loss (licensed ships), battle. Win → continue to destination.
- *Bribe the repo captain* → credits.
- *Outrun them* (requires faster fleet; Sustained Burn check).
- *Hand Hana over* → Hana: "It's all right, Teodor. Please don't look." → **Ending E**.

## Endings

| Ending | Result | Rewards |
|---|---|---|
| **A · Debt paid** | They stay on New Aurora. Teodor slowly pays the player back (small monthly credits), or not. | UAF rep +; Teodor becomes a Very Low trade contact at the port. |
| **B · Vermilion** | They settle on Vermilion. Teodor finds clerk work at the UAF Embassy, of all places. | Hana sends the player a message every few months. Small UAF rep loss if the player fought the repo fleet. |
| **C · Crew** | Both join the player's fleet. | +1 crew; Hana can later be offered as a (non-combat) officer or administrator with a modest skill. |
| **D · Core World** | Weeks later, a news item: a Neuko was destroyed by a Luddic mob; her owner was arrested. | None. Bleak ending; UAF rep loss when the UAF hears of it. |
| **E · Repossessed** | Hana is taken and wiped. Teodor remains at the bar. | Later, the player can find Hana at a Favonius noble house; she doesn't recognise him or the player. |

## Flags

`$global.uaf_cloak_started`, `$global.uaf_cloak_destination` (vermilion/core/fleet), `$global.uaf_cloak_ending` (A-E), `$global.uaf_cloak_foughtRepo`.

## Open questions

- Is Corvine & Daughters a UAF firm, or tied to a noble house the player meets elsewhere (e.g. the Jac-Kal family from the Inari lines)?
- Should Ending E allow a later rescue or buy-back from the Favonius noble house?
