# UAFNiaAskForCommissionOptRec

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Commission, pardon, mission list · rules.csv row 842 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskForCommissionOptRec`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_niaauroria score:100
UAFRelationCheck ">" 9
!Commission hasFactionCommission
$player.hasUAFRecommendation
```

Variables / flags checked: `$id`, `$player.hasUAFRecommendation`

Condition commands: `UAFRelationCheck`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""I have a recommendation to apply for UAF Commission from $global.UAF_RecommendationSeal""** (`cmsn_askCommissionRec`)
  - Leads to: [UAFNiaAskForCommissionOptCriteriaMetRec](UAFNiaAskForCommissionOptCriteriaMetRec.md)
  - Availability: always shown

## Full script

```
(empty)
```
