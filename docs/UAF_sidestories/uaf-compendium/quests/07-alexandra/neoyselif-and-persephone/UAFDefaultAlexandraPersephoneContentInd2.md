# UAFDefaultAlexandraPersephoneContentInd2

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 999 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneContentInd2`

## How it starts / trigger

- **Trigger:** `UAF_PopulateVNSector`
- Fired by the game or the mod's Java code whenever `UAF_PopulateVNSector` runs and the conditions below are true.

## Conditions and variables checked

```
UAFVN isEnabled
UAFRelationCheck ">" 65
$id == uaf_alexandra
$player.UAFNiaRecommendation
$global.UAFAlexandraClaimMaxRep2
#Commission hasFactionCommission
!$global.AlexandraPersephoneRecruitIntro
```

Variables / flags checked: `$global.AlexandraPersephoneRecruitIntro`, `$global.UAFAlexandraClaimMaxRep2`, `$id`, `$player.UAFNiaRecommendation`

Condition commands: `#Commission`, `UAFRelationCheck`, `UAFVN`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"She wants you to meet someone"** (`UAFDefaultAlexandraPersephoneStartOption`)
  - Leads to: [UAFDefaultAlexandraPersephoneStartIntro](UAFDefaultAlexandraPersephoneStartIntro.md)
  - Availability: always shown

## Full script

```
SetOptionColor UAFDefaultAlexandraPersephoneStartOption highlight
```
