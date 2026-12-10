# flavorTextMarketNur

_Quest line: Market flavour text and VNSector framework · rules.csv row 1732 · [back to chart](README.md)_

## Event name (rules.csv id)

`flavorTextMarketNur`

## How it starts / trigger

- **Trigger:** `TradePanelFlavorText`
- Fired by the game or the mod's Java code whenever `TradePanelFlavorText` runs and the conditions below are true.

## Conditions and variables checked

```
$global.tradePanelMode == MARKET
$id == uaf_nur_station score:1000
```

Variables / flags checked: `$global.tradePanelMode`, `$id`

## Text shown

Extra text added by script:

```
AddText"While controlled by the UAF, there are relatively few uniformed personnel amidst the masses. Neukos are virtually non-existent, standing only behind counters with armed Federation guards. Assorted parts and forcefully disconnected limbs suggest that there used to be more. However, given that there is now a pirate gang carrying out drug deals behind the bar, it's safe to say they were removed in order to prevent theft and sales of “cybernetics” on the black market. The mercenaries that replaced them are notably less friendly, and far less professional. And you’re fairly certain at least some of them are just pirates playing dress up." textGrayColor
```

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
AddText"While controlled by the UAF, there are relatively few uniformed personnel amidst the masses. Neukos are virtually non-existent, standing only behind counters with armed Federation guards. Assorted parts and forcefully disconnected limbs suggest that there used to be more. However, given that there is now a pirate gang carrying out drug deals behind the bar, it's safe to say they were removed in order to prevent theft and sales of “cybernetics” on the black market. The mercenaries that replaced them are notably less friendly, and far less professional. And you’re fairly certain at least some of them are just pirates playing dress up." textGrayColor
```
