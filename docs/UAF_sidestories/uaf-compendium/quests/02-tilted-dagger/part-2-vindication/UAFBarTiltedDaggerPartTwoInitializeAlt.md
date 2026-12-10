# UAFBarTiltedDaggerPartTwoInitializeAlt

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 182 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarTiltedDaggerPartTwoInitializeAlt`

## How it starts / trigger

- **Trigger:** `AddBarEvents`
- Fired by the game or the mod's Java code whenever `AddBarEvents` runs and the conditions below are true.

## Conditions and variables checked

```
$market.id == uaf_nur_station_market
$player.UAFTiltedDaggerIntroPreludeFirstTime
$global.UAFTiltedDaggerMissionPartOne_Completed
!$global.UAFTiltedDaggerPartTwo_MizukiNurYimieRescued
!$global.UAFTiltedDaggerMissionPartTwo_Completed
```

Variables / flags checked: `$global.UAFTiltedDaggerMissionPartOne_Completed`, `$global.UAFTiltedDaggerMissionPartTwo_Completed`, `$global.UAFTiltedDaggerPartTwo_MizukiNurYimieRescued`, `$market.id`, `$player.UAFTiltedDaggerIntroPreludeFirstTime`

## Text shown

Bar description shown in the bar menu:

> Across the bar, Mizuki is waiting impatiently for you.

## Images shown

_No image change._

## Player options

- **"Rendezvous with Mizuki to discuss your next steps"** (`UAFTiltedDaggerPartTwo_BarEvent`)
  - Leads to: [UAFTiltedDaggerPartTwoOptionStart](UAFTiltedDaggerPartTwoOptionStart.md), [UAFTiltedDaggerPartTwoOptionStartAlt](UAFTiltedDaggerPartTwoOptionStartAlt.md), [UAFTiltedDaggerPartTwoOptionStartMissionAccepted](UAFTiltedDaggerPartTwoOptionStartMissionAccepted.md)
  - Availability: always shown

## Full script

```
AddBarEvent UAFTiltedDaggerPartTwo_BarEvent "Rendezvous with Mizuki to discuss your next steps" "Across the bar, Mizuki is waiting impatiently for you." highlight
```
