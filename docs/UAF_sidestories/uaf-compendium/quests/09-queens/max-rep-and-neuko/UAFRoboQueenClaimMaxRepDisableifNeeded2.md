# UAFRoboQueenClaimMaxRepDisableifNeeded2

_Quest line: Queen Aeria and Roboqueen / Max rep rewards (Queen, Novaeria) and Neuko core exchange · rules.csv row 1532 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueenClaimMaxRepDisableifNeeded2`

## How it starts / trigger

- **Trigger:** `UAFCheckRoboQueenMaxRepBuyDisable2`
- **Reached from:**
  - [UAFRoboQueenClaimMaxRepRespB2](UAFRoboQueenClaimMaxRepRespB2.md) (script: "FireBest UAFCheckRoboQueenMaxRepBuyDisable2")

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
SetTooltip UAFRoboQueenClaimMaxRepBuy2 ""Insufficient quantity of sector currency.""
SetEnabled UAFRoboQueenClaimMaxRepBuy2 false
```
