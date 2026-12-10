# UAFQueenClaimMaxRepInd

_Quest line: Queen Aeria and Roboqueen / Max rep rewards (Queen, Novaeria) and Neuko core exchange · rules.csv row 1498 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenClaimMaxRepInd`

## How it starts / trigger

- **Trigger:** `UAF_PopulateVNSector`
- Fired by the game or the mod's Java code whenever `UAF_PopulateVNSector` runs and the conditions below are true.

## Conditions and variables checked

```
UAFVN isEnabled
UAFRelationCheck ">" 99
$id == uaf_queen
!$player.UAFQueenClaimMaxRep
UAFAccessLevel FactionMaxRep
UAFAccessLevel CheckCounterpart uaf_roboqueen
```

Variables / flags checked: `$id`, `$player.UAFQueenClaimMaxRep`

Condition commands: `UAFAccessLevel`, `UAFRelationCheck`, `UAFVN`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Claim the end-game reward"** (`UAFQueenClaimMaxRep`)
  - Leads to: [UAFQueenClaimMaxRepResp](UAFQueenClaimMaxRepResp.md)
  - Availability: always shown

## Full script

```
SetOptionColor UAFQueenClaimMaxRep highlight
```
