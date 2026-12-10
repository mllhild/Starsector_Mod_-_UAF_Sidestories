# UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptA

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 397 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptA`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptAOptA`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionACont](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionACont.md) (option: ""I wanted to check in on one of my pilots."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptAOptA
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptionAClicked = true
$global.UAFTiltedDaggerPartThree_YimieRecruitRequirementPassed = true
```

## Text shown

> Yimie becomes a shade of scarlet. "Who's your pilot!?" Realizing her overreaction, she coughs. "Captain, I think it would be best if we did not give each other premature ideas of the future." 
>
> She looks around, making sure no one is looking before placing a soft peck on your cheek. A bashful smile is etched on her face. "Wouldn’t want to give anyone false hopes now, would we?"

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptAOptAEnd`)
  - Leads to: [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptAEnd](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptAEnd.md)
  - Availability: always shown

## Full script

```
$player.UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptionAClicked = true
AdjustRepPerson uaf_yimie COOPERATIVE 1
$global.UAFTiltedDaggerPartThree_YimieRecruitRequirementPassed = true
```
