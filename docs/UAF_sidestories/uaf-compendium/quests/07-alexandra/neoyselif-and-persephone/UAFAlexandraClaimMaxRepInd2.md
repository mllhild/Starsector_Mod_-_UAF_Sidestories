# UAFAlexandraClaimMaxRepInd2

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 989 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraClaimMaxRepInd2`

## How it starts / trigger

- **Trigger:** `UAF_PopulateVNSector`
- Fired by the game or the mod's Java code whenever `UAF_PopulateVNSector` runs and the conditions below are true.

## Conditions and variables checked

```
UAFVN isEnabled
UAFRelationCheck ">" 54
$id == uaf_alexandra
$player.UAFNiaRecommendation
#Commission hasFactionCommission
!$global.UAFAlexandraClaimMaxRep2
```

Variables / flags checked: `$global.UAFAlexandraClaimMaxRep2`, `$id`, `$player.UAFNiaRecommendation`

Condition commands: `#Commission`, `UAFRelationCheck`, `UAFVN`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Ask about the strategic battlecruiser"** (`UAFAlexandraClaimMaxRep2`)
  - Leads to: [UAFAlexandraClaimMaxRepResp2](UAFAlexandraClaimMaxRepResp2.md)
  - Availability: always shown

## Full script

```
SetOptionColor UAFAlexandraClaimMaxRep2 highlight
```
