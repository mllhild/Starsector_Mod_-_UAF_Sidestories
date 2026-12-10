# UAFQueenAskAccessRoboResponseB

_Quest line: Queen Aeria and Roboqueen / Queen Aeria conversations and Automata High Command access · rules.csv row 1217 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenAskAccessRoboResponseB`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAskRoboAccess`.
- **Reached from:**
  - [UAFQueenAskAccessRoboInd](UAFQueenAskAccessRoboInd.md) (option: "Request access to Automata High Command")

## Conditions and variables checked

```
$option == UAFAskRoboAccess
$id == uaf_queen
$player.betrayedUAF
```

Variables / flags checked: `$id`, `$option`, `$player.betrayedUAF`

## Text shown

> Again you wait, and after half an hour has passed, the Permaisuri contacts you again.
>
> "The Robo-Queen has agreed to allow you to contact her. Do not take this privilege lightly, starfarer. I expect your best behavior. I hope this openness will deepen our bonds further. I wish you well."

## Images shown

_No image change._

## Player options

- **"Say thank you and cut the comm link."** (`UAFAskRoboAccessDone`)
  - Leads to: [UAFQueenAskAccessRoboGrant](UAFQueenAskAccessRoboGrant.md)
  - Availability: always shown

## Full script

```
UAFAccessLevel GrantAccessRobo
```
