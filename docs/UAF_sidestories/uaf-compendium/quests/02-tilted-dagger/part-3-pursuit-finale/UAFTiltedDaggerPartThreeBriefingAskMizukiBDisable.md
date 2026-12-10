# UAFTiltedDaggerPartThreeBriefingAskMizukiBDisable

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 347 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeBriefingAskMizukiBDisable`

## How it starts / trigger

- **Trigger:** `UAFTiltedDaggerPartThreeBriefingAskMizukiBDisableIfNeeded`
- **Reached from:**
  - [UAFTiltedDaggerPartThreeOptionStartCont](UAFTiltedDaggerPartThreeOptionStartCont.md) (script: "FireBest UAFTiltedDaggerPartThreeBriefingAskMizukiBDisableIfNeeded")
  - [UAFTiltedDaggerPartThreeOptionStartContAlt](UAFTiltedDaggerPartThreeOptionStartContAlt.md) (script: "FireBest UAFTiltedDaggerPartThreeBriefingAskMizukiBDisableIfNeeded")
  - [UAFTiltedDaggerPartThreeBriefingOptionACont](UAFTiltedDaggerPartThreeBriefingOptionACont.md) (script: "FireBest UAFTiltedDaggerPartThreeBriefingAskMizukiBDisableIfNeeded")
  - [UAFTiltedDaggerPartThreeBriefingOptionBCont](UAFTiltedDaggerPartThreeBriefingOptionBCont.md) (script: "FireBest UAFTiltedDaggerPartThreeBriefingAskMizukiBDisableIfNeeded")

## Conditions and variables checked

```
$player.UAFTiltedDaggerPartThreeFavoniusMizukiAskQuestionB
```

Variables / flags checked: `$player.UAFTiltedDaggerPartThreeFavoniusMizukiAskQuestionB`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFTiltedDaggerPartThree_FavoniusMissionBriefingOptionB "You already asked this question."
SetEnabled UAFTiltedDaggerPartThree_FavoniusMissionBriefingOptionB false
```
