# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionC

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 259 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionC`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBeConfrontOptionC`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoutePostInitialQuestionsCont1](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoutePostInitialQuestionsCont1.md) (option: ""Drawing a gun is not the sign of guilt-free conscience."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBeConfrontOptionC
```

Variables / flags checked: `$option`

## Text shown

> Yimie scoffs. "If it means taking this traitor down with me, then it'll all be worth it." Her fingers remain steady on the trigger.

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontation`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontation](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontation.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationAlt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationAlt.md)
  - Availability: always shown

## Full script

```
AdjustRepPerson uaf_yimie HOSTILE -3
```
