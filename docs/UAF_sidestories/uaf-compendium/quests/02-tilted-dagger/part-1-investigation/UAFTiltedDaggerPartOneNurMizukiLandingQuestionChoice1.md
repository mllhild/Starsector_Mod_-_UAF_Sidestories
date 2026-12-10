# UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice1

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 145 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice1`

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

_None (always matches its trigger)._

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""Tell me more about yourself.""** (`UAFTiltedDaggerPartOne_AskMizukiAnswer1`)
  - Leads to: [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer1](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer1.md)
  - Availability:
    - set disabled by [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice1Disable](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice1Disable.md) when `$player.UAFMizukiAskedChoice1`
    - tooltip: "You already asked this question."

## Full script

```
(empty)
```
