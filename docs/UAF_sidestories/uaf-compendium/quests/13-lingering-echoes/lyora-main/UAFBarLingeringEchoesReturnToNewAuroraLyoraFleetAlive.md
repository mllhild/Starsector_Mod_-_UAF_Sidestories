# UAFBarLingeringEchoesReturnToNewAuroraLyoraFleetAlive

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1647 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesReturnToNewAuroraLyoraFleetAlive`

## How it starts / trigger

- **Trigger:** `AddBarEvents`
- Fired by the game or the mod's Java code whenever `AddBarEvents` runs and the conditions below are true.

## Conditions and variables checked

```
$market.id == uaf_eva_station_market
$global.UAFLingeringEchoes_ReturnToNewAurora
$global.UAFLingeringEchoes_LyoraFleetAlive
$global.UAFLingeringEchoesLyoraReachedNewAuroraSafely
!$global.UAFLingeringEchoesMissionCompleted
```

Variables / flags checked: `$global.UAFLingeringEchoesLyoraReachedNewAuroraSafely`, `$global.UAFLingeringEchoesMissionCompleted`, `$global.UAFLingeringEchoes_LyoraFleetAlive`, `$global.UAFLingeringEchoes_ReturnToNewAurora`, `$market.id`

## Text shown

Bar description shown in the bar menu:

> It appears that they are waiting for you to report what happened.

## Images shown

_No image change._

## Player options

- **"Enter the VIP Section"** (`UAFLingeringEchoesMissionReturnToNewAurora_BarEvent`)
  - Leads to: [UAFBarLingeringEchoesReturnToNewAuroraStart](UAFBarLingeringEchoesReturnToNewAuroraStart.md)
  - Availability: always shown

## Full script

```
AddBarEvent UAFLingeringEchoesMissionReturnToNewAurora_BarEvent "Enter the VIP Section" "It appears that they are waiting for you to report what happened." highlight
```
