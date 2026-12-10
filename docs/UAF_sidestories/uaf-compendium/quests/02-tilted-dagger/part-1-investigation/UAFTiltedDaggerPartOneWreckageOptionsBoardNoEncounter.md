# UAFTiltedDaggerPartOneWreckageOptionsBoardNoEncounter

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 108 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneWreckageOptionsBoardNoEncounter`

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
```

Variables / flags checked: `$option`

## Text shown

> You are about to prepare a shuttle towards the wreckage.
>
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
