# UAFRoboQueen_turnInOptionSelGeneric

_Quest line: Queen Aeria and Roboqueen / Max rep rewards (Queen, Novaeria) and Neuko core exchange · rules.csv row 1540 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueen_turnInOptionSelGeneric`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `StandardAICore_startExchange`.
- **Reached from:**
  - [UAFRoboQueen_turnInOption](UAFRoboQueen_turnInOption.md) (option: "Neuko Core Exchange")

## Conditions and variables checked

```
$option == StandardAICore_startExchange
```

Variables / flags checked: `$option`

## Text shown

> "We trade Neuko Cores for the sector's standard AI cores."

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateNeukoCoreExchangeOptions` → [UAFRoboQueen_playerHasOption](UAFRoboQueen_playerHasOption.md), [UAFRoboQueen_neverMindOption](UAFRoboQueen_neverMindOption.md)

## Full script

```
FireAll PopulateNeukoCoreExchangeOptions
```
