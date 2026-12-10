# UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionCCont

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 94 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionCCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_PirateEncounterOptionCCont`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionC](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionC.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_PirateEncounterOptionCCont
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFTiltedDaggerMission_Failed = true
```

## Text shown

> You failed the mission.

## Images shown

_No image change._

## Player options

- **"Cut the comm link"** (`cutCommLinkNoText`)
  - Leads to: no rule in rules.csv (handled by Java code or the base game)
  - Availability: always shown
- **"Leave"** (`#UAFTiltedDaggerPartOne_PirateEncounterOptionCEnd`)
  - Leads to: no rule in rules.csv (handled by Java code or the base game)
  - Availability: always shown

## Full script

```
SetTextHighlightColors "155,0,0,255"
SetTextHighlights "You failed the mission."
UAFTiltedDaggerSpawnFleet despawnEntiarisPirateFleetBackOffStillHostile
UAFTiltedDaggerPartOneWreckageCMD ExplodeAndDespawnWreckage
$global.UAFTiltedDaggerMission_Failed = true
Call $global.UAFTiltedDaggerMission updateStage
```
