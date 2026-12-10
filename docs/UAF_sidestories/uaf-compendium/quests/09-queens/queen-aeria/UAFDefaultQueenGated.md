# UAFDefaultQueenGated

_Quest line: Queen Aeria and Roboqueen / Queen Aeria conversations and Automata High Command access · rules.csv row 1183 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultQueenGated`

## How it starts / trigger

- **Trigger:** `PickGreeting`
- Fired by the game or the mod's Java code whenever `PickGreeting` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_queen score:100
!$player.metUAFQueen
```

Variables / flags checked: `$id`, `$player.metUAFQueen`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireBest GateCheck` → [UAFQueenGateOK](UAFQueenGateOK.md), [UAFQueenGateReject](UAFQueenGateReject.md)

## Full script

```
FireBest GateCheck
```
