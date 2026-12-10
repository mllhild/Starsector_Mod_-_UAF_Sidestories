# UAFSolvyHireChangeMindEND

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1481 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyHireChangeMindEND`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFSolvyRecruitHaveBackEnd`.
- **Reached from:**
  - [UAFSolvyHireChangeMind](UAFSolvyHireChangeMind.md) (option: "Leave")

## Conditions and variables checked

```
$option == UAFSolvyRecruitHaveBackEnd
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireAll PopulateOptions
```
