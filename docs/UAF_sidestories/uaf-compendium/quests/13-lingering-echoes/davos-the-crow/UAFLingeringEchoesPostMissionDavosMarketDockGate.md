# UAFLingeringEchoesPostMissionDavosMarketDockGate

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Davos 'The Crow' Tamor · rules.csv row 1673 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFLingeringEchoesPostMissionDavosMarketDockGate`

## How it starts / trigger

- **Trigger:** `MarketPostDock`
- Fired by the game or the mod's Java code whenever `MarketPostDock` runs and the conditions below are true.

## Conditions and variables checked

```
$market.id == uaf_lunamun_market score:1000
$global.gatesActive
$global.playerCanUseGates
$global.UAFLingeringEchoesMissionCompleted
!$player.UAFLingeringEchoesDavosAskedAboutYourGateTravel
```

Variables / flags checked: `$global.UAFLingeringEchoesMissionCompleted`, `$global.gatesActive`, `$global.playerCanUseGates`, `$market.id`, `$player.UAFLingeringEchoesDavosAskedAboutYourGateTravel`

Variables / flags set:

```
$player.UAFLingeringEchoesDavosAskedAboutYourGateTravel = true
```

## Text shown

> After landing, you run into Crow and Mantis. The man greets you with a soft acknowledgement before speaking,  "It seemed apt to mention that your entry and egress times via Caeli's Gate have been logged. As far as we are aware, no other group or individual is capable of such mode of transportation. Not even the Big Three. We shall remember this... unexpected development." Saying what he needed to say, he gives you a nod before leaving, linking up with Mantis at the turn of the walkway, disappearing from view.

## Images shown

- Portrait of `uaf_rear_admiral_davos_tamor`
- Second portrait `uaf_admiral_alyssa_pyre`

## Player options

- **"Be on your way to the docks"** (`UAFLingeringEchoesDavosExtraSceneGate_Leave`)
  - Leads to: [UAFLingeringEchoesPostMissionDavosMarketDockGateLeave](UAFLingeringEchoesPostMissionDavosMarketDockGateLeave.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual true uaf_rear_admiral_davos_tamor
ShowSecondPerson uaf_admiral_alyssa_pyre
$player.UAFLingeringEchoesDavosAskedAboutYourGateTravel = true
```
