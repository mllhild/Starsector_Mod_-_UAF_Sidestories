# UAFLingeringEchoesPostMissionDavosMarketDockZigguratCont

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Davos 'The Crow' Tamor · rules.csv row 1677 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFLingeringEchoesPostMissionDavosMarketDockZigguratCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLingeringEchoesDavosExtraSceneZiggy_Continue`.
- **Reached from:**
  - [UAFLingeringEchoesPostMissionDavosMarketDockZiggurat](UAFLingeringEchoesPostMissionDavosMarketDockZiggurat.md) (option: "What are they looking at...?")

## Conditions and variables checked

```
$option == UAFLingeringEchoesDavosExtraSceneZiggy_Continue
```

Variables / flags checked: `$option`

## Text shown

> Those that notice you give you a wide berth. As you walk through the crowd, curious to what has grabbed their attention, you see it. The Ziggurat. A striking ship under your command. Seeing an alien ship so close to their station must have frightened them.
>
> You're not sure when Crow and Mantis started to stand beside you, but by the time you notice, you make eye contact with the man. Crow's gaze narrows... You feel he has more to say, but decides to hold off... for now.

## Images shown

- Portrait of `uaf_rear_admiral_davos_tamor`
- Second portrait `uaf_admiral_alyssa_pyre`

## Player options

- **""...""** (`UAFLingeringEchoesDavosExtraSceneZiggy_Continue1`)
  - Leads to: [UAFLingeringEchoesPostMissionDavosMarketDockZigguratCont1](UAFLingeringEchoesPostMissionDavosMarketDockZigguratCont1.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual true uaf_rear_admiral_davos_tamor
ShowSecondPerson uaf_admiral_alyssa_pyre
```
