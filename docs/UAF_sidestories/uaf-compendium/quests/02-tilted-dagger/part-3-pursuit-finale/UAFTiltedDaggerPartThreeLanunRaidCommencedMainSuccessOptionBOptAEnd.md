# UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptAEnd

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 420 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptAEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptBOptAEnd`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptACont](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptACont.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptBOptAEnd
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

- Illustration `free_orbit` (vanilla/other illustration id)

## Player options

_No options of its own._

Also runs: `FireAll UAFTiltedDaggerPartThree_LanunRaidCommencedMainConclusionSuccessOptions` → [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAFire](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAFire.md), [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBFire](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBFire.md), [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionCFire](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionCFire.md), `FireBest UAFTiltedDaggerPartThree_LanunRaidCommencedMainConclusionSuccessOptionADisableIfNeeded` → [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAFireDisableIfNeeded](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAFireDisableIfNeeded.md), `FireBest UAFTiltedDaggerPartThree_LanunRaidCommencedMainConclusionSuccessOptionBDisableIfNeeded` → [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBFireDisableIfNeeded](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBFireDisableIfNeeded.md)

## Full script

```
ShowImageVisual free_orbit
FireAll UAFTiltedDaggerPartThree_LanunRaidCommencedMainConclusionSuccessOptions
FireBest UAFTiltedDaggerPartThree_LanunRaidCommencedMainConclusionSuccessOptionADisableIfNeeded
FireBest UAFTiltedDaggerPartThree_LanunRaidCommencedMainConclusionSuccessOptionBDisableIfNeeded
```
