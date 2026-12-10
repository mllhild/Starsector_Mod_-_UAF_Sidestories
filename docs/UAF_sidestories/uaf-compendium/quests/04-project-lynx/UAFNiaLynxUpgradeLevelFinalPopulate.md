# UAFNiaLynxUpgradeLevelFinalPopulate

_Quest line: Project Lynx upgrades and final mission · rules.csv row 660 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelFinalPopulate`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$isPerson
$id == uaf_niaauroria score:800
$global.uaf_kitten_problem
$global.UAFLynxUpgradeLevelTwo
!$global.UAFLynxUpgradeLevelFinalIntro
#UAFHasShip uaf_wing_lynx
```

Variables / flags checked: `$global.UAFLynxUpgradeLevelFinalIntro`, `$global.UAFLynxUpgradeLevelTwo`, `$global.uaf_kitten_problem`, `$id`, `$isPerson`

Condition commands: `#UAFHasShip`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Nia seems troubled by something"** (`UAFNiaLynxUpgradeStageFinalIntro`)
  - Leads to: [UAFNiaLynxUpgradeLevelFinalIntro](UAFNiaLynxUpgradeLevelFinalIntro.md)
  - Availability: always shown

## Full script

```
SetOptionColor UAFNiaLynxUpgradeStageFinalIntro  highlight
```
