# UAFTiltedDaggerPartOneEntiarisMarauderFleetEncounter

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 59 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneEntiarisMarauderFleetEncounter`

## How it starts / trigger

- **Trigger:** `BeginFleetEncounter`
- Fired by the game or the mod's Java code whenever `BeginFleetEncounter` runs and the conditions below are true.

## Conditions and variables checked

```
$UAF_TiltedDaggerPartOnePirateFleet  score:1000
!$global.UAFTiltedDaggerPartOneWreckageInteraction
!$global.UAFTiltedDaggerPartOnePirateFleetMainOptionA
!$global.UAFTiltedDaggerPartOnePirateFleetMainOptionB
!$global.UAFTiltedDaggerPartOnePirateFleetMainOptionC
```

Variables / flags checked: `$UAF_TiltedDaggerPartOnePirateFleet`, `$global.UAFTiltedDaggerPartOnePirateFleetMainOptionA`, `$global.UAFTiltedDaggerPartOnePirateFleetMainOptionB`, `$global.UAFTiltedDaggerPartOnePirateFleetMainOptionC`, `$global.UAFTiltedDaggerPartOneWreckageInteraction`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
FleetDesc
HailPlayer
```
