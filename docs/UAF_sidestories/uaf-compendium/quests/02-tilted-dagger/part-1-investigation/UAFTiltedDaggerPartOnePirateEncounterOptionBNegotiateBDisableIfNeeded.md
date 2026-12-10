# UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateBDisableIfNeeded

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 73 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateBDisableIfNeeded`

## How it starts / trigger

- **Trigger:** `UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateBDisableCredits`
- **Reached from:**
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionB](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionB.md) (script: "FireBest UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateBDisableCredits")

## Conditions and variables checked

```
$player.credits <= 249999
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
SetTooltip UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateB "Insufficient amount of credits." bad
SetEnabled UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateB false
```
