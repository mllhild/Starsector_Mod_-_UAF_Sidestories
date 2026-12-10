# UAFNiaLynxUpgradeLevelOnePopulate

_Quest line: Project Lynx upgrades and final mission · rules.csv row 603 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelOnePopulate`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$isPerson
$id == uaf_niaauroria score:800
$global.uaf_kitten_problem
!$global.UAFLynxUpgradeLevelOne
#UAFHasShip uaf_wing_lynx
#Use the thing below later
#PlayerFleetHasShipWithId
```

Variables / flags checked: `$global.UAFLynxUpgradeLevelOne`, `$global.uaf_kitten_problem`, `$id`, `$isPerson`

Condition commands: `#PlayerFleetHasShipWithId`, `#UAFHasShip`, `#Use`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Ask about the Lynx's missing functions"** (`UAFNiaLynxUpgradeStageOneIntro`)
  - Leads to: [UAFNiaLynxUpgradeLevelOneIntro](UAFNiaLynxUpgradeLevelOneIntro.md)
  - Availability: always shown

## Full script

```
SetOptionColor UAFNiaLynxUpgradeStageOneIntro  highlight
```
