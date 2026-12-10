# UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoCCont

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 88 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoCCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateCCont`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoC](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoC.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateCCont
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
