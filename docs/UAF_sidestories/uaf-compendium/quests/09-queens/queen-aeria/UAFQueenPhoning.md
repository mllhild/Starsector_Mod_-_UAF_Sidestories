# UAFQueenPhoning

_Quest line: Queen Aeria and Roboqueen / Queen Aeria conversations and Automata High Command access · rules.csv row 1194 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenPhoning`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFQueenPayphone`.
- **Reached from:**
  - [UAFQueenIsBusyOpt1](UAFQueenIsBusyOpt1.md) (option: "Use the Forbidden Hotline Service.")

## Conditions and variables checked

```
$id == uaf_queen
$option == UAFQueenPayphone
$player.UAFQueenPhoneFT
```

Variables / flags checked: `$id`, `$option`, `$player.UAFQueenPhoneFT`

## Text shown

> You decided to use the forbidden line again and rely on your charisma to get what you need from her. Your comm request was accepted as she picked up the phone. "Hello $playerName. My apologies for being unavailable, I am currently on official business outside New November City. What is it that you need?" Despite her convincing attitude, background chatter on her end suggested that she was really at an ice cream parlor.

## Images shown

- Portrait of `(active person)`

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
ShowPersonVisual
FireAll PopulateOptions
```
