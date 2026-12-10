# UAFLingeringEchoesPostMissionDavosMarketDockZigguratCont1

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Davos 'The Crow' Tamor · rules.csv row 1678 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFLingeringEchoesPostMissionDavosMarketDockZigguratCont1`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLingeringEchoesDavosExtraSceneZiggy_Continue1`.
- **Reached from:**
  - [UAFLingeringEchoesPostMissionDavosMarketDockZigguratCont](UAFLingeringEchoesPostMissionDavosMarketDockZigguratCont.md) (option: ""..."")

## Conditions and variables checked

```
$option == UAFLingeringEchoesDavosExtraSceneZiggy_Continue1
```

Variables / flags checked: `$option`

## Text shown

> Security personnel arrive to ease the commotion, encouraging everyone to resume their respective posts. Crow and Mantis depart without a word, gone as silently as they came. Within the hour, UAF marines have cordoned off the Ziggurat and have also increased the security presence for your docked ships. The deployment seems to ease some of the fears of the station's inhabitants. Only time will tell if this will hold true.

## Images shown

- `ShowDefaultVisual`

## Player options

- **"Be on your way to the docks"** (`UAFLingeringEchoesDavosExtraSceneZiggy_Leave`)
  - Leads to: [UAFLingeringEchoesPostMissionDavosMarketDockZigguratLeave](UAFLingeringEchoesPostMissionDavosMarketDockZigguratLeave.md)
  - Availability: always shown

## Full script

```
ShowDefaultVisual
AdjustRep uaf HOSTILE -1
UAFLingeringEchoesExtraDialogDavosCountdownTimer "$uaf_lunamun_dock_cd" 7
```
