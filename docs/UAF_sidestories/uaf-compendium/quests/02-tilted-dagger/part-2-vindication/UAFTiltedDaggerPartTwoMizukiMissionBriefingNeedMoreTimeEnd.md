# UAFTiltedDaggerPartTwoMizukiMissionBriefingNeedMoreTimeEnd

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 190 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionBriefingNeedMoreTimeEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_MizukiNurMissionChangeMindEnd`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionBriefingNeedMoreTime](UAFTiltedDaggerPartTwoMizukiMissionBriefingNeedMoreTime.md) (option: "Leave")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_MizukiNurMissionChangeMindEnd
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

- `ShowDefaultVisual`

## Player options

_No options of its own._

## Full script

```
ShowDefaultVisual
DismissDialog
```
