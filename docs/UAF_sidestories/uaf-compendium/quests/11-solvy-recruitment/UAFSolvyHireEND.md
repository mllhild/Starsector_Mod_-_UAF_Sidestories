# UAFSolvyHireEND

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1477 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyHireEND`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFSolvyRecruitmentEnd`.
- **Reached from:**
  - [UAFSolvyHirePostCG](UAFSolvyHirePostCG.md) (option: "Leave")

## Conditions and variables checked

```
$option == UAFSolvyRecruitmentEnd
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
