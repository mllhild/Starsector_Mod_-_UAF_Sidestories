# UAFLingeringEchoesPostMissionDavosMarketDockRadiantOptionC

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Davos 'The Crow' Tamor · rules.csv row 1686 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFLingeringEchoesPostMissionDavosMarketDockRadiantOptionC`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLingeringEchoesDavosExtraSceneRadiant_CrowOptC`.
- **Reached from:**
  - [UAFLingeringEchoesPostMissionDavosMarketDockRadiantCont1](UAFLingeringEchoesPostMissionDavosMarketDockRadiantCont1.md) (option: "Stay silent")

## Conditions and variables checked

```
$option == UAFLingeringEchoesDavosExtraSceneRadiant_CrowOptC
```

Variables / flags checked: `$option`

## Text shown

> Unwilling to disturb them further, you let the strange duo go. It isn't long before they disappear in the crowd, your chances of answers with them.

## Images shown

_No image change._

## Player options

- **"Leave the lounge"** (`UAFLingeringEchoesDavosExtraSceneRadiant_Leave`)
  - Leads to: [UAFLingeringEchoesPostMissionDavosMarketDockRadiantLeave](UAFLingeringEchoesPostMissionDavosMarketDockRadiantLeave.md)
  - Availability: always shown

## Full script

```
(empty)
```
