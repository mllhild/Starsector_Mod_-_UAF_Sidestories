# UAFTiltedDaggerPartTwoOptionStartPrelude

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 183 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoOptionStartPrelude`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_BarEvent_Prelude`.
- **Reached from:**
  - [UAFBarTiltedDaggerPartTwoInitialize](UAFBarTiltedDaggerPartTwoInitialize.md) (bar event: "Rendezvous with Mizuki to discuss your next steps")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_BarEvent_Prelude
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFTiltedDaggerIntroPreludeFirstTime = true
```

## Text shown

> This mission is a time sensitive situation and requires your utmost attention. Do you want to proceed?

## Images shown

_No image change._

## Player options

- **"Proceed"** (`UAFTiltedDaggerPartTwo_BarEvent`)
  - Leads to: [UAFTiltedDaggerPartTwoOptionStart](UAFTiltedDaggerPartTwoOptionStart.md), [UAFTiltedDaggerPartTwoOptionStartAlt](UAFTiltedDaggerPartTwoOptionStartAlt.md), [UAFTiltedDaggerPartTwoOptionStartMissionAccepted](UAFTiltedDaggerPartTwoOptionStartMissionAccepted.md)
  - Availability: always shown

## Full script

```
SetTextHighlightColors bad
SetTextHighlights "This mission is a time sensitive situation and requires your utmost attention. Do you want to proceed?"
$player.UAFTiltedDaggerIntroPreludeFirstTime = true
```
