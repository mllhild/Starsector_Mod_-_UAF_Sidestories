# UAFRoboQueenClaimMaxRepRespCancel2

_Quest line: Queen Aeria and Roboqueen / Max rep rewards (Queen, Novaeria) and Neuko core exchange · rules.csv row 1535 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueenClaimMaxRepRespCancel2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFRoboQueenClaimMaxRepReject2`.
- **Reached from:**
  - [UAFRoboQueenClaimMaxRepRespB2](UAFRoboQueenClaimMaxRepRespB2.md) (option: ""Understood, don't be a stranger - starfarer."")

## Conditions and variables checked

```
$option == UAFRoboQueenClaimMaxRepReject2
$id == uaf_roboqueen
```

Variables / flags checked: `$id`, `$option`

## Text shown

_No text._

## Images shown

- Portrait of `(active person)`

## Player options

_No options of its own._

Also runs: `FireAll UAF_PopulateVNSector` (generic/shared menu trigger)

## Full script

```
FireAll UAF_PopulateVNSector
ShowPersonVisual
UAFReputationRewards MEMORY_CLEANUP
```
