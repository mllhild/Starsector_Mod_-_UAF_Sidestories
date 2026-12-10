# mayuUAFADCSOptionsNevermind

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1379 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFADCSOptionsNevermind`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFADCSOptionESC`.
- **Reached from:**
  - [mayuUAFADCSOptions](mayuUAFADCSOptions.md) (option: "Cancel")
  - [mayuUAFADCSHumanCrewConversionOptionSelectProceed](mayuUAFADCSHumanCrewConversionOptionSelectProceed.md) (option: ""Sorry, I changed my mind."")

## Conditions and variables checked

```
$option == UAFADCSOptionESC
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
