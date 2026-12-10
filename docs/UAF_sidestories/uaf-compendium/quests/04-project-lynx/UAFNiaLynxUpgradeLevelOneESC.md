# UAFNiaLynxUpgradeLevelOneESC

_Quest line: Project Lynx upgrades and final mission · rules.csv row 618 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelOneESC`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaLynxUpgradeLevelOneIncompleteRequirements`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelOneIntroCont](UAFNiaLynxUpgradeLevelOneIntroCont.md) (option: ""Nevermind."")

## Conditions and variables checked

```
$option == UAFNiaLynxUpgradeLevelOneIncompleteRequirements
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireAll PopulateOptions
```
