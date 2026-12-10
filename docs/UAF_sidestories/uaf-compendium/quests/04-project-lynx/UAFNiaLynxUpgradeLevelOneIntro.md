# UAFNiaLynxUpgradeLevelOneIntro

_Quest line: Project Lynx upgrades and final mission · rules.csv row 604 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelOneIntro`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaLynxUpgradeStageOneIntro`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelOnePopulate](UAFNiaLynxUpgradeLevelOnePopulate.md) (option: "Ask about the Lynx's missing functions")

## Conditions and variables checked

```
$option == UAFNiaLynxUpgradeStageOneIntro
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFProjectLynxMissionUpgradeOneProvideMaterials = true
```

## Text shown

> "Hmm, let's look at the most viable..." Nia taps her console. "The initial one can be developed but I require some necessary materials."

## Images shown

_No image change._

## Player options

- **""Alright.""** (`UAFNiaLynxUpgradeStageOneIntroCont`)
  - Leads to: [UAFNiaLynxUpgradeLevelOneIntroCont](UAFNiaLynxUpgradeLevelOneIntroCont.md)
  - Availability: always shown

## Full script

```
BeginMission UAFProjectLynxMissionUpgradeOne
$global.UAFProjectLynxMissionUpgradeOneProvideMaterials = true
```
