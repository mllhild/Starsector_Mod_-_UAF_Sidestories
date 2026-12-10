# UAFLingeringEchoesPostMissionDavosMarketDockRadiantOptionA

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Davos 'The Crow' Tamor · rules.csv row 1684 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFLingeringEchoesPostMissionDavosMarketDockRadiantOptionA`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLingeringEchoesDavosExtraSceneRadiant_CrowOptA`.
- **Reached from:**
  - [UAFLingeringEchoesPostMissionDavosMarketDockRadiantCont1](UAFLingeringEchoesPostMissionDavosMarketDockRadiantCont1.md) (option: ""What made everyone so angry?"")

## Conditions and variables checked

```
$option == UAFLingeringEchoesDavosExtraSceneRadiant_CrowOptA
```

Variables / flags checked: `$option`

## Text shown

> Unwilling to be dismissed without any answers, you give your question to Crow. Crow gives you a curious look, as if studying an insect in a jar. Mantis gives a sigh of exasperation. "We have new facts to verify." Mantis' cold voice catches you by surprise. "And we cannot answer your questions at this time."
>
> The two refuse to give you further explanation, leaving you with more questions than answers.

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
