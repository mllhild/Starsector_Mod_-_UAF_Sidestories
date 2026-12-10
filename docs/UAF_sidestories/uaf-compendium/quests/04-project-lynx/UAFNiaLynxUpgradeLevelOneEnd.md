# UAFNiaLynxUpgradeLevelOneEnd

_Quest line: Project Lynx upgrades and final mission · rules.csv row 616 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelOneEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaLynxUpgradeLevelOneEnd`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelOneProceedCont1](UAFNiaLynxUpgradeLevelOneProceedCont1.md) (option: "Thank her then cut the comm link")

## Conditions and variables checked

```
$option == UAFNiaLynxUpgradeLevelOneEnd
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
