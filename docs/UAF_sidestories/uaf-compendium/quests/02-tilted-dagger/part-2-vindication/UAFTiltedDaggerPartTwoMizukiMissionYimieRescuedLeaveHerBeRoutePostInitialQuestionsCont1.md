# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoutePostInitialQuestionsCont1

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 255 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoutePostInitialQuestionsCont1`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBePostQuestionsCont1`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoutePostInitialQuestionsCont](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoutePostInitialQuestionsCont.md) (option: ""!!!"")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBePostQuestionsCont1
```

Variables / flags checked: `$option`

## Text shown

> Her dialogue is cut short by Yimie’s fist. Your security chief orders the marines to separate the two officers. Realizing that she’s about to be restrained, Yimie singles out one of her would-be captors and tackles him to the ground, before giving him a quick elbow jab to the chest.
>
> "Everyone freeze! Or I gun her down!" Yimie yells, managing to secure a sidearm. Its barrel now aimed directly at Mizuki’s face. Yimie’s rage-filled eyes gaze upon a placid face. Mizuki’s hands are raised, doing her best to come off as non-threatening.

## Images shown

- Illustration `yimie_final_encounter_1` → `graphics/illustrations/yimie_final_encounter_1.png`

## Player options

- **""Commander Thompson, she is not the enemy.""** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBeConfrontOptionA`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionA](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionA.md)
  - Availability: always shown
- **""I am on Mizuki's side.""** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBeConfrontOptionB`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionB](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionB.md)
  - Availability: always shown
- **""Drawing a gun is not the sign of guilt-free conscience.""** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBeConfrontOptionC`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionC](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionC.md)
  - Availability: always shown
- **""Commander Thompson, don't make this worse than it already is.""** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBeConfrontOptionD`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionD](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionD.md)
  - Availability: always shown
- **"Signal to shoot Yimie"** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBeConfrontOptionE`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionE](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionE.md)
  - Availability: always shown
- **""Yimie… Please hear us out.""** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBeConfrontOptionF`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionF](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionF.md)
  - Availability: always shown

## Full script

```
ShowImageVisual yimie_final_encounter_1
```
