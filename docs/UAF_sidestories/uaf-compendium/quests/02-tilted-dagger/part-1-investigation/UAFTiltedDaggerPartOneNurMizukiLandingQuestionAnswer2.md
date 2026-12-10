# UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer2

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 152 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_AskMizukiAnswer2`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice2](UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice2.md) (option: ""What is your relation to Yimie?"")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_AskMizukiAnswer2
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFMizukiAskedChoice2 = true
```

## Text shown

> She gives you an aloof gaze, trying to pierce towards your intentions. "She was a subordinate. Capable, arrogant, and a bit impulsive. A damn good fighter pilot."

## Images shown

_No image change._

## Player options

- **""Interesting.""** (`UAFTiltedDaggerPartOne_AskMizukiAnswer2End`)
  - Leads to: [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer2End](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer2End.md)
  - Availability: always shown

## Full script

```
$player.UAFMizukiAskedChoice2 = true
```
