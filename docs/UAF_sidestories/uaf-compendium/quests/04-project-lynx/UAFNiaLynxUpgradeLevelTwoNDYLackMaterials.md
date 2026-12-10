# UAFNiaLynxUpgradeLevelTwoNDYLackMaterials

_Quest line: Project Lynx upgrades and final mission · rules.csv row 649 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelTwoNDYLackMaterials`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaLynxUpgradeStageTwoNDYLackMaterials`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelTwoNDYIntroCont1](UAFNiaLynxUpgradeLevelTwoNDYIntroCont1.md) (option: ""I don't have these yet."")
  - [UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsAlt](UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsAlt.md) (option: ""I'm still lacking materials."")

## Conditions and variables checked

```
$option == UAFNiaLynxUpgradeStageTwoNDYLackMaterials
```

Variables / flags checked: `$option`

## Text shown

> "Is that so? Well, what are you waiting for? Get these materials; otherwise, I won't be able to work on it."
> OR
> "You have all the time in the sector to acquire these materials. Get on with it."

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

- **"Leave"** (`UAFNiaLynxUpgradeStageTwoNDYLackMaterialsEnd`)
  - Leads to: [UAFNiaLynxUpgradeLevelTwoNDYLackMaterialsLeave](UAFNiaLynxUpgradeLevelTwoNDYLackMaterialsLeave.md)
  - Availability: always shown

## Full script

```
(empty)
```
