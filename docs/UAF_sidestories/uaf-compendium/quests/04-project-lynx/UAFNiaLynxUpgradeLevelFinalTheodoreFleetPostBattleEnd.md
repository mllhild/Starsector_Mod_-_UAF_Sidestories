# UAFNiaLynxUpgradeLevelFinalTheodoreFleetPostBattleEnd

_Quest line: Project Lynx upgrades and final mission · rules.csv row 678 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelFinalTheodoreFleetPostBattleEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLynxUpgradeLevelFinalPostCohenBattleWonPostEnd`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelFinalTheodoreFleetPostBattle](UAFNiaLynxUpgradeLevelFinalTheodoreFleetPostBattle.md) (option: "Leave")

## Conditions and variables checked

```
$option == UAFLynxUpgradeLevelFinalPostCohenBattleWonPostEnd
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
