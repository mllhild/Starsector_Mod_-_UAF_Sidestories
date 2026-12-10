# UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptCOptA

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 406 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptCOptA`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptAOptCOptA`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptCCont](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptCCont.md) (option: ""Sure."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptAOptCOptA
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptionAClicked = true
$global.UAFTiltedDaggerPartThree_YimieRecruitRequirementPassed = true
```

## Text shown

> "Then I'll let you know when I'm sorted." Yimie beams with joy.

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptAOptCOptAEnd`)
  - Leads to: [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptCOptAEnd](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptCOptAEnd.md)
  - Availability: always shown

## Full script

```
$player.UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptionAClicked = true
AdjustRepPerson uaf_yimie COOPERATIVE 2
$global.UAFTiltedDaggerPartThree_YimieRecruitRequirementPassed = true
```
