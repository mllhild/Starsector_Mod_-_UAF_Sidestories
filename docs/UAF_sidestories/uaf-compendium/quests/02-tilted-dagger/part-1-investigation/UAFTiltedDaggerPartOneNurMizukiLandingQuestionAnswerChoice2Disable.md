# UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice2Disable

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 151 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice2Disable`

## How it starts / trigger

- **Trigger:** `UAFTiltedDaggerPartOneAskMizuki`
- **Reached from:**
  - [UAFTiltedDaggerPartOneNurMizukiLandingMainOption1](UAFTiltedDaggerPartOneNurMizukiLandingMainOption1.md) (script: "FireAll UAFTiltedDaggerPartOneAskMizuki")
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer1End](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer1End.md) (script: "FireAll UAFTiltedDaggerPartOneAskMizuki")
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer2End](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer2End.md) (script: "FireAll UAFTiltedDaggerPartOneAskMizuki")
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer3End](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer3End.md) (script: "FireAll UAFTiltedDaggerPartOneAskMizuki")
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer4End](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer4End.md) (script: "FireAll UAFTiltedDaggerPartOneAskMizuki")
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer5End](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer5End.md) (script: "FireAll UAFTiltedDaggerPartOneAskMizuki")

## Conditions and variables checked

```
$player.UAFMizukiAskedChoice2
```

Variables / flags checked: `$player.UAFMizukiAskedChoice2`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFTiltedDaggerPartOne_AskMizukiAnswer2 "You already asked this question."
SetEnabled UAFTiltedDaggerPartOne_AskMizukiAnswer2 false
```
