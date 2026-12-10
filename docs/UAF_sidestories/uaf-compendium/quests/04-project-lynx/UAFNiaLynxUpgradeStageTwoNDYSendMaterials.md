# UAFNiaLynxUpgradeStageTwoNDYSendMaterials

_Quest line: Project Lynx upgrades and final mission · rules.csv row 644 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeStageTwoNDYSendMaterials`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaLynxUpgradeStageTwoNDYSendMaterials`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsPrepare](UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsPrepare.md) (option: "Send the materials")

## Conditions and variables checked

```
$option == UAFNiaLynxUpgradeStageTwoNDYSendMaterials
```

Variables / flags checked: `$option`

## Text shown

> You sent everything she asked of you. Not long after, she confirms the receipt of the materials. "Okay then, I'll begin." $personFirstName immediately starts working on the Lynx's second combat ability using Nia's data.
>
> A few hours later,  $personFirstName has finished the combat program. She stretches her arms before standing up. "It's done; all that's left is to install the program into a black box."

## Images shown

- Sound/music: `UAFModularSFXPlayer ui_cargo_raremetals_drop`

## Player options

- **""The black box? What's that?""** (`UAFNiaLynxUpgradeStageTwoNDYMaterialsSent`)
  - Leads to: [UAFNiaLynxUpgradeStageTwoNDYMaterialsSent](UAFNiaLynxUpgradeStageTwoNDYMaterialsSent.md)
  - Availability: always shown

## Full script

```
UAFNiaLynxUpgradeCMD deductKeycardPointsUpgradeLevelTwo
RemoveCommodity volatiles $volatilesReqNDYLynx
RemoveCommodity rare_metals $raremetalsReqNDYLynx
UAFModularSFXPlayer ui_cargo_raremetals_drop
```
