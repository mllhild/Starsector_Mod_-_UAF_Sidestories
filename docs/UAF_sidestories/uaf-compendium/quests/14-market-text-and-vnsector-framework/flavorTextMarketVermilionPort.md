# flavorTextMarketVermilionPort

_Quest line: Market flavour text and VNSector framework · rules.csv row 1730 · [back to chart](README.md)_

## Event name (rules.csv id)

`flavorTextMarketVermilionPort`

## How it starts / trigger

- **Trigger:** `TradePanelFlavorText`
- Fired by the game or the mod's Java code whenever `TradePanelFlavorText` runs and the conditions below are true.

## Conditions and variables checked

```
$global.tradePanelMode == MARKET
$id == uaf_station_vermilion score:1000
```

Variables / flags checked: `$global.tradePanelMode`, `$id`

## Text shown

Extra text added by script:

```
AddText"Aboard Vermillion Station, you are greeted by an all too familiar sight: Thousands of spacers waiting around for permits, trades, and authorization. Aside from the handful of clean booths maintained and cleaned by Aurorans, most are occupied by merchants from other factions, though a majority are independent, selling possessions for the credits to establish a new life here. The handful of merchants from the core worlds stick out like a sore thumb and are all boothed close together, their security teams working hand in hand for their collective security. With the disgruntled look on the refugees' faces, it makes sense that they all band together to protect themselves from bitter, out-of-luck spacers." textGrayColor
```

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
AddText"Aboard Vermillion Station, you are greeted by an all too familiar sight: Thousands of spacers waiting around for permits, trades, and authorization. Aside from the handful of clean booths maintained and cleaned by Aurorans, most are occupied by merchants from other factions, though a majority are independent, selling possessions for the credits to establish a new life here. The handful of merchants from the core worlds stick out like a sore thumb and are all boothed close together, their security teams working hand in hand for their collective security. With the disgruntled look on the refugees' faces, it makes sense that they all band together to protect themselves from bitter, out-of-luck spacers." textGrayColor
```
