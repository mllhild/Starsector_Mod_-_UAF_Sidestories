# UAFNiaLynxUpgradeLevelTwoNDYLackMaterialsLeave

_Quest line: Project Lynx upgrades and final mission · rules.csv row 650 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelTwoNDYLackMaterialsLeave`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaLynxUpgradeStageTwoNDYLackMaterialsEnd`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelTwoNDYLackMaterials](UAFNiaLynxUpgradeLevelTwoNDYLackMaterials.md) (option: "Leave")

## Conditions and variables checked

```
$option == UAFNiaLynxUpgradeStageTwoNDYLackMaterialsEnd
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

- `ShowDefaultVisual`

## Player options

_No options of its own._

## Full script

```
ShowDefaultVisual
DismissDialog
```
