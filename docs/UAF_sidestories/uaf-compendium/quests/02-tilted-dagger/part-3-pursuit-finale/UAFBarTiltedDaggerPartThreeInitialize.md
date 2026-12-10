# UAFBarTiltedDaggerPartThreeInitialize

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 333 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarTiltedDaggerPartThreeInitialize`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$market.id == uaf_favonius_station_market
!$isPerson
$global.UAFTiltedDaggerMissionPartOne_Completed
$global.UAFTiltedDaggerMissionPartTwo_Completed
!$global.UAFTiltedDaggerMissionPartThreeFavoniusMeeting
!$global.UAFTiltedDaggerMissionPartThree_Completed
```

Variables / flags checked: `$global.UAFTiltedDaggerMissionPartOne_Completed`, `$global.UAFTiltedDaggerMissionPartThreeFavoniusMeeting`, `$global.UAFTiltedDaggerMissionPartThree_Completed`, `$global.UAFTiltedDaggerMissionPartTwo_Completed`, `$isPerson`, `$market.id`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Meet up with Yimie and Mizuki at the safehouse"** (`UAFTiltedDaggerPartThree_SafehouseEvent`)
  - Leads to: [UAFTiltedDaggerPartThreeOptionStart](UAFTiltedDaggerPartThreeOptionStart.md), [UAFTiltedDaggerPartThreeOptionStartAlt](UAFTiltedDaggerPartThreeOptionStartAlt.md)
  - Availability:
    - tooltip: "Ride a shuttle down and proceed to the safehouse."

## Full script

```
SetOptionColor UAFTiltedDaggerPartThree_SafehouseEvent highlight
SetTooltip UAFTiltedDaggerPartThree_SafehouseEvent "Ride a shuttle down and proceed to the safehouse."
```
