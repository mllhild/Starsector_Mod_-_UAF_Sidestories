# UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateADisableIfNeeded

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 71 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateADisableIfNeeded`

## How it starts / trigger

- **Trigger:** `UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateADisableCredits`
- **Reached from:**
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionB](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionB.md) (script: "FireBest UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateADisableCredits")

## Conditions and variables checked

```
$player.credits <= 500000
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
SetTooltip UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateA "Insufficient amount of credits." bad
SetEnabled UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateA false
```
