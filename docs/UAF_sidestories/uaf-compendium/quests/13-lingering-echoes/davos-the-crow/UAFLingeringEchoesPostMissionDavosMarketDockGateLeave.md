# UAFLingeringEchoesPostMissionDavosMarketDockGateLeave

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Davos 'The Crow' Tamor · rules.csv row 1674 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFLingeringEchoesPostMissionDavosMarketDockGateLeave`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLingeringEchoesDavosExtraSceneGate_Leave`.
- **Reached from:**
  - [UAFLingeringEchoesPostMissionDavosMarketDockGate](UAFLingeringEchoesPostMissionDavosMarketDockGate.md) (option: "Be on your way to the docks")

## Conditions and variables checked

```
$option == UAFLingeringEchoesDavosExtraSceneGate_Leave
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
UAFLingeringEchoesExtraDialogDavosCountdownTimer "$uaf_lunamun_dock_cd" 7
ShowDefaultVisual
EndConversation DO_NOT_FIRE
FireBest MarketPostDock
```
