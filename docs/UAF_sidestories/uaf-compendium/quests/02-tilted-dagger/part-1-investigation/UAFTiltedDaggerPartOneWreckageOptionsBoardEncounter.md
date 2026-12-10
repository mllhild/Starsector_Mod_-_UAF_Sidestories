# UAFTiltedDaggerPartOneWreckageOptionsBoardEncounter

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 109 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneWreckageOptionsBoardEncounter`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_WreckageOptionMoveIn`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneWreckageOptionsBoardDecider](UAFTiltedDaggerPartOneWreckageOptionsBoardDecider.md) (option: "Continue")
  - [UAFTiltedDaggerPartOneWreckageOptionsBoardDeciderAlt](UAFTiltedDaggerPartOneWreckageOptionsBoardDeciderAlt.md) (option: "Continue")
  - [UAFTiltedDaggerPartOneWreckageOptionsBoardDeciderNegotiated](UAFTiltedDaggerPartOneWreckageOptionsBoardDeciderNegotiated.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_WreckageOptionMoveIn
!$player.UAFTiltedDaggerPartOnePirateFleetAmbushWon
!$global.UAFTiltedDaggerPartOnePirateAcceptedNegotiation
$global.UAFTiltedDaggerPartOne_EntiarisMarauderFleetAlive
UAFVN Random 70 100
```

Variables / flags checked: `$global.UAFTiltedDaggerPartOnePirateAcceptedNegotiation`, `$global.UAFTiltedDaggerPartOne_EntiarisMarauderFleetAlive`, `$option`, `$player.UAFTiltedDaggerPartOnePirateFleetAmbushWon`

Condition commands: `UAFVN`

## Text shown

> You are about to prepare a shuttle towards the wreckage, however, your communications officer detected multiple signatures from the nearby debris field. It appears that the pirates set up sensor trap and one of your ships tripped it.
>
> Before you can decide your next action, the pirate fleet darts in your direction.

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
UAFTiltedDaggerPartOneWreckageCMD smallFleet
```
