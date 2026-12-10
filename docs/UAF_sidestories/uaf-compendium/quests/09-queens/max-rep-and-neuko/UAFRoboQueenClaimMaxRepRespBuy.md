# UAFRoboQueenClaimMaxRepRespBuy

_Quest line: Queen Aeria and Roboqueen / Max rep rewards (Queen, Novaeria) and Neuko core exchange · rules.csv row 1525 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueenClaimMaxRepRespBuy`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFRoboQueenClaimMaxRepBuy`.
- **Reached from:**
  - [UAFRoboQueenClaimMaxRepRespB](UAFRoboQueenClaimMaxRepRespB.md) (option: "Buy it for $global.uafg_price credits.")

## Conditions and variables checked

```
$option == UAFRoboQueenClaimMaxRepBuy
$id == uaf_roboqueen
```

Variables / flags checked: `$id`, `$option`

Variables / flags set:

```
$player.UAFRoboQueenClaimMaxRep = true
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
$player.UAFRoboQueenClaimMaxRep = true
AddRemoveCommodity credits -$global.uafg_price
AddShip $global.uafg_ship
FireAll UAF_PopulateVNSector
ShowPersonVisual
UAFReputationRewards MEMORY_CLEANUP
```
