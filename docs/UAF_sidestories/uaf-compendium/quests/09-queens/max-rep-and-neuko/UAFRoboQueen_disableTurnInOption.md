# UAFRoboQueen_disableTurnInOption

_Quest line: Queen Aeria and Roboqueen / Max rep rewards (Queen, Novaeria) and Neuko core exchange · rules.csv row 1539 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueen_disableTurnInOption`

## How it starts / trigger

- **Trigger:** `DisableNeukoCoreExchangeOptionIfNeeded`
- **Reached from:**
  - [UAFRoboQueen_turnInOption](UAFRoboQueen_turnInOption.md) (script: "FireBest DisableNeukoCoreExchangeOptionIfNeeded")

## Conditions and variables checked

```
!UAFNeukoCoreExchange playerHasVanillaAICore
```

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip StandardAICore_startExchange "You do not have standard AI Cores for this transaction."
SetEnabled StandardAICore_startExchange false
```
