# flavorTextLosScrapyard

_Quest line: Market flavour text and VNSector framework · rules.csv row 1737 · [back to chart](README.md)_

## Event name (rules.csv id)

`flavorTextLosScrapyard`

## How it starts / trigger

- **Trigger:** `TradePanelFlavorText`
- Fired by the game or the mod's Java code whenever `TradePanelFlavorText` runs and the conditions below are true.

## Conditions and variables checked

```
$global.tradePanelMode == MARKET
$id == uaf_namnlos_station score:1000
```

Variables / flags checked: `$global.tradePanelMode`, `$id`

## Text shown

Extra text added by script:

```
AddText"Makeshift stalls and improvised shelves are in abundance on Los Scrapyard. Every eye here is keen on profit, trying to peddle something from the scrap heap, searching for a bargain that will help keep their mouths fed and their bodies warm. People here are shifty at best and itching to pull the trigger at worst. Los Scrappers will generally stay out of minor disputes so long as trade isn't too badly disturbed. However, get on their wrong side and they'll give you a one-way direct trip to Atropos. Via airlock." textGrayColor
```

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
AddText"Makeshift stalls and improvised shelves are in abundance on Los Scrapyard. Every eye here is keen on profit, trying to peddle something from the scrap heap, searching for a bargain that will help keep their mouths fed and their bodies warm. People here are shifty at best and itching to pull the trigger at worst. Los Scrappers will generally stay out of minor disputes so long as trade isn't too badly disturbed. However, get on their wrong side and they'll give you a one-way direct trip to Atropos. Via airlock." textGrayColor
```
