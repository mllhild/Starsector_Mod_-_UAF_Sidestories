# UAFNiaLynxUpgradeLevelTwoReturnPopulate

_Quest line: Project Lynx upgrades and final mission · rules.csv row 652 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelTwoReturnPopulate`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$isPerson
$id == uaf_niaauroria score:800
$global.UAFLynxUpgradeLevelTwoNDY
!$global.UAFLynxUpgradeLevelTwo
#UAFHasShip uaf_wing_lynx
```

Variables / flags checked: `$global.UAFLynxUpgradeLevelTwo`, `$global.UAFLynxUpgradeLevelTwoNDY`, `$id`, `$isPerson`

Condition commands: `#UAFHasShip`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""I got what you asked for from Nova Drive Yards.""** (`UAFLynxUpgradeLevelReturnIntro`)
  - Leads to: [UAFNiaLynxUpgradeLevelTwoReturnIntro](UAFNiaLynxUpgradeLevelTwoReturnIntro.md)
  - Availability: always shown

## Full script

```
SetOptionColor UAFLynxUpgradeLevelReturnIntro  highlight
```
