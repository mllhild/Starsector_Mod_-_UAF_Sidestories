# mayuUAFADCSAutomatedConversionOptionSelectProceedCancelShipSelection

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1400 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFADCSAutomatedConversionOptionSelectProceedCancelShipSelection`

## How it starts / trigger

- **Trigger:** `UAFCancelledFleetMemberPickingAutomatedReverter`
- Fired by the game or the mod's Java code whenever `UAFCancelledFleetMemberPickingAutomatedReverter` runs and the conditions below are true.

## Conditions and variables checked

_None (always matches its trigger)._

## Text shown

> "Oh my, picked the wrong ship?" She gives you a vacant smile.
>
> "Don't worry, you are allowed to reselect." 
> OR
> Confused, Mei Yu tilts her head. "Is everything alright? Oh, you picked the wrong ship."

_`OR` lines separate random variants; the game shows one of them._

## Images shown

- Portrait of `(active person)`

## Player options

- **"Select another ship"** (`UAFADCSOptionAutomatedReverter`)
  - Leads to: [mayuUAFADCSAutomatedConversionOptionSelect](mayuUAFADCSAutomatedConversionOptionSelect.md)
  - Availability:
    - set disabled by [mayuUAFADCSAutomatedConversion_disableOptionNoAutomated](mayuUAFADCSAutomatedConversion_disableOptionNoAutomated.md) when `!UAFAutomataDirectiveConversionService UAFhasValidNonAutomatedAutomataShips`
    - tooltip: "Your fleet doesn't have eligible non-automated Automata ships."
- **""I changed my mind.""** (`UAFRemoverOptionESC`)
  - Leads to: [mayuUAFServiceBayOptionsNevermind](mayuUAFServiceBayOptionsNevermind.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual
```
