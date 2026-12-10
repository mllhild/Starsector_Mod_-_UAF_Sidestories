# UAFTiltedDaggerPartThreeBriefingOptionDEnd

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 359 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeBriefingOptionDEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_FavoniusMissionBriefingOptionDEnd`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeBriefingOptionD](UAFTiltedDaggerPartThreeBriefingOptionD.md) (option: "Leave")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_FavoniusMissionBriefingOptionDEnd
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
