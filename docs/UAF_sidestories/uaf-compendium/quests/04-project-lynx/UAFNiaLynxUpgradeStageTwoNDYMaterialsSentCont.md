# UAFNiaLynxUpgradeStageTwoNDYMaterialsSentCont

_Quest line: Project Lynx upgrades and final mission · rules.csv row 646 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeStageTwoNDYMaterialsSentCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaLynxUpgradeStageTwoNDYMaterialsSentCont`.
- **Reached from:**
  - [UAFNiaLynxUpgradeStageTwoNDYMaterialsSent](UAFNiaLynxUpgradeStageTwoNDYMaterialsSent.md) (option: ""…"")

## Conditions and variables checked

```
$option == UAFNiaLynxUpgradeStageTwoNDYMaterialsSentCont
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFLynxUpgradeLevelTwoNDY = true
```

## Text shown

> "You can leave me alone now since your business here is done. I have an endless amount of work to do. Oh, and send my regards to Nia, tell her that she should visit me whenever she's free."

Extra text added by script:

```
AddTextSmall "You have received the Black Box for the Lynx." good
```

## Images shown

_No image change._

## Player options

- **"Thank her and cut the comm link"** (`UAFNiaLynxUpgradeStageTwoNDYEnd`)
  - Leads to: [UAFNiaLynxUpgradeStageTwoNDYEnd](UAFNiaLynxUpgradeStageTwoNDYEnd.md)
  - Availability: always shown

## Full script

```
$global.UAFLynxUpgradeLevelTwoNDY = true
Call $global.UAFProjectLynxMissionUpgradeTwo updateStage
AddTextSmall "You have received the Black Box for the Lynx." good
```
