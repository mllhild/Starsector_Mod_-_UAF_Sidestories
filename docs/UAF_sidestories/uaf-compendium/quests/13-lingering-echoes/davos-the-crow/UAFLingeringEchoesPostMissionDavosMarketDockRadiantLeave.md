# UAFLingeringEchoesPostMissionDavosMarketDockRadiantLeave

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Davos 'The Crow' Tamor · rules.csv row 1687 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFLingeringEchoesPostMissionDavosMarketDockRadiantLeave`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLingeringEchoesDavosExtraSceneRadiant_Leave`.
- **Reached from:**
  - [UAFLingeringEchoesPostMissionDavosMarketDockRadiantOptionA](UAFLingeringEchoesPostMissionDavosMarketDockRadiantOptionA.md) (option: "Leave the lounge")
  - [UAFLingeringEchoesPostMissionDavosMarketDockRadiantOptionB](UAFLingeringEchoesPostMissionDavosMarketDockRadiantOptionB.md) (option: "Leave the lounge")
  - [UAFLingeringEchoesPostMissionDavosMarketDockRadiantOptionC](UAFLingeringEchoesPostMissionDavosMarketDockRadiantOptionC.md) (option: "Leave the lounge")

## Conditions and variables checked

```
$option == UAFLingeringEchoesDavosExtraSceneRadiant_Leave
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

- `ShowDefaultVisual`

## Player options

_No options of its own._

Also runs: `FireBest MarketPostDock` (generic/shared menu trigger)

## Full script

```
ShowDefaultVisual
EndConversation DO_NOT_FIRE
FireBest MarketPostDock
```
