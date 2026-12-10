# UAFQueenClaimMaxRepInd2

_Quest line: Queen Aeria and Roboqueen / Max rep rewards (Queen, Novaeria) and Neuko core exchange · rules.csv row 1508 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenClaimMaxRepInd2`

## How it starts / trigger

- **Trigger:** `UAF_PopulateVNSector`
- Fired by the game or the mod's Java code whenever `UAF_PopulateVNSector` runs and the conditions below are true.

## Conditions and variables checked

```
UAFVN isEnabled
UAFRelationCheck ">" 55
$id == uaf_queen
!$player.UAFQueenClaimMaxRep2
UAFAccessLevel FactionMaxRep
```

Variables / flags checked: `$id`, `$player.UAFQueenClaimMaxRep2`

Condition commands: `UAFAccessLevel`, `UAFRelationCheck`, `UAFVN`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Claim a special ship"** (`UAFQueenClaimMaxRep2`)
  - Leads to: [UAFQueenClaimMaxRepResp2](UAFQueenClaimMaxRepResp2.md)
  - Availability: always shown

## Full script

```
SetOptionColor UAFQueenClaimMaxRep2 highlight
```
