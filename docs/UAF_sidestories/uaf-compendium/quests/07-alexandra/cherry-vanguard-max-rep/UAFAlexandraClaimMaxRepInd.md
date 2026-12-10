# UAFAlexandraClaimMaxRepInd

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Max rep reward: Cherry Vanguard · rules.csv row 1142 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraClaimMaxRepInd`

## How it starts / trigger

- **Trigger:** `UAF_PopulateVNSector`
- Fired by the game or the mod's Java code whenever `UAF_PopulateVNSector` runs and the conditions below are true.

## Conditions and variables checked

```
UAFVN isEnabled
UAFRelationCheck ">" 99
$id == uaf_alexandra
!$player.UAFAlexandraClaimMaxRep
UAFAccessLevel FactionMaxRep
```

Variables / flags checked: `$id`, `$player.UAFAlexandraClaimMaxRep`

Condition commands: `UAFAccessLevel`, `UAFRelationCheck`, `UAFVN`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Ask about the XXL-Class Hyper Freighter"** (`UAFAlexandraClaimMaxRep`)
  - Leads to: [UAFAlexandraClaimMaxRepResp](UAFAlexandraClaimMaxRepResp.md)
  - Availability: always shown

## Full script

```
SetOptionColor UAFAlexandraClaimMaxRep highlight
```
