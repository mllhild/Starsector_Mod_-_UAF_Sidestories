# UAFLingeringEchoesPostMissionDavosMarketDockRadiantOptionB

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Davos 'The Crow' Tamor · rules.csv row 1685 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFLingeringEchoesPostMissionDavosMarketDockRadiantOptionB`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLingeringEchoesDavosExtraSceneRadiant_CrowOptB`.
- **Reached from:**
  - [UAFLingeringEchoesPostMissionDavosMarketDockRadiantCont1](UAFLingeringEchoesPostMissionDavosMarketDockRadiantCont1.md) (option: ""Why did you look at me like that?"")

## Conditions and variables checked

```
$option == UAFLingeringEchoesDavosExtraSceneRadiant_CrowOptB
```

Variables / flags checked: `$option`

## Text shown

> Unwilling to be dismissed without any answers, you give your question to Crow. The man pauses but does not turn to face you. Mantis gives Crow a look. You don't see the face she makes, hidden behind Crow, but the two resume their steps leaving you behind with no answers.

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
