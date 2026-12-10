# UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeFailure

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 452 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeFailure`

## How it starts / trigger

- **Trigger:** `MarketPostDock`
- Fired by the game or the mod's Java code whenever `MarketPostDock` runs and the conditions below are true.

## Conditions and variables checked

```
$market.id == uaf_nur_station_market score:1000
$global.UAFTiltedDaggerPartThree_ReturnToNur
!$global.UAFTiltedDaggerMissionPartThree_Completed
!$global.UAFTiltedDaggerPartThree_GoodConclusion
$global.UAFTiltedDaggerPartThree_FailureConclusion
!$global.UAFTiltedDaggerPartThree_BadConclusion
```

Variables / flags checked: `$global.UAFTiltedDaggerMissionPartThree_Completed`, `$global.UAFTiltedDaggerPartThree_BadConclusion`, `$global.UAFTiltedDaggerPartThree_FailureConclusion`, `$global.UAFTiltedDaggerPartThree_GoodConclusion`, `$global.UAFTiltedDaggerPartThree_ReturnToNur`, `$market.id`

Variables / flags set:

```
$global.UAFTiltedDaggerMissionPartThree_Completed = true
```

## Text shown

> After making contact with your superiors, they respond with commendations and accolades for you and the two central officers in this incident. Though a remnant of the Pather cell responsible remains at large, you prevented the technical data and the prototypes from falling into their hands.

Extra text added by script:

```
AddTextSmall "Yimie has been assigned to your fleet." good
```

## Images shown

- Portrait of `uaf_omiko`

## Player options

- **"Leave"** (`defaultLeave`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

## Full script

```
ShowPersonVisual true uaf_omiko
UAFTiltedDaggerPartThreeCMD addKeycardPoints
UAFTiltedDaggerv2 RewardHyperaria
UAFAddOfficer uaf_yimie
AddTextSmall "Yimie has been assigned to your fleet." good
$global.UAFTiltedDaggerMissionPartThree_Completed = true
Call $global.UAFTiltedDaggerMissionPartThree updateStage
AddCredits 10000
AdjustRepPerson uaf_alexandra HOSTILE -10
```
