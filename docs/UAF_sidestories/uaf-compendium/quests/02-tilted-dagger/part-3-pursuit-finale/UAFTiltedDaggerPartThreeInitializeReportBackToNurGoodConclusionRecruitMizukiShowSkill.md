# UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizukiShowSkill

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 449 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizukiShowSkill`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFBarTiltedDaggerPartThree_AskMizukiSkill`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizuki](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizuki.md) (option: "Ask about Mizuki's mission history and combat education")
  - [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitBoth](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitBoth.md) (option: "Ask about Mizuki's mission history and combat education")

## Conditions and variables checked

```
$option == UAFBarTiltedDaggerPartThree_AskMizukiSkill
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFTiltedDaggerMissionPartThree_AskedMizukiSkill = true
```

## Text shown

> "As you wish." Mizuki sends you a neatly organized document from her holopad.

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireBest UAFTiltedDaggerShowMizukiSkillDisableIfNeeded` → [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizukiShowSkillDisableIfNeeded](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizukiShowSkillDisableIfNeeded.md)

## Full script

```
$player.UAFTiltedDaggerMissionPartThree_AskedMizukiSkill = true
UAFTiltedDaggerPartThreeCMD mizuki_skill
FireBest UAFTiltedDaggerShowMizukiSkillDisableIfNeeded
```
