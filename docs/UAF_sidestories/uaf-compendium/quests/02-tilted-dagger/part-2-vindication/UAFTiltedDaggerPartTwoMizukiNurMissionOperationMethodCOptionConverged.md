# UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionConverged

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 220 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionConverged`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodCOptionConverge`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionA](UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionA.md) (option: ""Is there anything you can do?"")
  - [UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionB](UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionB.md) (option: ""Is there anything you can do?"")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodCOptionConverge
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFTiltedDaggerPartTwo_MizukiNurYimieRescued = true
```

## Text shown

> "Tell you what, you can continue your investigation on the condition that one of my men is standing watch. This is a high profile case, so they’ll keep me apprised of any developments. Don’t worry about the higher ups, I’ll keep them off you. Just get me results. You better be right on this, though."

Extra text added by script:

```
AddTextSmall "Yimie Thompson has been extracted." good
```

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodCResolution`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraResolutionBegin](UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraResolutionBegin.md)
  - Availability: always shown

## Full script

```
AddTextSmall "Yimie Thompson has been extracted." good
$global.UAFTiltedDaggerPartTwo_MizukiNurYimieRescued = true
Call $global.UAFTiltedDaggerMission updateStage
```
