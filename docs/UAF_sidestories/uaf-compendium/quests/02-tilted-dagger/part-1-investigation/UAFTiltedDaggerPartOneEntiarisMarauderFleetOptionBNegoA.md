# UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoA

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 81 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoA`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateA`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionB](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionB.md) (option: "500,000 credits for the wreck of the ship")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateA
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFTiltedDaggerPartOnePirateAcceptedNegotiation = true
```

## Text shown

> "Alright, I'll send word to the crew to leave the wreck. Getting paid to leave a ship alone? Easy money. Pleasure doing business."

## Images shown

- Sound/music: `UAFModularSFXPlayer ui_intel_log_update`

## Player options

- **"Cut the comm link"** (`cutCommLinkNoText`)
  - Leads to: no rule in rules.csv (handled by Java code or the base game)
  - Availability: always shown

## Full script

```
$global.UAFTiltedDaggerPartOnePirateAcceptedNegotiation = true
AddCredits -500000
UAFModularSFXPlayer ui_intel_log_update
MakeOtherFleetNonHostile true
MakeOtherFleetGoAway true
UAFTiltedDaggerSpawnFleet despawnEntiarisPirateFleetNegotiated
```
