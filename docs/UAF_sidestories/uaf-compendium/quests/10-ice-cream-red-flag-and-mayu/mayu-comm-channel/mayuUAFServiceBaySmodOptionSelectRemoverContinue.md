# mayuUAFServiceBaySmodOptionSelectRemoverContinue

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1346 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFServiceBaySmodOptionSelectRemoverContinue`

## How it starts / trigger

- **Trigger:** `UAFPostSmodRemoval`
- Fired by the game or the mod's Java code whenever `UAFPostSmodRemoval` runs and the conditions below are true.

## Conditions and variables checked

_None (always matches its trigger)._

## Text shown

> "S-mod removal operation is complete! Your ship will be returned to your fleet shortly."

## Images shown

- Portrait of `(active person)`

## Player options

- **""That's great!""** (`UAFServiceBayOption`)
  - Leads to: [mayuUAFServiceBayOptions](mayuUAFServiceBayOptions.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual
```
