# UAFQueenDefaultGreetings75

_Quest line: Queen Aeria and Roboqueen / Queen Aeria conversations and Automata High Command access · rules.csv row 1199 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenDefaultGreetings75`

## How it starts / trigger

- **Trigger:** `PickGreeting`
- Fired by the game or the mod's Java code whenever `PickGreeting` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_queen score:100
$player.metUAFQueen
UAFRelationCheck ">" 75
```

Variables / flags checked: `$id`, `$player.metUAFQueen`

Condition commands: `UAFRelationCheck`

## Text shown

_No text._

## Images shown

- Sound/music: `UAFScenePlayBGM uaf_queen_theme_friendly`

## Player options

- **"Cut the comm link"** (`cutCommLinkPolite`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

Also runs: `FireBest GateCheck` → [UAFQueenGateOK](UAFQueenGateOK.md), [UAFQueenGateReject](UAFQueenGateReject.md)

## Full script

```
FireBest GateCheck
UAFScenePlayBGM uaf_queen_theme_friendly
```
