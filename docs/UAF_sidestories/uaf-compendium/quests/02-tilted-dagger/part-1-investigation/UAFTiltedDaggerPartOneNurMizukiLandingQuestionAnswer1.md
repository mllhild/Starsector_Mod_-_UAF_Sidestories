# UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer1

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 147 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer1`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_AskMizukiAnswer1`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice1](UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice1.md) (option: ""Tell me more about yourself."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_AskMizukiAnswer1
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFMizukiAskedChoice1 = true
```

## Text shown

> "Average family. Unremarkable childhood. Stable career path." She scoffs. "Anything else?"

## Images shown

_No image change._

## Player options

- **""I see...""** (`UAFTiltedDaggerPartOne_AskMizukiAnswer1End`)
  - Leads to: [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer1End](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer1End.md)
  - Availability: always shown

## Full script

```
$player.UAFMizukiAskedChoice1 = true
```
