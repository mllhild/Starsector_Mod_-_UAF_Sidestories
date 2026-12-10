# UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsAlt

_Quest line: Project Lynx upgrades and final mission · rules.csv row 641 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsAlt`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaLynxUpgradeStageTwoNDYAlt`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelTwoNDYPopulateAlt](UAFNiaLynxUpgradeLevelTwoNDYPopulateAlt.md) (option: "Inform her about the materials you have")

## Conditions and variables checked

```
$option == UAFNiaLynxUpgradeStageTwoNDYAlt
$UAFRandomScientistFirstInteraction
```

Variables / flags checked: `$UAFRandomScientistFirstInteraction`, `$option`

Variables / flags set:

```
$volatilesReqNDYLynx = 200 0
$raremetalsReqNDYLynx = 200 0
```

## Text shown

> "Here are the list of requirements if you need a refresher."

## Images shown

_No image change._

## Player options

- **"Prepare the materials"** (`UAFNiaLynxUpgradeStageTwoNDYPrepareMaterials`)
  - Leads to: [UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsPrepare](UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsPrepare.md)
  - Availability:
    - set disabled by [UAFNiaLynxUpgradeLevelTwoNDYDisableOption](UAFNiaLynxUpgradeLevelTwoNDYDisableOption.md) when `!$canProvideMatsLynxNDY`
    - set disabled by [UAFNiaLynxUpgradeLevelTwoNDYDisableKC](UAFNiaLynxUpgradeLevelTwoNDYDisableKC.md) when `!$LynxUpgradeLevelTwoCanProvideCC`
    - tooltip: "You lack the requirements to proceed."
    - tooltip: "Not enough Confectionary Coins to proceed."
- **""I'm still lacking materials.""** (`UAFNiaLynxUpgradeStageTwoNDYLackMaterials`)
  - Leads to: [UAFNiaLynxUpgradeLevelTwoNDYLackMaterials](UAFNiaLynxUpgradeLevelTwoNDYLackMaterials.md)
  - Availability: always shown

Also runs: `FireBest UAFNiaLynxUpgradeLevelTwoNDYCheckCanAfford` → [UAFNiaLynxUpgradeLevelTwoNDYCheckCanAfford](UAFNiaLynxUpgradeLevelTwoNDYCheckCanAfford.md), `FireBest UAFNiaLynxUpgradeLevelTwoNDYDisableOptionIfNeeded` → [UAFNiaLynxUpgradeLevelTwoNDYDisableOption](UAFNiaLynxUpgradeLevelTwoNDYDisableOption.md), `FireBest UAFLynxUpgradeLevelTwoNDYCheckCanAffordCC` → [UAFNiaLynxUpgradeLevelTwoNDYCheckCanAffordKC](UAFNiaLynxUpgradeLevelTwoNDYCheckCanAffordKC.md), `FireBest UAFLynxUpgradeLevelTwoNDYDisableOptionIfNeededCC` → [UAFNiaLynxUpgradeLevelTwoNDYDisableKC](UAFNiaLynxUpgradeLevelTwoNDYDisableKC.md)

## Full script

```
UAFNiaLynxUpgradeCMD showCurrentKeycardPointsTwo
$volatilesReqNDYLynx = 200 0
$raremetalsReqNDYLynx = 200 0
ShowResCost volatiles $volatilesReqNDYLynx true rare_metals $raremetalsReqNDYLynx true

FireBest UAFNiaLynxUpgradeLevelTwoNDYCheckCanAfford
FireBest UAFNiaLynxUpgradeLevelTwoNDYDisableOptionIfNeeded
FireBest UAFLynxUpgradeLevelTwoNDYCheckCanAffordCC
FireBest UAFLynxUpgradeLevelTwoNDYDisableOptionIfNeededCC
```
