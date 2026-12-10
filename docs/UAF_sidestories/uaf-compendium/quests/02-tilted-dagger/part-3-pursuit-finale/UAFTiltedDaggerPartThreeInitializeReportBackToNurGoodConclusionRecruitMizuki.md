# UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizuki

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 441 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizuki`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFBarTiltedDaggerPartThree_ReportBackToNurRecruitScene`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeGoodConclusionFinaleOption](UAFTiltedDaggerPartThreeGoodConclusionFinaleOption.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFBarTiltedDaggerPartThree_ReportBackToNurRecruitScene
!$global.UAFTiltedDaggerPartThree_YimieRecruitRequirementPassed
$global.UAFTiltedDaggerPartThree_MizukiRecruitRequirementPassed
```

Variables / flags checked: `$global.UAFTiltedDaggerPartThree_MizukiRecruitRequirementPassed`, `$global.UAFTiltedDaggerPartThree_YimieRecruitRequirementPassed`, `$option`

## Text shown

> The transmission ends just as the door to your command bridge opens with a hiss.
>
> "Try not to get me killed, starfarer."

Extra text added by script:

```
AddTextSmall "You successfully recruited Mizuki to join your crew." good
```

## Images shown

- Portrait of `uaf_mizuki`

## Player options

- **"Ask about Mizuki's mission history and combat education"** (`UAFBarTiltedDaggerPartThree_AskMizukiSkill`)
  - Leads to: [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizukiShowSkill](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizukiShowSkill.md)
  - Availability:
    - set disabled by [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizukiShowSkillDisableIfNeeded](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizukiShowSkillDisableIfNeeded.md) when `$player.UAFTiltedDaggerMissionPartThree_AskedMizukiSkill`
    - tooltip: "You already saw her skill set."
- **"Leave"** (`defaultLeave`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

Also runs: `FireBest UAFTiltedDaggerShowMizukiSkillDisableIfNeeded` → [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizukiShowSkillDisableIfNeeded](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizukiShowSkillDisableIfNeeded.md)

## Full script

```
ShowPersonVisual true uaf_mizuki
UAFAddOfficer uaf_mizuki
AddTextSmall "You successfully recruited Mizuki to join your crew." good
UAFTiltedDaggerPartThreeCMD addKeycardPoints
AddCredits 30000
AdjustRepPerson uaf_alexandra COOPERATIVE 15
AdjustRepPerson uaf_niaauroria COOPERATIVE 5
AdjustRepPerson uaf_capt_solvernia COOPERATIVE 5
AdjustRepPerson uaf_queen COOPERATIVE 5
FireBest UAFTiltedDaggerShowMizukiSkillDisableIfNeeded
```
