# UAFNiaLynxUpgradeLevelFinalTheodoreFleetPostBattle

_Quest line: Project Lynx upgrades and final mission · rules.csv row 677 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelFinalTheodoreFleetPostBattle`

## How it starts / trigger

- **Trigger:** `UAFProjectLynxFinalMission_CohenPostBattle`
- Fired by the game or the mod's Java code whenever `UAFProjectLynxFinalMission_CohenPostBattle` runs and the conditions below are true.

## Conditions and variables checked

```
!$global.UAFProjectLynxFinalMissionPostCohenBattleDialog
```

Variables / flags checked: `$global.UAFProjectLynxFinalMissionPostCohenBattleDialog`

Variables / flags set:

```
$global.UAFLynxUpgradeLevelFinalReturnToVermilion = true
$global.UAFProjectLynxFinalMissionPostCohenBattleDialog = true
```

## Text shown

> After destroying Cohen's flagship, your salvagers get to work leaving no piece of debris unturned. Managing to salvage Cohen's holopad, physical copies, as well as all personal and fragmented backups. You can rest easy knowing the documents are now in your hands.

## Images shown

_No image change._

## Player options

- **"Leave"** (`UAFLynxUpgradeLevelFinalPostCohenBattleWonPostEnd`)
  - Leads to: [UAFNiaLynxUpgradeLevelFinalTheodoreFleetPostBattleEnd](UAFNiaLynxUpgradeLevelFinalTheodoreFleetPostBattleEnd.md)
  - Availability: always shown

## Full script

```
SetTextHighlights "the documents are now in your hands"
$global.UAFLynxUpgradeLevelFinalReturnToVermilion = true
Call $global.UAFProjectLynxMissionUpgradeThree updateStage
$global.UAFProjectLynxFinalMissionPostCohenBattleDialog = true
```
