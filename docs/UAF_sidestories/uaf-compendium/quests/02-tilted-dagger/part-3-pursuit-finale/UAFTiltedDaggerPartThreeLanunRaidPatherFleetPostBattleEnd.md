# UAFTiltedDaggerPartThreeLanunRaidPatherFleetPostBattleEnd

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 369 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeLanunRaidPatherFleetPostBattleEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_LanunPatherFleetTraitorWonPostBattleCont`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeLanunRaidPatherFleetPostBattle](UAFTiltedDaggerPartThreeLanunRaidPatherFleetPostBattle.md) (option: "Proceed down the station")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_LanunPatherFleetTraitorWonPostBattleCont
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
DismissDialog
```
