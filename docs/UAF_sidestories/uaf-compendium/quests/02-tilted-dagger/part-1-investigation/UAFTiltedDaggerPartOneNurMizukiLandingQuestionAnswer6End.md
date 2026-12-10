# UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer6End

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 172 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer6End`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_AskMizukiAnswer6End`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer6](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer6.md) (option: "Back")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_AskMizukiAnswer6End
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll UAFTiltedDaggerPartOneNurLandingMizukiMainOptions` → [UAFTiltedDaggerPartOneNurMizukiLandingOption1](UAFTiltedDaggerPartOneNurMizukiLandingOption1.md), [UAFTiltedDaggerPartOneNurMizukiLandingOption1Disable](UAFTiltedDaggerPartOneNurMizukiLandingOption1Disable.md), [UAFTiltedDaggerPartOneNurMizukiLandingOption2](UAFTiltedDaggerPartOneNurMizukiLandingOption2.md)

## Full script

```
FireAll UAFTiltedDaggerPartOneNurLandingMizukiMainOptions
```
