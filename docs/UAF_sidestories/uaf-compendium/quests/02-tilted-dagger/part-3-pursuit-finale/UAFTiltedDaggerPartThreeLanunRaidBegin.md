# UAFTiltedDaggerPartThreeLanunRaidBegin

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 362 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeLanunRaidBegin`

## How it starts / trigger

- **Trigger:** `MarketPostDock`
- Fired by the game or the mod's Java code whenever `MarketPostDock` runs and the conditions below are true.

## Conditions and variables checked

```
$market.id == uaf_lanun_station_market
$global.UAFTiltedDaggerMissionPartThreeFavoniusMeeting score:1000
!$player.UAFTiltedDaggerPartThreePatherBossFleetWon
```

Variables / flags checked: `$global.UAFTiltedDaggerMissionPartThreeFavoniusMeeting`, `$market.id`, `$player.UAFTiltedDaggerPartThreePatherBossFleetWon`

## Text shown

> As you arrive in orbit, a large amount of Pather ships emerge from the station, forming a significant fleet. They shadow your ships and block your approach. Your fleet then receives a video transmission on an open channel.

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll UAFTiltedDaggerPartThreeLanunPatherEncounter` → [UAFTiltedDaggerPartThreeLanunRaidBeginIntro](UAFTiltedDaggerPartThreeLanunRaidBeginIntro.md)

## Full script

```
FireAll UAFTiltedDaggerPartThreeLanunPatherEncounter
```
