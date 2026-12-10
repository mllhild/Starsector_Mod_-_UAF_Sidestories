# UAFNiaLynxUpgradeLevelOneIntroCont

_Quest line: Project Lynx upgrades and final mission · rules.csv row 605 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelOneIntroCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaLynxUpgradeStageOneIntroCont`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelOneIntro](UAFNiaLynxUpgradeLevelOneIntro.md) (option: ""Alright."")

## Conditions and variables checked

```
$option == UAFNiaLynxUpgradeStageOneIntroCont
```

Variables / flags checked: `$option`

## Text shown

> "Here is a list of items that I need you to procure for me."

## Images shown

_No image change._

## Player options

- **""I have prepared everything.""** (`UAFNiaLynxUpgradeLevelOneHasRequirements`)
  - Leads to: [UAFNiaLynxUpgradeLevelOneProceed](UAFNiaLynxUpgradeLevelOneProceed.md)
  - Availability:
    - set disabled by [UAFNiaLynxUpgradeLevelOneDisableCC](UAFNiaLynxUpgradeLevelOneDisableCC.md) when `!$LynxUpgradeLevelOneCanProvideCC`
    - set disabled by [UAFNiaLynxUpgradeLevelOneDisableKC](UAFNiaLynxUpgradeLevelOneDisableKC.md) when `!$LynxUpgradeLevelOneCanProvideKC`
    - tooltip: "Not enough Confectionary Coins to proceed."
    - tooltip: "You need one Exclusive Access Key Card (Green)."
- **""Nevermind.""** (`UAFNiaLynxUpgradeLevelOneIncompleteRequirements`)
  - Leads to: [UAFNiaLynxUpgradeLevelOneESC](UAFNiaLynxUpgradeLevelOneESC.md)
  - Availability: always shown

Also runs: `FireBest LynxUpgradeLevelOneCheckCanAffordCC` → [UAFNiaLynxUpgradeLevelOneCheckCanAffordCC](UAFNiaLynxUpgradeLevelOneCheckCanAffordCC.md), `FireBest LynxUpgradeLevelOneDisableOptionIfNeededCC` → [UAFNiaLynxUpgradeLevelOneDisableCC](UAFNiaLynxUpgradeLevelOneDisableCC.md), `FireBest LynxUpgradeLevelOneCheckCanAffordKC` → [UAFNiaLynxUpgradeLevelOneCheckCanAffordKC](UAFNiaLynxUpgradeLevelOneCheckCanAffordKC.md), `FireBest LynxUpgradeLevelOneDisableOptionIfNeededKC` → [UAFNiaLynxUpgradeLevelOneDisableKC](UAFNiaLynxUpgradeLevelOneDisableKC.md)

## Full script

```
UAFNiaLynxUpgradeCMD showCurrentKeycardPoints

FireBest LynxUpgradeLevelOneCheckCanAffordCC
FireBest LynxUpgradeLevelOneDisableOptionIfNeededCC
FireBest LynxUpgradeLevelOneCheckCanAffordKC
FireBest LynxUpgradeLevelOneDisableOptionIfNeededKC

#AddTextSmall "You must have the requirements in order to proceed." gray
```
