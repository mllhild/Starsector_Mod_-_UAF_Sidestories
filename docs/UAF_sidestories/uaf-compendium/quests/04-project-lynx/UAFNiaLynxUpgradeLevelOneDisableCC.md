# UAFNiaLynxUpgradeLevelOneDisableCC

_Quest line: Project Lynx upgrades and final mission · rules.csv row 608 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelOneDisableCC`

## How it starts / trigger

- **Trigger:** `LynxUpgradeLevelOneDisableOptionIfNeededCC`
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelOneIntroCont](UAFNiaLynxUpgradeLevelOneIntroCont.md) (script: "FireBest LynxUpgradeLevelOneDisableOptionIfNeededCC")

## Conditions and variables checked

```
!$LynxUpgradeLevelOneCanProvideCC
```

Variables / flags checked: `$LynxUpgradeLevelOneCanProvideCC`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFNiaLynxUpgradeLevelOneHasRequirements "Not enough Confectionary Coins to proceed."
SetEnabled UAFNiaLynxUpgradeLevelOneHasRequirements false
```
