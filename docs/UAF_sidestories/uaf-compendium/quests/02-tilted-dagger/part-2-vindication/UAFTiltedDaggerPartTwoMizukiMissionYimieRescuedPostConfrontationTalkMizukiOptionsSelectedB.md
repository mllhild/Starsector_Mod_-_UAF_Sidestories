# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedB

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 313 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedB`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkMizukiB`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsB](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsB.md) (option: ""Why the attitude?"")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkMizukiB
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizukiB = true
$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizuki = true
```

## Text shown

> "You know how it is," she says looking up at you. "You’re in command. You need to act a certain way even if it means getting on some people’s nerves. Sometimes you have to be the bad guy just so the machine keeps working."

## Images shown

_No image change._

## Player options

- **""Fair enough.""** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkMizukiBCont`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedBCont](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedBCont.md)
  - Availability: always shown

## Full script

```
$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizukiB = true
$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizuki = true
```
