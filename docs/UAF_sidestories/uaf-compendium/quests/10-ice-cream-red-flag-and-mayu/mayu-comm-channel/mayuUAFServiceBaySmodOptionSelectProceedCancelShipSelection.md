# mayuUAFServiceBaySmodOptionSelectProceedCancelShipSelection

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1348 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFServiceBaySmodOptionSelectProceedCancelShipSelection`

## How it starts / trigger

- **Trigger:** `UAFCancelledFleetMemberPickingSmod`
- Fired by the game or the mod's Java code whenever `UAFCancelledFleetMemberPickingSmod` runs and the conditions below are true.

## Conditions and variables checked

_None (always matches its trigger)._

## Text shown

> "Oh my, picked the wrong ship?" She gives you a vacant smile.
>
> "Don't worry, you are allowed to reselect." 
> OR
> Confused, Mei Yu tilts her head. "Is everything alright? Oh, you picked the wrong ship. Not a problem."

_`OR` lines separate random variants; the game shows one of them._

## Images shown

- Portrait of `(active person)`

## Player options

- **"Select another ship"** (`UAFRemoverOptionSmod`)
  - Leads to: [mayuUAFServiceBaySmodOptionSelector](mayuUAFServiceBaySmodOptionSelector.md)
  - Availability:
    - set disabled by [mayuSmodService_disableOptionNoSmod](mayuSmodService_disableOptionNoSmod.md) when `!UAFOrbitalWorksService UAFhasValidSmodShips`
    - tooltip: "Your fleet doesn't have any S-mod."
- **""I changed my mind.""** (`UAFRemoverOptionESC`)
  - Leads to: [mayuUAFServiceBayOptionsNevermind](mayuUAFServiceBayOptionsNevermind.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual
```
