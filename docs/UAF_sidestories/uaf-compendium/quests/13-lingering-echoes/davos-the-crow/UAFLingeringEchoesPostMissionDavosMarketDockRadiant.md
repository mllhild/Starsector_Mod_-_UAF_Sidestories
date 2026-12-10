# UAFLingeringEchoesPostMissionDavosMarketDockRadiant

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Davos 'The Crow' Tamor · rules.csv row 1681 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFLingeringEchoesPostMissionDavosMarketDockRadiant`

## How it starts / trigger

- **Trigger:** `MarketPostDock`
- Fired by the game or the mod's Java code whenever `MarketPostDock` runs and the conditions below are true.

## Conditions and variables checked

```
$market.id == uaf_lunamun_market score:900
UAFHasShip radiant
$global.UAFLingeringEchoesMissionCompleted
!$player.UAFLingeringEchoesDavosAskedAboutRadiant
$player.UAFLingeringEchoesDavosAskedAboutYourGateTravel
$player.UAFLingeringEchoesDavosAskedAboutZiggurat
!$market.uaf_lunamun_dock_cd
```

Variables / flags checked: `$global.UAFLingeringEchoesMissionCompleted`, `$market.id`, `$market.uaf_lunamun_dock_cd`, `$player.UAFLingeringEchoesDavosAskedAboutRadiant`, `$player.UAFLingeringEchoesDavosAskedAboutYourGateTravel`, `$player.UAFLingeringEchoesDavosAskedAboutZiggurat`

Condition commands: `UAFHasShip`

## Text shown

> As you exit your ship, you are greeted by a platoon of marines instead of the usual security duo. After briefly interacting with a not-so-kind platoon sergeant to verify the purpose of your visit, you are informed about your marine escort for the duration of your stay. The squad of marines' escorting you give you strange looks. They aren't the only ones. The UAF personnel that pass you by all give you angry glares, or looks of dread.

## Images shown

_No image change._

## Player options

- **""What's all this about?""** (`UAFLingeringEchoesDavosExtraSceneRadiant_Continue`)
  - Leads to: [UAFLingeringEchoesPostMissionDavosMarketDockRadiantCont](UAFLingeringEchoesPostMissionDavosMarketDockRadiantCont.md)
  - Availability: always shown

## Full script

```
(empty)
```
