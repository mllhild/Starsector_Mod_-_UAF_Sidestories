# UAFNiaLynxUpgradeLevelTwoPopulate

_Quest line: Project Lynx upgrades and final mission · rules.csv row 621 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelTwoPopulate`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$isPerson
$id == uaf_niaauroria score:800
$global.uaf_kitten_problem
$global.UAFLynxUpgradeLevelOne
!$global.UAFLynxUpgradeLevelTwoIntro
#UAFHasShip uaf_wing_lynx
```

Variables / flags checked: `$global.UAFLynxUpgradeLevelOne`, `$global.UAFLynxUpgradeLevelTwoIntro`, `$global.uaf_kitten_problem`, `$id`, `$isPerson`

Condition commands: `#UAFHasShip`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Nia wants to discuss the development of the Lynx"** (`UAFNiaLynxUpgradeStageTwoIntro`)
  - Leads to: [UAFNiaLynxUpgradeLevelTwoIntro](UAFNiaLynxUpgradeLevelTwoIntro.md)
  - Availability: always shown

## Full script

```
SetOptionColor UAFNiaLynxUpgradeStageTwoIntro  highlight
```
