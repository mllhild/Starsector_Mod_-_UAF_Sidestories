# mayuUAFADCSOptionsInformationBack

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1381 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFADCSOptionsInformationBack`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFADCSInfoBack`.
- **Reached from:**
  - [mayuUAFADCSOptionsInformation](mayuUAFADCSOptionsInformation.md) (option: "Close the manual")

## Conditions and variables checked

```
$option == UAFADCSInfoBack
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireAll PopulateOptions
```
