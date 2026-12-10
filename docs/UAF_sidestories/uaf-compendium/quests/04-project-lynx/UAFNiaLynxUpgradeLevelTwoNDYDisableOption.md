# UAFNiaLynxUpgradeLevelTwoNDYDisableOption

_Quest line: Project Lynx upgrades and final mission · rules.csv row 636 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelTwoNDYDisableOption`

## How it starts / trigger

- **Trigger:** `UAFNiaLynxUpgradeLevelTwoNDYDisableOptionIfNeeded`
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelTwoNDYIntroCont1](UAFNiaLynxUpgradeLevelTwoNDYIntroCont1.md) (script: "FireBest UAFNiaLynxUpgradeLevelTwoNDYDisableOptionIfNeeded")
  - [UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsAlt](UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsAlt.md) (script: "FireBest UAFNiaLynxUpgradeLevelTwoNDYDisableOptionIfNeeded")

## Conditions and variables checked

```
!$canProvideMatsLynxNDY
```

Variables / flags checked: `$canProvideMatsLynxNDY`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFNiaLynxUpgradeStageTwoNDYPrepareMaterials "You lack the requirements to proceed."
SetEnabled UAFNiaLynxUpgradeStageTwoNDYPrepareMaterials false
```
