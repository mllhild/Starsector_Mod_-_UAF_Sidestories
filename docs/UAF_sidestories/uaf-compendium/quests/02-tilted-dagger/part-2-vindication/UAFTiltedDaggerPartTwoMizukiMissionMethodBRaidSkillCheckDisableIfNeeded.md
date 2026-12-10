# UAFTiltedDaggerPartTwoMizukiMissionMethodBRaidSkillCheckDisableIfNeeded

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 209 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionMethodBRaidSkillCheckDisableIfNeeded`

## How it starts / trigger

- **Trigger:** `UAFTiltedDaggerPartTwoMizukiMissionMethodB_RaidSkillCheckDisableIfNeeded`
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionBriefingCont](UAFTiltedDaggerPartTwoMizukiMissionBriefingCont.md) (script: "FireBest UAFTiltedDaggerPartTwoMizukiMissionMethodB_RaidSkillCheckDisableIfNeeded")

## Conditions and variables checked

```
!UAFPlayerHasSkill tactical_drills
```

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetEnabled UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodB false
SetTooltip UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodB "This operation requires the Tactical Drills skill and a minimum of 50 elite marines. You have $marinePlayerCount marines that are currently $marineRank rank."
SetTooltipHighlights UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodB "Tactical Drills" "50 elite marines" "$marinePlayerCount" "$marineRank"
```
