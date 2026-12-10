# UAFQueenClaimMaxRepRespBuy

_Quest line: Queen Aeria and Roboqueen / Max rep rewards (Queen, Novaeria) and Neuko core exchange · rules.csv row 1504 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenClaimMaxRepRespBuy`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFQueenClaimMaxRepBuy`.
- **Reached from:**
  - [UAFQueenClaimMaxRepRespB](UAFQueenClaimMaxRepRespB.md) (option: "Buy it for $global.uafg_price credits")

## Conditions and variables checked

```
$option == UAFQueenClaimMaxRepBuy
$id == uaf_queen
```

Variables / flags checked: `$id`, `$option`

Variables / flags set:

```
$player.UAFQueenClaimMaxRep = true
$global.SolverniaShipGET = true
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
$player.UAFQueenClaimMaxRep = true
AddRemoveCommodity credits -$global.uafg_price
AddShip $global.uafg_ship
FireAll UAF_PopulateVNSector
ShowPersonVisual
UAFReputationRewards MEMORY_CLEANUP
$global.SolverniaShipGET = true
```
