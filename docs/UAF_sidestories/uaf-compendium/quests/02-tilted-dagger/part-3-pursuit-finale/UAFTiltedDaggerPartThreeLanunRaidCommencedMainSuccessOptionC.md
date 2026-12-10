# UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionC

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 428 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionC`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptC`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionCFire](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionCFire.md) (option: "Wrap things up")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptC
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFTiltedDaggerPartThree_ReturnToNur = true
$global.UAFTiltedDaggerPartThree_LanunPostOperation = true
$global.UAFTiltedDaggerPartThree_GoodConclusion = true
```

## Text shown

> Leaving Lanun goes smoothly. With the site fully processed, you order your crew to head back to Nur, while simultaneously preparing to contact them with your initial report.

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptCEnd`)
  - Leads to: [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionCEnd](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionCEnd.md)
  - Availability: always shown

## Full script

```
$global.UAFTiltedDaggerPartThree_ReturnToNur = true
Call $global.UAFTiltedDaggerMissionPartThree updateStage
$global.UAFTiltedDaggerPartThree_LanunPostOperation = true
$global.UAFTiltedDaggerPartThree_GoodConclusion = true
```
