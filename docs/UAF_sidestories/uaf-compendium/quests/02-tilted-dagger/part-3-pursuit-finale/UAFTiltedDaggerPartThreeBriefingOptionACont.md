# UAFTiltedDaggerPartThreeBriefingOptionACont

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 344 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeBriefingOptionACont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_FavoniusMissionBriefingOptionACont`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeOptionStartAlt](UAFTiltedDaggerPartThreeOptionStartAlt.md) (option: ""Yeah, let's get that traitor."")
  - [UAFTiltedDaggerPartThreeBriefingOptionA](UAFTiltedDaggerPartThreeBriefingOptionA.md) (option: ""I see."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_FavoniusMissionBriefingOptionACont
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll UAFTiltedDaggerPartThreeBriefingAskMizuki` → [UAFTiltedDaggerPartThreeBriefingAskMizukiA](UAFTiltedDaggerPartThreeBriefingAskMizukiA.md), [UAFTiltedDaggerPartThreeBriefingAskMizukiB](UAFTiltedDaggerPartThreeBriefingAskMizukiB.md), [UAFTiltedDaggerPartThreeBriefingAskMizukiC](UAFTiltedDaggerPartThreeBriefingAskMizukiC.md), [UAFTiltedDaggerPartThreeBriefingAskMizukiD](UAFTiltedDaggerPartThreeBriefingAskMizukiD.md), `FireBest UAFTiltedDaggerPartThreeBriefingAskMizukiADisableIfNeeded` → [UAFTiltedDaggerPartThreeBriefingAskMizukiADisable](UAFTiltedDaggerPartThreeBriefingAskMizukiADisable.md), `FireBest UAFTiltedDaggerPartThreeBriefingAskMizukiBDisableIfNeeded` → [UAFTiltedDaggerPartThreeBriefingAskMizukiBDisable](UAFTiltedDaggerPartThreeBriefingAskMizukiBDisable.md)

## Full script

```
FireAll UAFTiltedDaggerPartThreeBriefingAskMizuki
FireBest UAFTiltedDaggerPartThreeBriefingAskMizukiADisableIfNeeded
FireBest UAFTiltedDaggerPartThreeBriefingAskMizukiBDisableIfNeeded
```
