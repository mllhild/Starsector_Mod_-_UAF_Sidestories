# UAFRoboQueenClaimMaxRepRespBuy2

_Quest line: Queen Aeria and Roboqueen / Max rep rewards (Queen, Novaeria) and Neuko core exchange · rules.csv row 1534 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueenClaimMaxRepRespBuy2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFRoboQueenClaimMaxRepBuy2`.
- **Reached from:**
  - [UAFRoboQueenClaimMaxRepRespB2](UAFRoboQueenClaimMaxRepRespB2.md) (option: "Buy it for $global.uafg_price credits and 3 story points.")

## Conditions and variables checked

```
$option == UAFRoboQueenClaimMaxRepBuy2
$id == uaf_roboqueen
```

Variables / flags checked: `$id`, `$option`

Variables / flags set:

```
$player.UAFRoboQueenClaimMaxRep2 = true
```

## Text shown

_No text._

## Images shown

- Sound/music: `PlayCustomSFX SFXGood`
- Portrait of `(active person)`

## Player options

_No options of its own._

Also runs: `FireAll UAF_PopulateVNSector` (generic/shared menu trigger)

## Full script

```
$player.UAFRoboQueenClaimMaxRep2 = true
AddRemoveCommodity credits -$global.uafg_price
AddShip $global.uafg_ship
PlayCustomSFX SFXGood
UAFVN SpendStoryPoints 3
FireAll UAF_PopulateVNSector
ShowPersonVisual
UAFReputationRewards MEMORY_CLEANUP
```
