# UAFSolvyRegards

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1426 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyRegards`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_capt_solvernia
$player.UAFNiaSendingRegards
!$player.UAFNiaSentRegards
```

Variables / flags checked: `$id`, `$player.UAFNiaSendingRegards`, `$player.UAFNiaSentRegards`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""Nia Aurora sends her regards and a gift to you from the Bureau.""** (`UAFSolvySendRegards`)
  - Leads to: [UAFSolvyRegardsResponse](UAFSolvyRegardsResponse.md)
  - Availability: always shown

## Full script

```
(empty)
```
