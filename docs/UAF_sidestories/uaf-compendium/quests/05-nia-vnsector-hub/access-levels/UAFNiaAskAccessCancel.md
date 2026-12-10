# UAFNiaAskAccessCancel

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Access levels 1-3 and Omniscan · rules.csv row 794 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAccessCancel`

## How it starts / trigger

- **Trigger:** `AskAccessOptions`
- **Reached from:**
  - [UAFNiaAskAccessStart](UAFNiaAskAccessStart.md) (script: "FireAll AskAccessOptions")

## Conditions and variables checked

```
$id == uaf_niaauroria score:100
```

Variables / flags checked: `$id`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Nevermind"** (`UAFAskAccessNevermind`)
  - Leads to: [UAFNiaAskAccessCancelSelect](UAFNiaAskAccessCancelSelect.md)
  - Availability: always shown

## Full script

```
(empty)
```
