# UAFTiltedDaggerPartOneWreckageOptionsCancel

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 112 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneWreckageOptionsCancel`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_WreckageOptionDismiss`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneWreckageOptionsAmbushDead](UAFTiltedDaggerPartOneWreckageOptionsAmbushDead.md) (option: "Leave for now")
  - [UAFTiltedDaggerPartOneWreckageAltOptionsMaraudersStillAlive](UAFTiltedDaggerPartOneWreckageAltOptionsMaraudersStillAlive.md) (option: "Leave for now")
  - [UAFTiltedDaggerPartOneWreckageDefeatedMaraudersDead](UAFTiltedDaggerPartOneWreckageDefeatedMaraudersDead.md) (option: "Leave for now")
  - [UAFTiltedDaggerPartOneWreckagePirateAcceptedNegotations](UAFTiltedDaggerPartOneWreckagePirateAcceptedNegotations.md) (option: "Leave for now")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_WreckageOptionDismiss
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

- `ShowDefaultVisual`

## Player options

_No options of its own._

## Full script

```
ShowDefaultVisual
DismissDialog
```
