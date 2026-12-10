# UAFQueenPhoningFirstTime

_Quest line: Queen Aeria and Roboqueen / Queen Aeria conversations and Automata High Command access · rules.csv row 1195 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenPhoningFirstTime`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFQueenPayphone`.
- **Reached from:**
  - [UAFQueenIsBusyOpt1](UAFQueenIsBusyOpt1.md) (option: "Use the Forbidden Hotline Service.")

## Conditions and variables checked

```
$id == uaf_queen
$option == UAFQueenPayphone
!$player.UAFQueenPhoneFT
```

Variables / flags checked: `$id`, `$option`, `$player.UAFQueenPhoneFT`

Variables / flags set:

```
$player.metUAFQueen = true
$player.UAFQueenPhoneFT = true
```

## Text shown

> You felt like you couldn't waste any more time waiting in orbit to meet the Permaisuri. Feeling lucky, you decided use the forbidden contact line meant for urgent matters. She had promised that she'd answer so long as a phone was within reach.
>
> Your comm request was accepted this time. The connection was remarkably clear and acute, such that you could even hear her fingers dance along the strings of some kind of musical instrument. "Hello again, $playerName. I do apologize if I am difficult to reach. I'm sure you understand that being Queen is a demanding occupation. What can I help you with today?" When she wasn't speaking, a plucked version of the Auroran anthem filled the silence.

## Images shown

- Portrait of `(active person)`

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
ShowPersonVisual
FireAll PopulateOptions
AddPotentialContact
AdjustRepActivePerson WELCOMING 1
$player.metUAFQueen = true
$player.UAFQueenPhoneFT = true
```
