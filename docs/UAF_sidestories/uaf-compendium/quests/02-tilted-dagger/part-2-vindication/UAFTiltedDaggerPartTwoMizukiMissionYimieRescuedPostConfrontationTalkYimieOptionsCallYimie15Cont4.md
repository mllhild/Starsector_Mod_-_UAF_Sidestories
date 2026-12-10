# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15Cont4

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 298 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15Cont4`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkToYimieCallYimieContTestFlight6Cont1`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15Cont3](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15Cont3.md) (option: "Continue listening")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkToYimieCallYimieContTestFlight6Cont1
```

Variables / flags checked: `$option`

## Text shown

> "If I had been faster, I would have been there first. Maybe Ian wouldn’t have lost his trigger sense, wouldn’t have had to lose his wings." She looks at you with eyes full of… anger? No. Frustration. "I swore I’d always be first in the fire, never hesitating in the face of the enemy. Pirates. Heg. Ludd nutcases. Or whatever else. I’d never lose anything more than necessary."
>
> She sits there in silence, hand tightly holding yours, gripping it for dear life for a moment that can never be long enough.

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkYimieOptions` → [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptions](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptions.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimieEsc](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimieEsc.md)

## Full script

```
SetTextHighlightColors "235,105,125,255"
SetTextHighlights "She sits there in silence, hand tightly holding yours, gripping it for dear life for a moment that can never be long enough"
FireAll UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkYimieOptions
```
