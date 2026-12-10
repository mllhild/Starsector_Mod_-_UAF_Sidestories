# UAFQueenAskAccessRoboResponse2

_Quest line: Queen Aeria and Roboqueen / Queen Aeria conversations and Automata High Command access · rules.csv row 1214 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenAskAccessRoboResponse2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAskRoboAccess2`.
- **Reached from:**
  - [UAFQueenAskAccessRoboResponse](UAFQueenAskAccessRoboResponse.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFAskRoboAccess2
$id == uaf_queen
```

Variables / flags checked: `$id`, `$option`

## Text shown

> "Starfarer. You’ve sent quite the formal request. May I ask why you wish to see the Robo-Queen?" Her smile is misleadingly gentle.
>
> You respond that you want to establish a rapport with the Automata Division, offering assistance to them should they need it. Aeria weighs your words very carefully.
>
> "Give me time, starfarer. I shall give you a response soon."
>
> The comm link terminates.

## Images shown

_No image change._

## Player options

- **"Say thank you and cut the comm link."** (`UAFAskRoboAccessDone`)
  - Leads to: [UAFQueenAskAccessRoboGrant](UAFQueenAskAccessRoboGrant.md)
  - Availability: always shown

## Full script

```
(empty)
```
