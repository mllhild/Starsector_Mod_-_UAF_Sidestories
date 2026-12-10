# UAFTiltedDaggerPartThreeOptionStartCont

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 338 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeOptionStartCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_FavoniusMissionStartBriefing`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeOptionStartIntro](UAFTiltedDaggerPartThreeOptionStartIntro.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_FavoniusMissionStartBriefing
!$player.UAFTiltedDaggerPartThreeFavoniusMizukiYimieMissionIntroSecondTime
```

Variables / flags checked: `$option`, `$player.UAFTiltedDaggerPartThreeFavoniusMizukiYimieMissionIntroSecondTime`

## Text shown

> "Indeed. He may have gotten the jump on me aboard the Resolution, but I managed to tag him before he left. As our friend here was getting you out of prison, I connected to their comms network and find a trail leading right to him." Mizuki hands you her holopad. The signal’s last transmission appears to be from the Lanun Listening Post. "Had our opponent been anyone else, they might have found the tracker. We’re lucky that the lower ranks of the Luddites are pretty much tech illiterate. Led us right back to home base before they figured out they were being watched."
>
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
SetTextHighlights "Lanun Listening Post"
FireAll UAFTiltedDaggerPartThreeBriefingAskMizuki
FireBest UAFTiltedDaggerPartThreeBriefingAskMizukiADisableIfNeeded
FireBest UAFTiltedDaggerPartThreeBriefingAskMizukiBDisableIfNeeded
```
