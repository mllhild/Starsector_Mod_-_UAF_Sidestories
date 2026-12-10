# UAFQueenClaimMaxRepRespB

_Quest line: Queen Aeria and Roboqueen / Max rep rewards (Queen, Novaeria) and Neuko core exchange · rules.csv row 1501 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenClaimMaxRepRespB`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFQueenClaimMaxRepCont1`.
- **Reached from:**
  - [UAFQueenClaimMaxRepResp](UAFQueenClaimMaxRepResp.md) (option: ""Continue."")

## Conditions and variables checked

```
$option == UAFQueenClaimMaxRepCont1
$id == uaf_queen
```

Variables / flags checked: `$id`, `$option`

## Text shown

> "May I present to you, the Solvernia class dreadnought. The crown jewel of our navy. I'm offering you a chance to pilot this warship in return for at least $global.uafg_price. It's a tall order but I assure you, she is worth every penny you invested on her." Aeria said while showing the ship's data via a holographic display. "Unfortunately 'she' doesn't come with it, sorry to disappoint you hehe. I bet you're hoping to have her in your fleet right? I'm afraid that time hasn't come yet." 
>
> OOC // Temporary end-game ship purchase offer for player, this will be removed when the mod's campaign is ready.

## Images shown

_No image change._

## Player options

- **"Buy it for $global.uafg_price credits"** (`UAFQueenClaimMaxRepBuy`)
  - Leads to: [UAFQueenClaimMaxRepRespBuy](UAFQueenClaimMaxRepRespBuy.md)
  - Availability:
    - set disabled by [UAFQueenClaimMaxRepDisableifNeeded](UAFQueenClaimMaxRepDisableifNeeded.md) when `$player.credits < $global.uafg_price; $id == uaf_queen`
    - tooltip: "You do not have enough credits."
- **""Maybe next time.""** (`UAFQueenClaimMaxRepReject`)
  - Leads to: [UAFQueenClaimMaxRepRespCancel](UAFQueenClaimMaxRepRespCancel.md)
  - Availability: always shown

Also runs: `FireBest UAFCheckQueenMaxRepBuyDisable` → [UAFQueenClaimMaxRepDisableifNeeded](UAFQueenClaimMaxRepDisableifNeeded.md)

## Full script

```
UAFReputationRewards SHOW_SHIP
FireBest UAFCheckQueenMaxRepBuyDisable
```
