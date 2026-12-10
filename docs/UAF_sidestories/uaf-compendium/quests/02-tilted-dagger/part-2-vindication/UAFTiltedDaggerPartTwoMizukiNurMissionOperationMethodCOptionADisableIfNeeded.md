# UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionADisableIfNeeded

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 216 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionADisableIfNeeded`

## How it starts / trigger

- **Trigger:** `UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionA_AlexandraDisableIfNeeded`
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandra](UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandra.md) (script: "FireBest UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionA_AlexandraDisableIfNeeded")

## Conditions and variables checked

```
!UAFRelationCheck ">" 9
```

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetEnabled UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodCOptionA false
SetTooltip UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodCOptionA "This option requires 10 or more relation with Alexandra Yamato."
SetTooltipHighlights UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodCOptionA "10 or more"
```
