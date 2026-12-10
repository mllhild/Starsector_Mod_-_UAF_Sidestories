# UAFNiaLynxUpgradeLevelTwoIntroEnd

_Quest line: Project Lynx upgrades and final mission · rules.csv row 626 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelTwoIntroEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaLynxUpgradeStageTwoIntroContEnd`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelTwoIntroCont2](UAFNiaLynxUpgradeLevelTwoIntroCont2.md) (option: "Cut the comm link")

## Conditions and variables checked

```
$option == UAFNiaLynxUpgradeStageTwoIntroContEnd
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

- `ShowDefaultVisual`

## Player options

_No options of its own._

## Full script

```
ShowDefaultVisual
DismissDialog
```
