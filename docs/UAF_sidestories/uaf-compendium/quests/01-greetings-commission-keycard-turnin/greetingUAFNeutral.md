# greetingUAFNeutral

_Quest line: Fleet greetings, Nia commission intro, keycard turn-in · rules.csv row 7 · [back to chart](README.md)_

## Event name (rules.csv id)

`greetingUAFNeutral`

## How it starts / trigger

- **Trigger:** `OpenCommLink`
- Fired by the game or the mod's Java code whenever `OpenCommLink` runs and the conditions below are true.

## Conditions and variables checked

```
$faction.id == uaf
$faction.neutralToPlayer
```

Variables / flags checked: `$faction.id`, `$faction.neutralToPlayer`

Variables / flags set:

```
$menuState = fleetConvMain 0
```

## Text shown

> "Domain-type AIS Code confirmed, this is $personRank $personName of the Aurorian Federation - state your intentions and send over transmission, over."

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
$menuState = fleetConvMain 0
FireAll PopulateOptions
```
