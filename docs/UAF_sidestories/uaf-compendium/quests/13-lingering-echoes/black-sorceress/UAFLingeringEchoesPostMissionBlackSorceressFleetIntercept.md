# UAFLingeringEchoesPostMissionBlackSorceressFleetIntercept

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Black Sorceress cameo · rules.csv row 1720 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFLingeringEchoesPostMissionBlackSorceressFleetIntercept`

## How it starts / trigger

- **Trigger:** `OpenCommLink`
- Fired by the game or the mod's Java code whenever `OpenCommLink` runs and the conditions below are true.

## Conditions and variables checked

```
$entity.UAF_LingeringEchoesBlackSorceressFleet score:1000
!$global.UAFLingeringEchoesPostMissionBlackSorceressIntroduction
```

Variables / flags checked: `$entity.UAF_LingeringEchoesBlackSorceressFleet`, `$global.UAFLingeringEchoesPostMissionBlackSorceressIntroduction`

Variables / flags set:

```
$global.UAFLingeringEchoesPostMissionBlackSorceressIntroduction = true
```

## Text shown

> "Subject identification confirmed. Codename: Starfarer. Greetings, the Automata Expeditionary Division has taken note of your presence. We will commence observation and record your actions. The Empress finds you to be… interesting. Ending transmission."
>
> Your bridge crew confirms the transmission's end and identifies its source. A small series of shadows on your screen suddenly begin to move. It seems that the fleet was already departing from orbit. The comm channel ends as it came. The stealthy fleet continues to hold its position. Watching.

## Images shown

_No image change._

## Player options

- **"Cut the comm link"** (`cutCommLink`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

## Full script

```
SetTextHighlightColors "30,100,195,255"
SetTextHighlights "Automata Expeditionary Division"
$global.UAFLingeringEchoesPostMissionBlackSorceressIntroduction = true
UAFLingeringEchoesCMD despawnBlackSorceressFleet
```
