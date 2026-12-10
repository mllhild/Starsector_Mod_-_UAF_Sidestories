# mayuUAFADCSAutomatedConversion_disableOptionNoAutomated

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1396 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFADCSAutomatedConversion_disableOptionNoAutomated`

## How it starts / trigger

- **Trigger:** `UAFDisableIfPlayerHasNoValidNonAutomatedAutomata`
- **Reached from:**
  - [mayuUAFADCSOptions](mayuUAFADCSOptions.md) (script: "FireBest UAFDisableIfPlayerHasNoValidNonAutomatedAutomata")

## Conditions and variables checked

```
!UAFAutomataDirectiveConversionService UAFhasValidNonAutomatedAutomataShips
```

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFADCSOptionAutomatedReverter "Your fleet doesn't have eligible non-automated Automata ships."
SetEnabled UAFADCSOptionAutomatedReverter false
```
