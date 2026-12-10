# UAFQueenIsBusy

_Quest line: Queen Aeria and Roboqueen / Queen Aeria conversations and Automata High Command access · rules.csv row 1187 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenIsBusy`

## How it starts / trigger

- **Trigger:** `BusyCheck`
- **Reached from:**
  - [UAFQueenGateOK](UAFQueenGateOK.md) (script: "FireBest BusyCheck")

## Conditions and variables checked

```
$global.isQueenBusy
```

Variables / flags checked: `$global.isQueenBusy`

## Text shown

_No text._

## Images shown

- `ShowDefaultVisual`

## Player options

_No options of its own._

Also runs: `FireAll BusyCheckOpt` → [UAFQueenIsBusyOpt1](UAFQueenIsBusyOpt1.md), [UAFQueenIsBusyOpt2](UAFQueenIsBusyOpt2.md)

## Full script

```
UAFQueenIntro InformBusy
ShowDefaultVisual
FireAll BusyCheckOpt
```
