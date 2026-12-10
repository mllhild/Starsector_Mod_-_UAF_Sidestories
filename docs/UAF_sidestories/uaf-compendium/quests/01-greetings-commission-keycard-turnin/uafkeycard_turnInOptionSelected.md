# uafkeycard_turnInOptionSelected

_Quest line: Fleet greetings, Nia commission intro, keycard turn-in · rules.csv row 31 · [back to chart](README.md)_

## Event name (rules.csv id)

`uafkeycard_turnInOptionSelected`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFKeycard_selectKeys`.
- **Reached from:**
  - [uafkeycard_playerHasOption](uafkeycard_playerHasOption.md) (option: "Select Keycard to turn in")

## Conditions and variables checked

```
$option == UAFKeycard_selectKeys
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
UAFKeycard selectKeys
```
