# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 292 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkToYimieCallYimie`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptions](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptions.md) (option: ""Yimie."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkToYimieCallYimie 100
UAFRelationCheck ">" 15
```

Variables / flags checked: `$option`

Condition commands: `UAFRelationCheck`

Variables / flags set:

```
$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationCallYimieName = true
```

## Text shown

> She turns to you, meeting your gaze, eyes filled with complex thoughts. "I…" Her mouth opens and closes a few times, unable to find the words.
>
> She closes her eyes, and grabs your hand. "Just… Thank you… For coming back for me."

## Images shown

_No image change._

## Player options

- **""You’re welcome.""** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkToYimieCallYimie15`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15Cont](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15Cont.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15ContAlt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15ContAlt.md)
  - Availability: always shown

## Full script

```
$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationCallYimieName = true
```
