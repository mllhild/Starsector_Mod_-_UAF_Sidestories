# UAFNiaLynxUpgradeLevelTwoNDYPopulate

_Quest line: Project Lynx upgrades and final mission · rules.csv row 630 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelTwoNDYPopulate`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$isPerson
$id == uaf_random_scientist_lynx score:800
$global.UAFLynxUpgradeLevelTwoIntro
!$global.UAFLynxUpgradeLevelTwoNDY
!$UAFRandomScientistFirstInteraction
```

Variables / flags checked: `$UAFRandomScientistFirstInteraction`, `$global.UAFLynxUpgradeLevelTwoIntro`, `$global.UAFLynxUpgradeLevelTwoNDY`, `$id`, `$isPerson`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Send her the introductory letter and data chip"** (`UAFNiaLynxUpgradeStageTwoNDYIntro`)
  - Leads to: [UAFNiaLynxUpgradeLevelTwoNDYIntro](UAFNiaLynxUpgradeLevelTwoNDYIntro.md)
  - Availability: always shown

## Full script

```
SetOptionColor UAFNiaLynxUpgradeStageTwoNDYIntro highlight
```
