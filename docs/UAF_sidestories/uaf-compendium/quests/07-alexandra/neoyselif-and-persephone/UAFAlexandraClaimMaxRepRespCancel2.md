# UAFAlexandraClaimMaxRepRespCancel2

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 996 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraClaimMaxRepRespCancel2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAlexandraClaimMaxRepReject2`.
- **Reached from:**
  - [UAFAlexandraClaimMaxRepRespB2](UAFAlexandraClaimMaxRepRespB2.md) (option: "You changed your mind and decided not to acquire the battlecruiser just yet")

## Conditions and variables checked

```
$option == UAFAlexandraClaimMaxRepReject2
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
