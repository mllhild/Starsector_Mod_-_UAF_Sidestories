# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsC

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 316 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsC`

## How it starts / trigger

- **Trigger:** `UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizukiOptions`
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizuki](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizuki.md) (script: "FireAll UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizukiOptions")
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiAlt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiAlt.md) (script: "FireAll UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizukiOptions")
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedACont](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedACont.md) (script: "FireAll UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizukiOptions")
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedBCont](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedBCont.md) (script: "FireAll UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizukiOptions")
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedCCont](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedCCont.md) (script: "FireAll UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizukiOptions")

## Conditions and variables checked

```
UAFRelationCheck ">" 14
```

Condition commands: `UAFRelationCheck`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""You didn’t actually sell us out did you?""** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkMizukiC`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedC](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedC.md)
  - Availability:
    - set disabled by [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedCDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedCDisableIfNeeded.md) when `$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizukiC`
    - tooltip: "You already asked this question."

## Full script

```
(empty)
```
