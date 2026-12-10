# UAFRoboQueen_neverMindOptionSelected

_Quest line: Queen Aeria and Roboqueen / Max rep rewards (Queen, Novaeria) and Neuko core exchange · rules.csv row 1543 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueen_neverMindOptionSelected`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `neukoCoreExchange_neverMind`.
- **Reached from:**
  - [UAFRoboQueen_neverMindOption](UAFRoboQueen_neverMindOption.md) (option: ""I don't actually have any."")

## Conditions and variables checked

```
$option == neukoCoreExchange_neverMind
```

Variables / flags checked: `$option`

## Text shown

> "Understandable."

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireAll PopulateOptions
```
