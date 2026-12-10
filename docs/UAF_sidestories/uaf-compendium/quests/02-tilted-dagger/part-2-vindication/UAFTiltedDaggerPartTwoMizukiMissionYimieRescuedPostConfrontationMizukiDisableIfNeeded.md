# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationMizukiDisableIfNeeded

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 277 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationMizukiDisableIfNeeded`

## How it starts / trigger

- **Trigger:** `UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationMizuki`
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationAlt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationAlt.md) (script: "FireBest UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationMizuki")

## Conditions and variables checked

```
$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizuki
```

Variables / flags checked: `$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizuki`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkToMizuki "You chose not to ask Mizuki any further questions."
SetEnabled UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkToMizuki false
```
