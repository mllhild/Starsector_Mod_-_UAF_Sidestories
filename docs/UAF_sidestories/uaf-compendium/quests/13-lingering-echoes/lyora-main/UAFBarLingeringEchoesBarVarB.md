# UAFBarLingeringEchoesBarVarB

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1605 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesBarVarB`

## How it starts / trigger

- **Trigger:** `AddBarEvents`
- Fired by the game or the mod's Java code whenever `AddBarEvents` runs and the conditions below are true.

## Conditions and variables checked

```
$market.id == uaf_eva_station_market
$global.UAFKeycardStoreUnlockedNarumi
$global.UAFLingeringEchoesPart1RouteBEnd
!$global.UAFLingeringEchoesPart1RouteAEnd
$global.UAFLingeringEchoesStartNotif
!$global.UAFLingeringEchoesRunnedOutOfTime
!$global.UAFLingeringEchoesMissionIntroduction
RepIsAtWorst $faction.id COOPERATIVE
```

Variables / flags checked: `$faction.id`, `$global.UAFKeycardStoreUnlockedNarumi`, `$global.UAFLingeringEchoesMissionIntroduction`, `$global.UAFLingeringEchoesPart1RouteAEnd`, `$global.UAFLingeringEchoesPart1RouteBEnd`, `$global.UAFLingeringEchoesRunnedOutOfTime`, `$global.UAFLingeringEchoesStartNotif`, `$market.id`

Condition commands: `RepIsAtWorst`

## Text shown

Bar description shown in the bar menu:

> You are invited by same officers to continue previous discussion in VIP room

## Images shown

_No image change._

## Player options

- **"Enter the VIP Section"** (`UAFLingeringEchoesMissionPartOneVarB_BarEvent`)
  - Leads to: [UAFBarLingeringEchoesBarStartVarB](UAFBarLingeringEchoesBarStartVarB.md)
  - Availability: always shown

## Full script

```
AddBarEvent UAFLingeringEchoesMissionPartOneVarB_BarEvent "Enter the VIP Section" "You are invited by same officers to continue previous discussion in VIP room" highlight
```
