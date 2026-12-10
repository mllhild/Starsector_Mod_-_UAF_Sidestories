# UAFTiltedDaggerPartTwoOptionStart

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 185 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoOptionStart`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_BarEvent`.
- **Reached from:**
  - [UAFBarTiltedDaggerPartTwoInitializeAlt](UAFBarTiltedDaggerPartTwoInitializeAlt.md) (bar event: "Rendezvous with Mizuki to discuss your next steps")
  - [UAFTiltedDaggerPartTwoOptionStartPrelude](UAFTiltedDaggerPartTwoOptionStartPrelude.md) (option: "Proceed")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_BarEvent
!$player.UAFTiltedDaggerPartTwoNurMizukiMissionIntroFirstTime
```

Variables / flags checked: `$option`, `$player.UAFTiltedDaggerPartTwoNurMizukiMissionIntroFirstTime`

Variables / flags set:

```
$player.UAFTiltedDaggerPartTwoNurMizukiMissionIntroFirstTime = true
```

## Text shown

> You head over to Mizuki’s table and have a seat. She immediately begins filling you in on what she’s found out while waiting on you.
>
> "So, are you ready?"

## Images shown

- Conversation with (portrait) `uaf_mizuki`

## Player options

- **""Yes, let's do it.""** (`UAFTiltedDaggerPartTwo_MizukiNurMissionStartBriefing`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionBriefing](UAFTiltedDaggerPartTwoMizukiMissionBriefing.md)
  - Availability: always shown
- **""I need time to prepare.""** (`UAFTiltedDaggerPartTwo_MizukiNurMissionChangeMind`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionBriefingNeedMoreTime](UAFTiltedDaggerPartTwoMizukiMissionBriefingNeedMoreTime.md)
  - Availability: always shown

## Full script

```
BeginConversation uaf_mizuki true true
$player.UAFTiltedDaggerPartTwoNurMizukiMissionIntroFirstTime = true
UAFTiltedDaggerPartThreeCMD setConfirmationOption2ndMissionIntro
```
