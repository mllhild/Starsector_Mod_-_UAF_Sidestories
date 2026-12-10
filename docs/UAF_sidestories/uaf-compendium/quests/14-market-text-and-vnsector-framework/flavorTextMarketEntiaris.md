# flavorTextMarketEntiaris

_Quest line: Market flavour text and VNSector framework · rules.csv row 1731 · [back to chart](README.md)_

## Event name (rules.csv id)

`flavorTextMarketEntiaris`

## How it starts / trigger

- **Trigger:** `TradePanelFlavorText`
- Fired by the game or the mod's Java code whenever `TradePanelFlavorText` runs and the conditions below are true.

## Conditions and variables checked

```
$global.tradePanelMode == MARKET
$id == uaf_ryoko score:1000
```

Variables / flags checked: `$global.tradePanelMode`, `$id`

## Text shown

Extra text added by script:

```
AddText"Looking over the concourse, the pirates and miners of Entiaris mingle here freely. Despite the difference in architecture, the concourse looks virtually indistinguishable from any other core world pirate hub, save for the tattered Federation banners have been ripped apart and used as rigging, ropes, and other various tethers to tie down the myriad spoils brought in by the pirates. You can see the faint glow of the old shipyards in the sky, lit up by the numerous welding torches tearing apart stolen vessels and disassembling Federation hardware for valuable components." textGrayColor
```

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
AddText"Looking over the concourse, the pirates and miners of Entiaris mingle here freely. Despite the difference in architecture, the concourse looks virtually indistinguishable from any other core world pirate hub, save for the tattered Federation banners have been ripped apart and used as rigging, ropes, and other various tethers to tie down the myriad spoils brought in by the pirates. You can see the faint glow of the old shipyards in the sky, lit up by the numerous welding torches tearing apart stolen vessels and disassembling Federation hardware for valuable components." textGrayColor
```
