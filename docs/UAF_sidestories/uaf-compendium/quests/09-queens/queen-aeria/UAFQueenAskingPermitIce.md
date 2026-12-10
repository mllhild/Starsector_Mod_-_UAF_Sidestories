# UAFQueenAskingPermitIce

_Quest line: Queen Aeria and Roboqueen / Queen Aeria conversations and Automata High Command access · rules.csv row 1206 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenAskingPermitIce`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFQueenAskPermit`.
- **Reached from:**
  - [UAFQueenAskPermit](UAFQueenAskPermit.md) (option: "Ask for access for the November Surplus Logistics")

## Conditions and variables checked

```
$option == UAFQueenAskPermit
PlayerHasCargo uaf_vanilla_ice_cream
```

Variables / flags checked: `$option`

Condition commands: `PlayerHasCargo`

## Text shown

> "Ah, you're still interested in the accessing the surplus market? Well, my offer still stands." Aeria glinted her perfect smile at you. Oddly enough, it reminded you of the picture and the ice cream cone. They both shined in the same delightful way. 
>
> "Just so you know, I only have jurisdiction over November access. If you're after the Automata Division's gear, you'll have to consult to AER-1A on Lunamun. We aren't the same person, after all.
>
> "I may be the Permaisuri, but I always give a special degree of autonomy to the special Neukos on our little moon. I'm sure you can win them over as well." The Queen continued reading and signing her various documents.

## Images shown

_No image change._

## Player options

- **"Offer her the Queen's Gambit"** (`UAFQueenPermitAskIceCream`)
  - Leads to: [UAFQueenAskingPermitIceResponse](UAFQueenAskingPermitIceResponse.md)
  - Availability: always shown
- **"Nevermind"** (`UAFQueenAskDone`)
  - Leads to: [UAFQueenAskingPermitDone](UAFQueenAskingPermitDone.md)
  - Availability: always shown

## Full script

```
(empty)
```
