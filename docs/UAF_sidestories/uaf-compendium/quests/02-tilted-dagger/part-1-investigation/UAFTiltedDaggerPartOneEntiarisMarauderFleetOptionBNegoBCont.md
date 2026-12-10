# UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoBCont

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 85 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoBCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateBCont`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoB](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoB.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateBCont
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFTiltedDaggerMission_Failed = true
```

## Text shown

> A ping on your TriPad shows a system news headline reporting a pilot has been arrested for treason. With no evidence to the contrary or effective eyewitnesses, there is nothing you can do for Yimie.

## Images shown

_No image change._

## Player options

- **"Cut the comm link"** (`cutCommLinkNoText`)
  - Leads to: no rule in rules.csv (handled by Java code or the base game)
  - Availability: always shown

## Full script

```
SetTextHighlightColors bad
SetTextHighlights "has been arrested for treason"
UAFTiltedDaggerSpawnFleet despawnEntiarisPirateFleetNegotiated
$global.UAFTiltedDaggerMission_Failed = true
Call $global.UAFTiltedDaggerMission updateStage
```
