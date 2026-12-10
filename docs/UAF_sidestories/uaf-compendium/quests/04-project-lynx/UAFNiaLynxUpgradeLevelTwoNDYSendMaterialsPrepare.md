# UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsPrepare

_Quest line: Project Lynx upgrades and final mission · rules.csv row 642 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsPrepare`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaLynxUpgradeStageTwoNDYPrepareMaterials`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelTwoNDYIntroCont1](UAFNiaLynxUpgradeLevelTwoNDYIntroCont1.md) (option: "Tell her that you have the materials")
  - [UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsAlt](UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsAlt.md) (option: "Prepare the materials")

## Conditions and variables checked

```
$option == UAFNiaLynxUpgradeStageTwoNDYPrepareMaterials
```

Variables / flags checked: `$option`

## Text shown

> "You have all the materials? Send it down to me and I'll get things started."

## Images shown

_No image change._

## Player options

- **"Send the materials"** (`UAFNiaLynxUpgradeStageTwoNDYSendMaterials`)
  - Leads to: [UAFNiaLynxUpgradeStageTwoNDYSendMaterials](UAFNiaLynxUpgradeStageTwoNDYSendMaterials.md)
  - Availability: always shown

## Full script

```
(empty)
```
