# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionEBadEndAlt

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 269 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionEBadEndAlt`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBeConfrontOptionEEnd`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionECont](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionECont.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBeConfrontOptionEEnd
$player.UAFTiltedDaggerPartTwoMethodCMetAlexandra
```

Variables / flags checked: `$option`, `$player.UAFTiltedDaggerPartTwoMethodCMetAlexandra`

Variables / flags set:

```
$global.UAFTiltedDaggerMissionPartTwo_FailedYimieAndMizukiDead = true
$global.UAFTiltedDaggerMissionPartTwo_Failed = true
```

## Text shown

> Yimie Thompson and Mizuki Yamazaki are dead.
>
> Alexandra Yamato has been informed of this incident and sent you a letter of dismay.

## Images shown

_No image change._

## Player options

- **"Leave"** (`defaultLeave`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

## Full script

```
SetTextHighlightColors "155,0,0,255"
SetTextHighlights "Yimie Thompson and Mizuki Yamazaki are dead."
$global.UAFTiltedDaggerMissionPartTwo_FailedYimieAndMizukiDead = true
$global.UAFTiltedDaggerMissionPartTwo_Failed = true
Call $global.UAFTiltedDaggerMission updateStage
AdjustRepPerson uaf_alexandra HOSTILE -10
```
