# UAFRoboQueen_turnInOption

_Quest line: Queen Aeria and Roboqueen / Max rep rewards (Queen, Novaeria) and Neuko core exchange · rules.csv row 1538 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueen_turnInOption`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$isPerson
$id == uaf_roboqueen
```

Variables / flags checked: `$id`, `$isPerson`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Neuko Core Exchange"** (`StandardAICore_startExchange`)
  - Leads to: [UAFRoboQueen_turnInOptionSelGeneric](UAFRoboQueen_turnInOptionSelGeneric.md)
  - Availability:
    - set disabled by [UAFRoboQueen_disableTurnInOption](UAFRoboQueen_disableTurnInOption.md) when `!UAFNeukoCoreExchange playerHasVanillaAICore`
    - tooltip: "You do not have standard AI Cores for this transaction."

Also runs: `FireBest DisableNeukoCoreExchangeOptionIfNeeded` → [UAFRoboQueen_disableTurnInOption](UAFRoboQueen_disableTurnInOption.md)

## Full script

```
SetOptionColor StandardAICore_startExchange "0,165,255,255"
FireBest DisableNeukoCoreExchangeOptionIfNeeded
```
