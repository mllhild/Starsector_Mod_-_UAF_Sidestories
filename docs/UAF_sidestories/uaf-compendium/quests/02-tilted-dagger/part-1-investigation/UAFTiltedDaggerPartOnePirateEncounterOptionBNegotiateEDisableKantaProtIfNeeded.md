# UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateEDisableKantaProtIfNeeded

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 78 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateEDisableKantaProtIfNeeded`

## How it starts / trigger

- **Trigger:** `UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateEDisableKantaProt`
- **Reached from:**
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionB](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionB.md) (script: "FireBest UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateEDisableKantaProt")

## Conditions and variables checked

```
!$player.kantaProtection
```

Variables / flags checked: `$player.kantaProtection`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateE "You need Kanta's Protection for this option."
SetEnabled UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateE false
```
