# mayuUAFServiceBayOptionsInformation

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1325 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFServiceBayOptionsInformation`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFServiceBayInfo`.
- **Reached from:**
  - [mayuUAFServiceBayOptions](mayuUAFServiceBayOptions.md) (option: ""I want to know how it works."")

## Conditions and variables checked

```
$option == UAFServiceBayInfo
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

- Sound/music: `UAFModularSFXPlayer uaf_orbitalworks_menu_open`

## Player options

- **"Close the manual"** (`UAFServiceBayInfoBack`)
  - Leads to: [mayuUAFServiceBayOptionsInformationBack](mayuUAFServiceBayOptionsInformationBack.md)
  - Availability: always shown

## Full script

```
UAFOrbitalWorksService UAFrequirementsInfo
UAFModularSFXPlayer uaf_orbitalworks_menu_open
```
