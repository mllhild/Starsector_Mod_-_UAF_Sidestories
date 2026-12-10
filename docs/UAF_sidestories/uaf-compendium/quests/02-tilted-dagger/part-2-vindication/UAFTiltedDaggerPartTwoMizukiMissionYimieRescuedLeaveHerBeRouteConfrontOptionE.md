# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionE

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 266 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionE`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBeConfrontOptionE`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoutePostInitialQuestionsCont1](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoutePostInitialQuestionsCont1.md) (option: "Signal to shoot Yimie")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBeConfrontOptionE
```

Variables / flags checked: `$option`

## Text shown

> The moment you give the hand gesture ordering your security to open fire, Yimie is the first to draw blood. Mizuki takes one to the head before falling. Yimie takes four on her own.

## Images shown

- Sound/music: `UAFModularSFXPlayer ui_uaf_gun_shot`

## Player options

- **""...""** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBeConfrontOptionECont`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionECont](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionECont.md)
  - Availability: always shown

## Full script

```
UAFModularSFXPlayer ui_uaf_gun_shot
```
