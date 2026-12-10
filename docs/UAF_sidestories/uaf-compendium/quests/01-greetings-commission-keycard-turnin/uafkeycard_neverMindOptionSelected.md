# uafkeycard_neverMindOptionSelected

_Quest line: Fleet greetings, Nia commission intro, keycard turn-in · rules.csv row 34 · [back to chart](README.md)_

## Event name (rules.csv id)

`uafkeycard_neverMindOptionSelected`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFKeycard_neverMind`.
- **Reached from:**
  - [uafkeycard_neverMindOption](uafkeycard_neverMindOption.md) (option: ""Never mind, I don't actually have any."")

## Conditions and variables checked

```
$option == UAFKeycard_neverMind
```

Variables / flags checked: `$option`

## Text shown

> "Well, too bad then."

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireAll PopulateOptions
```
