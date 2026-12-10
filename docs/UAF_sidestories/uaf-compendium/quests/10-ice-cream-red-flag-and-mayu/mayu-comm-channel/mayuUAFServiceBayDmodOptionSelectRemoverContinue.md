# mayuUAFServiceBayDmodOptionSelectRemoverContinue

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1370 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFServiceBayDmodOptionSelectRemoverContinue`

## How it starts / trigger

- **Trigger:** `UAFPostDmodRemoval`
- Fired by the game or the mod's Java code whenever `UAFPostDmodRemoval` runs and the conditions below are true.

## Conditions and variables checked

_None (always matches its trigger)._

## Text shown

> "D-mod removal successful! Your ship will be returned to your fleet after a short while. Look how pretty she is now!"

## Images shown

- Portrait of `(active person)`

## Player options

- **""That's great, thanks!""** (`UAFServiceBayOption`)
  - Leads to: [mayuUAFServiceBayOptions](mayuUAFServiceBayOptions.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual
```
