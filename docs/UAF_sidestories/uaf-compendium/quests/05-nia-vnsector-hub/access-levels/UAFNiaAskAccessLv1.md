# UAFNiaAskAccessLv1

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Access levels 1-3 and Omniscan · rules.csv row 798 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAccessLv1`

## How it starts / trigger

- **Trigger:** `AskAccessOptions`
- **Reached from:**
  - [UAFNiaAskAccessStart](UAFNiaAskAccessStart.md) (script: "FireAll AskAccessOptions")

## Conditions and variables checked

```
$id == uaf_niaauroria score:100
UAFRelationCheck ">" 10
UAFCommission UAFAccessEligibility
!$player.UAFNiaRecommendation
```

Variables / flags checked: `$id`, `$player.UAFNiaRecommendation`

Condition commands: `UAFCommission`, `UAFRelationCheck`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Request the access of Nur Processing Plant"** (`UAFAskStjarnaAccess`)
  - Leads to: [UAFNiaAskAccessLv1Response](UAFNiaAskAccessLv1Response.md), [UAFNiaAskAccessLv1ResponseB](UAFNiaAskAccessLv1ResponseB.md)
  - Availability: always shown

## Full script

```
(empty)
```
