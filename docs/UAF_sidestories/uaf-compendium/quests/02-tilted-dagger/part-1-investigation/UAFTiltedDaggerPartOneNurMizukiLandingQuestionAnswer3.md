# UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer3

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 157 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer3`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_AskMizukiAnswer3`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice3](UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice3.md) (option: ""How was Yimie’s relation with the crew of the Resolution?"")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_AskMizukiAnswer3
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFMizukiAskedChoice3 = true
```

## Text shown

> "She wasn't exactly disliked but she could often be found by herself during down time. Fighter pilots have always tended to be a little frictional, and Yimie was no exception. But even then, Yimie was a bit more of a lone ranger than the rest. Honestly, I wouldn't be surprised if some of her squad members had a gripe or two."

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFTiltedDaggerPartOne_AskMizukiAnswer3End`)
  - Leads to: [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer3End](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer3End.md)
  - Availability: always shown

## Full script

```
$player.UAFMizukiAskedChoice3 = true
```
