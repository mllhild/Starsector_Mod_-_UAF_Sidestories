# UAFNiaAfterRegards

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1484 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAfterRegards`

## How it starts / trigger

- **Trigger:** `UAF_PopulateVNSector`
- Fired by the game or the mod's Java code whenever `UAF_PopulateVNSector` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_niaauroria
$player.UAFNiaSentRegards
!$player.UAFNiaSentRegardsReport
```

Variables / flags checked: `$id`, `$player.UAFNiaSentRegards`, `$player.UAFNiaSentRegardsReport`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"I've met Solvernia and sent your regards to her"** (`UAFNiaToldHi`)
  - Leads to: [UAFNiaAfterRegardsA](UAFNiaAfterRegardsA.md)
  - Availability: always shown

## Full script

```
(empty)
```
