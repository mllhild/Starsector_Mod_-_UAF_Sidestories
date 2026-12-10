# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationYimieDisableIfNeeded

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 276 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationYimieDisableIfNeeded`

## How it starts / trigger

- **Trigger:** `UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationYimie`
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationAlt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationAlt.md) (script: "FireBest UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationYimie")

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
SetTooltip UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkToYimie "You chose not to ask Yimie any further questions."
SetEnabled UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkToYimie false
```
