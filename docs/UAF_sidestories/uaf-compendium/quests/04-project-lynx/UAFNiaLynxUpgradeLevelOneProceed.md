# UAFNiaLynxUpgradeLevelOneProceed

_Quest line: Project Lynx upgrades and final mission · rules.csv row 613 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelOneProceed`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaLynxUpgradeLevelOneHasRequirements`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelOneIntroCont](UAFNiaLynxUpgradeLevelOneIntroCont.md) (option: ""I have prepared everything."")

## Conditions and variables checked

```
$option == UAFNiaLynxUpgradeLevelOneHasRequirements
```

Variables / flags checked: `$option`

## Text shown

> "Excellent! Have them sent to my hangar. Since you've already gathered the necessary resources, I shouldn't take too long. I just need to install this combat program into the Lynx. Then..." She brings out a holopad and begins expertly typing. You decide to leave her to her work. An hour later, she looks for you, excitement clearly in her smile.
>
> "I will send you the details of its first unique ability."

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFNiaLynxUpgradeLevelOneHasRequirementsCont`)
  - Leads to: [UAFNiaLynxUpgradeLevelOneProceedCont](UAFNiaLynxUpgradeLevelOneProceedCont.md)
  - Availability: always shown

## Full script

```
UAFNiaLynxUpgradeCMD deductKeycardPointsUpgradeLevelOne
```
