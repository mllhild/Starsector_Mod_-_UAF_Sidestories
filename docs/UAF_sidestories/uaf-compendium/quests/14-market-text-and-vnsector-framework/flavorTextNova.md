# flavorTextNova

_Quest line: Market flavour text and VNSector framework · rules.csv row 1733 · [back to chart](README.md)_

## Event name (rules.csv id)

`flavorTextNova`

## How it starts / trigger

- **Trigger:** `TradePanelFlavorText`
- Fired by the game or the mod's Java code whenever `TradePanelFlavorText` runs and the conditions below are true.

## Conditions and variables checked

```
$global.tradePanelMode == MARKET
$id == uaf_nova_drive_yards score:1000
```

Variables / flags checked: `$global.tradePanelMode`, `$id`

## Text shown

Extra text added by script:

```
AddText"For a shipyard, the observation-deck-turned-main-concourse of the Nova Drive Yards played host to a wide variety of goods and services as well as a dedicated dealership for new ships. The massive viewports gave an almost uninterrupted view of the surrounding shipyards, where a great many ships moved in and out for maintenance, some filled with brand new ships under construction. However, the biggest attraction was the dock nearest to the concourse: from here, prospective buyers could select a ship to purchase, and watch it be built in person." textGrayColor
```

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
AddText"For a shipyard, the observation-deck-turned-main-concourse of the Nova Drive Yards played host to a wide variety of goods and services as well as a dedicated dealership for new ships. The massive viewports gave an almost uninterrupted view of the surrounding shipyards, where a great many ships moved in and out for maintenance, some filled with brand new ships under construction. However, the biggest attraction was the dock nearest to the concourse: from here, prospective buyers could select a ship to purchase, and watch it be built in person." textGrayColor
```
