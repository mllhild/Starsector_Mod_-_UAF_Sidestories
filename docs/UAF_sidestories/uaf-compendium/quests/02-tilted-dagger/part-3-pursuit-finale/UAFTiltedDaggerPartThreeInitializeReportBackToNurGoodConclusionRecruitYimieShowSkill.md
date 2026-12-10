# UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimieShowSkill

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 448 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimieShowSkill`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFBarTiltedDaggerPartThree_AskYimieSkill`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimie](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimie.md) (option: "Ask about Yimie's mission history and combat education")
  - [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitBoth](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitBoth.md) (option: "Ask about Yimie's mission history and combat education")

## Conditions and variables checked

```
$option == UAFBarTiltedDaggerPartThree_AskYimieSkill
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFTiltedDaggerMissionPartThree_AskedYimieSkill = true
```

## Text shown

> "Here you go, hot stuff! Don't share a lady's secrets, now!" Yimie takes out her holopad with faux shyness.

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireBest UAFTiltedDaggerShowYimieSkillDisableIfNeeded` → [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimieShowSkillDisableIfNeeded](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimieShowSkillDisableIfNeeded.md)

## Full script

```
$player.UAFTiltedDaggerMissionPartThree_AskedYimieSkill = true
FireBest UAFTiltedDaggerShowYimieSkillDisableIfNeeded
UAFTiltedDaggerPartThreeCMD yimie_skill
```
