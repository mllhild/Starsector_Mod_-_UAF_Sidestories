# UAFTiltedDaggerPartOneWreckageOptionsBoardDecider

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 105 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneWreckageOptionsBoardDecider`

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
```

Variables / flags checked: `$option`

## Text shown

> As your fleet move closer to the wreckage, your bridge comms warned you that there might be trap surrounding the wreckage. With that in mind you decided to proceed.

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
