# UAFSolvyHireCheckSP

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1469 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyHireCheckSP`

## How it starts / trigger

- **Trigger:** `CheckSolvyHireable`
- **Reached from:**
  - [UAFSolvyHireIntroductionProveYourself](UAFSolvyHireIntroductionProveYourself.md) (script: "FireBest CheckSolvyHireable")

## Conditions and variables checked

```
!UAFPlayerFleet checkStoryPoint 2
```

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFSolvyRecruitHaveReq "You do not have enough story points."
SetEnabled UAFSolvyRecruitHaveReq false
```
