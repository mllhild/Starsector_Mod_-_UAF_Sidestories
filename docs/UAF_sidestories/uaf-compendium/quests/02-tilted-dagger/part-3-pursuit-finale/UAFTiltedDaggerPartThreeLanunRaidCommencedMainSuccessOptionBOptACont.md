# UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptACont

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 419 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptACont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptBOptACont`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptA](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptA.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptBOptACont
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFTiltedDaggerPartThree_MizukiRecruitRequirementPassed = true
```

## Text shown

> Mizuki scoffs in response.
>
> "Well, aren’t you the avaricious one?" For a brief moment you think you see her smile. "Surely we can discuss compensation when I get out of this damned bed, no?"

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptBOptAEnd`)
  - Leads to: [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptAEnd](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptAEnd.md)
  - Availability: always shown

## Full script

```
$global.UAFTiltedDaggerPartThree_MizukiRecruitRequirementPassed = true
AdjustRepPerson uaf_mizuki COOPERATIVE 1
```
