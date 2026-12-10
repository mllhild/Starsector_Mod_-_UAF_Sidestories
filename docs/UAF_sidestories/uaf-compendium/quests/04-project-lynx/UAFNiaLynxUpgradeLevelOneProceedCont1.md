# UAFNiaLynxUpgradeLevelOneProceedCont1

_Quest line: Project Lynx upgrades and final mission · rules.csv row 615 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelOneProceedCont1`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaLynxUpgradeLevelOneHasRequirementsCont1`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelOneProceedCont](UAFNiaLynxUpgradeLevelOneProceedCont.md) (option: ""I see. Thanks!"")

## Conditions and variables checked

```
$option == UAFNiaLynxUpgradeLevelOneHasRequirementsCont1
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.uafLynxUnlockedFirstAbility = true
```

## Text shown

> "No," Nia shakes her head. "Thank you, captain."

## Images shown

_No image change._

## Player options

- **"Thank her then cut the comm link"** (`UAFNiaLynxUpgradeLevelOneEnd`)
  - Leads to: [UAFNiaLynxUpgradeLevelOneEnd](UAFNiaLynxUpgradeLevelOneEnd.md)
  - Availability: always shown

## Full script

```
$global.uafLynxUnlockedFirstAbility = true
```
