# mayuUAFServiceBayOptionsInformationBack

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1326 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFServiceBayOptionsInformationBack`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFServiceBayInfoBack`.
- **Reached from:**
  - [mayuUAFServiceBayOptionsInformation](mayuUAFServiceBayOptionsInformation.md) (option: "Close the manual")

## Conditions and variables checked

```
$option == UAFServiceBayInfoBack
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
