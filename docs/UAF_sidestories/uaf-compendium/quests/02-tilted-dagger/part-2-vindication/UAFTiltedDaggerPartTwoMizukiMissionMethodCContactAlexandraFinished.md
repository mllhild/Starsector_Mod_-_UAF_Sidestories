# UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraFinished

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 224 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraFinished`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodCFinished`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraResolutionOptA](UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraResolutionOptA.md) (option: "Continue")
  - [UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraResolutionOptB](UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraResolutionOptB.md) (option: "Continue")
  - [UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsenseCont](UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsenseCont.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodCFinished
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFTiltedDaggerPartTwo_AlexandraResolutionSurrender = true
```

## Text shown

> With Yimie now in your custody, you rendezvous with Mizuki aboard your flagship.

## Images shown

- `ShowDefaultVisual`

## Player options

- **"Leave"** (`defaultLeave`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

## Full script

```
ShowDefaultVisual
$global.UAFTiltedDaggerPartTwo_AlexandraResolutionSurrender = true
```
