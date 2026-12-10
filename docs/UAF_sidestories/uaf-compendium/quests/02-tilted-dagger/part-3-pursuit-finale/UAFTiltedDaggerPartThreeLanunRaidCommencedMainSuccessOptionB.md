# UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionB

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 416 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionB`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptB`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBFire](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBFire.md) (option: "Visit Mizuki")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptB
```

Variables / flags checked: `$option`

## Text shown

> Mizuki opens her eyes when she hears you come in. "Captain $playerName, we really ought to stop meeting like this. Seems I have you to thank for saving my life once again."

## Images shown

- Portrait of `uaf_mizuki`

## Player options

- **"Nod"** (`UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptBOptA`)
  - Leads to: [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptA](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptA.md)
  - Availability: always shown
- **"Refuse to get involved with Mizuki"** (`UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptBOptB`)
  - Leads to: [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptB](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptB.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual true uaf_mizuki
```
