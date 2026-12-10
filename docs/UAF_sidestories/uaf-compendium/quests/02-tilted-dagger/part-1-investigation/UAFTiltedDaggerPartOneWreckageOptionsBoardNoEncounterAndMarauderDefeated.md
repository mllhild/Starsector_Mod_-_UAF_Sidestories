# UAFTiltedDaggerPartOneWreckageOptionsBoardNoEncounterAndMarauderDefeated

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 110 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneWreckageOptionsBoardNoEncounterAndMarauderDefeated`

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
!$global.UAFTiltedDaggerPartOne_EntiarisMarauderFleetAlive
```

Variables / flags checked: `$global.UAFTiltedDaggerPartOne_EntiarisMarauderFleetAlive`, `$option`

## Text shown

> You assembled the boarding team who will go with you. After several equipment checks, you board the shuttle and carefully fly towards the UAFS Resolution.

## Images shown

_No image change._

## Player options

- **"Search the Resolution"** (`UAFTiltedDaggerPartOne_WreckageOptionBoarding`)
  - Leads to: [UAFTiltedDaggerPartOneWreckageOptionsBoardInside](UAFTiltedDaggerPartOneWreckageOptionsBoardInside.md)
  - Availability: always shown

## Full script

```
(empty)
```
