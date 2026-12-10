# UAFTiltedDaggerPartOneYimieOptionCEnd

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 56 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneYimieOptionCEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_YimieOptionC_End`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneYimieOptionC](UAFTiltedDaggerPartOneYimieOptionC.md) (option: "Forget what you saw and leave")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_YimieOptionC_End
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
