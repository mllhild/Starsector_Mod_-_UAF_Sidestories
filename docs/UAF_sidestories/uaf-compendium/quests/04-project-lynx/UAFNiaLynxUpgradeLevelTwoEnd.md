# UAFNiaLynxUpgradeLevelTwoEnd

_Quest line: Project Lynx upgrades and final mission · rules.csv row 657 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelTwoEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLynxUpgradeLevelReturnIntroEnd`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelTwoReturnIntroCont2](UAFNiaLynxUpgradeLevelTwoReturnIntroCont2.md) (option: "Thank her and leave")

## Conditions and variables checked

```
$option == UAFLynxUpgradeLevelReturnIntroEnd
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
