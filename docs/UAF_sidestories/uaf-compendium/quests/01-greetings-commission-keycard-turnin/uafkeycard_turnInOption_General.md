# uafkeycard_turnInOption_General

_Quest line: Fleet greetings, Nia commission intro, keycard turn-in · rules.csv row 27 · [back to chart](README.md)_

## Event name (rules.csv id)

`uafkeycard_turnInOption_General`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$isPerson score:100
UAFKeycard personCanAcceptKeys
```

Variables / flags checked: `$isPerson`

Condition commands: `UAFKeycard`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""I'd like to turn in these UAF Keycards that I've acquired...""** (`UAFKeycard_startTurnIn`)
  - Leads to: [uafkeycard_turnInOptionSelGeneric](uafkeycard_turnInOptionSelGeneric.md)
  - Availability:
    - set disabled by [uafkeycard_disableTurnInOption](uafkeycard_disableTurnInOption.md) when `!UAFKeycard playerHasKeys`
    - tooltip: "You do not have any Keycard in your posession."

Also runs: `FireBest DisableTurnInUAFKeycardOptionIfNeeded` → [uafkeycard_disableTurnInOption](uafkeycard_disableTurnInOption.md)

## Full script

```
FireBest DisableTurnInUAFKeycardOptionIfNeeded
```
