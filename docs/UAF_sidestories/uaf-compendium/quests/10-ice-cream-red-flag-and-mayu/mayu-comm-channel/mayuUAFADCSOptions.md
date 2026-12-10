# mayuUAFADCSOptions

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1378 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFADCSOptions`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFADCSOption`.
- **Reached from:**
  - [mayuUAFADCS](mayuUAFADCS.md) (option: "Automata Directive Conversion Service")
  - [mayuUAFADCSHumanCrewConversionOptionSelectRemoverContinue](mayuUAFADCSHumanCrewConversionOptionSelectRemoverContinue.md) (option: "Continue")
  - [mayuUAFADCSHumanCrewConversionOptionSelectRemoverNotEnoughContinue](mayuUAFADCSHumanCrewConversionOptionSelectRemoverNotEnoughContinue.md) (option: "Return")
  - [mayuUAFADCSAutomatedConversionOptionSelectRemoverContinue](mayuUAFADCSAutomatedConversionOptionSelectRemoverContinue.md) (option: "Continue")
  - [mayuUAFADCSAutomatedConversionOptionSelectRemoverNotEnoughContinue](mayuUAFADCSAutomatedConversionOptionSelectRemoverNotEnoughContinue.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFADCSOption
```

Variables / flags checked: `$option`

## Text shown

> "You have been authorized to avail this service for Auroran Automata ships."
> OR
> "What can I do for your Automata ships?"

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

- **"Select an Automata ship for crew conversion"** (`UAFADCSOptionAutomatedRemover`)
  - Leads to: [mayuUAFADCSHumanCrewConversionOptionSelect](mayuUAFADCSHumanCrewConversionOptionSelect.md)
  - Availability:
    - set disabled by [mayuUAFADCSHumanCrewConversion_disableOptionNoAutomatedShips](mayuUAFADCSHumanCrewConversion_disableOptionNoAutomatedShips.md) when `!UAFAutomataDirectiveConversionService UAFhasValidAutomatedAutomataShips`
    - tooltip: "Your fleet doesn't have eligible Automata ships."
- **"Select an Automata ship for automation"** (`UAFADCSOptionAutomatedReverter`)
  - Leads to: [mayuUAFADCSAutomatedConversionOptionSelect](mayuUAFADCSAutomatedConversionOptionSelect.md)
  - Availability:
    - set disabled by [mayuUAFADCSAutomatedConversion_disableOptionNoAutomated](mayuUAFADCSAutomatedConversion_disableOptionNoAutomated.md) when `!UAFAutomataDirectiveConversionService UAFhasValidNonAutomatedAutomataShips`
    - tooltip: "Your fleet doesn't have eligible non-automated Automata ships."
- **""I want to know how the conversion works.""** (`UAFADCSInfo`)
  - Leads to: [mayuUAFADCSOptionsInformation](mayuUAFADCSOptionsInformation.md)
  - Availability: always shown
- **"Cancel"** (`UAFADCSOptionESC`)
  - Leads to: [mayuUAFADCSOptionsNevermind](mayuUAFADCSOptionsNevermind.md)
  - Availability: always shown

Also runs: `FireBest UAFDisableIfPlayerHasNoValidAutomatedAutomata` → [mayuUAFADCSHumanCrewConversion_disableOptionNoAutomatedShips](mayuUAFADCSHumanCrewConversion_disableOptionNoAutomatedShips.md), `FireBest UAFDisableIfPlayerHasNoValidNonAutomatedAutomata` → [mayuUAFADCSAutomatedConversion_disableOptionNoAutomated](mayuUAFADCSAutomatedConversion_disableOptionNoAutomated.md)

## Full script

```
UAFAutomataDirectiveConversionService UAFTimesUsed
FireBest UAFDisableIfPlayerHasNoValidAutomatedAutomata
FireBest UAFDisableIfPlayerHasNoValidNonAutomatedAutomata
SetShortcut UAFADCSOptionESC "ESCAPE"
#UAFModularSFXPlayer uaf_orbitalworks_menu_open
```
