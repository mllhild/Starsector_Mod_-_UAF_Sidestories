# UAFAlexandraClaimMaxRepRespBuy

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Max rep reward: Cherry Vanguard · rules.csv row 1148 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraClaimMaxRepRespBuy`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAlexandraClaimMaxRepBuy`.
- **Reached from:**
  - [UAFAlexandraClaimMaxRepRespB](UAFAlexandraClaimMaxRepRespB.md) (option: "Buy it for $global.uafg_price credits")

## Conditions and variables checked

```
$option == UAFAlexandraClaimMaxRepBuy
$id == uaf_alexandra
```

Variables / flags checked: `$id`, `$option`

Variables / flags set:

```
$player.UAFAlexandraClaimMaxRep = true
```

## Text shown

_No text._

## Images shown

- Portrait of `(active person)`

## Player options

_No options of its own._

Also runs: `FireAll UAF_PopulateVNSector` (generic/shared menu trigger)

## Full script

```
$player.UAFAlexandraClaimMaxRep = true
AddRemoveCommodity credits -$global.uafg_price
AddShip $global.uafg_ship
FireAll UAF_PopulateVNSector
ShowPersonVisual
UAFReputationRewards MEMORY_CLEANUP
```
