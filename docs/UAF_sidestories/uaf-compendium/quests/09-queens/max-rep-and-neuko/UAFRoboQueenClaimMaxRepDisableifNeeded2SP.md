# UAFRoboQueenClaimMaxRepDisableifNeeded2SP

_Quest line: Queen Aeria and Roboqueen / Max rep rewards (Queen, Novaeria) and Neuko core exchange · rules.csv row 1533 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueenClaimMaxRepDisableifNeeded2SP`

## How it starts / trigger

- **Trigger:** `UAFCheckRoboQueenMaxRepBuyDisable2`
- **Reached from:**
  - [UAFRoboQueenClaimMaxRepRespB2](UAFRoboQueenClaimMaxRepRespB2.md) (script: "FireBest UAFCheckRoboQueenMaxRepBuyDisable2")

## Conditions and variables checked

```
!UAFPlayerFleet checkStoryPoint 3
$id == uaf_roboqueen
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
SetTooltip UAFRoboQueenClaimMaxRepBuy2 "You do not have enough story points."
SetEnabled UAFRoboQueenClaimMaxRepBuy2 false
```
