# mayuUAFADCSHumanCrewConversion_disableOptionNoAutomatedShips

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1384 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFADCSHumanCrewConversion_disableOptionNoAutomatedShips`

## How it starts / trigger

- **Trigger:** `UAFDisableIfPlayerHasNoValidAutomatedAutomata`
- **Reached from:**
  - [mayuUAFADCSOptions](mayuUAFADCSOptions.md) (script: "FireBest UAFDisableIfPlayerHasNoValidAutomatedAutomata")

## Conditions and variables checked

```
!UAFAutomataDirectiveConversionService UAFhasValidAutomatedAutomataShips
```

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFADCSOptionAutomatedRemover "Your fleet doesn't have eligible Automata ships."
SetEnabled UAFADCSOptionAutomatedRemover false
```
