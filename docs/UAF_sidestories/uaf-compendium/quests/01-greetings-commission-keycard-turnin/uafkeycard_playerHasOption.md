# uafkeycard_playerHasOption

_Quest line: Fleet greetings, Nia commission intro, keycard turn-in · rules.csv row 30 · [back to chart](README.md)_

## Event name (rules.csv id)

`uafkeycard_playerHasOption`

## How it starts / trigger

- **Trigger:** `PopulateUAFKeycardTurnInOptions`
- **Reached from:**
  - [uafkeycard_turnInOptionSelGeneric](uafkeycard_turnInOptionSelGeneric.md) (script: "FireAll PopulateUAFKeycardTurnInOptions")

## Conditions and variables checked

_None (always matches its trigger)._

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Select Keycard to turn in"** (`UAFKeycard_selectKeys`)
  - Leads to: [uafkeycard_turnInOptionSelected](uafkeycard_turnInOptionSelected.md)
  - Availability: always shown

## Full script

```
(empty)
```
