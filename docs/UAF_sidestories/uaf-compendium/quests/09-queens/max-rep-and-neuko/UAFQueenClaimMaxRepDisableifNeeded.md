# UAFQueenClaimMaxRepDisableifNeeded

_Quest line: Queen Aeria and Roboqueen / Max rep rewards (Queen, Novaeria) and Neuko core exchange · rules.csv row 1502 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenClaimMaxRepDisableifNeeded`

## How it starts / trigger

- **Trigger:** `UAFCheckQueenMaxRepBuyDisable`
- **Reached from:**
  - [UAFQueenClaimMaxRepRespB](UAFQueenClaimMaxRepRespB.md) (script: "FireBest UAFCheckQueenMaxRepBuyDisable")

## Conditions and variables checked

```
$player.credits < $global.uafg_price
$id == uaf_queen
```

Variables / flags checked: `$global.uafg_price`, `$id`, `$player.credits`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFQueenClaimMaxRepBuy "You do not have enough credits."
SetEnabled UAFQueenClaimMaxRepBuy false
```
