# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedCont

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 235 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_MizukiNurMissionOperationYimieRescuedCont`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwo_YimieRescued](UAFTiltedDaggerPartTwo_YimieRescued.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_MizukiNurMissionOperationYimieRescuedCont
```

Variables / flags checked: `$option`

## Text shown

> A few moments pass on the bridge of your flagship when you hear your security chief call your attention.
>
> "Captain, she's done with medical. Do we still put the cuffs back on? Please advise."

## Images shown

- Second portrait `uaf_random_tilted_dagger_officer`

## Player options

- **"Restrain Yimie"** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationRestrainYimie`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRoute](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRoute.md)
  - Availability: always shown
- **"Leave her be"** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBe`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoute](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoute.md)
  - Availability: always shown

## Full script

```
ShowSecondPerson uaf_random_tilted_dagger_officer
```
