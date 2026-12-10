# UAFTiltedDaggerPartThreeBriefingOptionC

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 353 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeBriefingOptionC`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_FavoniusMissionBriefingOptionC`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeBriefingAskMizukiC](UAFTiltedDaggerPartThreeBriefingAskMizukiC.md) (option: ""Let's get moving."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_FavoniusMissionBriefingOptionC
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFTiltedDaggerMissionPartThreeFavoniusMeeting = true
```

## Text shown

> The drive back to your ships smoothly matched only by the silence of the two women in the back. Your crew quickly prepares for departure.

## Images shown

_No image change._

## Player options

- **"Leave and head towards to Lanun"** (`UAFTiltedDaggerPartThree_FavoniusMissionBriefingOptionCCont`)
  - Leads to: [UAFTiltedDaggerPartThreeBriefingOptionCCont](UAFTiltedDaggerPartThreeBriefingOptionCCont.md)
  - Availability: always shown

## Full script

```
BeginMission UAFTiltedDaggerMissionPartThree
$global.UAFTiltedDaggerMissionPartThreeFavoniusMeeting = true
```
