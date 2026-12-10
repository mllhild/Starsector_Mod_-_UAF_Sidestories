# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoutePostInitialQuestionsCont

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 254 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoutePostInitialQuestionsCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBePostQuestionsCont`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoutePostInitialQuestions](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoutePostInitialQuestions.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBePostQuestionsCont
```

Variables / flags checked: `$option`

## Text shown

> Yimie swaggers in, flanked by two marines and smiling brightly at you. She jogs toward you excitedly before suddenly stopping dead in her tracks.
>
> Colour drains from Yimie’s face as she sees Mizuki standing beside you. Her breathing gets shallow and she takes a step back looking at you and her in disbelief. "You! What are you doing here, traitor!? Your thieving buddies sell you out? Back to beg us to take you back!? HUH!?"
>
> "Commander Thompson, let’s first listen to the facts–"

## Images shown

- Second portrait `uaf_yimie`

## Player options

- **""!!!""** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBePostQuestionsCont1`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoutePostInitialQuestionsCont1](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoutePostInitialQuestionsCont1.md)
  - Availability: always shown

## Full script

```
ShowSecondPerson uaf_yimie
```
