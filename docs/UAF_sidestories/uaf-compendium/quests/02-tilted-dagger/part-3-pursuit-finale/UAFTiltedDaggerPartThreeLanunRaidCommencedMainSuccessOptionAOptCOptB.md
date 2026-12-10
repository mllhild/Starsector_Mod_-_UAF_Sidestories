# UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptCOptB

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 409 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptCOptB`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptAOptCOptB`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptCCont](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptCCont.md) (option: ""No can do."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptAOptCOptB
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptionAClicked = true
```

## Text shown

> "I see..." Yimie says nothing further and goes back to her work.

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptAOptCOptBEnd`)
  - Leads to: [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptCOptBEnd](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptCOptBEnd.md)
  - Availability: always shown

## Full script

```
$player.UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptionAClicked = true
```
