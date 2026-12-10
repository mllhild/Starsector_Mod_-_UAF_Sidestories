# UAFTiltedDaggerPartOneWreckageOpenDialog

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 97 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneWreckageOpenDialog`

## How it starts / trigger

- **Trigger:** `OpenInteractionDialog`
- Fired by the game or the mod's Java code whenever `OpenInteractionDialog` runs and the conditions below are true.

## Conditions and variables checked

```
$tag:uaf_zepporia_wreck score:1000
SalvageGenFromSeed
$global.UAFTiltedDaggerPart1ProceedToWreckage
!$global.UAFTiltedDaggerPartOneWreckageInteraction
!HostileFleetNearbyAndAware
```

Variables / flags checked: `$global.UAFTiltedDaggerPart1ProceedToWreckage`, `$global.UAFTiltedDaggerPartOneWreckageInteraction`, `$tag`

Condition commands: `SalvageGenFromSeed`

## Text shown

_No text._

## Images shown

- `ShowDefaultVisual`

## Player options

_No options of its own._

Also runs: `FireBest SalvageCheckHostile`, `FireAll UAFTiltedDaggerResolutionWreckageOptions` → [UAFTiltedDaggerPartOneWreckageOptionsAmbushDead](UAFTiltedDaggerPartOneWreckageOptionsAmbushDead.md), [UAFTiltedDaggerPartOneWreckageAltOptionsMaraudersStillAlive](UAFTiltedDaggerPartOneWreckageAltOptionsMaraudersStillAlive.md), [UAFTiltedDaggerPartOneWreckageDefeatedMaraudersDead](UAFTiltedDaggerPartOneWreckageDefeatedMaraudersDead.md), [UAFTiltedDaggerPartOneWreckagePirateAcceptedNegotations](UAFTiltedDaggerPartOneWreckagePirateAcceptedNegotations.md)

## Full script

```
ShowDefaultVisual
FireBest SalvageCheckHostile
FireAll UAFTiltedDaggerResolutionWreckageOptions
```
