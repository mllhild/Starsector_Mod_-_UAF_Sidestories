# UAFRoboQueenClaimMaxRepInd2

_Quest line: Queen Aeria and Roboqueen / Max rep rewards (Queen, Novaeria) and Neuko core exchange · rules.csv row 1528 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueenClaimMaxRepInd2`

## How it starts / trigger

- **Trigger:** `UAF_PopulateVNSector`
- Fired by the game or the mod's Java code whenever `UAF_PopulateVNSector` runs and the conditions below are true.

## Conditions and variables checked

```
UAFVN isEnabled
UAFRelationCheck ">" 54
$id == uaf_roboqueen
!$player.UAFRoboQueenClaimMaxRep2
```

Variables / flags checked: `$id`, `$player.UAFRoboQueenClaimMaxRep2`

Condition commands: `UAFRelationCheck`, `UAFVN`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Ask about the Assault Battleship"** (`UAFRoboQueenClaimMaxRep2`)
  - Leads to: [UAFRoboQueenClaimMaxRepResp2](UAFRoboQueenClaimMaxRepResp2.md)
  - Availability: always shown

## Full script

```
SetOptionColor UAFRoboQueenClaimMaxRep2  highlight
```
