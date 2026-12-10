# UAFTiltedDaggerPartThreeOptionStartAlt

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 335 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeOptionStartAlt`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_SafehouseEvent`.
- **Reached from:**
  - [UAFBarTiltedDaggerPartThreeInitialize](UAFBarTiltedDaggerPartThreeInitialize.md) (option: "Meet up with Yimie and Mizuki at the safehouse")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_SafehouseEvent
$player.UAFTiltedDaggerPartThreeFavoniusMizukiYimieMissionIntroFirstTime
```

Variables / flags checked: `$option`, `$player.UAFTiltedDaggerPartThreeFavoniusMizukiYimieMissionIntroFirstTime`

Variables / flags set:

```
$player.UAFTiltedDaggerPartThreeFavoniusMizukiYimieMissionIntroSecondTime = true
```

## Text shown

> Mizuki gestures. "Well, are you coming in this time?"
>
> Yimie chuckles. "Glad you're back."

## Images shown

- Conversation with (portrait) `uaf_mizuki`
- Second portrait `uaf_yimie`

## Player options

- **""Yeah, let's get that traitor.""** (`UAFTiltedDaggerPartThree_FavoniusMissionBriefingOptionACont`)
  - Leads to: [UAFTiltedDaggerPartThreeBriefingOptionACont](UAFTiltedDaggerPartThreeBriefingOptionACont.md)
  - Availability: always shown

## Full script

```
BeginConversation uaf_mizuki true true
ShowSecondPerson uaf_yimie
$player.UAFTiltedDaggerPartThreeFavoniusMizukiYimieMissionIntroSecondTime = true
```
