# UAFNiaAskAccessLv3

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Access levels 1-3 and Omniscan · rules.csv row 821 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAccessLv3`

## How it starts / trigger

- **Trigger:** `AskAccessOptions`
- **Reached from:**
  - [UAFNiaAskAccessStart](UAFNiaAskAccessStart.md) (script: "FireAll AskAccessOptions")

## Conditions and variables checked

```
$id == uaf_niaauroria score:100
UAFRelationCheck ">" 49
UAFCommission UAFAccessEligibility
!$player.UAFNiaRecommendation2
```

Variables / flags checked: `$id`, `$player.UAFNiaRecommendation2`

Condition commands: `UAFCommission`, `UAFRelationCheck`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Request the audience with the Monarch"** (`UAFAskAuroriaAccess`)
  - Leads to: [UAFNiaAskAccessLv3Response](UAFNiaAskAccessLv3Response.md), [UAFNiaAskAccessLv3ResponseB](UAFNiaAskAccessLv3ResponseB.md)
  - Availability: always shown

## Full script

```
(empty)
```
