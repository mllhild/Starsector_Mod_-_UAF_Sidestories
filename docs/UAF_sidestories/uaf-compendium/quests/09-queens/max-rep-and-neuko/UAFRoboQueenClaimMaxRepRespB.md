# UAFRoboQueenClaimMaxRepRespB

_Quest line: Queen Aeria and Roboqueen / Max rep rewards (Queen, Novaeria) and Neuko core exchange · rules.csv row 1522 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueenClaimMaxRepRespB`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFRoboQueenClaimMaxRepCont1`.
- **Reached from:**
  - [UAFRoboQueenClaimMaxRepResp](UAFRoboQueenClaimMaxRepResp.md) (option: ""Continue"")

## Conditions and variables checked

```
$option == UAFRoboQueenClaimMaxRepCont1
$id == uaf_roboqueen
```

Variables / flags checked: `$id`, `$option`

## Text shown

> "The Novaeria-class Command Dreadnought, there's nothing like it anywhere in the Sector. Its the only Auroran super capital constructed on this side of the mirror universe.  It was commissioned into service a few cycles ago but unfortunately, the Permaisuri have forbid me from taking active role in the Navy and requested me to simply stay here, for now." she pauses momentarily as her finger points towards a big mountain range not far from the command center. 
>
> "The Novaeria was scheduled for a complete overhaul and upgrade soon. A new type of Neuko bot will be integrated into the ship's systems and serve as an extension of my will, however she is not ready yet and currently under development. For $global.uafg_price credits, I will allow you to requisition this ship to your command. I'm sure this would be beneficial to both of us as that also allow us to gather combat data and improve on our next iteration of the dreadnought.
>
> So, what do you think - starfarer?"
>
> OOC // Temporary end-game ship purchase offer for player, this will be removed when the mod's campaign is ready.

## Images shown

_No image change._

## Player options

- **"Buy it for $global.uafg_price credits."** (`UAFRoboQueenClaimMaxRepBuy`)
  - Leads to: [UAFRoboQueenClaimMaxRepRespBuy](UAFRoboQueenClaimMaxRepRespBuy.md)
  - Availability:
    - set disabled by [UAFRoboQueenClaimMaxRepDisableifNeeded](UAFRoboQueenClaimMaxRepDisableifNeeded.md) when `$player.credits < $global.uafg_price; $id == uaf_roboqueen`
    - tooltip: ""
- **""Maybe next time.""** (`UAFRoboQueenClaimMaxRepReject`)
  - Leads to: [UAFRoboQueenClaimMaxRepRespCancel](UAFRoboQueenClaimMaxRepRespCancel.md)
  - Availability: always shown

Also runs: `FireBest UAFCheckRoboQueenMaxRepBuyDisable` → [UAFRoboQueenClaimMaxRepDisableifNeeded](UAFRoboQueenClaimMaxRepDisableifNeeded.md)

## Full script

```
UAFReputationRewards SHOW_SHIP
FireBest UAFCheckRoboQueenMaxRepBuyDisable
```
