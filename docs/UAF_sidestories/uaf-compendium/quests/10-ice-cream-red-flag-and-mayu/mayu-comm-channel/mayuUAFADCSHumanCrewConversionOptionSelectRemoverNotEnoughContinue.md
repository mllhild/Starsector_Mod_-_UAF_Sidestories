# mayuUAFADCSHumanCrewConversionOptionSelectRemoverNotEnoughContinue

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1392 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFADCSHumanCrewConversionOptionSelectRemoverNotEnoughContinue`

## How it starts / trigger

- **Trigger:** `UAFNotEnoughRequirementHumanConversion`
- Fired by the game or the mod's Java code whenever `UAFNotEnoughRequirementHumanConversion` runs and the conditions below are true.

## Conditions and variables checked

_None (always matches its trigger)._

## Text shown

> Mei Yu gave you a blank stare. "I'd be right happy to do it but... there's still a fee, even for you."
> OR
> "Oh please, captain. Spare me with your pranks. Come back again when you have enough Confectionary Coins."

_`OR` lines separate random variants; the game shows one of them._

Extra text added by script:

```
AddTextSmall "You lack Confectionary Coins for this procedure." bad
```

## Images shown

- Portrait of `(active person)`

## Player options

- **"Return"** (`UAFADCSOption`)
  - Leads to: [mayuUAFADCSOptions](mayuUAFADCSOptions.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual
AddTextSmall "You lack Confectionary Coins for this procedure." bad
```
