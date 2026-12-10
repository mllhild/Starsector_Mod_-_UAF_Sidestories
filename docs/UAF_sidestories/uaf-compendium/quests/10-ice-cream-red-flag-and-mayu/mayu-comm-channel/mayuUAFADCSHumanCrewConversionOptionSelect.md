# mayuUAFADCSHumanCrewConversionOptionSelect

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1387 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFADCSHumanCrewConversionOptionSelect`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFADCSOptionAutomatedRemover`.
- **Reached from:**
  - [mayuUAFADCSOptions](mayuUAFADCSOptions.md) (option: "Select an Automata ship for crew conversion")
  - [mayuUAFADCSHumanCrewConversionOptionSelectProceed](mayuUAFADCSHumanCrewConversionOptionSelectProceed.md) (option: "Select another ship")
  - [mayuUAFADCSHumanCrewConversionOptionSelectProceedCancelShipSelection](mayuUAFADCSHumanCrewConversionOptionSelectProceedCancelShipSelection.md) (option: "Select another ship")

## Conditions and variables checked

```
$option == UAFADCSOptionAutomatedRemover
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

- Sound/music: `UAFScenePlayBGM mei_yu_services_smod_theme`

## Player options

- **"Review your choice then proceed"** (`uaf_ADCSproceedHumanConversion`)
  - Leads to: [mayuUAFADCSHumanCrewConversionOptionSelectProceed](mayuUAFADCSHumanCrewConversionOptionSelectProceed.md)
  - Availability: always shown

## Full script

```
UAFAutomataDirectiveConversionService UAFshowPickerDialogAutomataAutomatedShip
UAFScenePlayBGM mei_yu_services_smod_theme
```
