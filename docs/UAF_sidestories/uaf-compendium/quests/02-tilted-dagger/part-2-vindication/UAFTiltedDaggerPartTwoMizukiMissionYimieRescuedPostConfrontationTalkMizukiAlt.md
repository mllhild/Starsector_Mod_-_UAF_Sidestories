# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiAlt

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 304 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiAlt`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkToMizuki`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontation](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontation.md) (option: "Talk to Mizuki")
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationAlt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationAlt.md) (option: "Talk to Mizuki")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkToMizuki
$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationMizukiAsked
```

Variables / flags checked: `$option`, `$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationMizukiAsked`

## Text shown

> She crosses her arm. "So, was there anything else you want to talk about?"

## Images shown

- Conversation with (portrait) `uaf_mizuki`
- `HideSecondPerson`

## Player options

_No options of its own._

Also runs: `FireAll UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizukiOptions` → [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsA](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsA.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedADisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedADisableIfNeeded.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsB](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsB.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedBDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedBDisableIfNeeded.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsC](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsC.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedCDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedCDisableIfNeeded.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallMizukiEsc](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallMizukiEsc.md)

## Full script

```
BeginConversation uaf_mizuki true true
HideSecondPerson uaf_yimie
FireAll UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizukiOptions
```
