# UAFNiaLynxUpgradeLevelFinalEnd

_Quest line: Project Lynx upgrades and final mission · rules.csv row 686 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelFinalEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLynxUpgradeLevelFinalEnd`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont3](UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont3.md) (option: "Cut the comm link and leave")

## Conditions and variables checked

```
$option == UAFLynxUpgradeLevelFinalEnd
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
