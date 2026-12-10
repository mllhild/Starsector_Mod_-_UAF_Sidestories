# UAFNiaAskAccessLv2Bakery

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Access levels 1-3 and Omniscan · rules.csv row 815 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAccessLv2Bakery`

## How it starts / trigger

- **Trigger:** `AskAccessOptions`
- **Reached from:**
  - [UAFNiaAskAccessStart](UAFNiaAskAccessStart.md) (script: "FireAll AskAccessOptions")

## Conditions and variables checked

```
$id == uaf_niaauroria score:100
UAFRelationCheck ">" 30
UAFCommission UAFAccessEligibility
!$global.uaf_bakery_permit
```

Variables / flags checked: `$global.uaf_bakery_permit`, `$id`

Condition commands: `UAFCommission`, `UAFRelationCheck`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Ask about making a branch of UAF Interdimensional Confectionary"** (`UAFAskBakeryAccess`)
  - Leads to: [UAFNiaAskAccessLv2BakeryResponse](UAFNiaAskAccessLv2BakeryResponse.md)
  - Availability: always shown

## Full script

```
(empty)
```
