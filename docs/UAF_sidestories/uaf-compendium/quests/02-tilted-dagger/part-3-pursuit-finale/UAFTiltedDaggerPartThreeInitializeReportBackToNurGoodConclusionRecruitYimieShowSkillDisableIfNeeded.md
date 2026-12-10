# UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimieShowSkillDisableIfNeeded

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 445 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimieShowSkillDisableIfNeeded`

## How it starts / trigger

- **Trigger:** `UAFTiltedDaggerShowYimieSkillDisableIfNeeded`
- **Reached from:**
  - [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimie](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimie.md) (script: "FireBest UAFTiltedDaggerShowYimieSkillDisableIfNeeded")
  - [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitBoth](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitBoth.md) (script: "FireBest UAFTiltedDaggerShowYimieSkillDisableIfNeeded")
  - [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimieShowSkill](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimieShowSkill.md) (script: "FireBest UAFTiltedDaggerShowYimieSkillDisableIfNeeded")

## Conditions and variables checked

```
$player.UAFTiltedDaggerMissionPartThree_AskedYimieSkill
```

Variables / flags checked: `$player.UAFTiltedDaggerMissionPartThree_AskedYimieSkill`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFBarTiltedDaggerPartThree_AskYimieSkill "You already saw her skill set."
SetEnabled UAFBarTiltedDaggerPartThree_AskYimieSkill false
```
