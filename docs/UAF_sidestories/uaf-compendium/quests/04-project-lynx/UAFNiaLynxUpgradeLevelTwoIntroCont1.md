# UAFNiaLynxUpgradeLevelTwoIntroCont1

_Quest line: Project Lynx upgrades and final mission · rules.csv row 624 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelTwoIntroCont1`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaLynxUpgradeStageTwoIntroCont1`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelTwoIntroCont](UAFNiaLynxUpgradeLevelTwoIntroCont.md) (option: ""I see. So, I just need to meet her?"")

## Conditions and variables checked

```
$option == UAFNiaLynxUpgradeStageTwoIntroCont1
```

Variables / flags checked: `$option`

## Text shown

> "You need to give her this data chip. I'll write you an introductory letter so she won't turn you away. This will explain everything to her, and I'm sure she will be eager to help since this is about Project Lynx."
>
> A few minutes later, she sends the introductory letter to your TriPad before handing you the data chip.

## Images shown

_No image change._

## Player options

- **""Where can I find her?""** (`UAFNiaLynxUpgradeStageTwoIntroCont2`)
  - Leads to: [UAFNiaLynxUpgradeLevelTwoIntroCont2](UAFNiaLynxUpgradeLevelTwoIntroCont2.md)
  - Availability: always shown

## Full script

```
BeginMission UAFProjectLynxMissionUpgradeTwo
```
