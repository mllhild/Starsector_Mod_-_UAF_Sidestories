# flavorTextGanchab

_Quest line: Market flavour text and VNSector framework · rules.csv row 1736 · [back to chart](README.md)_

## Event name (rules.csv id)

`flavorTextGanchab`

## How it starts / trigger

- **Trigger:** `TradePanelFlavorText`
- Fired by the game or the mod's Java code whenever `TradePanelFlavorText` runs and the conditions below are true.

## Conditions and variables checked

```
$global.tradePanelMode == MARKET
$id == uaf_clotho_station score:1000
```

Variables / flags checked: `$global.tradePanelMode`, `$id`

## Text shown

Extra text added by script:

```
AddText"Compared to the regular branches however, interests in anything related to the Aurorans are exceptionally high, with Tri-Tachyon officials constantly hound traders with questions about the Aurorans and blatantly seeking out any Auroran technologies or information. Some lucrative contracts offered by Tri-Tachyon are notably suspicious as well, revolving around 'secret missions' and 'corporate espionage'." textGrayColor
```

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
AddText"Compared to the regular branches however, interests in anything related to the Aurorans are exceptionally high, with Tri-Tachyon officials constantly hound traders with questions about the Aurorans and blatantly seeking out any Auroran technologies or information. Some lucrative contracts offered by Tri-Tachyon are notably suspicious as well, revolving around 'secret missions' and 'corporate espionage'." textGrayColor
```
