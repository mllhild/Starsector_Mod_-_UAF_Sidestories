# UAFQueenAskPermit

_Quest line: Queen Aeria and Roboqueen / Queen Aeria conversations and Automata High Command access · rules.csv row 1204 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenAskPermit`

## How it starts / trigger

- **Trigger:** `UAF_PopulateVNSector`
- Fired by the game or the mod's Java code whenever `UAF_PopulateVNSector` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_queen score:100
UAFRelationCheck ">" 49
!$player.UAFNovemberSubmarketPermit
```

Variables / flags checked: `$id`, `$player.UAFNovemberSubmarketPermit`

Condition commands: `UAFRelationCheck`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Ask for access for the November Surplus Logistics"** (`UAFQueenAskPermit`)
  - Leads to: [UAFQueenAskingPermit](UAFQueenAskingPermit.md), [UAFQueenAskingPermitIce](UAFQueenAskingPermitIce.md)
  - Availability: always shown

## Full script

```
SetOptionColor UAFQueenAskPermit highlight
```
