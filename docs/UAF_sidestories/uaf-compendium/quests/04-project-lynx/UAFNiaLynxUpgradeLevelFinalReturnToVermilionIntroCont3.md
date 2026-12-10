# UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont3

_Quest line: Project Lynx upgrades and final mission · rules.csv row 685 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont3`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLynxUpgradeLevelFinalReturnIntroCont3`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont2](UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont2.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFLynxUpgradeLevelFinalReturnIntroCont3
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFLynxUpgradeLevelFinal = true
```

## Text shown

> "And there you have it. I didn't expect that this day would come. I have witnessed its completion, and it's all thanks to you, captain. I am truly grateful for your help…" Nia smiles gently, yet tiredly, at you.
>
> "I'll inform my former colleagues on the project. I'm sure they will be quite elated to know that the Lynx has been completed. Please, take good care of the Lynx, captain. I'll be seeing you."

## Images shown

_No image change._

## Player options

- **"Cut the comm link and leave"** (`UAFLynxUpgradeLevelFinalEnd`)
  - Leads to: [UAFNiaLynxUpgradeLevelFinalEnd](UAFNiaLynxUpgradeLevelFinalEnd.md)
  - Availability: always shown

## Full script

```
$global.UAFLynxUpgradeLevelFinal = true
Call $global.UAFProjectLynxMissionUpgradeThree updateStage
```
