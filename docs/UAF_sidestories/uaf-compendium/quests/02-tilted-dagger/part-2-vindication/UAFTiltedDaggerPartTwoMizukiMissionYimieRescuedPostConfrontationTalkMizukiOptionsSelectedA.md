# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedA

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 308 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedA`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkMizukiA`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsA](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsA.md) (option: ""Level with me. Tell me about yourself. And don’t dress it up."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkMizukiA
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizukiA = true
$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizuki = true
```

## Text shown

> "Busybody, aren’t you?" She says exasperated. "Fine, I’ll bite. My family was military. Hard head, hard ass, hard life. That’s what my father used to say. Maybe they had a point. I was good at my jobs and I never left things half-assed." A smug smile creeps onto her face.
>
> "My family was serving the Queen in some form or another for as long as I can remember, so when she wound up here, no surprise I wound up here alongside her."

## Images shown

_No image change._

## Player options

- **""I see.""** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkMizukiACont`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedACont](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedACont.md)
  - Availability: always shown

## Full script

```
$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizukiA = true
$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizuki = true
```
