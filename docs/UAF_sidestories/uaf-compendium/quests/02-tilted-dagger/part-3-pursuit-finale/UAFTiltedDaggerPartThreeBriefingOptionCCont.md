# UAFTiltedDaggerPartThreeBriefingOptionCCont

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 354 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeBriefingOptionCCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_FavoniusMissionBriefingOptionCCont`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeBriefingOptionC](UAFTiltedDaggerPartThreeBriefingOptionC.md) (option: "Leave and head towards to Lanun")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_FavoniusMissionBriefingOptionCCont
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
