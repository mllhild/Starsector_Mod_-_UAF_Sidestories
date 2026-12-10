# flavorTextFavonius

_Quest line: Market flavour text and VNSector framework · rules.csv row 1734 · [back to chart](README.md)_

## Event name (rules.csv id)

`flavorTextFavonius`

## How it starts / trigger

- **Trigger:** `TradePanelFlavorText`
- Fired by the game or the mod's Java code whenever `TradePanelFlavorText` runs and the conditions below are true.

## Conditions and variables checked

```
$global.tradePanelMode == MARKET
$id == uaf_favonius score:1000
```

Variables / flags checked: `$global.tradePanelMode`, `$id`

## Text shown

Extra text added by script:

```
AddText"The open-air plaza was bustling with tourists going booth to booth. Ice cream stands, souvenir shops, and tourist attractions were everywhere. Most notable were the Neuko hives, which in addition to maintaining all the individual units, allowed for the renting out of civilian models for various purposes, including tour guides, baby sitters, and companionship among other things. You feel a little out of place, still wearing your space suit, but you’re here on business right now, you can explore the attractions another time." textGrayColor
```

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
AddText"The open-air plaza was bustling with tourists going booth to booth. Ice cream stands, souvenir shops, and tourist attractions were everywhere. Most notable were the Neuko hives, which in addition to maintaining all the individual units, allowed for the renting out of civilian models for various purposes, including tour guides, baby sitters, and companionship among other things. You feel a little out of place, still wearing your space suit, but you’re here on business right now, you can explore the attractions another time." textGrayColor
```
