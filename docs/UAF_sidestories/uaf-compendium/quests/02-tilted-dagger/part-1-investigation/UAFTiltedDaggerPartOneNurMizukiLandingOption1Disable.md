# UAFTiltedDaggerPartOneNurMizukiLandingOption1Disable

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 141 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneNurMizukiLandingOption1Disable`

## How it starts / trigger

- **Trigger:** `UAFTiltedDaggerPartOneNurLandingMizukiMainOptions`
- **Reached from:**
  - [UAFTiltedDaggerPartOneNurMizukiLanding](UAFTiltedDaggerPartOneNurMizukiLanding.md) (script: "FireAll UAFTiltedDaggerPartOneNurLandingMizukiMainOptions")
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer6End](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer6End.md) (script: "FireAll UAFTiltedDaggerPartOneNurLandingMizukiMainOptions")

## Conditions and variables checked

```
$player.UAFMizukiAskedChoice6
```

Variables / flags checked: `$player.UAFMizukiAskedChoice6`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFTiltedDaggerPartOne_NurMizukiLandingMainOption1 "You chose not to ask her any further questions."
SetEnabled UAFTiltedDaggerPartOne_NurMizukiLandingMainOption1 false
```
