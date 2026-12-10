# UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraResolutionOptA

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 222 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraResolutionOptA`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodCOptA`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraResolutionBegin](UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraResolutionBegin.md) (option: "Surrender the UAFS Resolution")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodCOptA
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFTiltedDaggerPartTwo_AlexandraResolutionSurrenderVoluntary = true
```

## Text shown

> "You have my thanks, starfarer. My people will secure it immediately and ensure a smooth transition of custody."
>
> The handover is very smooth after that. In a matter of minutes, Alexandra's personnel have become the new custodians of the Resolution.

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodCFinished`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraFinished](UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraFinished.md), [UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsenseFinished](UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsenseFinished.md)
  - Availability: always shown

## Full script

```
AdjustRepPerson uaf_alexandra COOPERATIVE 5
RemoveShipWithId UAF_Tilted_Dagger_Zepporia
$global.UAFTiltedDaggerPartTwo_AlexandraResolutionSurrenderVoluntary = true
```
