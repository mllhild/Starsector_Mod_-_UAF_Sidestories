# mayuSmodService_disableOptionNoSmod

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1329 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuSmodService_disableOptionNoSmod`

## How it starts / trigger

- **Trigger:** `UAFDisableIfPlayerHasNoValidSmodShips`
- **Reached from:**
  - [mayuUAFServiceBayOptions](mayuUAFServiceBayOptions.md) (script: "FireBest UAFDisableIfPlayerHasNoValidSmodShips")

## Conditions and variables checked

```
!UAFOrbitalWorksService UAFhasValidSmodShips
```

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFRemoverOptionSmod "Your fleet doesn't have any S-mod."
SetEnabled UAFRemoverOptionSmod false
```
