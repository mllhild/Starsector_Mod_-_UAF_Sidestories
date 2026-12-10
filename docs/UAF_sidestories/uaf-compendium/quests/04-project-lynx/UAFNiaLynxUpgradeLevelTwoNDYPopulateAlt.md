# UAFNiaLynxUpgradeLevelTwoNDYPopulateAlt

_Quest line: Project Lynx upgrades and final mission · rules.csv row 640 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelTwoNDYPopulateAlt`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$isPerson
$id == uaf_random_scientist_lynx score:800
$UAFRandomScientistFirstInteraction
$global.UAFLynxUpgradeLevelTwoIntro
!$global.UAFLynxUpgradeLevelTwoNDY
```

Variables / flags checked: `$UAFRandomScientistFirstInteraction`, `$global.UAFLynxUpgradeLevelTwoIntro`, `$global.UAFLynxUpgradeLevelTwoNDY`, `$id`, `$isPerson`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Inform her about the materials you have"** (`UAFNiaLynxUpgradeStageTwoNDYAlt`)
  - Leads to: [UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsAlt](UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsAlt.md)
  - Availability: always shown

## Full script

```
SetOptionColor UAFNiaLynxUpgradeStageTwoNDYAlt  highlight
```
