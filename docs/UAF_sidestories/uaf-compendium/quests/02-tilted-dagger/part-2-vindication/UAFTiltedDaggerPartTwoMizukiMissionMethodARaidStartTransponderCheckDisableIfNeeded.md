# UAFTiltedDaggerPartTwoMizukiMissionMethodARaidStartTransponderCheckDisableIfNeeded

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 200 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionMethodARaidStartTransponderCheckDisableIfNeeded`

## How it starts / trigger

- **Trigger:** `UAFTiltedDaggerPartTwoMizukiMissionMethodA_RaidStartTransponderCheckDisableIfNeeded`
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionBriefingCont](UAFTiltedDaggerPartTwoMizukiMissionBriefingCont.md) (script: "FireBest UAFTiltedDaggerPartTwoMizukiMissionMethodA_RaidStartTransponderCheckDisableIfNeeded")

## Conditions and variables checked

```
$player.transponderOn
#HostileFleetNearbyAndAware
```

Variables / flags checked: `$player.transponderOn`

Condition commands: `#HostileFleetNearbyAndAware`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetEnabled UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodA false
SetTooltip UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodA "This operation requires your fleet's transponder off."
SetTooltipHighlights UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodA "transponder off"
```
