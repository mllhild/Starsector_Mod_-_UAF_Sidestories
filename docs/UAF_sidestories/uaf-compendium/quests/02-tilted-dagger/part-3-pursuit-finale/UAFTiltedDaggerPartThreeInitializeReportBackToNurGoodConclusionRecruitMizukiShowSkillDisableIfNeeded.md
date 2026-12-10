# UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizukiShowSkillDisableIfNeeded

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 446 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizukiShowSkillDisableIfNeeded`

## How it starts / trigger

- **Trigger:** `UAFTiltedDaggerShowMizukiSkillDisableIfNeeded`
- **Reached from:**
  - [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizuki](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizuki.md) (script: "FireBest UAFTiltedDaggerShowMizukiSkillDisableIfNeeded")
  - [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitBoth](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitBoth.md) (script: "FireBest UAFTiltedDaggerShowMizukiSkillDisableIfNeeded")
  - [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizukiShowSkill](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizukiShowSkill.md) (script: "FireBest UAFTiltedDaggerShowMizukiSkillDisableIfNeeded")

## Conditions and variables checked

```
$player.UAFTiltedDaggerMissionPartThree_AskedMizukiSkill
```

Variables / flags checked: `$player.UAFTiltedDaggerMissionPartThree_AskedMizukiSkill`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFBarTiltedDaggerPartThree_AskMizukiSkill "You already saw her skill set."
SetEnabled UAFBarTiltedDaggerPartThree_AskMizukiSkill false
```
