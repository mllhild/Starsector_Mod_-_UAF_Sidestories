# UAFNiaAskAccessISInd

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Access levels 1-3 and Omniscan · rules.csv row 791 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAccessISInd`

## How it starts / trigger

- **Trigger:** `UAF_PopulateVNSector`
- Fired by the game or the mod's Java code whenever `UAF_PopulateVNSector` runs and the conditions below are true.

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

- **"Ask about UAF Access"** (`AskAccessOptions`)
  - Leads to: [UAFNiaAskAccessStart](UAFNiaAskAccessStart.md)
  - Availability: always shown

## Full script

```
(empty)
```
