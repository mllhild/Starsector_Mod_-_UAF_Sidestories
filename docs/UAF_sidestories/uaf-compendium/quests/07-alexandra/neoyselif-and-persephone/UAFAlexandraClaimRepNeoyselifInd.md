# UAFAlexandraClaimRepNeoyselifInd

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 977 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraClaimRepNeoyselifInd`

## How it starts / trigger

- **Trigger:** `UAF_PopulateVNSector`
- Fired by the game or the mod's Java code whenever `UAF_PopulateVNSector` runs and the conditions below are true.

## Conditions and variables checked

```
UAFVN isEnabled
UAFRelationCheck ">" 49
$id == uaf_alexandra
$player.UAFNiaRecommendation
!$global.UAFAlexandraClaimNeoyselif
```

Variables / flags checked: `$global.UAFAlexandraClaimNeoyselif`, `$id`, `$player.UAFNiaRecommendation`

Condition commands: `UAFRelationCheck`, `UAFVN`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"XL-Class Combat Freighter"** (`UAFAlexandraClaimNeoyselif`)
  - Leads to: [UAFAlexandraClaimRepNeoyselif2](UAFAlexandraClaimRepNeoyselif2.md)
  - Availability: always shown

## Full script

```
SetOptionColor UAFAlexandraClaimNeoyselif highlight
```
