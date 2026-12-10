# UAFVNAskMarketRoboInd

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 700 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFVNAskMarketRoboInd`

## How it starts / trigger

- **Trigger:** `UAF_PopulateVNSector`
- Fired by the game or the mod's Java code whenever `UAF_PopulateVNSector` runs and the conditions below are true.

## Conditions and variables checked

```
UAFVN isEnabled
UAFRelationCheck ">" -1
$id == uaf_roboqueen
!$player.UAFAutomataSubmarketPermit
```

Variables / flags checked: `$id`, `$player.UAFAutomataSubmarketPermit`

Condition commands: `UAFRelationCheck`, `UAFVN`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""How to gain access to Automata Logistics?""** (`UAFVNAskRoboMarketOption`)
  - Leads to: [UAFVNAskMarketRoboResp](UAFVNAskMarketRoboResp.md)
  - Availability: always shown

## Full script

```
(empty)
```
