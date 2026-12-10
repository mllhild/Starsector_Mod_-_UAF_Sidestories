# UAFTiltedDaggerPartOneNurMizukiLandingOption1

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 140 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneNurMizukiLandingOption1`

## How it starts / trigger

- **Trigger:** `UAFTiltedDaggerPartOneNurLandingMizukiMainOptions`
- **Reached from:**
  - [UAFTiltedDaggerPartOneNurMizukiLanding](UAFTiltedDaggerPartOneNurMizukiLanding.md) (script: "FireAll UAFTiltedDaggerPartOneNurLandingMizukiMainOptions")
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer6End](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer6End.md) (script: "FireAll UAFTiltedDaggerPartOneNurLandingMizukiMainOptions")

## Conditions and variables checked

_None (always matches its trigger)._

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Ask her a few questions"** (`UAFTiltedDaggerPartOne_NurMizukiLandingMainOption1`)
  - Leads to: [UAFTiltedDaggerPartOneNurMizukiLandingMainOption1](UAFTiltedDaggerPartOneNurMizukiLandingMainOption1.md)
  - Availability:
    - set disabled by [UAFTiltedDaggerPartOneNurMizukiLandingOption1Disable](UAFTiltedDaggerPartOneNurMizukiLandingOption1Disable.md) when `$player.UAFMizukiAskedChoice6`
    - tooltip: "You chose not to ask her any further questions."

## Full script

```
(empty)
```
