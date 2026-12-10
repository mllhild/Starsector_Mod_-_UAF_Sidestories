# uafkeycard_turnInOptionSelGeneric

_Quest line: Fleet greetings, Nia commission intro, keycard turn-in · rules.csv row 29 · [back to chart](README.md)_

## Event name (rules.csv id)

`uafkeycard_turnInOptionSelGeneric`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFKeycard_startTurnIn`.
- **Reached from:**
  - [uafkeycard_turnInOption_General](uafkeycard_turnInOption_General.md) (option: ""I'd like to turn in these UAF Keycards that I've acquired..."")

## Conditions and variables checked

```
$option == UAFKeycard_startTurnIn
```

Variables / flags checked: `$option`

## Text shown

> "A fascinating offer. Why, if one of the major factions caught you with these, they might just seize them outright. Tell you what - I'll do you a favour and give you a good price."

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateUAFKeycardTurnInOptions` → [uafkeycard_playerHasOption](uafkeycard_playerHasOption.md), [uafkeycard_neverMindOption](uafkeycard_neverMindOption.md)

## Full script

```
FireAll PopulateUAFKeycardTurnInOptions
```
