# UAFFavoniusIceCreamRedFlagEvent

_Quest line: Ice Cream Red Flag event and Mayu / Favonius ice cream / Red Flag event · rules.csv row 1264 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFFavoniusIceCreamRedFlagEvent`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$faction.id == uaf
$market.id == uaf_favonius_station_market
#RepIsAtWorst $faction.id FRIENDLY
$global.UAFHasTakenIceCream
!$global.UAFRedFlagEventMet
```

Variables / flags checked: `$faction.id`, `$global.UAFHasTakenIceCream`, `$global.UAFRedFlagEventMet`, `$market.id`

Condition commands: `#RepIsAtWorst`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Visit the ice cream booth at the Favonius Beach"** (`FavoniusRedFlagEvent`)
  - Leads to: [UAFFavoniusIceCreamRedFlagEventIntro](UAFFavoniusIceCreamRedFlagEventIntro.md)
  - Availability:
    - tooltip: "Ride a shuttle down."

## Full script

```
SetOptionColor FavoniusRedFlagEvent highlight
SetTooltip FavoniusRedFlagEvent "Ride a shuttle down."
```
