# UAFQueenClaimMaxRepDisableifNeeded2SP

_Quest line: Queen Aeria and Roboqueen / Max rep rewards (Queen, Novaeria) and Neuko core exchange · rules.csv row 1513 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenClaimMaxRepDisableifNeeded2SP`

## How it starts / trigger

- **Trigger:** `UAFCheckQueenMaxRepBuyDisable2`
- **Reached from:**
  - [UAFQueenClaimMaxRepRespB2](UAFQueenClaimMaxRepRespB2.md) (script: "FireBest UAFCheckQueenMaxRepBuyDisable2")

## Conditions and variables checked

```
!UAFPlayerFleet checkStoryPoint 3
$id == uaf_queen
```

Variables / flags checked: `$id`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFQueenClaimMaxRepBuy2 "You do not have enough story points."
SetEnabled UAFQueenClaimMaxRepBuy2 false
```
