# UAFLingeringEchoesPostMissionBlackSorceressFleetEncounter

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Black Sorceress cameo · rules.csv row 1718 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFLingeringEchoesPostMissionBlackSorceressFleetEncounter`

## How it starts / trigger

- **Trigger:** `BeginFleetEncounter`
- Fired by the game or the mod's Java code whenever `BeginFleetEncounter` runs and the conditions below are true.

## Conditions and variables checked

```
$UAF_LingeringEchoesBlackSorceressFleet score:1000
!$global.UAFLingeringEchoesPostMissionBlackSorceressIntroduction
```

Variables / flags checked: `$UAF_LingeringEchoesBlackSorceressFleet`, `$global.UAFLingeringEchoesPostMissionBlackSorceressIntroduction`

Variables / flags set:

```
$global.UAFLingeringEchoesPostMissionBlackSorceressIntercepted= true
```

## Text shown

> Your comms officer grabs your attention, letting you know someone or something attempts to both scan and contact you but they’re unable to triangulate the source just yet.

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
HailPlayer
$global.UAFLingeringEchoesPostMissionBlackSorceressIntercepted= true
```
