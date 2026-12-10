# UAFTiltedDaggerPartTwoOptionStartMissionAccepted

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 187 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoOptionStartMissionAccepted`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_BarEvent`.
- **Reached from:**
  - [UAFBarTiltedDaggerPartTwoInitializeAlt](UAFBarTiltedDaggerPartTwoInitializeAlt.md) (bar event: "Rendezvous with Mizuki to discuss your next steps")
  - [UAFTiltedDaggerPartTwoOptionStartPrelude](UAFTiltedDaggerPartTwoOptionStartPrelude.md) (option: "Proceed")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_BarEvent
```

Variables / flags checked: `$option`

## Text shown

> You head over to Mizuki’s table and have a seat. You can tell that she's annoyed.
>
> "Have you prepared enough? We can't stall any longer. Now, tell me how do you want to approach this operation."

## Images shown

- Conversation with (portrait) `uaf_mizuki`

## Player options

- **""Yes. Let's start now.""** (`UAFTiltedDaggerPartTwo_MizukiNurMissionStartBriefing`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionBriefing](UAFTiltedDaggerPartTwoMizukiMissionBriefing.md)
  - Availability: always shown
- **""I'm sorry, I still need time to prepare.""** (`UAFTiltedDaggerPartTwo_MizukiNurMissionChangeMind`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionBriefingNeedMoreTime](UAFTiltedDaggerPartTwoMizukiMissionBriefingNeedMoreTime.md)
  - Availability: always shown

## Full script

```
BeginConversation uaf_mizuki true true
```
