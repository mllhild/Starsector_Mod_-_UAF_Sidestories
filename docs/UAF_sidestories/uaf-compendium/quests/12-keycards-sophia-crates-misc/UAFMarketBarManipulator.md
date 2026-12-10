# UAFMarketBarManipulator

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1597 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMarketBarManipulator`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `marketVisitBar`.
- No rule in rules.csv offers this option; it is added by the mod's Java code or by the base game.

## Conditions and variables checked

```
$faction.id == uaf score:10000
$option == marketVisitBar
```

Variables / flags checked: `$faction.id`, `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireBest BarShuttleDownPrintDesc`, `FireBest BarPrintDesc`

## Full script

```
FireBest BarShuttleDownPrintDesc
FireBest BarPrintDesc
UAFBarCMD showOptions
```
