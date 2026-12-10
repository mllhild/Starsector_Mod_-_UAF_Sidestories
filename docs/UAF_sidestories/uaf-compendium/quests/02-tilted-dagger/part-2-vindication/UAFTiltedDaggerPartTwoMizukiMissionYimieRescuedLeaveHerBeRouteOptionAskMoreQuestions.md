# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteOptionAskMoreQuestions

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 251 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteOptionAskMoreQuestions`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBeAnythingKnowAbout`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoute](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoute.md) (option: ""Anything I should know about?"")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBeAnythingKnowAbout
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFTiltedDaggerPartTwoLeaveYimieBeAskAnythingAbout = true
```

## Text shown

> She ponders for a moment. "Test Flight Six. Before the Resolution, she and another pilot were competing to see who would be lead pilot on the next flight. They raced toward a small asteroid as the goal post, beyond the testing site. Never saw the pirate frigate until it was within weapons’ range." Mizuki’s eyes sharpen.
>
> "They won. Yimie scored the kill and logged excellent combat data." Mizuki pauses. "Her wingman was not as lucky. That flight ruined one good spacecraft and its pilot."

## Images shown

_No image change._

## Player options

- **""Oh...""** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBePostQuestions`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoutePostInitialQuestions](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoutePostInitialQuestions.md)
  - Availability: always shown

## Full script

```
$player.UAFTiltedDaggerPartTwoLeaveYimieBeAskAnythingAbout = true
SetTextHighlights "Test Flight Six"
```
