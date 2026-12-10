# UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimie

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 440 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimie`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFBarTiltedDaggerPartThree_ReportBackToNurRecruitScene`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeGoodConclusionFinaleOption](UAFTiltedDaggerPartThreeGoodConclusionFinaleOption.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFBarTiltedDaggerPartThree_ReportBackToNurRecruitScene
$global.UAFTiltedDaggerPartThree_YimieRecruitRequirementPassed
!$global.UAFTiltedDaggerPartThree_MizukiRecruitRequirementPassed
```

Variables / flags checked: `$global.UAFTiltedDaggerPartThree_MizukiRecruitRequirementPassed`, `$global.UAFTiltedDaggerPartThree_YimieRecruitRequirementPassed`, `$option`

## Text shown

> The transmission ends just as the door to your command bridge opens with a hiss.
>
> "Heard one of your fancy new planes needs a crackshot pilot!"

Extra text added by script:

```
AddTextSmall "You successfully recruited Yimie to join your crew." good
```

## Images shown

- Portrait of `uaf_yimie`

## Player options

- **"Ask about Yimie's mission history and combat education"** (`UAFBarTiltedDaggerPartThree_AskYimieSkill`)
  - Leads to: [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimieShowSkill](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimieShowSkill.md)
  - Availability:
    - set disabled by [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimieShowSkillDisableIfNeeded](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimieShowSkillDisableIfNeeded.md) when `$player.UAFTiltedDaggerMissionPartThree_AskedYimieSkill`
    - tooltip: "You already saw her skill set."
- **"Leave"** (`defaultLeave`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

Also runs: `FireBest UAFTiltedDaggerShowYimieSkillDisableIfNeeded` → [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimieShowSkillDisableIfNeeded](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimieShowSkillDisableIfNeeded.md)

## Full script

```
ShowPersonVisual true uaf_yimie
UAFAddOfficer uaf_yimie
AddTextSmall "You successfully recruited Yimie to join your crew." good
UAFTiltedDaggerPartThreeCMD addKeycardPoints
AddCredits 30000
AdjustRepPerson uaf_alexandra COOPERATIVE 15
AdjustRepPerson uaf_niaauroria COOPERATIVE 5
AdjustRepPerson uaf_capt_solvernia COOPERATIVE 5
AdjustRepPerson uaf_queen COOPERATIVE 5
FireBest UAFTiltedDaggerShowYimieSkillDisableIfNeeded
```
