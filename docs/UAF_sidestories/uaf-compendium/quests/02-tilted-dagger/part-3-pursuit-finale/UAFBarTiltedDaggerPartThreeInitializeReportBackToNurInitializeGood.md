# UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeGood

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 433 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeGood`

## How it starts / trigger

- **Trigger:** `MarketPostDock`
- Fired by the game or the mod's Java code whenever `MarketPostDock` runs and the conditions below are true.

## Conditions and variables checked

```
$market.id == uaf_nur_station_market score:1000
$global.UAFTiltedDaggerPartThree_ReturnToNur
!$global.UAFTiltedDaggerMissionPartThree_Completed
$global.UAFTiltedDaggerPartThree_GoodConclusion
!$global.UAFTiltedDaggerPartThree_BadConclusion
!$global.UAFTiltedDaggerPartThree_FailureConclusion
```

Variables / flags checked: `$global.UAFTiltedDaggerMissionPartThree_Completed`, `$global.UAFTiltedDaggerPartThree_BadConclusion`, `$global.UAFTiltedDaggerPartThree_FailureConclusion`, `$global.UAFTiltedDaggerPartThree_GoodConclusion`, `$global.UAFTiltedDaggerPartThree_ReturnToNur`, `$market.id`

## Text shown

> After making contact with your superiors, they respond with commendations and accolades for you and the two central officers in this incident. Though a remnant of the Pather cell responsible remains at large, you prevented the technical data and the prototypes from falling into their hands.

## Images shown

- Portrait of `uaf_omiko`

## Player options

_No options of its own._

Also runs: `FireAll UAFTiltedDaggerPartThreeReportBackToNurOptions` → [UAFTiltedDaggerPartThreeInitializeReportBackToNurInitializeOption](UAFTiltedDaggerPartThreeInitializeReportBackToNurInitializeOption.md)

## Full script

```
ShowPersonVisual true uaf_omiko
FireAll UAFTiltedDaggerPartThreeReportBackToNurOptions
```
