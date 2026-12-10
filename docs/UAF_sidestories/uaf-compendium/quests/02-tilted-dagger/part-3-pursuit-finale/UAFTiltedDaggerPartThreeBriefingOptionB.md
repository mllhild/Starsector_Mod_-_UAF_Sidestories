# UAFTiltedDaggerPartThreeBriefingOptionB

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 348 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeBriefingOptionB`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_FavoniusMissionBriefingOptionB`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeBriefingAskMizukiB](UAFTiltedDaggerPartThreeBriefingAskMizukiB.md) (option: ""Any chance they could release the data to the open market?"")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_FavoniusMissionBriefingOptionB
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFTiltedDaggerPartThreeFavoniusMizukiAskQuestionB = true
```

## Text shown

> "For now? No. Judging by their most recent comms-chatter, they’re not willing to do anyone any favors. The cell responsible would rather keep the prize for itself, which means they’re going to have to run. We have time while they gather all their resources before pulling out, but the window is closing."
>
> "Guess I don't need to monitor the market anymore." Yimie says with an edge in her voice.

## Images shown

_No image change._

## Player options

- **""That's good to know.""** (`UAFTiltedDaggerPartThree_FavoniusMissionBriefingOptionBCont`)
  - Leads to: [UAFTiltedDaggerPartThreeBriefingOptionBCont](UAFTiltedDaggerPartThreeBriefingOptionBCont.md)
  - Availability: always shown

## Full script

```
$player.UAFTiltedDaggerPartThreeFavoniusMizukiAskQuestionB = true
```
