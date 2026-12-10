# uafkeycard_turnInResponseDefault

_Quest line: Fleet greetings, Nia commission intro, keycard turn-in · rules.csv row 32 · [back to chart](README.md)_

## Event name (rules.csv id)

`uafkeycard_turnInResponseDefault`

## How it starts / trigger

- **Trigger:** `UAFKeycardTurnedIn`
- Fired by the game or the mod's Java code whenever `UAFKeycardTurnedIn` runs and the conditions below are true.

## Conditions and variables checked

_None (always matches its trigger)._

## Text shown

> $PersonRank $personLastName thanks you and the conversation moves on to other matters.

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireAll PopulateOptions
```
