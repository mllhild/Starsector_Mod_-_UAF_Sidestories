# UAFVNAskMarketRoboResp

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 701 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFVNAskMarketRoboResp`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFVNAskRoboMarketOption`.
- **Reached from:**
  - [UAFVNAskMarketRoboInd](UAFVNAskMarketRoboInd.md) (option: ""How to gain access to Automata Logistics?"")

## Conditions and variables checked

```
$option == UAFVNAskRoboMarketOption
$id == uaf_roboqueen
```

Variables / flags checked: `$id`, `$option`

## Text shown

> "You're required to be commissioned by the Auroran Federation Navy and be in good relations with the Queen and myself." The artificial queen said while playing with her chibi aircraft toys floating in the air around her. // Placeholder

## Images shown

_No image change._

## Player options

- **""I see, thanks!""** (`UAFVNBackOption`)
  - Leads to: [UAFVNBack](UAFVNBack.md)
  - Availability: always shown

## Full script

```
(empty)
```
