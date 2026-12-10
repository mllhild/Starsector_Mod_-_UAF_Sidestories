# UAFNiaLynxUpgradeLevelTwoNDYDisableKC

_Quest line: Project Lynx upgrades and final mission · rules.csv row 638 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelTwoNDYDisableKC`

## How it starts / trigger

- **Trigger:** `UAFLynxUpgradeLevelTwoNDYDisableOptionIfNeededCC`
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelTwoNDYIntroCont1](UAFNiaLynxUpgradeLevelTwoNDYIntroCont1.md) (script: "FireBest UAFLynxUpgradeLevelTwoNDYDisableOptionIfNeededCC")
  - [UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsAlt](UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsAlt.md) (script: "FireBest UAFLynxUpgradeLevelTwoNDYDisableOptionIfNeededCC")

## Conditions and variables checked

```
!$LynxUpgradeLevelTwoCanProvideCC
```

Variables / flags checked: `$LynxUpgradeLevelTwoCanProvideCC`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFNiaLynxUpgradeStageTwoNDYPrepareMaterials "Not enough Confectionary Coins to proceed."
SetEnabled UAFNiaLynxUpgradeStageTwoNDYPrepareMaterials false
```
