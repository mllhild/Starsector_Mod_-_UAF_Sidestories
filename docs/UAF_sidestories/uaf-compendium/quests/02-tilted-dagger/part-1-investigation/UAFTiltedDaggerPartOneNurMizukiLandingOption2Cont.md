# UAFTiltedDaggerPartOneNurMizukiLandingOption2Cont

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 176 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneNurMizukiLandingOption2Cont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_NurMizukiLandingMainOption2`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneNurMizukiLandingOption2](UAFTiltedDaggerPartOneNurMizukiLandingOption2.md) (option: ""I'll meet you there."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_NurMizukiLandingMainOption2
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFTiltedDaggerMissionPartOne_Completed = true
$global.UAFTiltedDaggerPartOneNurMizukiLeaving = true
```

## Text shown

> Mizuki gives you a nod before leaving to track down Yimie. "Do keep in mind the things we discussed on the Resolution."

## Images shown

- `ShowDefaultVisual`

## Player options

- **"Proceed to the space port"** (`UAFTiltedDaggerPartOne_NurMizukiLandingOption2End`)
  - Leads to: [UAFTiltedDaggerPartOneNurMizukiLandingOption2End](UAFTiltedDaggerPartOneNurMizukiLandingOption2End.md)
  - Availability: always shown

## Full script

```
SetTextHighlights "Do keep in mind the things we discussed on the Resolution."
$global.UAFTiltedDaggerMissionPartOne_Completed = true
Call $global.UAFTiltedDaggerMission updateStage
$global.UAFTiltedDaggerPartOneNurMizukiLeaving = true
ShowDefaultVisual
```
