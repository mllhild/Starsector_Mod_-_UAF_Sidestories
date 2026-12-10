# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteCont1

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 240 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteCont1`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationRestrainYimieCont1`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteCont](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteCont.md) (option: "Try to calm her down")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationRestrainYimieCont1
```

Variables / flags checked: `$option`

## Text shown

> "Stay back!" Yimie yells. With her right hand, she holds a marine’s sidearm. Her other hand, now dislocated, painfully but firmly braces it steady. She glares hatefully at Mizuki. Your security personnel already have their weapons trained on her. Your hand signal to hold fire is the only thing keeping them from killing Yimie outright.

## Images shown

- Illustration `yimie_final_encounter_1` → `graphics/illustrations/yimie_final_encounter_1.png`

## Player options

- **""I'm trying to get your wings back, Yimie.""** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationRestrainedRouteOptionA`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteOptionA](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteOptionA.md)
  - Availability: always shown
- **""Commander Thompson, she's not the enemy.""** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationRestrainedRouteOptionB`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteOptionB](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteOptionB.md)
  - Availability: always shown

## Full script

```
ShowImageVisual yimie_final_encounter_1
```
