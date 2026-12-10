# UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer5

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 167 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer5`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_AskMizukiAnswer5`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice5](UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice5.md) (option: ""Why do we need to get Yimie?"")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_AskMizukiAnswer5
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFMizukiAskedChoice5 = true
```

## Text shown

> "Because we do not have time to do things by the book. Every second that passes, the further the project data and prototypes get from us. She knows the fighters better than anyone else still alive."

## Images shown

_No image change._

## Player options

- **""So, she's that important. Understood.""** (`UAFTiltedDaggerPartOne_AskMizukiAnswer5End`)
  - Leads to: [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer5End](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer5End.md)
  - Availability: always shown

## Full script

```
$player.UAFMizukiAskedChoice5 = true
```
