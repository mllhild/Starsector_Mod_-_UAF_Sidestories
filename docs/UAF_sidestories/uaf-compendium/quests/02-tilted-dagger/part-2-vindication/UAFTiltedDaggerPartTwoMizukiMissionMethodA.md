# UAFTiltedDaggerPartTwoMizukiMissionMethodA

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 198 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionMethodA`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodA`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionBriefingCont](UAFTiltedDaggerPartTwoMizukiMissionBriefingCont.md) (option: "Full-frontal assault")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodA
```

Variables / flags checked: `$option`

## Text shown

> You are confident in your fleet's ground teams and begin planning a frontal assault.

## Images shown

_No image change._

## Player options

- **"Start the raid"** (`UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodACallRaid`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionMethodARaidStart](UAFTiltedDaggerPartTwoMizukiMissionMethodARaidStart.md)
  - Availability: always shown

## Full script

```
(empty)
```
