# UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateCDisableIfNeeded

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 75 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateCDisableIfNeeded`

## How it starts / trigger

- **Trigger:** `UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateCDisableCredits`
- **Reached from:**
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionB](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionB.md) (script: "FireBest UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateCDisableCredits")

## Conditions and variables checked

```
$player.credits <= 700000
```

Variables / flags checked: `$player.credits`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateC "Insufficient amount of credits." bad
SetEnabled UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateC false
```
