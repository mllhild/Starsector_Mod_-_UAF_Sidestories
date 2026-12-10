# UAFBarLingeringEchoesBarVarA

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1604 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesBarVarA`

## How it starts / trigger

- **Trigger:** `AddBarEvents`
- Fired by the game or the mod's Java code whenever `AddBarEvents` runs and the conditions below are true.

## Conditions and variables checked

```
$market.id == uaf_eva_station_market
$global.UAFKeycardStoreUnlockedNarumi
!$global.UAFLingeringEchoesPart1RouteBEnd
!$global.UAFLingeringEchoesPart1RouteAEnd
$global.UAFLingeringEchoesStartNotif
!$global.UAFLingeringEchoesMissionIntroduction
RepIsAtWorst $faction.id COOPERATIVE
```

Variables / flags checked: `$faction.id`, `$global.UAFKeycardStoreUnlockedNarumi`, `$global.UAFLingeringEchoesMissionIntroduction`, `$global.UAFLingeringEchoesPart1RouteAEnd`, `$global.UAFLingeringEchoesPart1RouteBEnd`, `$global.UAFLingeringEchoesStartNotif`, `$market.id`

Condition commands: `RepIsAtWorst`

## Text shown

Bar description shown in the bar menu:

> You are invited to the VIP section for confidential meeting.

## Images shown

_No image change._

## Player options

- **"Enter the VIP Section"** (`UAFLingeringEchoesMissionPartOnePrelude`)
  - Leads to: [UAFBarLingeringEchoesBarPrelude](UAFBarLingeringEchoesBarPrelude.md)
  - Availability: always shown

## Full script

```
AddBarEvent UAFLingeringEchoesMissionPartOnePrelude "Enter the VIP Section" "You are invited to the VIP section for confidential meeting." highlight
```
