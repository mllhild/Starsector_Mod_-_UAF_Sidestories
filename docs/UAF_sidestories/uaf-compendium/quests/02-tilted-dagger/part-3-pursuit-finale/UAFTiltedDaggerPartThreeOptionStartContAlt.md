# UAFTiltedDaggerPartThreeOptionStartContAlt

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 339 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeOptionStartContAlt`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_FavoniusMissionStartBriefing`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeOptionStartIntro](UAFTiltedDaggerPartThreeOptionStartIntro.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_FavoniusMissionStartBriefing
$player.UAFTiltedDaggerPartThreeFavoniusMizukiYimieMissionIntroSecondTime
```

Variables / flags checked: `$option`, `$player.UAFTiltedDaggerPartThreeFavoniusMizukiYimieMissionIntroSecondTime`

## Text shown

> "We better move fast, though." Mizuki said as she took her holopad back. "I have no doubt those rats are scurrying about, trying to get the hell out of there before the authorities show up."
>
> Mizuki looks at the rest of you. "Any questions?"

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
