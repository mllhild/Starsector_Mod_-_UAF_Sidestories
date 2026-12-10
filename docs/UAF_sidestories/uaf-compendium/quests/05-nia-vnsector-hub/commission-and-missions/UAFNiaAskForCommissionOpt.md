# UAFNiaAskForCommissionOpt

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Commission, pardon, mission list · rules.csv row 841 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskForCommissionOpt`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_niaauroria score:100
UAFRelationCheck ">" 29
!Commission hasFactionCommission
```

Variables / flags checked: `$id`

Condition commands: `UAFRelationCheck`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""I'd like to be commissioned by United Aurora Federation""** (`cmsn_askCommission`)
  - Leads to: [cmsn_meetsCriteria_uaf](../../01-greetings-commission-keycard-turnin/cmsn_meetsCriteria_uaf.md) _[Fleet greetings, Nia commission intro, keycard turn-in]_, [UAFNiaAskForCommissionOptCriteriaMet](UAFNiaAskForCommissionOptCriteriaMet.md), [UAFNiaDoesNotMeetCriteria](UAFNiaDoesNotMeetCriteria.md), [UAFNiaMeetsCriteria](UAFNiaMeetsCriteria.md)
  - Availability:
    - set disabled by [UAFNiaDoesNotMeetCriteria](UAFNiaDoesNotMeetCriteria.md) when `$id == uaf_niaauroria; $option == cmsn_askCommission; !UAFCommission playerMeetsCriteria`

## Full script

```
(empty)
```
