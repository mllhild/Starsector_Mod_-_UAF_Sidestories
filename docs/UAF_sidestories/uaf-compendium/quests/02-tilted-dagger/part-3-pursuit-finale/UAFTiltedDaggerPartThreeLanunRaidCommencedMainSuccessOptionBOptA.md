# UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptA

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 418 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptA`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptBOptA`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionB](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionB.md) (option: "Nod")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptBOptA
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptionBClicked = true
```

## Text shown

> "Seems so," Curious, you ask half-jokingly, "So what reward do I get?" Running a fleet can’t be done on charity alone. You know this better than anyone.

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptBOptACont`)
  - Leads to: [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptACont](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptACont.md)
  - Availability: always shown

## Full script

```
$player.UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptionBClicked = true
```
