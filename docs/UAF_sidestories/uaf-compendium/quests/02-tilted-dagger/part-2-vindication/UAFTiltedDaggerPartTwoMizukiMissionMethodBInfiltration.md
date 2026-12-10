# UAFTiltedDaggerPartTwoMizukiMissionMethodBInfiltration

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 207 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionMethodBInfiltration`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodB`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionBriefingCont](UAFTiltedDaggerPartTwoMizukiMissionBriefingCont.md) (option: "Infiltration")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodB
```

Variables / flags checked: `$option`

## Text shown

> You decide a swift infiltration will work. You watch as your infiltration team's shuttle makes its way onto the landing pad. Or at least you thought you were.

## Images shown

- Illustration `raid_covert_result` (vanilla/other illustration id)
- Sound/music: `UAFModularSFXPlayer ui_cargo_marines_drop`

## Player options

- **"Continue"** (`UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodBCont`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionMethodBInfiltrationFinished](UAFTiltedDaggerPartTwoMizukiMissionMethodBInfiltrationFinished.md)
  - Availability: always shown

## Full script

```
ShowImageVisual raid_covert_result
UAFModularSFXPlayer ui_cargo_marines_drop
```
