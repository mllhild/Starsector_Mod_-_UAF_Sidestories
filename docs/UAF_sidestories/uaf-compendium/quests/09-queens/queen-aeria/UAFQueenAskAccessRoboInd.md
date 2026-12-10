# UAFQueenAskAccessRoboInd

_Quest line: Queen Aeria and Roboqueen / Queen Aeria conversations and Automata High Command access · rules.csv row 1211 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenAskAccessRoboInd`

## How it starts / trigger

- **Trigger:** `UAF_PopulateVNSector`
- Fired by the game or the mod's Java code whenever `UAF_PopulateVNSector` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_queen score:100
UAFRelationCheck ">" 19
UAFCommission UAFAccessEligibility
!$player.UAFQueenRecommendation
```

Variables / flags checked: `$id`, `$player.UAFQueenRecommendation`

Condition commands: `UAFCommission`, `UAFRelationCheck`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Request access to Automata High Command"** (`UAFAskRoboAccess`)
  - Leads to: [UAFQueenAskAccessRoboResponse](UAFQueenAskAccessRoboResponse.md), [UAFQueenAskAccessRoboResponseB](UAFQueenAskAccessRoboResponseB.md)
  - Availability: always shown

## Full script

```
SetOptionColor UAFAskRoboAccess highlight
```
