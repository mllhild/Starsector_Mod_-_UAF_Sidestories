# flavorTextMarketLunamun

_Quest line: Market flavour text and VNSector framework · rules.csv row 1729 · [back to chart](README.md)_

## Event name (rules.csv id)

`flavorTextMarketLunamun`

## How it starts / trigger

- **Trigger:** `TradePanelFlavorText`
- Fired by the game or the mod's Java code whenever `TradePanelFlavorText` runs and the conditions below are true.

## Conditions and variables checked

```
$global.tradePanelMode == MARKET
$id == uaf_lunamun score:1000
```

Variables / flags checked: `$global.tradePanelMode`, `$id`

## Text shown

Extra text added by script:

```
AddText"After making your way through the underground hangar complex, you come across an open-air concourse… Well, open-space concourse. The shield over the crater’s surface protects the area from a variety of hazards, whether that be meteorites, or falling debris and stray attacks from space battles. A variety of vendors are scattered around, booths showing off various goods and holos of ships for sale. Above are the silhouettes of the Lunamun shipyards, backlit by a crystal clear view of New Aurora. A breathtaking sight compared to when looking at Lunamun from New Aurora." textGrayColor
```

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
AddText"After making your way through the underground hangar complex, you come across an open-air concourse… Well, open-space concourse. The shield over the crater’s surface protects the area from a variety of hazards, whether that be meteorites, or falling debris and stray attacks from space battles. A variety of vendors are scattered around, booths showing off various goods and holos of ships for sale. Above are the silhouettes of the Lunamun shipyards, backlit by a crystal clear view of New Aurora. A breathtaking sight compared to when looking at Lunamun from New Aurora." textGrayColor
```
