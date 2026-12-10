# UAFVNAskMarketQueenInd

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 704 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFVNAskMarketQueenInd`

## How it starts / trigger

- **Trigger:** `UAF_PopulateVNSector`
- Fired by the game or the mod's Java code whenever `UAF_PopulateVNSector` runs and the conditions below are true.

## Conditions and variables checked

```
UAFVN isEnabled
UAFRelationCheck ">" -1
$id == uaf_queen
!$player.UAFNovemberSubmarketPermit
```

Variables / flags checked: `$id`, `$player.UAFNovemberSubmarketPermit`

Condition commands: `UAFRelationCheck`, `UAFVN`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""How to gain access to November Auxillary?""** (`UAFVNAskQueenMarketOption`)
  - Leads to: [UAFVNAskMarketQueenResp](UAFVNAskMarketQueenResp.md)
  - Availability: always shown

## Full script

```
SetOptionColor UAFVNAskQueenMarketOption  highlight
```
