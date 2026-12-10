# UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont2

_Quest line: Project Lynx upgrades and final mission · rules.csv row 684 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLynxUpgradeLevelFinalReturnIntroCont2`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont1](UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont1.md) (option: "Read the information")

## Conditions and variables checked

```
$option == UAFLynxUpgradeLevelFinalReturnIntroCont2
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.uafLynxUnlockedThirdAbility = true
```

## Text shown

> "I'm going to install the program remotely into the Lynx, no need to send it to the station's port." The installation takes a couple of minutes and afterwards she tells you that everything is in place.

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFLynxUpgradeLevelFinalReturnIntroCont3`)
  - Leads to: [UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont3](UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont3.md)
  - Availability: always shown

## Full script

```
UAFNiaLynxUpgradeCMD showUnlockedLynxLastAbility
$global.uafLynxUnlockedThirdAbility = true
```
