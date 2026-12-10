# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionD

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 261 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionD`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBeConfrontOptionD`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoutePostInitialQuestionsCont1](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoutePostInitialQuestionsCont1.md) (option: ""Commander Thompson, don't make this worse than it already is."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBeConfrontOptionD
```

Variables / flags checked: `$option`

## Text shown

> Yimie’s eyes lock onto her target. For a moment you see her stiffen at your words. Her face becomes crestfallen before returning to her angry rage.
>
> "Lost faith in me, starfarer?" She smiles mirthlessly. "Can't say I blame you."

## Images shown

_No image change._

## Player options

- **""Don't do this.""** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBeConfrontOptionDCont`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionDCont](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionDCont.md)
  - Availability: always shown

## Full script

```
#-rep to alexandra if you pick route C earlier, god fuck this is convoluted
```
