# UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccess

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 389 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccess`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_LanunRaidCommencedMainConclusionSuccess`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedOptionASuccess](UAFTiltedDaggerPartThreeLanunRaidCommencedOptionASuccess.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_LanunRaidCommencedMainConclusionSuccess
```

Variables / flags checked: `$option`

## Text shown

> Thanks to Yimie’s immediate assistance, Mizuki gets timely surgical treatment. The rest of your armed forces secure the Pather facilities, and make a clean sweep of the area. Your engineering teams soon follow them for Sensitive Site Exploitation procedures. Within an hour, all data devices are retrieved. What you cannot take with you is properly and thoroughly disposed of.
>
> After having a debrief with your officers you plan your next move.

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
