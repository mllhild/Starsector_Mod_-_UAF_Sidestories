# uafkeycard_disableTurnInOption

_Quest line: Fleet greetings, Nia commission intro, keycard turn-in · rules.csv row 28 · [back to chart](README.md)_

## Event name (rules.csv id)

`uafkeycard_disableTurnInOption`

## How it starts / trigger

- **Trigger:** `DisableTurnInUAFKeycardOptionIfNeeded`
- **Reached from:**
  - [uafkeycard_turnInOption_General](uafkeycard_turnInOption_General.md) (script: "FireBest DisableTurnInUAFKeycardOptionIfNeeded")

## Conditions and variables checked

```
!UAFKeycard playerHasKeys
```

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFKeycard_startTurnIn "You do not have any Keycard in your posession."
SetEnabled UAFKeycard_startTurnIn false
```
