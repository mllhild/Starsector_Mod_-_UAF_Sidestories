# mayuUAFADCSHumanCrewConversionOptionSelectProceed

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1388 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFADCSHumanCrewConversionOptionSelectProceed`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_ADCSproceedHumanConversion`.
- **Reached from:**
  - [mayuUAFADCSHumanCrewConversionOptionSelect](mayuUAFADCSHumanCrewConversionOptionSelect.md) (option: "Review your choice then proceed")

## Conditions and variables checked

```
$option == uaf_ADCSproceedHumanConversion
```

Variables / flags checked: `$option`

## Text shown

> "Please make sure you picked the right ship. Once you confirmed everything, you can not undo the conversion process."
> OR
> "Are you sure about this ship? You are unable to undo the changes after you proceed."

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

- **"Convert the ship"** (`uaf_ADCSconfirmHumanConversion`)
  - Leads to: [mayuUAFADCSHumanCrewConversionOptionSelectRemover](mayuUAFADCSHumanCrewConversionOptionSelectRemover.md)
  - Availability:
    - tooltip: "Convert the ship into human-crewed vessel."
- **"Select another ship"** (`UAFADCSOptionAutomatedRemover`)
  - Leads to: [mayuUAFADCSHumanCrewConversionOptionSelect](mayuUAFADCSHumanCrewConversionOptionSelect.md)
  - Availability:
    - set disabled by [mayuUAFADCSHumanCrewConversion_disableOptionNoAutomatedShips](mayuUAFADCSHumanCrewConversion_disableOptionNoAutomatedShips.md) when `!UAFAutomataDirectiveConversionService UAFhasValidAutomatedAutomataShips`
    - tooltip: "Your fleet doesn't have eligible Automata ships."
- **""Sorry, I changed my mind.""** (`UAFADCSOptionESC`)
  - Leads to: [mayuUAFADCSOptionsNevermind](mayuUAFADCSOptionsNevermind.md)
  - Availability: always shown

## Full script

```
UAFAutomataDirectiveConversionService setConfirmationOptionUAFAutomataHumanConversion
SetOptionColor uaf_ADCSconfirmHumanConversion good
SetTooltip uaf_ADCSconfirmHumanConversion "Convert the ship into human-crewed vessel."
```
