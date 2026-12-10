# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteOptionBadEnd

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 246 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteOptionBadEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationRestrainedRouteOptionBEnd`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteOptionB](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteOptionB.md) (option: "Throw her in the ship's prison cell")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationRestrainedRouteOptionBEnd
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFTiltedDaggerMissionPartTwo_FailedYimieApprehended = true
$global.UAFTiltedDaggerMissionPartTwo_Failed = true
```

## Text shown

> Leaving her in the brig could cause some problems later down the line, so you ditch her somewhere the local authorities can find her. A regrettable outcome, you feel that could have gone much better.

## Images shown

- Illustration `free_orbit` (vanilla/other illustration id)

## Player options

- **"Leave her in the next space port"** (`defaultLeave`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

## Full script

```
ShowImageVisual free_orbit
SetTextHighlightColors bad
SetTextHighlights "so you ditch her somewhere the local authorities can find her"
$global.UAFTiltedDaggerMissionPartTwo_FailedYimieApprehended = true
$global.UAFTiltedDaggerMissionPartTwo_Failed = true
Call $global.UAFTiltedDaggerMission updateStage
```
