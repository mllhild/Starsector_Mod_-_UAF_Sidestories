# UAFTiltedDaggerPartTwoMizukiMissionMethodCContactActiveResolutionDisableIfNeeded

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 215 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionMethodCContactActiveResolutionDisableIfNeeded`

## How it starts / trigger

- **Trigger:** `UAFTiltedDaggerPartTwoMizukiMissionMethodC_AlexandraContactCheckDisableIfNeeded`
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionBriefingCont](UAFTiltedDaggerPartTwoMizukiMissionBriefingCont.md) (script: "FireBest UAFTiltedDaggerPartTwoMizukiMissionMethodC_AlexandraContactCheckDisableIfNeeded")

## Conditions and variables checked

```
!PlayerFleetHasShipWithId UAF_Tilted_Dagger_Zepporia
```

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetEnabled UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodC false
SetTooltip UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodC "This method requires the UAFS Resolution in your fleet."
SetTooltipHighlights UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodC "UAFS Resolution"
```
