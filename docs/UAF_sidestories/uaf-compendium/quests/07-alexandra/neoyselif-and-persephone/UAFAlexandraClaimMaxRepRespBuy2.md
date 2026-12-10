# UAFAlexandraClaimMaxRepRespBuy2

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 995 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraClaimMaxRepRespBuy2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAlexandraClaimMaxRepBuy2`.
- **Reached from:**
  - [UAFAlexandraClaimMaxRepRespB2](UAFAlexandraClaimMaxRepRespB2.md) (option: "Buy it for $global.uafg_price credits and 3 story points")

## Conditions and variables checked

```
$option == UAFAlexandraClaimMaxRepBuy2
$id == uaf_alexandra
```

Variables / flags checked: `$id`, `$option`

Variables / flags set:

```
$global.UAFAlexandraClaimMaxRep2 = true
```

## Text shown

_No text._

## Images shown

- Sound/music: `PlayCustomSFX SFXStoryPointsSpent`
- Portrait of `(active person)`

## Player options

_No options of its own._

Also runs: `FireAll UAF_PopulateVNSector` (generic/shared menu trigger)

## Full script

```
$global.UAFAlexandraClaimMaxRep2 = true
AddRemoveCommodity credits -$global.uafg_price
AddShip $global.uafg_ship
PlayCustomSFX SFXStoryPointsSpent
UAFVN SpendStoryPoints 3
FireAll UAF_PopulateVNSector
ShowPersonVisual
UAFReputationRewards MEMORY_CLEANUP
```
