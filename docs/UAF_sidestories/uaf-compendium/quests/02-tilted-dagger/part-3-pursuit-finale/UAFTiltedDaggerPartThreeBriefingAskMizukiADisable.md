# UAFTiltedDaggerPartThreeBriefingAskMizukiADisable

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 342 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeBriefingAskMizukiADisable`

## How it starts / trigger

- **Trigger:** `UAFTiltedDaggerPartThreeBriefingAskMizukiADisableIfNeeded`
- **Reached from:**
  - [UAFTiltedDaggerPartThreeOptionStartCont](UAFTiltedDaggerPartThreeOptionStartCont.md) (script: "FireBest UAFTiltedDaggerPartThreeBriefingAskMizukiADisableIfNeeded")
  - [UAFTiltedDaggerPartThreeOptionStartContAlt](UAFTiltedDaggerPartThreeOptionStartContAlt.md) (script: "FireBest UAFTiltedDaggerPartThreeBriefingAskMizukiADisableIfNeeded")
  - [UAFTiltedDaggerPartThreeBriefingOptionACont](UAFTiltedDaggerPartThreeBriefingOptionACont.md) (script: "FireBest UAFTiltedDaggerPartThreeBriefingAskMizukiADisableIfNeeded")
  - [UAFTiltedDaggerPartThreeBriefingOptionBCont](UAFTiltedDaggerPartThreeBriefingOptionBCont.md) (script: "FireBest UAFTiltedDaggerPartThreeBriefingAskMizukiADisableIfNeeded")

## Conditions and variables checked

```
$player.UAFTiltedDaggerPartThreeFavoniusMizukiAskQuestionA
```

Variables / flags checked: `$player.UAFTiltedDaggerPartThreeFavoniusMizukiAskQuestionA`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFTiltedDaggerPartThree_FavoniusMissionBriefingOptionA "You already asked this question."
SetEnabled UAFTiltedDaggerPartThree_FavoniusMissionBriefingOptionA false
```
