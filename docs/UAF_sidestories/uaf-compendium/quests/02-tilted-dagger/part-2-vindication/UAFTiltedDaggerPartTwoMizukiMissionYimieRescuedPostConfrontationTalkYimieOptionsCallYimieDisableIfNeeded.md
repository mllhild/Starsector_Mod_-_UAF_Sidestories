# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimieDisableIfNeeded

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 285 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimieDisableIfNeeded`

## How it starts / trigger

- **Trigger:** `UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkYimieOptionsDisableIfNeeded`
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptions](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptions.md) (script: "FireBest UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkYimieOptionsDisableIfNeeded")

## Conditions and variables checked

```
$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationCallYimieName
```

Variables / flags checked: `$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationCallYimieName`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkToYimieCallYimie "You already called her name. She might want a space and time for herself."
SetEnabled UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkToYimieCallYimie false
```
