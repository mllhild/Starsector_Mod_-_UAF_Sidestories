# UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitNoBitches

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 443 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitNoBitches`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFBarTiltedDaggerPartThree_ReportBackToNurRecruitScene`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeGoodConclusionFinaleOption](UAFTiltedDaggerPartThreeGoodConclusionFinaleOption.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFBarTiltedDaggerPartThree_ReportBackToNurRecruitScene
!$global.UAFTiltedDaggerPartThree_YimieRecruitRequirementPassed
!$global.UAFTiltedDaggerPartThree_MizukiRecruitRequirementPassed
```

Variables / flags checked: `$global.UAFTiltedDaggerPartThree_MizukiRecruitRequirementPassed`, `$global.UAFTiltedDaggerPartThree_YimieRecruitRequirementPassed`, `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Leave"** (`defaultLeave`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

## Full script

```
UAFTiltedDaggerPartThreeCMD addKeycardPoints
AddCredits 30000
AdjustRepPerson uaf_alexandra COOPERATIVE 15
AdjustRepPerson uaf_niaauroria COOPERATIVE 5
AdjustRepPerson uaf_capt_solvernia COOPERATIVE 5
AdjustRepPerson uaf_queen COOPERATIVE 5
```
