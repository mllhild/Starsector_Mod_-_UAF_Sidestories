# UAFSolvyHireCheckDonuts

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1470 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyHireCheckDonuts`

## How it starts / trigger

- **Trigger:** `CheckSolvyHireable`
- **Reached from:**
  - [UAFSolvyHireIntroductionProveYourself](UAFSolvyHireIntroductionProveYourself.md) (script: "FireBest CheckSolvyHireable")

## Conditions and variables checked

```
!PlayerHasCargo uaf_bakery_product_2 3000
```

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFSolvyRecruitHaveReq "You do not have enough donuts. Total of 3000 donuts are needed."
SetEnabled UAFSolvyRecruitHaveReq false
```
