# UAFNiaAskAccessOmniscan

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Access levels 1-3 and Omniscan · rules.csv row 830 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAccessOmniscan`

## How it starts / trigger

- **Trigger:** `AskAccessOptions`
- **Reached from:**
  - [UAFNiaAskAccessStart](UAFNiaAskAccessStart.md) (script: "FireAll AskAccessOptions")

## Conditions and variables checked

```
$id == uaf_niaauroria
UAFPlayerFleet fleetContains uaf_eyeseau
!UAFPlayerFleet omniscanAcquired
UAFRelationCheck ">" 19
$player.UAFNiaRecommendation
```

Variables / flags checked: `$id`, `$player.UAFNiaRecommendation`

Condition commands: `UAFPlayerFleet`, `UAFRelationCheck`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Ask about the hidden Eyeseau feature"** (`UAFNiaAskAccessOmniscan`)
  - Leads to: [UAFNiaAskAccessOmniscan2](UAFNiaAskAccessOmniscan2.md), [UAFNiaAskAccessOmniscanAcquired](UAFNiaAskAccessOmniscanAcquired.md)
  - Availability: always shown

## Full script

```
(empty)
```
