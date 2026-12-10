# UAFFavoniusIceCreamDone

_Quest line: Ice Cream Red Flag event and Mayu / Favonius ice cream / Red Flag event · rules.csv row 1260 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFFavoniusIceCreamDone`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFFavoniusIceCreamDone`.
- **Reached from:**
  - [UAFFavoniusIceCreamStart](UAFFavoniusIceCreamStart.md) (option: "Nevermind")
  - [UAFFavoniusIceCreamWait](UAFFavoniusIceCreamWait.md) (option: "Say thank you and return to the bar.")
  - [UAFFavoniusIceCreamWaitDenied](UAFFavoniusIceCreamWaitDenied.md) (option: "Escape From Favonius and extract through this conveniently placed exit point.")

## Conditions and variables checked

```
$option == UAFFavoniusIceCreamDone
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

- `ShowDefaultVisual`

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireAll PopulateOptions
ShowDefaultVisual
```
