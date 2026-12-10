# UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer4

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 162 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer4`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_AskMizukiAnswer4`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice4](UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice4.md) (option: ""Did you and Yimie get along?"")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_AskMizukiAnswer4
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFMizukiAskedChoice4 = true
```

## Text shown

> Mizuki sharpens her gaze. "She wasn't always willing to look at the bigger picture."

## Images shown

_No image change._

## Player options

- **""The bigger picture, huh.""** (`UAFTiltedDaggerPartOne_AskMizukiAnswer4End`)
  - Leads to: [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer4End](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer4End.md)
  - Availability: always shown

## Full script

```
$player.UAFMizukiAskedChoice4 = true
```
