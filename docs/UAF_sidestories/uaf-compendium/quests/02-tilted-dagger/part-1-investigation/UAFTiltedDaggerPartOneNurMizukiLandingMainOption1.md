# UAFTiltedDaggerPartOneNurMizukiLandingMainOption1

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 143 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneNurMizukiLandingMainOption1`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_NurMizukiLandingMainOption1`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneNurMizukiLandingOption1](UAFTiltedDaggerPartOneNurMizukiLandingOption1.md) (option: "Ask her a few questions")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_NurMizukiLandingMainOption1
```

Variables / flags checked: `$option`

## Text shown

> Mizuki makes a face. "Just make your questions quick."

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll UAFTiltedDaggerPartOneAskMizuki` → [UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice1](UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice1.md), [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice1Disable](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice1Disable.md), [UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice2](UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice2.md), [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice2Disable](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice2Disable.md), [UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice3](UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice3.md), [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice3Disable](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice3Disable.md), [UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice4](UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice4.md), [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice4Disable](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice4Disable.md), [UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice5](UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice5.md), [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice5Disable](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice5Disable.md), [UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice6](UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice6.md)

## Full script

```
FireAll UAFTiltedDaggerPartOneAskMizuki
```
