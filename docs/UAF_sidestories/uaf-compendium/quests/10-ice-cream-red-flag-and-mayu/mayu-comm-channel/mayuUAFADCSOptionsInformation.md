# mayuUAFADCSOptionsInformation

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1380 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFADCSOptionsInformation`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFADCSInfo`.
- **Reached from:**
  - [mayuUAFADCSOptions](mayuUAFADCSOptions.md) (option: ""I want to know how the conversion works."")

## Conditions and variables checked

```
$option == UAFADCSInfo
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

- Sound/music: `UAFModularSFXPlayer uaf_orbitalworks_menu_open`

## Player options

- **"Close the manual"** (`UAFADCSInfoBack`)
  - Leads to: [mayuUAFADCSOptionsInformationBack](mayuUAFADCSOptionsInformationBack.md)
  - Availability: always shown

## Full script

```
UAFAutomataDirectiveConversionService UAFrequirementsInfo
UAFModularSFXPlayer uaf_orbitalworks_menu_open
```
