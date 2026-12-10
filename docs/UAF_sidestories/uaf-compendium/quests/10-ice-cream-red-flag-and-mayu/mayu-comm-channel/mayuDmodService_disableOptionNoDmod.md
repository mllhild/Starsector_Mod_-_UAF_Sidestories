# mayuDmodService_disableOptionNoDmod

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1353 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuDmodService_disableOptionNoDmod`

## How it starts / trigger

- **Trigger:** `UAFDisableIfPlayerHasNoValidDmodShips`
- **Reached from:**
  - [mayuUAFServiceBayOptions](mayuUAFServiceBayOptions.md) (script: "FireBest UAFDisableIfPlayerHasNoValidDmodShips")

## Conditions and variables checked

```
!UAFOrbitalWorksService UAFhasValidDmodShips
```

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFRemoverOptionDmod "Your fleet doesn't have any D-mod."
SetEnabled UAFRemoverOptionDmod false
```
