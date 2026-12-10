# UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptB

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 400 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptB`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptAOptB`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionACont](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionACont.md) (option: ""I just wanted to see how you were holding up."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptAOptB
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptionAClicked = true
$global.UAFTiltedDaggerPartThree_YimieRecruitRequirementPassed = true
```

## Text shown

> Yimie looks away, tugging at her. "Ahem, well, as you can see I’m fine." Her bashful face is red, her blue eyes unable to meet yours.
>
> "Clearly." You say.
>
> "Just because you saved my ass, doesn’t mean you get the privilege of poking fun at me." She says poking at your chest. By the time you register the kiss on your cheek, it’s already over. "Consider that a thank you. Asshole."

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptAOptBEnd`)
  - Leads to: [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptBEnd](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptBEnd.md)
  - Availability: always shown

## Full script

```
$player.UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptionAClicked = true
AdjustRepPerson uaf_yimie COOPERATIVE 1
$global.UAFTiltedDaggerPartThree_YimieRecruitRequirementPassed = true
```
