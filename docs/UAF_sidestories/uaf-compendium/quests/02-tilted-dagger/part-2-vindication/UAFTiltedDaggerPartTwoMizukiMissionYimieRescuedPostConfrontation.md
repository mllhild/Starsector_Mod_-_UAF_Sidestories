# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontation

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 274 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontation`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontation`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteOptionA](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteOptionA.md) (option: "Continue")
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionA](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionA.md) (option: "Continue")
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionB](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionB.md) (option: "Continue")
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionC](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionC.md) (option: "Continue")
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionF](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionF.md) (option: "Continue")
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimieEsc](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimieEsc.md) (option: "Back")
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallMizukiEsc](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallMizukiEsc.md) (option: "Back")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontation
!$player.UAFTiltedDaggerPartTwoPostConfrontationMetYimieMizuki
```

Variables / flags checked: `$option`, `$player.UAFTiltedDaggerPartTwoPostConfrontationMetYimieMizuki`

Variables / flags set:

```
$global.UAFTiltedDaggerMissionPartTwo_Completed = true
$player.UAFTiltedDaggerPartTwoPostConfrontationMetYimieMizuki = true
```

## Text shown

> After a moment of looking at her, she slumps down, a complex expression on her face. The marines confiscate the gun from her grasp and everyone composes themselves as the tension eases. On your commlink, you call for a medical team to the bridge to give everyone a check-up.

## Images shown

- Portrait of `uaf_mizuki`
- Second portrait `uaf_yimie`

## Player options

- **"Talk to Yimie"** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkToYimie`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimie](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimie.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieWith5PlusRep](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieWith5PlusRep.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieWith10PlusRep](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieWith10PlusRep.md)
  - Availability:
    - set disabled by [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationYimieDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationYimieDisableIfNeeded.md) when `$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationCallYimieName`
    - tooltip: "You chose not to ask Yimie any further questions."
- **"Talk to Mizuki"** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationTalkToMizuki`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizuki](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizuki.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiAlt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiAlt.md)
  - Availability:
    - set disabled by [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationMizukiDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationMizukiDisableIfNeeded.md) when `$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizuki`
    - tooltip: "You chose not to ask Mizuki any further questions."
- **""I need more time to prepare.""** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationReturnToChase`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationProceedTheHunt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationProceedTheHunt.md)
  - Availability: always shown

Also runs: `FireBest UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationYimieMizuki`

## Full script

```
$global.UAFTiltedDaggerMissionPartTwo_Completed = true
Call $global.UAFTiltedDaggerMission updateStage
ShowPersonVisual true uaf_mizuki
ShowSecondPerson uaf_yimie
$player.UAFTiltedDaggerPartTwoPostConfrontationMetYimieMizuki = true
FireBest UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationYimieMizuki
```
