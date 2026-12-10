# UAFRoboQueenClaimMaxRepRespCancel

_Quest line: Queen Aeria and Roboqueen / Max rep rewards (Queen, Novaeria) and Neuko core exchange · rules.csv row 1526 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueenClaimMaxRepRespCancel`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFRoboQueenClaimMaxRepReject`.
- **Reached from:**
  - [UAFRoboQueenClaimMaxRepRespB](UAFRoboQueenClaimMaxRepRespB.md) (option: ""Maybe next time."")

## Conditions and variables checked

```
$option == UAFRoboQueenClaimMaxRepReject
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
