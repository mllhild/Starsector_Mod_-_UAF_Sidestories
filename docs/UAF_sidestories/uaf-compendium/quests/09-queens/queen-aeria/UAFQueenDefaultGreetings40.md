# UAFQueenDefaultGreetings40

_Quest line: Queen Aeria and Roboqueen / Queen Aeria conversations and Automata High Command access · rules.csv row 1198 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenDefaultGreetings40`

## How it starts / trigger

- **Trigger:** `PickGreeting`
- Fired by the game or the mod's Java code whenever `PickGreeting` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_queen score:80
$player.metUAFQueen
UAFRelationCheck ">" 40
```

Variables / flags checked: `$id`, `$player.metUAFQueen`

Condition commands: `UAFRelationCheck`

## Text shown

_No text._

## Images shown

- Sound/music: `UAFScenePlayBGM uaf_queen_theme_neutral`

## Player options

- **"Cut the comm link"** (`cutCommLinkPolite`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

Also runs: `FireBest GateCheck` → [UAFQueenGateOK](UAFQueenGateOK.md), [UAFQueenGateReject](UAFQueenGateReject.md)

## Full script

```
FireBest GateCheck
UAFScenePlayBGM uaf_queen_theme_neutral
```
