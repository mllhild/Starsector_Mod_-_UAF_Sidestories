# UAFSolvyHireCheckFactionRelation

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1460 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyHireCheckFactionRelation`

## How it starts / trigger

- **Trigger:** `CheckSolvyHireableGate`
- **Reached from:**
  - [UAFSolvyHireGate](UAFSolvyHireGate.md) (script: "FireBest CheckSolvyHireableGate")

## Conditions and variables checked

```
!UAFFactionRelCheck uaf 100 100
```

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFSolvyHireIntroduction "You must be at maximum level of relationship with the Federation."
SetEnabled UAFSolvyHireIntroduction false
```
