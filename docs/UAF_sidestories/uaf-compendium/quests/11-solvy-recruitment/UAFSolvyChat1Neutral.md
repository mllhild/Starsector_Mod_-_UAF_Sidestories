# UAFSolvyChat1Neutral

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1432 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyChat1Neutral`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFSolvyChat1Opt`.
- **Reached from:**
  - [UAFSolvyChat1](UAFSolvyChat1.md) (option: ""Greetings, Admiral!"")

## Conditions and variables checked

```
$id == uaf_capt_solvernia
$option == UAFSolvyChat1Opt
UAFRelationCheck "<" 11
```

Variables / flags checked: `$id`, `$option`

Condition commands: `UAFRelationCheck`

Variables / flags set:

```
$player.UAFHasInitiatedSmallTalk = true 1
```

## Text shown

> "What do you want?" the admiral asked while staring at you.
> OR
> "Greetings, starfarer." the admiral returned the salute.
> OR
> "Is there anything you need, starfarer?" Solvernia asked as soon as communique was established.
> OR
> "Hello, have you found anyone suspicious recently? We're getting rumors of stolen pastries being smuggled off world recently." Solvernia said while showing you a recent newsreel about a stolen pastry shipment.

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireAll PopulateOptions
AdjustRepActivePerson COOPERATIVE 1
$player.UAFHasInitiatedSmallTalk = true 1
```
