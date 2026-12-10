# UAFRoboQueenClaimMaxRepInd

_Quest line: Queen Aeria and Roboqueen / Max rep rewards (Queen, Novaeria) and Neuko core exchange · rules.csv row 1519 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueenClaimMaxRepInd`

## How it starts / trigger

- **Trigger:** `UAF_PopulateVNSector`
- Fired by the game or the mod's Java code whenever `UAF_PopulateVNSector` runs and the conditions below are true.

## Conditions and variables checked

```
UAFVN isEnabled
UAFRelationCheck ">" 99
$id == uaf_roboqueen
!$player.UAFRoboQueenClaimMaxRep
UAFAccessLevel FactionMaxRep
UAFAccessLevel CheckCounterpart uaf_queen
```

Variables / flags checked: `$id`, `$player.UAFRoboQueenClaimMaxRep`

Condition commands: `UAFAccessLevel`, `UAFRelationCheck`, `UAFVN`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Claim the end-game reward"** (`UAFRoboQueenClaimMaxRep`)
  - Leads to: [UAFRoboQueenClaimMaxRepResp](UAFRoboQueenClaimMaxRepResp.md)
  - Availability: always shown

## Full script

```
SetOptionColor UAFRoboQueenClaimMaxRep highlight
```
