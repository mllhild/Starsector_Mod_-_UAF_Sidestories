# UAFTiltedDaggerPartThreeOptionStart

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 334 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeOptionStart`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_SafehouseEvent`.
- **Reached from:**
  - [UAFBarTiltedDaggerPartThreeInitialize](UAFBarTiltedDaggerPartThreeInitialize.md) (option: "Meet up with Yimie and Mizuki at the safehouse")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_SafehouseEvent
!$player.UAFTiltedDaggerPartThreeFavoniusMizukiYimieMissionIntroFirstTime
```

Variables / flags checked: `$option`, `$player.UAFTiltedDaggerPartThreeFavoniusMizukiYimieMissionIntroFirstTime`

## Text shown

> Mizuki's house lies in a secluded area of an untouched beachside. Vegetation grows wildly around her two-storey house. When you arrive, she's already waiting for you by the door.
>
> "All set? Then let's get inside." Mizuki wastes no time on pleasantries.

## Images shown

- Conversation with (portrait) `uaf_mizuki`
- Second portrait `uaf_yimie`

## Player options

- **""Alright, let's go.""** (`UAFTiltedDaggerPartThree_SafehouseEventIntro`)
  - Leads to: [UAFTiltedDaggerPartThreeOptionStartIntro](UAFTiltedDaggerPartThreeOptionStartIntro.md)
  - Availability: always shown

## Full script

```
BeginConversation uaf_mizuki true true
ShowSecondPerson uaf_yimie
```
