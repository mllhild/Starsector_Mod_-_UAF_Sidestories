# UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraResolutionBegin

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 221 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraResolutionBegin`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodCResolution`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionConverged](UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionConverged.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodCResolution
```

Variables / flags checked: `$option`

## Text shown

> "Ah. Before you go, I have another matter to discuss with you. I see you have the Resolution in your fleet. Would you be willing to surrender the ship to us for investigation and analysis?"

## Images shown

_No image change._

## Player options

- **"Surrender the UAFS Resolution"** (`UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodCOptA`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraResolutionOptA](UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraResolutionOptA.md)
  - Availability: always shown
- **"Decline Alexandra's request"** (`UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodCOptB`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraResolutionOptB](UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraResolutionOptB.md)
  - Availability: always shown

## Full script

```
(empty)
```
