# UAFQueenAskAccessRoboResponse

_Quest line: Queen Aeria and Roboqueen / Queen Aeria conversations and Automata High Command access · rules.csv row 1213 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenAskAccessRoboResponse`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAskRoboAccess`.
- **Reached from:**
  - [UAFQueenAskAccessRoboInd](UAFQueenAskAccessRoboInd.md) (option: "Request access to Automata High Command")

## Conditions and variables checked

```
$option == UAFAskRoboAccess
$id == uaf_queen
```

Variables / flags checked: `$id`, `$option`

## Text shown

> You transmit a message through the appropriate channels, relaying your request to access the Robo-Queen. A moment passes. Then an hour. Two. Three. Until finally...
>
> A gentle face appears on the holo-screen. Blue hair frames a pristine porcelain face, adorned with curious chromatic eyes. The Permaisuri, Aeria Charlotte Yuki, graces you with her presence.

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFAskRoboAccess2`)
  - Leads to: [UAFQueenAskAccessRoboResponse2](UAFQueenAskAccessRoboResponse2.md)
  - Availability: always shown

## Full script

```
(empty)
```
