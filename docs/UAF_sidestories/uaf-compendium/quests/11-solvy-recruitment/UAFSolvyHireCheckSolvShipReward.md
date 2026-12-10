# UAFSolvyHireCheckSolvShipReward

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1461 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyHireCheckSolvShipReward`

## How it starts / trigger

- **Trigger:** `CheckSolvyHireableGate`
- **Reached from:**
  - [UAFSolvyHireGate](UAFSolvyHireGate.md) (script: "FireBest CheckSolvyHireableGate")

## Conditions and variables checked

```
!$global.SolverniaShipGET
```

Variables / flags checked: `$global.SolverniaShipGET`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFSolvyHireIntroduction "You must acquire the Solvernia-class Super Capital from Queen Aeria."
SetEnabled UAFSolvyHireIntroduction false
```
