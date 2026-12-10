# UAFTiltedDaggerPartOneEntiarisMarauderFleetOptions

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 62 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneEntiarisMarauderFleetOptions`

## How it starts / trigger

- **Trigger:** `OpenCommLink`
- Fired by the game or the mod's Java code whenever `OpenCommLink` runs and the conditions below are true.

## Conditions and variables checked

```
$entity.UAF_TiltedDaggerPartOnePirateFleet  score:1000
!$global.UAFTiltedDaggerPartOneWreckageInteraction
!$global.UAFTiltedDaggerPartOnePirateFleetMainOptionA
!$global.UAFTiltedDaggerPartOnePirateFleetMainOptionB
!$global.UAFTiltedDaggerPartOnePirateFleetMainOptionC
```

Variables / flags checked: `$entity.UAF_TiltedDaggerPartOnePirateFleet`, `$global.UAFTiltedDaggerPartOnePirateFleetMainOptionA`, `$global.UAFTiltedDaggerPartOnePirateFleetMainOptionB`, `$global.UAFTiltedDaggerPartOnePirateFleetMainOptionC`, `$global.UAFTiltedDaggerPartOneWreckageInteraction`

## Text shown

> "Well, well, well. What do we have here? A rat snooping around!"

## Images shown

_No image change._

## Player options

- **"Meet the enemy head on"** (`UAFTiltedDaggerPartOne_PirateEncounterOptionA`)
  - Leads to: [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionA](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionA.md)
  - Availability: always shown
- **"Attempt to negotiate a deal"** (`UAFTiltedDaggerPartOne_PirateEncounterOptionB`)
  - Leads to: [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionB](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionB.md)
  - Availability: always shown
- **"Break off the search attempt and come back later"** (`UAFTiltedDaggerPartOne_PirateEncounterOptionC`)
  - Leads to: [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionC](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionC.md)
  - Availability: always shown

## Full script

```
(empty)
```
