# UAFRoboQueenClaimMaxRepDisableifNeeded

_Quest line: Queen Aeria and Roboqueen / Max rep rewards (Queen, Novaeria) and Neuko core exchange · rules.csv row 1523 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueenClaimMaxRepDisableifNeeded`

## How it starts / trigger

- **Trigger:** `UAFCheckRoboQueenMaxRepBuyDisable`
- **Reached from:**
  - [UAFRoboQueenClaimMaxRepRespB](UAFRoboQueenClaimMaxRepRespB.md) (script: "FireBest UAFCheckRoboQueenMaxRepBuyDisable")

## Conditions and variables checked

```
$player.credits < $global.uafg_price
$id == uaf_roboqueen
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
SetTooltip UAFRoboQueenClaimMaxRepBuy ""Insufficient quantity of sector currency.""
SetEnabled UAFRoboQueenClaimMaxRepBuy false
```
