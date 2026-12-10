# UAFNiaLynxUpgradeStageTwoNDYEnd

_Quest line: Project Lynx upgrades and final mission · rules.csv row 647 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeStageTwoNDYEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaLynxUpgradeStageTwoNDYEnd`.
- **Reached from:**
  - [UAFNiaLynxUpgradeStageTwoNDYMaterialsSentCont](UAFNiaLynxUpgradeStageTwoNDYMaterialsSentCont.md) (option: "Thank her and cut the comm link")

## Conditions and variables checked

```
$option == UAFNiaLynxUpgradeStageTwoNDYEnd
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
SetPersonHidden uaf_random_scientist_lynx true
DismissDialog
```
