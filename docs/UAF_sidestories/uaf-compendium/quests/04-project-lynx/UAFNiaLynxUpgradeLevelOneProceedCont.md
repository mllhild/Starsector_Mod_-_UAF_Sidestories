# UAFNiaLynxUpgradeLevelOneProceedCont

_Quest line: Project Lynx upgrades and final mission · rules.csv row 614 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelOneProceedCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaLynxUpgradeLevelOneHasRequirementsCont`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelOneProceed](UAFNiaLynxUpgradeLevelOneProceed.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFNiaLynxUpgradeLevelOneHasRequirementsCont
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFLynxUpgradeLevelOne = true
```

## Text shown

> "The first of the Lynx's abilities has now been implemented. A wonderful first step toward our goal."

## Images shown

_No image change._

## Player options

- **""I see. Thanks!""** (`UAFNiaLynxUpgradeLevelOneHasRequirementsCont1`)
  - Leads to: [UAFNiaLynxUpgradeLevelOneProceedCont1](UAFNiaLynxUpgradeLevelOneProceedCont1.md)
  - Availability: always shown

## Full script

```
$global.UAFLynxUpgradeLevelOne = true
Call $global.UAFProjectLynxMissionUpgradeOne updateStage
UAFNiaLynxUpgradeCMD showUnlockedLynxFirstAbility
```
