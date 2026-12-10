# UAFAlexandraClaimRepNeoyselifRespCancel

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 985 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraClaimRepNeoyselifRespCancel`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAlexandraClaimNeoyselifReject`.
- **Reached from:**
  - [UAFAlexandraClaimRepNeoyselifB2](UAFAlexandraClaimRepNeoyselifB2.md) (option: "Decline")

## Conditions and variables checked

```
$option == UAFAlexandraClaimNeoyselifReject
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
