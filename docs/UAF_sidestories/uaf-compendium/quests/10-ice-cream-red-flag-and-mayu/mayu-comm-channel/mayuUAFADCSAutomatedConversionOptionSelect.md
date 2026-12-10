# mayuUAFADCSAutomatedConversionOptionSelect

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1398 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFADCSAutomatedConversionOptionSelect`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFADCSOptionAutomatedReverter`.
- **Reached from:**
  - [mayuUAFADCSOptions](mayuUAFADCSOptions.md) (option: "Select an Automata ship for automation")
  - [mayuUAFADCSAutomatedConversionOptionSelectProceed](mayuUAFADCSAutomatedConversionOptionSelectProceed.md) (option: "Select another ship")
  - [mayuUAFADCSAutomatedConversionOptionSelectProceedCancelShipSelection](mayuUAFADCSAutomatedConversionOptionSelectProceedCancelShipSelection.md) (option: "Select another ship")

## Conditions and variables checked

```
$option == UAFADCSOptionAutomatedReverter
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

- Sound/music: `UAFScenePlayBGM mei_yu_services_dmod_theme`

## Player options

- **"Review your choice then proceed"** (`uaf_ADCSproceedAutomatedReverter`)
  - Leads to: [mayuUAFADCSAutomatedConversionOptionSelectProceed](mayuUAFADCSAutomatedConversionOptionSelectProceed.md)
  - Availability: always shown

## Full script

```
UAFAutomataDirectiveConversionService UAFshowPickerDialogNonAutomataAutomatedShip
UAFScenePlayBGM mei_yu_services_dmod_theme
```
