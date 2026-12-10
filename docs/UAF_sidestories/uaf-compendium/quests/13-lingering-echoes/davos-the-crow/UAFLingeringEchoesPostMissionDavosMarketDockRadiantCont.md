# UAFLingeringEchoesPostMissionDavosMarketDockRadiantCont

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Davos 'The Crow' Tamor · rules.csv row 1682 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFLingeringEchoesPostMissionDavosMarketDockRadiantCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLingeringEchoesDavosExtraSceneRadiant_Continue`.
- **Reached from:**
  - [UAFLingeringEchoesPostMissionDavosMarketDockRadiant](UAFLingeringEchoesPostMissionDavosMarketDockRadiant.md) (option: ""What's all this about?"")

## Conditions and variables checked

```
$option == UAFLingeringEchoesDavosExtraSceneRadiant_Continue
```

Variables / flags checked: `$option`

## Text shown

> The marines refuse to answer you and continue to escort you to the lobby where Crow and Mantis are waiting. Mantis is unreadable, only slightly squinting her eyes at you. Crow's eyes only give you... contempt? Disgust? Or is it hatred? The atmosphere in the hangar feels heavy, almost suffocating. The crews yell foreign words at you. Again, you are about to ask what this is about when Crow gestures for them to stop with a gentle show of his hand. His words are as coarse as they are brief. "Follow me."

## Images shown

- Portrait of `uaf_rear_admiral_davos_tamor`
- Second portrait `uaf_admiral_alyssa_pyre`

## Player options

- **"Follow Crow"** (`UAFLingeringEchoesDavosExtraSceneRadiant_Continue1`)
  - Leads to: [UAFLingeringEchoesPostMissionDavosMarketDockRadiantCont1](UAFLingeringEchoesPostMissionDavosMarketDockRadiantCont1.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual true uaf_rear_admiral_davos_tamor
ShowSecondPerson uaf_admiral_alyssa_pyre
AdjustRep uaf HOSTILE -3
```
