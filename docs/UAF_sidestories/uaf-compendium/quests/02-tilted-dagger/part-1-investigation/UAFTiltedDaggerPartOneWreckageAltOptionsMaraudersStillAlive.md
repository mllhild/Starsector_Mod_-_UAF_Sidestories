# UAFTiltedDaggerPartOneWreckageAltOptionsMaraudersStillAlive

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 100 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneWreckageAltOptionsMaraudersStillAlive`

## How it starts / trigger

- **Trigger:** `UAFTiltedDaggerResolutionWreckageOptions`
- **Reached from:**
  - [UAFTiltedDaggerPartOneWreckageOpenDialog](UAFTiltedDaggerPartOneWreckageOpenDialog.md) (script: "FireAll UAFTiltedDaggerResolutionWreckageOptions")

## Conditions and variables checked

```
$tag:uaf_zepporia_wreck score:1000
$global.UAFTiltedDaggerPart1ProceedToWreckage
!$global.UAFTiltedDaggerPartOnePirateAcceptedNegotiation
!$player.UAFTiltedDaggerPartOnePirateFleetAmbushWon
$global.UAFTiltedDaggerPartOne_EntiarisMarauderFleetAlive
!$global.UAFTiltedDaggerPartOneWreckageInteraction
```

Variables / flags checked: `$global.UAFTiltedDaggerPart1ProceedToWreckage`, `$global.UAFTiltedDaggerPartOnePirateAcceptedNegotiation`, `$global.UAFTiltedDaggerPartOneWreckageInteraction`, `$global.UAFTiltedDaggerPartOne_EntiarisMarauderFleetAlive`, `$player.UAFTiltedDaggerPartOnePirateFleetAmbushWon`, `$tag`

## Text shown

Extra text added by script:

```
AddText "You arrive at the coordinates given to you by Yimie, only to find that the Resolution is already being broken apart by pirate salvagers! While any hope of finding survivors has been dashed, you wonder if there might be anything else you can find in the wreck."
```

## Images shown

_No image change._

## Player options

- **"Move closer to the wreckage"** (`UAFTiltedDaggerPartOne_WreckageOptionMoveCloser`)
  - Leads to: [UAFTiltedDaggerPartOneWreckageOptionsBoardDecider](UAFTiltedDaggerPartOneWreckageOptionsBoardDecider.md), [UAFTiltedDaggerPartOneWreckageOptionsBoardDeciderAlt](UAFTiltedDaggerPartOneWreckageOptionsBoardDeciderAlt.md), [UAFTiltedDaggerPartOneWreckageOptionsBoardDeciderNegotiated](UAFTiltedDaggerPartOneWreckageOptionsBoardDeciderNegotiated.md)
  - Availability: always shown
- **"Leave for now"** (`UAFTiltedDaggerPartOne_WreckageOptionDismiss`)
  - Leads to: [UAFTiltedDaggerPartOneWreckageOptionsCancel](UAFTiltedDaggerPartOneWreckageOptionsCancel.md)
  - Availability: always shown

## Full script

```
AddText "You arrive at the coordinates given to you by Yimie, only to find that the Resolution is already being broken apart by pirate salvagers! While any hope of finding survivors has been dashed, you wonder if there might be anything else you can find in the wreck."

SetShortcut UAFTiltedDaggerPartOne_WreckageOptionDismiss "ESCAPE"
```
