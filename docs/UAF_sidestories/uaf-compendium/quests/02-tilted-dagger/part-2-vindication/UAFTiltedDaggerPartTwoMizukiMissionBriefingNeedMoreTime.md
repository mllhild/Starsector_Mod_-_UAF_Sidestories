# UAFTiltedDaggerPartTwoMizukiMissionBriefingNeedMoreTime

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 189 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionBriefingNeedMoreTime`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_MizukiNurMissionChangeMind`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoOptionStart](UAFTiltedDaggerPartTwoOptionStart.md) (option: ""I need time to prepare."")
  - [UAFTiltedDaggerPartTwoOptionStartAlt](UAFTiltedDaggerPartTwoOptionStartAlt.md) (option: ""I'm sorry, I still need time to prepare."")
  - [UAFTiltedDaggerPartTwoOptionStartMissionAccepted](UAFTiltedDaggerPartTwoOptionStartMissionAccepted.md) (option: ""I'm sorry, I still need time to prepare."")
  - [UAFTiltedDaggerPartTwoMizukiMissionBriefingCont](UAFTiltedDaggerPartTwoMizukiMissionBriefingCont.md) (option: ""I still need more time to prepare."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_MizukiNurMissionChangeMind
```

Variables / flags checked: `$option`

## Text shown

> "I know everyone needs time, but right now, it's not on our side."
> OR
> "Do not test my patience, starfarer. We are running out of time."
> OR
> "Fine but know that time is a luxury we can't afford right now."

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

- **"Leave"** (`UAFTiltedDaggerPartTwo_MizukiNurMissionChangeMindEnd`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionBriefingNeedMoreTimeEnd](UAFTiltedDaggerPartTwoMizukiMissionBriefingNeedMoreTimeEnd.md)
  - Availability: always shown

## Full script

```
(empty)
```
