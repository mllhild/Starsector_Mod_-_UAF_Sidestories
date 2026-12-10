# UAFTiltedDaggerPartThreeBriefingOptionBCont

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 349 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeBriefingOptionBCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_FavoniusMissionBriefingOptionBCont`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeBriefingOptionB](UAFTiltedDaggerPartThreeBriefingOptionB.md) (option: ""That's good to know."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_FavoniusMissionBriefingOptionBCont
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
