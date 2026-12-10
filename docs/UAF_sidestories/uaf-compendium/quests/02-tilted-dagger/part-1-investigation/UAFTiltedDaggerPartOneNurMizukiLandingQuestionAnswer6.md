# UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer6

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 171 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer6`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_AskMizukiAnswer6`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice6](UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice6.md) (option: ""We’re done here."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_AskMizukiAnswer6
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFMizukiAskedChoice6 = true
```

## Text shown

> "Mm."

## Images shown

_No image change._

## Player options

- **"Back"** (`UAFTiltedDaggerPartOne_AskMizukiAnswer6End`)
  - Leads to: [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer6End](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer6End.md)
  - Availability: always shown

## Full script

```
AdjustRepPerson uaf_mizuki COOPERATIVE 1
$player.UAFMizukiAskedChoice6 = true
```
