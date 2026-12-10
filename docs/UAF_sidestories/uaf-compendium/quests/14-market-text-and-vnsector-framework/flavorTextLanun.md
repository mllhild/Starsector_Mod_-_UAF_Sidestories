# flavorTextLanun

_Quest line: Market flavour text and VNSector framework · rules.csv row 1738 · [back to chart](README.md)_

## Event name (rules.csv id)

`flavorTextLanun`

## How it starts / trigger

- **Trigger:** `TradePanelFlavorText`
- Fired by the game or the mod's Java code whenever `TradePanelFlavorText` runs and the conditions below are true.

## Conditions and variables checked

```
$global.tradePanelMode == MARKET
$id == uaf_lanun_station score:1000
```

Variables / flags checked: `$global.tradePanelMode`, `$id`

## Text shown

Extra text added by script:

```
AddText"Lanun has clearly seen better days. Through the dim, antiquated lighting (sometimes even candlelight), one can see where one occupant built upon their predecessor's work. Vast work areas for mineral processing suddenly give way to trade squares and bazaars, only to be watched by Hegemony bunker slits overseeing fields of fire. The people of Lanun are fiery, especially in such proximity to the Federation. Many have heard of the soulless monsters wrought from the false paradise of New Aurora. Many more are all too eager to take up arms against the foreign infidels. Young fighters are born on Lanun every day, and many await the day of reckoning that will arrive at the Aurorans' threshold." textGrayColor
```

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
AddText"Lanun has clearly seen better days. Through the dim, antiquated lighting (sometimes even candlelight), one can see where one occupant built upon their predecessor's work. Vast work areas for mineral processing suddenly give way to trade squares and bazaars, only to be watched by Hegemony bunker slits overseeing fields of fire. The people of Lanun are fiery, especially in such proximity to the Federation. Many have heard of the soulless monsters wrought from the false paradise of New Aurora. Many more are all too eager to take up arms against the foreign infidels. Young fighters are born on Lanun every day, and many await the day of reckoning that will arrive at the Aurorans' threshold." textGrayColor
```
