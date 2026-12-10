# UAFLingeringEchoesPostMissionBlackSorceressLeave

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Black Sorceress cameo · rules.csv row 1721 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFLingeringEchoesPostMissionBlackSorceressLeave`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `defaultLeave`.
- No rule in rules.csv offers this option; it is added by the mod's Java code or by the base game.

## Conditions and variables checked

```
$UAF_LingeringEchoesBlackSorceressFleet score:1000
$option == defaultLeave score:1000
```

Variables / flags checked: `$UAF_LingeringEchoesBlackSorceressFleet`, `$option`

Variables / flags set:

```
$global.UAFLingeringEchoesPostMissionBlackSorceressIntroduction = true
```

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
$global.UAFLingeringEchoesPostMissionBlackSorceressIntroduction = true
UAFLingeringEchoesCMD despawnBlackSorceressFleet
```
