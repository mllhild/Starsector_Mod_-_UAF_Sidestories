# UAFTiltedDaggerPartOneYimieOptionBEnd

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 53 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneYimieOptionBEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_YimieOptionB_End`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneYimieOptionBContinue](UAFTiltedDaggerPartOneYimieOptionBContinue.md) (option: "Leave and head towards the coordinates")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_YimieOptionB_End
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
