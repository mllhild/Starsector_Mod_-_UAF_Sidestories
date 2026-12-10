# UAFQueenClaimMaxRepDisableifNeeded2

_Quest line: Queen Aeria and Roboqueen / Max rep rewards (Queen, Novaeria) and Neuko core exchange · rules.csv row 1512 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenClaimMaxRepDisableifNeeded2`

## How it starts / trigger

- **Trigger:** `UAFCheckQueenMaxRepBuyDisable2`
- **Reached from:**
  - [UAFQueenClaimMaxRepRespB2](UAFQueenClaimMaxRepRespB2.md) (script: "FireBest UAFCheckQueenMaxRepBuyDisable2")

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
SetTooltip UAFQueenClaimMaxRepBuy2 "You do not have enough credits."
SetEnabled UAFQueenClaimMaxRepBuy2 false
```
