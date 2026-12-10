# mayuUAFADCS

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1377 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFADCS`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$isPerson
$id == uaf_mayu score:1000
$market.id == uaf_nova_drive_yards_market
```

Variables / flags checked: `$id`, `$isPerson`, `$market.id`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Automata Directive Conversion Service"** (`UAFADCSOption`)
  - Leads to: [mayuUAFADCSOptions](mayuUAFADCSOptions.md)
  - Availability: always shown

## Full script

```
SetOptionColor UAFADCSOption "0,165,255,255"
```
