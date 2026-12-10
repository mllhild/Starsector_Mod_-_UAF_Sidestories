# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedC

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 318 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedC`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkMizukiC`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsC](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsC.md) (option: ""You didn’t actually sell us out did you?"")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkMizukiC
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizukiC  = true
$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizuki = true
```

## Text shown

> "If I said 'no', would you believe me?" Mizuki raises an eyebrow. "Whether or not you believe me, these are the facts: I found signs of sabotage. I tried to ferret the traitor out. I was not in time to stop the traitor."

## Images shown

_No image change._

## Player options

- **""Okay, I believe you.""** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkMizukiCCont`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedCCont](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedCCont.md)
  - Availability: always shown

## Full script

```
$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizukiC  = true
$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizuki = true
```
