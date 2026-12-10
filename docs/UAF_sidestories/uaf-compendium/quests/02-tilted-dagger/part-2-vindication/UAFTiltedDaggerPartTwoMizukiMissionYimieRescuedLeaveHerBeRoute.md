# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoute

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 249 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoute`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBe`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedCont](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedCont.md) (option: "Leave her be")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBe
```

Variables / flags checked: `$option`

## Text shown

> "Understood, $PlayerSirOrMadam." The security chief relays your orders to the marines guarding her and so the waiting continues. Just enough time to ask Mizuki a question.

## Images shown

- `HideSecondPerson`

## Player options

- **""Do you trust Yimie?""** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBeDoYouTrustYimie`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteOptionTrustYimie](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteOptionTrustYimie.md)
  - Availability: always shown
- **""Anything I should know about?""** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBeAnythingKnowAbout`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteOptionAskMoreQuestions](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteOptionAskMoreQuestions.md)
  - Availability: always shown

## Full script

```
HideSecondPerson uaf_random_tilted_dagger_officer
AdjustRepPerson uaf_yimie COOPERATIVE 10
```
