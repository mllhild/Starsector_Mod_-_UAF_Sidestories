# mayuUAFADCSAutomatedConversionOptionSelectProceed

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1399 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFADCSAutomatedConversionOptionSelectProceed`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_ADCSproceedAutomatedReverter`.
- **Reached from:**
  - [mayuUAFADCSAutomatedConversionOptionSelect](mayuUAFADCSAutomatedConversionOptionSelect.md) (option: "Review your choice then proceed")

## Conditions and variables checked

```
$option == uaf_ADCSproceedAutomatedReverter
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

- **"Automate the ship"** (`uaf_ADCSconfirmAutomatedReverter`)
  - Leads to: [mayuUAFADCSAutomatedConversionOptionSelectRemover](mayuUAFADCSAutomatedConversionOptionSelectRemover.md)
  - Availability:
    - tooltip: "Turn the ship into an automated vessel."
- **"Select another ship"** (`UAFADCSOptionAutomatedReverter`)
  - Leads to: [mayuUAFADCSAutomatedConversionOptionSelect](mayuUAFADCSAutomatedConversionOptionSelect.md)
  - Availability:
    - set disabled by [mayuUAFADCSAutomatedConversion_disableOptionNoAutomated](mayuUAFADCSAutomatedConversion_disableOptionNoAutomated.md) when `!UAFAutomataDirectiveConversionService UAFhasValidNonAutomatedAutomataShips`
    - tooltip: "Your fleet doesn't have eligible non-automated Automata ships."
- **""Sorry, I changed my mind.""** (`UAFRemoverOptionESC`)
  - Leads to: [mayuUAFServiceBayOptionsNevermind](mayuUAFServiceBayOptionsNevermind.md)
  - Availability: always shown

## Full script

```
UAFAutomataDirectiveConversionService setConfirmationOptionUAFAutomataAutomatedConversion
SetOptionColor uaf_ADCSconfirmAutomatedReverter good
SetTooltip uaf_ADCSconfirmAutomatedReverter "Turn the ship into an automated vessel."
```
