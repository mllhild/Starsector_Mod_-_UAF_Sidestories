# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieWith10PlusRep

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 282 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieWith10PlusRep`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkToYimie`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontation](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontation.md) (option: "Talk to Yimie")
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationAlt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationAlt.md) (option: "Talk to Yimie")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkToYimie
UAFRelationCheck ">" 10
```

Variables / flags checked: `$option`

Condition commands: `UAFRelationCheck`

## Text shown

> As you approach, Yimie sees you after getting looked at by the medical team. "Thanks." She can’t seem to meet your eyes. Giving up, she just looks away from you.
>
> "I…" She furrows her brows. "I couldn’t have gotten out without you…"

## Images shown

- Conversation with (portrait) `uaf_yimie`
- `HideSecondPerson`

## Player options

_No options of its own._

Also runs: `FireAll UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkYimieOptions` → [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptions](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptions.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimieEsc](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimieEsc.md)

## Full script

```
BeginConversation uaf_yimie true true
HideSecondPerson uaf_yimie
FireAll UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkYimieOptions
```
