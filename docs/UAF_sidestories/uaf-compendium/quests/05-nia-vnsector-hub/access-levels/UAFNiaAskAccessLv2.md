# UAFNiaAskAccessLv2

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Access levels 1-3 and Omniscan · rules.csv row 806 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAccessLv2`

## How it starts / trigger

- **Trigger:** `AskAccessOptions`
- **Reached from:**
  - [UAFNiaAskAccessStart](UAFNiaAskAccessStart.md) (script: "FireAll AskAccessOptions")

## Conditions and variables checked

```
$id == uaf_niaauroria score:100
UAFRelationCheck ">" 20
UAFCommission UAFAccessEligibility
!$player.UAFNiaRecommendationInt
```

Variables / flags checked: `$id`, `$player.UAFNiaRecommendationInt`

Condition commands: `UAFCommission`, `UAFRelationCheck`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Ask about UAF Affiliate Program."** (`UAFAskAffiliateAccess`)
  - Leads to: [UAFNiaAskAccessLv2Response](UAFNiaAskAccessLv2Response.md), [UAFNiaAskAccessLv2ResponseB](UAFNiaAskAccessLv2ResponseB.md)
  - Availability: always shown

## Full script

```
(empty)
```
