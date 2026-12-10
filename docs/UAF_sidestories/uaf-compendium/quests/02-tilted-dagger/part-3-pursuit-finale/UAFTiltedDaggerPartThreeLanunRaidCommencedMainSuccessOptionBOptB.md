# UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptB

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 422 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptB`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptBOptB`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionB](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionB.md) (option: "Refuse to get involved with Mizuki")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptBOptB
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptionBClicked = true
```

## Text shown

> "No can do." You assure her you will not hold saving her life over her.
>
> "Hmph. Well, aren’t you the selfless hero? If that’s your response, then I shall consider the matter closed."

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptBOptBEnd`)
  - Leads to: [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptBEnd](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptBEnd.md)
  - Availability: always shown

## Full script

```
$player.UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptionBClicked = true
```
