# UAFTiltedDaggerPartOneWreckageMizukiConvergeCont

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 133 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneWreckageMizukiConvergeCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOneWreckageMizukiOptionConvergeCont`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneWreckageMizukiConvergeBelieve](UAFTiltedDaggerPartOneWreckageMizukiConvergeBelieve.md) (option: "Continue")
  - [UAFTiltedDaggerPartOneWreckageMizukiConvergeDoubt](UAFTiltedDaggerPartOneWreckageMizukiConvergeDoubt.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOneWreckageMizukiOptionConvergeCont
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFTiltedDaggerPartOneWreckageInteraction = true
$global.UAFTiltedDaggerPartOne_GoToNur = true
```

## Text shown

> Afterwards, you make preparations and charted your course to Nur which is located at Caeli star system.

## Images shown

- `ShowDefaultVisual`

## Player options

- **"Proceed to salvage UAFS Resolution"** (`UAFTiltedDaggerPartOneWreckageMizukiOptionConvergeSalvage`)
  - Leads to: [UAFTiltedDaggerPartOneWreckageMizukiConvergeSalvage](UAFTiltedDaggerPartOneWreckageMizukiConvergeSalvage.md)
  - Availability: always shown

## Full script

```
ShowDefaultVisual
$global.UAFTiltedDaggerPartOneWreckageInteraction = true
$global.UAFTiltedDaggerPartOne_GoToNur = true
Call $global.UAFTiltedDaggerMission updateStage
UAFTiltedDaggerSpawnFleet despawnEntiarisPirateFleetMizukiMetRegardless
#FireBest OpenInteractionDialog
```
