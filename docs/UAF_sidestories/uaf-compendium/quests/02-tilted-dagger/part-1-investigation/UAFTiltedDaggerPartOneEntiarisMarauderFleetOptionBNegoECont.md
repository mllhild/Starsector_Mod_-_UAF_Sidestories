# UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoECont

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 91 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoECont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateECont`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoE](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoE.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateECont
```

Variables / flags checked: `$option`

## Text shown

> The pirate fleet stands down.

## Images shown

_No image change._

## Player options

- **"Cut the comm link"** (`cutCommLinkNoText`)
  - Leads to: no rule in rules.csv (handled by Java code or the base game)
  - Availability: always shown

## Full script

```
AdjustRepPerson uaf_yimie COOPERATIVE 5
AdjustRepPerson uaf_mizuki COOPERATIVE 5
UAFTiltedDaggerSpawnFleet despawnEntiarisPirateFleetNegotiated
```
