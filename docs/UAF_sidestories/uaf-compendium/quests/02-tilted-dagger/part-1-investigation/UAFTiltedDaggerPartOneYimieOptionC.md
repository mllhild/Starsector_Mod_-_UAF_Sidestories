# UAFTiltedDaggerPartOneYimieOptionC

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 55 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneYimieOptionC`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_YimieOptionC`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneYimieIntroductionDecide](UAFTiltedDaggerPartOneYimieIntroductionDecide.md) (option: "Pull away, saying that this is none of your business")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_YimieOptionC
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFTiltedDaggerPart1RouteCEnd = true
```

## Text shown

> You shake off her grip as you head for the door. "W-wait!" Yimie cries out. At that very moment, a group of MPs round the corner. Yimie’s face pales as she sees them, then bolts out the back door. The MPs take off after her. You get a gut-twisting feeling that you will never see her again.

## Images shown

_No image change._

## Player options

- **"Forget what you saw and leave"** (`UAFTiltedDaggerPartOne_YimieOptionC_End`)
  - Leads to: [UAFTiltedDaggerPartOneYimieOptionCEnd](UAFTiltedDaggerPartOneYimieOptionCEnd.md)
  - Availability: always shown

## Full script

```
SetTextHighlightColors "250,50,50,255"
SetTextHighlights "you will never see her again"
$global.UAFTiltedDaggerPart1RouteCEnd = true
```
