# UAFAlexandraClaimMaxRepRespCancel

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Max rep reward: Cherry Vanguard · rules.csv row 1149 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraClaimMaxRepRespCancel`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAlexandraClaimMaxRepReject`.
- **Reached from:**
  - [UAFAlexandraClaimMaxRepRespB](UAFAlexandraClaimMaxRepRespB.md) (option: ""Maybe next time."")

## Conditions and variables checked

```
$option == UAFAlexandraClaimMaxRepReject
$id == uaf_alexandra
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
