# UAFRoboQueenAskPermit

_Quest line: Queen Aeria and Roboqueen / Roboqueen conversations · rules.csv row 1177 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueenAskPermit`

## How it starts / trigger

- **Trigger:** `UAF_PopulateVNSector`
- Fired by the game or the mod's Java code whenever `UAF_PopulateVNSector` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_roboqueen score:100
$player.UAFQueenRecommendation
UAFRelationCheck ">" 49
!$player.UAFAutomataSubmarketPermit
```

Variables / flags checked: `$id`, `$player.UAFAutomataSubmarketPermit`, `$player.UAFQueenRecommendation`

Condition commands: `UAFRelationCheck`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Ask for access to the Automata Surplus market"** (`UAFRoboqueenAskPermit`)
  - Leads to: [UAFRoboQueenAskingPermit](UAFRoboQueenAskingPermit.md)
  - Availability: always shown

## Full script

```
SetOptionColor UAFRoboqueenAskPermit highlight
```
