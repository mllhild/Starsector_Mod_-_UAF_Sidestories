# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionB

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 258 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionB`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBeConfrontOptionB`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoutePostInitialQuestionsCont1](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoutePostInitialQuestionsCont1.md) (option: ""I am on Mizuki's side."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBeConfrontOptionB
```

Variables / flags checked: `$option`

## Text shown

> "Then whose fault is it? Mine!?" Her fingers tighten slightly on the trigger. "And I suppose it's just a coincidence that she just survived?" Yimie shakes her head.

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
