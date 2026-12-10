# UAFLingeringEchoesPostMissionDavosMarketDockZigguratLeave

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Davos 'The Crow' Tamor · rules.csv row 1679 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFLingeringEchoesPostMissionDavosMarketDockZigguratLeave`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLingeringEchoesDavosExtraSceneZiggy_Leave`.
- **Reached from:**
  - [UAFLingeringEchoesPostMissionDavosMarketDockZigguratCont1](UAFLingeringEchoesPostMissionDavosMarketDockZigguratCont1.md) (option: "Be on your way to the docks")

## Conditions and variables checked

```
$option == UAFLingeringEchoesDavosExtraSceneZiggy_Leave
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireBest MarketPostDock` (generic/shared menu trigger)

## Full script

```
EndConversation DO_NOT_FIRE
FireBest MarketPostDock
```
