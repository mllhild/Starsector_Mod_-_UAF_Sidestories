# UAFBarTiltedDaggerPartOneInitialize

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 38 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarTiltedDaggerPartOneInitialize`

## How it starts / trigger

- **Trigger:** `AddBarEvents`
- Fired by the game or the mod's Java code whenever `AddBarEvents` runs and the conditions below are true.

## Conditions and variables checked

```
$market.id == uaf_lunamun_market
$global.UAFKeycardStoreUnlockedNarumi
$global.UAFLingeringEchoesMissionCompleted
!$player.UAFTiltedDaggerHasMetYimie
!$global.UAFTiltedDaggerPart1RouteAEnd
!$global.UAFTiltedDaggerPart1RouteBEnd
!$global.UAFTiltedDaggerPart1RouteCEnd
RepIsAtWorst $faction.id FAVORABLE
```

Variables / flags checked: `$faction.id`, `$global.UAFKeycardStoreUnlockedNarumi`, `$global.UAFLingeringEchoesMissionCompleted`, `$global.UAFTiltedDaggerPart1RouteAEnd`, `$global.UAFTiltedDaggerPart1RouteBEnd`, `$global.UAFTiltedDaggerPart1RouteCEnd`, `$market.id`, `$player.UAFTiltedDaggerHasMetYimie`

Condition commands: `RepIsAtWorst`

## Text shown

Bar description shown in the bar menu:

> A disheveled pilot sits in the corner of the bar, her eyes darting around frantically as if looking for pursuers.

## Images shown

_No image change._

## Player options

- **"Attempt to communicate with the nervous pilot"** (`UAFTiltedDaggerPartOne_BarEvent`)
  - Leads to: [UAFTiltedDaggerPartOneOptionStart](UAFTiltedDaggerPartOneOptionStart.md)
  - Availability: always shown

## Full script

```
AddBarEvent UAFTiltedDaggerPartOne_BarEvent "Attempt to communicate with the nervous pilot" "A disheveled pilot sits in the corner of the bar, her eyes darting around frantically as if looking for pursuers." highlight
```
