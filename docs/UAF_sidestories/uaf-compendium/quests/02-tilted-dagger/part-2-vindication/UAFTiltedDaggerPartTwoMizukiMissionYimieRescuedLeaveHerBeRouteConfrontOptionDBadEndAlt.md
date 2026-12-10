# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionDBadEndAlt

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 264 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionDBadEndAlt`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBeConfrontOptionDEnd`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionDCont](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionDCont.md) (option: ""..."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBeConfrontOptionDEnd
$player.UAFTiltedDaggerPartTwoMethodCMetAlexandra
```

Variables / flags checked: `$option`, `$player.UAFTiltedDaggerPartTwoMethodCMetAlexandra`

Variables / flags set:

```
$global.UAFTiltedDaggerMissionPartTwo_FailedYimieReckless = true
$global.UAFTiltedDaggerMissionPartTwo_Failed = true
```

## Text shown

> Yimie Thompson and Mizuki Yamazaki are dead.
>
> Alexandra Yamato has been informed of this incident and sent you a letter of dismay.

## Images shown

- Illustration `free_orbit` (vanilla/other illustration id)

## Player options

- **"Leave"** (`defaultLeave`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

## Full script

```
SetTextHighlightColors "155,0,0,255"
SetTextHighlights "Yimie Thompson and Mizuki Yamazaki are dead."
ShowImageVisual free_orbit
$global.UAFTiltedDaggerMissionPartTwo_FailedYimieReckless = true
$global.UAFTiltedDaggerMissionPartTwo_Failed = true
Call $global.UAFTiltedDaggerMission updateStage
AdjustRepPerson uaf_alexandra HOSTILE -10
```
