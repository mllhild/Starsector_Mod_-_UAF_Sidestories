# UAFNiaLynxUpgradeLevelTwoReturnIntroCont1

_Quest line: Project Lynx upgrades and final mission · rules.csv row 655 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelTwoReturnIntroCont1`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLynxUpgradeLevelReturnIntroCont1`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelTwoReturnIntroCont](UAFNiaLynxUpgradeLevelTwoReturnIntroCont.md) (option: "Open the file")

## Conditions and variables checked

```
$option == UAFLynxUpgradeLevelReturnIntroCont1
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFLynxUpgradeLevelTwo = true
```

## Text shown

> Detailed information of the Second Wind function appears on your screen.

## Images shown

_No image change._

## Player options

- **""This looks great!""** (`UAFLynxUpgradeLevelReturnIntroCont2`)
  - Leads to: [UAFNiaLynxUpgradeLevelTwoReturnIntroCont2](UAFNiaLynxUpgradeLevelTwoReturnIntroCont2.md)
  - Availability: always shown

## Full script

```
$global.UAFLynxUpgradeLevelTwo = true
Call $global.UAFProjectLynxMissionUpgradeTwo updateStage
UAFNiaLynxUpgradeCMD showUnlockedLynxSecondAbility
```
