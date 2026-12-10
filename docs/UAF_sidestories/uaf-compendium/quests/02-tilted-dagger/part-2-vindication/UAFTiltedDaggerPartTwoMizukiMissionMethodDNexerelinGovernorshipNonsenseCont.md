# UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsenseCont

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 230 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsenseCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodDCont`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsense](UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsense.md) (option: "Proceed to the holding facility")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodDCont
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFTiltedDaggerPartTwo_MizukiNurYimieRescued = true
```

## Text shown

> The guards salute you as you stride straight through the front door and to the holding area. It isn’t long before you arrive at Yimie’s cell. After a few short words with the guard, you and your security team are now "escorting Yimie to a more secure location."

Extra text added by script:

```
AddTextSmall "Yimie Thompson has been rescued." good
```

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodCFinished`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraFinished](UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraFinished.md), [UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsenseFinished](UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsenseFinished.md)
  - Availability: always shown

## Full script

```
AddTextSmall "Yimie Thompson has been rescued." good
$global.UAFTiltedDaggerPartTwo_MizukiNurYimieRescued = true
Call $global.UAFTiltedDaggerMission updateStage
```
