# UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitBoth

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 442 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitBoth`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFBarTiltedDaggerPartThree_ReportBackToNurRecruitScene`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeGoodConclusionFinaleOption](UAFTiltedDaggerPartThreeGoodConclusionFinaleOption.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFBarTiltedDaggerPartThree_ReportBackToNurRecruitScene
$global.UAFTiltedDaggerPartThree_YimieRecruitRequirementPassed
$global.UAFTiltedDaggerPartThree_MizukiRecruitRequirementPassed
```

Variables / flags checked: `$global.UAFTiltedDaggerPartThree_MizukiRecruitRequirementPassed`, `$global.UAFTiltedDaggerPartThree_YimieRecruitRequirementPassed`, `$option`

## Text shown

> "Heard one of your fancy new planes needs a crackshot pilot!"
>
> "Try not to get me killed, starfarer."
>
> "Captain Mizuki." She says to the aviation officer.
>
> "Lieutenant Yimie." She says to the pilot.
>
> "Have you got my back?"
>
> "So long as you have the Aurorans'."
>
> "In any case, we have $playerName to help mediate."
>
> "Agreed."
>
> The two women eye you curiously. Do your best, starfarer.

Extra text added by script:

```
AddTextSmall "You successfully recruited Yimie and Mizuki to join your crew." good
```

## Images shown

- Portrait of `uaf_yimie`
- Second portrait `uaf_mizuki`

## Player options

- **"Ask about Yimie's mission history and combat education"** (`UAFBarTiltedDaggerPartThree_AskYimieSkill`)
  - Leads to: [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimieShowSkill](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimieShowSkill.md)
  - Availability:
    - set disabled by [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimieShowSkillDisableIfNeeded](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimieShowSkillDisableIfNeeded.md) when `$player.UAFTiltedDaggerMissionPartThree_AskedYimieSkill`
    - tooltip: "You already saw her skill set."
- **"Ask about Mizuki's mission history and combat education"** (`UAFBarTiltedDaggerPartThree_AskMizukiSkill`)
  - Leads to: [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizukiShowSkill](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizukiShowSkill.md)
  - Availability:
    - set disabled by [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizukiShowSkillDisableIfNeeded](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizukiShowSkillDisableIfNeeded.md) when `$player.UAFTiltedDaggerMissionPartThree_AskedMizukiSkill`
    - tooltip: "You already saw her skill set."
- **"Leave"** (`defaultLeave`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

Also runs: `FireBest UAFTiltedDaggerShowYimieSkillDisableIfNeeded` → [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimieShowSkillDisableIfNeeded](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimieShowSkillDisableIfNeeded.md), `FireBest UAFTiltedDaggerShowMizukiSkillDisableIfNeeded` → [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizukiShowSkillDisableIfNeeded](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizukiShowSkillDisableIfNeeded.md)

## Full script

```
ShowPersonVisual true uaf_yimie
ShowSecondPerson uaf_mizuki
AddTextSmall "You successfully recruited Yimie and Mizuki to join your crew." good
UAFAddOfficer uaf_yimie
UAFAddOfficer uaf_mizuki
UAFTiltedDaggerPartThreeCMD addKeycardPoints
AddCredits 30000
AdjustRepPerson uaf_alexandra COOPERATIVE 15
AdjustRepPerson uaf_niaauroria COOPERATIVE 5
AdjustRepPerson uaf_capt_solvernia COOPERATIVE 5
AdjustRepPerson uaf_queen COOPERATIVE 5
FireBest UAFTiltedDaggerShowYimieSkillDisableIfNeeded
FireBest UAFTiltedDaggerShowMizukiSkillDisableIfNeeded
```
