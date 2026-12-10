# UAFLingeringEchoesPostMissionDavosMarketDockZiggurat

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Davos 'The Crow' Tamor · rules.csv row 1676 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFLingeringEchoesPostMissionDavosMarketDockZiggurat`

## How it starts / trigger

- **Trigger:** `MarketPostDock`
- Fired by the game or the mod's Java code whenever `MarketPostDock` runs and the conditions below are true.

## Conditions and variables checked

```
$market.id == uaf_lunamun_market score:800
UAFHasShip ziggurat
$global.UAFLingeringEchoesMissionCompleted
$player.UAFLingeringEchoesDavosAskedAboutYourGateTravel
!$player.UAFLingeringEchoesDavosAskedAboutZiggurat
!$market.uaf_lunamun_dock_cd
```

Variables / flags checked: `$global.UAFLingeringEchoesMissionCompleted`, `$market.id`, `$market.uaf_lunamun_dock_cd`, `$player.UAFLingeringEchoesDavosAskedAboutYourGateTravel`, `$player.UAFLingeringEchoesDavosAskedAboutZiggurat`

Condition commands: `UAFHasShip`

Variables / flags set:

```
$player.UAFLingeringEchoesDavosAskedAboutZiggurat = true
```

## Text shown

> As you walk through the hangar, you notice the hangar crews behaving strangely. They speak in hushed tones and frantic whispers, eyes filled with raw emotions. Disbelief. Nervousness. You see dozens of them crowded at a viewing port, their whispers sounding more frenzied.

## Images shown

_No image change._

## Player options

- **"What are they looking at...?"** (`UAFLingeringEchoesDavosExtraSceneZiggy_Continue`)
  - Leads to: [UAFLingeringEchoesPostMissionDavosMarketDockZigguratCont](UAFLingeringEchoesPostMissionDavosMarketDockZigguratCont.md)
  - Availability: always shown

## Full script

```
$player.UAFLingeringEchoesDavosAskedAboutZiggurat = true
```
