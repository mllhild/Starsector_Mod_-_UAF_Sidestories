# mayuUAFServiceBayOptionsNevermind

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1324 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFServiceBayOptionsNevermind`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFRemoverOptionESC`.
- **Reached from:**
  - [mayuUAFServiceBayOptions](mayuUAFServiceBayOptions.md) (option: ""Nothing. I changed my mind."")
  - [mayuUAFServiceBaySmodOptionSelector](mayuUAFServiceBaySmodOptionSelector.md) (option: "Return")
  - [mayuUAFServiceBaySmodOptionSelectKC](mayuUAFServiceBaySmodOptionSelectKC.md) (option: ""Sorry, I changed my mind."")
  - [mayuUAFServiceBaySmodOptionSelectCC](mayuUAFServiceBaySmodOptionSelectCC.md) (option: ""Sorry, I changed my mind."")
  - [mayuUAFServiceBaySmodOptionKCSelectProceed](mayuUAFServiceBaySmodOptionKCSelectProceed.md) (option: ""Sorry, I changed my mind."")
  - [mayuUAFServiceBaySmodOptionCCSelectProceed](mayuUAFServiceBaySmodOptionCCSelectProceed.md) (option: ""Sorry, I changed my mind."")
  - [mayuUAFServiceBaySmodOptionSelectProceedCancelShipSelection](mayuUAFServiceBaySmodOptionSelectProceedCancelShipSelection.md) (option: ""I changed my mind."")
  - [mayuUAFServiceBayDmodOptionSelector](mayuUAFServiceBayDmodOptionSelector.md) (option: "Return")
  - [mayuUAFServiceBayDmodOptionSelectKC](mayuUAFServiceBayDmodOptionSelectKC.md) (option: ""Sorry, I changed my mind."")
  - [mayuUAFServiceBayDmodOptionSelectCC](mayuUAFServiceBayDmodOptionSelectCC.md) (option: ""Sorry, I changed my mind."")
  - [mayuUAFServiceBayDmodOptionKCSelectProceed](mayuUAFServiceBayDmodOptionKCSelectProceed.md) (option: ""Sorry, I changed my mind."")
  - [mayuUAFServiceBayDmodOptionCCSelectProceed](mayuUAFServiceBayDmodOptionCCSelectProceed.md) (option: ""Sorry, I changed my mind."")
  - [mayuUAFServiceBayDmodOptionSelectProceedCancelShipSelection](mayuUAFServiceBayDmodOptionSelectProceedCancelShipSelection.md) (option: ""I changed my mind."")
  - [mayuUAFADCSHumanCrewConversionOptionSelectProceedCancelShipSelection](mayuUAFADCSHumanCrewConversionOptionSelectProceedCancelShipSelection.md) (option: ""I changed my mind."")
  - [mayuUAFADCSAutomatedConversionOptionSelectProceed](mayuUAFADCSAutomatedConversionOptionSelectProceed.md) (option: ""Sorry, I changed my mind."")
  - [mayuUAFADCSAutomatedConversionOptionSelectProceedCancelShipSelection](mayuUAFADCSAutomatedConversionOptionSelectProceedCancelShipSelection.md) (option: ""I changed my mind."")

## Conditions and variables checked

```
$option == UAFRemoverOptionESC
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

- Portrait of `(active person)`

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
ShowPersonVisual
#UAFOrbitalWorksService UAFclearDialog
#UAFModularSFXPlayer uaf_orbitalworks_menu_close
FireAll PopulateOptions
```
