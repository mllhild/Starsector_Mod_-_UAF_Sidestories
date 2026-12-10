# UAFDefaultAlexandraPersephoneContentAgain

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1126 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneContentAgain`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$isPerson
$player.UAFNiaRecommendation
#UAFRelationCheck ">" 65
$global.UAFAlexandraClaimMaxRep2
#Commission hasFactionCommission
$global.AlexandraPersephoneRecruitIntro
!$global.AlexandraPersephoneRecruitFirstTime
!$global.AlexandraPersephoneRecruitSecondTime
```

Variables / flags checked: `$global.AlexandraPersephoneRecruitFirstTime`, `$global.AlexandraPersephoneRecruitIntro`, `$global.AlexandraPersephoneRecruitSecondTime`, `$global.UAFAlexandraClaimMaxRep2`, `$isPerson`, `$player.UAFNiaRecommendation`

Condition commands: `#Commission`, `#UAFRelationCheck`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Ask about Persephone"** (`UAFDefaultAlexandraPersephoneStartOptionAgain`)
  - Leads to: [UAFDefaultAlexandraPersephoneStartIntroAgain](UAFDefaultAlexandraPersephoneStartIntroAgain.md)
  - Availability: always shown

## Full script

```
SetOptionColor UAFDefaultAlexandraPersephoneStartOptionAgain highlight
```
