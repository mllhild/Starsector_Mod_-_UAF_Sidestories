# UAFQueenGateReject

_Quest line: Queen Aeria and Roboqueen / Queen Aeria conversations and Automata High Command access · rules.csv row 1196 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenGateReject`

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
```

Variables / flags checked: `$id`

## Text shown

Extra text added by script:

```
AddText "Access Denied, please gain access through the \"Auroran Diplomatic Bureau\" at Vermilion Station."
```

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
AddText "Access Denied, please gain access through the \"Auroran Diplomatic Bureau\" at Vermilion Station."
ResetActivePerson
```
