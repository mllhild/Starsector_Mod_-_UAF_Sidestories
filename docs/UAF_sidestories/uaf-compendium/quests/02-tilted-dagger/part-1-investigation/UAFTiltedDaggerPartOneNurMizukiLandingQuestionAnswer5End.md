# UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer5End

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 168 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer5End`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_AskMizukiAnswer5End`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer5](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer5.md) (option: ""So, she's that important. Understood."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_AskMizukiAnswer5End
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll UAFTiltedDaggerPartOneAskMizuki` → [UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice1](UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice1.md), [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice1Disable](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice1Disable.md), [UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice2](UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice2.md), [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice2Disable](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice2Disable.md), [UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice3](UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice3.md), [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice3Disable](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice3Disable.md), [UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice4](UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice4.md), [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice4Disable](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice4Disable.md), [UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice5](UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice5.md), [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice5Disable](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice5Disable.md), [UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice6](UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice6.md)

## Full script

```
FireAll UAFTiltedDaggerPartOneAskMizuki
```
