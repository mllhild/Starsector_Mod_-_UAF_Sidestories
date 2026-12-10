# mayuUAFADCSAutomatedConversionOptionSelectRemoverNotEnoughContinue

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1403 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFADCSAutomatedConversionOptionSelectRemoverNotEnoughContinue`

## How it starts / trigger

- **Trigger:** `UAFNotEnoughRequirementAutomatedReverter`
- Fired by the game or the mod's Java code whenever `UAFNotEnoughRequirementAutomatedReverter` runs and the conditions below are true.

## Conditions and variables checked

_None (always matches its trigger)._

## Text shown

> Mei Yu gave you a blank stare. "I'd be right happy to do it for you, but there's still a fee. Even for you."

Extra text added by script:

```
AddTextSmall "You lack Confectionary Coins for this procedure." bad
```

## Images shown

- Portrait of `(active person)`

## Player options

- **"Continue"** (`UAFADCSOption`)
  - Leads to: [mayuUAFADCSOptions](mayuUAFADCSOptions.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual
AddTextSmall "You lack Confectionary Coins for this procedure." bad
```
