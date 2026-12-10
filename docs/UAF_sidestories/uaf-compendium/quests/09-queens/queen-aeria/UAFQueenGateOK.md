# UAFQueenGateOK

_Quest line: Queen Aeria and Roboqueen / Queen Aeria conversations and Automata High Command access · rules.csv row 1184 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenGateOK`

## How it starts / trigger

- **Trigger:** `GateCheck`
- **Reached from:**
  - [UAFDefaultQueenGated](UAFDefaultQueenGated.md) (script: "FireBest GateCheck")
  - [UAFQueenDefaultGreetings](UAFQueenDefaultGreetings.md) (script: "FireBest GateCheck")
  - [UAFQueenDefaultGreetings40](UAFQueenDefaultGreetings40.md) (script: "FireBest GateCheck")
  - [UAFQueenDefaultGreetings75](UAFQueenDefaultGreetings75.md) (script: "FireBest GateCheck")

## Conditions and variables checked

```
$id == uaf_queen score:100
UAFCommission UAFAccessEligibility
$player.UAFNiaRecommendation2
```

Variables / flags checked: `$id`, `$player.UAFNiaRecommendation2`

Condition commands: `UAFCommission`

## Text shown

> "Access granted. Please proceed to the space elevator to begin the descent into Aurora."
> ===================================

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireBest BusyCheck` → [UAFQueenNotBusy](UAFQueenNotBusy.md), [UAFQueenNotBusyFirstTime](UAFQueenNotBusyFirstTime.md), [UAFQueenIsBusy](UAFQueenIsBusy.md)

## Full script

```
UAFQueenIntro isQueenBusy
FireBest BusyCheck
```
