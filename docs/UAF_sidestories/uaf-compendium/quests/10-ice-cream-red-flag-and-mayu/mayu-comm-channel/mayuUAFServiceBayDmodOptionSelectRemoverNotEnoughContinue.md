# mayuUAFServiceBayDmodOptionSelectRemoverNotEnoughContinue

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1373 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFServiceBayDmodOptionSelectRemoverNotEnoughContinue`

## How it starts / trigger

- **Trigger:** `UAFNotEnoughRequirementsDmodRemoval`
- Fired by the game or the mod's Java code whenever `UAFNotEnoughRequirementsDmodRemoval` runs and the conditions below are true.

## Conditions and variables checked

_None (always matches its trigger)._

## Text shown

> Mei Yu gave you a blank stare. "I'd be right happy to do it for you, but there's still a fee. Even for you."

Extra text added by script:

```
AddTextSmall "You lack the requirements to proceed." bad
```

## Images shown

- Portrait of `(active person)`

## Player options

- **"Continue"** (`UAFServiceBayOption`)
  - Leads to: [mayuUAFServiceBayOptions](mayuUAFServiceBayOptions.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual
AddTextSmall "You lack the requirements to proceed." bad
```
