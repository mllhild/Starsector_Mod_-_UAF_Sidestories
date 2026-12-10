# UAFFavoniusIceCream

_Quest line: Ice Cream Red Flag event and Mayu / Favonius ice cream / Red Flag event · rules.csv row 1256 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFFavoniusIceCream`

## How it starts / trigger

- **Trigger:** `AddBarEvents`
- Fired by the game or the mod's Java code whenever `AddBarEvents` runs and the conditions below are true.

## Conditions and variables checked

```
$market.id == uaf_favonius_station_market
RepIsAtWorst $faction.id COOPERATIVE
```

Variables / flags checked: `$faction.id`, `$market.id`

Condition commands: `RepIsAtWorst`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Check out a crowded booth at the Favonius Beach."** (`UAFFavoniusIceCream_start`)
  - Leads to: [UAFFavoniusIceCreamStart](UAFFavoniusIceCreamStart.md)
  - Availability: always shown

## Full script

```
AddBarEvent UAFFavoniusIceCream_start "Check out a crowded booth at the Favonius Beach." highlight
```
