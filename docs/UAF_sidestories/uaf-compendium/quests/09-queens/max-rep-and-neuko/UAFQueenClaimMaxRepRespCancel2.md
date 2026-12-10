# UAFQueenClaimMaxRepRespCancel2

_Quest line: Queen Aeria and Roboqueen / Max rep rewards (Queen, Novaeria) and Neuko core exchange · rules.csv row 1516 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenClaimMaxRepRespCancel2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFQueenClaimMaxRepReject2`.
- **Reached from:**
  - [UAFQueenClaimMaxRepRespB2](UAFQueenClaimMaxRepRespB2.md) (option: ""Maybe next time."")

## Conditions and variables checked

```
$option == UAFQueenClaimMaxRepReject2
$id == uaf_queen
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
