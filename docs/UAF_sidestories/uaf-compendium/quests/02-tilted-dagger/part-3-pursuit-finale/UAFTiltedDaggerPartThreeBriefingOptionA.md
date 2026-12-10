# UAFTiltedDaggerPartThreeBriefingOptionA

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 343 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeBriefingOptionA`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_FavoniusMissionBriefingOptionA`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeBriefingAskMizukiA](UAFTiltedDaggerPartThreeBriefingAskMizukiA.md) (option: ""How'd you know the traitor was a Pather?"")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_FavoniusMissionBriefingOptionA
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFTiltedDaggerPartThreeFavoniusMizukiAskQuestionA = true
```

## Text shown

> "One of the sensor analysts came to me about a strange frequency. At the time, it could have been chalked up to noise, signals from long dead wrecks bouncing out towards our vessels. Unlucky traders getting snatched by pirates or raiders still broadcasting their distress calls. He was just going off his gut feeling so I only told him to look into it on his off-time. When he managed to intercept a portion of the transmission, it was just a vague unassuming query. It was when we detected someone was responding with some of our own on-board data that I knew we had a traitor on board. Would end every transmission with ‘Ludd be praised.’ I had made plans to apprehend him on the day of the attack. You know the rest."

## Images shown

_No image change._

## Player options

- **""I see.""** (`UAFTiltedDaggerPartThree_FavoniusMissionBriefingOptionACont`)
  - Leads to: [UAFTiltedDaggerPartThreeBriefingOptionACont](UAFTiltedDaggerPartThreeBriefingOptionACont.md)
  - Availability: always shown

## Full script

```
$player.UAFTiltedDaggerPartThreeFavoniusMizukiAskQuestionA = true
```
