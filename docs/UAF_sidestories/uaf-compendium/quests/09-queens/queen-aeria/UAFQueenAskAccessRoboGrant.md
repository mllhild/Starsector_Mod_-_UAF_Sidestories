# UAFQueenAskAccessRoboGrant

_Quest line: Queen Aeria and Roboqueen / Queen Aeria conversations and Automata High Command access · rules.csv row 1215 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenAskAccessRoboGrant`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAskRoboAccessDone`.
- **Reached from:**
  - [UAFQueenAskAccessRoboResponse2](UAFQueenAskAccessRoboResponse2.md) (option: "Say thank you and cut the comm link.")
  - [UAFQueenAskAccessRoboResponseB](UAFQueenAskAccessRoboResponseB.md) (option: "Say thank you and cut the comm link.")

## Conditions and variables checked

```
$option == UAFAskRoboAccessDone
$id == uaf_queen
```

Variables / flags checked: `$id`, `$option`

## Text shown

> Again you wait, and after half an hour has passed, the Permaisuri contacts you again.
>
> "The Robo-Queen has agreed to allow you to contact her. Do not take this privilege lightly, starfarer. I expect your best behavior. I hope this openness will deepen our bonds further. I wish you well."

## Images shown

- Portrait of `(active person)`

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
UAFAccessLevel GrantAccessRobo
FireAll PopulateOptions
ShowPersonVisual
```
