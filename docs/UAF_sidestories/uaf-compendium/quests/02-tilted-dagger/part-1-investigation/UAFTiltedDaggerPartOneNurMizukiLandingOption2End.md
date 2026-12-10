# UAFTiltedDaggerPartOneNurMizukiLandingOption2End

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 177 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneNurMizukiLandingOption2End`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_NurMizukiLandingOption2End`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneNurMizukiLandingOption2Cont](UAFTiltedDaggerPartOneNurMizukiLandingOption2Cont.md) (option: "Proceed to the space port")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_NurMizukiLandingOption2End
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireBest MarketPostDock` (generic/shared menu trigger)

## Full script

```
EndConversation DO_NOT_FIRE
FireBest MarketPostDock
```
