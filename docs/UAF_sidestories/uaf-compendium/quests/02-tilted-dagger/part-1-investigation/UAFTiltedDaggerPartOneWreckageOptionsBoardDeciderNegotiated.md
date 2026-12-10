# UAFTiltedDaggerPartOneWreckageOptionsBoardDeciderNegotiated

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 107 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneWreckageOptionsBoardDeciderNegotiated`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_WreckageOptionMoveCloser`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneWreckageOptionsAmbushDead](UAFTiltedDaggerPartOneWreckageOptionsAmbushDead.md) (option: "Approach the wreckage again")
  - [UAFTiltedDaggerPartOneWreckageAltOptionsMaraudersStillAlive](UAFTiltedDaggerPartOneWreckageAltOptionsMaraudersStillAlive.md) (option: "Move closer to the wreckage")
  - [UAFTiltedDaggerPartOneWreckageDefeatedMaraudersDead](UAFTiltedDaggerPartOneWreckageDefeatedMaraudersDead.md) (option: "Proceed with the investigation")
  - [UAFTiltedDaggerPartOneWreckagePirateAcceptedNegotations](UAFTiltedDaggerPartOneWreckagePirateAcceptedNegotations.md) (option: "Proceed with the investigation")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_WreckageOptionMoveCloser
$global.UAFTiltedDaggerPartOnePirateAcceptedNegotiation
```

Variables / flags checked: `$global.UAFTiltedDaggerPartOnePirateAcceptedNegotiation`, `$option`

## Text shown

> With no more distractions and possible danger, your own salvagers readies themselves.

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFTiltedDaggerPartOne_WreckageOptionMoveIn`)
  - Leads to: [UAFTiltedDaggerPartOneWreckageOptionsBoardNoEncounter](UAFTiltedDaggerPartOneWreckageOptionsBoardNoEncounter.md), [UAFTiltedDaggerPartOneWreckageOptionsBoardEncounter](UAFTiltedDaggerPartOneWreckageOptionsBoardEncounter.md), [UAFTiltedDaggerPartOneWreckageOptionsBoardNoEncounterAndMarauderDefeated](UAFTiltedDaggerPartOneWreckageOptionsBoardNoEncounterAndMarauderDefeated.md)
  - Availability: always shown

## Full script

```
(empty)
```
