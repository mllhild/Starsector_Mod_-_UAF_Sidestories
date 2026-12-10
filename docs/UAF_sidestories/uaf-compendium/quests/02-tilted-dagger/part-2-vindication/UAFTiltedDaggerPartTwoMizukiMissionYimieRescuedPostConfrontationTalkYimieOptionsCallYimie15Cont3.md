# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15Cont3

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 297 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15Cont3`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkToYimieCallYimieContTestFlight6Cont`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15Cont2](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15Cont2.md) (option: ""There’s more to this story, isn’t there?"")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkToYimieCallYimieContTestFlight6Cont
```

Variables / flags checked: `$option`

## Text shown

> "You catch on quick." Yimie says regretfully.
>
> "Ian was never the same after that. He’d freeze up in the flight-sim every time there was a bogey. Guy just… couldn’t pull the trigger." Yimie looks at you with serious eyes. "Can you imagine a fighter pilot not being able to fight? Not being able to have your back when it counts?" Yimie shakes her head. 
>
> "He lost his wings in that mission. He became a rhean. A flightless bird. It is the greatest insult you can call an Auroran pilot." Yimie clenches her hand in yours.

## Images shown

_No image change._

## Player options

- **"Continue listening"** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkToYimieCallYimieContTestFlight6Cont1`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15Cont4](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15Cont4.md)
  - Availability: always shown

## Full script

```
SetTextHighlights "rhean"
AdjustRepPerson uaf_yimie COOPERATIVE 3
```
