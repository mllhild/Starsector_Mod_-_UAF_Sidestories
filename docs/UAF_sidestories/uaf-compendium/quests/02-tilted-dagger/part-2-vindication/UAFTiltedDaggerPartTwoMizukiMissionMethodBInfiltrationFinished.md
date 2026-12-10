# UAFTiltedDaggerPartTwoMizukiMissionMethodBInfiltrationFinished

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 208 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionMethodBInfiltrationFinished`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodBCont`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionMethodBInfiltration](UAFTiltedDaggerPartTwoMizukiMissionMethodBInfiltration.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodBCont
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFTiltedDaggerPartTwo_MizukiNurYimieRescued = true
```

## Text shown

> A group of heavily armed private security mercenaries flood out of the shuttle and secure the facility, you’re about to curse your luck when someone clears their throat behind you. Whirling around, your infiltration team is standing there, with Yimie in tow.

Extra text added by script:

```
AddTextSmall "Yimie Thompson has been extracted." good
```

## Images shown

- `ShowDefaultVisual`

## Player options

- **"Leave"** (`defaultLeave`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

## Full script

```
ShowDefaultVisual
$global.UAFTiltedDaggerPartTwo_MizukiNurYimieRescued = true
Call $global.UAFTiltedDaggerMission updateStage
AddTextSmall "Yimie Thompson has been extracted." good
```
