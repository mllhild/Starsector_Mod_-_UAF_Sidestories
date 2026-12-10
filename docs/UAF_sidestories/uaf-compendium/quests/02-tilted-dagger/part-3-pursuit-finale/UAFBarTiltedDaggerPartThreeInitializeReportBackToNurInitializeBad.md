# UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeBad

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 455 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeBad`

## How it starts / trigger

- **Trigger:** `MarketPostDock`
- Fired by the game or the mod's Java code whenever `MarketPostDock` runs and the conditions below are true.

## Conditions and variables checked

```
$market.id == uaf_nur_station_market score:1000
$global.UAFTiltedDaggerPartThree_ReturnToNur
!$global.UAFTiltedDaggerMissionPartThree_Completed
!$global.UAFTiltedDaggerPartThree_GoodConclusion
!$global.UAFTiltedDaggerPartThree_FailureConclusion
$global.UAFTiltedDaggerPartThree_BadConclusion
```

Variables / flags checked: `$global.UAFTiltedDaggerMissionPartThree_Completed`, `$global.UAFTiltedDaggerPartThree_BadConclusion`, `$global.UAFTiltedDaggerPartThree_FailureConclusion`, `$global.UAFTiltedDaggerPartThree_GoodConclusion`, `$global.UAFTiltedDaggerPartThree_ReturnToNur`, `$market.id`

Variables / flags set:

```
$global.UAFTiltedDaggerMissionPartThree_Completed = true
```

## Text shown

> As you report back to your superiors and other involved parties, you are given lukewarm congratulations from those present. For securing the Hyper Aria prototypes and their relevant project data, you are awarded a squadron of them for further field-testing. Though Yimie is cleared of the charge of treason, responsibility for the death of Mizuki is placed solely on her shoulders. In response, Yimie voluntarily resigns from regular UAF command. She never contacts you again.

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
$global.UAFTiltedDaggerMissionPartThree_Completed = true
Call $global.UAFTiltedDaggerMissionPartThree updateStage
AddCredits 10000
AdjustRep uaf HOSTILE -10
AdjustRepPerson uaf_alexandra HOSTILE -15
AdjustRepPerson uaf_niaauroria HOSTILE -5
AdjustRepPerson uaf_capt_solvernia HOSTILE -5
AdjustRepPerson uaf_queen HOSTILE -5
```
