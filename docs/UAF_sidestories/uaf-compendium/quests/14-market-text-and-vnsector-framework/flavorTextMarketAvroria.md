# flavorTextMarketAvroria

_Quest line: Market flavour text and VNSector framework · rules.csv row 1728 · [back to chart](README.md)_

## Event name (rules.csv id)

`flavorTextMarketAvroria`

## How it starts / trigger

- **Trigger:** `TradePanelFlavorText`
- Fired by the game or the mod's Java code whenever `TradePanelFlavorText` runs and the conditions below are true.

## Conditions and variables checked

```
$global.tradePanelMode == MARKET
$id == uaf_new_auroria score:1000
```

Variables / flags checked: `$global.tradePanelMode`, `$id`

## Text shown

Extra text added by script:

```
AddText"With all the people milling about the plaza, you’d be forgiven for thinking that the United Aurora Federation had lived here for hundreds of years. Fashion stores, cafés, and restaurants broken up by the occasional military surplus store and military checkpoint. Most of the bureaucracy was hidden away within the skyscrapers that make up the city’s administrative center. For any other resident of the Persean Sector, it's eerily peaceful here, far removed from the violence and cut throats of the core worlds. Had it not been for all the stores being manned by Neukos and a vast majority of the pedestrians being in uniform, you would have never guessed that this was a military HQ and not a civilian resort world." textGrayColor
```

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
AddText"With all the people milling about the plaza, you’d be forgiven for thinking that the United Aurora Federation had lived here for hundreds of years. Fashion stores, cafés, and restaurants broken up by the occasional military surplus store and military checkpoint. Most of the bureaucracy was hidden away within the skyscrapers that make up the city’s administrative center. For any other resident of the Persean Sector, it's eerily peaceful here, far removed from the violence and cut throats of the core worlds. Had it not been for all the stores being manned by Neukos and a vast majority of the pedestrians being in uniform, you would have never guessed that this was a military HQ and not a civilian resort world." textGrayColor
```
