# UAFNiaLynxUpgradeLevelTwoNDYIntroCont1

_Quest line: Project Lynx upgrades and final mission · rules.csv row 633 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelTwoNDYIntroCont1`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaLynxUpgradeStageTwoNDYIntroCont1`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelTwoNDYIntroCont](UAFNiaLynxUpgradeLevelTwoNDYIntroCont.md) (option: ""What do I need to do?"")

## Conditions and variables checked

```
$option == UAFNiaLynxUpgradeStageTwoNDYIntroCont1
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFProjectLynxMissionUpgradeTwoProvideMaterials = true
$volatilesReqNDYLynx = 200 0
$raremetalsReqNDYLynx = 200 0
```

## Text shown

> "It's nothing too complicated; I just need you to bring me certain materials and also confectionary coins for the labor, of course. If you have everything ready now, then I can start right away. If not, then it sucks to be you."

## Images shown

_No image change._

## Player options

- **"Tell her that you have the materials"** (`UAFNiaLynxUpgradeStageTwoNDYPrepareMaterials`)
  - Leads to: [UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsPrepare](UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsPrepare.md)
  - Availability:
    - set disabled by [UAFNiaLynxUpgradeLevelTwoNDYDisableOption](UAFNiaLynxUpgradeLevelTwoNDYDisableOption.md) when `!$canProvideMatsLynxNDY`
    - set disabled by [UAFNiaLynxUpgradeLevelTwoNDYDisableKC](UAFNiaLynxUpgradeLevelTwoNDYDisableKC.md) when `!$LynxUpgradeLevelTwoCanProvideCC`
    - tooltip: "You lack the requirements to proceed."
    - tooltip: "Not enough Confectionary Coins to proceed."
- **""I don't have these yet.""** (`UAFNiaLynxUpgradeStageTwoNDYLackMaterials`)
  - Leads to: [UAFNiaLynxUpgradeLevelTwoNDYLackMaterials](UAFNiaLynxUpgradeLevelTwoNDYLackMaterials.md)
  - Availability: always shown

Also runs: `FireBest UAFNiaLynxUpgradeLevelTwoNDYCheckCanAfford` → [UAFNiaLynxUpgradeLevelTwoNDYCheckCanAfford](UAFNiaLynxUpgradeLevelTwoNDYCheckCanAfford.md), `FireBest UAFNiaLynxUpgradeLevelTwoNDYDisableOptionIfNeeded` → [UAFNiaLynxUpgradeLevelTwoNDYDisableOption](UAFNiaLynxUpgradeLevelTwoNDYDisableOption.md), `FireBest UAFLynxUpgradeLevelTwoNDYCheckCanAffordCC` → [UAFNiaLynxUpgradeLevelTwoNDYCheckCanAffordKC](UAFNiaLynxUpgradeLevelTwoNDYCheckCanAffordKC.md), `FireBest UAFLynxUpgradeLevelTwoNDYDisableOptionIfNeededCC` → [UAFNiaLynxUpgradeLevelTwoNDYDisableKC](UAFNiaLynxUpgradeLevelTwoNDYDisableKC.md)

## Full script

```
$global.UAFProjectLynxMissionUpgradeTwoProvideMaterials = true
Call $global.UAFProjectLynxMissionUpgradeTwo updateStage
UAFNiaLynxUpgradeCMD showCurrentKeycardPointsTwo
$volatilesReqNDYLynx = 200 0
$raremetalsReqNDYLynx = 200 0
ShowResCost volatiles $volatilesReqNDYLynx true rare_metals $raremetalsReqNDYLynx true
FireBest UAFNiaLynxUpgradeLevelTwoNDYCheckCanAfford
FireBest UAFNiaLynxUpgradeLevelTwoNDYDisableOptionIfNeeded
FireBest UAFLynxUpgradeLevelTwoNDYCheckCanAffordCC
FireBest UAFLynxUpgradeLevelTwoNDYDisableOptionIfNeededCC
```
