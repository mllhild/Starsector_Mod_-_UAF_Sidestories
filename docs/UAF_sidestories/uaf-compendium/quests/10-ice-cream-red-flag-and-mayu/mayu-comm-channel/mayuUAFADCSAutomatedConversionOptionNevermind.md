# mayuUAFADCSAutomatedConversionOptionNevermind

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1404 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFADCSAutomatedConversionOptionNevermind`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_ADCSescapeAutomatedReverter`.
- No rule in rules.csv offers this option; it is added by the mod's Java code or by the base game.

## Conditions and variables checked

```
$option == uaf_ADCSescapeAutomatedReverter
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

- Sound/music: `UAFModularSFXPlayer uaf_orbitalworks_menu_close`

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireAll PopulateOptions
UAFModularSFXPlayer uaf_orbitalworks_menu_close
```
