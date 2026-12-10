# UAFNiaLynxUpgradeLevelFinalReturnToVermilionPopulate

_Quest line: Project Lynx upgrades and final mission · rules.csv row 680 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelFinalReturnToVermilionPopulate`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$isPerson
$id == uaf_niaauroria score:800
$global.UAFProjectLynxFinalMissionCohenFleetIsDead
!$global.UAFLynxUpgradeLevelFinal
#UAFHasShip uaf_wing_lynx
```

Variables / flags checked: `$global.UAFLynxUpgradeLevelFinal`, `$global.UAFProjectLynxFinalMissionCohenFleetIsDead`, `$id`, `$isPerson`

Condition commands: `#UAFHasShip`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Inform Nia about the aftermath of the manhunt"** (`UAFLynxUpgradeLevelFinalReturnIntro`)
  - Leads to: [UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntro](UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntro.md)
  - Availability: always shown

## Full script

```
SetOptionColor UAFLynxUpgradeLevelFinalReturnIntro  highlight
```
