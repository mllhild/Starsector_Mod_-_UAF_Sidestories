# UAFNiaLynxUpgradeLevelOneDisableKC

_Quest line: Project Lynx upgrades and final mission · rules.csv row 611 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelOneDisableKC`

## How it starts / trigger

- **Trigger:** `LynxUpgradeLevelOneDisableOptionIfNeededKC`
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelOneIntroCont](UAFNiaLynxUpgradeLevelOneIntroCont.md) (script: "FireBest LynxUpgradeLevelOneDisableOptionIfNeededKC")

## Conditions and variables checked

```
!$LynxUpgradeLevelOneCanProvideKC
```

Variables / flags checked: `$LynxUpgradeLevelOneCanProvideKC`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFNiaLynxUpgradeLevelOneHasRequirements "You need one Exclusive Access Key Card (Green)."
SetEnabled UAFNiaLynxUpgradeLevelOneHasRequirements false
```
