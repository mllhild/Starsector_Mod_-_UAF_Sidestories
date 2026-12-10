# UAFRoboQueenAskingPermitDone

_Quest line: Queen Aeria and Roboqueen / Roboqueen conversations · rules.csv row 1179 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueenAskingPermitDone`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFRoboqueenAskPermitDone`.
- **Reached from:**
  - [UAFRoboQueenAskingPermit](UAFRoboQueenAskingPermit.md) (option: "Thank you!")

## Conditions and variables checked

```
$option == UAFRoboqueenAskPermitDone
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

- Portrait of `(active person)`

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
ShowPersonVisual
FireAll PopulateOptions
```
