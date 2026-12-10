# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie10Cont

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 290 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie10Cont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkToYimieCallYimie10`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie10](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie10.md) (option: ""You’re welcome."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkToYimieCallYimie10
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkYimieOptions` → [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptions](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptions.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimieEsc](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimieEsc.md)

## Full script

```
AdjustRepPerson uaf_yimie COOPERATIVE 10
FireAll UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkYimieOptions
```
