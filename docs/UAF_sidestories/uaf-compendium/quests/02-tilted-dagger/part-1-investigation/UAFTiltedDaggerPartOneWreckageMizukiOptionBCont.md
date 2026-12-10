# UAFTiltedDaggerPartOneWreckageMizukiOptionBCont

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 123 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneWreckageMizukiOptionBCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_WreckageMizukiOptionBCont`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneWreckageMizukiOptionB](UAFTiltedDaggerPartOneWreckageMizukiOptionB.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_WreckageMizukiOptionBCont
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFTiltedDaggerMission_Failed = true
```

## Text shown

> Violence has left and only silence remains. Turns out, the crew who died earlier has several friends in your boarding team. They are trying to hold back their anguish.
>
> You return to your fleet afterwards.

## Images shown

- `ShowDefaultVisual`

## Player options

- **"Leave"** (`UAFTiltedDaggerPartOne_WreckageMizukiOptionBEnd`)
  - Leads to: [UAFTiltedDaggerPartOneWreckageMizukiOptionBEnd](UAFTiltedDaggerPartOneWreckageMizukiOptionBEnd.md)
  - Availability: always shown

## Full script

```
ShowDefaultVisual
$global.UAFTiltedDaggerMission_Failed = true
Call $global.UAFTiltedDaggerMission updateStage
```
