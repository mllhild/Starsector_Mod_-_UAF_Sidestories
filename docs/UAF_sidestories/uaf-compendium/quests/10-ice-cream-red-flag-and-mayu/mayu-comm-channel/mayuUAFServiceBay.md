# mayuUAFServiceBay

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1322 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFServiceBay`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$isPerson
$id == uaf_mayu score:1000
$market.id == uaf_nova_drive_yards_market
#$personFaction.id == uaf
```

Variables / flags checked: `$id`, `$isPerson`, `$market.id`, `$personFaction.id`

Condition commands: `#$personFaction.id`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Gain access to Nova Drive Yards Service Bay"** (`UAFServiceBayOption`)
  - Leads to: [mayuUAFServiceBayOptions](mayuUAFServiceBayOptions.md)
  - Availability: always shown

## Full script

```
SetOptionColor UAFServiceBayOption "250,160,200,255"
```
